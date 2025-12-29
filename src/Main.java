import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.print("1. ");
        int count1 = 0;
        String str1 = "hu2353ub5u2v34u5h";
        for (int i = 0; i < str1.length(); i++) {
            if (str1.charAt(i) == '1' || str1.charAt(i) == '2' || str1.charAt(i) == '3' || str1.charAt(i) == '4' || str1.charAt(i) == '5' || str1.charAt(i) == '6' || str1.charAt(i) == '7' || str1.charAt(i) == '8' || str1.charAt(i) == '9' || str1.charAt(i) == '0') {
                count1++;
            }
        }
        System.out.println(count1);

        System.out.print("2. ");
        String str2 = "This is a string. this is also string! sentance? or not; yes.";
        int count2 = 0;
        for (int i = 0; i < str2.length(); i++) {
            if (str2.charAt(i) == '.' || str2.charAt(i) == '!' || str2.charAt(i) == ';' || str2.charAt(i) == '?') {
                count2++;
            }
        }
        System.out.println(count2);

        System.out.print("3. ");
        boolean torf1 = true, torf2 = true;
        String str3_1 = "notPalindrome";
        String str3_2 = "isPallaPsi";

        for (int i = 0; i < str3_1.length()/2; i++) {
            if (str3_1.charAt(i) != str3_1.charAt(str3_1.length() - i - 1)){
                torf1 = false;
            }
        }

        for (int i = 0; i < str3_2.length()/2; i++) {
            if (str3_2.charAt(i) != str3_2.charAt(str3_2.length() - i - 1)){
                torf2 = false;
            }
        }
        System.out.println(torf1 + " " + torf2);

        System.out.print("4. ");
        String s1 = "bhfk", s2 = "abcdefghijk";
        boolean torf3 = true;
        for (int i = 0; i < s1.length(); i++) {
            boolean torf4 = false;
            for (int j = 0; j < s2.length(); j++) {
                if (s1.charAt(i) == s2.charAt(j)){
                    torf4 = true;
                }
            }
            if (torf4 == false) {
                torf3 = false;
            }
        }
        System.out.println(torf3);

        System.out.print("5. ");
        String str4_1 = "this is ended with b";
        String str4_2 = "this is ended with o";

        if (str4_1.charAt(str4_1.length() - 1) == 'a' || str4_1.charAt(str4_1.length() - 1) == 'e' || str4_1.charAt(str4_1.length() - 1) == 'i' || str4_1.charAt(str4_1.length() - 1) == 'o' || str4_1.charAt(str4_1.length() - 1) == 'u' || str4_1.charAt(str4_1.length() - 1) == 'y'){
            System.out.println("ends on xmovani");
        } else {
            System.out.println("ends on tanxmovani");
        }
        if (str4_2.charAt(str4_2.length() - 1) == 'a' || str4_2.charAt(str4_2.length() - 1) == 'e' || str4_2.charAt(str4_2.length() - 1) == 'i' || str4_2.charAt(str4_2.length() - 1) == 'o' || str4_2.charAt(str4_2.length() - 1) == 'u' || str4_2.charAt(str4_2.length() - 1) == 'y'){
            System.out.println("ends on xmovani");
        } else {
            System.out.println("ends on tanxmovani");
        }

        System.out.print("6. ");
        String str5 = "STRING";
        String str5Temp = "";
        for (int i = 0; i < str5.length(); i++) {
            str5Temp += str5.charAt(i);
            str5Temp += str5.charAt(i);
        }
        System.out.println(str5Temp);

        System.out.print("7. ");
        Scanner sc = new Scanner(System.in);

        String str6 = sc.next();
        String str7 = "";
        if (str6.length() > 10){
            str7 += str6.charAt(0);
            str7 += String.valueOf(str6.length()-2);
            str7 += str6.charAt(str6.length() - 1);
        }
        System.out.println(str7);
    }
}