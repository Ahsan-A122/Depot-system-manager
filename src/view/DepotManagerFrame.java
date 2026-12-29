package view;
import controller.DepotController;
import javax.swing.*;
import java.awt.*;
/** Main Swing window and Observer of depot model changes. */
public class DepotManagerFrame extends JFrame implements DepotController.DepotListener {
    private static final long serialVersionUID = 1L;
    private DepotController controller;

    private final ParcelListPanel parcelListPanel = new ParcelListPanel();

    private final CustomerQueuePanel customerQueuePanel = new CustomerQueuePanel();

    private final ProcessingPanel processingPanel = new ProcessingPanel();

    public DepotManagerFrame(DepotController controller) {
        super("Parcel Depot Manager");
        if (controller == null)throw new IllegalArgumentException("Controller must not be null");
        this.controller = controller;
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));
        JPanel lists = new JPanel(new GridLayout(1, 2, 10, 10));
        lists.add(parcelListPanel);
        lists.add(customerQueuePanel);
        add(lists, BorderLayout.CENTER);
        JPanel south = new JPanel(new BorderLayout(5, 5));
        south.add(processingPanel, BorderLayout.CENTER);
        south.add(new ControlPanel(controller, processingPanel), BorderLayout.SOUTH);
        add(south, BorderLayout.SOUTH);
        setJMenuBar(createMenuBar());
        controller.addListener(this);
        onDepotUpdated();
        setMinimumSize(new Dimension(760, 520));
        pack();
        setLocationRelativeTo(null);
    }

    private JMenuBar createMenuBar() {
        JMenuBar bar = new JMenuBar();
        JMenu menu = new JMenu("Depot");
        JMenuItem exit = new JMenuItem("Exit");
        exit.addActionListener(new java.awt.event.ActionListener(){public void actionPerformed(java.awt.event.ActionEvent e){dispose();}});
        menu.add(exit);
        bar.add(menu);
        return bar;
    }
    @Override public void onDepotUpdated() {
        parcelListPanel.refresh(controller.getParcelMap());
        customerQueuePanel.refresh(controller.getCustomerQueue());
    }
}
