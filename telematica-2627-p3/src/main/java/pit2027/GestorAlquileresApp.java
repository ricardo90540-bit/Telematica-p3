package pit2027;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Map;
import java.util.stream.Collectors;


public class GestorAlquileresApp {

    public static final int PRECIO_BASE = 50;
    private ArrayList<Alquiler> alquileres = new ArrayList<>();

    // Para simplificar, vamos a definir un array de clientes y 
    // otro de vehículos dentro del gestor.
    // En una aplicación real estarían en una base de datos o en otra clase.
   private ArrayList<Cliente> clientes = new  ArrayList<>();
    private ArrayList<Vehiculo> vehiculos = new ArrayList<>();


    public GestorAlquileresApp() {
        inicializarClientes();
        inicializarVehiculos();
    }

    /////////////////////////////////////////////////////////////////////////////////////
    // INICIALIZACIÓN DE CLIENTES Y VEHÍCULOS DE EJEMPLO

    // Definimos métodos privados para inicializar clientes y vehículos de ejemplo
      private void inicializarClientes() {
        clientes.add(0, new Cliente("Clara Videncia", "001"));
        clientes.add(1,new Cliente("Aitor Menta", "002"));
        clientes.add(2,new Cliente("Lola Mento", "003"));
        clientes.add(3,new Cliente("Armando Guerra", "004"));
        clientes.add(4,new Cliente("Ana Lítica", "005"));
        clientes.add(5, new Cliente("Carmelo Cotón", "006"));
    }

    private void inicializarVehiculos() {
        vehiculos.add( new Turismo("TNA2020", Categoria.NORMAL, 2020, 5, 450.0));
        vehiculos.add( new Motocicleta("MNA2021", Categoria.NORMAL, 2021, 200));
        vehiculos.add( new VehiculoIndustrial("CNA2019", Categoria.NORMAL, 2019, 1400, 2));
        vehiculos.add( new Turismo("TSA2024", Categoria.SUPERIOR, 2024, 5, 550.0));
        vehiculos.add( new Motocicleta("MSA2021", Categoria.SUPERIOR, 2021, 500));
        vehiculos.add( new VehiculoIndustrial("CSA2025", Categoria.SUPERIOR, 2025, 2400, 3));
        vehiculos.add( new Turismo("TEA2026", Categoria.ESPECIAL, 2026, 7, 650.0));
        vehiculos.add( new Motocicleta("MEA2026", Categoria.ESPECIAL, 2026, 1000));
        vehiculos.add( new VehiculoIndustrial("CEA2025", Categoria.ESPECIAL, 2025, 4400, 5));

    }

