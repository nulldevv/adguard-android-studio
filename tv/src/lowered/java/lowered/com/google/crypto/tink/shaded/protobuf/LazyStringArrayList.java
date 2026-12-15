package lowered.com.google.crypto.tink.shaded.protobuf;

/** LazyStringArrayList.java (com.google.crypto.tink.shaded.protobuf.F) */
public final class LazyStringArrayList {
    /** Lcom/google/crypto/tink/shaded/protobuf/F; */
    public static Object j;
    /** Lcom/google/crypto/tink/shaded/protobuf/G; */
    public static Object k;
    /** Ljava/util/List; */
    public Object i;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.j = o0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) o0).u();
        api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.k = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        i0 = 10;
        ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).$init(i0);
        return;
    }

    /** <init>(I)V */
    public static void initialize$2(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).$init(o0);
        return;
    }

    /** <init>(Ljava/util/ArrayList;)V */
    public static void initialize$3(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$init();
        ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i = arg1;
        return;
    }

    /** c(Ljava/lang/Object;)Ljava/lang/String; */
    public static Object c(Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.String ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.String.class);
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) arg1).A();
                    return arg1;
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, byte[].class);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.Internal.j(arg1);
                    return arg1;
            }
        }
    }

    /** B(I)Lcom/google/crypto/tink/shaded/protobuf/A$i; */
    public static Object B(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).e(arg1);
        return oA1;
    }

    /** D0(I)Ljava/lang/Object; */
    public static Object D0(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        oA1 = ((api.java.util.List) o0).get(arg1);
        return oA1;
    }

    /** H0()Z */
    public static int H0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$H0();
        return i0;
    }

    /** add(ILjava/lang/Object;)V */
    public static void add(Object self, int arg1, Object arg2) throws Throwable {
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).b(arg1, arg2);
        return;
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$add(arg1);
        return iA1;
    }

    /** addAll(ILjava/util/Collection;)Z */
    public static int addAll(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    i0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyStringList ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.LazyStringList.class);
                    arg2 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringList) arg2).i();
                case 2:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
                    arg1 = ((api.java.util.List) o0).addAll(arg1, arg2);
                    iA2 = ((api.java.util.AbstractList) self).modCount;
                    iA2 = iA2 + 1;
                    ((api.java.util.AbstractList) self).modCount = iA2;
                    return arg1;
            }
        }
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll$2(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).size();
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).addAll(i0, arg1);
        return iA1;
    }

    /** b(ILjava/lang/String;)V */
    public static void b(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        ((api.java.util.List) o0).add(arg1, arg2);
        arg1 = ((api.java.util.AbstractList) self).modCount;
        arg1 = arg1 + 1;
        ((api.java.util.AbstractList) self).modCount = arg1;
        return;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        ((api.java.util.List) o0).clear();
        i0 = ((api.java.util.AbstractList) self).modCount;
        i0 = i0 + 1;
        ((api.java.util.AbstractList) self).modCount = i0;
        return;
    }

    /** d(I)Ljava/lang/String; */
    public static Object d(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
                    o0 = ((api.java.util.List) o0).get(arg1);
                    i1 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    return o0;
                case 2:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).A();
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.ByteString) o0).l();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
                    ((api.java.util.List) o0).set(arg1, o1);
                case 5:
                    return o1;
                case 6:
                    o0 = bridge.Runtime.cast(o0, byte[].class);
                    o1 = api.com.google.crypto.tink.shaded.protobuf.Internal.j(o0);
                    i0 = api.com.google.crypto.tink.shaded.protobuf.Internal.g(o0);
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
                    ((api.java.util.List) o0).set(arg1, o1);
                case 8:
                    return o1;
            }
        }
    }

    /** e(I)Lcom/google/crypto/tink/shaded/protobuf/F; */
    public static Object e(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).size();
                    if (arg1 < i0) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg1);
                    oA1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
                    ((api.java.util.ArrayList) o0).addAll(oA1);
                    oA1 = api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) oA1).$init(o0);
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalArgumentException.$allocate();
                    ((api.java.lang.IllegalArgumentException) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$$equals(arg1);
        return iA1;
    }

    /** g(I)Ljava/lang/String; */
    public static Object g(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        oA1 = ((api.java.util.List) o0).remove(arg1);
        i0 = ((api.java.util.AbstractList) self).modCount;
        i0 = i0 + 1;
        ((api.java.util.AbstractList) self).modCount = i0;
        oA1 = api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.c(oA1);
        return oA1;
    }

    /** get(I)Ljava/lang/Object; */
    public static Object get(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).d(arg1);
        return oA1;
    }

    /** h(ILjava/lang/String;)Ljava/lang/String; */
    public static Object h(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        oA1 = ((api.java.util.List) o0).set(arg1, arg2);
        oA1 = api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.c(oA1);
        return oA1;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$$hashCode();
        return i0;
    }

    /** i()Ljava/util/List; */
    public static Object i(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        o0 = api.java.util.Collections.unmodifiableList(o0);
        return o0;
    }

    /** m()Lcom/google/crypto/tink/shaded/protobuf/G; */
    public static Object m(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).H0();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnmodifiableLazyStringList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.UnmodifiableLazyStringList) o0).$init(self);
                    return o0;
                case 2:
                    return self;
            }
        }
    }

    /** remove(I)Ljava/lang/Object; */
    public static Object remove(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).g(arg1);
        return oA1;
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$remove(arg1);
        return iA1;
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$removeAll(arg1);
        return iA1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).$parent$retainAll(arg1);
        return iA1;
    }

    /** set(ILjava/lang/Object;)Ljava/lang/Object; */
    public static Object set(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
        oA1 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).h(arg1, arg2);
        return oA1;
    }

    /** size()I */
    public static int size(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** v0(Lcom/google/crypto/tink/shaded/protobuf/h;)V */
    public static void v0(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) self).i;
        ((api.java.util.List) o0).add(arg1);
        iA1 = ((api.java.util.AbstractList) self).modCount;
        iA1 = iA1 + 1;
        ((api.java.util.AbstractList) self).modCount = iA1;
        return;
    }
}
