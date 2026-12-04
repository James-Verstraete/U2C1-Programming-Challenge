public class Solution {
    /**
     * DO NOT MODIFY THE METHOD NAME OR THE PARAMETERS
     * PLEASE REFER TO THE PROBLEMS.MD FILE FOR QUESTION DETAILS
     **/

    public Solution() {}

    public String everyOtherChar(String str) {
        String newStr = "";
        for (int i = 0; i < str.length(); i++) {
            if (i % 2 == 0) {
                if (!((str.substring(i, i + 1)).equals(" "))) {
                    newStr += str.substring(i, i + 1);
                }
            }
        }
        return newStr;
    }

    public int halvingSteps(int num) {
        int count = 0;
        int numDivide = num;
        while (numDivide != 1) {
            numDivide /= 2;
            count++;
        }
        return count;
    }

    public double factorial(int num) {
        double newNum = 1;
        if (num == 0) {
            newNum = 1;
        } else {
            for (int i = num; i > 0; i--)
            newNum *= i;
        }
        return newNum;
    }

    public String rightTriangle(int rows, String symbol) {
        String newStr = "";
        for (int i = 1; i <= rows; i++) {
            for (int j = 1; j <= i; j++) {
                newStr += symbol;
            }
            newStr += "\n";
        }
        return newStr;
    }

}
