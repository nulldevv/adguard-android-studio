package lowered.com.google.crypto.tink.shaded.protobuf;

/** com.google.crypto.tink.shaded.protobuf.J */
public final class J {
    /** Lcom/google/crypto/tink/shaded/protobuf/Q; */
    public static Object b;
    /** Lcom/google/crypto/tink/shaded/protobuf/Q; */
    public Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.J$a.$allocate();
        ((api.com.google.crypto.tink.shaded.protobuf.J$a) o0).$init();
        api.com.google.crypto.tink.shaded.protobuf.J.b = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.google.crypto.tink.shaded.protobuf.J.b();
        ((api.com.google.crypto.tink.shaded.protobuf.J) self).$init(o0);
        return;
    }

    /** <init>(Lcom/google/crypto/tink/shaded/protobuf/Q;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "messageInfoFactory";
        arg1 = api.com.google.crypto.tink.shaded.protobuf.A.b(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.com.google.crypto.tink.shaded.protobuf.Q.class);
        ((api.com.google.crypto.tink.shaded.protobuf.J) self).a = arg1;
        return;
    }

    /** b()Lcom/google/crypto/tink/shaded/protobuf/Q; */
    public static Object b() throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, i4 = 0;
        o0 = api.com.google.crypto.tink.shaded.protobuf.J$b.$allocate();
        o1 = api.com.google.crypto.tink.shaded.protobuf.x.c();
        o2 = api.com.google.crypto.tink.shaded.protobuf.J.c();
        i3 = 2;
        o3 = new api.com.google.crypto.tink.shaded.protobuf.Q[i3];
        i4 = 0;
        o4 = null;
        ((Object[]) o3)[i4] = o1;
        i1 = 1;
        ((Object[]) o3)[i1] = o2;
        ((api.com.google.crypto.tink.shaded.protobuf.J$b) o0).$init(o3);
        return o0;
    }

    /** c()Lcom/google/crypto/tink/shaded/protobuf/Q; */
    public static Object c() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = "com.google.crypto.tink.shaded.protobuf.DescriptorMessageInfoFactory";
                        o0 = api.java.lang.Class.forName(o0);
                        o1 = "getInstance";
                        i2 = 0;
                        o2 = null;
                        o0 = ((api.java.lang.Class) o0).getDeclaredMethod(o1, o2);
                        o0 = ((api.java.lang.reflect.Method) o0).invoke(o2, o2);
                        o0 = bridge.Runtime.cast(o0, api.com.google.crypto.tink.shaded.protobuf.Q.class);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return o0;
                case 2:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.J.b;
                    return o0;
            }
        }
    }

    /** d(Lcom/google/crypto/tink/shaded/protobuf/P;)Z */
    public static int d(Object arg1) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.com.google.crypto.tink.shaded.protobuf.P) arg1).c();
                    o0 = api.com.google.crypto.tink.shaded.protobuf.c0.PROTO2;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    block = 3; continue;
                case 2:
                    iA0 = 0;
                    arg1 = null;
                case 3:
                    return iA0;
            }
        }
    }

    /** e(Ljava/lang/Class;Lcom/google/crypto/tink/shaded/protobuf/P;)Lcom/google/crypto/tink/shaded/protobuf/h0; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.com.google.crypto.tink.shaded.protobuf.y.class;
                    i0 = ((api.java.lang.Class) o0).isAssignableFrom(arg1);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.J.d(arg2);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o3 = api.com.google.crypto.tink.shaded.protobuf.Z.b();
                    o4 = api.com.google.crypto.tink.shaded.protobuf.H.b();
                    o5 = api.com.google.crypto.tink.shaded.protobuf.j0.M();
                    o6 = api.com.google.crypto.tink.shaded.protobuf.s.b();
                    o7 = api.com.google.crypto.tink.shaded.protobuf.O.b();
                    o1 = arg1;
                    o2 = arg2;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.V.U(o1, o2, o3, o4, o5, o6, o7);
                    block = 4; continue;
                case 3:
                    o2 = api.com.google.crypto.tink.shaded.protobuf.Z.b();
                    o3 = api.com.google.crypto.tink.shaded.protobuf.H.b();
                    o4 = api.com.google.crypto.tink.shaded.protobuf.j0.M();
                    i5 = 0;
                    o5 = null;
                    o6 = api.com.google.crypto.tink.shaded.protobuf.O.b();
                    o0 = arg1;
                    o1 = arg2;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.V.U(o0, o1, o2, o3, o4, o5, o6);
                case 4:
                    return arg1;
                case 5:
                    i0 = api.com.google.crypto.tink.shaded.protobuf.J.d(arg2);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o3 = api.com.google.crypto.tink.shaded.protobuf.Z.a();
                    o4 = api.com.google.crypto.tink.shaded.protobuf.H.a();
                    o5 = api.com.google.crypto.tink.shaded.protobuf.j0.H();
                    o6 = api.com.google.crypto.tink.shaded.protobuf.s.a();
                    o7 = api.com.google.crypto.tink.shaded.protobuf.O.a();
                    o1 = arg1;
                    o2 = arg2;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.V.U(o1, o2, o3, o4, o5, o6, o7);
                    block = 8; continue;
                case 7:
                    o2 = api.com.google.crypto.tink.shaded.protobuf.Z.a();
                    o3 = api.com.google.crypto.tink.shaded.protobuf.H.a();
                    o4 = api.com.google.crypto.tink.shaded.protobuf.j0.I();
                    i5 = 0;
                    o5 = null;
                    o6 = api.com.google.crypto.tink.shaded.protobuf.O.a();
                    o0 = arg1;
                    o1 = arg2;
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.V.U(o0, o1, o2, o3, o4, o5, o6);
                case 8:
                    return arg1;
            }
        }
    }

    /** a(Ljava/lang/Class;)Lcom/google/crypto/tink/shaded/protobuf/h0; */
    public static Object a(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    api.com.google.crypto.tink.shaded.protobuf.j0.J(arg1);
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.J) self).a;
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.Q) o0).a(arg1);
                    i1 = ((api.com.google.crypto.tink.shaded.protobuf.P) o0).a();
                    if (i1 == 0) { block = 4; continue; }
                case 1:
                    o1 = api.com.google.crypto.tink.shaded.protobuf.y.class;
                    iA1 = ((api.java.lang.Class) o1).isAssignableFrom(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.j0.M();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.s.b();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.P) o0).b();
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.W.m(arg1, o1, o0);
                    return arg1;
                case 3:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.j0.H();
                    o1 = api.com.google.crypto.tink.shaded.protobuf.s.a();
                    o0 = ((api.com.google.crypto.tink.shaded.protobuf.P) o0).b();
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.W.m(arg1, o1, o0);
                    return arg1;
                case 4:
                    arg1 = api.com.google.crypto.tink.shaded.protobuf.J.e(arg1, o0);
                    return arg1;
            }
        }
    }
}
