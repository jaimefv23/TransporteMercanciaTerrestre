package Arranque;

import Control.ControlMercanciaTerrestre;
import Coordinador.CoordinadorAplicacion;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.logging.FileHandler;
import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.LogRecord;
import java.util.logging.Logger;
import java.util.logging.StreamHandler;
import javax.swing.SwingUtilities;


/**
 *
 * @author Jaime
 */
public class Iniciar {

    private static final Logger LOG = Logger.getLogger(Iniciar.class.getName());

    public static void main(String[] args) {
        configurarLogs();
        LOG.info("Iniciando Transporte Terrestre de Mercancías");
        SwingUtilities.invokeLater(() -> {
            CoordinadorAplicacion coordinador = new CoordinadorAplicacion();
            ControlMercanciaTerrestre control = new ControlMercanciaTerrestre(coordinador);
            coordinador.setControlParaVistas(control);
            coordinador.mostrarInicioSesion();
        });
    }

    /**
     * Configura la bitácora (java.util.logging) de todo el sistema en un solo lugar!!
     * se muestra en la consola y también se guarda en TransporteMercanciaTerrestre/bitacora.log
     */
    private static void configurarLogs() {
        Logger raiz = Logger.getLogger("");
        for (Handler h : raiz.getHandlers()) {
            raiz.removeHandler(h);
        }
        Formatter formato = new Formatter() {
            private final DateTimeFormatter fecha = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");

            @Override
            public String format(LogRecord registro) {
                String nombre = registro.getLoggerName() == null ? "" : registro.getLoggerName();
                String clase = nombre.substring(nombre.lastIndexOf('.') + 1);
                String texto = String.format("[%s] %-7s %-26s %s%n",
                        fecha.format(LocalDateTime.ofInstant(registro.getInstant(), ZoneId.systemDefault())),
                        registro.getLevel().getName(), clase, formatMessage(registro));
                if (registro.getThrown() != null) {
                    texto += "        causa: " + registro.getThrown() + System.lineSeparator();
                }
                return texto;
            }
        };
        StreamHandler consola = new StreamHandler(System.out, formato) {
            @Override
            public synchronized void publish(LogRecord registro) {
                super.publish(registro);
                flush();
            }
        };
        raiz.addHandler(consola);
        try {
            Path carpeta = Paths.get(System.getProperty("user.home"), "TransporteMercanciaTerrestre");
            Files.createDirectories(carpeta);
            FileHandler archivo = new FileHandler(carpeta.resolve("bitacora.log").toString(), true);
            archivo.setEncoding("UTF-8");
            archivo.setFormatter(formato);
            raiz.addHandler(archivo);
        } catch (IOException e) {
            LOG.warning("No se pudo crear el archivo de bitácora: " + e.getMessage());
        }
    }
}
