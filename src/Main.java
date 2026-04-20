//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    public static void main(String[] args) {

        /*
        // Reverse characters in string
        String text = "Holodrum";
        char[] textInChars = text.toCharArray();
        StringBuilder sb = new StringBuilder();
        for (int i = textInChars.length; i > 0; i--) {
            sb.append(textInChars[i - 1]);
        }
        System.out.println(sb);

        List<Character> listOfChars = new ArrayList<>();
        for (char c : text.toCharArray()) {
            listOfChars.add(c);
        }
        Collections.reverse(listOfChars);
        StringBuilder reverse = new StringBuilder();
        for (char c : listOfChars) {
            reverse.append(c);
        }
        System.out.println(reverse);


        // order the numbers manually
        int[] array = { 5, 6, 2, 3, 1, 9 };
        List<Integer> list = new ArrayList<>(Arrays.stream(array).boxed().toList());
        Collections.sort(list);
        System.out.println(list);
        Collections.reverse(list);
        System.out.println(list);

        for (int i = 0; i < array.length  - 1; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                int n1 = array[j];
                int n2 = array[j + 1];
                if (n1 < n2) {
                    array[j] = n2;
                    array[j + 1] = n1;
                }
            }
        }
        System.out.println(Arrays.toString(array));
        for (int i = 0; i < array.length  - 1; i++) {
            for (int j = 0; j < array.length - 1; j++) {
                int n1 = array[j];
                int n2 = array[j + 1];
                if (n1 > n2) {
                    array[j] = n2;
                    array[j + 1] = n1;
                }
            }
        }
        System.out.println(Arrays.toString(array));


        List<Integer> list2 = List.of(1, 3, 7, 2, 9, 8);
        System.out.println(list2.get(5));
        List<Character> list3 = List.of('h', 'e', 'l', 'l', 'o');
        System.out.println(list3.get(1));

        List<Character> list4 = text.chars().mapToObj(c -> (char) c).toList();
        System.out.println(list4);


        String text2 = "";
        for (int i = text.length(); i > 0; i--){
            text2 = text2.concat(text.substring(i - 1, i));
        }
        System.out.println(text2);
        */

        Methods methods = new Methods();
        int[] nums1 = { 2, 5, 1, 2, 3, 5 };
        int firstRepeatedNumber = methods.firstNumberRepeated(nums1);
        System.out.println(firstRepeatedNumber);

        String text1 = "abacabad";
        System.out.println(methods.findFirstNonRepeatedChar(text1));

        String text2 = "f2a4b3c5d2e1";
        System.out.println(text2);
        System.out.println(methods.stringTransformation(text2));

        String text3 = "texet";
        System.out.println(methods.verifyIfPalindrome(text3));

//        int[] nums2 = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int[] nums2 = { 2, 4, 6, 8 };
        System.out.println(methods.sumExist(nums2, 6));

        String text4 = "eceba";
        System.out.println(methods.longestText(text4));

        String text5 = "attseatatttp";
        System.out.println(methods.maxLength(text5));

//        String text6 = "abcabcbb";
        String text6 = "abcdabdefbb";
        System.out.println(methods.longestUniqueCharSequence(text6));

        methods.permute();

        String s1 = "ab";
        String s2 = "eidbaooo";
        System.out.println(methods.permute2(s1, s2));

        int[] nums = {2, 3, 1, 2, 4, 3};
        int target = 14;
        System.out.println(methods.smallestWindow(nums, target));

//        methods.scan();

        int[] nums3 = { 2, 5, 1, 2, 3, 5 };
        System.out.println(methods.sort(nums3, "a"));
        System.out.println(methods.sort(nums3, "d"));
        System.out.println(methods.sort(nums3, "u"));
    }
}