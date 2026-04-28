import javax.swing.*;
import java.awt.event.*;
public class TaskManager {
    private JPanel panel1;
    private JPanel JPanelNorth;
    private JTextField taskField;
    private JButton addButton;
    private JPanel JPanelSouth;
    private JButton deleteButton;
    private JLabel counterLabel;
    private JList<String> taskList;
    private DefaultListModel<String> listModel;
    public TaskManager() {
        listModel = new DefaultListModel<>();
        taskList.setModel(listModel);
        addButton.addActionListener(e -> addTask());
        taskField.addActionListener(e -> addTask());
        deleteButton.addActionListener(e -> {
            int index = taskList.getSelectedIndex();
            if(index != -1){
                listModel.remove(index);
                updateCounter();
            }
        });
        taskList.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent e) {
                if(e.getClickCount() == 2) {
                    int index = taskList.locationToIndex(e.getPoint());
                    if (index != -1) {
                        listModel.remove(index);
                        updateCounter();
                    }
                }}
        });
        updateCounter();
    }
    private void addTask(){

        String task = taskField.getText().trim();

        if(task.isEmpty()){
            JOptionPane.showMessageDialog(
                    null,
                    "nie puste"
            );
            return;}
        listModel.addElement(task);
        taskField.setText("");
        updateCounter();
    }
    private void updateCounter(){
        counterLabel.setText("Zadan: " + listModel.getSize());
    }
    public static void main(String[] args) {
        JFrame frame = new JFrame("tsk");
        frame.setContentPane(new TaskManager().panel1);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.pack();
        frame.setVisible(true);
    }
}