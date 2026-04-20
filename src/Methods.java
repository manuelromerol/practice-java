import java.util.*;

public class Methods {
    public int firstNumberRepeated(int[] nums) {
        int firstRepeatedNumber = -1;
        HashSet<Integer> hashSet = new HashSet<>();
        for (int n : nums) {
            if (hashSet.contains(n)) {
                firstRepeatedNumber = n;
                break;
            }
            hashSet.add(n);
        }
        return firstRepeatedNumber;
    }

    public char findFirstNonRepeatedChar(String text) {
        char[] charsArray = text.toCharArray();
        HashMap<Character, Integer> hashMap = new HashMap<>();
        for (char c : charsArray) {
            if (hashMap.getOrDefault(c, 0) == 0) {
                hashMap.put(c, 1);
            } else {
                int v = hashMap.get(c) + 1;
                hashMap.put(c, v);
            }

        }
        char firstNonRepeatedChar = '_';
        for (char c : charsArray) {
            if (hashMap.get(c) == 1) {
                firstNonRepeatedChar = c;
                break;
            }
        }
        return firstNonRepeatedChar;
    }

    public String stringTransformation(String text) {
        LinkedHashMap<String, Integer> hashMap = new LinkedHashMap<>();
        for (int i = 0; i < text.length(); i+=2) {
            hashMap.put(text.substring(i, i + 1), Integer.parseInt(text.substring(i + 1, i + 2)));
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : hashMap.entrySet()) {
            String letter = entry.getKey();
            int repeat = entry.getValue();
            sb.repeat(letter, repeat);
        }
        return sb.toString();
    }

    public boolean verifyIfPalindrome(String text) {
        char[] charArray = text.toCharArray();
        String reversedText = "";
        for (int i = charArray.length - 1; i >= 0; i--) {
            reversedText = reversedText.concat(String.valueOf(charArray[i]));
        }
        System.out.println(text);
        System.out.println(reversedText);
        return text.equals(reversedText);
    }

    public boolean sumExist(int[] nums, int target) {
        boolean valid = false;
//        int n1 = nums[0];
//        int n2 = nums[nums.length - 1];
//        for (int i = 0; i < nums.length - 1; i++) {
//            int n3 = n1 + n2;
//            if (n3 == target) {
//                valid = true;
//                System.out.println("n1:" + n1);
//                System.out.println("n2:" + n2);
//                break;
//            } else if (n3 > target) {
//                n2 -= 1;
//            } else {
//                n1 += 1;
//            }
//        }
//        return valid;

        int n1 = 0;
        int n2 = nums.length - 1;
        for (int i = 0; i < nums.length - 1; i++) {
            int n3 = nums[n1] + nums[n2];
            if (n3 == target) {
                System.out.println("n1:" + nums[n1]);
                System.out.println("n2:" + nums[n2]);
                valid = true;
            }
            if (n3 > target) {
                n2--;
            } else {
                n1++;
            }
        }
        return valid;
    }

    public String longestText(String text) {
        int left = 0;
        int maxLength = 0;
        int startIndex = 0;

        HashMap<Character, Integer> hashMap = new HashMap<>();

        // "eceba"
        for (int right = 0; right < text.length(); right++) {
            char c = text.charAt(right);
            hashMap.put(c, hashMap.getOrDefault(c, 0) + 1);

            while (hashMap.size() > 2) {
                char leftChar = text.charAt(left);
                hashMap.put(leftChar, hashMap.get(leftChar) - 1);

                if (hashMap.get(leftChar) == 0) {
                    hashMap.remove(leftChar);
                }
                left++;
            }

            int newMaxLength = right - left + 1;
            if (newMaxLength > maxLength) {
                maxLength = newMaxLength;
                startIndex = left;
            }
            System.out.println("===================");
            System.out.println("left: " + left);
            System.out.println("hash: " + hashMap);
            System.out.println("max: " + maxLength);
            System.out.println("\n\n");
        }

        return text.substring(startIndex, startIndex + maxLength);
    }

