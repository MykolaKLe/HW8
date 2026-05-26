public class MainHW8 {
    public static void main(String[] args) {
        int res = MethodHW8.getMaxCharIndex("ccbbbdddda");
        System.out.println(res);
        MethodHW8.printCapitals("Hello Course QA 84");
        MethodHW8.printLastReverse("Hello Course QA 84");
        String s = "Hello world";
        String ins = "my ";
        int index = 5;

        String strOutput = MethodHW8.insertFrom(s, ins, index);
        System.out.println(strOutput);



    }
}
