package n6;

/** _ArraysJvm.kt */
public final class l$a extends n6.c implements java.util.RandomAccess {
    public final int[] i;

    public l$a(int[] array) {
        super();
        this.i = array;
    }

    public int a() {
        int[] array = this.i;
        return array.length;
    }

    public boolean b(int value) {
        int[] array = this.i;
        return n6.i.B(array, value);
    }

    public Integer c(int value) {
        int[] array = this.i;
        int value2 = array[value];
        return Integer.valueOf(value2);
    }

    public final boolean contains(Object object) {
        boolean flag = object instanceof Integer;
        if (flag) {
            Number number = (Number) object;
            int value = number.intValue();
            return this.b(value);
        }
        return false;
    }

    public int d(int value) {
        int[] array = this.i;
        return n6.m.R(array, value);
    }

    public int e(int value) {
        int[] array = this.i;
        return n6.m.d0(array, value);
    }

    public Object get(int value) {
        Integer integer = this.c(value);
        return integer;
    }

    public final int indexOf(Object object) {
        boolean flag = object instanceof Integer;
        if (flag) {
            Number number = (Number) object;
            int value = number.intValue();
            return this.d(value);
        }
        return -1;
    }

    public boolean isEmpty() {
        int[] array = this.i;
        int length = array.length;
        if (length != 0) {
            return false;
        }
        return true;
    }

    public final int lastIndexOf(Object object) {
        boolean flag = object instanceof Integer;
        if (flag) {
            Number number = (Number) object;
            int value = number.intValue();
            return this.e(value);
        }
        return -1;
    }
}
