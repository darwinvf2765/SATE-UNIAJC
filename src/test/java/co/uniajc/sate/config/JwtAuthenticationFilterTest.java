package co.uniajc.sate.config;

import co.uniajc.sate.service.JwtService;
import io.jsonwebtoken.MalformedJwtException;
import jakarta.servlet.FilterChain;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.mock.web.MockHttpServletResponse;
import org.springframework.security.core.context.SecurityContextHolder;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class JwtAuthenticationFilterTest {

    @BeforeEach
    void prepararContexto() {
        SecurityContextHolder.clearContext();
    }

    @AfterEach
    void limpiarContexto() {
        SecurityContextHolder.clearContext();
    }

    @Test
    void debeContinuarSinAutenticarCuandoTokenEsInvalido() throws Exception {
        // Arrange
        JwtService jwtService = mock(JwtService.class);
        JwtAuthenticationFilter filtro = new JwtAuthenticationFilter(jwtService);
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);
        request.addHeader("Authorization", "Bearer invalido");
        when(jwtService.extraerEmail("invalido"))
                .thenThrow(new MalformedJwtException("Token inválido"));

        // Act
        filtro.doFilterInternal(request, response, chain);

        // Assert
        assertNull(SecurityContextHolder.getContext().getAuthentication());
        verify(chain).doFilter(request, response);
    }

    @Test
    void debePropagarErroresInesperados() throws Exception {
        // Arrange
        JwtService jwtService = mock(JwtService.class);
        JwtAuthenticationFilter filtro = new JwtAuthenticationFilter(jwtService);
        MockHttpServletRequest request = new MockHttpServletRequest();
        MockHttpServletResponse response = new MockHttpServletResponse();
        FilterChain chain = mock(FilterChain.class);
        request.addHeader("Authorization", "Bearer prueba");
        when(jwtService.extraerEmail("prueba"))
                .thenThrow(new IllegalStateException("Error inesperado"));

        // Act y Assert
        assertThrows(IllegalStateException.class,
                () -> filtro.doFilterInternal(request, response, chain));
        verifyNoInteractions(chain);
    }
}
