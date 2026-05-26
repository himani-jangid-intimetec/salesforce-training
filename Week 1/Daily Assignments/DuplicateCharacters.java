public class DuplicateCharacters {
    public static void main(String[] args) {
        String str = "programming";

        char[] characters = str.toCharArray();

        System.out.println("Duplicate Characters: ");

        for(int index = 0; index < characters.length; index++) {
            int count = 1;

            for(int iterator = index + 1; iterator < characters.length; iterator++) {
                if (characters[index] == characters[iterator] && characters[index] != ' ') {
                    count++;
                    characters[iterator] = ' ';
                }
            }

            if (count > 1 && characters[index] != ' ') {
                System.out.println(characters[index]);
            }
        }
    }
}

