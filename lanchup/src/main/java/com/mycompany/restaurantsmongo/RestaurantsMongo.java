/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.restaurantsmongo;

import com.mongodb.client.*;
import com.mongodb.client.model.*;
import config.Config;
import daos.InstructorController;
import daos.InstructorDAO;
import java.util.ArrayList;
import java.util.Arrays;
import models.Instructor;
import org.bson.Document;
import org.bson.conversions.Bson;
import org.bson.types.ObjectId;

/**
 *
 * @author marki
 */
public class RestaurantsMongo {

    public static void main(String[] args) {
        Config.getInstance();

            InstructorDAO dao = new InstructorDAO();

            Instructor instructor = new Instructor();
            instructor.setName("Carlos juan");
            instructor.setCorreo("carlosJuan@correo.com");
            
            dao.create(instructor);
            System.out.println("id: " + instructor.getId());

            ObjectId id = instructor.getId();
            Instructor encontrado = dao.findById(id);
            System.out.println("Leido: " + encontrado.getName());

            encontrado.setName("Carlos juan segundo");
            dao.update(id, encontrado);
            System.out.println("nombre:" + encontrado.getName());

            System.out.println("Listando todos:");
            for (Instructor i : dao.findAll()) {
                System.out.println(i.getName() + " - " + i.getCorreo());
            }

            dao.delete(id);
            System.out.println("ID del eliminado: " + id);
    }
    
}
