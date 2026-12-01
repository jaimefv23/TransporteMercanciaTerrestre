/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Servidor;

import com.sun.net.httpserver.HttpExchange;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/**
 *
 * @author Jaime
 */
    class CorreoFake {
    
    private static final Pattern PARA = Pattern.compile(
            "\"to\"\\s*:\\s*\\[\\s*\\{[^}]*\"email\"\\s*:\\s*\"([^\"]*)\"");
    private static final Pattern ASUNTO = Pattern.compile("\"subject\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");
    private static final Pattern CONTENIDO = Pattern.compile("\"value\"\\s*:\\s*\"((?:[^\"\\\\]|\\\\.)*)\"");

    private int enviados = 0;

    /** POST /v3/mail/send */
    void enviarCorreo(HttpExchange intercambio) throws IOException {
        if (!"POST".equalsIgnoreCase(intercambio.getRequestMethod())) {
            RutasFake.responder(intercambio, 405, "{\"error\":\"Método no permitido\"}");
            return;
        }
        String cuerpo = new String(intercambio.getRequestBody().readAllBytes(), StandardCharsets.UTF_8);
        String para = buscar(PARA, cuerpo);
        if (para.isEmpty()) {
            RutasFake.responder(intercambio, 400, "{\"errors\":[{\"message\":\"Falta el destinatario\"}]}");
            return;
        }
        enviados++;
        System.out.println("========== [CORREO] #" + enviados + " ==========");
        System.out.println("Para:   " + para);
        System.out.println("Asunto: " + desescapar(buscar(ASUNTO, cuerpo)));
        System.out.println(desescapar(buscar(CONTENIDO, cuerpo)));
        System.out.println("=====================================");
        intercambio.getResponseHeaders().set("X-Message-Id", "fake-" + enviados);
        RutasFake.responder(intercambio, 202, "");
    }

    private String buscar(Pattern patron, String texto) {
        Matcher m = patron.matcher(texto);
        return m.find() ? m.group(1) : "";
    }

    private String desescapar(String texto) {
        return texto.replace("\\n", "\n").replace("\\r", "").replace("\\t", "\t")
                .replace("\\\"", "\"").replace("\\/", "/").replace("\\\\", "\\");
    }
}
