package LeetCode.Trie;
class TrieNode {
    public boolean isWord;
    public TrieNode[] child = new TrieNode[26];
    public  TrieNode() {}
}
public class ImplementTrie208 {
    TrieNode root;
    public ImplementTrie208() {
        root = new TrieNode();
    }
    public void insert(String word) {
        TrieNode ws = root;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if(ws.child[c - 'a'] == null) {
                ws.child[c - 'a'] = new TrieNode();
            }
            ws = ws.child[c-'a']; // next child
        }
        ws.isWord = true;
    }
    public boolean search(String word) {
        TrieNode ws = root;
        for(int i = 0; i < word.length(); i++) {
            char c = word.charAt(i);
            if(ws.child[c-'a'] == null) return false;
            ws  = ws.child[c-'a'];
        }
        return ws.isWord;
    }
    public boolean startsWith(String prefix) {
        TrieNode ws = root;
        for(int i = 0; i < prefix.length(); i++) {
            char c = prefix.charAt(i);
            if(ws.child[c - 'a'] == null) return false;
            ws = ws.child[c-'a'];
        }
        return true;
    }
}
