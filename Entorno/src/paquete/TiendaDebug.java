package paquete;

import java.util.ArrayList;
public class TiendaDebug {
	 public static void main(String[] args) {
		 ArrayList<Double> precios = new ArrayList<>();
		 precios.add(40.0);
		 precios.add(60.0);
		 precios.add(100.0);
		 
		 double total = calcularTotal(precios);
		 total = aplicarDescuento(total, true);
		 double media = calcularMedia(precios);
		 System.out.println("TOTAL FINAL: " + total);
		 System.out.println("PRECIO MEDIO: " + media);
		 }
		 
	 	 public static double calcularTotal(ArrayList<Double> precios){
			 double total = 0;
			 for(int i = 0; i < precios.size(); i++){ 	//El error se encontraba en el =, del bucle: for(int i = 0; i <= precios.size(); i++) 
			 total += precios.get(i);
			 }
			 
			 return total;
		 }
	 	 
		 public static double aplicarDescuento(double total, boolean vip){
			 if(vip == true){ 	//El error era que al haber un solo = no estaba comparando, sino cambiando el valor de vip a true siempre.
				 total = total - total * 15 / 100;
			 }
			 if(total > 150){
				 total = total - 20;
			 }
			 
			 return total;
		 }
		 
		 public static double calcularMedia(ArrayList<Double> precios){
			 if(precios.size() != 0) {
				 double suma = 0;
				 for(Double p : precios){
					 suma += p;
				 }
				 return suma / precios.size(); //El error era que al restar uno en vez de hacer la media de 3 articulos dividiendo entre 3 estaba dividiendo entre 2, por tanto eliminamos el -1. 	return  suma / (precios.size() - 1);
			 }
			 else {
				 return 0;
			 }
		}
}