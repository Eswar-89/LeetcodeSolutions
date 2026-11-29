class Solution {
    public String convertToTitle(int col) {
        StringBuilder title = new StringBuilder();

        while(col > 0){
            col--;
            int r = col%26;

            title.append((char)(r+'A'));

            col = col/26;
        }
        return title.reverse().toString();
    }
}