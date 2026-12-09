package br.com.loja.config;
import java.nio.charset.StandardCharsets;
import java.security.*;

public class PasswordUtil {
    public static String hash(String senha) {
        try {
            byte[] b = MessageDigest.getInstance("SHA-256").digest(senha.getBytes(StandardCharsets.UTF_8));
            StringBuilder s = new StringBuilder();
            for (byte x : b) s.append(String.format("%02x", x));
            return s.toString();
        } catch (NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }
}
