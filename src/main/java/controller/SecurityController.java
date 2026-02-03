package controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api")
public class SecurityController {

    @GetMapping("/public/hello")
    public String publicVibe() {
        return "Conexión establecida. Este endpoint es público y no requiere token.";
    }

    @GetMapping("/private/secure-data")
    public String privateVibe() {
        return "Acceso autorizado. Has superado la validación de Spring Security y JWT. ";
    }
}
