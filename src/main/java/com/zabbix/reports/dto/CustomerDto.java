package com.zabbix.reports.dto;

import java.util.Objects;

import com.zabbix.reports.entity.Customer;

public class CustomerDto {

    private Long id;
    private String codigo;
    private String cantidad;
    private Long total;
    

    public CustomerDto() {

    }

    public CustomerDto(Customer customer) {
        this.id = customer.getId();
        this.codigo = customer.getCodigo();
        this.cantidad = customer.getCantidad();
        this.total = customer.getTotal();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CustomerDto that = (CustomerDto) o;
        return id.equals(that.id) && codigo.equals(that.codigo) && cantidad.equals(that.cantidad) && Objects.equals(total, that.total);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, codigo, cantidad, total);
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCodigo() {
        return codigo;
    }

    public void setCodigo(String codigo) {
        this.codigo = codigo;
    }

    public String getCantidad() {
        return cantidad;
    }

    public void setCantidad(String cantidad) {
        this.cantidad = cantidad;
    }

    public Long getTotal() {
        return total;
    }

    public void setTotal(Long total) {
        this.total = total;
    }

      
}
