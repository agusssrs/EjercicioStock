package Test;

import java.time.LocalDate;

import Modules.Sistema;

public class TestSistema {
	public static void main(String[] args) {
		Sistema s = new Sistema();
		
		try {
			s.agregarUsuario("Usuario", "Uno", 11111111);
			s.agregarUsuario("Usuario", "Dos", 22222222);
			s.agregarUsuario("Usuario", "Tres", 33333333);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		
		System.out.println(s.mostrarListaUsuarios() + "\n\n");
		
		s.agregarProductoInsumo(1001, "Plancha de acero", 50, 20, "Acero", 60, 30, 80);
		s.agregarProductoInsumo(1002, "Tubo de plastico", 20, 5, "Plastico", 30, 10, 5);
		
		s.agregarProductoConsumo(2001, "Pintura blanca", 15, 20, "Lata 10 litros", LocalDate.of(2024, 12, 31));
		s.agregarProductoConsumo(2002, "Pegamento Epoxi", 30, 15, "Lata 500g", LocalDate.of(2025, 06, 30));
		
		System.out.println(s.mostrarListaProductos());
		
		try {
			s.agregarMovimientoStock(s.traerUsuario(11111111), s.traerProducto(2001), LocalDate.of(2025, 07, 14), 15);
			s.agregarMovimientoStock(s.traerUsuario(22222222), s.traerProducto(1001), LocalDate.of(2025, 07, 15), 10);
			s.agregarMovimientoStock(s.traerUsuario(33333333), s.traerProducto(2002), LocalDate.of(2025, 07, 16), 20);
			s.agregarMovimientoStock(s.traerUsuario(11111111), s.traerProducto(1001), LocalDate.of(2025, 07, 16), 40);
			s.agregarMovimientoStock(s.traerUsuario(22222222), s.traerProducto(1002), LocalDate.of(2025, 07, 17), 15);
			s.agregarMovimientoStock(s.traerUsuario(33333333), s.traerProducto(2001), LocalDate.of(2025, 07, 18), 20);
		} catch (Exception e) {
			System.err.println(e.getMessage());
		}
		
		
		System.out.println("\n\n"+s.mostrarListaMovimientoStock());
		
		System.out.println("\n"+s.traerProductosConBajoStock(false));
		System.out.println("\n"+s.traerProductosConBajoStock(true));
		
		System.out.println("\n\n" + s.traerMovimientosInsumosPorFechaYMaterial(LocalDate.of(2025, 07, 15), LocalDate.of(2025, 07, 18), "Acero"));
		
		System.out.println("\n\n" + s.traerUsuariosConMovimientoStock(LocalDate.of(2025, 07, 16)));
		
		try {
			s.agregarUsuario("Usuario", "Uno", 11111111);
		} catch (Exception e) {
			// TODO: handle exception
			System.err.println(e.getMessage());
		}
	}
}
