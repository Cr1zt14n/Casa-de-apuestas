import java.util.*;

public class Main {

    static Scanner sc = new Scanner(System.in);
    static CasaDeApuestas casa = new CasaDeApuestas("BetMaster Console");

    public static void main(String[] args) {

        int op;
        boolean salir = false;

        // Esta parte es el menu principal
        while (!salir) {

            System.out.println("\n=== CASA DE APUESTAS ===");
            System.out.println("1. Registrar jugador");
            System.out.println("2. Registrar evento");
            System.out.println("3. Crear apuesta");
            System.out.println("4. Listar tickets");
            System.out.println("5. Mostrar saldo de jugador"); // función extra
            System.out.println("0. Salir");
            System.out.print("Opcion: ");
            op = sc.nextInt();
            sc.nextLine();

            switch (op) {

                case 1:
                    registrarJugador();
                    break;

                case 2:
                    registrarEvento();
                    break;

                case 3:
                    crearApuesta();
                    break;

                case 4:
                    listarTickets();
                    break;

                case 5:
                    mostrarSaldo(); // función extra
                    break;

                case 0:
                    salir = true;
                    break;

                default:
                    System.out.println("Opcion invalida");
            }
        }
    }

    // Registrar jugador
    static void registrarJugador() {
        System.out.print("Nombre: ");
        String nombre = sc.nextLine();

        System.out.print("ID: ");
        String id = sc.nextLine();

        System.out.print("Saldo inicial: ");
        double saldo = sc.nextDouble();

        Jugador j = new Jugador(nombre, id, saldo);
        casa.agregarJugador(j);

        System.out.println("Jugador registrado");
    }

    // Registrar evento
    static void registrarEvento() {
        System.out.print("Codigo: ");
        String cod = sc.nextLine();

        System.out.print("Descripcion: ");
        String desc = sc.nextLine();

        System.out.print("Cuota local: ");
        double cl = sc.nextDouble();

        System.out.print("Cuota empate: ");
        double ce = sc.nextDouble();

        System.out.print("Cuota visitante: ");
        double cv = sc.nextDouble();

        EventoDeportivo e = new EventoDeportivo(cod, desc, cl, ce, cv);
        casa.agregarEvento(e);

        System.out.println("Evento registrado");
    }

    // Crear apuesta (simple o multiple)
    static void crearApuesta() {

        System.out.print("ID jugador: ");
        String id = sc.nextLine();

        Jugador j = casa.buscarJugador(id);

        if (j == null) {
            System.out.println("Jugador no existe");
            return;
        }

        System.out.print("Monto apuesta: ");
        double monto = sc.nextDouble();
        sc.nextLine();

        // Validar saldo
        if (j.getSaldo() < monto) {
            System.out.println("Saldo insuficiente");
            return;
        }

        System.out.println("1. Apuesta simple");
        System.out.println("2. Apuesta multiple");
        int tipo = sc.nextInt();
        sc.nextLine();

        TicketApuesta ticket = new TicketApuesta("T" + (casa.tickets.size() + 1), j);

        if (tipo == 1) {

            LineaApuesta l = crearLinea();
            ticket.agregarLinea(l);

            Apuesta a = new ApuestaSimple(monto, j, l);

            j.descontarSaldo(monto);
            j.agregarTicket(ticket);
            casa.agregarTicket(ticket);

            System.out.println("Ganancia posible: " + a.calcularGananciaPotencial(monto));

        } else {

            System.out.print("Cuantas lineas: ");
            int n = sc.nextInt();
            sc.nextLine();

            List<LineaApuesta> lista = new ArrayList<>();

            for (int i = 0; i < n; i++) {
                lista.add(crearLinea());
                ticket.agregarLinea(lista.get(i));
            }

            Apuesta a = new ApuestaMultiple(monto, j, lista);

            j.descontarSaldo(monto);
            j.agregarTicket(ticket);
            casa.agregarTicket(ticket);

            System.out.println("Ganancia posible: " + a.calcularGananciaPotencial(monto));
        }

        System.out.println("Apuesta creada");
    }

    // Crear linea de apuesta
    static LineaApuesta crearLinea() {

        System.out.print("Codigo evento: ");
        String cod = sc.nextLine();

        EventoDeportivo e = casa.buscarEvento(cod);

        if (e == null) {
            System.out.println("Evento no existe");
            return null;
        }

        System.out.println("1. Local 2. Empate 3. Visitante");
        int op = sc.nextInt();
        sc.nextLine();

        TipoPronostico t = TipoPronostico.LOCAL;
        double cuota = e.cuotaLocal;

        if (op == 2) {
            t = TipoPronostico.EMPATE;
            cuota = e.cuotaEmpate;
        } else if (op == 3) {
            t = TipoPronostico.VISITANTE;
            cuota = e.cuotaVisitante;
        }

        return new LineaApuesta(e, t, cuota);
    }

