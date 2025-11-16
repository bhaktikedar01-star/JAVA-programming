import javax.swing.*;
import java.awt.event.*;

class MarvelousLogin 
{
    public MarvelousLogin()
    {
        JFrame fobj = new JFrame("Login Portal"); 
        fobj.setSize(400,300);
        fobj.setVisible(true);
        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
} 

class LoginFrame1
{
    public static void main (String A[])
    {
       MarvelousLogin mobj = new MarvelousLogin();
    }
}