interface Demo 
{
    int No = 11;
    void display();
}

abstract class Hello implements Demo
{
    
}


class InterfaceDemo2
{
    public static void main(String A[])
    {
        Hello hobj = new Hello();   ///ERROR
    }
}