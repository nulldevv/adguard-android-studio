package com.google.crypto.tink.shaded.protobuf;

/** ProtobufArrayList.java */
public final class e0 extends com.google.crypto.tink.shaded.protobuf.c implements java.util.RandomAccess {
    public static final com.google.crypto.tink.shaded.protobuf.e0 k;
    public Object[] i;
    public int j;

    static {
        Object[] array = new Object[0];
        com.google.crypto.tink.shaded.protobuf.e0 item = new com.google.crypto.tink.shaded.protobuf.e0(array, 0);
        k = item;
        ((com.google.crypto.tink.shaded.protobuf.c) item).v();
    }

    public e0(Object[] array, int value) {
        super();
        this.i = array;
        this.j = value;
    }

    public static Object[] b(int value) {
        return new Object[value];
    }

    public static com.google.crypto.tink.shaded.protobuf.e0 c() {
        return com.google.crypto.tink.shaded.protobuf.e0.k;
    }

    private void d(int value) {
        if (value < 0) {
            String text = this.e(value);
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
            throw indexOutOfBoundsException;
        }
        int value2 = this.j;
        if (value >= value2) {
            String text2 = this.e(value);
            IndexOutOfBoundsException indexOutOfBoundsException2 = new IndexOutOfBoundsException(text2);
            throw indexOutOfBoundsException2;
        }
    }

    private String e(int value) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Index:");
        stringBuilder.append(value);
        stringBuilder.append(", Size:");
        int value2 = this.j;
        stringBuilder.append(value2);
        return stringBuilder.toString();
    }

    public com.google.crypto.tink.shaded.protobuf.A$i D(int value) {
        com.google.crypto.tink.shaded.protobuf.e0 item = this.g(value);
        return item;
    }

    public void add(int value, Object object) {
        this.a();
        if (value < 0) {
            String text = this.e(value);
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException(text);
            throw indexOutOfBoundsException;
        }
        int value2 = this.j;
        if (value > value2) {
            String text2 = this.e(value);
            IndexOutOfBoundsException indexOutOfBoundsException2 = new IndexOutOfBoundsException(text2);
            throw indexOutOfBoundsException2;
        }
        Object[] array = this.i;
        int length = array.length;
        if (value2 >= length) {
            int value3 = (value2 * 3);
            int value4 = (value3 / 2);
            int value5 = (value4 + 1);
            Object[] array2 = com.google.crypto.tink.shaded.protobuf.e0.b(value5);
            Object[] array3 = this.i;
            System.arraycopy((Object) array3, 0, (Object) array2, 0, value);
            Object[] array4 = this.i;
            int value6 = (value + 1);
            int value7 = this.j;
            int value8 = (value7 - value);
            System.arraycopy((Object) array4, value, (Object) array2, value6, value8);
            this.i = array2;
            Object[] array5 = this.i;
            array5[value] = object;
            int value9 = this.j;
            int value10 = (value9 + 1);
            this.j = value10;
            int value11 = this.modCount;
            int value12 = (value11 + 1);
            this.modCount = value12;
            return;
        }
        int value13 = (value + 1);
        int value14 = (value2 - value);
        System.arraycopy((Object) array, value, (Object) array, value13, value14);
        Object[] array6 = this.i;
        array6[value] = object;
        int value15 = this.j;
        int value16 = (value15 + 1);
        this.j = value16;
        int value17 = this.modCount;
        int value18 = (value17 + 1);
        this.modCount = value18;
    }

    public boolean add(Object object) {
        this.a();
        int value = this.j;
        Object[] array = this.i;
        int length = array.length;
        if (value != length) {
            Object[] array2 = this.i;
            int value2 = this.j;
            int value3 = (value2 + 1);
            this.j = value3;
            array2[value2] = object;
            int value4 = this.modCount;
            int value5 = (value4 + 1);
            this.modCount = value5;
            return true;
        }
        int value6 = (value * 3);
        int value7 = (value6 / 2);
        int value8 = (value7 + 1);
        Object[] array3 = java.util.Arrays.copyOf(array, value8);
        this.i = array3;
        Object[] array4 = this.i;
        int value9 = this.j;
        int value10 = (value9 + 1);
        this.j = value10;
        array4[value9] = object;
        int value11 = this.modCount;
        int value12 = (value11 + 1);
        this.modCount = value12;
        return true;
    }

    public com.google.crypto.tink.shaded.protobuf.e0 g(int value) {
        int value2 = this.j;
        if (value < value2) {
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException();
            throw illegalArgumentException;
        }
        Object[] array = this.i;
        Object[] array2 = java.util.Arrays.copyOf(array, value);
        int value3 = this.j;
        return new com.google.crypto.tink.shaded.protobuf.e0(array2, value3);
    }

    public Object get(int value) {
        this.d(value);
        Object[] array = this.i;
        return array[value];
    }

    public Object remove(int value) {
        this.a();
        this.d(value);
        Object[] array = this.i;
        Object object = array[value];
        int value2 = this.j;
        int value3 = (value2 + -1);
        if (value >= value3) {
            int value4 = this.j;
            int value5 = (value4 + -1);
            this.j = value5;
            int value6 = this.modCount;
            int value7 = (value6 + 1);
            this.modCount = value7;
            return object;
        }
        int value8 = (value + 1);
        int value9 = (value2 - value);
        int value10 = (value9 + -1);
        System.arraycopy((Object) array, value8, (Object) array, value, value10);
        int value11 = this.j;
        int value12 = (value11 + -1);
        this.j = value12;
        int value13 = this.modCount;
        int value14 = (value13 + 1);
        this.modCount = value14;
        return object;
    }

    public Object set(int value, Object object) {
        this.a();
        this.d(value);
        Object[] array = this.i;
        Object object2 = array[value];
        array[value] = object;
        int value2 = this.modCount;
        int value3 = (value2 + 1);
        this.modCount = value3;
        return object2;
    }

    public int size() {
        return this.j;
    }
}
