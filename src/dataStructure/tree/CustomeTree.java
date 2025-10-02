package dataStructure.tree;

public class CustomeTree {

	private Node rootNode;

	CustomeTree() {
	}

	public boolean add(Integer data) {
		if (rootNode == null) {
			rootNode = new Node(data);
			return true;
		}
		addNode(rootNode, data);
		return true;

	}

	private void addNode(Node rootNode, Integer data) {
		if (rootNode.data > data) {
			// add to left node
			if (rootNode.leftNode == null) {
				rootNode.leftNode = new Node(data);
			} else {
				addNode(rootNode.leftNode, data);
			}

		} else if (rootNode.data <= data) {
			// add to right node
			if (rootNode.rightNode == null) {
				rootNode.rightNode = new Node(data);
			} else {
				addNode(rootNode.rightNode, data);
			}
		}
	}

	public void traverse() {
		if (rootNode == null) {
			throw new NullPointerException();
		}
		traverse(rootNode);

	}

	private void traverse(Node rootNode) {
		System.out.println(rootNode.data);
		if (rootNode.leftNode != null) {
			traverse(rootNode.leftNode);
		}
		if (rootNode.rightNode != null) {
			traverse(rootNode.rightNode);
		}

	}

	static class Node {
		Integer data;
		Node leftNode;
		Node rightNode;

		Node(Integer data) {
			this.data = data;
		}

		public Integer getData() {
			return data;
		}

		public void setData(Integer data) {
			this.data = data;
		}

		public Node getLeftNode() {
			return leftNode;
		}

		public void setLeftNode(Node leftNode) {
			this.leftNode = leftNode;
		}

		public Node getRightNode() {
			return rightNode;
		}

		public void setRightNode(Node rightNode) {
			this.rightNode = rightNode;
		}

	}

	public static void main(String[] args) {
		CustomeTree customeTree = new CustomeTree();
		customeTree.add(10);
		customeTree.add(5);
		customeTree.add(12);
		customeTree.add(10);
		System.out.println(customeTree);
		customeTree.traverse();
	}

}
