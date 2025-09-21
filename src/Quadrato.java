public class Quadrato implements Poligono{

    private int lato;

    public Quadrato(int lato) {
        if(lato <= 0){
            System.out.println("Il lato inserito non è valido");
        }else {
            this.lato = lato;
        }
    }

    public int getLato() {
        return lato;
    }
    

    @Override
    public int calcolaPerimetro() {
        return lato * 4;
    }

    @Override
    public int calcolaArea() {
        return lato * lato;
    }


}
