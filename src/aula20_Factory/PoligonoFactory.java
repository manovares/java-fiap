package aula20_Factory;

public class PoligonoFactory {

    public static Poligono getPoligono(int numeroLados) {
        if(numeroLados == 3){
            return new Triangulo();
        }else if(numeroLados == 4){
            return new Quadrado();
        }else if(numeroLados == 5){
            return new Pentagono();
        }else{
            System.out.println("A figura não existe!");
            return null;
        }
    }
}
