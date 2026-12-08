package rekursion;

public class Trie {
    
    private final TrieNode root = new TrieNode();
    
    public Trie() {}
    
    public void add(final String word) {
        this.root.add(word);
    }
    public int getPrefixCount(final String prefix) {
        return this.root.getPrefixCount(prefix);
    }
    public int getWordCount(final String word) {
        return this.root.getWordCount(word);
    }

}