    /////////////////////////////////////////////////////////////////////////////////////
    // MÉTODOS PARA GESTIONAR VEHÍCULOS
   public Vehiculo[] obtenerVehiculos(String tipo) {
        
        Vehiculo[] vehiculosFiltrados = new Vehiculo[vehiculos.size()];
        int contador = 0;

        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo != null) {
                if (vehiculo.getTipo().equals(tipo)) {
                    vehiculosFiltrados[contador++] = vehiculo;
                }
            }
        }



        // Ajustar el tamaño del array para que solo contenga los vehículos encontrados
        Vehiculo[] resultado = new Vehiculo[contador];
        System.arraycopy(vehiculosFiltrados, 0, resultado, 0, contador);
        return resultado;
    }   


    public Vehiculo[] obtenerVehiculos(String tipo, Categoria categoria) {
        
       Vehiculo[] vehiculosFiltrados = new Vehiculo[vehiculos.size()];
        int contador = 0;

        for (Vehiculo vehiculo : vehiculos) {
            if (vehiculo != null) {
                if (vehiculo.getTipo().equals(tipo) && vehiculo.getCategoria() == categoria) {
                    vehiculosFiltrados[contador++] = vehiculo;
                }
            }
        }


        // Ajustar el tamaño del array para que solo contenga los vehículos encontrados
        Vehiculo[] resultado = new Vehiculo[contador];
        System.arraycopy(vehiculosFiltrados, 0, resultado, 0, contador);
        return resultado;
    }

    /////////////////////////////////////////////////////////////////////////////////////
    // MÉTODOS PARA GESTIONAR ALQUILERES

    /**
     * Agrega un nuevo alquiler al array de alquileres.
     * @param alquiler
     */
      public void agregarAlquiler(Alquiler alquiler) {
            if(alquileres.isEmpty()){
                      alquileres.add(alquileres.size(), alquiler);}
          else {
            System.out.println("Alquileres vacíos; inserte valores");
        }
    }

    /**
     * Devuelve un array con todos los alquileres registrados en el gestor.
     * @return
     */
    public ArrayList<Alquiler> obtenerAlquileres() {
        return alquileres; 
    }

    /**
     * Devuelve un array con todos los alquileres de un cliente específico.
     * @param cliente
     * @return
     */
  public Alquiler[] obtenerAlquileres(Cliente cliente) {
        Alquiler[] alquileresCliente = new Alquiler[alquileres.size()];
        int contador = 0;
        for (Alquiler alquiler : alquileres) {
            if (alquiler != null && alquiler.getCliente().equals(cliente)) {
                alquileresCliente[contador++] = alquiler;
            }
        }
        // Ajustar el tamaño del array para que solo contenga los alquileres encontrados
        Alquiler[] resultado = new Alquiler[contador];
        System.arraycopy(alquileresCliente, 0, resultado, 0, contador);
        return resultado;
    }

    /**
     * Devuelve un array con todos los alquileres de un vehículo específico.
     * @param vehiculo
     * @return
     */
  public Alquiler[] obtenerAlquileres(Vehiculo vehiculo) {
        Alquiler[] alquileresVehiculo = new Alquiler[alquileres.size()];
        int contador = 0;
        for (Alquiler alquiler : alquileres) {
            if (alquiler != null && alquiler.getVehiculo().equals(vehiculo)) {
                alquileresVehiculo[contador++] = alquiler;
            }
        }

        // Ajustar el tamaño del array para que solo contenga los alquileres encontrados
        Alquiler[] resultado = new Alquiler[contador];
        System.arraycopy(alquileresVehiculo, 0, resultado, 0, contador);
        return resultado;
    }

    private boolean esClienteFrecuente(Cliente cliente, int umbral) {
        umbral = umbral > 0 ? umbral : 3; // Valor por defecto si el umbral es menor o igual a 0
        int contadorAlquileresCliente = 0;
        for (Alquiler alquiler : alquileres) {
            if (alquiler != null && alquiler.getCliente().equals(cliente)) {
                contadorAlquileresCliente++;
            }
        }
        return contadorAlquileresCliente >= umbral; 
    }

 // método para obtener los alquileres en orden ascendente según la fecha de inicio.
 
     public void OrdenDefecha(){
              
         alquileres.stream().sorted((a,b)->a.getFechaInicio().compareTo(b.getFechaInicio())).forEach(System.out::println);}
                 
               public Alquiler alquiler;

               // este método muestra la cantidad total de alquileres y filtra la cantidad según qué tipo de vehículos.

              public void totalAlquileres1(){

                System.out.println(alquileres.stream().count());
                System.out.println("de los cuales pertenecen:");
                System.out.println(alquileres.stream().filter(alquiler-> alquiler.getVehiculo().getTipo().
                     equals("Turismo")).count()+ "de Turismo \n");

                System.out.println(alquileres.stream().filter(alquiler-> alquiler.getVehiculo().getTipo().
                    equals("Motocicleta")).count()+ "de Motocicleta \n");

                System.out.println(alquileres.stream().filter(alquiler-> alquiler.getVehiculo().getTipo().
                    equals("VehiculoIndustrial")).count()+ "de Vehiculo indistrial \n");

            }

