public class POOFranquicias {
public static void main(String[] args) {
Franquicia f1 = new Franquicia();
f1.nombre = "Farmacias Salud";
f1.tipo = "Farmacia";
f1.ciudad = "Querétaro";
f1.sucursales = 12;
// Generar más franquicias...
f1.mostrarInfo();
// mostrar info de más franquicias
}
}
// Creación de la Clase
class Franquicia {
// Atributos
String nombre;
String tipo;
String ciudad;
int sucursales;
// Métodos
public void mostrarInfo() {
System.out.println("Franquicia: " + nombre);
System.out.println("Tipo: " + tipo);
System.out.println("Ciudad: " + ciudad);
System.out.println("Sucursales: " + sucursales);
System.out.println("------------------------");
}
}