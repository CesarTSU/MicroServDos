package Ev2MicroServ.MicroServDos.Service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Pago;
import Ev2MicroServ.MicroServDos.Repository.PagoRepository;

@ExtendWith(MockitoExtension.class)
class PagoServiceTest {

    @Mock
    private PagoRepository pagoRepository;

    @InjectMocks
    private PagoService pagoService;

   
    // Prueba  Buscar pago por ID
    @Test
    void testFindById_DeberiaRetornarPago() {

        // GIVEN
        Pago pago = new Pago();
        pago.setIdPago(1);
        pago.setPedidoId(100);
        pago.setMetodoPago("Tarjeta");
        pago.setEstadoPago("Pagado");

        when(pagoRepository.findById(1))
                .thenReturn(Optional.of(pago));

        // WHEN
        Pago resultado = pagoService.findById(1);

        // THEN
        assertNotNull(resultado);
        assertEquals("Tarjeta", resultado.getMetodoPago());

        verify(pagoRepository).findById(1);
    }

    
    // Prueba Guardar pago 
    @Test
    void testSave_DeberiaGuardarPago() {

        // GIVEN
        Pago pago = new Pago();
        pago.setPedidoId(101);
        pago.setMetodoPago("Transferencia");
        pago.setEstadoPago("Pendiente");

        when(pagoRepository.save(pago)).thenReturn(pago);

        // WHEN
        Pago resultado = pagoService.save(pago);

        // THEN
        assertNotNull(resultado);
        assertEquals("Transferencia", resultado.getMetodoPago());

        verify(pagoRepository).save(pago);
    }

    // Prueba  Eliminar pago
    @Test
    void testDeleteById_DeberiaEliminarPago() {

        // GIVEN
        doNothing().when(pagoRepository).deleteById(1);

        // WHEN
        pagoService.deleteById(1);

        // THEN
        verify(pagoRepository, times(1)).deleteById(1);
    }

}
