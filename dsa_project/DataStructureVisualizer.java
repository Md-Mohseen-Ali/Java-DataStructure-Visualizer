package dsa_project;

import java.util.InputMismatchException;
import java.util.Scanner;

/**
 * Java Data Structure Visualizer (Console Version)
 * ------------------------------------------------ A single-file, menu-driven
 * Java project implementing classic data structures from scratch (no Java
 * Collections for core logic): - Stack (array based) - Queue (circular array) -
 * Singly Linked List - Binary Search Tree (BST) - Max Heap (array based with
 * manual resize)
 *
 * How to run: 1) Save this file as DataStructureVisualizer.java 2) javac
 * DataStructureVisualizer.java 3) java DataStructureVisualizer
 *
 * Notes: - Core algorithms are implemented manually. - Each operation echoes
 * the structure state after execution. - Input is validated; invalid inputs
 * won’t crash the app.
 */
public class DataStructureVisualizer {

	// --------------------------- Utilities ---------------------------
	private static final Scanner SC = new Scanner(System.in);

	private static int readInt(String prompt) {
		while (true) {
			System.out.print(prompt);
			try {
				int val = SC.nextInt();
				SC.nextLine(); // consume newline
				return val;
			} catch (InputMismatchException e) {
				System.out.println("Invalid input. Please enter an integer.");
				SC.nextLine(); // clear invalid token
			}
		}
	}

	private static void pressEnterToContinue() {
		System.out.println("\nPress ENTER to continue...");
		SC.nextLine();
	}

	// --------------------------- Stack ---------------------------
	private static class StackDS {
		private int[] arr;
		private int top;

		StackDS(int capacity) {
			if (capacity <= 0) {
				capacity = 10;
			}
			arr = new int[capacity];
			top = -1;
		}

		public boolean isEmpty() {
			return top == -1;
		}

		public boolean isFull() {
			return top == arr.length - 1;
		}

		public int size() {
			return top + 1;
		}

		public void push(int x) {
			if (isFull()) {
				// auto-resize to make it user-friendly
				resize(arr.length * 2);
			}
			arr[++top] = x;
		}

		public int pop() {
			if (isEmpty()) {
				throw new RuntimeException("Stack Underflow");
			}
			return arr[top--];
		}

		public int peek() {
			if (isEmpty()) {
				throw new RuntimeException("Stack is empty");
			}
			return arr[top];
		}

		private void resize(int newCap) {
			int[] temp = new int[newCap];
			System.arraycopy(arr, 0, temp, 0, arr.length);
			arr = temp;
		}

		public void display() {
			System.out.print("Stack [bottom -> top]: ");
			if (isEmpty()) {
				System.out.println("(empty)");
				return;
			}
			System.out.print("[");
			for (int i = 0; i <= top; i++) {
				System.out.print(arr[i]);
				if (i != top) {
					System.out.print(", ");
				}
			}
			System.out.println("]");
		}
	}

	// --------------------------- Queue (circular) ---------------------------
	private static class QueueDS {
		private int[] arr;
		private int front, rear, size;

		QueueDS(int capacity) {
			if (capacity <= 0) {
				capacity = 10;
			}
			arr = new int[capacity];
			front = 0;
			rear = -1;
			size = 0;
		}

		public boolean isEmpty() {
			return size == 0;
		}

		public boolean isFull() {
			return size == arr.length;
		}

		public int size() {
			return size;
		}

		public void enqueue(int x) {
			if (isFull()) {
				resize(arr.length * 2);
			}
			rear = (rear + 1) % arr.length;
			arr[rear] = x;
			size++;
		}

		public int dequeue() {
			if (isEmpty()) {
				throw new RuntimeException("Queue Underflow");
			}
			int val = arr[front];
			front = (front + 1) % arr.length;
			size--;
			return val;
		}

		public int peek() {
			if (isEmpty()) {
				throw new RuntimeException("Queue is empty");
			}
			return arr[front];
		}

		private void resize(int newCap) {
			int[] temp = new int[newCap];
			for (int i = 0; i < size; i++) {
				temp[i] = arr[(front + i) % arr.length];
			}
			arr = temp;
			front = 0;
			rear = size - 1;
		}

