package collection.map;

import java.util.HashMap;

public class CustomHashMap<K, V> {

	private Node[] entry;

	public <K,V>CustomHashMap() {
		entry = new Node[10];

	}
	
	public Node[] getEntry() {
		return entry;
	}

	private V put(K key, V value) {
		Node newNode = new Node(key, value);
		if (entry[0] == null) {
			entry[0] = newNode;
		}
		Node headNode = entry[0];
		Node tailNode = entry[0];
		while (headNode.next != null) {
			Node nextNode = headNode.next;
			if (nextNode.next == null)
				tailNode = nextNode;
		}
		V v = (V) tailNode.getValue();
		tailNode = newNode;

		return v;
	}

	static class Node<K, V> {

		K key;
		V value;
		Node next;

		Node(K key, V value) {
			this.key = key;
			this.value = value;
		}

		public K getKey() {
			return key;
		}

		public V getValue() {
			return value;
		}

		public void setNext(Node next) {
			this.next = next;
		}

	}
	
	public static void main(String[] args) {
		CustomHashMap<Integer, String> map=new CustomHashMap();
		System.out.println(map.put(10, "A"));
		System.out.println(map.put(10, "B"));
		for(Node node:map.getEntry()) {
			System.out.println(node.getKey()+"---"+node.getValue());
			
		}
	}

}
