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

    public List<String> getAllKeysByPrefix(String prefix) {
        TrieNode n = searchNode(prefix);
        List<String> result = new ArrayList<>();
        getAllKeysByPrefix(n, prefix, result);
        return result;
    }

    private void getAllKeysByPrefix(TrieNode n, String prefix, List<String> result) {
        if (n == null) return;
        if (n.val != null) {
            result.add(prefix);
        }
        for (int i = 0; i < 26; i++) {
            if (n.children[i] != null) {
                char ch = (char) (i + 'a');
                String word = prefix + ch;
                getAllKeysByPrefix(n.children[i], word, result);
            }
        }
    }

    public List<String> getAllKeysByPrefixAndLength(String prefix, int length) {
        TrieNode n = searchNode(prefix);
        List<String> result = new ArrayList<>();
        getAllKeysByPrefixAndLength(n, prefix, result, length);
        return result;
    }

    private void getAllKeysByPrefixAndLength(TrieNode n, String prefix, List<String> result, int length) {
        if (n == null) return;
        if (n.val != null && prefix.length() == length) {
            result.add(prefix);
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (n.children[i] != null) {
                char ch = (char) (i + 'a');
                String word = prefix + ch;
                getAllKeysByPrefixAndLength(n.children[i], word, result, length);
            }
        }
    }


    public List<String> getAllKeysBySuffixAndLength(char suffix, int length) {
        List<String> result = new ArrayList<>();
        getAllKeysBySuffixAndLength(root, "", suffix, result, length);
        return result;
    }

    private void getAllKeysBySuffixAndLength(TrieNode n, String prefix, char suffix, List<String> result, int length) {
        if (n == null || prefix.length() > length) return;
        if (prefix.length() == length - 1) {
            if (n.children[suffix - 'a'] != null && n.children[suffix - 'a'].val != null) {
                result.add(prefix + suffix);
            }
            return;
        }
        for (int i = 0; i < 26; i++) {
            if (n.children[i] != null) {
                char ch = (char) (i + 'a');
                String word = prefix + ch;
                getAllKeysBySuffixAndLength(n.children[i], word, suffix, result, length);
            }
        }
    }

    public List<String> getAllKeysByPattern(String pattern) {
        List<String> result = new ArrayList<>();
        getAllKeysByPattern(root, "", pattern, result);
        return result;
    }

    private void getAllKeysByPattern(TrieNode n, String prefix, String pattern, List<String> result) {
        if (n == null) return;
        if (prefix.length() == pattern.length()) {
            if (n.val != null)
                result.add(prefix);
            return;
        }
        char currentPattern = pattern.charAt(prefix.length());
        if (currentPattern != '*') {
            if (n.children[currentPattern - 'a'] != null) {
                String word = prefix + currentPattern;
                getAllKeysByPattern(n.children[currentPattern - 'a'], word, pattern, result);
            }
        } else {
            for (int i = 0; i < 26; i++) {
                if (n.children[i] != null) {
                    char ch = (char) (i + 'a');
                    String word = prefix + ch;
                    getAllKeysByPattern(n.children[i], word, pattern, result);
                }
            }
        }
    }
}
