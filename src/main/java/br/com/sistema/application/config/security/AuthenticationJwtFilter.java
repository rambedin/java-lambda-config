package br.com.sistema.application.config.security;

import br.com.sistema.domain.models.Usuario;
import lombok.extern.log4j.Log4j2;

import org.jose4j.json.internal.json_simple.JSONArray;
import org.jose4j.json.internal.json_simple.JSONObject;
import org.jose4j.json.internal.json_simple.parser.JSONParser;
import org.jose4j.json.internal.json_simple.parser.ParseException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.util.StringUtils;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.*;

@Log4j2
@Component
public class AuthenticationJwtFilter extends OncePerRequestFilter {

    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain) throws ServletException, IOException {

        String jwtToken = this.getTokenHeader(httpServletRequest);
        try{
            Usuario usuario = getUsuario(jwtToken);
            log.info(jwtToken);

            UsernamePasswordAuthenticationToken authentication =
                    new UsernamePasswordAuthenticationToken(usuario, null, UserDetailsImpl.build(usuario).getAuthorities());

            authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpServletRequest));

            SecurityContextHolder.getContext().setAuthentication(authentication);
        }
        catch (Exception e){
            log.error("Nao foi possivel setar a authenticação do usuario: {}", e.getMessage());
        }

        filterChain.doFilter(httpServletRequest, httpServletResponse);
    }

    private Usuario getUsuario(String token){
        Base64.Decoder decoder = Base64.getUrlDecoder();
        String[] chunks = token.split("\\.");
        JSONParser parser = new JSONParser();
        try{
            JSONObject payload = (JSONObject) parser.parse(new String(decoder.decode(chunks[1])));
            Object grupos = payload.get("grupos");
            return Usuario.builder()
                    .funcional((String) payload.get("sub"))
                    .gruposAcesso(this.getAuthority(grupos))
                    .build();
        }
        catch (ParseException pe){
            pe.printStackTrace();
        }
        return null;
    }

    private String[] getAuthority(Object groups){

        if(groups instanceof JSONArray){
            JSONArray jsonArray = new JSONArray((Collection) groups);
            List<String> grupos = new ArrayList<>();
            for(int i = 0; i < jsonArray.size(); i++){
                grupos.add((String) jsonArray.get(i));
            }
            return grupos.toArray(new String[0]);
        }

        if(groups instanceof String){
            return new String[]{(String) groups};
        }

        return new String[]{"SEM-GRUPO"};
    }

    private String getTokenHeader(HttpServletRequest request){
        String header = request.getHeader("Authorization");
        if(StringUtils.hasText(header) && header.startsWith("Bearer ")){
            return header.substring(7, header.length());
        }
        return null;
    }


}
