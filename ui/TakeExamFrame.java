package OnlineExamSwing.ui;

import OnlineExamSwing.dao.ExamDao;
import OnlineExamSwing.dao.QuestionDao;
import OnlineExamSwing.dao.ResultDao;
import OnlineExamSwing.model.Question;
import OnlineExamSwing.model.Result; // <-- THIS FIXES YOUR ERROR!

import javax.swing.*;
import java.awt.*;
import java.util.List;

public class TakeExamFrame extends JFrame {
    private List<Question> questionList;
    private int currentQuestionIndex = 0;
    private int score = 0; // This will now track total marks earned

    private JLabel questionLabel;
    private JRadioButton opt1, opt2, opt3, opt4;
    private ButtonGroup optionsGroup;
    private JButton nextBtn, submitBtn;
    private JLabel timerLabel;

    private Timer timer;
    private int timeLeft; 

    public TakeExamFrame(int examId) {
        questionList = new QuestionDao().getQuestionsByExamId(examId);

        if (questionList.isEmpty()) {
            JOptionPane.showMessageDialog(null, "No questions found for this Exam ID!");
            this.dispose();
            return;
        }

        int durationInMinutes = new ExamDao().getExamDuration(examId);
        timeLeft = durationInMinutes * 60;

        setTitle("Examination Environment");
        setSize(600, 400);
        setDefaultCloseOperation(JFrame.DO_NOTHING_ON_CLOSE); 
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel topPanel = new JPanel();
        timerLabel = new JLabel(String.format("Time Remaining: %02d:00", durationInMinutes));
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(Color.RED);
        topPanel.add(timerLabel);
        add(topPanel, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(6, 1, 10, 10));
        questionLabel = new JLabel("");
        questionLabel.setFont(new Font("Arial", Font.BOLD, 14));
        centerPanel.add(questionLabel);

        opt1 = new JRadioButton();
        opt2 = new JRadioButton();
        opt3 = new JRadioButton();
        opt4 = new JRadioButton();

        optionsGroup = new ButtonGroup();
        optionsGroup.add(opt1); optionsGroup.add(opt2);
        optionsGroup.add(opt3); optionsGroup.add(opt4);

        centerPanel.add(opt1); centerPanel.add(opt2);
        centerPanel.add(opt3); centerPanel.add(opt4);
        add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel();
        nextBtn = new JButton("Next Question");
        submitBtn = new JButton("Submit Exam");
        
        if (questionList.size() <= 1) {
            nextBtn.setVisible(false);
            submitBtn.setVisible(true);
        } else {
            submitBtn.setVisible(false);
        }

        bottomPanel.add(nextBtn);
        bottomPanel.add(submitBtn);
        add(bottomPanel, BorderLayout.SOUTH);

        loadQuestion(currentQuestionIndex);
        startTimer();

        nextBtn.addActionListener(e -> {
            checkAnswer();
            if (currentQuestionIndex < questionList.size() - 1) {
                currentQuestionIndex++;
                loadQuestion(currentQuestionIndex);
            }
            
            if (currentQuestionIndex == questionList.size() - 1) {
                nextBtn.setVisible(false);
                submitBtn.setVisible(true);
            }
        });

        submitBtn.addActionListener(e -> finishExam());
    }

    private void loadQuestion(int index) {
        Question q = questionList.get(index);
        // NEW: Displays the marks value next to the question!
        questionLabel.setText("Q" + (index + 1) + " (" + q.getMarks() + " Marks): " + q.getQuestionText());
        opt1.setText(q.getOpt1());
        opt2.setText(q.getOpt2());
        opt3.setText(q.getOpt3());
        opt4.setText(q.getOpt4());
        optionsGroup.clearSelection(); 
    }

    private void checkAnswer() {
        Question currentQ = questionList.get(currentQuestionIndex);
        String selectedAnswer = "";

        if (opt1.isSelected()) selectedAnswer = opt1.getText();
        else if (opt2.isSelected()) selectedAnswer = opt2.getText();
        else if (opt3.isSelected()) selectedAnswer = opt3.getText();
        else if (opt4.isSelected()) selectedAnswer = opt4.getText();

        if (selectedAnswer.equalsIgnoreCase(currentQ.getCorrectAnswer())) {
            // NEW: Add the specific marks for this question, not just +1
            score += currentQ.getMarks();
        }
    }

    private void startTimer() {
        timer = new Timer(1000, e -> {
            timeLeft--;
            int minutes = timeLeft / 60;
            int seconds = timeLeft % 60;
            timerLabel.setText(String.format("Time Remaining: %02d:%02d", minutes, seconds));

            if (timeLeft <= 0) {
                timer.stop();
                JOptionPane.showMessageDialog(this, "Time is up! Auto-submitting exam.");
                finishExam();
            }
        });
        timer.start();
    }

    private void finishExam() {
        timer.stop();
        checkAnswer(); 
        
        // Calculate total possible marks for the whole test
        int totalMarks = 0;
        for(Question q : questionList) {
            totalMarks += q.getMarks();
        }

        // Save to Database (Using "student1" for now)
        Result finalResult = new Result(0, "student1", questionList.get(0).getExamId(), score, totalMarks);
        new ResultDao().saveResult(finalResult);

        JOptionPane.showMessageDialog(this, "Exam Finished & Saved!\nYour Score: " + score + " / " + totalMarks);
        this.dispose(); 
    }
}