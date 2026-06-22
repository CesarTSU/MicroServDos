package Ev2MicroServ.MicroServDos.Service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Usuario;
import Ev2MicroServ.MicroServDos.Repository.UsuarioRepository;

@ExtendWith(MockitoExtension.class)
class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

 //prueba para buscar por id 
    @Test
    void testFindById_DeberiaRetornarUsuario() {

       //GIVEN 
        Usuario usuario = new Usuario();
        usuario.setIdUsuario(1);
        usuario.setUsername("cesar");
        usuario.setPassword("1234");
        usuario.setRol("ADMIN");

        when(usuarioRepository.findById(1))
                .thenReturn(Optional.of(usuario));

       //WHEN 
        Usuario resultado = usuarioService.findById(1);

      // THEN 
        assertNotNull(resultado);
        assertEquals("cesar", resultado.getUsername());

        verify(usuarioRepository).findById(1);
    }

  //prueba para guardar 
    @Test
    void testSave_DeberiaGuardarUsuario() {

        
        Usuario usuario = new Usuario();
        usuario.setUsername("juan");
        usuario.setPassword("abcd");
        usuario.setRol("USER");

        when(usuarioRepository.save(usuario)).thenReturn(usuario);

      
        Usuario resultado = usuarioService.save(usuario);

       
        assertNotNull(resultado);
        assertEquals("juan", resultado.getUsername());

        verify(usuarioRepository).save(usuario);
    }
//prueba para eliminar 
    @Test
    void testDeleteById_DeberiaEliminarUsuario() {

        
        doNothing().when(usuarioRepository).deleteById(1);

      
        usuarioService.deleteById(1);

       
        verify(usuarioRepository, times(1)).deleteById(1);
    }
}
