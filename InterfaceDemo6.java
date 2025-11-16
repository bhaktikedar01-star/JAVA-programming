interface A
{
    void fun();
}

interface B
{
    void gun();
}

class Demo implements A,B    //Multiple inheritance 
{
   public void fun()
   {
    interface A
{
    void fun();
}

interface B
{
    int no = 21;
    void fun();
}

class Demo implements A,B    //Multiple inheritance 
{
   public void fun()
   {
    System.out.println("Inside fun"+no);
   }
   
}


class InterfaceDemo6
{
    public static void main(String A[])
    {
        Demo dobj = new Demo();
        dobj.fun();
        
    }
}
   
