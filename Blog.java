package logica;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Blog {

    private static int contadorCodigos = 0;

    private int consecutivo;
    private int codigo;
    private String nombre;
    private String descripcion;
    private LocalDateTime fechaCreacion;

    private Map<Integer, Publicacion> publicaciones;

    public Blog(String nombre, String descripcion) {
        this.nombre = nombre;
        this.descripcion = descripcion;
        this.fechaCreacion = LocalDateTime.now();
        this.publicaciones = new HashMap<>();
        this.consecutivo = 0;
        contadorCodigos++;
        this.codigo = contadorCodigos;
    }

    public int getCodigo() {
        return codigo;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String desc) {
        this.descripcion = desc;
    }

    public LocalDateTime getFechaCreacion() {
        return fechaCreacion;
    }

    public void crearPublicacion(String titulo, String texto, String nombreCreador) {
        consecutivo++;
        Publicacion p = new Publicacion(consecutivo, titulo, texto, nombreCreador);
        publicaciones.put(consecutivo, p);
    }

    public Map<Integer, String> obtenerTitulosPublicacion() {
        Map<Integer, String> titulos = new HashMap<>();
        for (Map.Entry<Integer, Publicacion> entry : publicaciones.entrySet()) {
            titulos.put(entry.getKey(), entry.getValue().getTitulo());
        }
        return titulos;
    }

    public void agregarComentario(int codPub, String email, String ip, String texto) {
        Publicacion p = publicaciones.get(codPub);
        if (p != null) {
            p.agregarComentario(email, ip, texto);
        } else {
            System.out.println("No se encuentra una publicación con el código: " + codPub);
        }
    }

    public void borrarComentario(int codPub, int posicion) {
        Publicacion p = publicaciones.get(codPub);
        if (p != null) {
            p.eliminarComentario(posicion);
        } else {
            System.out.println("No se encuentra una publicación con el código: " + codPub);
        }
    }

    public List<Publicacion> publicaciones() {
        return new ArrayList<>(publicaciones.values());
    }
}