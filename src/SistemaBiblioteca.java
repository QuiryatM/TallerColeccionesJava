import java.util.*;

public class SistemaBiblioteca {

    Map<String, Material> catalogo = new HashMap<>();
    Map<String, List<String>> listaEspera = new HashMap<>();
    Set<String> miembros = new HashSet<>();

    public void registrarMaterial(Material m) {
        catalogo.put(m.getCodigo(), m);
    }

    public Material buscarMaterial(String codigo) {
        return catalogo.get(codigo);
    }

    public void mostrarCatalogo() {
        for (Material m : catalogo.values()){
            m.mostrarInfo();
        }
    }

    public void agregarEspera(String codigoMaterial, String usuario) {
        listaEspera.putIfAbsent(codigoMaterial, new ArrayList<>());
        listaEspera.get(codigoMaterial).add(usuario);
    }

    public String siguienteEnEspera(String codigoMaterial) {
        List<String> lista = listaEspera.get(codigoMaterial);
        if (lista == null || lista.isEmpty()) return null;
        return lista.remove(0);
    }

    public boolean registrarMiembros(String usuario) {
        return miembros.add(usuario);
    }

    public boolean tieneMembresia(String usuario) {
        return miembros.contains(usuario);
    }

}
