public class fother {
       public static void main(String[] args) throws InterruptedException {
        String dadName = "DAD"; // You can change this to your dad's name

        // ASCII art heart template
        String[] heart = {
            "  **   **  ",
            " ****** *** ",
            "***********",
            " ********* ",
            "  *******  ",
            "   *****   ",
            "    ***    ",
            "     *     "
        };

        // ASCII stars for sparkles
        String[] stars = { " ✦ ", " ✧ ", " ✶ ", " ✸ ", " ✹ " };

        // Colors ANSI escape codes
        String[] colors = { "\u001B[31m", "\u001B[35m", "\u001B[36m", "\u001B[33m" };
        String reset = "\u001B[0m";

        // Print banner
        printBanner(dadName, colors, reset);
        Thread.sleep(1000);

        // Heart animation loop
        for (int beat = 0; beat < 6; beat++) {
            clearScreen();
            // Print hearts with dynamic color and sparkles
            for (int i = 0; i < heart.length; i++) {
                String line = heart[i];
                // Add random sparkles
                line = addSparkles(line, stars);
                System.out.println(colors[beat % colors.length] + line + reset);
            }
            Thread.sleep(400);

            clearScreen();
            // Slightly smaller heart for heartbeat effect
            for (int i = 0; i < heart.length; i++) {
                String line = heart[i].replace("*", "+");
                line = addSparkles(line, stars);
                System.out.println(colors[(beat + 1) % colors.length] + line + reset);
            }
            Thread.sleep(400);
        }

        // Final heart and message
        clearScreen();
        for (String line : heart) {
            line = addSparkles(line, stars);
            System.out.println(colors[1] + line + reset);
        }

        System.out.println("\n\n💙 HAPPY FATHER'S DAY 💙");
        System.out.println("To the greatest dad in the universe: " + dadName + "!");
        System.out.println("You are loved beyond words and hearts! ❤️");
    }

    // Function to randomly insert sparkles into a line
    public static String addSparkles(String line, String[] stars) {
        StringBuilder sb = new StringBuilder();
        for (char c : line.toCharArray()) {
            if (c == ' ' && Math.random() < 0.2) {
                sb.append(stars[(int) (Math.random() * stars.length)]);
            } else {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    // Print ASCII banner of dad's name
    public static void printBanner(String name, String[] colors, String reset) throws InterruptedException {
        String banner = "💙  " + name + "  💙";
        for (int i = 0; i < banner.length(); i++) {
            System.out.print(colors[i % colors.length] + banner.charAt(i) + reset);
            Thread.sleep(100);
        }
        System.out.println("\n");
    }

    // Clear screen function
    public static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }
}
