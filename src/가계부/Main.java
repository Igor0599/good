package 가계부;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    
    static ArrayList<AccountBook> bookList = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    
    public static void main(String[] args) {
        
        while (true) {
            System.out.println("\n===== 가계부 프로그램 =====");
            System.out.println("1. 항목 추가");
            System.out.println("2. 항목 조회");
            System.out.println("3. 항목 수정");
            System.out.println("4. 항목 삭제");
            System.out.println("5. 날짜로 검색");
            System.out.println("6. 제목으로 검색");
            System.out.println("7. 월별 결산");
            System.out.println("8. 기간별 결산");
            System.out.println("0. 종료");
            System.out.println("========================");
            System.out.print("선택: ");
            
            int choice = sc.nextInt();
            sc.nextLine();
            
            if (choice == 1) {
                addItem();
            } else if (choice == 2) {
                viewAllItems();
            } else if (choice == 3) {
                updateItem();
            } else if (choice == 4) {
                deleteItem();
            } else if (choice == 5) {
                searchByDate();
            } else if (choice == 6) {
                searchByTitle();
            } else if (choice == 7) {
                monthlyReport();
            } else if (choice == 8) {
                periodReport();
            } else if (choice == 0) {
                System.out.println("프로그램을 종료합니다.");
                break;
            } else {
                System.out.println("잘못된 입력입니다.");
            }
        }
        
        sc.close();
    }
    
    public static void addItem() {
        System.out.println("\n----- 항목 추가 -----");
        
        System.out.print("제목: ");
        String title = sc.nextLine();
        
        System.out.print("구분 (수입/지출): ");
        String type = sc.nextLine();
        
        System.out.print("금액: ");
        int amount = sc.nextInt();
        sc.nextLine();
        
        System.out.print("날짜 (YYYY-MM-DD): ");
        String date = sc.nextLine();
        
        System.out.print("내용: ");
        String content = sc.nextLine();
        
        AccountBook newItem = new AccountBook(title, type, amount, date, content);
        bookList.add(newItem);
        
        System.out.println("항목이 추가되었습니다!");
    }
    
    public static void viewAllItems() {
        System.out.println("\n----- 전체 항목 조회 -----");
        
        if (bookList.size() == 0) {
            System.out.println("등록된 항목이 없습니다.");
            return;
        }
        
        for (int i = 0; i < bookList.size(); i++) {
            System.out.println("[" + (i + 1) + "번 항목]");
            bookList.get(i).printInfo();
        }
    }
    
    public static void updateItem() {
        System.out.println("\n----- 항목 수정 -----");
        
        if (bookList.size() == 0) {
            System.out.println("등록된 항목이 없습니다.");
            return;
        }
        
        viewAllItems();
        
        System.out.print("수정할 항목 번호: ");
        int index = sc.nextInt() - 1;
        sc.nextLine();
        
        if (index < 0 || index >= bookList.size()) {
            System.out.println("잘못된 번호입니다.");
            return;
        }
        
        AccountBook item = bookList.get(index);
        
        System.out.print("새 제목 (Enter시 유지): ");
        String title = sc.nextLine();
        if (!title.equals("")) {
            item.setTitle(title);
        }
        
        System.out.print("새 구분 (수입/지출, Enter시 유지): ");
        String type = sc.nextLine();
        if (!type.equals("")) {
            item.setType(type);
        }
        
        System.out.print("새 금액 (0입력시 유지): ");
        int amount = sc.nextInt();
        sc.nextLine();
        if (amount != 0) {
            item.setAmount(amount);
        }
        
        System.out.print("새 날짜 (Enter시 유지): ");
        String date = sc.nextLine();
        if (!date.equals("")) {
            item.setDate(date);
        }
        
        System.out.print("새 내용 (Enter시 유지): ");
        String content = sc.nextLine();
        if (!content.equals("")) {
            item.setContent(content);
        }
        
        System.out.println("항목이 수정되었습니다!");
    }
    
    public static void deleteItem() {
        System.out.println("\n----- 항목 삭제 -----");
        
        if (bookList.size() == 0) {
            System.out.println("등록된 항목이 없습니다.");
            return;
        }
        
        viewAllItems();
        
        System.out.print("삭제할 항목 번호: ");
        int index = sc.nextInt() - 1;
        sc.nextLine();
        
        if (index < 0 || index >= bookList.size()) {
            System.out.println("잘못된 번호입니다.");
            return;
        }
        
        bookList.remove(index);
        System.out.println("항목이 삭제되었습니다!");
    }
    
    public static void searchByDate() {
        System.out.println("\n----- 날짜로 검색 -----");
        
        System.out.print("검색할 날짜 (YYYY-MM-DD): ");
        String searchDate = sc.nextLine();
        
        boolean found = false;
        
        for (int i = 0; i < bookList.size(); i++) {
            AccountBook item = bookList.get(i);
            if (item.getDate().equals(searchDate)) {
                System.out.println("[" + (i + 1) + "번 항목]");
                item.printInfo();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("해당 날짜의 항목이 없습니다.");
        }
    }
    
    public static void searchByTitle() {
        System.out.println("\n----- 제목으로 검색 -----");
        
        System.out.print("검색할 제목: ");
        String searchTitle = sc.nextLine();
        
        boolean found = false;
        
        for (int i = 0; i < bookList.size(); i++) {
            AccountBook item = bookList.get(i);
            if (item.getTitle().equals(searchTitle)) {
                System.out.println("[" + (i + 1) + "번 항목]");
                item.printInfo();
                found = true;
            }
        }
        
        if (!found) {
            System.out.println("해당 제목의 항목이 없습니다.");
        }
    }
    
    public static void monthlyReport() {
        System.out.println("\n----- 월별 결산 -----");
        
        System.out.print("연도 (YYYY): ");
        String year = sc.nextLine();
        
        System.out.print("월 (MM): ");
        String month = sc.nextLine();
        
        int totalIncome = 0;
        int totalExpense = 0;
        
        for (int i = 0; i < bookList.size(); i++) {
            AccountBook item = bookList.get(i);
            String itemDate = item.getDate();
            
            String yearMonth = year + "-" + month;
            if (itemDate.startsWith(yearMonth)) {
                if (item.getType().equals("수입")) {
                    totalIncome += item.getAmount();
                } else if (item.getType().equals("지출")) {
                    totalExpense += item.getAmount();
                }
            }
        }
        
        System.out.println("\n" + year + "년 " + month + "월 결산");
        System.out.println("수입: " + totalIncome + "원");
        System.out.println("지출: " + totalExpense + "원");
        System.out.println("잔액: " + (totalIncome - totalExpense) + "원");
    }
    
    public static void periodReport() {
        System.out.println("\n----- 기간별 결산 -----");
        
        System.out.println("시작 날짜를 입력하세요.");
        System.out.print("연도 (YYYY): ");
        String startYear = sc.nextLine();
        System.out.print("월 (MM): ");
        String startMonth = sc.nextLine();
        System.out.print("일 (DD): ");
        String startDay = sc.nextLine();
        String startDate = startYear + "-" + startMonth + "-" + startDay;
        
        System.out.println("종료 날짜를 입력하세요.");
        System.out.print("연도 (YYYY): ");
        String endYear = sc.nextLine();
        System.out.print("월 (MM): ");
        String endMonth = sc.nextLine();
        System.out.print("일 (DD): ");
        String endDay = sc.nextLine();
        String endDate = endYear + "-" + endMonth + "-" + endDay;
        
        int totalIncome = 0;
        int totalExpense = 0;
        
        for (int i = 0; i < bookList.size(); i++) {
            AccountBook item = bookList.get(i);
            String itemDate = item.getDate();
            
            if (itemDate.compareTo(startDate) >= 0 && itemDate.compareTo(endDate) <= 0) {
                if (item.getType().equals("수입")) {
                    totalIncome += item.getAmount();
                } else if (item.getType().equals("지출")) {
                    totalExpense += item.getAmount();
                }
            }
        }
        
        System.out.println("\n" + startDate + " ~ " + endDate + " 결산");
        System.out.println("수입: " + totalIncome + "원");
        System.out.println("지출: " + totalExpense + "원");
        System.out.println("잔액: " + (totalIncome - totalExpense) + "원");
    }
}