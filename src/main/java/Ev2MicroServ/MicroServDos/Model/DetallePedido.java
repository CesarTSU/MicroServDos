package Ev2MicroServ.MicroServDos.Model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

@Entity
@Table(name = "detalle_pedido")
public class DetallePedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @NotNull(message = "El ID del pedido es obligatorio")
    private int pedidoId;

    @NotBlank(message = "La descripción no puede estar vacía")
    private String desDetalleP;
    
    @NotNull(message = "La cantidad es obligatoria")
    private Integer cantidadpedido;

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getPedidoId() {
        return pedidoId;
    }

    public void setPedidoId(int pedidoId) {
        this.pedidoId = pedidoId;
    }

    public String getDesDetalleP() {
        return desDetalleP;
    }

    public void setDesDetalleP(String desDetalleP) {
        this.desDetalleP = desDetalleP;
    }

    public Integer getCantidadpedido() {
        return cantidadpedido;
    }

    public void setCantidadpedido(Integer cantidadpedido) {
        this.cantidadpedido = cantidadpedido;
    }

}
