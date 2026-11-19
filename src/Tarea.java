import java.util.ArrayList;
import java.util.List;

public class Tarea{
    private String titulo;
    private String estado;
    //En vez de tener referencias directas a correo o estadísticas, solo guardo una lista de la interfaz
    private List<ObservadorTarea> oyentes;

    public Tarea(String titulo){
        this.titulo = titulo;
        this.estado = "PENDIENTE";
        this.oyentes = new ArrayList<>();
    }
    public void suscribir(ObservadorTarea oyente){
        if(oyente != null && !oyentes.contains(oyente)){
            oyentes.add(oyente);
        }
    }
    public void desuscribir(ObservadorTarea oyente) {
        oyentes.remove(oyente);
    }
    //Recorre la lista y avisa sin saber qué módulos concretos están escuchando
    private void notificar(){
        for (ObservadorTarea oyente : oyentes) {
            oyente.actualizar(titulo, estado);
        }
    }
    //Única responsabilidad de negocio: actualizar el estado y disparar la notificación
    public void cambiarEstado(String nuevoEstado){
        this.estado = nuevoEstado;
        System.out.println("\n[Tarea] '" +titulo+ "' cambió de estado a: " +estado);
        notificar();
    }
}