		public void display() {
			System.out.print("Queue [front -> rear]: ");
			if (isEmpty()) {
				System.out.println("(empty)");
				return;
			}
			System.out.print("[");
			for (int i = 0; i < size; i++) {
				System.out.print(arr[(front + i) % arr.length]);
				if (i != size - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("]");
		}
	}

	// --------------------------- Singly Linked List ---------------------------
	private static class SinglyLinkedList {
		private static class Node {
			int data;
			Node next;

			Node(int d) {
				data = d;
			}
		}

		private Node head;
		private int size = 0;

		public int size() {
			return size;
		}

		public boolean isEmpty() {
			return size == 0;
		}

		public void insertAtHead(int val) {
			Node n = new Node(val);
			n.next = head;
			head = n;
			size++;
		}

		public void insertAtTail(int val) {
			Node n = new Node(val);
			if (head == null) {
				head = n;
				size++;
				return;
			}
			Node cur = head;
			while (cur.next != null) {
				cur = cur.next;
			}
			cur.next = n;
			size++;
		}

		public void insertAtPos(int pos, int val) {
			if (pos < 1 || pos > size + 1) {
				throw new RuntimeException("Invalid position");
			}
			if (pos == 1) {
				insertAtHead(val);
				return;
			}
			Node n = new Node(val);
			Node cur = head;
			for (int i = 1; i < pos - 1; i++) {
				cur = cur.next;
			}
			n.next = cur.next;
			cur.next = n;
			size++;
		}

		public boolean deleteByValue(int val) {
			if (head == null) {
				return false;
			}
			if (head.data == val) {
				head = head.next;
				size--;
				return true;
			}
			Node cur = head;
			while (cur.next != null && cur.next.data != val) {
				cur = cur.next;
			}
			if (cur.next == null) {
				return false;
			}
			cur.next = cur.next.next;
			size--;
			return true;
		}

		public int deleteAtPos(int pos) {
			if (pos < 1 || pos > size) {
				throw new RuntimeException("Invalid position");
			}
			if (pos == 1) {
				int v = head.data;
				head = head.next;
				size--;
				return v;
			}
			Node cur = head;
			for (int i = 1; i < pos - 1; i++) {
				cur = cur.next;
			}
			int v = cur.next.data;
			cur.next = cur.next.next;
			size--;
			return v;
		}

		public int search(int val) {
			Node cur = head;
			int idx = 1;
			while (cur != null) {
				if (cur.data == val) {
					return idx;
				}
				cur = cur.next;
				idx++;
			}
			return -1; // not found
		}

		public void display() {
			System.out.print("LinkedList: ");
			if (head == null) {
				System.out.println("(empty)");
				return;
			}
			Node cur = head;
			System.out.print("[");
			while (cur != null) {
				System.out.print(cur.data);
				if (cur.next != null) {
					System.out.print(" -> ");
				}
				cur = cur.next;
			}
			System.out.println("]");
		}
	}

	// --------------------------- Binary Search Tree ---------------------------
	private static class BST {
		private static class Node {
			int key;
			Node left, right;

			Node(int k) {
				key = k;
			}
		}

		private Node root;

		public void insert(int key) {
			root = insertRec(root, key);
		}

		private Node insertRec(Node node, int key) {
			if (node == null) {
				return new Node(key);
			}
			if (key < node.key) {
				node.left = insertRec(node.left, key);
			} else if (key > node.key) {
				node.right = insertRec(node.right, key);
			}
			// duplicates ignored
			return node;
		}

		public boolean search(int key) {
			return searchRec(root, key) != null;
		}

		private Node searchRec(Node node, int key) {
			if (node == null || node.key == key) {
				return node;
			}
			if (key < node.key) {
				return searchRec(node.left, key);
			} else {
				return searchRec(node.right, key);
			}
		}

		public void delete(int key) {
			root = deleteRec(root, key);
		}

		private Node deleteRec(Node node, int key) {
			if (node == null) {
				return null;
			}
			if (key < node.key) {
				node.left = deleteRec(node.left, key);
			} else if (key > node.key) {
				node.right = deleteRec(node.right, key);
			} else {
				// node with one child or no child
				if (node.left == null) {
					return node.right;
				}
				if (node.right == null) {
					return node.left;
				}
				// node with two children: get inorder successor (min in right subtree)
				Node succ = minNode(node.right);
				node.key = succ.key;
				node.right = deleteRec(node.right, succ.key);
			}
			return node;
		}

		private Node minNode(Node node) {
			while (node.left != null) {
				node = node.left;
			}
			return node;
		}

		public void inorder() {
			System.out.print("Inorder: ");
			inorderRec(root);
			System.out.println();
		}

		private void inorderRec(Node n) {
			if (n == null) {
				return;
			}
			inorderRec(n.left);
			System.out.print(n.key + " ");
			inorderRec(n.right);
		}

		public void preorder() {
			System.out.print("Preorder: ");
			preorderRec(root);
			System.out.println();
		}

		private void preorderRec(Node n) {
			if (n == null) {
				return;
			}
			System.out.print(n.key + " ");
			preorderRec(n.left);
			preorderRec(n.right);
		}

		public void postorder() {
			System.out.print("Postorder: ");
			postorderRec(root);
			System.out.println();
		}

		private void postorderRec(Node n) {
			if (n == null) {
				return;
			}
			postorderRec(n.left);
			postorderRec(n.right);
			System.out.print(n.key + " ");
		}

		public void display() {
			System.out.print("BST (inorder sorted): ");
			inorderRec(root);
			System.out.println();
		}
	}

	// --------------------------- Max Heap ---------------------------
	private static class MaxHeap {
		private int[] heap;
		private int size;

		MaxHeap(int capacity) {
			if (capacity <= 0) {
				capacity = 10;
			}
			heap = new int[capacity];
			size = 0;
		}

		public boolean isEmpty() {
			return size == 0;
		}

		public int size() {
			return size;
		}

		public void insert(int val) {
			ensureCapacity();
			heap[size] = val;
			siftUp(size);
			size++;
		}

		public int getMax() {
			if (isEmpty()) {
				throw new RuntimeException("Heap is empty");
			}
			return heap[0];
		}

		public int extractMax() {
			if (isEmpty()) {
				throw new RuntimeException("Heap Underflow");
			}
			int max = heap[0];
			heap[0] = heap[size - 1];
			size--;
			siftDown(0);
			return max;
		}

		private void ensureCapacity() {
			if (size == heap.length) {
				int[] temp = new int[heap.length * 2];
				System.arraycopy(heap, 0, temp, 0, heap.length);
				heap = temp;
			}
		}

		private void siftUp(int idx) {
			while (idx > 0) {
				int parent = (idx - 1) / 2;
				if (heap[idx] > heap[parent]) {
					swap(idx, parent);
					idx = parent;
				} else {
					break;
				}
			}
		}

		private void siftDown(int idx) {
			while (true) {
				int left = 2 * idx + 1;
				int right = 2 * idx + 2;
				int largest = idx;
				if (left < size && heap[left] > heap[largest]) {
					largest = left;
				}
				if (right < size && heap[right] > heap[largest]) {
					largest = right;
				}
				if (largest != idx) {
					swap(idx, largest);
					idx = largest;
				} else {
					break;
				}
			}
		}

		private void swap(int i, int j) {
			int t = heap[i];
			heap[i] = heap[j];
			heap[j] = t;
		}

		public void display() {
			System.out.print("Heap array level-order: [");
			for (int i = 0; i < size; i++) {
				System.out.print(heap[i]);
				if (i != size - 1) {
					System.out.print(", ");
				}
			}
			System.out.println("]");
		}
	}

	// --------------------------- Menus ---------------------------
	private static void stackMenu() {
		StackDS stack = new StackDS(5);
		while (true) {
			System.out.println("\n--- Stack Menu (Array Based, O(1) push/pop) ---");
			System.out.println("1. Push");
			System.out.println("2. Pop");
			System.out.println("3. Peek");
			System.out.println("4. Display");
			System.out.println("5. Back");
			int ch = readInt("Enter choice: ");
			try {
				switch (ch) {
				case 1 -> {
					int v = readInt("Enter value to push: ");
					stack.push(v);
					System.out.println("Pushed: " + v);
					stack.display();
				}
				case 2 -> {
					int p = stack.pop();
					System.out.println("Popped: " + p);
					stack.display();
				}
				case 3 -> System.out.println("Top element: " + stack.peek());
				case 4 -> stack.display();
				case 5 -> {
					return;
				}
				default -> System.out.println("Invalid choice");
				}
			} catch (RuntimeException ex) {
				System.out.println("Error: " + ex.getMessage());
			}
			pressEnterToContinue();
		}
	}

	private static void queueMenu() {
		QueueDS q = new QueueDS(5);
		while (true) {
			System.out.println("\n--- Queue Menu (Circular Array, O(1) enqueue/dequeue) ---");
			System.out.println("1. Enqueue");
			System.out.println("2. Dequeue");
			System.out.println("3. Peek Front");
			System.out.println("4. Display");
			System.out.println("5. Back");
			int ch = readInt("Enter choice: ");
			try {
				switch (ch) {
				case 1 -> {
					int v = readInt("Enter value to enqueue: ");
					q.enqueue(v);
					System.out.println("Enqueued: " + v);
					q.display();
				}
				case 2 -> {
					int d = q.dequeue();
					System.out.println("Dequeued: " + d);
					q.display();
				}
				case 3 -> System.out.println("Front element: " + q.peek());
				case 4 -> q.display();
				case 5 -> {
					return;
				}
				default -> System.out.println("Invalid choice");
				}
			} catch (RuntimeException ex) {
				System.out.println("Error: " + ex.getMessage());
			}
			pressEnterToContinue();
		}
	}

	private static void linkedListMenu() {
		SinglyLinkedList list = new SinglyLinkedList();
		while (true) {
			System.out.println("\n--- Singly Linked List Menu (O(1) head ops, O(n) search) ---");
			System.out.println("1. Insert at Head");
			System.out.println("2. Insert at Tail");
			System.out.println("3. Insert at Position");
			System.out.println("4. Delete by Value");
			System.out.println("5. Delete at Position");
			System.out.println("6. Search");
			System.out.println("7. Display");
			System.out.println("8. Back");
			int ch = readInt("Enter choice: ");
			try {
				switch (ch) {
				case 1 -> {
					int v = readInt("Enter value: ");
					list.insertAtHead(v);
					list.display();
				}
				case 2 -> {
					int v = readInt("Enter value: ");
					list.insertAtTail(v);
					list.display();
				}
				case 3 -> {
					int pos = readInt("Enter 1-based position: ");
					int v = readInt("Enter value: ");
					list.insertAtPos(pos, v);
					list.display();
				}
				case 4 -> {
					int v = readInt("Enter value to delete: ");
					boolean ok = list.deleteByValue(v);
					System.out.println(ok ? "Deleted." : "Value not found.");
					list.display();
				}
				case 5 -> {
					int pos = readInt("Enter position to delete: ");
					int val = list.deleteAtPos(pos);
					System.out.println("Deleted value: " + val);
					list.display();
				}
				case 6 -> {
					int key = readInt("Enter value to search: ");
					int idx = list.search(key);
					System.out.println(idx == -1 ? "Not found" : ("Found at position " + idx));
				}
				case 7 -> list.display();
				case 8 -> {
					return;
				}
				default -> System.out.println("Invalid choice");
				}
			} catch (RuntimeException ex) {
				System.out.println("Error: " + ex.getMessage());
			}
			pressEnterToContinue();
		}
	}

	private static void bstMenu() {
		BST bst = new BST();
		while (true) {
			System.out.println("\n--- Binary Search Tree Menu (O(log n) avg insert/search) ---");
			System.out.println("1. Insert");
			System.out.println("2. Delete");
			System.out.println("3. Search");
			System.out.println("4. Inorder Traversal");
			System.out.println("5. Preorder Traversal");
			System.out.println("6. Postorder Traversal");
			System.out.println("7. Display (Inorder)");
			System.out.println("8. Back");
			int ch = readInt("Enter choice: ");
			try {
				switch (ch) {
				case 1 -> {
					int v = readInt("Enter key to insert: ");
					bst.insert(v);
					System.out.println("Inserted: " + v);
					bst.display();
				}
				case 2 -> {
					int v = readInt("Enter key to delete: ");
					bst.delete(v);
					System.out.println("Deleted if existed: " + v);
					bst.display();
				}
				case 3 -> {
					int v = readInt("Enter key to search: ");
					System.out.println(bst.search(v) ? "Found" : "Not Found");
				}
				case 4 -> bst.inorder();
				case 5 -> bst.preorder();
				case 6 -> bst.postorder();
				case 7 -> bst.display();
				case 8 -> {
					return;
				}
				default -> System.out.println("Invalid choice");
				}
			} catch (RuntimeException ex) {
				System.out.println("Error: " + ex.getMessage());
			}
			pressEnterToContinue();
		}
	}

	private static void heapMenu() {
		MaxHeap heap = new MaxHeap(5);
		while (true) {
			System.out.println("\n--- Max Heap Menu (Array, O(log n) insert/extract) ---");
			System.out.println("1. Insert");
			System.out.println("2. Get Max");
			System.out.println("3. Extract Max");
			System.out.println("4. Display Level-Order Array");
			System.out.println("5. Back");
			int ch = readInt("Enter choice: ");
			try {
				switch (ch) {
				case 1 -> {
					int v = readInt("Enter value: ");
					heap.insert(v);
					heap.display();
				}
				case 2 -> System.out.println("Max: " + heap.getMax());
				case 3 -> {
					int m = heap.extractMax();
					System.out.println("Extracted: " + m);
					heap.display();
				}
				case 4 -> heap.display();
				case 5 -> {
					return;
				}
				default -> System.out.println("Invalid choice");
				}
			} catch (RuntimeException ex) {
				System.out.println("Error: " + ex.getMessage());
			}
			pressEnterToContinue();
		}
	}

	// --------------------------- Main Menu ---------------------------
	public static void main(String[] args) {
		while (true) {
			System.out.println("\n========== Data Structure Visualizer ==========");
			System.out.println("1. Stack");
			System.out.println("2. Queue");
			System.out.println("3. Singly Linked List");
			System.out.println("4. Binary Search Tree");
			System.out.println("5. Max Heap");
			System.out.println("6. Exit");
			int ch = readInt("Enter your choice: ");
			switch (ch) {
			case 1 -> stackMenu();
			case 2 -> queueMenu();
			case 3 -> linkedListMenu();
			case 4 -> bstMenu();
			case 5 -> heapMenu();
			case 6 -> {
				System.out.println("Goodbye!");
				return;
			}
			default -> System.out.println("Invalid choice. Try again.");
			}
		}
	}
}
