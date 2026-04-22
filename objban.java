
import java.time.LocalDateTime;

public class objban {
    private int  id;
    private String nombre;
    private LocalDateTime horadellegada;
    private String tipoServicio;
    private Boolean atendido;

    public objban() {
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public LocalDateTime getHoradellegada() {
        return horadellegada;
    }

    public void setHoradellegada(LocalDateTime horadellegada) {
        this.horadellegada = horadellegada;
    }

    public String getTipoServicio() {
        return tipoServicio;
    }

    public void setTipoServicio(String tipoServicio) {
        this.tipoServicio = tipoServicio;
    }

    public Boolean getAtendido() {
        return atendido;
    }

    public void setAtendido(Boolean atendido) {
        this.atendido = atendido;
    }





    
}
