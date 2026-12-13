class Solution {  //Pattern: Simulation Approach
    public String addBinary(String a, String b) {
        int augend_length=a.length(),addend_length=b.length();
        StringBuilder binarySum=new StringBuilder();
        int carry=0;
        while(augend_length>0 || addend_length>0 ||carry==1){
            int sum=0;
            if(augend_length>0){
                sum+=a.charAt(augend_length-1)-'0';
                --augend_length;
            }
            if(addend_length>0){
                sum+=b.charAt(addend_length-1)-'0';
                --addend_length;
            }
            sum+=carry;
            binarySum.append(sum&1); 
            carry=sum>>1; 
        }
        return binarySum.reverse().toString();
    }
}