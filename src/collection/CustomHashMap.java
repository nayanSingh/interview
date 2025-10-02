package collection;

import java.util.Objects;

public class CustomHashMap {

	private Node[] hashTable;

	public CustomHashMap() {
		hashTable = new Node[7];
	}

	public Object put(Object key, Object value) {
		Node node = new Node(key, value, null);
		int hash = node.getHash();
		Node nodeExist = hashTable[hash];
		if (nodeExist == null) {
			hashTable[hash] = node;
			return null;
		} else {
			if (nodeExist.getKey() != key) {
				nodeExist.setNext(node);
				return null;
			} else {
				Object tempValue = nodeExist.getValue();
				nodeExist.setValue(value);
				return tempValue;
			}
		}
	}

	public Object get(Object key) {
		Node node = getNode(key);
		if (node != null)
			return node.getValue();
		else
			return null;
	}

	private Node getNode(Object key) {
		int hash = (int) key % 7;
		Node node = hashTable[hash];
		if (node.getKey() == key)
			return node;
		while (node.getNext() != null) {
			node = node.getNext();
			if (node.getKey() == key)
				return node;

		}
		return null;
	}

	public static void main(String[] args) {

		CustomHashMap map = new CustomHashMap();
		System.out.println(map.put(24, "A"));
		System.out.println(map.put(24, "Z"));
		System.out.println(map.put(17, "AB"));
		System.out.println(map.put(16, "B"));

		System.out.println(map.get(24));
		System.out.println(map.get(17));
	}
}

class Node {

	private Object key;
	private Object value;
	private int hash;
	private Node next;

	public Node(Object key, Object value, Node next) {
		this.key = key;
		this.value = value;
		this.hash = hashCode();
		System.out.println(key + " Hash Code Is " + this.hash);
		this.next = next;
	}

	@Override
	public int hashCode() {
		// return Objects.hash(key);
		return (int) key % 7;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Node other = (Node) obj;
		return Objects.equals(key, other.key);
	}

	public Object getKey() {
		return key;
	}

	public void setKey(Object key) {
		this.key = key;
	}

	public Object getValue() {
		return value;
	}

	public void setValue(Object value) {
		this.value = value;
	}

	public int getHash() {
		return hash;
	}

	public void setHash(int hash) {
		this.hash = hash;
	}

	public Node getNext() {
		return next;
	}

	public void setNext(Node next) {
		this.next = next;
	}

}
