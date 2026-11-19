//Interfaz común para desacoplar la tarea de los módulos que reaccionan a sus cambios
public interface ObservadorTarea{
    void actualizar(String tituloTarea, String nuevoEstado);
}