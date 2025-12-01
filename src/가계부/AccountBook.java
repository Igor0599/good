package 가계부;

public class AccountBook {
	
	private String title;
    private String type;
    private int amount;
    private String date;
    private String content;
    
    public AccountBook(String title, String type, int amount, String date, String content) {
        this.title = title;
        this.type = type;
        this.amount = amount;
        this.date = date;
        this.content = content;
    }
    
    public String getTitle() {
        return title;
    }
    
    public String getType() {
        return type;
    }
    
    public int getAmount() {
        return amount;
    }
    
    public String getDate() {
        return date;
    }
    
    public String getContent() {
        return content;
    }
    
    public void setTitle(String title) {
        this.title = title;
    }
    
    public void setType(String type) {
        this.type = type;
    }
    
    public void setAmount(int amount) {
        this.amount = amount;
    }
    
    public void setDate(String date) {
        this.date = date;
    }
    
    public void setContent(String content) {
        this.content = content;
    }
    
    public void printInfo() {
        System.out.println("제목: " + title);
        System.out.println("구분: " + type);
        System.out.println("금액: " + amount + "원");
        System.out.println("날짜: " + date);
        System.out.println("내용: " + content);
        System.out.println("------------------------");
    }
}