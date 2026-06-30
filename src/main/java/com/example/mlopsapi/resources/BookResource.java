/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.example.mlopsapi.resources;

import com.example.mlopsapi.dao.BookDAO;
import com.example.mlopsapi.model.Book;
import java.util.List;
import javax.ws.rs.GET;
import javax.ws.rs.POST;
import javax.ws.rs.Consumes;
import javax.ws.rs.core.Response;
import javax.ws.rs.Path;
import javax.ws.rs.Produces;
import javax.ws.rs.core.MediaType;

@Path("/books")
public class BookResource {

    private BookDAO dao = new BookDAO();

    @GET
    @Produces(MediaType.APPLICATION_JSON)
    public List<Book> getBooks() {
        return dao.getAllBooks();
    }
    
@POST
@Consumes(MediaType.APPLICATION_JSON)
public Response addBook(Book book) {
    dao.getAllBooks().add(book);
    return Response.status(Response.Status.CREATED).build();
}
}

