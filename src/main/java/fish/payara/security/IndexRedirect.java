/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fish.payara.security;

import jakarta.enterprise.context.RequestScoped;
import jakarta.ws.rs.GET;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Response;
import java.net.URI;

/**
 *
 * @author avbravo
 */
@Path("/")
@RequestScoped
public class IndexRedirect {

    @GET
    public Response redirectToLogin() {
        try {
            // Redirige al recurso JAX-RS que genera la vista de login
            return Response.seeOther(new URI("/api/login-view")).build();
        } catch (Exception e) {
            return Response.serverError().entity("Error al redirigir.").build();
        }
    }
}
