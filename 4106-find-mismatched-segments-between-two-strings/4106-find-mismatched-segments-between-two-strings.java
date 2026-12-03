class Solution {
    public List<List<String>> findMismatchedSegments(String s1, String s2) {
        List<List<String>> res=new ArrayList<>();
        char arr1[]=s1.toCharArray();
        char arr2[]=s2.toCharArray();
        int n=s1.length();
        int i=0;
        int j=0;
        while(i<n){
            if(arr1[i]==arr2[j]){
                i++;
                j++;
            }
            else{
                int st=i;
                while(i<n && arr1[i]!=arr2[j]){
                    i++;
                    j++;
                }
                String str1=s1.substring(st,i);
                String str2=s2.substring(st,i);
                List<String> list=new ArrayList<>();
                list.add(str1);
                list.add(str2);
                res.add(list);
            }

        }
        return res;

    }
}