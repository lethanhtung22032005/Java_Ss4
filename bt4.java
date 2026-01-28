import java.util.regex.Pattern;
import java.util.regex.Matcher;

public class bt4 {
    public static void main(String[] args) {

        String cardID = "TV202312345";
        String regexFull = "^[A-Z]{2}\\d{9}$";
        Pattern patternFull = Pattern.compile(regexFull);
        Matcher matcherFull = patternFull.matcher(cardID);

        if (matcherFull.matches()) {
            System.out.println("Mã thẻ hợp lệ!");
        } else {

            if (!cardID.matches("^[A-Z]{2}.*")) {
                System.out.println("Thiếu hoặc sai tiền tố (phải là 2 chữ cái in hoa)");
            } else if (!cardID.matches("^[A-Z]{2}\\d{4}.*")) {
                System.out.println("Năm không hợp lệ");
            } else if (!cardID.matches("^[A-Z]{2}\\d{9}$")) {
                System.out.println("Phần số ngẫu nhiên không hợp lệ");
            } else {
                System.out.println("Mã thẻ không hợp lệ");
            }
        }
    }
}
