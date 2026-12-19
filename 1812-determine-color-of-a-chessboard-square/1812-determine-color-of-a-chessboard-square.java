class Solution {
    public boolean squareIsWhite(String coordinates) {
    int u=coordinates.charAt(0)-'a'+coordinates.charAt(1)-'0'; 
    if(u%2==0)
    return true;
    return false;   
    }
}