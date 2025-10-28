package todoapp;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.GridLayout;

import javax.swing.*;

public class ToDoApp extends JFrame {
	private DefaultListModel<Task> taskListModel;
	private JList<Task> taskList;
	private JLabel taskLabel;
	private JTextField taskfield;
	private JButton addButton, deleteButton;
	
	private void addTask() {
		String taskName = taskfield.getText().trim();
		if (!taskName.isEmpty()) {
			taskListModel.addElement(new Task(taskName));
			taskfield.setText("");
		} else {
			JOptionPane.showMessageDialog(this, "Please enter a task!", "Warning", JOptionPane.WARNING_MESSAGE);
		}
	}
	
	private void deleteTask() {
		if (taskListModel.isEmpty()) {
			JOptionPane.showMessageDialog(this, "Empty List!", "Warning",JOptionPane.WARNING_MESSAGE);
		} else {
			Task selected = taskList.getSelectedValue();
			if (selected != null) {
				taskListModel.removeElement(selected);
			} else {
				JOptionPane.showMessageDialog(this, "Select a task to delete!");
			}
		}
		
	}
	
	public ToDoApp() {
		
		setTitle("To-Do App");
		setSize(500, 500);
		setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
		setLayout(new BorderLayout(10, 10));
		setLocationRelativeTo(null);
		
		Color backgroundColor = new Color(245, 245, 250);
		
		getContentPane().setBackground(backgroundColor);				
		
		taskListModel = new DefaultListModel<Task>();
		taskList = new JList<Task>(taskListModel);
		JScrollPane scrollPane = new JScrollPane(taskList);
		
		taskList.addMouseListener(new java.awt.event.MouseAdapter() {
		    @Override
		    public void mousePressed(java.awt.event.MouseEvent e) {
		        int index = taskList.locationToIndex(e.getPoint());
		        if (index != -1) {
		            java.awt.Rectangle cellBounds = taskList.getCellBounds(index, index);
		            if (cellBounds != null && !cellBounds.contains(e.getPoint())) {
		                taskList.clearSelection();
		                return;
		            }
		        } else {
		            taskList.clearSelection();
		        }
		    }
		});


		
		taskList.setCellRenderer(new DefaultListCellRenderer() {
            @Override
            public java.awt.Component getListCellRendererComponent(
                    JList<?> list, Object value, int index, boolean isSelected, boolean cellHasFocus) {

                value = (index + 1) + ". " + value.toString();
                JLabel label = (JLabel) super.getListCellRendererComponent(list, value, index, isSelected, cellHasFocus);
                label.setFont(new Font("SansSerif", Font.PLAIN, 16));
                label.setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
                return label;
            }
        });
		
		taskLabel = new JLabel("Enter Your Task ---");
		taskLabel.setFont(new Font("SansSerif", Font.BOLD, 16));
		taskLabel.setBorder(BorderFactory.createEmptyBorder(0, 5, 5, 5));
		
		taskfield = new JTextField();
		taskfield.setFont(new Font("SansSerif", Font.PLAIN, 16));
		taskfield.setBorder(BorderFactory.createEmptyBorder(5, 10, 10, 10));
		
		addButton = new JButton("Add Task");
		deleteButton = new JButton("Delete Task");
		
		addButton.setBackground(new Color(100, 149, 237));
		addButton.setForeground(Color.WHITE);
		deleteButton.setBackground(new Color(220, 53, 69));
		deleteButton.setForeground(Color.WHITE);
		
		addButton.setFocusPainted(false);
		deleteButton.setFocusPainted(false);
		
		JPanel buttonPanel = new JPanel(new GridLayout(1, 2, 15, 0));
		buttonPanel.add(addButton);
		buttonPanel.add(deleteButton);
		
		JPanel inputPanel = new JPanel(new BorderLayout(0, 10));
		inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
		inputPanel.setBackground(backgroundColor);
		inputPanel.add(taskLabel, BorderLayout.NORTH);
		inputPanel.add(taskfield, BorderLayout.CENTER);
		inputPanel.add(buttonPanel, BorderLayout.SOUTH);
		
		
		add(inputPanel, BorderLayout.NORTH);
		add(scrollPane, BorderLayout.CENTER);
		
		taskList.setFont(new Font("SansSerif", Font.PLAIN, 16));
		SwingUtilities.invokeLater(() -> taskList.clearSelection());
		
		addButton.addActionListener(e -> addTask());
		deleteButton.addActionListener(e -> deleteTask());
		
		setVisible(true);
	}
	
	public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new ToDoApp());
    }
	
}
