package modelo.retroalimentacion;

public class Retroalimentacion {

    private NodoRetroalimentacion retroalimentacion;
    private boolean retroalimentacionActualizar;

    public Retroalimentacion() {
        retroalimentacion = null;
        retroalimentacionActualizar = false;
    }

    public void agregarRetroalimentacion(NodoRetroalimentacion NR) {

        if(retroalimentacion == null){
            retroalimentacion = NR;
        } else {

            NodoRetroalimentacion aux = this.retroalimentacion;
            while(aux.getSiguiente() != null){
                aux = aux.getSiguiente();

            }

            aux.setSiguiente(NR);
        }
    }

    public boolean retroalimentacionVacia(){
        return retroalimentacion == null;
    }

    public String recorrerRetroalimentacion(){
        StringBuilder retroalimentacion = new StringBuilder();
        NodoRetroalimentacion aux = this.retroalimentacion;

        if(this.retroalimentacion == null){
            retroalimentacion = new StringBuilder("La lista está vacía.");
        } else {

            while(aux != null){
                StringBuilder info = new StringBuilder();
                informacionRetroalimentacion(info, aux);
                retroalimentacion.append(info).append("\n");
                aux = aux.getSiguiente();
            }
        }
        return retroalimentacion.toString();
    }

    public void eliminarRetroalimentacion(String retroalimentacionID){
        NodoRetroalimentacion aux = this.retroalimentacion;
        NodoRetroalimentacion anterior = null;
        StringBuilder info = new StringBuilder();
        boolean encontrado = false;
        while(aux != null){
            if(aux.getRetroalimentacionID().equals(retroalimentacionID)){
                if(anterior == null){
                    this.retroalimentacion = aux.getSiguiente();
                } else {
                    anterior.setSiguiente(aux.getSiguiente());
                }
                encontrado = true;
                informacionRetroalimentacion(info, aux);
                break;
            }
            anterior = aux;
            aux = aux.getSiguiente();
        }
        if(!encontrado){
            info = new StringBuilder("No se encontró la retroalimentación con el ID: ").append(retroalimentacionID);
        }
    }

    public void informacionRetroalimentacion(StringBuilder info, NodoRetroalimentacion aux){
        info.append("ID: ").append(aux.getRetroalimentacionID()).append("\n");
        info.append("Retroalimentación: ").append(aux.getRetroalimentacion()).append("\n");
        info.append("Estado: ").append(aux.getRetroalimentacionEstado()).append("\n");
        info.append("Usuario ID: ").append(aux.getRetroalimentacionUsuarioID()).append("\n");
    }

    public void actualizarEstadoRetroalimentacion(String retroalimentacionID, String retroalimentacionEstado) {
        NodoRetroalimentacion aux = this.retroalimentacion;
        while (aux != null) {
            if (aux.getRetroalimentacionID().equals(retroalimentacionID)) {
                aux.setRetroalimentacionEstado(retroalimentacionEstado);
                retroalimentacionActualizar = true;
                break;
            }
            aux = aux.getSiguiente();
        }
    }

    public NodoRetroalimentacion getRetroalimentacion() {
        return retroalimentacion;
    }
}
