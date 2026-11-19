public class ModuloCorreo implements ObservadorTarea {
    private String correoDestino;
    public ModuloCorreo(String correoDestino){
        this.correoDestino = correoDestino;
    }
    @Override
    public void actualizar(String tituloTarea, String nuevoEstado){
        //Reacciona enviando el aviso por correo cuando cambia la tarea
        System.out.println("Correo enviado a " +correoDestino+ ": La tarea '" +tituloTarea+ "' ahora está " +nuevoEstado);
    }
}