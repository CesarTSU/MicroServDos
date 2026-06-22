package Ev2MicroServ.MicroServDos.Service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Notificacion;
import Ev2MicroServ.MicroServDos.Repository.NotificacionRepository;

@ExtendWith(MockitoExtension.class)
class NotificacionServiceTest {

    @Mock
    private NotificacionRepository notificacionRepository;

    @InjectMocks
    private NotificacionService notificacionService;

    
    //Prueba  Guardar notificación
    
    @Test
    void testSave_DeberiaGuardarNotificacion() {

        // GIVEN
        Notificacion notificacion = new Notificacion();
        notificacion.setPedidoId(1);
        notificacion.setMensaje("Pedido enviado");

        when(notificacionRepository.save(notificacion))
                .thenReturn(notificacion);

        // WHEN
        Notificacion resultado = notificacionService.save(notificacion);

        // THEN
        assertNotNull(resultado);
        assertEquals("Pedido enviado", resultado.getMensaje());

        verify(notificacionRepository).save(notificacion);
    }
    // Prueba de eliminar notificacion
     @Test
    void testDeleteById_DeberiaEliminarNotificacion() {

        // GIVEN
        doNothing().when(notificacionRepository).deleteById(1);

        // WHEN
        notificacionService.deleteById(1);

        // THEN
        verify(notificacionRepository, times(1)).deleteById(1);
    }

}
