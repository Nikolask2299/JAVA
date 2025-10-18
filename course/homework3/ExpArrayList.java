package homework3;
import java.lang.reflect.Array;

public class ExpArrayList <E> {
    
    private E[] array;

    private int size;
    
    public int size() {
        return size;
    }


    @SuppressWarnings("unchecked")
    private void allocate() {
        E[] newArray = (E[]) Array.newInstance(array.getClass().getComponentType(), size * 2);
        System.arraycopy(array, 0, newArray, 0, size);
        this.array = newArray;
    }

    @SuppressWarnings("unchecked")
    public ExpArrayList() {
         this.size = 0;
         this.array = (E[]) new Object[10];
    }



    public boolean add(E value) {
        if (size == array.length) {
            allocate();
        }

        array[size++] = value;
        return true;
    }

    public E get(int index) {
        if (index >= 0 && index < size) {
            return array[index];
        }
        return null;
    }

    public boolean remove(int index) {
        if (index < 0 && index > size) {
            return false;
        }

        for (int i = index; i < size - 1; i++) {
            array[i] = array[i + 1];
        }
        array[--size] = null;
        return true;
    }

    public boolean addAll(ExpArrayList<E> list) {
        
        if (list == null || list.size() == 0) {
            return false;
        }

        if (list == this) {
            return false;
        }

        for (int i = 0; i < list.size(); i++) {
            add(list.get(i));
        }

        return true;
    }    

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < size; i++) {
            sb.append(array[i]);
            if (i < size - 1) {
                sb.append(", ");
            }
        }
        sb.append("]");
        return sb.toString();
    }


    public static void main(String[] args) {
        ExpArrayList<Integer> list = new ExpArrayList<>();
        list.add(1);
        list.add(2);
        list.add(3);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list.toString());
        list.remove(1);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list.toString());

        ExpArrayList<Integer> list2 = new ExpArrayList<>();
        list2.add(4);
        list2.add(5);
        list.addAll(list2);
        System.out.println("Size: " + list.size());
        System.out.println("List: " + list.toString());

        ExpArrayList<String> list3 = new ExpArrayList<>();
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
