package lowered.com.google.crypto.tink.shaded.protobuf;

/** SmallSortedMap.java (com.google.crypto.tink.shaded.protobuf.k0$e) */
public final class SmallSortedMap$e {
    /** Ljava/lang/Comparable; */
    public Object e;
    /** Ljava/lang/Object; */
    public Object i;
    /** Lcom/google/crypto/tink/shaded/protobuf/k0; */
    public Object j;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k0;Ljava/lang/Comparable;Ljava/lang/Object;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).j = arg1;
        ((api.java.lang.Object) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).e = arg2;
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).i = arg3;
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k0;Ljava/util/Map$Entry;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.java.util.Map$Entry) arg2).getKey();
        o0 = bridge.Runtime.cast(o0, api.java.lang.Comparable.class);
        arg2 = ((api.java.util.Map$Entry) arg2).getValue();
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).$init(arg1, o0, arg2);
        return;
    }

    /** c(Lcom/google/crypto/tink/shaded/protobuf/k0$e;)I */
    public static int c(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).e();
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) arg1).e();
        iA1 = ((api.java.lang.Comparable) o0).compareTo(arg1);
        return iA1;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).c(arg1);
        return iA1;
    }

    /** d(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int d(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 4; continue; }
                case 1:
                    if (arg2 != null) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 5; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = ((api.java.lang.Object) arg1).$equals(arg2);
                case 5:
                    return iA1;
            }
        }
    }

    /** e()Ljava/lang/Comparable; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).e;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.java.util.Map$Entry ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).e;
                    o3 = ((api.java.util.Map$Entry) arg1).getKey();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).d(o1, o3);
                    if (i1 == 0) { block = 7; continue; }
                case 5:
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).i;
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).d(o1, arg1);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    i0 = i2;
                case 8:
                    return i0;
            }
        }
    }

    /** getKey()Ljava/lang/Object; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).e();
        return o0;
    }

    /** getValue()Ljava/lang/Object; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).i;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).e;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).i;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 ^ i1;
                    return i0;
            }
        }
    }

    /** setValue(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object setValue(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).j;
        api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap.a(o0);
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).i;
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).i = arg1;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).e;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o1 = "=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$e) self).i;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
