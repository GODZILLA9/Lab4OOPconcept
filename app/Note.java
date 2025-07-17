import java.time.LocalDate;

public class Note {
    // 🔸 Attributes
    private String title;
    private String context;
    private LocalDate createdDate;

    // 🔧 Constructor
    public Note(String title, String context) {
        this.title = title;
        this.context = context;
        this.createdDate = LocalDate.now();
    }

    // 🔹 Method: getSummary
    public String getSummary() {
        return "หัวข้อ: " + title + " | สร้างเมื่อ: " + createdDate;
    }
}