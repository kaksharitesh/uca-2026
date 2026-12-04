package com.chitkara.tries;

import java.util.ArrayList;
import java.util.List;

public class Trie {

    private final TrieNode root;

    public Trie() {
        this.root = new TrieNode();
    }

    public void insert(String w, int val) {
        TrieNode t = root;
        for (char ch : w.toCharArray()) {
            int index = ch - 'a';
            if (t.children[index] == null) t.children[index] = new TrieNode();
            t = t.children[index];
        }
        t.val = val;
    }

    private TrieNode searchNode(String w) {
        TrieNode t = root;
        for (char ch : w.toCharArray()) {
            int index = ch - 'a';
            if (t.children[index] == null) return null;
            t = t.children[index];
        }
        return t;
    }

    public int search(String w) {
        TrieNode t = searchNode(w);
        if (t == null) return -1;
        return t.val == null ? -1 : t.val;
    }

    public boolean startsWith(String w) {
        TrieNode t = searchNode(w);
        return t != null;
    }

    public void del(String w) {
        del(root, w, 0);
    }

    private boolean hasChild(TrieNode n) {
        for (TrieNode t : n.children) {
            if (t != null) return true;
        }
        return false;
    }

    private boolean del(TrieNode n, String w, int d) {
        if (n == null) return false;
        if (d == w.length()) {
            n.val = null;
            return !hasChild(n);
        }
        int index = w.charAt(d) - 'a';
        if (del(n.children[index], w, d + 1)) {
            n.children[index] = null;
            return n.val == null && !hasChild(n);
        }
        return false;
    }

    public List<String> getAllKeys(String prefix) {
        TrieNode n = searchNode(prefix);
        List<String> result = new ArrayList<>();
        getAllKeys(n, prefix, result);
        return result;
    }

    private void getAllKeys(TrieNode n, String prefix, List<String> result) {
        if (n == null) return;
        if (n.val != null) {
            result.add(prefix);
        }
        for (int i = 0; i < 26; i++) {
            if (n.children[i] != null) {
                char ch = (char) (i + 'a');
                String word = prefix + ch;
                getAllKeys(n.children[i], word, result);
            }
        }
    }

    public List<String> getAllKeys2(String prefix, int length) {
        TrieNode n = searchNode(prefix);
        List<String> result = new ArrayList<>();
        getAllKeys2(n, prefix, result, length);
        return result;
    }

    private void getAllKeys2(TrieNode n, String prefix, List<String> result, int length) {
        if (n == null) return;
        if (n.val != null && prefix.length() == length) {
            result.add(prefix);
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (n.children[i] != null) {
                char ch = (char) (i + 'a');
                String word = prefix + ch;
                getAllKeys2(n.children[i], word, result, length);
            }
        }
    }


    public List<String> getAllKeysEnding(String suffix, int length) {
        return null;
    }

    public List<String> getWildCard(String pattern) {
        return null;
    }
}
