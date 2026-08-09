package com.example.Entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Cliente {
    @Id
    private long id;

    private String cliente;

    public long getId() {
        return id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setId(long id) {
        this.id = id;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    @Override
    public String toString() {
        return "Cliente{" +
                "id=" + id +
                ", cliente='" + cliente + '\'' +
                '}';
    }
}
