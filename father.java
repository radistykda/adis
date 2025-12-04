public class father{

public static void main(String[] args) {
        String dadName = "DAD";
        String message = "To the greatest dad in the universe!\nYou are loved beyond words and hearts!";

        // Decorative border
        String border = "******************************************************";

        // Big ASCII heart with dad's name
        String[] heart = {
                "      *****       *****      ",
                "   *********** ***********   ",
                "  *************************  ",
                " *************************** ",
                "  *************************  ",
                "   ********" + centerText(dadName, 8, '*') + "********   ",
                "     *******************     ",
                "       ***************       ",
                "         ***********         ",
                "           *******           ",
                "             ***             ",
                "              *              "
        };

        // Print the card
        System.out.println(border);
        System.out.println("**********  HAPPY FATHER'S DAY!  **********");
        System.out.println(border + "\n");

        // Print the heart
        for (String line : heart) {
            System.out.println(line);
        }

        System.out.println("\n" + message + "\n");
        System.out.println(border);
        System.out.println("             With love,");
        System.out.println("             Your forever fan 💙");
        System.out.println(border);
    }

    // Utility method to center text
    public static String centerText(String text, int width, char padChar) {
        int padding = width - text.length();
        int padStart = padding / 2;
        int padEnd = padding - padStart;
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < padStart; i++) sb.append(padChar);
        sb.append(text);
        for (int i = 0; i < padEnd; i++) sb.append(padChar);
        return sb.toString();
    }
}