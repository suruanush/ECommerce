@Component
public class JwtUtil {
    String secret = "secret";

    public String generate(String username) {
        return Jwts.builder().setSubject(username)
                .signWith(SignatureAlgorithm.HS256, secret)
                .compact();
    }

    public String getUser(String token) {
        return Jwts.parser().setSigningKey(secret)
                .parseClaimsJws(token).getBody().getSubject();
    }
}