import java.util.HashMap;

/**
 * OOPSBannerApp UC8 - Use Map for Character Patterns and Render via Function
 *
 * This use case extends UC7 by utilizing the Collections Framework to manage
 * character patterns in a more flexible and efficient manner.
 *
 * @author Developer
 * @version 8.0
 */
public class OOPSBannerApp {

    /**
     * Creates a HashMap containing ASCII art patterns for supported characters.
     *
     * @return a HashMap where keys are characters and values are String arrays
     */
    public static HashMap<Character, String[]> createCharacterMap() {

        HashMap<Character, String[]> charMap = new HashMap<>();

        charMap.put('O', new String[]{
                "   ***   ",
                " **   ** ",
                "**     **",
                "**     **",
                "**     **",
                " **   ** ",
                "   ***   "
        });

        charMap.put('P', new String[]{
                " ****** ",
                " **   **",
                "**    **",
                "******  ",
                "**      ",
                "**      ",
                "**      "
        });

        charMap.put('S', new String[]{
                " ***** ",
                " **    ",
                "**     ",
                " ***   ",
                "    ** ",
                "     **",
                " ***** "
        });

        return charMap;
    }

    /**
     * Displays the banner message using the provided character map.
     *
     * @param message message to display
     * @param charMap character-to-pattern map
     */
    public static void displayBanner(String message,
                                     HashMap<Character, String[]> charMap) {

        int patternHeight = charMap.get('O').length;

        for (int line = 0; line < patternHeight; line++) {

            StringBuilder sb = new StringBuilder();

            for (char ch : message.toCharArray()) {

                String[] pattern = charMap.get(ch);

                sb.append(pattern[line]).append(" ");
            }

            System.out.println(sb.toString());
        }
    }

    /**
     * Main entry point
     */
    public static void main(String[] args) {

        HashMap<Character, String[]> charMap = createCharacterMap();

        String message = "OOPS";

        displayBanner(message, charMap);
    }
}