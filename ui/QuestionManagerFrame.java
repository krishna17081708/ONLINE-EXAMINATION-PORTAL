package OnlineExamSwing.ui;

import OnlineExamSwing.dao.QuestionDao;
import OnlineExamSwing.model.Question;
import javax.swing.*;
import java.awt.*;
import java.util.List;

public class QuestionManagerFrame extends JFrame {

    public QuestionManagerFrame() {
        setTitle("Admin Question Manager - Fetch & Edit");
        setSize(600, 600);
        setLocationRelativeTo(null);

        JTabbedPane tabbedPane = new JTabbedPane();
        tabbedPane.addTab("1. Create Question", createAddPanel());
        tabbedPane.addTab("2. Update Question", createUpdatePanel());
        tabbedPane.addTab("3. Delete Question", createDeletePanel());

        add(tabbedPane);
    }

    // --- TAB 1: CREATE (Same as before) ---
    private JPanel createAddPanel() {
        JPanel panel = new JPanel(new GridLayout(9, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));
        JTextField eId = new JTextField(); JTextField qT = new JTextField();
        JTextField o1 = new JTextField(); JTextField o2 = new JTextField();
        JTextField o3 = new JTextField(); JTextField o4 = new JTextField();
        JTextField cA = new JTextField(); JTextField mk = new JTextField("1");
        JButton save = new JButton("Save New Question");

        panel.add(new JLabel("Exam ID:")); panel.add(eId);
        panel.add(new JLabel("Question:")); panel.add(qT);
        panel.add(new JLabel("Opt 1:")); panel.add(o1);
        panel.add(new JLabel("Opt 2:")); panel.add(o2);
        panel.add(new JLabel("Opt 3:")); panel.add(o3);
        panel.add(new JLabel("Opt 4:")); panel.add(o4);
        panel.add(new JLabel("Correct:")); panel.add(cA);
        panel.add(new JLabel("Marks:")); panel.add(mk);
        panel.add(new JLabel("")); panel.add(save);

        save.addActionListener(e -> {
            try {
                Question q = new Question(0, Integer.parseInt(eId.getText()), qT.getText(), o1.getText(), o2.getText(), o3.getText(), o4.getText(), cA.getText(), Integer.parseInt(mk.getText()));
                if (new QuestionDao().addQuestion(q)) JOptionPane.showMessageDialog(this, "Saved!");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error in input."); }
        });
        return panel;
    }

    // --- TAB 2: UPDATE (With Dropdown & Auto-Fill) ---
    private JPanel createUpdatePanel() {
        JPanel panel = new JPanel(new GridLayout(12, 2, 8, 8));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JTextField eId = new JTextField();
        JButton fetchBtn = new JButton("Fetch Questions");
        JComboBox<Question> qDropdown = new JComboBox<>();
        JTextField qT = new JTextField(); JTextField o1 = new JTextField();
        JTextField o2 = new JTextField(); JTextField o3 = new JTextField();
        JTextField o4 = new JTextField(); JTextField cA = new JTextField();
        JTextField mk = new JTextField();
        JButton updateBtn = new JButton("Apply Changes");

        panel.add(new JLabel("Enter Exam ID:")); panel.add(eId);
        panel.add(new JLabel("Step 1:")); panel.add(fetchBtn);
        panel.add(new JLabel("Step 2: Select Question:")); panel.add(qDropdown);
        panel.add(new JLabel("--- Edit Fields ---")); panel.add(new JLabel(""));
        panel.add(new JLabel("Text:")); panel.add(qT);
        panel.add(new JLabel("Opt 1:")); panel.add(o1);
        panel.add(new JLabel("Opt 2:")); panel.add(o2);
        panel.add(new JLabel("Opt 3:")); panel.add(o3);
        panel.add(new JLabel("Opt 4:")); panel.add(o4);
        panel.add(new JLabel("Correct:")); panel.add(cA);
        panel.add(new JLabel("Marks:")); panel.add(mk);
        panel.add(new JLabel("")); panel.add(updateBtn);

        fetchBtn.addActionListener(e -> {
            qDropdown.removeAllItems();
            List<Question> list = new QuestionDao().getQuestionsByExamId(Integer.parseInt(eId.getText()));
            for (Question q : list) qDropdown.addItem(q);
        });

        // AUTO-FILL LOGIC: When a question is selected, fill the boxes!
        qDropdown.addActionListener(e -> {
            Question selected = (Question) qDropdown.getSelectedItem();
            if (selected != null) {
                qT.setText(selected.getQuestionText()); o1.setText(selected.getOpt1());
                o2.setText(selected.getOpt2()); o3.setText(selected.getOpt3());
                o4.setText(selected.getOpt4()); cA.setText(selected.getCorrectAnswer());
                mk.setText(String.valueOf(selected.getMarks()));
            }
        });

        updateBtn.addActionListener(e -> {
            Question sel = (Question) qDropdown.getSelectedItem();
            if (sel == null) return;
            Question updated = new Question(sel.getId(), Integer.parseInt(eId.getText()), qT.getText(), o1.getText(), o2.getText(), o3.getText(), o4.getText(), cA.getText(), Integer.parseInt(mk.getText()));
            if (new QuestionDao().updateQuestion(updated)) JOptionPane.showMessageDialog(this, "Updated!");
        });
        return panel;
    }

    // --- TAB 3: DELETE (With Dropdown) ---
    private JPanel createDeletePanel() {
        JPanel panel = new JPanel(new GridLayout(5, 2, 10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(15, 15, 15, 15));

        JTextField eId = new JTextField();
        JButton fetchBtn = new JButton("Fetch Questions");
        JComboBox<Question> qDropdown = new JComboBox<>();
        JButton deleteBtn = new JButton("Delete Selected Question");

        panel.add(new JLabel("Enter Exam ID:")); panel.add(eId);
        panel.add(new JLabel("Step 1:")); panel.add(fetchBtn);
        panel.add(new JLabel("Step 2: Select to Delete:")); panel.add(qDropdown);
        panel.add(new JLabel("")); panel.add(deleteBtn);

        fetchBtn.addActionListener(e -> {
            qDropdown.removeAllItems();
            List<Question> list = new QuestionDao().getQuestionsByExamId(Integer.parseInt(eId.getText()));
            for (Question q : list) qDropdown.addItem(q);
        });

        deleteBtn.addActionListener(e -> {
            Question sel = (Question) qDropdown.getSelectedItem();
            if (sel != null && JOptionPane.showConfirmDialog(this, "Delete this question?") == JOptionPane.YES_OPTION) {
                if (new QuestionDao().deleteQuestion(sel.getId())) {
                    JOptionPane.showMessageDialog(this, "Deleted!");
                    qDropdown.removeItem(sel);
                }
            }
        });
        return panel;
    }
}