import java.awt.*;
import java.awt.event.*;

public class SmartHomeFrame extends Frame implements ActionListener {
    Button on, off;
    SmartHomeFrame() {
        on = new Button("ON");
        off = new Button("OFF");
        add(on); add(off);
        on.addActionListener(this);
        off.addActionListener(this);
        setLayout(new FlowLayout());
        setSize(300,200);
        setVisible(true);
    }
    public void actionPerformed(ActionEvent e) {
        if(e.getSource()==on) setBackground(Color.yellow);
        else setBackground(Color.black);
    }
    public static void main(String[] args) {
        new SmartHomeFrame();
    }
}