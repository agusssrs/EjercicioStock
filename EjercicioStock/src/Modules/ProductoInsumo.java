package Modules;

import java.util.Objects;

public class ProductoInsumo  extends Producto{
	private String tipoMaterial;
	private int largo;
	private int ancho;
	private int peso;
	
	public ProductoInsumo(int idProducto, int codigo, String nombre, int cantidad, int cantidadMinima, String tipoMaterial, int largo, int ancho, int peso) {
		super(idProducto, codigo, nombre, cantidad, cantidadMinima);
		this.tipoMaterial = tipoMaterial;
		this.largo = largo;
		this.ancho = ancho;
		this.peso = peso;
	}

	@Override
	public boolean requiereManipulacionEspecial() {
		boolean requiere = false;
		
		if(ancho < 50 && largo < 50 && peso < 100) {
			requiere = true;
		}
			
		return requiere;
	}

	public String getTipoMaterial() {
		return tipoMaterial;
	}

	public void setTipoMaterial(String tipoMaterial) {
		this.tipoMaterial = tipoMaterial;
	}

	public int getLargo() {
		return largo;
	}

	public void setLargo(int largo) {
		this.largo = largo;
	}

	public int getAncho() {
		return ancho;
	}

	public void setAncho(int ancho) {
		this.ancho = ancho;
	}

	public int getPeso() {
		return peso;
	}

	public void setPeso(int peso) {
		this.peso = peso;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = super.hashCode();
		result = prime * result + Objects.hash(tipoMaterial);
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
		ProductoInsumo other = (ProductoInsumo) obj;
		return Objects.equals(tipoMaterial, other.tipoMaterial);
	}

	@Override
	public String toString() {
		return "\nProductoInsumo [" + super.toString() + ", tipoMaterial=" + tipoMaterial + ", largo=" + largo + ", ancho=" + ancho + ", peso="
				+ peso + "]";
	}
}
