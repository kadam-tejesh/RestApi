package com.example.rest;

import jakarta.ws.rs.*;
import jakarta.ws.rs.core.MediaType;
import java.util.*;

@Path("aliens")
public class AlienResources {

    AlienRepo repo = new AlienRepo();

    @GET
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public List<Alien> getAliens(){
        return repo.getAliens();
    }

    @GET
    @Path("{marks}")
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Alien getAlien(@PathParam("marks") int marks){
        return repo.getAlien(marks);
    }

    @POST
    @Path("a")
    @Consumes({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    @Produces({MediaType.APPLICATION_JSON, MediaType.APPLICATION_XML})
    public Alien createAlien(Alien a){
        repo.create(a);
        System.out.println(a.toString());
        return a;
    }

    @PUT
    @Path("update")
    @Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    public Alien updateAlien(Alien a){
        Alien x=repo.getAlien(a.getMarks());
        if(x==null)
            repo.create(a);
        else
            repo.update(a);
        System.out.println(a.toString());
        return a;
    }

    @DELETE
    @Path("delete")
    @Consumes({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    @Produces({MediaType.APPLICATION_XML,MediaType.APPLICATION_JSON})
    public Alien deleteAlien(Alien a){
        Alien x=repo.getAlien(a.getMarks());
        if(x!=null)
            repo.delete(a);
        else
            System.out.println("record not found");
        return a;
    }
}

