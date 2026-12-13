class TrieNode{
    boolean isEndOfWord;
    TrieNode[] children;
    public TrieNode(){
        isEndOfWord=false;
        children=new TrieNode[26];
    }
}
class Trie {
    TrieNode root=new TrieNode();
    public Trie() {
        root.isEndOfWord=false;
        for(int i=0;i<26;i++){
            root.children[i]=null;
        }
    }
    
    public void insert(String word) {
        TrieNode crawler=root;
        for(int i=0;i<word.length();i++){
            int idx=word.charAt(i)-'a';
            if(crawler.children[idx]==null){
                crawler.children[idx]=new TrieNode();
            }
            crawler=crawler.children[idx];
        }
        crawler.isEndOfWord=true;
    }
    
    public boolean search(String word) {
        TrieNode crawler=root;
        for(int i=0;i<word.length();i++){
            int idx=word.charAt(i)-'a';
            if(crawler.children[idx]==null){
                return false;
            }
            crawler=crawler.children[idx];
        }
        if(crawler!=null && crawler.isEndOfWord==true){
            return true;
        }else{
            return false;
        }
    }
    
    public boolean startsWith(String prefix) {
        TrieNode crawler=root;
        for(int i=0;i<prefix.length();i++){
            int idx=prefix.charAt(i)-'a';
            if(crawler.children[idx]==null){
                return false;
            }
            crawler=crawler.children[idx];
        }
        return true;
    }
}

/**
 * Your Trie object will be instantiated and called as such:
 * Trie obj = new Trie();
 * obj.insert(word);
 * boolean param_2 = obj.search(word);
 * boolean param_3 = obj.startsWith(prefix);
 */