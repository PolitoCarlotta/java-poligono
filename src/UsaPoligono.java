public class UsaPoligono {
    public static void main(String[] args) throws Exception {
        
        Poligono q1 = new Quadrato(15);

        Poligono t1 = new Triangolo(10, 12, 15);

        System.out.println("L'area del quadrato è: " + q1.calcolaArea());
        System.out.println("L'area del Triangolo è: " + t1.calcolaArea());
        System.out.println("Il perimetro del quadrato è: " + q1.calcolaPerimetro());
        System.out.println("Il perimetro del triangolo è: " + t1.calcolaPerimetro());
    }
}
