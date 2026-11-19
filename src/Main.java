public class Main {
    public static void main(String[] args){
        Tarea tarea1 = new Tarea("Diseñar base de datos");
        //Creo los módulos externos usando la interfaz
        ObservadorTarea correo = new ModuloCorreo("equipo@proyecto.com");
        ObservadorTarea estadisticas = new ModuloEstadisticas();
        //Conecto los módulos a la tarea
        tarea1.suscribir(correo);
        tarea1.suscribir(estadisticas);
        //Cambio de estado: avisa a ambos módulos sin que Tarea los conozca
        tarea1.cambiarEstado("EN PROGRESO");
        tarea1.cambiarEstado("COMPLETADA");
        //Desuscribo el módulo de correo
        tarea1.desuscribir(correo);
        //Si se vuelve a abrir la tarea, ahora solo se entera el módulo de estadísticas
        tarea1.cambiarEstado("EN REVISIÓN");
    }
}