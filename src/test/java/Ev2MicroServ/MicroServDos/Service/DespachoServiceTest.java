package Ev2MicroServ.MicroServDos.Service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Despacho;
import Ev2MicroServ.MicroServDos.Repository.DespachoRepository;

@ExtendWith(MockitoExtension.class)
class DespachoServiceTest {

    @Mock
    private DespachoRepository despachoRepository;

    @InjectMocks
    private DespachoService despachoService;
  // test para encontrarlos todos 
    @Test
    void testFindAll_DeberiaRetornarListaDespachos() {

      // GIVEN 
        Despacho d1 = new Despacho();
        d1.setIdDespacho(1);
        d1.setPedidoId(100);
        d1.setDireccionDestino("Santiago");
        d1.setEstadoDespacho("En camino");

        Despacho d2 = new Despacho();
        d2.setIdDespacho(2);
        d2.setPedidoId(101);
        d2.setDireccionDestino("Valparaíso");
        d2.setEstadoDespacho("Entregado");

        when(despachoRepository.findAll()).thenReturn(List.of(d1, d2));

       //WHEN 
        List<Despacho> resultado = despachoService.findAll();

       //THEN 
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Santiago", resultado.get(0).getDireccionDestino());
        assertEquals("Valparaíso", resultado.get(1).getDireccionDestino());

        verify(despachoRepository).findAll();
    }
// para encontrar por id 
    @Test
    void testFindById_DeberiaRetornarDespacho() {

      
        Despacho despacho = new Despacho();
        despacho.setIdDespacho(1);
        despacho.setPedidoId(100);
        despacho.setDireccionDestino("Santiago");
        despacho.setEstadoDespacho("En camino");

        when(despachoRepository.findById(1))
                .thenReturn(Optional.of(despacho));

      
        Despacho resultado = despachoService.findById(1);

      
        assertNotNull(resultado);
        assertEquals(1, resultado.getIdDespacho());
        assertEquals(100, resultado.getPedidoId());
        assertEquals("Santiago", resultado.getDireccionDestino());

        verify(despachoRepository).findById(1);
    }
// prueba de que devuelva que no se a encontrado 
    @Test
    void testFindById_DeberiaRetornarNull() {

        when(despachoRepository.findById(1))
                .thenReturn(Optional.empty());

        Despacho resultado = despachoService.findById(1);

        assertNull(resultado);

        verify(despachoRepository).findById(1);
    }
// prueba de guardado 
    @Test
    void testSave_DeberiaGuardarDespacho() {

        
        Despacho despacho = new Despacho();
        despacho.setPedidoId(100);
        despacho.setDireccionDestino("Santiago");
        despacho.setEstadoDespacho("En camino");

        when(despachoRepository.save(despacho)).thenReturn(despacho);

     
        Despacho resultado = despachoService.save(despacho);

        
        assertNotNull(resultado);
        assertEquals("Santiago", resultado.getDireccionDestino());

        verify(despachoRepository).save(despacho);
    }
// prueba de eliminado 
    @Test
    void testDeleteById_DeberiaEliminarDespacho() {

      
        doNothing().when(despachoRepository).deleteById(1);

       
        despachoService.deleteById(1);
 
        verify(despachoRepository, times(1)).deleteById(1);
    }
}