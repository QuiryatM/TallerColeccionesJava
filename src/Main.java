//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        SistemaBiblioteca sistema = new SistemaBiblioteca();

        Libro libro1 = new Libro("L1", "Aleph", 2011, true,"Paulo Coelho","9789588618524");
        Revista revista1 = new Revista("R1", "Vogue", 1892, true, 1, "Moda");

        libro1.mostrarInfo();
        revista1.mostrarInfo();

        Libro libro2 = new Libro("L2", "Atrapados", 2010, true, "Chris Wooding", "9788484416135");
        Revista revista2 = new Revista("R2", "Forbes", 1917, true, 1, "Negocios");

        //Registrar en el catálogo
        sistema.registrarMaterial(libro1);
        sistema.registrarMaterial(libro2);
        sistema.registrarMaterial(revista1);
        sistema.registrarMaterial(revista2);

        //Mostrar catálogo
        System.out.println("====== Catálogo ======");
        sistema.mostrarCatalogo();

        //Buscar por código
        System.out.println("====== Busqueda ======");
        Material busqueda = sistema.buscarMaterial("L2");
        System.out.println(busqueda != null ? busqueda.getTitulo() : "no encontrado");

        Material noExiste = sistema.buscarMaterial("L3");
        System.out.println(noExiste != null ? noExiste.getTitulo() : "no encontrado");

        //Lista de espera
        libro2.setDisponible(false);

        sistema.agregarEspera("L2","Maria");
        sistema.agregarEspera("L2", "Valeria");
        sistema.agregarEspera("L2", "David");

        System.out.println("====== Lista ======");
        System.out.println(sistema.siguienteEnEspera("L2"));
        System.out.println(sistema.siguienteEnEspera("L2"));

        //Membresías
        System.out.println("====== Membresías ======");
        System.out.println(sistema.registrarMiembros("Luis"));
        System.out.println(sistema.registrarMiembros("Lucia"));
        System.out.println(sistema.registrarMiembros("Gabriela"));
        System.out.println(sistema.registrarMiembros("Luis"));

        System.out.println("====== Tiene membresía ======");
        System.out.println(sistema.tieneMembresia("Lucia"));
        System.out.println(sistema.tieneMembresia("Sofia"));

        //Mostrar catálogo
        System.out.println("====== Catálogo ======");
        sistema.mostrarCatalogo();

    }
}