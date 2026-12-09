/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package Conexion;

import Interfaces.IConexion;
import com.mongodb.ConnectionString;
import com.mongodb.MongoClientSettings;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoDatabase;
import java.util.concurrent.TimeUnit;
import static org.bson.codecs.configuration.CodecRegistries.fromProviders;
import static org.bson.codecs.configuration.CodecRegistries.fromRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

/**
 *
 * @author tolan
 */
public class Conexion implements IConexion {

    private static final String URL = "mongodb://localhost:27017";
    private static final String NOMBRE_BD = "bda_transporte";

    private static MongoClient cliente;
    private static MongoDatabase baseDatos;

    @Override
    public MongoDatabase conexion() {
        return obtenerBaseDatos();
    }

    private static synchronized MongoDatabase obtenerBaseDatos() {
        if (baseDatos == null) {
            CodecRegistry pojoCodecRegistry = fromProviders(PojoCodecProvider.builder().automatic(true).build());
            CodecRegistry codecRegistry = fromRegistries(MongoClientSettings.getDefaultCodecRegistry(), pojoCodecRegistry);

            MongoClientSettings settings = MongoClientSettings.builder()
                    .applyConnectionString(new ConnectionString(URL))
                    .codecRegistry(codecRegistry)
                    .applyToClusterSettings(b -> b.serverSelectionTimeout(5, TimeUnit.SECONDS))
                    .build();

            cliente = MongoClients.create(settings);
            baseDatos = cliente.getDatabase(NOMBRE_BD);

            Runtime.getRuntime().addShutdownHook(new Thread(Conexion::cerrar));
        }
        return baseDatos;
    }

    public static synchronized void cerrar() {
        if (cliente != null) {
            cliente.close();
            cliente = null;
            baseDatos = null;
        }
    }
}
