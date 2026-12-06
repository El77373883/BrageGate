package com.bragegate.auth;

public class AuthenticationManager {

    public enum AuthStatus {
        NOT_IMPLEMENTED,
        AUTHENTICATED,
        REJECTED
    }

    public AuthStatus authenticateJava(String username) {
        // La autenticación oficial de Microsoft todavía no está implementada.
        return AuthStatus.NOT_IMPLEMENTED;
    }

    public AuthStatus authenticateBedrock(String identityData) {
        // No se aceptan identidades sin validar.
        return AuthStatus.NOT_IMPLEMENTED;
    }
}
