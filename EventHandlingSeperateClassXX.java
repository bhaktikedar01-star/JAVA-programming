import javax.swing.*;
import java.awt.event.*;

class MarvelousListener implements ActionListener
{
   public void actionPerformed(ActionEvent aobj) 
   {
      JOptionPane.showMessageDialog(null,"Button Clicked..."); 
   }
}

class EventHandlingSeperateClassXX             
{
    public static void main(String A[])
    {
        JFrame fobj = new JFrame("PPA");
        JButton bobj = new JButton("OK");

        bobj.setBounds(100,100,150,50);
        
        MarvelousListener mobj = new MarvelousListener();
        bobj.addActionListener( new MarvelousListener());
        
        
        fobj.add(bobj);

        fobj.setSize(400,300);
        
        fobj.setLayout(null);
        fobj.setVisible(true);
        
        

        fobj.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
    }
}