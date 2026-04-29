package OnlineExamSwing.model;

public class Result {
    private int id;
    private String username;
    private int examId;
    private int score;
    private int totalMarks;

    public Result(int id, String username, int examId, int score, int totalMarks) {
        this.id = id; this.username = username; this.examId = examId;
        this.score = score; this.totalMarks = totalMarks;
    }

    public String getUsername() { return username; }
    public int getExamId() { return examId; }
    public int getScore() { return score; }
    public int getTotalMarks() { return totalMarks; }
}
