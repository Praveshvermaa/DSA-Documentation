class Solution {
    public String[] assignUmbrella(int[] rain) {
        int dayalice = 0;
        int daybob = 0;
        int n = rain.length;
        String [] an = new String[n];
        for(int i=0;i<n;i++){
            if(rain[i]==0){
                an[i] = "None";
            }
            else{
                if(i==n-1||rain[i+1]==0){
                    an[i] = "Bob";
                    daybob++;
                }
                else{
                    if(daybob<dayalice){
                        an[i] = "Bob";
                        daybob++;
                    }
                    else{
                        an[i] = "Alice";
                        dayalice++;
                    }
                }
            }
        }
        return an;
    }
}