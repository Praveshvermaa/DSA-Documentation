class Solution {

    public long pow(long baze,long ep,int mod){
        long an = 1;
        while(ep!=0){
            if(ep%2==1){
                an = (an*baze)%mod;
                ep--;
            }
            else{
                baze = (baze*baze)%mod;
                ep = ep/2;
            }
        }
        return an;
    }
    public int countValidStrings(int n, int k) {
        int mod = (int)1e9+7;
        long an1 = pow(26,k,mod);
        long an2 = pow(25,n-k,mod);
        return (int)((an1*an2)%mod);
    }
}