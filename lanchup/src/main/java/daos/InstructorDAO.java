/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package daos;

import com.mongodb.client.MongoCollection;
import com.mongodb.client.model.Filters;
import config.Config;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import models.Instructor;
import org.bson.types.ObjectId;

/**
 *
 * @author MoriTejo
 */
public class InstructorDAO implements IInstructorDAO{
    private final MongoCollection<Instructor> coll;

    public InstructorDAO() {
        this.coll = Config.getInstance().getCollection("instructors", Instructor.class);
    }

    @Override
    public void create(Instructor i) {
        i.setId(new ObjectId());
        i.setCreadoEn(new Date());
        coll.insertOne(i);
    }

    @Override
    public Instructor findById(ObjectId id) {
        return coll.find(Filters.eq("_id", id)).first();
    }

    @Override
    public List<Instructor> findAll() {
        return coll.find().into(new ArrayList<>());
    }

    @Override
    public void update(ObjectId id, Instructor i) {
        coll.replaceOne(Filters.eq("_id", id), i);
    }

    @Override
    public void delete(ObjectId id) {
        coll.deleteOne(Filters.eq("_id", id));
    }
}
