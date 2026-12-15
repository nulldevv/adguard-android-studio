package lowered.com.google.crypto.tink.shaded.protobuf;

/** AbstractProtobufList.java (com.google.crypto.tink.shaded.protobuf.c) */
public abstract class AbstractProtobufList {
    public boolean e;

    /** remove(I)Ljava/lang/Object; */
    public abstract Object remove$(int arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        int i0 = 0;
        ((api.java.util.AbstractList) self).$init();
        i0 = 1;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).e = i0;
        return;
    }

    /** P0()Z */
    public static int P0(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).e;
        return i0;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).e;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.java.lang.UnsupportedOperationException.$allocate();
                    ((api.java.lang.UnsupportedOperationException) o0).$init();
                    throw (Throwable) o0;
            }
        }
    }

    /** add(Ljava/lang/Object;)Z */
    public static int add(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        iA1 = ((api.java.util.AbstractList) self).$parent$add(arg1);
        return iA1;
    }

    /** addAll(ILjava/util/Collection;)Z */
    public static int addAll(Object self, int arg1, Object arg2) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        arg1 = ((api.java.util.AbstractList) self).$parent$addAll(arg1, arg2);
        return arg1;
    }

    /** addAll(Ljava/util/Collection;)Z */
    public static int addAll$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$addAll(arg1);
        return iA1;
    }

    /** clear()V */
    public static void clear(Object self) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        ((api.java.util.AbstractList) self).$parent$clear();
        return;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object arg1) throws Throwable {
        Object o2 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != self) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (arg1 instanceof api.java.util.List ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    i1 = (arg1 instanceof api.java.util.RandomAccess ? 1 : 0);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    iA1 = ((api.java.util.AbstractList) self).$parent$$equals(arg1);
                    return iA1;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                    i1 = ((api.java.util.AbstractCollection) self).size();
                    i3 = ((api.java.util.List) arg1).size();
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i3 = i2;
                case 9:
                    if (i3 >= i1) { block = 13; continue; }
                case 10:
                    o4 = ((api.java.util.AbstractList) self).get(i3);
                    o5 = ((api.java.util.List) arg1).get(i3);
                    i4 = ((api.java.lang.Object) o4).$equals(o5);
                    if (i4 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    i3 = i3 + 1;
                    block = 9; continue;
                case 13:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.AbstractCollection) self).size();
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i0) { block = 3; continue; }
                case 2:
                    i1 = i1 * 31;
                    o3 = ((api.java.util.AbstractList) self).get(i2);
                    i3 = ((api.java.lang.Object) o3).$hashCode();
                    i1 = i1 + i3;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return i1;
            }
        }
    }

    /** remove(Ljava/lang/Object;)Z */
    public static int remove(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
                    iA1 = ((api.java.util.AbstractList) self).indexOf(arg1);
                    i0 = -1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).remove(iA1);
                    iA1 = 1;
                    return iA1;
            }
        }
    }

    /** removeAll(Ljava/util/Collection;)Z */
    public static int removeAll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$removeAll(arg1);
        return iA1;
    }

    /** retainAll(Ljava/util/Collection;)Z */
    public static int retainAll(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).a();
        iA1 = ((api.java.util.AbstractCollection) self).$parent$retainAll(arg1);
        return iA1;
    }

    /** v()V */
    public static void v(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.AbstractProtobufList) self).e = i0;
        return;
    }
}
