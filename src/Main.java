public class Main {
    public static void main(String[] args){
        //Obtenemos la configuración inicial desde el módulo de préstamos
        ConfiguracionBiblioteca moduloPrestamos = ConfiguracionBiblioteca.getInstance();
        System.out.println("\nEstado Inicial (Visto desde Módulo Préstamos):");
        System.out.println("Nombre: " +moduloPrestamos.getNombreBiblioteca());
        System.out.println("Máx. Libros " +moduloPrestamos.getMaxLibrosSocio());
        System.out.println("Plazo de devolución: " +moduloPrestamos.getPlazoDevolucion()+ " días");
        //Ahora obtenemos la configuración desde el módulo de consultas y realiza modificaciones
        ConfiguracionBiblioteca moduloConsultas = ConfiguracionBiblioteca.getInstance();
        System.out.println("\nModificando valores desde Módulo Consultas:");
        moduloConsultas.setNombreBiblioteca("Biblioteca General San Martin");
        moduloConsultas.setMaxLibrosSocio(5);
        moduloConsultas.setPlazoDevolucion(21);
        //Probando valores inválidos
        System.out.println("\nIntentando ingresar valores no permitidos: ");
        moduloConsultas.setNombreBiblioteca("  ");//Debe rechazarlo porque está vacío
        moduloConsultas.setMaxLibrosSocio(-2);//Debe rechazarlo porque es menor a cero
        //Comprobamos que las modificaciones se actualizan en el módulo de préstamos
        System.out.println("\nEstado Actualizado (Verificando Módulo Préstamos):");
        System.out.println("Nombre: " +moduloPrestamos.getNombreBiblioteca());
        System.out.println("Máx. Libros " +moduloPrestamos.getMaxLibrosSocio());
        System.out.println("Plazo de devolución: " +moduloPrestamos.getPlazoDevolucion()+ " días");
        //Comparación de identidad para comprobar que ambos módulos utilizan el mismo objeto
        System.out.println("\nComprobación de Identidad Singleton: ");
        boolean mismaInstancia = (moduloPrestamos == moduloConsultas);
        System.out.println("¿Ambos módulos utilizan el mismo objeto en memoria?: " +mismaInstancia);//Devuelve true si es verdad o false si no se cumple con el Patrón Singleton
    }
}
