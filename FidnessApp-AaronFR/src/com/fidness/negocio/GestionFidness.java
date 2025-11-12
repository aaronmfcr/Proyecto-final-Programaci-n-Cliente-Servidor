package com.fidness.negocio;

import com.fidness.modelo.*;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.Collectors;

public class GestionFidness {
    private List<Usuario> usuarios;
    private List<Ejercicio> catalogoEjercicios;
    private List<Rutina> rutinas;
    
    private AtomicInteger nextUserId = new AtomicInteger(1);
    private AtomicInteger nextEjercicioId = new AtomicInteger(1);
    private AtomicInteger nextRutinaId = new AtomicInteger(1);

    public GestionFidness() {
        this.usuarios = new ArrayList<>();
        this.catalogoEjercicios = new ArrayList<>();
        this.rutinas = new ArrayList<>();
        inicializarDatosDemo();
    }
    
    private void inicializarDatosDemo() {
        usuarios.add(new Usuario(nextUserId.getAndIncrement(), "aaron", "123"));
        usuarios.add(new Usuario(nextUserId.getAndIncrement(), "cliente", "456"));

        catalogoEjercicios.add(new Ejercicio(nextEjercicioId.getAndIncrement(), "Sentadilla", "Pierna", "Pies separados a la altura de los hombros, baja la cadera como si te sentaras."));
        catalogoEjercicios.add(new Ejercicio(nextEjercicioId.getAndIncrement(), "Press de Banca", "Pecho", "Acostado, baja la barra al pecho y empújala verticalmente."));
        catalogoEjercicios.add(new Ejercicio(nextEjercicioId.getAndIncrement(), "Curl de Biceps", "Brazo", "Mantén los codos pegados y sube la pesa hasta los hombros."));
        catalogoEjercicios.add(new Ejercicio(nextEjercicioId.getAndIncrement(), "Remo con Barra", "Espalda", "Inclínate, agarra la barra y jálala hacia el abdomen."));
    }

    /**
     * Implementa lógica de la HU1: Ingreso de usuario
     * @param usuario
     * @param password
     * @return Usuario autenticado
     * @throws UsuarioNoEncontradoException
     */
    public Usuario login(String usuario, String password) throws UsuarioNoEncontradoException {
        Usuario u = usuarios.stream()
            .filter(user -> user.getNombreUsuario().equalsIgnoreCase(usuario))
            .findFirst()
            .orElse(null);

        if (u == null || !u.getPasswordHash().equals(password)) {
            throw new UsuarioNoEncontradoException("Credenciales incorrectas o usuario no existe.");
        }
        return u;
    }
    
    /**
     * Implementa lógica de la HU2 y HU3: Consulta de catálogo
     * @return Lista de todos los ejercicios
     */
    public List<Ejercicio> obtenerCatalogoCompleto() {
        return new ArrayList<>(catalogoEjercicios);
    }
    
    /**
     * Implementa lógica de la HU2: Consulta por categoría
     * @param categoria
     * @return Lista de ejercicios filtrada
     */
    public List<Ejercicio> obtenerEjerciciosPorCategoria(String categoria) {
        return catalogoEjercicios.stream()
                .filter(e -> e.getCategoria().equalsIgnoreCase(categoria))
                .collect(Collectors.toList());
    }
    
    /**
     * HU4
     * @param nombreRutina
     * @param usuario
     * @return Rutina creada
     */
    public Rutina crearRutina(String nombreRutina, Usuario usuario) {
        boolean existe = rutinas.stream()
                .filter(r -> r.getUsuario().equals(usuario) && r.getNombre().equalsIgnoreCase(nombreRutina))
                .findAny()
                .isPresent();
        
        if (existe) {
            throw new RuntimeException("Ya existe una rutina con el nombre '" + nombreRutina + "'.");
        }
        
        Rutina nuevaRutina = new Rutina(nextRutinaId.getAndIncrement(), nombreRutina, usuario);
        rutinas.add(nuevaRutina);
        return nuevaRutina;
    }
    
    public List<String> obtenerCategorias() {
        return catalogoEjercicios.stream()
                .map(Ejercicio::getCategoria)
                .distinct()
                .collect(Collectors.toList());
    }
}