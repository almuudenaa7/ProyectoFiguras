import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

        Figura c = new Circulo("Circulo 2", 2);
        Figura cu = new Rectangulo(1,2,"Cuadrado1");
        Figura t = new Triangulo(1,2,2,"Triangulo1");

        List<Figura> figuras = new ArrayList<>();
        figuras.add(c);
        figuras.add(cu);
        figuras.add(t);

        for(Figura figura : figuras){
            System.out.println(figura.calcularPerimetro());
            System.out.println(figura.calcularArea());
            figura.mostrar();
            ((Dibujar) figura).dibujar();
        }

//        System.out.println(c.calcularPerimetro());
//        System.out.println(c.calcularArea());
//        ((Dibujar)c).dibujar();
//        c.mostrar();
//
//        System.out.println(cu.calcularPerimetro());
//        System.out.println(cu.calcularArea());
//        cu.dibujar();
//        cu.mostrar();
//
//        System.out.println(t.calcularPerimetro());
//        System.out.println(t.calcularArea());
//        t.dibujar();
//        t.mostrar();
    }
}
