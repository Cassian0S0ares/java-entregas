import javax.swing.BoxLayout;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.SwingConstants;
import javax.swing.SwingUtilities;
public class ExemploFrameBasico3 {
     public static void main(String[] args){
         SwingUtilities.invokeLater(() -> {
            JFrame frame = new JFrame("Meu Primeiro Frame");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.setSize(400, 300);
            frame.getContentPane().setLayout(
                new BoxLayout(frame.getContentPane(), BoxLayout.Y_AXIS));
            JLabel label1 = new JLabel("Olá, teste1", SwingConstants.CENTER);
            label1.setAlignmentX(JLabel.CENTER_ALIGNMENT); 
            frame.add(label1);
            JLabel label2 = new JLabel("Novo Label");
            label2.setHorizontalAlignment(SwingConstants.CENTER);
            label2.setAlignmentX(JLabel.CENTER_ALIGNMENT);
            frame.add(label2);
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);
         });
    }
}
