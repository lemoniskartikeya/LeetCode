class Solution {
    public int maximum69Number(int num) {

        char[] len = String.valueOf(num).toCharArray();

        for (int i = 0; i < len.length; i++) {
            if (len[i] == '6') {
                len[i] = '9';
                break;
            }
        }

        return Integer.parseInt(new String(len));

    }
}
