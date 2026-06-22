package Ev2MicroServ.MicroServDos.Service;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import Ev2MicroServ.MicroServDos.Model.Producto;
import Ev2MicroServ.MicroServDos.Repository.ProductoRepository;

@ExtendWith(MockitoExtension.class)
class ProductoServiceTest {

    @Mock
    private ProductoRepository repo;

    @InjectMocks
    private ProductoService productoService;


    // prueba para testear list de productos 
    @Test
    void testListar_DeberiaRetornarListaProductos() {

        //GIVEN 
        Producto p1 = new Producto();
        p1.setIdProducto(1);
        p1.setNombre("Notebook");
        p1.setPrecio(650000);

        Producto p2 = new Producto();
        p2.setIdProducto(2);
        p2.setNombre("Mouse");
        p2.setPrecio(15000);

       //WHEN 
        when(repo.findAll()).thenReturn(List.of(p1, p2));

      
        List<Producto> resultado = productoService.listar();

        //THEN 
        assertNotNull(resultado);
        assertEquals(2, resultado.size());
        assertEquals("Notebook", resultado.get(0).getNombre());
        assertEquals("Mouse", resultado.get(1).getNombre());

        verify(repo).findAll();
    }

    //prueba para guardar productos 

    @Test
    void testGuardar_DeberiaGuardarProducto() {

        
        Producto producto = new Producto();
        producto.setNombre("Teclado");
        producto.setPrecio(30000);

        when(repo.save(producto)).thenReturn(producto);

      
        productoService.guardar(producto);

       
        verify(repo, times(1)).save(producto);
    }

    // prueba para eliminar productos 
    @Test
    void testEliminar_DeberiaEliminarProducto() {

       
        doNothing().when(repo).deleteById(1);

      
        productoService.eliminar(1);

       
        verify(repo, times(1)).deleteById(1);
    }
}
