package view;
import model.Customer;
import model.CustomerQueue;
import javax.swing.*;
import java.awt.*;
import java.util.List;
/** Displays the customer queue. */
public class CustomerQueuePanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final DefaultListModel<String> listModel = new DefaultListModel<String>();

    private final JList<String> queueList = new JList<String>(listModel);

    public CustomerQueuePanel() {
        setLayout(new BorderLayout());
        setBorder(BorderFactory.createTitledBorder("Customer Queue (FIFO)"));
        add(new JScrollPane(queueList), BorderLayout.CENTER);
    }

    public void refresh(CustomerQueue customerQueue) {
        listModel.clear();
        if (customerQueue == null)return;
        List<Customer> customers = customerQueue.getQueueSnapshot();
        for (Customer c:customers)listModel.addElement(c.getSequenceNumber()+". "+c.getName()+" — "+c.getParcelId());
    }
}
