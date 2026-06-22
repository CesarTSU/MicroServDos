package Ev2MicroServ.MicroServDos.Service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Arrays;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Pedido;
import Ev2MicroServ.MicroServDos.Repository.PedidoRepository;

@ExtendWith(MockitoExtension.class)
class PedidoServiceTest {

    @Mock
    private PedidoRepository repo;

    @InjectMocks
    private PedidoService pedidoService;

  
    // Prueba  Listar pedidos
    @Test
    void testListar_DeberiaRetornarListaPedidos() {

        // GIVEN
        Pedido pedido = new Pedido();
        pedido.setIdPedido(1);
        pedido.setDescripcion("Pedido de teclado");

        when(repo.findAll()).thenReturn(Arrays.asList(pedido));

        // WHEN
        List<Pedido> resultado = pedidoService.listar();

        // THEN
        assertNotNull(resultado);
        assertEquals(1, resultado.size());

        verify(repo).findAll();
    }

    
    // Prueba  Guardar pedido
    
    @Test
    void testGuardar_DeberiaGuardarPedido() {

        // GIVEN
        Pedido pedido = new Pedido();
        pedido.setDescripcion("Pedido de mouse");

        when(repo.save(pedido)).thenReturn(pedido);

        // WHEN
        pedidoService.guardar(pedido);

        // THEN
        verify(repo).save(pedido);
    }

    
    // Prueba Eliminar pedido
   
    @Test
    void testEliminar_DeberiaEliminarPedido() {

        // GIVEN
        doNothing().when(repo).deleteById(1);

        // WHEN
        pedidoService.eliminar(1);

        // THEN
        verify(repo, times(1)).deleteById(1);
    }
}
