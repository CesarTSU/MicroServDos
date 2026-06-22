package Ev2MicroServ.MicroServDos.Service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Reclamo;
import Ev2MicroServ.MicroServDos.Repository.ReclamoRepository;

@ExtendWith(MockitoExtension.class)
class ReclamoServiceTest {

    @Mock
    private ReclamoRepository reclamoRepository;

    @InjectMocks
    private ReclamoService reclamoService;

   
    // Prueba 1: Guardar reclamo
    @Test
    void testSave_DeberiaGuardarReclamo() {

        // GIVEN
        Reclamo reclamo = new Reclamo();
        reclamo.setPedidoId(1);
        reclamo.setDetalleReclamo("Producto dañado");

        when(reclamoRepository.save(reclamo)).thenReturn(reclamo);
        // WHEN
        Reclamo resultado = reclamoService.save(reclamo);

        // THEN
        assertNotNull(resultado);
        assertEquals("Producto dañado", resultado.getDetalleReclamo());

        verify(reclamoRepository).save(reclamo);
    }
}