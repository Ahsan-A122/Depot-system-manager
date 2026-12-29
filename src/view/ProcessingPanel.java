package view;
import model.ProcessingResult;
import javax.swing.*;
import java.awt.*;
/** Displays the most recent processing result. */
public class ProcessingPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final JTextArea detailsArea = new JTextArea(6, 24);

    public ProcessingPanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Latest Processing Details"));
        detailsArea.setEditable(false);
        detailsArea.setLineWrap(true);
        detailsArea.setWrapStyleWord(true);
        add(new JScrollPane(detailsArea), BorderLayout.CENTER);
    }

    public void showResult(ProcessingResult result) {
        if (result == null) {
            detailsArea.setText("");
            return;
        }
        if (result.isSuccess())detailsArea.setText("SUCCESS\nCustomer: "+result.getCustomer().getName()+"\nParcel: "+result.getParcel().getId()+"\nFee: £"+String.format(java.util.Locale.ROOT,"%.2f", result.getFee())+"\n\n"+result.getMessage());
        else detailsArea.setText("PROCESSING NOT COMPLETED\n"+result.getMessage());
    }
}
