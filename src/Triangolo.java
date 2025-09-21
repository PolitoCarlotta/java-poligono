public class Triangolo implements Poligono {

    private int cateto1;

    private int cateto2;

    private int ipotenusa;

    public Triangolo(int cateto1, int cateto2, int ipotenusa) {
        
        if(cateto1 <= 0){
            System.out.println("Cateto1 non è valido");
        }else{
            this.cateto1 = cateto1;
        }

        if(cateto2 <= 0){
            System.out.println("Cateto2 non è valido");
        }else{
            this.cateto2 = cateto2;
        }

        if(ipotenusa <= 0){
            System.out.println("Ipotenusa non è valido");
        }else{
            this.ipotenusa = ipotenusa;
        }
        
    }

    
    public int getCateto1() {
        return cateto1;
    }

    public int getCateto2() {
        return cateto2;
    }

    public int getIpotenusa() {
        return ipotenusa;
    }



    @Override
    public int calcolaPerimetro() {
        return this.cateto1 + this.cateto2 + this.ipotenusa;
    }

    @Override
    public int calcolaArea() {
        return (this.cateto1 * this.cateto2)/2;
    }


}
