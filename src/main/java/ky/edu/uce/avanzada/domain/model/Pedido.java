package ky.edu.uce.avanzada.domain.model;

import java.time.LocalDate;
import java.util.List;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "pedidos")
public class Pedido {

    @Id
    @Column(name = "pedi_id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "pedi_fecha_del_pedido")
    private LocalDate fechaDelPedido;

    @Column(name = "pedi_numero")
    private String numero;

    //Un solo cliente
    @ManyToOne
    @JoinColumn(name = "pedi_id_cliente")
    private Cliente cliente;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getFechaDelPedido() {
        return fechaDelPedido;
    }

    public void setFechaDelPedido(LocalDate fechaDelPedido) {
        this.fechaDelPedido = fechaDelPedido;
    }

    public String getNumero() {
        return numero;
    }

    public void setNumero(String numero) {
        this.numero = numero;
    }

    public Cliente getCliente() {
        return cliente;
    }

    public void setCliente(Cliente cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Pedido [id=" + id + ", fechaDelPedido=" + fechaDelPedido + ", numero=" + numero + "]";
    }

    

}
