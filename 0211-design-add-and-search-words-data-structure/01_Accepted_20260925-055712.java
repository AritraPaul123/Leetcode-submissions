class TrieNode{
    boolean isEnd;
    TrieNode[] children;
    public TrieNode(){
        isEnd=false;
        children=new TrieNode[26];
    }
}
class WordDictionary {
    TrieNode root;
    public WordDictionary() {
        root=new TrieNode();
    }
    
    public void addWord(String word) {
        TrieNode crawler=root;
        for(int i=0;i<word.length();i++){
            int idx=word.charAt(i)-'a';
            if(crawler.children[idx]==null){
                crawler.children[idx]=new TrieNode();
            }
            crawler=crawler.children[idx];
        }
        crawler.isEnd=true;
    }

    public boolean searchUtil(TrieNode root, String word){
        TrieNode crawler=root;
        for(int i=0;i<word.length();i++){
            if(word.charAt(i)=='.'){
                for(int j=0;j<26;j++){
                    if(crawler.children[j]!=null){
                        if(searchUtil(crawler.children[j], word.substring(i+1))){
                            return true;
                        }
                    }
                }
                return false;
            }
            int idx=word.charAt(i)-'a';
            if(crawler.children[idx]==null){
                return false;
            }
            crawler = crawler.children[idx];
    }
    if(crawler!=null && crawler.isEnd==true){
            return true;
    }
    return false;
    }
    
    public boolean search(String word) {
        TrieNode crawler=root;
        return searchUtil(crawler, word);
    }
}

/**
 * Your WordDictionary object will be instantiated and called as such:
 * WordDictionary obj = new WordDictionary();
 * obj.addWord(word);
 * boolean param_2 = obj.search(word);
 */