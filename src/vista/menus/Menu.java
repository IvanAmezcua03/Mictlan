package vista.menus;

import controlador.arbol.ControladorArbol;
import controlador.archivo.ControladorArchivo;
import controlador.pariente.ControladorPariente;
import controlador.solicitud.ControladorSolicitud;
import controlador.usuario.ControladorUsuario;
import modelo.arbol.Arbol;
import modelo.arbol.NodoArbol;
import modelo.archivo.Archivo;
import modelo.archivo.NodoArchivo;
import modelo.pariente.NodoPariente;
import modelo.pariente.Pariente;
import modelo.retroalimentacion.Retroalimentacion;
import modelo.solicitud.NodoSolicitud;
import modelo.solicitud.Solicitud;
import modelo.usuario.NodoUsuario;
import modelo.usuario.Usuario;
import utilidades.GenerarID;
import vista.contenedores.menuVentana;
import vista.formularios.*;
import vista.tablas.datosTabla;

import javax.swing.*;
import java.awt.*;
import java.nio.file.Path;
import java.nio.file.Paths;

import static utilidades.Constantes.BASE_DIRECTORY;

public class Menu {
    private final JMenuBar menuBar;

    public Menu(JFrame inicioSesion, JFrame menuVentana, String usuarioRol, JDesktopPane desktopPane,
                Usuario usuarios, Pariente parientes, Arbol arboles, Archivo archivos,
                Retroalimentacion retroalimentacion, Solicitud solicitudes,
                String usuarioIDLoggeado, String usuarioMembresia) {
        menuBar = new JMenuBar();

        // Iconos
        ImageIcon usuariosIcono = new ImageIcon("src/assets/icons/usuario.png");
        Image usuarioImagen = usuariosIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        usuariosIcono = new ImageIcon(usuarioImagen);

        ImageIcon mostrarIcono = new ImageIcon("src/assets/icons/ojo.png");
        Image mostrarImagen = mostrarIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        mostrarIcono = new ImageIcon(mostrarImagen);

        ImageIcon registrarIcono = new ImageIcon("src/assets/icons/libreta.png");
        Image registrarImagen = registrarIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        registrarIcono = new ImageIcon(registrarImagen);

        ImageIcon buscarIcono = new ImageIcon("src/assets/icons/lupa.png");
        Image buscarImagen = buscarIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        buscarIcono = new ImageIcon(buscarImagen);

        ImageIcon eliminarIcono = new ImageIcon("src/assets/icons/papelera.png");
        Image eliminarImagen = eliminarIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        eliminarIcono = new ImageIcon(eliminarImagen);

        ImageIcon adminIcono = new ImageIcon("src/assets/icons/administrador.png");
        Image adminImagen = adminIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        adminIcono = new ImageIcon(adminImagen);

        ImageIcon buzonIcono = new ImageIcon("src/assets/icons/buzon.png");
        Image buzonImagen = buzonIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        buzonIcono = new ImageIcon(buzonImagen);

        ImageIcon parienteIcono = new ImageIcon("src/assets/icons/familia.png");
        Image parienteImagen = parienteIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        parienteIcono = new ImageIcon(parienteImagen);

        ImageIcon formularioIcono = new ImageIcon("src/assets/icons/formulario.png");
        Image formularioImagen = formularioIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        formularioIcono = new ImageIcon(formularioImagen);

        ImageIcon arbolIcono = new ImageIcon("src/assets/icons/arbolNavidad.png");
        Image arbolImagen = arbolIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        arbolIcono = new ImageIcon(arbolImagen);

        ImageIcon archivoIcono = new ImageIcon("src/assets/icons/archivo.png");
        Image archivoImagen = archivoIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        archivoIcono = new ImageIcon(archivoImagen);

        ImageIcon acercaDeIcono = new ImageIcon("src/assets/icons/acercaDe.png");
        Image acercaDeImagen = acercaDeIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        acercaDeIcono = new ImageIcon(acercaDeImagen);

        ImageIcon cerrarSesionIcono = new ImageIcon("src/assets/icons/logout.png");
        Image cerrarSesionImagen = cerrarSesionIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        cerrarSesionIcono = new ImageIcon(cerrarSesionImagen);

        ImageIcon menuIcono = new ImageIcon("src/assets/icons/casa.png");
        Image menuImagen = menuIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        menuIcono = new ImageIcon(menuImagen);

        ImageIcon inicioIcono = new ImageIcon("src/assets/icons/cempasuchil.png");
        Image inicioImagen = inicioIcono.getImage().getScaledInstance(16, 16, Image.SCALE_SMOOTH);
        inicioIcono = new ImageIcon(inicioImagen);

        if (usuarioRol.equals("ADMIN")) {
            // Usuario Menu
            JMenu usuarioCRD = new JMenu("Usuarios");
            usuarioCRD.setIcon(usuariosIcono);
            usuarioCRD.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem usuariosMostrar = new JMenuItem("Mostrar Usuarios");
            usuariosMostrar.setIcon(mostrarIcono);
            usuariosMostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem usuarioRegistrar = new JMenuItem("Registrar Usuarios");
            usuarioRegistrar.setIcon(registrarIcono);
            usuarioRegistrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem usuarioBuscar = new JMenuItem("Buscar Usuario");
            usuarioBuscar.setIcon(buscarIcono);
            usuarioBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem usuarioEliminar = new JMenuItem("Eliminar Usuario");
            usuarioEliminar.setIcon(eliminarIcono);
            usuarioEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            usuarioCRD.add(usuariosMostrar);
            usuarioCRD.add(usuarioBuscar);
            usuarioCRD.add(usuarioRegistrar);
            usuarioCRD.add(usuarioEliminar);

            menuBar.add(usuarioCRD);

            usuariosMostrar.addActionListener(_ -> {
                datosTabla datosTabla = new datosTabla(usuarioRol, 1, menuVentana, usuarios,
                        parientes, arboles, archivos);
                desktopPane.add(datosTabla);
                datosTabla.setVisible(true);
            });

            usuarioRegistrar.addActionListener(_ -> {
                crearUsuarioFormulario crearUsuarioFormulario =
                        new crearUsuarioFormulario(menuVentana, usuarios, 0);
                desktopPane.add(crearUsuarioFormulario);
                crearUsuarioFormulario.setVisible(true);
            });

            usuarioBuscar.addActionListener(_ -> {
                // Se usa un JOptionPane para obtener el ID del usuario a modificar
                String usuarioID = JOptionPane.showInputDialog("Ingrese el ID del usuario a buscar:");

                // Se verifica si el ID ingresado es válido
                if (usuarioID != null && !usuarioID.isEmpty()) {
                    // Se busca el usuario con el ID ingresado
                    NodoUsuario usuario = usuarios.recorrerUsuarios(usuarioID);

                    // Si el usuario no existe, se muestra un mensaje de error
                    if (usuario == null) {
                        JOptionPane.showMessageDialog(null, "El usuario con el ID ingresado no existe.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Si el usuario existe, se abre el formulario para modificarlo
                        JOptionPane.showMessageDialog(null, "¡Usuario encontrado!");
                        crearUsuarioFormulario crearUsuarioFormulario =
                                new crearUsuarioFormulario(menuVentana, usuarios, 1);
                        desktopPane.add(crearUsuarioFormulario);
                        crearUsuarioFormulario.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID de usuario.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            usuarioEliminar.addActionListener(_ -> {
                // Usar el pool de usuarios para eliminar al último usuario
                usuarios.popUsuario();
                try {
                    Path path = Paths.get(BASE_DIRECTORY, "Usuarios.json").normalize();
                    if (!path.startsWith(BASE_DIRECTORY)) {
                        throw new SecurityException("Invalid file path");
                    }
                    ControladorUsuario.serializarUsuario(usuarios, path.toString());
                    JOptionPane.showMessageDialog(null, "Primer usuario de la pila eliminado exitosamente.");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar el usuario.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Administrador Menu
            JMenu adminUsuarioMenu = new JMenu("Administrador");
            adminUsuarioMenu.setIcon(adminIcono);
            adminUsuarioMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem adminUsuarioBuzonSolicitudes = new JMenuItem("Buzón/Solicitudes");
            adminUsuarioBuzonSolicitudes.setIcon(buzonIcono);
            adminUsuarioBuzonSolicitudes.setCursor(new Cursor(Cursor.HAND_CURSOR));

            adminUsuarioMenu.add(adminUsuarioBuzonSolicitudes);

            menuBar.add(adminUsuarioMenu);

            adminUsuarioBuzonSolicitudes.addActionListener(_ -> {
                menuAdminVentana adminVentana = new menuAdminVentana(solicitudes, retroalimentacion, usuarioIDLoggeado, parientes, arboles, archivos);
                desktopPane.add(adminVentana);
                adminVentana.setVisible(true);
            });

            // Pariente Menu
            JMenu parienteMenu = new JMenu("Pariente");
            parienteMenu.setIcon(parienteIcono);
            parienteMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem parientesMostrar = new JMenuItem("Mostrar Parientes");
            parientesMostrar.setIcon(mostrarIcono);
            parientesMostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem parienteFormulario = new JMenuItem("Formulario Pariente");
            parienteFormulario.setIcon(formularioIcono);
            parienteFormulario.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem parienteBuscar = new JMenuItem("Buscar Pariente");
            parienteBuscar.setIcon(buscarIcono);
            parienteBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem parienteEliminar = new JMenuItem("Eliminar Pariente");
            parienteEliminar.setIcon(eliminarIcono);
            parienteEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            parienteMenu.add(parientesMostrar);
            parienteMenu.add(parienteBuscar);
            parienteMenu.add(parienteFormulario);
            parienteMenu.add(parienteEliminar);
            menuBar.add(parienteMenu);

            parientesMostrar.addActionListener(_ -> {
                datosTabla datosTabla = new datosTabla(usuarioRol, 2, menuVentana, usuarios,
                        parientes, arboles, archivos);
                desktopPane.add(datosTabla);
                datosTabla.setVisible(true);
            });

            parienteFormulario.addActionListener(_ -> {
                parienteVentana parienteVentana =
                        new parienteVentana(0, menuVentana, parientes, null, usuarioRol,
                                usuarioIDLoggeado, solicitudes);
                desktopPane.add(parienteVentana);
                parienteVentana.setVisible(true);
            });

            parienteBuscar.addActionListener(_ -> {
                // Se usa un JOptionPane para obtener el ID del pariente a buscar
                String parienteID = JOptionPane.showInputDialog("Ingrese el ID del pariente a buscar:");

                // Se verifica si el ID ingresado es válido
                if (parienteID != null && !parienteID.isEmpty()) {
                    // Se busca el pariente con el ID ingresado
                    NodoPariente pariente = parientes.recorrerParientes(parienteID);

                    // Si el pariente no existe, se muestra un mensaje de error
                    if (pariente == null) {
                        JOptionPane.showMessageDialog(null, "El pariente con el ID ingresado no existe.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Si el pariente existe, se abre el formulario para modificarlo
                        JOptionPane.showMessageDialog(null, "¡Pariente encontrado!");
                        parienteVentana parienteVentana = new parienteVentana(1, menuVentana, parientes,
                                parienteID, usuarioRol, usuarioIDLoggeado, solicitudes);
                        desktopPane.add(parienteVentana);
                        parienteVentana.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID de pariente.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            parienteEliminar.addActionListener(_ -> {
                // Usar la cola de parientes para eliminar al primer pariente
                parientes.desencolarPariente();
                try {
                    Path path = Paths.get(BASE_DIRECTORY, "Parientes.json").normalize();
                    if (!path.startsWith(BASE_DIRECTORY)) {
                        throw new SecurityException("Invalid file path");
                    }
                    ControladorPariente.serializarPariente(parientes, path.toString());
                    JOptionPane.showMessageDialog(null, "Primer pariente de la cola eliminado exitosamente.");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar el pariente.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Arbol Menu
            JMenu arbolMenu = new JMenu("Árbol");
            arbolMenu.setIcon(arbolIcono);
            arbolMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem arbolesMostrar = new JMenuItem("Mostrar Árbol");
            arbolesMostrar.setIcon(mostrarIcono);
            arbolesMostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem arbolFormulario = new JMenuItem("Formulario Árbol");
            arbolFormulario.setIcon(formularioIcono);
            arbolFormulario.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem arbolBuscar = new JMenuItem("Buscar Árbol");
            arbolBuscar.setIcon(buscarIcono);
            arbolBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem arbolEliminar = new JMenuItem("Eliminar Árbol");
            arbolEliminar.setIcon(eliminarIcono);
            arbolEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            arbolMenu.add(arbolesMostrar);
            arbolMenu.add(arbolBuscar);
            arbolMenu.add(arbolFormulario);
            arbolMenu.add(arbolEliminar);

            menuBar.add(arbolMenu);

            arbolesMostrar.addActionListener(_ -> {
                datosTabla datosTabla = new datosTabla(usuarioRol, 3, menuVentana, usuarios,
                        parientes, arboles, archivos);
                desktopPane.add(datosTabla);
                datosTabla.setVisible(true);
            });

            arbolFormulario.addActionListener(_ -> {
                arbolVentana arbolVentana =
                        new arbolVentana(0, menuVentana, arboles, parientes, null, usuarioRol,
                                usuarioIDLoggeado, solicitudes);
                desktopPane.add(arbolVentana);
                arbolVentana.setVisible(true);
            });

            arbolBuscar.addActionListener(_ -> {
                // Se usa un JOptionPane para obtener el ID del árbol a buscar
                String arbolID = JOptionPane.showInputDialog("Ingrese el ID del árbol a buscar:");

                // Se verifica si el ID ingresado es válido
                if (arbolID != null && !arbolID.isEmpty()) {
                    // Se busca el árbol con el ID ingresado
                    NodoArbol arbol = arboles.recorrerArboles(arbolID);

                    // Si el árbol no existe, se muestra un mensaje de error
                    if (arbol == null) {
                        JOptionPane.showMessageDialog(null, "El árbol con el ID ingresado no existe.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Si el árbol existe, se abre el formulario para modificarlo
                        JOptionPane.showMessageDialog(null, "¡Árbol encontrado!");
                        arbolVentana arbolVentana = new arbolVentana(1, menuVentana, arboles, parientes,
                                arbolID, usuarioRol, usuarioIDLoggeado, solicitudes);
                        desktopPane.add(arbolVentana);
                        arbolVentana.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID de árbol.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            arbolEliminar.addActionListener(_ -> {
                // Usar la cola de árboles para eliminar al primer árbol
                arboles.desencolarArbol();
                try {
                    Path path = Paths.get(BASE_DIRECTORY, "Arboles.json").normalize();
                    if (!path.startsWith(BASE_DIRECTORY)) {
                        throw new SecurityException("Invalid file path");
                    }
                    ControladorArbol.serializarArbol(arboles, path.toString());
                    JOptionPane.showMessageDialog(null, "Primer árbol de la cola eliminado exitosamente.");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar el árbol.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Archivo Menu
            JMenu archivoMenu = new JMenu("Archivo");
            archivoMenu.setIcon(archivoIcono);
            archivoMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem archivosMostrar = new JMenuItem("Mostrar Archivo");
            archivosMostrar.setIcon(mostrarIcono);
            archivosMostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem archivoFormulario = new JMenuItem("Formulario Archivo");
            archivoFormulario.setIcon(formularioIcono);
            archivoFormulario.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem archivoBuscar = new JMenuItem("Buscar Archivo");
            archivoBuscar.setIcon(buscarIcono);
            archivoBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem archivoEliminar = new JMenuItem("Eliminar Archivo");
            archivoEliminar.setIcon(eliminarIcono);
            archivoEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            archivoMenu.add(archivosMostrar);
            archivoMenu.add(archivoBuscar);
            archivoMenu.add(archivoFormulario);
            archivoMenu.add(archivoEliminar);

            menuBar.add(archivoMenu);

            archivosMostrar.addActionListener(_ -> {
                datosTabla datosTabla = new datosTabla(usuarioRol, 4, menuVentana, usuarios,
                        parientes, arboles, archivos);
                desktopPane.add(datosTabla);
                datosTabla.setVisible(true);
            });

            archivoFormulario.addActionListener(_ -> {
                archivosVentana archivosVentana =
                        new archivosVentana(0, menuVentana, archivos, parientes, null, usuarioRol,
                                usuarioIDLoggeado, solicitudes);
                desktopPane.add(archivosVentana);
                archivosVentana.setVisible(true);
            });

            archivoBuscar.addActionListener(_ -> {
                // Se usa un JOptionPane para obtener el ID del archivo a buscar
                String archivoID = JOptionPane.showInputDialog("Ingrese el ID del archivo a buscar:");

                // Se verifica si el ID ingresado es válido
                if (archivoID != null && !archivoID.isEmpty()) {
                    // Se busca el archivo con el ID ingresado
                    NodoArchivo archivo = archivos.recorrerArchivos(archivoID);

                    // Si el archivo no existe, se muestra un mensaje de error
                    if (archivo == null) {
                        JOptionPane.showMessageDialog(null, "El archivo con el ID " +
                                        "ingresado no existe.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Si el archivo existe, se abre el formulario para modificarlo
                        JOptionPane.showMessageDialog(null, "¡Archivo encontrado!");
                        archivosVentana archivosVentana = new archivosVentana(1, menuVentana, archivos,
                                parientes, archivoID, usuarioRol, usuarioIDLoggeado, solicitudes);
                        desktopPane.add(archivosVentana);
                        archivosVentana.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID de archivo.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            archivoEliminar.addActionListener(_ -> {
                // Usar la cola de archivos para eliminar al primer archivo
                archivos.desencolarArchivo();
                try {
                    Path path = Paths.get(BASE_DIRECTORY, "Archivos.json").normalize();
                    if (!path.startsWith(BASE_DIRECTORY)) {
                        throw new SecurityException("Invalid file path");
                    }
                    ControladorArchivo.serializarArchivo(archivos, path.toString());
                    JOptionPane.showMessageDialog(null, "Primer archivo de la cola eliminado exitosamente.");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "No se pudo eliminar el archivo.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Vista Usuario Menu
            JMenu vistaUsuarioMenu = new JMenu("Vista/Usuario");
            vistaUsuarioMenu.setIcon(mostrarIcono);
            vistaUsuarioMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem usuarioPerfil = new JMenuItem("Usuario Perfil");
            usuarioPerfil.setIcon(usuariosIcono);
            usuarioPerfil.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem usuarioMenu = new JMenuItem("Usuario Menu");
            usuarioMenu.setIcon(menuIcono);
            usuarioMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem buzonQuejasSugerencias = new JMenuItem("Buzón Quejas/Sugerencias");
            buzonQuejasSugerencias.setIcon(buzonIcono);
            buzonQuejasSugerencias.setCursor(new Cursor(Cursor.HAND_CURSOR));

            vistaUsuarioMenu.add(usuarioPerfil);
            vistaUsuarioMenu.add(usuarioMenu);
            vistaUsuarioMenu.add(buzonQuejasSugerencias);
            menuBar.add(vistaUsuarioMenu);

            usuarioPerfil.addActionListener(_ -> {
                // Se obtiene el usuario de la sesión actual
                NodoUsuario usuario = usuarios.getUsuario();

                // Si el usuario no existe, se muestra un mensaje de error
                if (usuario == null) {
                    JOptionPane.showMessageDialog(null, "No hay un usuario en la sesión actual.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Si el usuario existe, se abre la ventana de perfil de usuario
                    perfilUsuarioVentana perfilUsuarioVentana = new perfilUsuarioVentana(usuarios, usuarioIDLoggeado);
                    desktopPane.add(perfilUsuarioVentana);
                    perfilUsuarioVentana.setVisible(true);
                }
            });

            usuarioMenu.addActionListener(_ -> {
                menuUsuarioVentana usuarioVentana = new menuUsuarioVentana(retroalimentacion, usuarioIDLoggeado, solicitudes);
                desktopPane.add(usuarioVentana);
                usuarioVentana.setVisible(true);
            });

            buzonQuejasSugerencias.addActionListener(_ -> {
                buzonQuejasSugerenciasVentana quejasSugerencias = new buzonQuejasSugerenciasVentana(retroalimentacion, usuarioIDLoggeado);
                desktopPane.add(quejasSugerencias);
                quejasSugerencias.setVisible(true);
            });

            // Acerca de menu
            JMenu menuAcercaDe = new JMenu("Acerca de");
            menuAcercaDe.setIcon(acercaDeIcono);
            menuAcercaDe.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem devsItem = new JMenuItem("Devs");
            devsItem.setIcon(adminIcono);
            devsItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
            devsItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(null, """
                        Nombres de los desarrolladores:
                        Galio Marcelo Gutiérrez Hernández.
                        Michael Arturo Contreras Gilpin.
                        Ivan Alejandro Luján Amezcua.
                        """);
            });
            menuAcercaDe.add(devsItem);

            menuBar.add(menuAcercaDe);

            // Cerrar Sesión Menu
            JMenu cerrarSesionMenu = new JMenu("Cerrar Sesión");
            cerrarSesionMenu.setIcon(cerrarSesionIcono);
            cerrarSesionMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem cerrarSesion = new JMenuItem("Cerrar Sesión");
            cerrarSesion.setIcon(cerrarSesionIcono);
            cerrarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));

            cerrarSesionMenu.add(cerrarSesion);
            menuBar.add(cerrarSesionMenu);

            cerrarSesion.addActionListener(_ -> {
                // ActionListener code for Cerrar Sesión
                // Dispose the current menu window
                menuVentana.dispose();

                // Make the login window visible again
                inicioSesion.setVisible(true);
            });

        }

        // -------------------------------------------------------------------------------------------------------------------------------------------------------

        else if (usuarioRol.equals("USUARIO")) {
            JMenu vistaUsuarioMenu = new JMenu("Inicio");
            vistaUsuarioMenu.setIcon(inicioIcono);
            vistaUsuarioMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem usuarioPerfil = new JMenuItem("Mi Perfil");
            usuarioPerfil.setIcon(usuariosIcono);
            usuarioPerfil.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem usuarioMenu = new JMenuItem("Menú");
            usuarioMenu.setIcon(menuIcono);
            usuarioMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem buzonQuejasSugerencias = new JMenuItem("Buzón Quejas/Sugerencias");
            buzonQuejasSugerencias.setIcon(buzonIcono);
            buzonQuejasSugerencias.setCursor(new Cursor(Cursor.HAND_CURSOR));

            vistaUsuarioMenu.add(usuarioPerfil);
            if(!usuarioMembresia.equals("Free")){
                vistaUsuarioMenu.add(usuarioMenu);
                vistaUsuarioMenu.add(buzonQuejasSugerencias);
            }

            menuBar.add(vistaUsuarioMenu);

            usuarioPerfil.addActionListener(_ -> {
                // Se obtiene el usuario de la sesión actual
                NodoUsuario usuario = usuarios.getUsuario();

                // Si el usuario no existe, se muestra un mensaje de error
                if (usuario == null) {
                    JOptionPane.showMessageDialog(null, "No hay un usuario en la sesión actual.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Si el usuario existe, se abre la ventana de perfil de usuario
                    perfilUsuarioVentana perfilUsuarioVentana = new perfilUsuarioVentana(usuarios, usuarioIDLoggeado);
                    desktopPane.add(perfilUsuarioVentana);
                    perfilUsuarioVentana.setVisible(true);
                }
            });
            usuarioMenu.addActionListener(_ -> {
                menuUsuarioVentana usuarioVentana = new menuUsuarioVentana(retroalimentacion, usuarioIDLoggeado, solicitudes);
                desktopPane.add(usuarioVentana);
                usuarioVentana.setVisible(true);
            });
            buzonQuejasSugerencias.addActionListener(_ -> {
                buzonQuejasSugerenciasVentana quejasSugerencias = new buzonQuejasSugerenciasVentana(retroalimentacion, usuarioIDLoggeado);
                desktopPane.add(quejasSugerencias);
                quejasSugerencias.setVisible(true);
            });

            // Pariente Menu
            JMenu parienteMenu = new JMenu("Pariente");
            parienteMenu.setIcon(parienteIcono);
            parienteMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem parientesMostrar = new JMenuItem("Mostrar Parientes");
            parientesMostrar.setIcon(mostrarIcono);
            parientesMostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem parienteFormulario = new JMenuItem("Formulario Pariente");
            parienteFormulario.setIcon(formularioIcono);
            parienteFormulario.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem parienteBuscar = new JMenuItem("Buscar Pariente");
            parienteBuscar.setIcon(buscarIcono);
            parienteBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem parienteEliminar = new JMenuItem("Eliminar Pariente");
            parienteEliminar.setIcon(eliminarIcono);
            parienteEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            parienteMenu.add(parientesMostrar);
            parienteMenu.add(parienteBuscar);
            if(!usuarioMembresia.equals("Free")){
                parienteMenu.add(parienteFormulario);
                parienteMenu.add(parienteEliminar);
            }

            menuBar.add(parienteMenu);

            parientesMostrar.addActionListener(_ -> {
                datosTabla datosTabla = new datosTabla(usuarioRol, 2, menuVentana, usuarios,
                        parientes, arboles, archivos);
                desktopPane.add(datosTabla);
                datosTabla.setVisible(true);
            });

            parienteFormulario.addActionListener(_ -> {
                parienteVentana parienteVentana =
                        new parienteVentana(0, menuVentana, parientes, null, usuarioRol,
                                usuarioIDLoggeado, solicitudes);
                desktopPane.add(parienteVentana);
                parienteVentana.setVisible(true);
            });

            parienteBuscar.addActionListener(_ -> {
                // Se usa un JOptionPane para obtener el ID del pariente a buscar
                String parienteID = JOptionPane.showInputDialog("Ingrese el ID del pariente a buscar:");

                // Se verifica si el ID ingresado es válido
                if (parienteID != null && !parienteID.isEmpty()) {
                    // Se busca el pariente con el ID ingresado
                    NodoPariente pariente = parientes.recorrerParientes(parienteID);

                    // Si el pariente no existe, se muestra un mensaje de error
                    if (pariente == null) {
                        JOptionPane.showMessageDialog(null, "El pariente con el ID ingresado no existe.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Si el pariente existe, se abre el formulario para modificarlo
                        JOptionPane.showMessageDialog(null, "¡Pariente encontrado!");
                        parienteVentana parienteVentana = new parienteVentana(1, menuVentana, parientes,
                                parienteID, usuarioRol, usuarioIDLoggeado, solicitudes);
                        desktopPane.add(parienteVentana);
                        parienteVentana.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID de pariente.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            parienteEliminar.addActionListener(_ -> {
                GenerarID generador = new GenerarID();
                String solicitudID = generador.generarID();
                String solicitudTipo = "Eliminar Pariente";
                String solicitud = "Solicitud para eliminar el primer pariente de la cola";
                String solicitudEstado = "Pendiente";

                NodoSolicitud nuevaSolicitud = new NodoSolicitud(solicitudID, solicitudTipo, solicitud, solicitudEstado, usuarioIDLoggeado);
                solicitudes.agregarSolicitud(nuevaSolicitud);

                try {
                    Path path = Paths.get(BASE_DIRECTORY, "Solicitudes.json").normalize();
                    if (!path.startsWith(BASE_DIRECTORY)) {
                        throw new SecurityException("Invalid file path");
                    }
                    ControladorSolicitud.serializarSolicitud(solicitudes, path.toString());
                    JOptionPane.showMessageDialog(null, "Solicitud de eliminación de pariente enviada exitosamente.");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "No se pudo enviar la solicitud de eliminación de pariente.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Arbol Menu
            JMenu arbolMenu = new JMenu("Árbol");
            arbolMenu.setIcon(arbolIcono);
            arbolMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem arbolesMostrar = new JMenuItem("Mostrar Árbol");
            arbolesMostrar.setIcon(mostrarIcono);
            arbolesMostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem arbolFormulario = new JMenuItem("Formulario Árbol");
            arbolFormulario.setIcon(formularioIcono);
            arbolFormulario.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem arbolBuscar = new JMenuItem("Buscar Árbol");
            arbolBuscar.setIcon(buscarIcono);
            arbolBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem arbolEliminar = new JMenuItem("Eliminar Árbol");
            arbolEliminar.setIcon(eliminarIcono);
            arbolEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            arbolMenu.add(arbolesMostrar);
            arbolMenu.add(arbolBuscar);
            if(!usuarioMembresia.equals("Free")){
                arbolMenu.add(arbolFormulario);
                arbolMenu.add(arbolEliminar);
            }

            menuBar.add(arbolMenu);

            arbolesMostrar.addActionListener(_ -> {
                datosTabla datosTabla = new datosTabla(usuarioRol, 3, menuVentana, usuarios,
                        parientes, arboles, archivos);
                desktopPane.add(datosTabla);
                datosTabla.setVisible(true);
            });

            arbolFormulario.addActionListener(_ -> {
                arbolVentana arbolVentana =
                        new arbolVentana(0, menuVentana, arboles, parientes, null, usuarioRol,
                usuarioIDLoggeado, solicitudes);
                desktopPane.add(arbolVentana);
                arbolVentana.setVisible(true);
            });

            arbolBuscar.addActionListener(_ -> {
                // Se usa un JOptionPane para obtener el ID del árbol a buscar
                String arbolID = JOptionPane.showInputDialog("Ingrese el ID del árbol a buscar:");

                // Se verifica si el ID ingresado es válido
                if (arbolID != null && !arbolID.isEmpty()) {
                    // Se busca el árbol con el ID ingresado
                    NodoArbol arbol = arboles.recorrerArboles(arbolID);

                    // Si el árbol no existe, se muestra un mensaje de error
                    if (arbol == null) {
                        JOptionPane.showMessageDialog(null, "El árbol con el ID ingresado no existe.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Si el árbol existe, se abre el formulario para modificarlo
                        JOptionPane.showMessageDialog(null, "¡Árbol encontrado!");
                        arbolVentana arbolVentana = new arbolVentana(1, menuVentana, arboles, parientes,
                                arbolID, usuarioRol, usuarioIDLoggeado, solicitudes);
                        desktopPane.add(arbolVentana);
                        arbolVentana.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID de árbol.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            arbolEliminar.addActionListener(_ -> {
                GenerarID generador = new GenerarID();
                String solicitudID = generador.generarID();
                String solicitudTipo = "Eliminar Árbol";
                String solicitud = "Solicitud para eliminar el primer árbol de la cola";
                String solicitudEstado = "Pendiente";

                NodoSolicitud nuevaSolicitud = new NodoSolicitud(solicitudID, solicitudTipo, solicitud, solicitudEstado, usuarioIDLoggeado);
                solicitudes.agregarSolicitud(nuevaSolicitud);

                try {
                    Path path = Paths.get(BASE_DIRECTORY, "Solicitudes.json").normalize();
                    if (!path.startsWith(BASE_DIRECTORY)) {
                        throw new SecurityException("Invalid file path");
                    }
                    ControladorSolicitud.serializarSolicitud(solicitudes, path.toString());
                    JOptionPane.showMessageDialog(null, "Solicitud de eliminación de árbol enviada exitosamente.");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "No se pudo enviar la solicitud de eliminación de árbol.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Archivo Menu
            JMenu archivoMenu = new JMenu("Archivo");
            archivoMenu.setIcon(archivoIcono);
            archivoMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem archivosMostrar = new JMenuItem("Mostrar Archivo");
            archivosMostrar.setIcon(mostrarIcono);
            archivosMostrar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem archivoFormulario = new JMenuItem("Formulario Archivo");
            archivoFormulario.setIcon(formularioIcono);
            archivoFormulario.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem archivoBuscar = new JMenuItem("Buscar Archivo");
            archivoBuscar.setIcon(buscarIcono);
            archivoBuscar.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem archivoEliminar = new JMenuItem("Eliminar Archivo");
            archivoEliminar.setIcon(eliminarIcono);
            archivoEliminar.setCursor(new Cursor(Cursor.HAND_CURSOR));

            archivoMenu.add(archivosMostrar);
            archivoMenu.add(archivoBuscar);
            if(!usuarioMembresia.equals("Free")){
                archivoMenu.add(archivoFormulario);
                archivoMenu.add(archivoEliminar);
            }

            menuBar.add(archivoMenu);

            archivosMostrar.addActionListener(_ -> {
                datosTabla datosTabla = new datosTabla(usuarioRol, 4, menuVentana, usuarios,
                        parientes, arboles, archivos);
                desktopPane.add(datosTabla);
                datosTabla.setVisible(true);
            });

            archivoFormulario.addActionListener(_ -> {
                archivosVentana archivosVentana =
                        new archivosVentana(0, menuVentana, archivos, parientes, null, usuarioRol,
                usuarioIDLoggeado, solicitudes);
                desktopPane.add(archivosVentana);
                archivosVentana.setVisible(true);
            });

            archivoBuscar.addActionListener(_ -> {
                // Se usa un JOptionPane para obtener el ID del archivo a buscar
                String archivoID = JOptionPane.showInputDialog("Ingrese el ID del archivo a buscar:");

                // Se verifica si el ID ingresado es válido
                if (archivoID != null && !archivoID.isEmpty()) {
                    // Se busca el archivo con el ID ingresado
                    NodoArchivo archivo = archivos.recorrerArchivos(archivoID);

                    // Si el archivo no existe, se muestra un mensaje de error
                    if (archivo == null) {
                        JOptionPane.showMessageDialog(null, "El archivo con el ID " +
                                        "ingresado no existe.",
                                "Error", JOptionPane.ERROR_MESSAGE);
                    } else {
                        // Si el archivo existe, se abre el formulario para modificarlo
                        JOptionPane.showMessageDialog(null, "¡Archivo encontrado!");
                        archivosVentana archivosVentana = new archivosVentana(1, menuVentana, archivos,
                                parientes, archivoID, usuarioRol, usuarioIDLoggeado, solicitudes);
                        desktopPane.add(archivosVentana);
                        archivosVentana.setVisible(true);
                    }
                } else {
                    JOptionPane.showMessageDialog(null, "Debe ingresar un ID de archivo.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            archivoEliminar.addActionListener(_ -> {
                GenerarID generador = new GenerarID();
                String solicitudID = generador.generarID();
                String solicitudTipo = "Eliminar Archivo";
                String solicitud = "Solicitud para eliminar el primer archivo de la cola";
                String solicitudEstado = "Pendiente";

                NodoSolicitud nuevaSolicitud = new NodoSolicitud(solicitudID, solicitudTipo, solicitud, solicitudEstado, usuarioIDLoggeado);
                solicitudes.agregarSolicitud(nuevaSolicitud);

                try {
                    Path path = Paths.get(BASE_DIRECTORY, "Solicitudes.json").normalize();
                    if (!path.startsWith(BASE_DIRECTORY)) {
                        throw new SecurityException("Invalid file path");
                    }
                    ControladorSolicitud.serializarSolicitud(solicitudes, path.toString());
                    JOptionPane.showMessageDialog(null, "Solicitud de eliminación de archivo enviada exitosamente.");
                } catch (Exception ex) {
                    ex.printStackTrace();
                    JOptionPane.showMessageDialog(null, "No se pudo enviar la solicitud de eliminación de archivo.",
                            "Error", JOptionPane.ERROR_MESSAGE);
                }
            });

            // Acerca de menu
            JMenu menuAcercaDe = new JMenu("Acerca de");
            menuAcercaDe.setIcon(acercaDeIcono);
            menuAcercaDe.setCursor(new Cursor(Cursor.HAND_CURSOR));

            JMenuItem devsItem = new JMenuItem("Devs");
            devsItem.setIcon(adminIcono);
            devsItem.setCursor(new Cursor(Cursor.HAND_CURSOR));
            devsItem.addActionListener(e -> {
                JOptionPane.showMessageDialog(null, """
                        Nombres de los desarrolladores:
                        Galio Marcelo Gutiérrez Hernández.
                        Michael Arturo Contreras Gilpin.
                        Ivan Alejandro Luján Amezcua.
                        """);
            });
            menuAcercaDe.add(devsItem);
            menuBar.add(menuAcercaDe);

            // Cerrar Sesión Menu
            JMenu cerrarSesionMenu = new JMenu("Cerrar Sesión");
            cerrarSesionMenu.setIcon(cerrarSesionIcono);
            cerrarSesionMenu.setCursor(new Cursor(Cursor.HAND_CURSOR));
            JMenuItem cerrarSesion = new JMenuItem("Cerrar Sesión");
            cerrarSesion.setIcon(cerrarSesionIcono);
            cerrarSesion.setCursor(new Cursor(Cursor.HAND_CURSOR));

            cerrarSesionMenu.add(cerrarSesion);
            menuBar.add(cerrarSesionMenu);

            cerrarSesion.addActionListener(_ -> {
                // ActionListener code for Cerrar Sesión
                // Dispose the current menu window
                menuVentana.dispose();

                // Make the login window visible again
                inicioSesion.setVisible(true);
            });

        }
    }

    public JMenuBar getMenuBar() {
        return menuBar;
    }
}