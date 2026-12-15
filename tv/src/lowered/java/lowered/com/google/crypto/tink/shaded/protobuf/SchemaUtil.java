package lowered.com.google.crypto.tink.shaded.protobuf;

/** SchemaUtil.java (com.google.crypto.tink.shaded.protobuf.j0) */
public final class SchemaUtil {
    /** Ljava/lang/Class; */
    public static Object a;
    /** Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public static Object b;
    /** Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public static Object c;
    /** Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public static Object d;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.B();
        api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a = o0;
        i0 = 0;
        o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.C(i0);
        api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b = o0;
        i0 = 1;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.C(i0);
        api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c = o0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLiteSchema.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSetLiteSchema) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d = o0;
        return;
    }

    /** A(Ljava/lang/Object;ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/A$e;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o0;)Ljava/lang/Object; */
    public static Object A(Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    return arg5;
                case 2:
                    i0 = (arg3 instanceof api.java.util.RandomAccess ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 3:
                    i0 = ((api.java.util.List) arg3).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 11; continue; }
                case 5:
                    o3 = ((api.java.util.List) arg3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o3).intValue();
                    i5 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$e) arg4).a(i4);
                    if (i5 == 0) { block = 9; continue; }
                case 6:
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) arg3).set(i2, o3);
                case 8:
                    i2 = i2 + 1;
                    block = 10; continue;
                case 9:
                    arg5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(arg1, arg2, i4, arg5, arg6);
                case 10:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 11:
                    if (i2 == i0) { block = 17; continue; }
                case 12:
                    arg1 = ((api.java.util.List) arg3).subList(i2, i0);
                    ((api.java.util.List) arg1).clear();
                    block = 17; continue;
                case 13:
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$e) arg4).a(i0);
                    if (i1 != 0) { block = 14; continue; }
                case 16:
                    arg5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(arg1, arg2, i0, arg5, arg6);
                    ((api.java.util.Iterator) arg3).remove();
                    block = 14; continue;
                case 17:
                    return arg5;
            }
        }
    }

    /** B()Ljava/lang/Class; */
    public static Object B() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "com.google.crypto.tink.shaded.protobuf.GeneratedMessageV3";
                        o0 = api.java.lang.Class.forName(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** C(Z)Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public static Object C(int arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    try {
                        o1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.D();
                        if (o1 != null) { block = 3; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 2:
                    try {
                        return o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 3:
                    try {
                        o2 = api.java.lang.Boolean.TYPE;
                        o2 = new api.java.lang.Class[] {(api.java.lang.Class) o2};
                        o1 = ((api.java.lang.Class) o1).getConstructor(o2);
                        oA0 = api.java.lang.Boolean.valueOf(arg1);
                        oA0 = new api.java.lang.Object[] {(api.java.lang.Object) oA0};
                        oA0 = ((api.java.lang.reflect.Constructor) o1).newInstance(oA0);
                        oA0 = bridge.Runtime.cast(oA0, api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 5; continue;
                    }
                case 4:
                    return oA0;
                case 5:
                    return o0;
            }
        }
    }

    /** D()Ljava/lang/Class; */
    public static Object D() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "com.google.crypto.tink.shaded.protobuf.UnknownFieldSetSchema";
                        o0 = api.java.lang.Class.forName(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** E(Lcom/google/crypto/tink/shaded/protobuf/q;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void E(Object arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg1).c(arg3);
                    i0 = ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg3).m();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.ExtensionSchema) arg1).d(arg2);
                    ((api.com.google.crypto.tink.shaded.protobuf.FieldSet) arg1).u(arg3);
                case 2:
                    return;
            }
        }
    }

    /** F(Lcom/google/crypto/tink/shaded/protobuf/M;Ljava/lang/Object;Ljava/lang/Object;J)V */
    public static void F(Object arg1, Object arg2, Object arg3, long arg4) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg2, arg4);
        arg3 = api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.C(arg3, arg4);
        arg1 = ((api.com.google.crypto.tink.shaded.protobuf.MapFieldSchema) arg1).a(o0, arg3);
        api.com.google.crypto.tink.shaded.protobuf.UnsafeUtil.R(arg2, arg4, arg1);
        return;
    }

    /** G(Lcom/google/crypto/tink/shaded/protobuf/o0;Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void G(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).g(arg2);
        arg3 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).g(arg3);
        arg3 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).k(o0, arg3);
        ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg1).p(arg2, arg3);
        return;
    }

    /** H()Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public static Object H() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.b;
        return o0;
    }

    /** I()Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public static Object I() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.c;
        return o0;
    }

    /** J(Ljava/lang/Class;)V */
    public static void J(Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.GeneratedMessageLite.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 != 0) { block = 5; continue; }
                case 1:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.a;
                    if (o0 == null) { block = 5; continue; }
                case 2:
                    iA0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Message classes must extend GeneratedMessageV3 or GeneratedMessageLite";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 5:
                    return;
            }
        }
    }

    /** K(Ljava/lang/Object;Ljava/lang/Object;)Z */
    public static int K(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == arg2) { block = 5; continue; }
                case 1:
                    if (arg1 == null) { block = 4; continue; }
                case 2:
                    iA0 = ((api.java.lang.Object) arg1).$equals(arg2);
                    if (iA0 == 0) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    iA0 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA0 = 1;
                case 6:
                    return iA0;
            }
        }
    }

    /** L(Ljava/lang/Object;IILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o0;)Ljava/lang/Object; */
    public static Object L(Object arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    arg4 = ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg5).f(arg1);
                case 2:
                    l0 = (long) arg3;
                    ((api.com.google.crypto.tink.shaded.protobuf.UnknownFieldSchema) arg5).e(arg4, arg2, l0);
                    return arg4;
            }
        }
    }

    /** M()Lcom/google/crypto/tink/shaded/protobuf/o0; */
    public static Object M() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.d;
        return o0;
    }

    /** N(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void N(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).B(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** O(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void O(int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).O(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** P(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void P(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).M(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** Q(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void Q(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).L(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** R(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void R(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).A(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** S(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void S(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).x(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** T(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void T(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).a(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** U(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void U(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).p(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** V(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void V(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).q(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** W(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void W(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).K(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** X(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Lcom/google/crypto/tink/shaded/protobuf/h0;)V */
    public static void X(int arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).t(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** Y(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void Y(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).y(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** Z(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void Z(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).f(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** a(ILjava/util/List;Z)I */
    public static int a(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.List) arg2).size();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg3 = 1;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.d(arg1, arg3);
                    iA1 = iA1 * arg1;
                    return iA1;
            }
        }
    }

    /** a0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void a0(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).I(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** b(Ljava/util/List;)I */
    public static int b(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.List) arg1).size();
        return iA0;
    }

    /** b0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void b0(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).E(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** c(ILjava/util/List;)I */
    public static int c(int arg1, Object arg2) throws Throwable {
        Object o1 = null, oA0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    i0 = i0 * arg1;
                case 3:
                    arg1 = ((api.java.util.List) arg2).size();
                    if (i1 >= arg1) { block = 5; continue; }
                case 4:
                    oA0 = ((api.java.util.List) arg2).get(i1);
                    oA0 = bridge.Runtime.cast(oA0, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.h(oA0);
                    i0 = i0 + arg1;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return i0;
            }
        }
    }

    /** c0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;)V */
    public static void c0(int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).l(arg1, arg2);
                case 3:
                    return;
            }
        }
    }

    /** d(ILjava/util/List;Z)I */
    public static int d(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.e(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    i0 = i0 * arg1;
                    iA1 = iA1 + i0;
                    return iA1;
            }
        }
    }

    /** d0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void d0(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).D(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** e(Ljava/util/List;)I */
    public static int e(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg1).j(i1);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.l(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i2 = i1;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.l(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** e0(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/v0;Z)V */
    public static void e0(int arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 == null) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.List) arg2).isEmpty();
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    ((api.com.google.crypto.tink.shaded.protobuf.Writer) arg3).h(arg1, arg2, arg4);
                case 3:
                    return;
            }
        }
    }

    /** f(ILjava/util/List;Z)I */
    public static int f(int arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.List) arg2).size();
                    i0 = 0;
                    o0 = null;
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA1 = iA1 * 4;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.m(arg1, i0);
                    iA1 = iA1 * arg1;
                    return iA1;
            }
        }
    }

    /** g(Ljava/util/List;)I */
    public static int g(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.List) arg1).size();
        iA0 = iA0 * 4;
        return iA0;
    }

    /** h(ILjava/util/List;Z)I */
    public static int h(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int iA1 = 0;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = ((api.java.util.List) arg2).size();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    iA1 = iA1 * 8;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    l0 = 0L;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.o(arg1, l0);
                    iA1 = iA1 * arg1;
                    return iA1;
            }
        }
    }

    /** i(Ljava/util/List;)I */
    public static int i(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.java.util.List) arg1).size();
        iA0 = iA0 * 8;
        return iA0;
    }

    /** j(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int j(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = i1;
                case 3:
                    if (i1 >= i0) { block = 5; continue; }
                case 4:
                    o3 = ((api.java.util.List) arg2).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.s(arg1, o3, arg3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 3; continue;
                case 5:
                    return i2;
            }
        }
    }

    /** k(ILjava/util/List;Z)I */
    public static int k(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.l(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    i0 = i0 * arg1;
                    iA1 = iA1 + i0;
                    return iA1;
            }
        }
    }

    /** l(Ljava/util/List;)I */
    public static int l(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg1).j(i1);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.w(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i2 = i1;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.w(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** m(ILjava/util/List;Z)I */
    public static int m(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.n(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(i0);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    iA1 = ((api.java.util.List) arg2).size();
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = iA1 * arg1;
                    i0 = i0 + iA1;
                    return i0;
            }
        }
    }

    /** n(Ljava/util/List;)I */
    public static int n(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg1).j(i1);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.y(l3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i2 = i1;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    l3 = ((api.java.lang.Long) o3).longValue();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.y(l3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** o(ILjava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int o(int arg1, Object arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite.class);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.A(arg1, arg2);
                    return arg1;
                case 2:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.F(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** p(ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/h0;)I */
    public static int p(int arg1, Object arg2, Object arg3) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    arg1 = arg1 * i0;
                case 3:
                    if (i1 >= i0) { block = 9; continue; }
                case 4:
                    o2 = ((api.java.util.List) arg2).get(i1);
                    i3 = (o2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 5:
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.LazyFieldLite.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.B(o2);
                case 6:
                    arg1 = arg1 + i2;
                    block = 8; continue;
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.MessageLite.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.H(o2, arg3);
                    block = 6; continue;
                case 8:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 9:
                    return arg1;
            }
        }
    }

    /** q(ILjava/util/List;Z)I */
    public static int q(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.r(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    i0 = i0 * arg1;
                    iA1 = iA1 + i0;
                    return iA1;
            }
        }
    }

    /** r(Ljava/util/List;)I */
    public static int r(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg1).j(i1);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.O(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i2 = i1;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.O(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** s(ILjava/util/List;Z)I */
    public static int s(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.t(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    i0 = i0 * arg1;
                    iA1 = iA1 + i0;
                    return iA1;
            }
        }
    }

    /** t(Ljava/util/List;)I */
    public static int t(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg1).j(i1);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Q(l3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i2 = i1;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    l3 = ((api.java.lang.Long) o3).longValue();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.Q(l3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** u(ILjava/util/List;)I */
    public static int u(int arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    arg1 = arg1 * i0;
                    i2 = (arg2 instanceof api.com.google.crypto.tink.shaded.protobuf.LazyStringList ? 1 : 0);
                    if (i2 == 0) { block = 10; continue; }
                case 3:
                    arg2 = bridge.Runtime.cast(arg2, api.com.google.crypto.tink.shaded.protobuf.LazyStringList.class);
                case 4:
                    if (i1 >= i0) { block = 16; continue; }
                case 5:
                    o2 = ((api.com.google.crypto.tink.shaded.protobuf.LazyStringList) arg2).D0(i1);
                    i3 = (o2 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.h(o2);
                case 7:
                    arg1 = arg1 + i2;
                    block = 9; continue;
                case 8:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.S(o2);
                    block = 7; continue;
                case 9:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 10:
                    if (i1 >= i0) { block = 16; continue; }
                case 11:
                    o2 = ((api.java.util.List) arg2).get(i1);
                    i3 = (o2 instanceof api.com.google.crypto.tink.shaded.protobuf.ByteString ? 1 : 0);
                    if (i3 == 0) { block = 14; continue; }
                case 12:
                    o2 = bridge.Runtime.cast(o2, api.com.google.crypto.tink.shaded.protobuf.ByteString.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.h(o2);
                case 13:
                    arg1 = arg1 + i2;
                    block = 15; continue;
                case 14:
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    i2 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.S(o2);
                    block = 13; continue;
                case 15:
                    i1 = i1 + 1;
                    block = 10; continue;
                case 16:
                    return arg1;
            }
        }
    }

    /** v(ILjava/util/List;Z)I */
    public static int v(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.w(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    i0 = i0 * arg1;
                    iA1 = iA1 + i0;
                    return iA1;
            }
        }
    }

    /** w(Ljava/util/List;)I */
    public static int w(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.IntArrayList ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.IntArrayList.class);
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    i3 = ((api.com.google.crypto.tink.shaded.protobuf.IntArrayList) arg1).j(i1);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i2 = i1;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.V(i3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** x(ILjava/util/List;Z)I */
    public static int x(int arg1, Object arg2, int arg3) throws Throwable {
        Object oA0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg2).size();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = 0;
                    oA0 = null;
                    return arg1;
                case 2:
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.y(arg2);
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    iA1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.C(iA1);
                    arg1 = arg1 + iA1;
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.T(arg1);
                    i0 = i0 * arg1;
                    iA1 = iA1 + i0;
                    return iA1;
            }
        }
    }

    /** y(Ljava/util/List;)I */
    public static int y(Object arg1) throws Throwable {
        Object o1 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        long l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i2 = (arg1 instanceof api.com.google.crypto.tink.shaded.protobuf.LongArrayList ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.LongArrayList.class);
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 9; continue; }
                case 5:
                    l3 = ((api.com.google.crypto.tink.shaded.protobuf.LongArrayList) arg1).j(i1);
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.X(l3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 4; continue;
                case 6:
                    i2 = i1;
                case 7:
                    if (i1 >= i0) { block = 9; continue; }
                case 8:
                    o3 = ((api.java.util.List) arg1).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Long.class);
                    l3 = ((api.java.lang.Long) o3).longValue();
                    i3 = api.com.google.crypto.tink.shaded.protobuf.CodedOutputStream.X(l3);
                    i2 = i2 + i3;
                    i1 = i1 + 1;
                    block = 7; continue;
                case 9:
                    return i2;
            }
        }
    }

    /** z(Ljava/lang/Object;ILjava/util/List;Lcom/google/crypto/tink/shaded/protobuf/A$d;Ljava/lang/Object;Lcom/google/crypto/tink/shaded/protobuf/o0;)Ljava/lang/Object; */
    public static Object z(Object arg1, int arg2, Object arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg4 != null) { block = 2; continue; }
                case 1:
                    return arg5;
                case 2:
                    i0 = (arg3 instanceof api.java.util.RandomAccess ? 1 : 0);
                    if (i0 == 0) { block = 13; continue; }
                case 3:
                    i0 = ((api.java.util.List) arg3).size();
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 4:
                    if (i1 >= i0) { block = 11; continue; }
                case 5:
                    o3 = ((api.java.util.List) arg3).get(i1);
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i4 = ((api.java.lang.Integer) o3).intValue();
                    o5 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$d) arg4).a(i4);
                    if (o5 == null) { block = 9; continue; }
                case 6:
                    if (i1 == i2) { block = 8; continue; }
                case 7:
                    ((api.java.util.List) arg3).set(i2, o3);
                case 8:
                    i2 = i2 + 1;
                    block = 10; continue;
                case 9:
                    arg5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(arg1, arg2, i4, arg5, arg6);
                case 10:
                    i1 = i1 + 1;
                    block = 4; continue;
                case 11:
                    if (i2 == i0) { block = 17; continue; }
                case 12:
                    arg1 = ((api.java.util.List) arg3).subList(i2, i0);
                    ((api.java.util.List) arg1).clear();
                    block = 17; continue;
                case 13:
                    arg3 = ((api.java.util.List) arg3).iterator();
                case 14:
                    i0 = ((api.java.util.Iterator) arg3).hasNext();
                    if (i0 == 0) { block = 17; continue; }
                case 15:
                    o0 = ((api.java.util.Iterator) arg3).next();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Integer.class);
                    i0 = ((api.java.lang.Integer) o0).intValue();
                    o1 = ((api.com.google.crypto.tink.shaded.protobuf.Internal$d) arg4).a(i0);
                    if (o1 != null) { block = 14; continue; }
                case 16:
                    arg5 = api.com.google.crypto.tink.shaded.protobuf.SchemaUtil.L(arg1, arg2, i0, arg5, arg6);
                    ((api.java.util.Iterator) arg3).remove();
                    block = 14; continue;
                case 17:
                    return arg5;
            }
        }
    }
}
