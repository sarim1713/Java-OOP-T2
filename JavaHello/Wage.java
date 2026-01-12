public class Wage{public static double multiply (double h){
    double a = 1.5;
    double b = 8.00;
    if (h > 0 && h < 60) {
        if (h <= 40) {
            return h*b;
        }
        else {
            return a*b*h;
        }
    }
    return h*h;
    }   
    
    public static void main(String[] args) {
        System.out.println("Wage: " + multiply(41));
        System.out.println("Wage: " + multiply(30));
    }
}