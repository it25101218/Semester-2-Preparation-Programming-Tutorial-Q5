class Calculator
{
    int add(int num1, int num2)
    {
        return num1+num2;
    }

    int mul(int num1, int num2)
    {
        return num1*num2;
    }

    int sqr(int num1)
    {
        return num1*num1;
    }
}

public class Lab01_Question05
{
    public static void main(String[] args)
    {
        Calculator C=new Calculator();

        int q1=C.sqr(C.add(C.mul(3,4),C.mul(5,7)));
        int q2=C.add(C.sqr(C.add(4,7)),C.sqr(C.add(8,3)));

        System.out.println("Expression 1: " + q1);
        System.out.println("Expression 2: " + q2);
    }
}