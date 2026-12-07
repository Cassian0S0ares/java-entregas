import java.awt.FlowLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
public class ExemploFrameBasico2 {
    public static void main(String[] args){
         SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Meu Primeiro Frame");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.setLayout(new FlowLayout());
            JLabel label1 = new JLabel("Olá, teste1", SwingConstants.CENTER);
            frame.add(label1);
            JLabel label2 = new JLabel("Novo Label");
            label2.setHorizontalAlignment(SwingConstants.CENTER);
            frame.add(label2);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
         });
    }
    
}
