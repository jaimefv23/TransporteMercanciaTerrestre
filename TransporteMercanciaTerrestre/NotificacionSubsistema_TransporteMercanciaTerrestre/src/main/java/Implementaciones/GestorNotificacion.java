/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Implementaciones;

import DTOSInfraestructura.CorreoDTOInfraestructura;
import java.util.logging.Logger;
import java.util.regex.Pattern;

/**
 *
 * @author Jaime
 */
    class GestorNotificacion {
        
    private static final Logger LOG = Logger.getLogger(GestorNotificacion.class.getName());
    
    private static final Pattern FORMATO_CORREO = Pattern.compile("^[\\w.+-]+@[\\w-]+(\\.[\\w-]+)+$");

    // correo verificado en SendGrid desde el que se envían los recibos
    private static final String REMITENTE = System.getenv().getOrDefault("SENDGRID_REMITENTE", "no-reply@transportemercancia.com");

    private final APICorreo apiCorreo;

    public GestorNotificacion() {
        this.apiCorreo = new APICorreo();
    }

    public boolean enviarCorreo(CorreoDTOInfraestructura correo) {
        if (!validarCorreo(correo)) {
            LOG.warning("Correo no enviado: destinatario inválido ("
                    + (correo == null ? "sin datos" : correo.getDestinatario()) + ")");
            return false;
        }
        LOG.info("Enviando correo a " + correo.getDestinatario() + " | asunto: " + correo.getAsunto());
        String jsonCorreo = convertirAJSON(correo);
        return apiCorreo.enviarCorreo(jsonCorreo);
    }

    private boolean validarCorreo(CorreoDTOInfraestructura correo) {
        return correo != null
                && correo.getDestinatario() != null
                && FORMATO_CORREO.matcher(correo.getDestinatario().trim()).matches();
    }

    
     // arma el JSON de SendGrid (POST /v3/mail/send) !!!!
     
    private String convertirAJSON(CorreoDTOInfraestructura correo) {
        String[] valores = {correo.getDestinatario().trim(), REMITENTE,
            correo.getAsunto() == null ? "" : correo.getAsunto(),
            correo.getMensaje() == null ? "" : correo.getMensaje()};
        for (int i = 0; i < valores.length; i++) {
            valores[i] = valores[i].replace("\\", "\\\\").replace("\"", "\\\"")
                    .replace("\r", "\\r").replace("\n", "\\n").replace("\t", "\\t");
        }
        return "{\"personalizations\":[{\"to\":[{\"email\":\"" + valores[0] + "\"}]}],"
                + "\"from\":{\"email\":\"" + valores[1] + "\"},"
                + "\"subject\":\"" + valores[2] + "\","
                + "\"content\":[{\"type\":\"text/plain\",\"value\":\"" + valores[3] + "\"}]}";
    }
}
