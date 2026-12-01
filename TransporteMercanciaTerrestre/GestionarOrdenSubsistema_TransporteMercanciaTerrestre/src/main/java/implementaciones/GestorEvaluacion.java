/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package implementaciones;

import BOs.FabricaBO;
import BOs.IEvaluacionTrasladoBO;
import BOs.ITipoUnidadBO;
import DTOS.EvaluacionTrasladoDTO;
import DTOS.MercanciaDTO;
import DTOS.SolicitudTransporteDTO;
import DTOS.TipoUnidadDTO;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.logging.Logger;

/**
 *
 * @author tolan
 */
    class GestorEvaluacion {
        
    private static final Logger LOG = Logger.getLogger(GestorEvaluacion.class.getName());

    public static final String VIABLE = "VIABLE";
    public static final String NO_VIABLE = "NO_VIABLE";

    private IEvaluacionTrasladoBO evaluacionBO;
    private ITipoUnidadBO tipoUnidadBO;

    // datos de la evaluación en curso
    private String folio;
    private List<String> problemas;
    private double pesoTotal;
    private double volumenTotal;
    private Set<String> condiciones;
    private int unidadesCompatibles;

    public GestorEvaluacion() {
        this.evaluacionBO = FabricaBO.crearEvaluacionTrasladoBO();
        this.tipoUnidadBO = FabricaBO.crearTipoUnidadBO();
    }

    public EvaluacionTrasladoDTO evaluarSolicitud(SolicitudTransporteDTO solicitud) {
        if (solicitud == null) {
            throw new IllegalArgumentException("Solicitud nula");
        }
        folio = solicitud.getFolio();
        validarDatosSolicitud(solicitud);

        pesoTotal = 0;
        volumenTotal = 0;
        condiciones = new LinkedHashSet<>();
        for (MercanciaDTO mercancia : solicitud.getMercancias()) {
            acumularPesoVolumenYCondiciones(mercancia);
        }

        List<TipoUnidadDTO> compatibles = new ArrayList<>();
        if (!solicitud.getMercancias().isEmpty()) {
            compatibles = tipoUnidadBO.consultarCompatibles(pesoTotal, volumenTotal, String.join(" / ", condiciones));
        }
        unidadesCompatibles = compatibles.size();

        String resultado = (problemas.isEmpty() && unidadesCompatibles > 0) ? VIABLE : NO_VIABLE;
        LOG.info("Evaluación de " + folio + ": " + resultado + " (peso " + pesoTotal + " kg, volumen "
                + volumenTotal + " m3, " + unidadesCompatibles + " unidad(es) compatibles)"
                + (problemas.isEmpty() ? "" : " problemas: " + problemas));
        return crearEvaluacion(resultado);
    }

    private void validarDatosSolicitud(SolicitudTransporteDTO solicitud) {
        problemas = new ArrayList<>();
        if (solicitud.getCliente() == null) {
            problemas.add("La solicitud no tiene cliente asignado.");
        }
        if (solicitud.getOrigen() == null || solicitud.getDestino() == null) {
            problemas.add("Falta el origen o el destino del traslado.");
        }
        if (solicitud.getFechaCarga() == null || solicitud.getFechaEntrega() == null) {
            problemas.add("Faltan las fechas de carga y/o entrega.");
        } else if (solicitud.getFechaEntrega().isBefore(solicitud.getFechaCarga())) {
            problemas.add("La fecha de entrega es anterior a la fecha de carga.");
        }
        if (solicitud.getMercancias().isEmpty()) {
            problemas.add("La solicitud no tiene mercancías registradas.");
        }
    }

    private void acumularPesoVolumenYCondiciones(MercanciaDTO mercancia) {
        pesoTotal += mercancia.getPeso() * mercancia.getCantidad();
        volumenTotal += mercancia.getLargo() * mercancia.getAncho() * mercancia.getAlto() * mercancia.getCantidad();
        String c = mercancia.getCondicionesEsp();
        if (c != null && !c.isBlank() && !c.trim().equalsIgnoreCase("Ninguna")) {
            condiciones.add(c.trim());
        }
    }

    private EvaluacionTrasladoDTO crearEvaluacion(String estado) {
        EvaluacionTrasladoDTO evaluacion = new EvaluacionTrasladoDTO();
        evaluacion.setIdEvaluacion("EV-" + folio);
        evaluacion.setFecha(LocalDate.now());
        evaluacion.setCapacidadMinima(pesoTotal);
        evaluacion.setCondicionEspecial(condiciones.isEmpty() ? "Ninguna" : String.join(" / ", condiciones));
        evaluacion.setEstado(estado);
        if (VIABLE.equals(estado)) {
            evaluacion.setObservaciones(String.format(Locale.US,
                    "Evaluación favorable. Peso total: %.2f kg, volumen total: %.2f m3. Unidades compatibles: %d.",
                    pesoTotal, volumenTotal, unidadesCompatibles));
        } else {
            if (unidadesCompatibles == 0) {
                problemas.add("Ningún tipo de unidad del catálogo soporta el peso, volumen o condiciones de la carga.");
            }
            evaluacion.setObservaciones(String.join(" ", problemas));
        }
        return evaluacion;
    }
}
