import java.util.Scanner;

public class bt1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Nhập tên sách: ");
        String title = sc.nextLine();

        System.out.print("Nhập tác giả: ");
        String author = sc.nextLine();

        System.out.print("Nhập thể loại: ");
        String category = sc.nextLine();
        title = title.trim().replaceAll("\\s+", " ");
        title = title.toUpperCase();
        author = author.trim().replaceAll("\\s+", " ");
        author = author.toLowerCase();

        String[] words = author.split(" ");
        String formattedAuthor = "";

        for (String w : words) {
            formattedAuthor += Character.toUpperCase(w.charAt(0)) + w.substring(1) + " ";
        }
        formattedAuthor = formattedAuthor.trim();
        System.out.println("[" + title + "] - Tác giả: " + formattedAuthor);
    }
}
