package Modules;

import java.time.LocalDate;
import java.util.Objects;

public class ProductoConsumo extends Producto{
	private String presentacion;
	private LocalDate fechaVencimiento;

	public ProductoConsumo(int idProducto, int codigo, String nombre, int cantidad, int cantidadMinima,
			String presentacion, LocalDate fechaVencimiento) {
		super(idProducto, codigo, nombre, cantidad, cantidadMinima);
		this.presentacion = presentacion;
		this.fechaVencimiento = fechaVencimiento;
	}

	@Override
	public boolean requiereManipulacionEspecial() {
		return true;
	}

	public String getPresentacion() {
		return presentacion;
	}

	public void setPresentacion(String presentacion) {
		this.presentacion = presentacion;
	}

	public LocalDate getFechaVencimiento() {
		return fechaVencimiento;
	}

	public void setFechaVencimiento(LocalDate fechaVencimiento) {
		this.fechaVencimiento = fechaVencimiento;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(presentacion);
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (!super.equals(obj))
			return false;
		if (getClass() != obj.getClass())
			return false;
		ProductoConsumo other = (ProductoConsumo) obj;
		return Objects.equals(presentacion, other.presentacion);
	}

	@Override
	public String toString() {
		return "\nProductoConsumo [" + super.toString() + ", presentacion=" + presentacion + ", fechaVencimiento=" + fechaVencimiento + "]";
	}
}
