package ObjetosCoche;

public class Coche {

    //
    private String marca;
    private String modelo;
    private String color;
    private int velocidad;
    private int deposito;
    private double consumo;

    public Coche(String marca, String modelo, String color) {
        this.marca = marca;
        this.modelo = modelo;
        this.color = color;
        this.velocidad = 100;
        this.deposito = 100;

    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public int getVelocidad() {
        return velocidad;
    }

    public void setVelocidad(int velocidad) {

        if (velocidad <= 120 && velocidad >= 0) {
            this.velocidad = velocidad;
        } else {
            System.out.println("La velocidad no puede ser mayor de 120 o ser negativa.");
        }
    }

    public int getDeposito() {
        return deposito;
    }
    public void setDeposito(int deposito) {
        this.deposito = deposito;
    }

    public double getConsumo() {
        return consumo;
    }
    public void setConsumo(double consumo) {
        this.consumo = consumo;
    }

    public void mostrarInfo(){
        System.out.println("Marca: " + marca +  "\nModelo: " + modelo + "\nColor: " + color + "\nVelocidad: " + velocidad
                + "\nDeposito: " + deposito + "\n---------");

    }

    public void conducir(){

        setDeposito(deposito - velocidad/10);
    }




}
