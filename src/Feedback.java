public class Feedback {

    private int rating;
    private String comment;

    public Feedback(int rating, String comment) {
        this.rating = rating;
        this.comment = comment;
    }

    public int getRating() {
        return rating;
    }

    public String getComment() {
        return comment;
    }

    public void displayFeedback() {
        System.out.println("Rating : " + rating + "/5");
        if (comment != null && !comment.isEmpty()) {
            System.out.println("Comment: " + comment);
        } else {
            System.out.println("No comments provided.");
        }
    }
}

