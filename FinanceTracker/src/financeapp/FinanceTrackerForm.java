package financeapp;

import com.mongodb.client.MongoCollection;
import org.bson.Document;
import org.bson.types.ObjectId;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.ArrayList;

public class FinanceTrackerForm {
    private JTextField amountField;
    private JTextField descriptionField;
    private JComboBox<String> typeCombo;
    private JButton addButton;
    private JTable transactionTable;
    private JLabel incomeLabel;
    private JLabel expenseLabel;
    private JLabel balanceLabel;
    private JPanel mainPanel;
    private JButton deleteButton;

    private TransactionManager manager;

    public FinanceTrackerForm(){
    manager = new TransactionManager();
    loadDataIntoTable();
    updateSummary();

    addButton.addActionListener(e -> {
        try{
        String type = (String) typeCombo.getSelectedItem();
        double amount = Double.parseDouble(amountField.getText());
        String description = descriptionField.getText();
        if(description.isEmpty()){
        JOptionPane.showMessageDialog(null, "Description cannot be empty.");
        return;
        }
            ObjectId id=new ObjectId();   // novi id
        Transaction t = new Transaction(id,type, amount, description);
        manager.addTransaction(t);
        loadDataIntoTable();
        updateSummary();
        amountField.setText("");
        descriptionField.setText("");
        }catch (NumberFormatException ex){
        JOptionPane.showMessageDialog(null,"Amount must be a number");
        }

    });

        deleteButton.addActionListener(e -> {

            int selectedRow = transactionTable.getSelectedRow();
            if (selectedRow == -1) {
                JOptionPane.showMessageDialog(null, "Select a transaction to delete.");
                return;
            }

            // ID je hiden kolona dodaje se u tabelu
            String id = (String) transactionTable.getValueAt(selectedRow, 0);

            int confirm = JOptionPane.showConfirmDialog(null,
                    "Are you sure you want to delete this transaction?",
                    "Confirm Delete",
                    JOptionPane.YES_NO_OPTION);

            if (confirm == JOptionPane.YES_OPTION) {
                manager.deleteTransaction(id);
                loadDataIntoTable();
                updateSummary();
            }
        });





    }

    private void loadDataIntoTable(){
    ArrayList<Transaction> list=manager.getAllTransactions();
    DefaultTableModel model =new DefaultTableModel();
    model.addColumn("ID");
    model.addColumn("Type");
    model.addColumn("Amount");
    model.addColumn("Description");

    for (Transaction t:list){
    model.addRow(new Object[]{
        t.getId().toString(),
        t.getType(),
        t.getAmount(),
        t.getDescription()
        });
    }
    transactionTable.setModel(model);
    }



    private void loadTable() {
        DefaultTableModel model = new DefaultTableModel();
        model.addColumn("type");
        model.addColumn("amount");
        model.addColumn("description");

        for (Transaction t : manager.getAllTransactions()) {
            model.addRow(new Object[]{
                    t.getType(),
                    t.getAmount(),
                    t.getDescription()
            });
        }

        transactionTable.setModel(model);
    }

    private void updateSummary(){
    double income =manager.getTotalIncome();
    double expense=manager.getTotalExpense();
    double balance= income - expense;

    incomeLabel.setText("Income: " +income);
    expenseLabel.setText("Expense: " +expense);
    balanceLabel.setText("Balance: " +balance);
    }






   public JPanel getMainPanel(){
       return   mainPanel;
   }







}//klasa
