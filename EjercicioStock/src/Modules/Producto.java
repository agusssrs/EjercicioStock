package Modules;

import java.util.Objects;

public abstract class Producto {
	protected int idProducto;
	protected int codigo;
	protected String nombre;
	protected int cantidad;
	protected int cantidadMinima;
	public Producto(int idProducto, int codigo, String nombre, int cantidad, int cantidadMinima) {
		super();
		this.idProducto = idProducto;
		this.codigo = codigo;
		this.nombre = nombre;
		this.cantidad = cantidad;
		this.cantidadMinima = cantidadMinima;
	}
	
	public abstract boolean requiereManipulacionEspecial();

	public int getIdProducto() {
		return idProducto;
	}

	public void setIdProducto(int idProducto) {
		this.idProducto = idProducto;
	}

	public int getCodigo() {
		return codigo;
	}

	public void setCodigo(int codigo) {
		this.codigo = codigo;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public int getCantidad() {
		return cantidad;
	}

	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	public int getCantidadMinima() {
		return cantidadMinima;
	}

	public void setCantidadMinima(int cantidadMinima) {
		this.cantidadMinima = cantidadMinima;
	}

	@Override
	public int hashCode() {
		return Objects.hash(nombre);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Producto other = (Producto) obj;
		return Objects.equals(nombre, other.nombre);
	}

	@Override
	public String toString() {
		return "idProducto=" + idProducto + ", codigo=" + codigo + ", nombre=" + nombre + ", cantidad="
				+ cantidad + ", cantidadMinima=" + cantidadMinima;
	}
	
	
}
