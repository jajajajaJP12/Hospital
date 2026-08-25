
public class Colaprioridad {
    private Paciente[] elementos;
    private int cantidad;
    private int capacidad;

    public Colaprioridad(int capacidad) {
        this.capacidad = capacidad;
        this.elementos = new Paciente[capacidad];
        this.cantidad = 0;
    }

    public boolean estaVacia(){return cantidad == 0;}
    public boolean estaLlena(){return cantidad == capacidad;}

    public void registrar(Paciente p){
        if(estaLlena()) {
            System.out.println("Error: sala llena");
            return;
        }
        elementos[cantidad] = p;
        cantidad++;
    }

    public Paciente atenderSiguiente(){
        if(estaVacia()){
            System.out.println("Error: no hay pacientes");
            return null;
        }

        int idMasGrave = 0;
        for(int i = 1; i < cantidad; i++){
            if(elementos[i].gravedad > elementos[idMasGrave].gravedad){
                idMasGrave = i;
            }
        }
        Paciente atendido = elementos[idMasGrave];

        for(int j = idMasGrave; j < cantidad - 1; j++){
            elementos[j] = elementos[j + 1];
        }
        cantidad--;
        return atendido;
    }

    public void mostrarPacientes() {

    if (estaVacia()) {
        System.out.println("No hay pacientes en espera.");
        return;
    }

    System.out.println("Pacientes en espera:");

    for (int i = 0; i < cantidad; i++) {
        System.out.println((i + 1) + ". " + elementos[i]);
    }
}

}