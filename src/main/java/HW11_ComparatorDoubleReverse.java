import java.util.Comparator;

public class HW11_ComparatorDoubleReverse
        implements Comparator<Double> {

    @Override
    public int compare(Double d1, Double d2) {

        return d1.compareTo(d2);
    }
}
