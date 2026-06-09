package DesignPattern.Effective;

import java.util.Comparator;
import java.util.Formattable;
import java.util.Formatter;
import java.util.Objects;

public class PhoneNumber implements Formattable, Comparable<PhoneNumber>{
    //https://www.youtube.com/watch?v=jKCSTi5HMw8
    //https://github.com/yanaga/revisiting-effective-java/blob/master/src/main/java/com/redhat/developers/PhoneNumber.java
    private static final PhoneNumber COMMON = new PhoneNumber(123, 1234);
    private final int areaCode;
    private final int number;

    private int hashCode;

    public PhoneNumber(int areaCode, int number) {
        this.areaCode = areaCode;
        this.number = number;
    }

    public static PhoneNumber of(int areaCode, int number) {

        return new PhoneNumber(areaCode, number);
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj instanceof PhoneNumber) {
            PhoneNumber other = (PhoneNumber) obj;
            return Objects.equals(this.areaCode, other.areaCode) && this.number == other.number;
        }
        return false;
    }

    @Override
    public int hashCode() {
        int result = hashCode;
        if (result == 0) {
            result = Objects.hash(this.areaCode, this.number);
        }
        this.hashCode = result;
        return result;
    }

    @Override
    public void formatTo(Formatter formatter, int flags, int width, int precision) {
        formatter.format("%d-%d", areaCode, number);
    }

    private static final Comparator<PhoneNumber> COMPARATOR = Comparator.comparingInt((PhoneNumber p) -> p.areaCode)
            .thenComparingInt(p -> p.number);

    @Override
    public int compareTo(PhoneNumber o) {
        return COMPARATOR.compare(this, o);
    }

    public static void main(String[] args) {
        System.out.println(PhoneNumber.of(200, 2000));
        System.out.printf("%s", PhoneNumber.of(200, 2000));
    }
}
