package com.gamardo.tarefas.db;

import com.mongodb.ConnectionString;
import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.Document;

import java.io.IOException;
import java.io.InputStream;
import java.util.Properties;

public class Mongo {

    private static final String PROPS = "/application.properties";

    private static Properties load() {
        try (InputStream in = Mongo.class.getResourceAsStream(PROPS)) {
            if (in == null) throw new RuntimeException("application.properties no encontrado");
            Properties p = new Properties();
            p.load(in);
            return p;
        } catch (IOException e) {
            throw new RuntimeException("Error leyendo configuración: " + e.getMessage(), e);
        }
    }

    public static MongoClient client() {
        Properties p = load();
        String uri = p.getProperty("mongo.uri", "mongodb://localhost:27017");
        return MongoClients.create(new ConnectionString(uri));
    }

    public static MongoDatabase database(MongoClient client) {
        Properties p = load();
        String db = p.getProperty("mongo.db", "tarefas_db");
        return client.getDatabase(db);
    }

    public static MongoCollection<Document> collection(MongoDatabase db) {
        Properties p = load();
        String col = p.getProperty("mongo.collection", "tarefas");
        return db.getCollection(col);
    }
}
