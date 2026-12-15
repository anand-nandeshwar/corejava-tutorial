package programs.strings;

public class FirstNonDuplicate {

    public static void main(String[] args) {
        String s = "Anand";
        System.out.println(firstUniqueChar(s));
    }

    public static int firstUniqueChar(String s) {
        s = s.toLowerCase();
        for (Character ch: s.toCharArray() ) {
            if(getCount(ch, s) < 2 ){
                return s.indexOf(ch);
            }
        }
        return 0;
    }

    static long getCount(Character ch, String s){
        return s.chars().filter(c -> c == ch ).count();
    }
}
