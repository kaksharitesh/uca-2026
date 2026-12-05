package com.chitkara.tries;

public class TrieTest {

    public static void main(String[] args) {
        Trie t = new Trie();
        t.insert("tommy", 26);
        System.out.println(t.search("tommy")); // 26
        System.out.println(t.search("tom")); // -1
        System.out.println(t.startsWith("tom")); // true

        t.insert("tom", 10);
        System.out.println(t.search("tommy")); // 26
        System.out.println(t.search("tom")); // 10
        System.out.println(t.startsWith("tom")); // true


        t.del("tom");
        System.out.println(t.search("tommy")); // 26
        System.out.println(t.search("tom")); // -1
        System.out.println(t.startsWith("tom")); // true

        t.insert("tom", 10);
        t.del("tommy");
        System.out.println(t.search("tommy")); // -1
        System.out.println(t.search("tom")); // 10
        System.out.println(t.startsWith("tom")); // true
        System.out.println(t.startsWith("tomm")); // false

        t.insert("tommy", 2);
        t.insert("tomm", 3);
        t.insert("toss", 4);
        t.insert("tomorrow", 5);
        t.insert("cats", 6);
        t.insert("dogs", 7);
        t.insert("dogss", 8);

        System.out.println(t.getAllKeysByPrefix(""));   // all
        System.out.println(t.getAllKeysByPrefix("tom"));   // tom, tomorrow tomm, tommy
        System.out.println(t.getAllKeysByPrefixAndLength("to", 4));  // tomm toss
        System.out.println(t.getAllKeysBySuffixAndLength('s', 4));   //toss, cats dogs   //***s
        System.out.println(t.getAllKeysByPattern("*om*")); // tomm
        System.out.println(t.getAllKeysByPattern("to**"));  // tomm toss
        System.out.println(t.getAllKeysByPattern("***s"));  // //toss, cats dogs   //***s
     }
}
