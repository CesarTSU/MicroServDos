package Ev2MicroServ.MicroServDos.Service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.Optional;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Cliente;
import Ev2MicroServ.MicroServDos.Repository.ClienteRepository;

@ExtendWith(MockitoExtension.class)
class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @InjectMocks
    private ClienteService clienteService;
   
//Prueba para Findby
    @Test
    void testFindById_DeberiaRetornarCliente() {
       //GIVEN 
        Cliente cliente = new Cliente();
        cliente.setIdCliente(1);
        cliente.setNombre("Cesar");
        cliente.setEmail("cesar@gmail.com");
        cliente.setEdad(20);

        when(clienteRepository.findById(1))
                .thenReturn(Optional.of(cliente));

     // WHEN 
        Cliente resultado = clienteService.findById(1);

     // THEN 
        assertNotNull(resultado);
        assertEquals(1, resultado.getIdCliente());
        assertEquals("Cesar", resultado.getNombre());
        assertEquals("cesar@gmail.com", resultado.getEmail());
        assertEquals(20, resultado.getEdad());

        verify(clienteRepository).findById(1);
    }
   //Prueba para Cliente no encontrado 
    @Test
    void testFindById_NoExisteCliente() {

    when(clienteRepository.findById(1))
            .thenReturn(Optional.empty());

    Cliente resultado = clienteService.findById(1);

    assertNull(resultado);

    verify(clienteRepository).findById(1);
}
   // prueba para guardar cliente 
   @Test
void testSave() {

    Cliente cliente = new Cliente();
    cliente.setNombre("Cesar");
    cliente.setEmail("cesar@gmail.com");
    cliente.setEdad(20);

    when(clienteRepository.save(cliente)).thenReturn(cliente);

    Cliente resultado = clienteService.save(cliente);

    assertNotNull(resultado);
    assertEquals("Cesar", resultado.getNombre());

    verify(clienteRepository).save(cliente);
}
// Prueba para eliminar cliente 
@Test
void testDeleteById() {

    doNothing().when(clienteRepository).deleteById(1);

    clienteService.deleteById(1);

    verify(clienteRepository).deleteById(1);
}

}
