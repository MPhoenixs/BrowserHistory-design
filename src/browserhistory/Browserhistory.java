package browserhistory;
import java.util.*;
public class Browserhistory {
      private static class Node {
        String url;
        Node prev, next;
        Node(String url) { this.url = url; }
    }

    private Node head;        
    private Node tail;        
    private Node current;     
    private List<String> log; 

    // Initialize with homepage
    public Browserhistory(String homepage) {
        Node node = new Node(homepage);
        head = tail = current = node;
        log = new ArrayList<>();
        log.add(homepage);
    }

    // Visit a new URL
    public void visit(String url) {
        if (current.next != null) {
            Node tmp = current.next;
            while (tmp != null) {
                Node nxt = tmp.next;
                tmp.prev = tmp.next = null;
                tmp = nxt;
            }
            current.next = null;
            tail = current;
        }

        Node node = new Node(url);
        node.prev = current;
        current.next = node;
        current = node;
        tail = node;

        log.add(url);
    }

    public String back(int steps) {
        while (steps > 0 && current.prev != null) {
            current = current.prev;
            steps--;
        }
        return current.url;
    }

    public String forward(int steps) {
        while (steps > 0 && current.next != null) {
            current = current.next;
            steps--;
        }
        return current.url;
    }

    public String getCurrent() {
        return current.url;
    }

    public List<String> getChainHistory() {
        List<String> out = new ArrayList<>();
        for (Node p = head; p != null; p = p.next) out.add(p.url);
        return out;
    }

    public List<String> getAllHistory() {
        return new ArrayList<>(log);
    }

    public void printChain() {
        StringBuilder sb = new StringBuilder();
        for (Node p = head; p != null; p = p.next) {
            if (p == current) sb.append("[").append(p.url).append("]");
            else sb.append(p.url);
            if (p.next != null) sb.append(" -> ");
        }
        System.out.println(sb.toString());
    }
    public static void main(String[] args) {
        Browserhistory bh = new Browserhistory("google.com");
        bh.visit("facebook.com");
        bh.back(1);
        bh.visit("instagram.com");

        System.out.println("Navigation Chain: " + bh.getChainHistory());
        System.out.println("Permanent History: " + bh.getAllHistory());
        bh.printChain();
    }
    
}
