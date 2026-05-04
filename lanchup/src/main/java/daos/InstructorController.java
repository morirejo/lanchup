/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import java.util.List;
import models.Instructor;
import org.bson.types.ObjectId;

/**
 *
 * @author MoriTejo
 */
public class InstructorController {
    private final InstructorDAO dao = new InstructorDAO();

    public void registrar(Instructor i) { 
        dao.create(i); 
    }
    
    public List<Instructor> listarTodos() {
        return dao.findAll(); 
    }
    
    public void eliminar(ObjectId id) { 
        dao.delete(id); 
    }
}
