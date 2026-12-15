package lowered.com.google.crypto.tink.shaded.protobuf;

/** SmallSortedMap.java (com.google.crypto.tink.shaded.protobuf.k0$g) */
public final class SmallSortedMap$g {
    /** Lcom/google/crypto/tink/shaded/protobuf/k0; */
    public Object e;

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k0;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).e = arg1;
        ((api.java.util.AbstractSet) self).$init();
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/k0;Lcom/google/crypto/tink/shaded/protobuf/k0$a;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).$init(arg1);
        return;
    }

    /** a(Ljava/util/Map$Entry;)Z */
    public static int a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).contains(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).e;
                    o1 = ((api.java.util.Map$Entry) arg1).getKey();
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Comparable.class);
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).r(o1, arg1);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).a(arg1);
        return iA1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).e;
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).clear();
        return;
    }

    /** contains(Ljava/lang/Object;)Z */
    public static int contains(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).e;
                    o1 = ((api.java.util.Map$Entry) arg1).getKey();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).get(o1);
                    arg1 = ((api.java.util.Map$Entry) arg1).getValue();
                    if (o0 == arg1) { block = 5; continue; }
                case 1:
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    iA1 = ((api.java.lang.Object) o0).$equals(arg1);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 1;
                case 6:
                    return iA1;
            }
        }
    }

    /** iterator()Ljava/util/Iterator; */
    public static Object iterator(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$f.$allocate();
        o1 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).e;
        i2 = 0;
        o2 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$f) o0).$init(o1, o2);
        return o0;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.Map$Entry.class);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).contains(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).e;
                    arg1 = ((api.java.util.Map$Entry) arg1).getKey();
                    ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).remove(arg1);
                    iA1 = 1;
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap$g) self).e;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.SmallSortedMap) o0).size();
        return i0;
    }
}
