import javax.swing.*;
import java.awt.event.*;

class MarvelousLogin 
{
    public MarvelousLogin(String title , int width , int height)
    {
        JFrame fobj = new JFrame("title"); 
        fobj.setSize(width , height);
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
} 

class LoginFrame2
{
    public static void main (String A[])
    {
       MarvelousLogin mobj = new MarvelousLogin("Login" , 500 , 300 );
    }
}