/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fish.payara.security;

import com.jettraui.ui.model.JettraModelSession;
import jakarta.enterprise.context.RequestScoped;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Consumes;
import jakarta.ws.rs.FormParam;
import jakarta.ws.rs.POST;
import jakarta.ws.rs.Path;
import jakarta.ws.rs.core.Context;
import jakarta.ws.rs.core.MediaType;
import jakarta.ws.rs.core.Response;
import java.net.URI;

/**
 *
 * @author avbravo
 */
@Path("auth")
@RequestScoped
public class AuthResource {
    
@Context
    HttpServletRequest request;
    
    private static final String DASHBOARD_VIEW = "/api/dashboard-view";

    /**
     * Simula el procesamiento del formulario de login.
     * Endpoint: POST /api/auth/login-submit
     */
    @POST
    @Path("login-submit")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response submitLogin(
            @FormParam("username") String username,
            @FormParam("password") String password) {

        // --- Lógica de Negocio y Seguridad ---
        System.out.println("--- Intentando Login ---");
        System.out.println("Usuario: " + username);
        
        // Simulación de éxito de autenticación
        if ("demo".equals(username) && "123".equals(password)) {
            
            // 1. Crear y guardar el Mock de Sesión
            JettraModelSession session = new JettraModelSession();
            session.setUsername(username);
            session.setUserRol("Desarrollador");
            
            // En una aplicación real, se usaría un mecanismo de seguridad de Jakarta EE.
            request.getSession().setAttribute("webModelSession", session);

            System.out.println("Login exitoso. Redirigiendo a Dashboard.");

            // 2. Redirección al Dashboard
            try {
                // Patrón POST/Redirect/GET (HTTP 303)
                return Response.seeOther(new URI(DASHBOARD_VIEW)).build();
            } catch (Exception e) {
                return Response.serverError().entity("Error al redirigir después del login.").build();
            }
        } else {
            // Simulación de error
            System.out.println("Login fallido.");
            // En un entorno real, se redirigiría con un mensaje de error a la misma vista de login.
            try {
                return Response.seeOther(new URI("/api/login-view")).build(); 
            } catch (Exception e) {
                 return Response.serverError().entity("Credenciales inválidas, error al redirigir.").build();
            }
        }
    }
    
    /**
     * Endpoint simulado para cerrar sesión.
     * Endpoint: GET /api/auth/logout
     */
    @Path("logout")
    public Response logout() {
        System.out.println("Cierre de sesión simulado.");
        request.getSession().invalidate(); // Invalida la sesión
        try {
            return Response.seeOther(new URI("/api/login-view")).build();
        } catch (Exception e) {
            return Response.serverError().entity("Error al redirigir después del logout.").build();
        }
    }
}
