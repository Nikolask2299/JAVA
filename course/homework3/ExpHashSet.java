package homework3;

public class ExpHashSet <E> {
    private E[][] array;

    private int size;
    
    public int size() {
        return size;
    }

    @SuppressWarnings("unchecked")
    private void resize() {
        E[][] newArray = (E[][]) new Object[array.length * 2][8];

        for (E[] array1 : array) {
            for (E value : array1) {
                if (value != null) {
                    int newind = value.hashCode() % newArray.length;
                    for (int j = 0; j < 8; j++) {
                        if (newArray[newind][j] == null) {
                            newArray[newind][j] = value;
                            break;
                        }
                    }
                } else {
                    break;
                }
            }
        }

        array = newArray;
    }

    @SuppressWarnings("unchecked")
    public ExpHashSet() {
        array = (E[][]) new Object[10][8];
        size = 0;
    }
    public boolean contains(E element) {
        int index = element.hashCode() % array.length;
        for (E value : array[index]) {
            if (element.equals(value)) {
                return true;
            }
        }
        return false;
    }
    public boolean add(E value) {
        if (value == null) {
            return false;
        }

        int index = value.hashCode() % array.length;

        for (int i = 0; i < 8; i++) {
            if (array[index][i] == null) {
                array[index][i] = value;
                size++;
                if (size > array.length * 8 * 0.7) {
                    resize();
                }
                return true;
            }

           if (array[index][i].equals(value)) {
               return false;
           }
        }

        return false;
    }

    public boolean remove(E value) {
        if (value == null) {
            return false;
        }

        int index = value.hashCode() % array.length;

        for (int i = 0; i < 8; i++) {
            if (array[index][i] != null && array[index][i].equals(value)) {
                array[index][i] = null;
                size--;
                return true;
            }
        }

        return false;
    }
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("{");
        for (E[] array1 : array) {
            for (E value : array1) {
                if (value!= null) {
                    sb.append(value).append(", ");
                }
            }
        }
        sb.setLength(sb.length() - 2);
        sb.append("}");
        return sb.toString();
    }



    public static void main(String[] args) {
        ExpHashSet<String> set = new ExpHashSet<>();
        set.add("Hello");
        set.add("World");
        set.add("Java");
        set.add("Hello");
        System.err.println(set.contains("GIGACODE"));
        System.out.println(set.toString()); 
        set.remove("Hello");
        System.out.println(set.toString());
    }
}
