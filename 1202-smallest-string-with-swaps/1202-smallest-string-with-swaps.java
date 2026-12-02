class Solution {
    int[] parent;
    int find(int x) {
        if(parent[x]!=x) {
            parent[x]=find(parent[x]);
        }
        return parent[x];
    }
    void union(int x, int y) {
        int px=find(x);
        int py=find(y);
        if(px!=py) {
            parent[px]=py;
        }
    }
    public String smallestStringWithSwaps(String s, List<List<Integer>> pairs) {
        char arr[]=s.toCharArray();
        int n=s.length();
        parent =new int[n];
        for(int i=0;i<n;i++){
            parent[i]=i;
        }
        for(List<Integer> pair:pairs){
            union(pair.get(0),pair.get(1));
        }
        HashMap<Integer,PriorityQueue<Character>> map=new HashMap<>();
        for(int i=0;i<n;i++) {
            int root=find(i);
            map.putIfAbsent(root,new PriorityQueue<>());
            map.get(root).offer(s.charAt(i));
        }
        StringBuilder sb=new StringBuilder();
        for(int i=0;i<n;i++){
            int root=find(i);
            sb.append(map.get(root).poll());
        }
        return sb.toString();
    }
}