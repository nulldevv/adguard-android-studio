package lowered.com.google.crypto.tink.shaded.protobuf;

/** ListFieldSchema.java (com.google.crypto.tink.shaded.protobuf.H$b) */
public final class ListFieldSchema$b {
    /** Ljava/lang/Class; */
    public static Object c;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.util.Collections.emptyList();
        o0 = api.java.util.Collections.unmodifiableList(o0);
        o0 = ((api.java.lang.Object) o0).$getClass();
        api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b.c = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema) self).$init(o0);
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/H$a;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b) self).$init();
        return;
    }

    /** f(Ljava/lang/Object;J)Ljava/util/List; */
    public static Object f(Object arg1, long arg2) throws Throwable {
        arg1 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
        arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
        return arg1;
    }

    /** g(Ljava/lang/Object;JI)Ljava/util/List; */
    public static Object g(Object arg1, long arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b.f(arg1, arg2);
                    i1 = ((api.java.util.List) o0).isEmpty();
                    if (i1 == 0) { block = 8; continue; }
                case 1:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyStringList ? 1 : 0);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.$allocate();
                    ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) o0).$init(arg3);
                    block = 7; continue;
                case 3:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 4:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.Internal$i ? 1 : 0);
                    if (i1 == 0) { block = 6; continue; }
                case 5:
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Internal$i.class);
                    oA3 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).B(arg3);
                    o0 = oA3;
                    block = 7; continue;
                case 6:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init(arg3);
                case 7:
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, arg2, o0);
                    block = 17; continue;
                case 8:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b.c;
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o2);
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    i2 = i2 + arg3;
                    ((api.java.util.ArrayList) o1).$init(i2);
                    ((api.java.util.ArrayList) o1).addAll(o0);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, arg2, o1);
                case 10:
                    o0 = o1;
                    block = 17; continue;
                case 11:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.UnmodifiableLazyStringList ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList.$allocate();
                    i2 = ((api.java.util.List) o0).size();
                    i2 = i2 + arg3;
                    ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) o1).$init(i2);
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.UnmodifiableLazyStringList.class);
                    ((api.com.google.crypto.tink.shaded.protobuf.LazyStringArrayList) o1).addAll(o0);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, arg2, o1);
                    block = 10; continue;
                case 13:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 14:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.Internal$i ? 1 : 0);
                    if (i1 == 0) { block = 17; continue; }
                case 15:
                    o1 = o0;
                    o1 = bridge.Runtime.cast(o1, api.com.google.crypto.tink.shaded.protobuf.Internal$i.class);
                    i2 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o1).H0();
                    if (i2 != 0) { block = 17; continue; }
                case 16:
                    i0 = ((api.java.util.List) o0).size();
                    i0 = i0 + arg3;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o1).B(i0);
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, arg2, o0);
                case 17:
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/Object;J)V */
    public static void c(Object self, Object arg1, long arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg1, arg2);
                    o0 = bridge.Runtime.cast(o0, api.java.util.List.class);
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyStringList ? 1 : 0);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.LazyStringList.class);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringList) o0).m();
                    block = 10; continue;
                case 2:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b.c;
                    o2 = ((api.java.lang.Object) o0).$getClass();
                    i1 = ((api.java.lang.Class) o1).isAssignableFrom(o2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.PrimitiveNonBoxingCollection ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 5:
                    i1 = (o0 instanceof api.com.google.crypto.tink.shaded.protobuf.Internal$i ? 1 : 0);
                    if (i1 == 0) { block = 9; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Internal$i.class);
                    iA1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).H0();
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    ((api.com.google.crypto.tink.shaded.protobuf.Internal$i) o0).u();
                case 8:
                    return;
                case 9:
                    o0 = api.java.util.Collections.unmodifiableList(o0);
                case 10:
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, arg2, o0);
                    return;
            }
        }
    }

    /** d(Ljava/lang/Object;Ljava/lang/Object;J)V */
    public static void d(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg2 = api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b.f(arg2, arg3);
                    i0 = ((api.java.util.List) arg2).size();
                    o0 = api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b.g(arg1, arg3, i0);
                    i1 = ((api.java.util.List) o0).size();
                    i2 = ((api.java.util.List) arg2).size();
                    if (i1 <= 0) { block = 3; continue; }
                case 1:
                    if (i2 <= 0) { block = 3; continue; }
                case 2:
                    ((api.java.util.List) o0).addAll(arg2);
                case 3:
                    if (i1 <= 0) { block = 5; continue; }
                case 4:
                    arg2 = o0;
                case 5:
                    api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg1, arg3, arg2);
                    return;
            }
        }
    }

    /** e(Ljava/lang/Object;J)Ljava/util/List; */
    public static Object e(Object self, Object arg1, long arg2) throws Throwable {
        int i0 = 0;
        i0 = 10;
        arg1 = api.com.google.crypto.tink.shaded.protobuf.ListFieldSchema$b.g(arg1, arg2, i0);
        return arg1;
    }
}
