public class ModuloEstadisticas implements ObservadorTarea {
    private int tareasCompletadas = 0;
    @Override
    public void actualizar(String tituloTarea, String nuevoEstado){
        //Suma al contador solo si la tarea pasó a completada
        if(nuevoEstado.equalsIgnoreCase("COMPLETADA")){
            tareasCompletadas++;
            System.out.println("Estadísticas: Tarea '" +tituloTarea+ "' finalizada. Total completadas: " +tareasCompletadas);
        }else{
            System.out.println("Estadísticas: Registro actualizado para '" +tituloTarea+ "' (" +nuevoEstado+ ")");
        }
    }
}