/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.FabricaBO;
import BOs.ICotizacionBO;
import DTOS.CotizacionDTO;
import DTOS.DetalleCotizacionDTO;
import DTOS.MercanciaDTO;
import DTOS.PropuestaOperativaDTO;
import DTOS.SolicitudTransporteDTO;
import java.time.LocalDate;
import java.util.UUID;
import java.util.logging.Logger;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author tolan
 */
    class GestorCotizacion {
        
    private static final Logger LOG = Logger.getLogger(GestorCotizacion.class.getName());    

    public static final String ESTADO_VIGENTE = "VIGENTE";
    public static final String PRINCIPAL = "PRINCIPAL";
    public static final String ADICIONAL = "ADICIONAL";
    public static final String OPCIONAL = "OPCIONAL";

    // tarifas de referencia
    private static final double TASA_IVA = 0.16;
    private static final double PRECIO_DIESEL_LITRO = 95.0;
    private static final double CONSUMO_LITROS_POR_KM = 0.32;
    private static final double COSTO_HORA_TRAYECTO = 1333.0;
    private static final double KM_POR_CASETA = 80.0;
    private static final double COSTO_CASETA = 400.0;
    private static final double COSTO_POR_KG = 125.0;
    private static final double VELOCIDAD_PROMEDIO_KMH = 60.0;
    private static final Pattern NUMERO = Pattern.compile("(\\d+(?:[.,]\\d+)?)");

    private final ICotizacionBO cotizacionBO;

    // datos de la cotización en curso
    private CotizacionDTO cotizacion;
    private double pesoTotal;
    private double subtotal;

    public GestorCotizacion() {
        this.cotizacionBO = FabricaBO.crearCotizacionBO();
    }

    public CotizacionDTO generarCotizacion(SolicitudTransporteDTO solicitud) {
        if (solicitud == null || solicitud.getMercancias().isEmpty()) {
            throw new IllegalArgumentException("Solicitud inválida");
        }
        PropuestaOperativaDTO propuesta = solicitud.getPropuesta();
        if (propuesta == null || propuesta.getDistanciaEstimada() <= 0) {
            throw new IllegalArgumentException("Propuesta inválida");
        }

        crearCotizacion(solicitud);
        double distancia = propuesta.getDistanciaEstimada();
        double horas = obtenerHoras(propuesta.getTiempoEstimado(), distancia);
        pesoTotal = 0;
        for (MercanciaDTO mercancia : solicitud.getMercancias()) {
            sumarPeso(mercancia);
        }
        agregarConceptosPrincipales(distancia, horas, pesoTotal);
        agregarServiciosAdicionales();
        if (propuesta.isRequiereSeguroCarga()) {
            agregarServiciosOpcionales();
        }
        subtotal = 0;
        for (DetalleCotizacionDTO detalle : cotizacion.getDetalles()) {
            sumarImporte(detalle);
        }
        calcularTotales(redondear(subtotal), 0.0, TASA_IVA);
        LOG.info("Cotización generada para " + solicitud.getFolio() + ": " + cotizacion.getDetalles().size()
                + " concepto(s), total $" + String.format("%,.2f", cotizacion.getTotal()) + " MXN");
        return cotizacion;
    }

    private void crearCotizacion(SolicitudTransporteDTO solicitud) {
        cotizacion = new CotizacionDTO();
        cotizacion.setIdCotizacion("COT-" + UUID.randomUUID().toString().substring(0, 6).toUpperCase());
        cotizacion.setFechaEmision(LocalDate.now());
        cotizacion.setEstado(ESTADO_VIGENTE);
    }

    // toma las horas del texto de la propuesta (ej. "4.5 Hrs"); si no hay número, las calcula con la distancia
    private double obtenerHoras(String tiempoEstimado, double distancia) {
        if (tiempoEstimado != null) {
            Matcher m = NUMERO.matcher(tiempoEstimado);
            if (m.find()) {
                return Double.parseDouble(m.group(1).replace(',', '.'));
            }
        }
        return distancia / VELOCIDAD_PROMEDIO_KMH;
    }

    private void sumarPeso(MercanciaDTO mercancia) {
        pesoTotal += mercancia.getPeso() * mercancia.getCantidad();
    }

    private void agregarConceptosPrincipales(double distancia, double horas, double pesoTotal) {
        double litros = distancia * CONSUMO_LITROS_POR_KM;
        agregarDetalle("Gasolina Para La Unidad (" + Math.round(litros) + "L Diesel)", PRINCIPAL, PRECIO_DIESEL_LITRO, litros);
        agregarDetalle("Tiempo de Trayecto (" + formatear(horas) + " hrs)", PRINCIPAL, COSTO_HORA_TRAYECTO, horas);
        int casetas = Math.max(1, (int) (distancia / KM_POR_CASETA));
        agregarDetalle("Casetas de cobro + Aduana (" + casetas + "×" + (int) COSTO_CASETA + ")", PRINCIPAL, COSTO_CASETA, casetas);
        agregarDetalle("Carga de mercancía (" + (int) pesoTotal + " kg)", PRINCIPAL, COSTO_POR_KG, pesoTotal);
    }

    // servicio obligatorio: siempre se cobra
    private void agregarServiciosAdicionales() {
        agregarDetalle("Maniobra Especial de Carga", ADICIONAL, 1800.0, 1);
    }

    // servicio opcional: solo si el cliente pidió el seguro
    private void agregarServiciosOpcionales() {
        agregarDetalle("Seguro Adicional de Carga", OPCIONAL, 2200.0, 1);
    }

    private void sumarImporte(DetalleCotizacionDTO detalle) {
        subtotal += detalle.getImporte();
    }

    private void calcularTotales(double subtotal, double descuento, double tasaIva) {
        double iva = redondear((subtotal - descuento) * tasaIva);
        cotizacion.setSubtotal(subtotal);
        cotizacion.setDescuento(descuento);
        cotizacion.setIva(iva);
        cotizacion.setTotal(redondear(subtotal - descuento + iva));
    }

    private void agregarDetalle(String descripcion, String tipo, double precioUnitario, double cantidad) {
        String id = String.format("DET-%02d", cotizacion.getDetalles().size() + 1);
        cotizacion.getDetalles().add(new DetalleCotizacionDTO(id, descripcion, tipo, precioUnitario,
                redondear(precioUnitario * cantidad)));
    }

    private String formatear(double horas) {
        return horas == Math.rint(horas) ? String.valueOf((int) horas) : String.valueOf(horas);
    }

    private double redondear(double valor) {
        return Math.round(valor * 100.0) / 100.0;
    }
}
