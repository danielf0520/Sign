public class Sign {
    private int width;
    private String messageDisplayed;


    public Sign(String messageDisplayed, int width) {
        this.messageDisplayed = messageDisplayed;
        this.width = width;
    }


    int numberOfLines() {
        int length = messageDisplayed.length();
        if (length % width > 0) {
            return (length/width) + 1;
        }
        return (length/width);
    }


    String getLines() {
        if (messageDisplayed.isEmpty()) return null;

        String SeparatedString = "";

        int lines = numberOfLines();

        for (int i = 0; i < lines; i++) {
            int start = i * width;
            int end = start + width;

            //so it dont overflow n stuff
            if (end > messageDisplayed.length()) {
                end = messageDisplayed.length();
            }

            SeparatedString += messageDisplayed.substring(start, end);

            //dont add if its not last line
            if (i < lines - 1) {
                SeparatedString += ";";
            }
        }

        return SeparatedString;
    }
}