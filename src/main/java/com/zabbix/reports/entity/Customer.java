package com.zabbix.reports.entity;


import java.io.Serializable;
import com.zabbix.reports.dto.CustomerDto;

import javax.persistence.*;
import java.util.Objects;	

/**
 * The persistent class for the customer database table.
 *
 */
@Entity
@Table(name = "customer", schema = "store")
@NamedQuery(name = "Customer.findAll", query = "SELECT c FROM Customer c")
public class Customer implements Serializable {
	private static final long serialVersionUID = 1L;

	@Id
	@Column(name="id", columnDefinition = "serial")
	@SequenceGenerator(name = "CUSTOMER_ID_GENERATOR", sequenceName = "CUSTOMER_ID_SEQ",  schema = "store", allocationSize = 1)
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CUSTOMER_ID_GENERATOR")
	private Long id;

	@Column(name="codigo")
	private String codigo;

	@Column(name="cantidad")
	private String cantidad;

	@Column(name="total")
	private Long total;

	public Customer(CustomerDto customer)
	    {
	        this.id = customer.getId();
	        this.codigo = customer.getCodigo();
	        this.cantidad = customer.getCantidad();
	        this.total = customer.getTotal();
	    }

	@Override
	public boolean equals(Object o) {
		if (this == o)
			return true;
		if (o == null || getClass() != o.getClass())
			return false;
		Customer customer = (Customer) o;
		return id.equals(customer.id) && codigo.equals(customer.codigo) && cantidad.equals(customer.cantidad)
				&& Objects.equals(total, customer.total);
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, codigo, cantidad, total);
	}

	public Customer() {
	}

	public Long getId() {
		return this.id;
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