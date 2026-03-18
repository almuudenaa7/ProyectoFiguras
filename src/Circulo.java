public class Circulo extends Figura implements Dibujar {
    public int radio;

    public Circulo(String nombre, int radio) {
        super(nombre);
        this.nombre = nombre;
        this.radio = radio;
    }

    public double calcularArea(){
        double s = Math.PI*radio*radio;
        return s;
    }

    public double calcularPerimetro(){
        double perimetro = 2 * Math.PI * radio;
        return perimetro;
    }


    public int getRadio() {
        return radio;
    }

    public void setRadio(int radio) {
        this.radio = radio;
    }

    @Override
    public void mostrar() {
        super.mostrar();
    }

    @Override
    public void dibujar(){
        System.out.printf("Dibujando ...." + nombre);
    }


}
