public class ConfiguracionBiblioteca {
    //Atributo estático privado que almacena la única instancia
    private static ConfiguracionBiblioteca instanciaUnica;
    //Atributos de configuración privados
    private String nombreBiblioteca;
    private int maxLibrosSocio;
    private int plazoDevolucion;
    //Constructor privado para evitar que usen 'new ConfiguracionBiblioteca()' afuera
    private ConfiguracionBiblioteca(){
        //Asignamos valores iniciales a los atributos privados
        this.nombreBiblioteca = "Biblioteca Central";
        this.maxLibrosSocio = 3;
        this.plazoDevolucion = 15; //Plazo de devolución en días
        System.out.println("\nConfiguración de la biblioteca cargada en memoria.");
    }
    //Metodo estático de acceso público
    public static ConfiguracionBiblioteca getInstance(){
        //Si la instancia es nula nadie la creó todavía
        if(instanciaUnica == null){
            //Se crea por primera vez
            instanciaUnica = new ConfiguracionBiblioteca();
        }
        //Devolvemos la instancia que se creo recientemente o que ya estaba creada antes.
        return instanciaUnica;
    }
    //Métodos getters y setters con las validaciones
    public String getNombreBiblioteca(){
        return nombreBiblioteca;
    }
    public void setNombreBiblioteca(String nombreBiblioteca){
        //Restricción para rechazar nombres vacíos
        if(nombreBiblioteca == null || nombreBiblioteca.trim().isEmpty()){
            System.out.println("Error: El nombre de la biblioteca no puede estar vacío.");
        }else{
            this.nombreBiblioteca = nombreBiblioteca;
        }
    }
    public int getMaxLibrosSocio(){
        return maxLibrosSocio;
    }
    public void setMaxLibrosSocio(int maxLibrosSocio){
        //Restricción para rechazar valores menores o iguales a cero
        if(maxLibrosSocio <= 0){
            System.out.println("Error: El máximo de libros por socio debe ser mayor a 0.");
        }else{
            this.maxLibrosSocio = maxLibrosSocio;
        }
    }
    public int getPlazoDevolucion(){
        return plazoDevolucion;
    }
    public void setPlazoDevolucion(int plazoDevolucion){
        //Restricción para rechazar valores menores o iguales a cero
        if(plazoDevolucion <= 0){
            System.out.println("Error: El plazo de devolución de días debe ser mayor a cero.");
        }else{
            this.plazoDevolucion = plazoDevolucion;
        }
    }
}