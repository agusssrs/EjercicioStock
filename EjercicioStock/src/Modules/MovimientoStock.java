package Modules;

import java.time.LocalDate;
import java.util.Objects;

public class MovimientoStock {
	private int idMovimiento;
	private Usuario usuario;
	private Producto producto;
	private LocalDate fecha;
	private int cantidad;
	
	public MovimientoStock(int idMovimiento, Usuario usuario, Producto producto, LocalDate fecha, int cantidad) {
		super();
		this.idMovimiento = idMovimiento;
		this.usuario = usuario;
		this.producto = producto;
		this.fecha = fecha;
		this.cantidad = cantidad;
	}
	public int getIdMovimiento() {
		return idMovimiento;
	}
	public void setIdMovimiento(int idMovimiento) {
		this.idMovimiento = idMovimiento;
	}
	public Usuario getUsuario() {
		return usuario;
	}
	public void setUsuario(Usuario usuario) {
		this.usuario = usuario;
	}
	public Producto getProducto() {
		return producto;
	}
	public void setProducto(Producto producto) {
		this.producto = producto;
	}
	public LocalDate getFecha() {
		return fecha;
	}
	public void setFecha(LocalDate fecha) {
		this.fecha = fecha;
	}
	public int getCantidad() {
		return cantidad;
	}
	public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}
	@Override
	public int hashCode() {
		return Objects.hash(producto, usuario);
	}
	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		MovimientoStock other = (MovimientoStock) obj;
		return Objects.equals(producto, other.producto) && Objects.equals(usuario, other.usuario);
	}
	@Override
	public String toString() {
		return "\nMovimientoStock [idMovimiento=" + idMovimiento + ", usuario=" + usuario + ", producto=" + producto
				+ ", fecha=" + fecha + ", cantidad=" + cantidad + "]";
	}
	
	
}
