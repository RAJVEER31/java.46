import java.util.ArrayList;
import java.util.Scanner;

public class ReviewProcessor {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        ArrayList<Review> reviews = new ArrayList<>();

        System.out.println("Enter number of reviews:");
        int n = Integer.parseInt(scanner.nextLine());

        for (int i = 0; i < n; i++) {
            System.out.println("Enter comment for review " + (i + 1) + ":");
            String comment = scanner.nextLine();
            reviews.add(new Review(comment));
        }

        ArrayList<String> filteredComments = collectComments(reviews);

        System.out.println("Comments containing '!':");
        for (String comment : filteredComments) {
            System.out.println(comment);
        }
    }
    public static ArrayList<String> collectComments(ArrayList<Review> reviews) {
        ArrayList<String> commentsWithExclamation = new ArrayList<>();
        for (Review review : reviews) {
            String comment = review.getComment();
            if (comment.contains("!")) {
                commentsWithExclamation.add(comment);
            }
        }
        return commentsWithExclamation;
    }
}
class Review{
    private String comment;
    public Review(String comment){
        this.comment = comment;
    }
    public String getComment() {
        return comment;
    }
}
