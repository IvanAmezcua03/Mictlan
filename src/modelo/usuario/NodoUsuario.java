package modelo.usuario;

public class NodoUsuario {

    // Atributos
    private String usuarioNombreID;
    private String usuarioNombreCompleto;
    private String usuarioContrasena;
    private String usuarioCorreo;
    private String usuarioTelefono;
    private String usuarioTipoDeMemebresia;
    private String usuarioMetoDePago;

    private UsuarioRol usuarioRol;

    private NodoUsuario aptSiguiente;

    public enum UsuarioRol {
        ADMIN, USUARIO
    }

    public NodoUsuario(String usuarioNombreID, String usuarioNombreCompleto, String usuarioContrasena,
                       String usuarioCorreo, String usuarioTelefono, String usuarioTipoDeMemebresia,
                       String usuarioMetoDePago, UsuarioRol usuarioRol) {
        this(usuarioNombreID, usuarioNombreCompleto, usuarioContrasena, usuarioCorreo, usuarioTelefono,
                usuarioTipoDeMemebresia, usuarioMetoDePago, usuarioRol, null);
    }

    public NodoUsuario(String usuarioNombreID, String usuarioNombreCompleto, String usuarioContrasena,
                       String usuarioCorreo, String usuarioTelefono, String usuarioTipoDeMemebresia,
                       String usuarioMetoDePago, UsuarioRol usuarioRol, NodoUsuario NU) {
        this.usuarioNombreID = usuarioNombreID;
        this.usuarioNombreCompleto = usuarioNombreCompleto;
        this.usuarioContrasena = usuarioContrasena;
        this.usuarioCorreo = usuarioCorreo;
        this.usuarioTelefono = usuarioTelefono;
        this.usuarioTipoDeMemebresia = usuarioTipoDeMemebresia;
        this.usuarioMetoDePago = usuarioMetoDePago;
        this.usuarioRol = usuarioRol;
        this.aptSiguiente = NU;
    }

    // Getters y Setters

    public String getUsuarioNombreID() {
        return usuarioNombreID;
    }

    public void setUsuarioNombreID(String usuarioNombreID) {
        this.usuarioNombreID = usuarioNombreID;
    }

    public String getUsuarioNombreCompleto() {
        return usuarioNombreCompleto;
    }

    public void setUsuarioNombreCompleto(String usuarioNombreCompleto) {
        this.usuarioNombreCompleto = usuarioNombreCompleto;
    }

    public String getUsuarioContrasena() {
        return usuarioContrasena;
    }

    public void setUsuarioContrasena(String usuarioContrasena) {
        this.usuarioContrasena = usuarioContrasena;
    }

    public String getUsuarioCorreo() {
        return usuarioCorreo;
    }

    public void setUsuarioCorreo(String usuarioCorreo) {
        this.usuarioCorreo = usuarioCorreo;
    }

    public String getUsuarioTelefono() {
        return usuarioTelefono;
    }

    public void setUsuarioTelefono(String usuarioTelefono) {
        this.usuarioTelefono = usuarioTelefono;
    }

    public String getUsuarioTipoDeMemebresia() {
        return usuarioTipoDeMemebresia;
    }

    public void setUsuarioTipoDeMemebresia(String usuarioTipoDeMemebresia) {
        this.usuarioTipoDeMemebresia = usuarioTipoDeMemebresia;
    }

    public String getUsuarioMetoDePago() {
        return usuarioMetoDePago;
    }

    public void setUsuarioMetoDePago(String usuarioMetoDePago) {
        this.usuarioMetoDePago = usuarioMetoDePago;
    }

    public UsuarioRol getUsuarioRol() {
        return usuarioRol;
    }

    public void setUsuarioRol(UsuarioRol usuarioRol) {
        this.usuarioRol = usuarioRol;
    }

    public NodoUsuario getAptSiguiente() {
        return aptSiguiente;
    }

    public void setAptSiguiente(NodoUsuario aptSiguiente) {
        this.aptSiguiente = aptSiguiente;
    }

}
