class Solution {
    public boolean isValid(String word) {
        if(word.length() < 3) return false;
        word = word.toLowerCase();
        boolean vowel = false;
        boolean conso = false;
        for(char c : word.toCharArray())
        {
            if(c == 'a' || c == 'e' || c == 'i' || c == 'o' || c == 'u')
                vowel = true;
            else if(c >= 'a' && c <= 'z')
                conso = true;
            if (!(c >= 'a' && c <= 'z') && !(c <= '9' && c >= '0'))
                return false;
        }
        return vowel && conso;
    }
}