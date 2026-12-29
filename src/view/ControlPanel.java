package view;
import controller.DepotController;
import model.Customer;
import model.Parcel;
import model.ProcessingResult;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
/** Holds controls for depot operations. */
public class ControlPanel extends JPanel {
    private static final long serialVersionUID = 1L;

    private final JButton processNextButton = new JButton("Process Next Customer");

    private final JButton endDayButton = new JButton("End Day");

    public ControlPanel(final DepotController controller, final ProcessingPanel processingPanel) {
        setLayout(new FlowLayout(FlowLayout.LEFT));
        setBorder(BorderFactory.createTitledBorder("Depot Actions"));
        JButton addCustomerButton = new JButton("Join Queue");
        JButton addParcelButton = new JButton("Add Parcel");
        JButton lookupButton = new JButton("Look Up Parcel");
        add(processNextButton);
        add(addCustomerButton);
        add(addParcelButton);
        add(lookupButton);
        add(endDayButton);
        processNextButton.addActionListener(new ActionListener(){public void actionPerformed(ActionEvent e){ProcessingResult r = controller.processNextCustomer();processingPanel.showResult(r);}});
        endDayButton.addActionListener(new ActionListener(){public void actionPerformed(ActionEvent e){try{controller.endDay("end_of_day_report.txt","depot_log.txt");JOptionPane.showMessageDialog(ControlPanel.this,"End-of-day report and depot log saved successfully.");}catch (Exception ex){JOptionPane.showMessageDialog(ControlPanel.this,"Could not save end-of-day files: "+ex.getMessage(),"File error", JOptionPane.ERROR_MESSAGE);}}});
        addCustomerButton.addActionListener(new ActionListener(){public void actionPerformed(ActionEvent e){try{String seq = JOptionPane.showInputDialog(ControlPanel.this,"Customer sequence number:");if (seq == null)return;String name = JOptionPane.showInputDialog(ControlPanel.this,"Customer name:");if (name == null)return;String id = JOptionPane.showInputDialog(ControlPanel.this,"Parcel ID:");if (id == null)return;controller.addCustomerToQueue(new Customer(Integer.parseInt(seq.trim()), name, id));}catch (Exception ex){JOptionPane.showMessageDialog(ControlPanel.this,"Invalid customer: "+ex.getMessage(),"Input error", JOptionPane.ERROR_MESSAGE);}}});
        addParcelButton.addActionListener(new ActionListener(){public void actionPerformed(ActionEvent e){try{String id = JOptionPane.showInputDialog(ControlPanel.this,"Parcel ID (C/X followed by 2-3 digits):");if (id == null)return;double weight = Double.parseDouble(JOptionPane.showInputDialog(ControlPanel.this,"Weight:"));double length = Double.parseDouble(JOptionPane.showInputDialog(ControlPanel.this,"Length:"));double width = Double.parseDouble(JOptionPane.showInputDialog(ControlPanel.this,"Width:"));double height = Double.parseDouble(JOptionPane.showInputDialog(ControlPanel.this,"Height:"));int days = Integer.parseInt(JOptionPane.showInputDialog(ControlPanel.this,"Days in depot:"));controller.addParcel(new Parcel(id, weight, length, width, height, days));}catch (Exception ex){JOptionPane.showMessageDialog(ControlPanel.this,"Invalid parcel: "+ex.getMessage(),"Input error", JOptionPane.ERROR_MESSAGE);}}});
        lookupButton.addActionListener(new ActionListener(){public void actionPerformed(ActionEvent e){String id = JOptionPane.showInputDialog(ControlPanel.this,"Enter parcel ID:");if (id == null)return;Parcel parcel = controller.getParcelMap().getParcel(id.trim());JOptionPane.showMessageDialog(ControlPanel.this, parcel == null?"Parcel not found.":parcel.toString());}});
    }
}
