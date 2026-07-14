package com.projecte.configuracio.daos.servei;

import org.mindrot.jbcrypt.BCrypt;
import org.springframework.stereotype.Service;

@Service
public class ContrassenyaServei {
    public static String hash(String contrassenya) {
        return BCrypt.hashpw(contrassenya, BCrypt.gensalt());
    }

    public static boolean verificar(String contrassenya, String hash) {
        return BCrypt.checkpw(contrassenya, hash);
    }
}
