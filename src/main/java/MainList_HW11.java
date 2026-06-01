import java.util.ArrayList;
import java.util.LinkedList;


public class MainList_HW11 {

    public static void main(String[] args) {
        ArrayList<Double> listD =
                new ArrayList<Double>();
        listD.add(new Double(1.0));
        listD.add(new Double(2.3));
        listD.add(new Double(3.0));
        listD.add(new Double(0.0));
        listD.add(new Double(-3.3));
        System.out.println(listD);


        System.out.println();
        HW11_ComparatorDoubleReverse compHW =
                new HW11_ComparatorDoubleReverse();
        listD.sort(compHW);
        System.out.println(listD);


        LinkedList<Integer> listInt =
                new LinkedList<>();

        listInt.add(1);
        listInt.add(23);
        listInt.add(37);
        listInt.add(4);
        listInt.add(59);
        listInt.add(67);
        System.out.println(listInt);

        HW11_ComparatorIntegerReverse compHW1 =
                new HW11_ComparatorIntegerReverse();
        listInt.sort(compHW1);
        System.out.println(listInt);

    }
}