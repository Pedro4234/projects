public class P004 {
    public static void main(String[] args) {
        int num;
        String strNum = "";
        int topPalind = 0;
        String flipped;
        for (int i = 0;i<1000;i++) {
            for (int j = 0;j<1000;j++) {
                num = i*j;
                strNum = strNum + (i*j); // convert to string
                if (strNum.length() % 2 == 0) { // even number of digits
                    // check if palindrome with no middle number
                    /*String s = "hello";
                    String flipped = new StringBuilder(s).reverse().toString();   // "olleh"
                     */
                    flipped = new StringBuilder(strNum.substring(0,strNum.length()/2)).reverse().toString();   // "olleh"
                    if (flipped.equals(strNum.substring((strNum.length()/2),strNum.length()))) {
                        if (topPalind < num) {
                            topPalind = num;
                        }
                        
                    } 
                else {
                    flipped = new StringBuilder(strNum.substring(0,(strNum.length()/2)-2)).reverse().toString();
                    if (flipped.equals(strNum.substring(((strNum.length()/2)-1),strNum.length()))) {
                        if (topPalind < num) {
                            topPalind = num;
                        }
                    }
                }
                

                }
                strNum = "";
            }
        }
        System.out.println(topPalind);
    }
}
