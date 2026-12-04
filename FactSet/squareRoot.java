package FactSet;

public class squareRoot {

    public static void main(String[] args){
        System.out.println(rootNR(40));
    }

    public static double rootNR(double  n){

        double x = n ;
        double root = 0.0 ;

        while(true){
            root = 0.5 * ( x + (n/x) ) ;

            if(Math.abs(root-x) < 1) {
                break;
            }
            x = root ;
        }
        return root ;
    }

}
