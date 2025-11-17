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
@Path("auth-with-roles")
@RequestScoped
public class AuthResourceWithRoles {

    @Context
    HttpServletRequest request;
    
    private static final String DASHBOARD_VIEW = "/api/dashboard-view";

    /**
     * Procesamiento del formulario de login que incluye la selección de Rol.
     * Endpoint: POST /api/auth-with-roles/login-roles-submit
     */
    @POST
    @Path("login-roles-submit")
    @Consumes(MediaType.APPLICATION_FORM_URLENCODED)
    public Response submitLoginWithRoles(
            @FormParam("username") String username,
            @FormParam("password") String password,
            @FormParam("userRol") String userRol) {

        // --- Lógica de Negocio y Seguridad ---
        System.out.println("--- Intentando Login con Rol ---");
        System.out.println("Usuario: " + username);
        System.out.println("Rol Seleccionado: " + userRol);
        
        // Credenciales de prueba: demo/123
        if ("demo".equals(username) && "123".equals(password)) {
            
            // 1. Crear y guardar el Mock de Sesión
            JettraModelSession session = new JettraModelSession();
            session.setUsername(username);
            // IMPORTANTE: Establecer el rol seleccionado por el usuario.
            session.setUserRol(userRol); 
            
            // Asigna la sesión
            request.getSession().setAttribute("webModelSession", session);

            System.out.println("Login con rol exitoso. Redirigiendo a Dashboard.");

            // 2. Redirección al Dashboard
            try {
                // Patrón POST/Redirect/GET (HTTP 303)
                return Response.seeOther(new URI(DASHBOARD_VIEW)).build();
            } catch (Exception e) {
                return Response.serverError().entity("Error al redirigir después del login con rol.").build();
            }
        } else {
            // Simulación de error (redirige a la vista de login con roles para que intente de nuevo)
            System.out.println("Login fallido.");
            try {
                return Response.seeOther(new URI("/api/login-with-roles-view")).build(); 
            } catch (Exception e) {
                 return Response.serverError().entity("Credenciales inválidas, error al redirigir.").build();
            }
        }
    }
}