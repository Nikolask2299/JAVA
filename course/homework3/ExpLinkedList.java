package homework3;

public class ExpLinkedList <E> {
    
    private Node first;
    private Node last;

    private int size;
    
    private class Node {
        @SuppressWarnings("FieldMayBeFinal")
        private E value;
        private Node prev;  
        private Node next;

        public Node(E value, Node prev, Node next) {
            this.value = value;
            this.prev = prev; 
            this.next = next;
        }

        public E getValue() {
            return value;
        }

        public Node getPrev() {
            return prev;
        }

        public Node getNext() {
            return next;
        }
    }


    public int size() {
        return size;
    }



    public boolean add(E value) {
        if (value == null) {
            return false;
        }

        Node newNode = new Node(value, last, null);
        if (first == null) {
            first = newNode;
            last = newNode;
            size++;
            return true;
        }

        last.next = newNode;
        last = newNode;
        size++;

        return true;
    }

    public E get(int index) {
        if (index < 0 || index >= size) {
            return null;
        }

        Node currentNode = first;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNext();
        }

        return currentNode.getValue();
    }

    public boolean remove(int index) {
        if (index < 0 || index >= size) {
            return false;
        }
        if (index == 0) {
            first = first.getNext();
            if (first == null) {
                last = null;
            }
            size--;
            return true;
        }

        if (index == size - 1) {
            last = last.getPrev();
            last.next = null;
            size--;
            return true;
        }

        Node currentNode = first;
        for (int i = 0; i < index; i++) {
            currentNode = currentNode.getNext();
        }

        currentNode.getPrev().next = currentNode.getNext();
        currentNode.getNext().prev = currentNode.getPrev();
        size--;

       return true;
    }

    public boolean addAll(ExpLinkedList<E> list) {
        if (list == null || list.size() == 0 || this == list) {
            return false;
        }

        if (first == null) {
            first = list.first;
            last = list.last;
            size++;
            return true;
        }

        last.next = list.first;
        list.first.prev = last;
        last = list.last;
        size += list.size();

       return true;
    }    

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        Node currentNode = first;
        while (currentNode!= null) {
            sb.append(currentNode.getValue());
            if (currentNode.getNext() != null) {
                sb.append(", ");
            }
            currentNode = currentNode.getNext();
        }

        return sb.append("]").toString();
    }


    public static void main(String[] args) {
        ExpLinkedList<Integer> list = new ExpLinkedList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list.toString());
        list.remove(1);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list.toString());

        ExpLinkedList<Integer> list2 = new ExpLinkedList<>();
        list2.add(4);
        list2.add(5);
        list.addAll(list2);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list.toString());

        ExpLinkedList<String> list3 = new ExpLinkedList<>();
        list3.add("Apple");
        list3.add("Banana");
        list3.add("Cherry");
        list3.addAll(list3);
        System.out.println("Size: " + list3.size());
        System.out.println("List: " + list3.toString());

        
        System.out.println(list.get(0));
        System.out.println(list.get(2));
        System.out.println(list.get(4));
    }
}
