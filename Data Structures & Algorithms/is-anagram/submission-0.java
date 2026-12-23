class Solution {
    public boolean isAnagram(String s, String t) {
      char[] ch1=s.toCharArray();
      Arrays.sort(ch1);
      s=new String(ch1);
      char[] ch2=t.toCharArray();
      Arrays.sort(ch2);
      t=new String(ch2);
      if(s.equals(t))return true;
      return false;
    }
}
