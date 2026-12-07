import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingUtilities;

public class ExemploFrameBasico1 {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Meu Primeiro Frame");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);    
            frame.setLayout(new FlowLayout());
            frame.add(new JLabel("Olá, Swing!"));
            frame.add(new JLabel("Novo Label"));
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
        });
    }
}