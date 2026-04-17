/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package newmarketjunction;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JRadioButton;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.JTextField;
import static javax.swing.WindowConstants.EXIT_ON_CLOSE;
import javax.swing.table.DefaultTableModel;

public class newMarketJunction extends JFrame {

    private JPanel detailsFrame, detailsLeftP, detailsRightP, detailsBtnP, radbtnP, tableP;
    private JLabel tName, tSur, tCell, tRoomNum, tId, tIdNum, vName, vSur, vId, vIdNum, vVehicle;
    private JTextField tNameTxt, tSurTxt, tCellTxt, tRoomNumTxt, tIdNumTxt, vNameTxt, vSurTxt, vIdNumTxt;
    private JComboBox tenCbo, visCbo;
    private JRadioButton vehicleRadbtn, noVehicleRadbtn;
    private JButton addBtn, editBtn, clearBtn;
    private DefaultTableModel tableModel;
    private JTable detailsTable;

    public newMarketJunction() {
        super("New Market Junction Signing in System.");
        //instantiation
        detailsLeftP = new JPanel();
        detailsBtnP = new JPanel();
        radbtnP = new JPanel();
        detailsRightP = new JPanel();
        tableP = new JPanel();

        tName = new JLabel("Name");
        tSur = new JLabel("Surname");
        tCell = new JLabel("Cell No.");
        tRoomNum = new JLabel("Room Number");
        tId = new JLabel("Identification Type");
        tIdNum = new JLabel("Identification No.");
        vName = new JLabel("Name");
        vSur = new JLabel("Surname");
        vId = new JLabel("Identification Type");
        vIdNum = new JLabel("Identification No.");
        vVehicle = new JLabel("Vehicle");

        tNameTxt = new JTextField(15);
        tSurTxt = new JTextField(15);
        tCellTxt = new JTextField(15);
        tRoomNumTxt = new JTextField(15);
        tIdNumTxt = new JTextField(15);
        vNameTxt = new JTextField(15);
        vSurTxt = new JTextField(15);
        vIdNumTxt = new JTextField(15);

        //combo box
        String[] Items = {"---select---", "Student Card", "Identification Card", "Drivers Licence"};
        tenCbo = new JComboBox(Items);
        visCbo = new JComboBox(Items);

        vehicleRadbtn = new JRadioButton("Yes");
        noVehicleRadbtn = new JRadioButton("No");

        addBtn = new JButton("Add");
        editBtn = new JButton("Edit");
        clearBtn = new JButton("Clear");

        //add radiobuttons to radio buttons panel
        radbtnP.setLayout(new GridLayout(1, 2));
        radbtnP.add(vVehicle);
        radbtnP.add(vehicleRadbtn);
        radbtnP.add(noVehicleRadbtn);

        //add buttons to button panel
        detailsBtnP.setLayout(new FlowLayout());
        detailsBtnP.add(addBtn);
        detailsBtnP.add(editBtn);
        detailsBtnP.add(clearBtn);

        tableModel = new DefaultTableModel();
        detailsTable = new JTable(tableModel);

        Object[] columns = {"Tenants Name", "Tenants Surname", "Room Number", "Cell No.", "Identifiction Type", "Identintification No.", "Visitors Name",
            "Visitors Surname", "Identifiction Type", "Identintification No.", "Vehicle"};
        tableModel.setColumnIdentifiers(columns);

        addBtn.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String tname = tNameTxt.getText();
                String tSurname = tSurTxt.getText();
                String tRoomNum = tRoomNumTxt.getText();
                String tCellNum = tCellTxt.getText();
                String tIdType = tenCbo.getSelectedItem().toString();
                String tIdNumber = tIdNumTxt.getText();
                String vName = vNameTxt.getText();
                String vSurname = vSurTxt.getText();
                String vIdType = visCbo.getSelectedItem().toString();
                String vIdNumber = vIdNumTxt.getText();
                String vehicleStatus = vehicleRadbtn.isSelected() ? "Yes" : "No";
                
                //add the rows to the table model
                tableModel.addRow(new Object[]{tname, tSurname, tRoomNum, tCellNum, tIdType, tIdNumber, vName, vSurname, vIdType, vIdNumber, vehicleStatus});
                // Optionally clear fields after adding
                tNameTxt.setText("");
                tSurTxt.setText("");
                tRoomNumTxt.setText("");
                tCellTxt.setText("");
                tenCbo.setSelectedIndex(0);
                tIdNumTxt.setText("");
                vNameTxt.setText("");
                vSurTxt.setText("");
                visCbo.setSelectedIndex(0);
                vIdNumTxt.setText("");
            }
        });

        clearBtn.addActionListener((ActionEvent c) -> {
            tNameTxt.setText("");
            tSurTxt.setText("");
            tRoomNumTxt.setText("");
            tCellTxt.setText("");
            tenCbo.setSelectedIndex(0);
            tIdNumTxt.setText("");
            vNameTxt.setText("");
            vSurTxt.setText(""); 
            visCbo.setSelectedIndex(0);
            vIdNumTxt.setText("");
        });
    }

    public void setGUI() {
        detailsFrame = new JPanel(new GridLayout(1, 2));
        detailsLeftP.setLayout(new GridLayout(7, 2));
        detailsLeftP.setBorder(BorderFactory.createTitledBorder("Tenant Information"));
        detailsRightP.setLayout(new GridLayout(6, 2));
        detailsRightP.setBorder(BorderFactory.createTitledBorder("Visitor Information"));

        detailsLeftP.add(tName);
        detailsLeftP.add(tNameTxt);
        detailsLeftP.add(tSur);
        detailsLeftP.add(tSurTxt);
        detailsLeftP.add(tRoomNum);
        detailsLeftP.add(tRoomNumTxt);
        detailsLeftP.add(tCell);
        detailsLeftP.add(tCellTxt);
        detailsLeftP.add(tId);
        detailsLeftP.add(tenCbo);
        detailsLeftP.add(tIdNum);
        detailsLeftP.add(tIdNumTxt);

        detailsRightP.add(vName);
        detailsRightP.add(vNameTxt);
        detailsRightP.add(vSur);
        detailsRightP.add(vSurTxt);
        detailsRightP.add(vId);
        detailsRightP.add(visCbo);
        detailsRightP.add(vIdNum);
        detailsRightP.add(vIdNumTxt);
        detailsRightP.add(radbtnP);
        detailsRightP.add(detailsBtnP);

        detailsFrame.add(detailsLeftP);
        detailsFrame.add(detailsRightP);

        tableP.setLayout(new BorderLayout());
        tableP.add(new JScrollPane(detailsTable), BorderLayout.CENTER);

        this.setLayout(new BorderLayout());
        this.add(detailsFrame, BorderLayout.NORTH);
        this.add(tableP, BorderLayout.CENTER);

        this.pack();
        this.setDefaultCloseOperation(EXIT_ON_CLOSE);
        this.setVisible(true);

    }

    public static void main(String[] args) {
        // TODO code application logic here
        new newMarketJunction().setGUI();
    }

}
