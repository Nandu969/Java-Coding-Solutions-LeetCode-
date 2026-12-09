class Solution {

    final String[] arr={"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    List<String> a=new ArrayList<>();
    public List<String> letterCombinations(String digits) {
        phone(digits,new StringBuilder());
        
        return a;
    }

    public void phone(String digits,StringBuilder str){
        if(digits.length()==0){
            a.add(str.toString());
            return;
        }
        String k=arr[digits.charAt(0)-'0'];
        for(int i=0;i<k.length();i++){
            str.append(k.charAt(i));
            phone(digits.substring(1),str);
            str.deleteCharAt(str.length()-1);
        }
    }
    
}