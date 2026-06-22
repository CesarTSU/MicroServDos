package Ev2MicroServ.MicroServDos.Service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Inventario;
import Ev2MicroServ.MicroServDos.Repository.InventarioRepository;

@ExtendWith(MockitoExtension.class)
class InventarioServiceTest {

    @Mock
    private InventarioRepository inventarioRepository;

    @InjectMocks
    private InventarioService inventarioService;

    //prueba para listar inventario 
    @Test
    void testListarTodo_DeberiaRetornarLista() {

       //GIVEN 
        Inventario inventario = new Inventario();
        inventario.setDisponibilidad("Disponible");

        when(inventarioRepository.findAll())
                .thenReturn(Arrays.asList(inventario));

       //WHEN 
        List<Inventario> resultado = inventarioService.listarTodo();

        //THEN 
        assertNotNull(resultado);
        assertEquals(1, resultado.size());

        verify(inventarioRepository).findAll();
    }

  // prueba para retornar lista vacia 
    @Test
    void testListarTodo_DeberiaRetornarListaVacia() {

        
        when(inventarioRepository.findAll())
                .thenReturn(Collections.emptyList());

      
        List<Inventario> resultado = inventarioService.listarTodo();

      
        assertTrue(resultado.isEmpty());

        verify(inventarioRepository).findAll();
    }
}
