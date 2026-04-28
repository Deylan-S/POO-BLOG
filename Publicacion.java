package logica;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Publicacion {

    private int consecutivo;
    private int codigo;
    private String titulo;
    private String texto;
    private String nombreCreador;
    private LocalDateTime fechaPublicacion;

    private List<Comentario> comentarios;

    public Publicacion(int codigo, String titulo, String texto, String nombreCreador) {
        this.codigo = codigo;
        this.consecutivo = codigo;
        this.titulo = titulo;
        this.texto = texto;
        this.nombreCreador = nombreCreador;
        this.fechaPublicacion = LocalDateTime.now();
        this.comentarios = new ArrayList<Comentario>();
    }

    public void agregarComentario(String email, String ip, String texto) {
        Comentario c = new Comentario(email, ip, texto);
        comentarios.add(c);
    }

    public void eliminarComentario(int posicion) {
        if (posicion >= 0 && posicion < comentarios.size()) {
            comentarios.remove(posicion);
        } else {
            System.out.println("Posición de comentario inválida: " + posicion);
        }
    }

    public int getConsecutivo() { 
        return consecutivo; 
    }
    public int getCodigo() { 
        return codigo; 
    }
    public String getTitulo() { 
        return titulo; 
    }
    public String getTexto() { 
        return texto; 
    }
    public String getNombreCreador() { 
        return nombreCreador; 
    }
    public LocalDateTime getFechaPublicacion() { 
        return fechaPublicacion; 
    }
    public List<Comentario> getComentarios() { 
        return comentarios; 
    }

    public String toString() {
        String resultado = titulo + "\n\n";
        resultado += "Creado por: " + nombreCreador + " - ";
        resultado += fechaPublicacion.toString() + "\n\n";
        resultado += texto + "\n\n";
        resultado += "Comentarios: \n";
        if (comentarios.isEmpty()) {
            resultado += "No hay comentarios. ";
        } else {
            for (Comentario c : comentarios) {
                resultado += c.toString() + "\n";
            }
        }
        return resultado;
    }
}