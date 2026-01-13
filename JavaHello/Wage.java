public class Wage{

    public static void pay(double basePay, int h) {
        if (basePay < 8.0) {
            System.out.println("You must be paid at leat $8.00/hour");
        }
        else if (h > 60) {
            System.out.println("You cannot work more than 60 hours");
        }
        else {
            int overTime = 0;
            if (h > 40) {
                overTime = h - 40;
                h = 40;
            }
            double pay = basePay*h;
            pay += overTime*basePay*1.5;
            System.out.println("Wage is $" + pay);
        }
    }
        
    public static void main(String[] args) {
        pay(8, 41);
        pay(8.0, 30);
        pay(3, 50);
    }
}