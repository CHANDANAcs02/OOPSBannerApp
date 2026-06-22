/**
 * OOPSBannerApp UC7 - Store Character Pattern in a Class
 *
 * This use case extends UC6 by implementing a CharacterPatternMap class
 * to encapsulate character-to-pattern mappings.
 *
 * @author Developer
 * @version 7.0
 */

public class OOPSBannerApp {

    /**
     * CharacterPatternMap - Inner class for storing character-to-pattern mappings
     */
    static class CharacterPatternMap {

        Character character;
        String[] pattern;

        public CharacterPatternMap(Character character, String[] pattern) {
            this.character = character;
            this.pattern = pattern;
        }

        public Character getCharacter() {
            return character;
        }

        public String[] getPattern() {
            return pattern;
        }
    }

    /**
     * Create and initialize CharacterPatternMap array
     */
    public static CharacterPatternMap[] createCharacterPatternMaps() {

        CharacterPatternMap[] characterPatternMap = new CharacterPatternMap[4];

        characterPatternMap[0] = new CharacterPatternMap('O',
                new String[]{
                        "   ***   ",
                        " **   ** ",
                        "**     **",
                        "**     **",
                        "**     **",
                        " **   ** ",
                        "   ***   "
                });

        characterPatternMap[1] = new CharacterPatternMap('P',
                new String[]{
                        " ****** ",
                        " **   **",
                        "**    **",
                        "******  ",
                        "**      ",
                        "**      ",
                        "**      "
                });

        characterPatternMap[2] = new CharacterPatternMap('S',
                new String[]{
                        " ***** ",
                        " **    ",
                        "**     ",
                        " ***   ",
                        "    ** ",
                        "     **",
                        " ***** "
                });

        characterPatternMap[3] = new CharacterPatternMap(' ',
                new String[]{
                        " ",
                        " ",
                        " ",
                        " ",
                        " ",
                        " ",
                        " "
                });

        return characterPatternMap;
    }

    /**
     * Retrieve pattern for a character
     */
    public static String[] getCharacterPattern(char ch,
                                               CharacterPatternMap[] charMaps) {

        for (CharacterPatternMap charMap : charMaps) {
            if (charMap.getCharacter() == ch) {
                return charMap.getPattern();
            }
        }

        return getCharacterPattern(' ', charMaps);
    }

    /**
     * Print message using ASCII patterns
     */
    public static void printMessage(String message,
                                    CharacterPatternMap[] charMaps) {

        for (int i = 0; i < 7; i++) {

            for (int j = 0; j < message.length(); j++) {

                String[] pattern =
                        getCharacterPattern(message.charAt(j), charMaps);

                System.out.print(pattern[i] + " ");
            }

            System.out.println();
        }
    }

    /**
     * Main method
     */
    public static void main(String[] args) {

        CharacterPatternMap[] charMaps =
                createCharacterPatternMaps();

        String message = "OOPS";

        printMessage(message, charMaps);
    }
}