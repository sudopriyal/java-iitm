class Calculator{
    public int add(int x,int y){
        
        int result = x+y;

        return result;
    }
}

public class demo {
    public static void main(String[] args) {
        int num1=5;
        int num2=10;
        
        Calculator calc = new Calculator();

        int result = calc.add(num1, num2);

        // int result = num1 + num2;

        System.err.println(result);

    }
}