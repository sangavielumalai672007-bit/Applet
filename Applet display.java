import java.applet.Applet;
import java.awt.*;

public class MessageApplet extends Applet {

    public void paint(Graphics g) {

        Font f1 = new Font("Arial", Font.BOLD, 20);
        g.setFont(f1);
        g.setColor(Color.RED);
        g.drawString("Welcome Sangavi", 50, 50);

        Font f2 = new Font("Times New Roman", Font.ITALIC, 25);
        g.setFont(f2);
        g.setColor(Color.BLUE);
        g.drawString("Java Applet Program", 50, 100);

        Font f3 = new Font("Courier", Font.PLAIN, 30);
        g.setFont(f3);
        g.setColor(Color.GREEN);
        g.drawString("Different Fonts & Colors", 50, 150);
    }
}