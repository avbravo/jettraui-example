/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package fish.payara.security;

import com.jettraui.ui.core.WebComponent;
import com.jettraui.ui.jettra.JettraView;
import com.jettraui.ui.login.LoginViewWithRoles;
import jakarta.enterprise.context.RequestScoped;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.ws.rs.Path;
import java.util.List;

/**
 *
 * @author avbravo
 */
@Path("login-with-roles-view") // URL: /api/login-with-roles-view
@RequestScoped
public class LoginWithRolesJettraView extends JettraView {
    
    // Roles de ejemplo que se pasan al componente LoginViewWithRoles
    private static final List<String> AVAILABLE_ROLES = List.of("Admin", "Gerente", "Ventas", "Soporte");
    
    @Override
    protected String init() {
        System.out.println("\t Test-1");
        // El endpoint de autenticación que procesará este formulario (se crea en AuthResourceWithRoles.java)
        String loginEndpoint = "/api/auth-with-roles/login-roles-submit"; 
        System.out.println("\t Test-2");
        // Se usa el componente LoginViewWithRoles para generar el HTML con el select de roles
        return new LoginViewWithRoles(loginEndpoint, AVAILABLE_ROLES)
                     .render(); 
    }
    
    @Override
    protected WebComponent content(HttpServletRequest request) {
        // No se usa en esta vista (solo se usa en vistas que heredan de DashboardLayout)
        return null; 
    }
    
    @Override
    protected String javaScriptCode() {
        // No se requiere JavaScript adicional aquí
        return ""; 
    }
}