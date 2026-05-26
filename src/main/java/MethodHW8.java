class MethodHW8 {
    public static int getMaxCharIndex(String str) {
        int maxIndex = 0;
        int maxCount = 1;
        int count = 1;

        for (int i = 1; i < str.length(); i++) {
            char ci = str.charAt(i);
            char cj = str.charAt(i - 1);
            if (ci == cj) {
                count++;
            } else {
                count = 1;
            }
            if (count > maxCount) {
                maxCount = count;
                maxIndex = i - count + 1;
            }

        }

        return maxIndex;
    }
    public static void printCapitals(String s) {
        for (int i = 0; i < s.length(); i++) {
            char c = s.charAt(i);
            if (Character.isUpperCase(c)) {
                System.out.print(c);
            }
        }
        System.out.println();
    }
    public static void printLastReverse(String s){
        String[] words = s.split(" ");
        for (int i = words.length - 1; i >= 0; i--) {
             String word = words[i];
             char last = word.charAt(word.length() - 1);
             System.out.print(last);

        }
        System.out.println();
    }
    public static String insertFrom(String s, String ins , int index){
        String newString = new String(s);
        for (int i = 0; i <s.length(); i++) {
            newString += s.charAt(i) ;
            if (i == index){
                newString += ins;
            }

        }
        return newString;

    }
}
