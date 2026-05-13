package com.gapsi.product.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.math.BigDecimal;

@Entity
@Table(name = "Product")
public class Product {

	@Id
	@Column(name = "id", updatable = false)
	private Long id;

	@Column(name = "name", nullable = false)
	private String nombre;

	@Column(name = "description")
	private String descripcion;

	@Column(name = "price", nullable = false)
	private BigDecimal precio;

	public Product() {
	}

	public Product(final String nombre, final String descripcion, final BigDecimal precio) {
		this.nombre = nombre;
		this.descripcion = descripcion;
		this.precio = precio;
	}

	public Long getId() {
		return id;
	}

	public String getNombre() {
		return nombre;
	}

	public String getDescripcion() {
		return descripcion;
	}

	public BigDecimal getPrecio() {
		return precio;
	}
}
