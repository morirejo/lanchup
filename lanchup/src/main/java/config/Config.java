/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package config;

import com.mongodb.client.MongoClient;
import com.mongodb.client.MongoClients;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.codecs.configuration.CodecRegistries;
import org.bson.codecs.configuration.CodecRegistry;
import org.bson.codecs.pojo.PojoCodecProvider;

/**
 *
 * @author MoriTejo
 */
public class Config {
    private static Config instance;
    private final MongoDatabase db;

    private Config() {
        CodecRegistry pojoCodecRegistry = CodecRegistries.fromRegistries(
                com.mongodb.MongoClientSettings.getDefaultCodecRegistry(),
                CodecRegistries.fromProviders(PojoCodecProvider.builder().automatic(true).build()));
        MongoClient client = MongoClients.create("mongodb://localhost:27017");
        this.db = client.getDatabase("LearnUp").withCodecRegistry(pojoCodecRegistry);
    }

    public static Config getInstance() {
        if (instance == null) instance = new Config();
        return instance;
    }

    public <T> MongoCollection<T> getCollection(String name, Class<T> clazz) {
        return db.getCollection(name, clazz);
    }
}