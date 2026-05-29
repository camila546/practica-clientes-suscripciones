//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {
        Cliente cliente1 = new Cliente("Keylin", "Castillo Barrantes", "7473483", 'F', "Alajuela");
        Cliente cliente2 = new Cliente("Camila", "Sanchez Morales", "526738281", "Limon");
        Cliente cliente3 = new Cliente();

        Suscripcion suscripcion1 = new Suscripcion("Familiar", 12000, 3);
        Suscripcion suscripcion2 = new Suscripcion("Premium", 15000, 1);
        Suscripcion suscripcion3 = new Suscripcion("Premium Duo", 20000, 1);

        System.out.println(cliente1);
        System.out.println(cliente2);
        System.out.println(cliente3);


        cliente1.suscribirse(suscripcion1);
        cliente2.suscribirse(suscripcion2);

        //forma anonima
        cliente2.suscribirse(new Suscripcion("Premium", 20000, 3));

        //prueba de equals
        System.out.println(cliente1.equals(cliente2));
        System.out.println(suscripcion1.equals(suscripcion2));

        Suscripcion suscripcion4 = new Suscripcion("Premium", 15000, 1);
        Cliente cliente4 = new Cliente("Carlita", "Juarez", "7473483", 'M', "San jose");

        System.out.println(cliente1.equals(cliente4));
        System.out.println(suscripcion2.equals(suscripcion4));
    }
}