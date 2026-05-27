package Modules;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Sistema {
	private List<Producto> lstProductos;
	private List<MovimientoStock> lstMovimientos;
	private List<Usuario> lstUsuarios;
	
	public Sistema() {
		lstProductos = new ArrayList<Producto>();
		lstMovimientos = new ArrayList<MovimientoStock>();
		lstUsuarios = new ArrayList<Usuario>();
	}
	
	public Usuario traerUsuario(long dni) {
		Usuario aux = null;
		int i = 0;
		
		while(aux == null && i<lstUsuarios.size()) {
			if(lstUsuarios.get(i).getDni() == dni) {
				aux = lstUsuarios.get(i);
			}
			
			i++;
		}
		
		return aux;
	}
	
	public boolean agregarUsuario(String nombre, String apellido, long dni) {
		int id;
		if(traerUsuario(dni) != null) {
			throw new IllegalArgumentException("El usuario ya fue cargado anteriormente");
		}
		
		if(lstUsuarios.size() == 0) {
			id = 1;
		} else {
			id = lstUsuarios.getLast().getIdUsuario() + 1;
		}
		
		Usuario nuevo = new Usuario(id, nombre, apellido, dni);
		return lstUsuarios.add(nuevo);
	}
	
	public Producto traerProducto(int codigo) {
		Producto aux = null;
		int i = 0;
		
		while(aux == null && i<lstProductos.size()) {
			if(lstProductos.get(i).getCodigo() == codigo){
				aux = lstProductos.get(i);
			}
			
			i++;
		}
		
		return aux;
	}
	
	public boolean agregarProductoConsumo(int codigo, String nombre, int cantidad, int cantidadMinima, String presentacion, LocalDate fechaVencimiento) {
		int id;
		
		if(lstProductos.size() == 0) {
			id = 1;
		} else {
			id = lstProductos.getLast().getIdProducto() + 1;
		}
		
		ProductoConsumo nuevo = new ProductoConsumo(id, codigo, nombre, cantidad, cantidadMinima, presentacion, fechaVencimiento);
		return lstProductos.add(nuevo);
	}
	
	public boolean agregarProductoInsumo(int codigo, String nombre, int cantidad, int cantidadMinima, String tipoMaterial, int largo, int ancho, int peso) {
		int id;
		
		if(lstProductos.size() == 0) {
			id = 1;
		} else {
			id = lstProductos.getLast().getIdProducto() + 1;
		}
		
		ProductoInsumo nuevo = new ProductoInsumo(id, codigo, nombre, cantidad, cantidadMinima, tipoMaterial, largo, ancho, peso);
		return lstProductos.add(nuevo);	
	}
	
	public boolean agregarMovimientoStock(Usuario usuario, Producto producto, LocalDate fecha, int cantidad) {
		int id;
		
		if(lstMovimientos.size() == 0) {
			id = 1;
		} else {
			id = lstMovimientos.getLast().getIdMovimiento() + 1;
		}
		
		if(cantidad < 1) {
			throw new IllegalArgumentException("No se puede comprar una cantidad negativa");
		}
		MovimientoStock nuevo = new MovimientoStock(id, usuario, producto, fecha, cantidad);
		return lstMovimientos.add(nuevo);
	}
	
	public List<Producto> traerProductosConBajoStock(boolean manipulacionEspecial){
		List<Producto> listaAux = new ArrayList<Producto>();
		
		for (Producto p: lstProductos) {
			if(p instanceof ProductoConsumo) {
				if(p.getCantidad() < p.getCantidadMinima() && p.requiereManipulacionEspecial() == manipulacionEspecial) {
					listaAux.add(p);
				}
			}
			
			if(p instanceof ProductoInsumo) {
				if(p.getCantidad() < p.getCantidadMinima() && p.requiereManipulacionEspecial() == manipulacionEspecial) {
					listaAux.add(p);
				}
			}
		}
		
		return listaAux;
	}
	
	public List<MovimientoStock> traerMovimientosPorFecha(LocalDate fechaDesde, LocalDate fechaHasta){
		List<MovimientoStock> listaAux = new ArrayList<MovimientoStock>();
		
		for (MovimientoStock m : lstMovimientos){
			if((m.getFecha().isAfter(fechaDesde) || m.getFecha().equals(fechaDesde)) && (m.getFecha().isBefore(fechaHasta) || m.getFecha().isEqual(fechaHasta))) {
				listaAux.add(m);
			}
		}
		
		return listaAux;
	}
	
	public List<MovimientoStock> traerMovimientosInsumosPorFechaYMaterial(LocalDate fechaDesde, LocalDate fechaHasta, String tipoMaterial){
		List<MovimientoStock> listaAux = new ArrayList<MovimientoStock>();
		
		for (MovimientoStock m : lstMovimientos) {
			if((m.getFecha().isAfter(fechaDesde) || m.getFecha().equals(fechaDesde)) && (m.getFecha().isBefore(fechaHasta) || m.getFecha().isEqual(fechaHasta))) {
				if(m.getProducto() instanceof ProductoInsumo) {
					ProductoInsumo producto = (ProductoInsumo) m.getProducto(); 
					if(producto.getTipoMaterial().equals(tipoMaterial)) {
						listaAux.add(m);
					}
				}
			}		
		}
		return listaAux;
	}
	
	public List<Usuario> traerUsuariosConMovimientoStock(LocalDate fecha){
		List<Usuario> listaAux = new ArrayList<Usuario>();
		
		for (MovimientoStock m : lstMovimientos) {
			if(m.getFecha().equals(fecha)) {
				listaAux.add(m.getUsuario());
			}
		}
		
		return listaAux;
	}
	
	public List<Usuario> mostrarListaUsuarios(){
		return lstUsuarios;
	}
	
	public List<MovimientoStock> mostrarListaMovimientoStock(){
		return lstMovimientos;
	}
	
	public List<Producto> mostrarListaProductos(){
		return lstProductos;
	}
}
	