// Método que muestra el total de alquileres y los agrupa por tipo de vehículo tipo Map.

    public void totalAlquileres_Map(){

         Map<String, Long> recuento = alquileres.stream()
            .collect(Collectors.groupingBy( alquiler -> alquiler.getVehiculo().getTipo(),
             Collectors.counting()
                  ));

             System.out.println("Total de alquileres: " + alquileres.size());
             System.out.println("Recuento por tipo:");

             recuento.forEach((tipo, cantidad) ->
             System.out.println(tipo + ": " + cantidad));
}
    
    //Filtros:
    //Filtran el Arraylist de alquileres según cliente,vehículo,fecha de inicio y combinaciones.

    public void FiltrarPorCliente(Cliente Elcliente){
        
        alquileres.stream().filter(a -> (a.getCliente().equals(Elcliente))).forEach(System.out::println);   
    }

     public void FiltrarPorTipoDeVehiculo(String Elvehiculo){
        
        alquileres.stream().filter(a -> (a.getVehiculo().getTipo().equals(Elvehiculo))).forEach(System.out::println);   
    }
    
    public void FiltrarPorFechaInicio(LocalDate fecha1, LocalDate fecha2) {

        alquileres.stream().filter(a -> !a.getFechaInicio().isBefore(fecha1) 
                && !a.getFechaInicio().isAfter(fecha2)).forEach(System.out::println);
}

    public void FiltrarPorClienteTipo(Cliente Elcliente, String Elvehiculo){
        
        alquileres.stream().filter(a -> (a.getCliente().equals(Elcliente)) 
                 && (a.getVehiculo().getTipo().equals(Elvehiculo) )).forEach(System.out::println);   
    }

    public void FiltrarPorClienteFechas(Cliente Elcliente, LocalDate fecha1, LocalDate fecha2) {

    alquileres.stream()
        .filter(a -> a.getCliente().equals(Elcliente)
                  && !a.getFechaInicio().isBefore(fecha1) && !a.getFechaInicio().isAfter(fecha2))
                      .forEach(System.out::println);
}
 
     public void FiltrarPorTipoFechas(String Elvehiculo, LocalDate fecha1, LocalDate fecha2) {

    alquileres.stream()
        .filter(a -> a.getVehiculo().getTipo().equals(Elvehiculo)
                  && !a.getFechaInicio().isBefore(fecha1) && !a.getFechaInicio().isAfter(fecha2))
        .forEach(System.out::println);
}


    /////////////////////////////////////////////////////////////////////////////////////
    // INTERFAZ DE USUARIO (CONSOLA) Y LÓGICA DE NEGOCIO

    // La interfaz de usuario y la lógica de negocio suelen implementarse por separado.
    // Aquí se integran ambas por simplicidad, pero en una aplicación real se recomienda separarlas.


    public void menuPrincipal(){
        
        boolean salir = false;
        
        while(!salir){

            // Se da oportunidad de salir inmediatamente de la app.
            System.out.println("Gestíon de Alquileres");
            System.out.println("¿Desea salir de la app (S/N)?");

            char s = KeyBoard.readChar();
            if (s == 's' || s == 'S'){
                System.out.println("Bye ...");
                return;
            }

            // Primero se identiifca al cliente:
            Cliente cliente = identificarCliente();

            // Ahora el cliente puede elegir una opción o salir de la aplicación.
            if (cliente != null) {
                System.out.println("Sr " + cliente.getNombre() + " Introduzca una opción");
                System.out.println("(1) seleccionar coche para alquilar");
                System.out.println("(2) entregar un coche alquilado");
                System.out.println("(3) listar su histórico de alquileres");

                int opcion = KeyBoard.readInt();
                System.out.println("opción escogida: " + opcion);

                switch (opcion) {
                    case 1:
                        Vehiculo v = seleccionarVehiculo(cliente);
                        if (v != null && v.isDisponible()){
                            // para simplificar la IU se supone que el alquiler comienza "ahora"
                            // y el usuario especifica duración en días.
                            System.out.println("¿cuántos días desea alquilar el vehículo?");

                            int dias = KeyBoard.readInt();

                            if (dias <= 0) {
                                System.out.println("La duración debe ser mayor que cero.");
                                break;
                            }

                            LocalDate inicio = LocalDate.now();
                            LocalDate fin = inicio.plusDays(dias - 1);

                            // Creamos y registramos el alquiler
                            Alquiler q = new Alquiler(v, cliente, inicio, fin);
                            this.agregarAlquiler(q);

                            // Calculamos precio.
                            // Comprobamos si el cliente es usuario frecuente para aplicarle
                            // la tarifa que le corresponde.
                            boolean usuarioFrecuente = this.esClienteFrecuente(cliente, 3);

                            if (usuarioFrecuente){

                                System.out.println("Alquiler realizado. Tarifa Usuario frecuente.");
                                System.out.println("coste = " + 
                                                      q.calcularPrecioAlquiler(inicio, fin, 
                                                        PoliticasDePrecios.ClienteFrecuente, 
                                                        v));
                            }
                            else{
                                // aplicamos tarifa normal.
                                // Dejamos Temporada Alta y Ofertón para versiones posteriores.
                                System.out.println("Alquiler realizado. Tarifa normal.");
                                System.out.println("coste = " + 
                                                      q.calcularPrecioAlquiler(inicio, fin, 
                                                        PoliticasDePrecios.Normal, 
                                                        v));
                            }
                            
                        }
                        else{
                            System.out.println("Debe seleccionar un vehículo disponible");
                        }
                        break;
                    case 2: 
                        System.out.println("opción no implementada");
                        break;              
                    case 3:
                        Alquiler alqs [] = obtenerAlquileres(cliente);
                        for (Alquiler q: alqs){
                            System.out.print(q);
                        }
                    default:
                        break;
                }
            }
            else{
                System.out.println("Debe identificarse correctamente o salir de la app");
            }
        }
    }

    public Cliente identificarCliente(){

        boolean seleccionado = false;
        Cliente cliente = null;

        while (!seleccionado) {
        
            System.out.println("Bienvenido al Gestor de Alquileres");
            for (Cliente c: clientes) {
                if (clientes.isEmpty()) {
                    System.out.println(c);
                }
            }
            System.out.println("Identífiquese como cliente con su número de cliente (-1 para salir):");
            int numeroCliente = KeyBoard.readInt();
            if (numeroCliente == -1) {
                return null;
            }
            else if (numeroCliente < 0 || numeroCliente >= clientes.size() || clientes.get(numeroCliente) == null) {
                System.out.println("identificarCliente:Número de cliente inválido.");
                return null;
            }
            else{
                seleccionado = true;
                cliente = clientes.get(numeroCliente);
            }
        }
        return cliente;
    }

    public Vehiculo seleccionarVehiculo(Cliente cliente){
        boolean seleccionado = false;
        Vehiculo vehiculo = null;

        while (!seleccionado) {
        
            System.out.println("Estimado Sr./Sra. " + cliente.getNombre());
            System.out.println("Introduzca el número correspondiente al tipo de vehículo que desea alquilar:");
            System.out.println("1. Turismo, 2. Motocicleta, 3. Vehículo Industrial: ");

            int tipoVehiculo = KeyBoard.readInt();
            String tipo = "";
            Vehiculo [] elegibles = new Vehiculo[100];

            switch (tipoVehiculo) {
                case 1:
                    System.out.println("Ha seleccionado Turismo.");
                    tipo = "Turismo";
                    break;
                case 2:
                    System.out.println("Ha seleccionado Motocicleta.");
                    tipo = "Motocicleta";
                    break;
                case 3:
                    System.out.println("Ha seleccionado Vehículo Industrial.");
                    tipo = "VehiculoIndustrial";
                    break;
                default:
                    System.out.println("Opción inválida. Por favor, seleccione un tipo de vehículo válido.");
                    continue; // Volver a pedir la selección
            }

            System.out.println("Vehiculos disponibles");

            System.out.println("Estimado Sr./Sra. " + cliente.getNombre() + "\n seleccione categoría.");
            System.out.println("Introduzca el número correspondiente a la categoría que desea alquilar:");
            System.out.println("1. Normal, 2. Superior, 3. Especial, 4.Cualquiera: ");

            int categoriaVehiculo = KeyBoard.readInt();

            switch (categoriaVehiculo) {
                case 1:
                    System.out.println("Ha seleccionado Categoría Normal.");
                    elegibles = obtenerVehiculos(tipo, Categoria.NORMAL);
                    break;
                case 2:
                    System.out.println("Ha seleccionado Categoría Superior.");
                    elegibles = obtenerVehiculos(tipo, Categoria.SUPERIOR);
                    break;
                case 3:
                    System.out.println("Ha seleccionado Categoría Especial.");
                    elegibles = obtenerVehiculos(tipo, Categoria.ESPECIAL);
                    break;
                case 4:
                    System.out.println("Ha seleccionado cualquier categoría.");
                    elegibles = obtenerVehiculos(tipo);
                    break;
                default:
                    System.out.println("Categoría no válida.");
                    continue;
            }

            if (elegibles.length == 0) {
                System.out.println("No hay vehículos del tipo y categoría seleccionados.");
                continue;
            }

            System.out.println("Coches elegibles");

            for(int i = 0; i < elegibles.length; i++){
                System.out.println(i + " ---> " + elegibles[i]);
            }


            System.out.println("Introduzca número coche (sólo si está disponible)");
            int seleccion = KeyBoard.readInt();

            if (seleccion < 0 || seleccion >= elegibles.length) {
                System.out.println("Número de vehículo no válido.");
                continue;
            }

            if (!elegibles[seleccion].isDisponible()) {         
                System.out.println("El vehículo seleccionado no está disponible.");
                continue;
            }

            vehiculo = elegibles[seleccion];
            seleccionado = true;
        }
        return vehiculo;
    }

    public void listarAlquileres (){
        System.out.println("Listado de alquileres");
        for (Alquiler alq: alquileres){
            if (alq != null) {
                System.out.println(alq);
            }
        }
        System.out.println();
    }

    public void listarVehiculos(){
        System.out.println("Listado de vehículos");
        for (Vehiculo veh: vehiculos){
            if (veh != null) {
                System.out.println(veh);
            }       
        }
        System.out.println();
    }


    public static void main(String [] args){
        GestorAlquileresApp app = new GestorAlquileresApp();
        app.menuPrincipal();
    }

}
