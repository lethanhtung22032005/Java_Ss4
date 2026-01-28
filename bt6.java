import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class bt6{
    public static void main(String[] args) {

        String review = "Cuốn sách này rất tệ, nội dung thật là ngu ngốc và không đáng đọc.";

        String[] blacklist = {"tệ", "ngu ngốc", "không đáng"};

        String regex = "(?i)\\b(" + String.join("|", blacklist) + ")\\b";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(review);

        StringBuilder filtered = new StringBuilder();

        while (matcher.find()) {
            String word = matcher.group();
            String stars = "*".repeat(word.length());
            matcher.appendReplacement(filtered, stars);
        }
        matcher.appendTail(filtered);

        String result = filtered.toString();
        if (result.length() > 200) {
            int cutIndex = result.lastIndexOf(" ", 200);
            if (cutIndex == -1) cutIndex = 200;

            StringBuilder shortReview = new StringBuilder();
            shortReview.append(result.substring(0, cutIndex));
            shortReview.append("...");

            result = shortReview.toString();
        }

        System.out.println("Review sau khi xử lý: " + result);
    }
}
