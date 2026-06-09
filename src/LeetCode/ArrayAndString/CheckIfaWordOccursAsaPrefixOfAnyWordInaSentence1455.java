package LeetCode.ArrayAndString;

public class CheckIfaWordOccursAsaPrefixOfAnyWordInaSentence1455 {

    public int isPrefixOfWord(String sentence, String searchWord) {

        String[] list = sentence.split(" ");

        for (int i = 0; i < list.length; i++) {
            System.out.println(list[i].trim());
            if(list[i].trim().startsWith(searchWord)) {
                return i + 1;
            }
        }

        return -1;
    }
}
