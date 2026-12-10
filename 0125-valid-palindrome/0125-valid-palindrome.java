class Solution {
    public boolean isPalindrome(String s) {
        String s1="";
        char arr[]=s.toCharArray();
        System.out.println(arr);
        for(int i=0;i<arr.length;i++){
            if(Character.isDigit(arr[i]) || Character.isUpperCase(arr[i]) || Character.isLowerCase(arr[i])){
                if(Character.isUpperCase(arr[i])){
                    arr[i]=Character.toLowerCase(arr[i]);
                }
                s1=s1.concat(String.valueOf(arr[i]));
            }
        }
        int left=0;
        int right=s1.length()-1;
        while(left<right){
            if(s1.charAt(left)==s1.charAt(right)){
                left+=1;
                right-=1;
            }
            else{
                return false;
            }
        }
        return true;
        
    }
}