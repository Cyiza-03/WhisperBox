package models;

public class Report {
    private static int count = 0;
    private int id;
    private String content;

    public Report(String content) {
        this.id = ++count;
        this.content = content;
    }

    public int getId(){
        return id;
    }

    public String getContent() {
        return content;
    }

    public String toString(){
        return "Report #" + id + ": " + content;
    }
}