    public String maxLength(String text) {
        // attseatatttp

        int left = 0;
        int right = 0;
        int maxLength = 0;
        int startIndex = 0;
        HashMap<Character, Integer> hashMap = new HashMap<>();

        while (right < text.length()) {
            char c = text.charAt(right);
            hashMap.put(c, hashMap.getOrDefault(c, 0) + 1);

            while (hashMap.size() > 2) {
                char leftChar = text.charAt(left);
                hashMap.put(leftChar, hashMap.get(leftChar) - 1);

                if (hashMap.get(leftChar) == 0) {
                    hashMap.remove(leftChar);
                }
                left++;
            }

            int newMaxLength = right - left + 1;
            if (newMaxLength > maxLength) {
                maxLength = newMaxLength;
                startIndex = left;
            }
            right++;
        }
        System.out.println("maxLength: " + maxLength);
        return text.substring(startIndex, startIndex + maxLength);
    }

    public String longestUniqueCharSequence(String text) {
        int left = 0;
        int right = 0;
        int max = 0;
        int starIndex = 0;
        HashSet<Character> hashSet = new HashSet<>();

        while (right < text.length()) {
            char c = text.charAt(right);

            if (hashSet.contains(c)) {
                left++;
            } else {
                hashSet.add(c);
            }

            int newMax = right - left + 1;
            if (newMax > max) {
                max = newMax;
                starIndex = left;
            }
            right++;
        }
        System.out.println("max: " + max);
        return text.substring(starIndex, starIndex + max);
    }

    public void permute() {
        HashMap<Character, Integer> hashMap1 = new HashMap<>();
        HashMap<Character, Integer> hashMap2 = new HashMap<>();

        hashMap1.put('a', 1);
        hashMap1.put('b', 1);
        hashMap2.put('b', 1);
        hashMap2.put('a', 1);

        System.out.println(hashMap1);
        System.out.println(hashMap2);

        System.out.println("equals? " + hashMap1.equals(hashMap2));
    }

    public boolean permute2(String s1, String s2) {
        int right = 0;
        int left = 0;

        HashMap<Character, Integer> hashMap1 = new HashMap<>();
        HashMap<Character, Integer> hashMap2 = new HashMap<>();

        for (int i = 0; i < s1.length(); i++) {
            char c = s1.charAt(i);
            hashMap1.put(c, hashMap1.getOrDefault(c, 0) + 1);
        }

        while (right < s2.length()) {
            char c = s2.charAt(right);
            hashMap2.put(c, hashMap2.getOrDefault(c, 0) + 1);

//            int max = right - left + 1;
            if (right >= s1.length()) {
                char leftChar = s2.charAt(left);
                hashMap2.put(leftChar, hashMap2.get(leftChar) - 1);

                if (hashMap2.get(leftChar) == 0) {
                    hashMap2.remove(leftChar);
                }
                left++;
            }

            if (hashMap1.equals(hashMap2)) {
                return true;
            }

            right++;
        }
        return false;
    }

    public int smallestWindow(int[] nums, int target) {
        int left = 0;
        int right = 0;
        int min = Integer.MAX_VALUE;
        int sum = 0;

        //{2, 3, 1, 2, 4, 3};

        while (right < nums.length) {
            sum += nums[right];
            System.out.println("sum:" + sum);

            while (sum >= target) {
                int actualWindow = right - left + 1;
                if (actualWindow < min) {
                    min = actualWindow;
                    System.out.println("min:"+min);
                }
                sum -= nums[left];
                left++;
            }
            right++;
        }
        return (min == Integer.MAX_VALUE) ? 0 : min;
    }

    public void scan() {
        Scanner input = new Scanner(System.in);
        System.out.println("Text? ");
        String text = input.nextLine();
        System.out.println("Text:"+text);
        input.close();
    }

    public String sort(int[] nums, String order) {
        List<Integer> list = new ArrayList<>();
        for (int n : nums) {
            list.add(n);
        }
        if (order.equals("a") || order.equals("d")) {
            Collections.sort(list);
            if (order.equals("d")) {
                Collections.reverse(list);
            }
            return list.toString();
        }
        System.out.println("Order not specified properly");
        return list.toString();
    }
}
