/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Interface.java to edit this template
 */
package daos;

import java.util.List;
import models.Instructor;
import org.bson.types.ObjectId;

/**
 *
 * @author MoriTejo
 */
public interface IInstructorDAO {
    void create(Instructor i);
    Instructor findById(ObjectId id);
    List<Instructor> findAll();
    void update(ObjectId id, Instructor i);
    void delete(ObjectId id);
    
}
