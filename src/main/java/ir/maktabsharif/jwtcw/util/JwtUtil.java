package ir.maktabsharif.jwtcw.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import java.util.Date;

@Component
public class JwtUtil {
    public static final String KEY = "my-$tr@ng-$ecret-Key-Bla-Bla-Bla-Alo-Meow";

    public String generateToken(String username){
        return Jwts.builder()
                .subject(username)
                .issuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() * 1000 * 60 * 30))//half hour
                .signWith(Keys.hmacShaKeyFor(KEY.getBytes()), SignatureAlgorithm.HS256)
                .compact();
    }

    public String extractUsername(String token){
        return Jwts.parser()
                .setSigningKey(KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getSubject();
    }

    public boolean validateToken(String token, UserDetails userDetails){
        return (extractUsername(token).equals(userDetails.getUsername()) && !isExpired(token));
    }

    private boolean isExpired(String token) {
        Date expiredDate = Jwts.parser()
                .setSigningKey(KEY.getBytes())
                .build()
                .parseClaimsJws(token)
                .getBody()
                .getExpiration();
        return expiredDate.before(new Date());
    }

}
