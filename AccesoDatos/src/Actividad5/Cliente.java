package Actividad5;

public class Cliente {

    private int id;
    private String nombre;
    private String email;
    private boolean active;

    public Cliente(int id, String nombre, String email, boolean active) {
        this.id = id;
        this.nombre = nombre;
        this.email = email;
        this.active = active;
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
    public String getEmail() {
        return email;
    }
    public void setEmail(String email) {
        this.email = email;
    }
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }

    public static Cliente fromString(String line) {
        String [] partes =  line.split(", ");
        int id = Integer.parseInt(partes[0]);
        boolean active = partes[3].equals("ACTIVO");
        return new Cliente(id, partes[1], partes[2], active);
    }

}