    // Listar tickets
    static void listarTickets() {

        for (TicketApuesta t : casa.tickets) {
            System.out.println("Ticket: " + t.codigo + " Jugador: " + t.jugador.nombre);
        }
    }

    // Funcion extra: mostrar saldo
    static void mostrarSaldo() {
        System.out.print("ID jugador: ");
        String id = sc.nextLine();

        Jugador j = casa.buscarJugador(id);

        if (j != null) {
            System.out.println("Saldo: " + j.getSaldo());
        } else {
            System.out.println("No existe");
        }
    }
}

// ================= CLASES =================

// Agregacion con jugadores y eventos
class CasaDeApuestas {
    String nombre;
    List<Jugador> jugadores = new ArrayList<>();
    List<EventoDeportivo> eventos = new ArrayList<>();
    List<TicketApuesta> tickets = new ArrayList<>();

    public CasaDeApuestas(String nombre) {
        this.nombre = nombre;
    }

    public void agregarJugador(Jugador j) {
        jugadores.add(j);
    }

    public void agregarEvento(EventoDeportivo e) {
        eventos.add(e);
    }

    public void agregarTicket(TicketApuesta t) {
        tickets.add(t);
    }

    public Jugador buscarJugador(String id) {
        for (Jugador j : jugadores) {
            if (j.id.equals(id)) return j;
        }
        return null;
    }

    public EventoDeportivo buscarEvento(String cod) {
        for (EventoDeportivo e : eventos) {
            if (e.codigo.equals(cod)) return e;
        }
        return null;
    }
}

// Clase abstracta
abstract class Persona {
    String nombre;

    public Persona(String nombre) {
        this.nombre = nombre;
    }

    public abstract String getIdentificador();
}

// Jugador hereda
class Jugador extends Persona {
    String id;
    double saldo;
    List<TicketApuesta> tickets = new ArrayList<>();

    public Jugador(String nombre, String id, double saldo) {
        super(nombre);
        this.id = id;
        this.saldo = saldo;
    }

    public void agregarTicket(TicketApuesta t) {
        tickets.add(t);
    }

    public void descontarSaldo(double m) {
        saldo -= m;
    }

    public double getSaldo() {
        return saldo;
    }

    @Override
    public String getIdentificador() {
        return id;
    }
}

// Evento
class EventoDeportivo {
    String codigo, descripcion;
    double cuotaLocal, cuotaEmpate, cuotaVisitante;

    public EventoDeportivo(String c, String d, double cl, double ce, double cv) {
        codigo = c;
        descripcion = d;
        cuotaLocal = cl;
        cuotaEmpate = ce;
        cuotaVisitante = cv;
    }
}

// Composición
class TicketApuesta {
    String codigo;
    Jugador jugador;
    List<LineaApuesta> lineas = new ArrayList<>();

    public TicketApuesta(String c, Jugador j) {
        codigo = c;
        jugador = j;
    }

    public void agregarLinea(LineaApuesta l) {
        if (l != null) lineas.add(l);
    }
}

// Linea
class LineaApuesta {
    EventoDeportivo evento;
    TipoPronostico pronostico;
    double cuotaSeleccionada;

    public LineaApuesta(EventoDeportivo e, TipoPronostico t, double c) {
        evento = e;
        pronostico = t;
        cuotaSeleccionada = c;
    }
}

// Enum
enum TipoPronostico {
    LOCAL, EMPATE, VISITANTE
}

// Interface
interface CalculableGanancia {
    double calcularGananciaPotencial(double monto);
}

// Clase abstracta
abstract class Apuesta implements CalculableGanancia {
    double monto;
    Jugador jugador;

    public Apuesta(double m, Jugador j) {
        monto = m;
        jugador = j;
    }
}

// Apuesta simple
class ApuestaSimple extends Apuesta {

    LineaApuesta linea;

    public ApuestaSimple(double m, Jugador j, LineaApuesta l) {
        super(m, j);
        linea = l;
    }

    public double calcularGananciaPotencial(double monto) {
        return monto * linea.cuotaSeleccionada;
    }
}

// Apuesta multiple
class ApuestaMultiple extends Apuesta {

    List<LineaApuesta> lineas;

    public ApuestaMultiple(double m, Jugador j, List<LineaApuesta> l) {
        super(m, j);
        lineas = l;
    }

    public double calcularGananciaPotencial(double monto) {

        double prod = 1;

        for (LineaApuesta l : lineas) {
            prod *= l.cuotaSeleccionada;
        }

        return monto * prod;
    }
}