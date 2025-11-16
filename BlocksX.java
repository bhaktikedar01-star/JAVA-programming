class Demo
{
    public int i;   // Instance variable
    static public int j;  //class variable

    static
    {
        System.out.println("Inside static black");
        j = 21;
    }

    {
       System.out.println("Inside initializer block"); 
    }

    public Demo()
    {
        System.out.println("Inside Constructor");
        this.i = 11;
    }
    public Demo(int a)
    {
        System.out.println("Inside parameterise Constructor");
        this.i = 11;
    }
}

class BlocksX
{
    public static void main(String A[])
    {
        System.out.println("Inside main");
        
        Demo dobj1 = new Demo();
        Demo dobj2 = new Demo();
        Demo dobj3 = new Demo();
        
    }
}