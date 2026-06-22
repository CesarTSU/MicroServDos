package Ev2MicroServ.MicroServDos.Service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.DetallePedido;
import Ev2MicroServ.MicroServDos.Repository.DetallePedidoRepository;

@ExtendWith(MockitoExtension.class)
class DetallePedidoServiceTest {

    @Mock
    private DetallePedidoRepository detallePedidoRepository;

    @InjectMocks
    private DetallePedidoService detallePedidoService;

    // Prueba Buscar por ID
    @Test
    void testFindById_DeberiaRetornarDetallePedido() {

        // GIVEN
        DetallePedido detalle = new DetallePedido();
        detalle.setId(1);
        detalle.setPedidoId(100);
        detalle.setDesDetalleP("Teclado Gamer");
        detalle.setCantidadpedido(2);

        when(detallePedidoRepository.findById(1))
                .thenReturn(Optional.of(detalle));

        // WHEN
        DetallePedido resultado = detallePedidoService.findById(1);

        // THEN
        assertNotNull(resultado);
        assertEquals("Teclado Gamer", resultado.getDesDetalleP());

        verify(detallePedidoRepository).findById(1);
    }

    
    // Prueba  Guardar detalle pedido
    @Test
    void testSave_DeberiaGuardarDetallePedido() {

        // GIVEN
        DetallePedido detalle = new DetallePedido();
        detalle.setPedidoId(101);
        detalle.setDesDetalleP("Mouse");
        detalle.setCantidadpedido(3);

        when(detallePedidoRepository.save(detalle)).thenReturn(detalle);

        // WHEN
        DetallePedido resultado = detallePedidoService.save(detalle);

        // THEN
        assertNotNull(resultado);
        assertEquals("Mouse", resultado.getDesDetalleP());
        assertEquals(3, resultado.getCantidadpedido());

        verify(detallePedidoRepository).save(detalle);
    }

    
    // Prueba  Eliminar detalle pedido
    
    @Test
    void testDeleteById_DeberiaEliminarDetallePedido() {

        // GIVEN
        doNothing().when(detallePedidoRepository).deleteById(1);

        // WHEN
        detallePedidoService.deleteById(1);

        // THEN
        verify(detallePedidoRepository, times(1)).deleteById(1);
    }

}
