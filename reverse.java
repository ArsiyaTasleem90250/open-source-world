class Solution {
    public int reverse(int x) {
        double value = 0;
        int mod = 0;
        while(x!=0){
            mod = x%10;
            value = value * 10 + mod;
            x = x/10;
        }

        if(value<=Integer.MAX_VALUE && value>=Integer.MIN_VALUE){
            int resu=(int)value;
            return resu;
           }
        return 0;
    }
}
