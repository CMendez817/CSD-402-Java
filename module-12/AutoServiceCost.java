//Cameron Mendez
//10/09/2025
//Module-12

//Yearly Auto Service Program

public class AutoServiceCost {

    //Method 1: No parameters - returns the standard service charge
    public static double yearlyService() {
        double standardService = 100.00; //base cost for a standard service
        return standardService;
    }

    //Method 2: One parameter - adds an oil change fee
    public static double yearlyService(double oilChangeFee) {
        double standardService = 100.00;
        return standardService + oilChangeFee;
    }

    //Method 3: Two parameters - adds oil change and tire rotation fees
    public static double yearlyService(double oilChangeFee, double tireRotationFee) {
        double standardService = 100.00;
        return standardService + oilChangeFee + tireRotationFee;
    }

    //Method 4: Three parameters - adds oil change, tire rotation, and subtracts a coupon discount
    public static double yearlyService(double oilChangeFee, double tireRotationFee, double couponDiscount) {
        double standardService = 100.00;
        return (standardService + oilChangeFee + tireRotationFee) - couponDiscount;
    }

    //Main method to test all overloaded methods
    public static void main(String[] args) {
        //Test 1 and 2 for yearlyService() - no parameters
        System.out.println("Test 1 - Standard Service: $" + yearlyService());
        System.out.println("Test 2 - Standard Service: $" + yearlyService());

        //Test 1 and 2 for yearlyService(one parameter)
        System.out.println("Test 1 - Service + Oil Change: $" + yearlyService(25.00));
        System.out.println("Test 2 - Service + Oil Change: $" + yearlyService(30.00));

        //Test 1 and 2 for yearlyService(two parameters)
        System.out.println("Test 1 - Service + Oil Change + Tire Rotation: $" + yearlyService(25.00, 40.00));
        System.out.println("Test 2 - Service + Oil Change + Tire Rotation: $" + yearlyService(30.00, 35.00));

        //Test 1 and 2 for yearlyService(three parameters)
        System.out.println("Test 1 - Full Service with Coupon: $" + yearlyService(25.00, 40.00, 10.00));
        System.out.println("Test 2 - Full Service with Coupon: $" + yearlyService(30.00, 35.00, 15.00));
    }
}
