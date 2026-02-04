package Lec64;
import java.util.*;

public class Trie {
    class Node {
        char ch;
        boolean isTerminal;
        HashMap<Character, Node> child;
        public Node(char ch) {
            this.ch = ch;
            child = new HashMap<>();
        }
    }
    private Node root;
    public Trie() {

    }

    public void insert(String word) {
        Node curr=root;
        for(int i=0;i<word.length();i++) {
            char ch=word.charAt(i);
            if(curr.child.containsKey(ch)) {

            }else {
                Node nn=new Node(ch);
                curr.child.put(ch,nn);
                curr=nn;
            }
        }
    }

    public static void main(String[] args) {
        // TODO Auto-generated method stub

    }
}
public class Trie {
    
}
