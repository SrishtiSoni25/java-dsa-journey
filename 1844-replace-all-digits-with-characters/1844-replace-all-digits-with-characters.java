class Solution {
    public String replaceDigits(String s) {
        char[] arr = s.toCharArray();//convert into char because java in mutable

        for (int i = 1; i < arr.length; i += 2) {//becz digits are alternate pos 
            // arr[i] = (char)(arr[i - 1] + (arr[i] - '0'));//A+1=B,B+1=C
            //current digit-0
            int shift=arr[i]-'0';
            arr[i]=(char)(arr[i-1]+shift);
        }

        return new String(arr);
    }
}