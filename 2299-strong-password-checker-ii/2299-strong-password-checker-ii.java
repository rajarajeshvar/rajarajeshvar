class Solution {
    public boolean strongPasswordCheckerII(String password) {
        int l=0,u=0,d=0,sp=0;
        for(int i=0;i<password.length();i++){
            char c=password.charAt(i);
            if(i>0){
                if(c==password.charAt(i-1)){
                return false;}
            }
            if(c>='A' && c<='Z'){
                u++;
            }
            else if(c>='a' && c<='z'){
                l++;
            }
            else if(c>='0' && c<='9'){
                d++;
            }
            else{
                sp++;
            }
        }
    if(d>0 && l>0 && u>0 && sp>0 && password.length()>=8){
        return true;
    }
    else{
        return false;
    }    
    }
}