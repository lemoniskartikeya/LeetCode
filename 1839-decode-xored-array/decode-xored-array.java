class Solution {
    public int[] decode(int[] encoded, int first) {

        int[] org = new int[encoded.length+1];
        org[0] = first;
        for(int i = 0; i< encoded.length; i++){
            org[i+1] = org[i] ^ encoded[i];
        }

        return org;
    }
}
