import java.util.*;
public class collections {
    public static void main(String[] args) {
       /* List<Integer> list=new ArrayList<>();
        list.add(2);
        list.add(4);
        list.add(6);
        list.add(8);
        list.add(2);
        System.out.println("Org:"+list);
        list.remove(2);
        System.out.println("After removing:"+list);
        list.add(2,5);
        System.out.println(list);
        list.set(3,4);
        System.out.println(list); 
        System.out.println(list.get(1));
        list.clear();
        System.out.println(list.size());
        System.out.println(list.isEmpty());
*/
      /*   List<Float> list=new ArrayList<>();
        list.add(2.4f);
        list.add(2.68f);
        list.add(0.2f);
        list.add(1.2f);
        list.add(1.5f);
        list.add(2.4f);
        System.out.println(list);
        */
       /*  List<Character> list=new ArrayList<>();
        list.add('l');
        list.add('a');
        list.add('m');
        list.add('a');
        list.add('r');
        System.out.println(list.equals(list));
        list.addFirst('i');
        list.addLast('2');
        System.out.println(list.contains('r'));
        System.out.println(list.reversed());
        list.removeFirst();
        list.removeLast();
        System.out.println(list);
        */
       /*  LinkedList<Integer> list=new LinkedList<>();
        list.addFirst(2);
        list.add(4);
        list.add(6);
        list.add(8);
        list.addLast(10);
        list.removeFirst();
        list.removeLast();
        System.out.println(list);
        System.out.println(list.getFirst());
        System.out.println(list.getLast());
        */
        Queue<String> list=new ArrayDeque<>();
        list.add("Hii");
        list.add("hello");
        System.out.println(list.peek());
        System.out.println(list);
        list.poll();
        System.out.println(list.size());
        System.out.println(list.isEmpty());
        System.out.println(list);
    }
}
