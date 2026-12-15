package lowered.k8;

/** GeneratedMessageLite.java (k8.i) */
public final class GeneratedMessageLite {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.k8.AbstractMessageLite) self).$init();
        return;
    }

    /** <init>(Lk8/i$b;)V */
    public static void initialize$2(Object self, Object arg1) throws Throwable {
        ((api.k8.AbstractMessageLite) self).$init();
        return;
    }

    /** i(Lk8/h;Lk8/q;Lk8/e;Lk8/f;Lk8/g;I)Z */
    public static int i(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        int iA0 = 0;
        iA0 = api.k8.GeneratedMessageLite.p(arg1, arg2, arg3, arg4, arg5, arg6);
        return iA0;
    }

    /** j(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method; */
    public static Object j(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, i3 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.Class) arg1).getMethod(arg2, arg3);
                    } catch (caught.api.java.lang.NoSuchMethodException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg3 = caughtError;
                    o0 = api.java.lang.RuntimeException.$allocate();
                    arg1 = ((api.java.lang.Class) arg1).getName();
                    arg2 = api.java.lang.String.valueOf(arg2);
                    o1 = api.java.lang.StringBuilder.$allocate();
                    i2 = ((api.java.lang.String) arg1).length();
                    i2 = i2 + 45;
                    i3 = ((api.java.lang.String) arg2).length();
                    i2 = i2 + i3;
                    ((api.java.lang.StringBuilder) o1).$init(i2);
                    o2 = "Generated message class \"";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = "\" missing method \"";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    ((api.java.lang.StringBuilder) o1).append(arg2);
                    arg1 = "\".";
                    ((api.java.lang.StringBuilder) o1).append(arg1);
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.lang.RuntimeException) o0).$init(arg1, arg3);
                    throw (Throwable) o0;
            }
        }
    }

    /** k(Ljava/lang/reflect/Method;Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object k(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        arg1 = ((api.java.lang.reflect.Method) arg1).invoke(arg2, arg3);
                    } catch (caught.api.java.lang.IllegalAccessException error) {
                        caughtError = error;
                        block = 7; continue;
                    } catch (caught.api.java.lang.reflect.InvocationTargetException error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    return arg1;
                case 2:
                    arg1 = caughtError;
                    arg1 = ((api.java.lang.reflect.InvocationTargetException) arg1).getCause();
                    iA1 = (arg1 instanceof api.java.lang.RuntimeException ? 1 : 0);
                    if (iA1 != 0) { block = 6; continue; }
                case 3:
                    iA1 = (arg1 instanceof api.java.lang.Error ? 1 : 0);
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Error.class);
                    throw (Throwable) arg1;
                case 5:
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Unexpected exception thrown by generated accessor method.";
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
                case 6:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.RuntimeException.class);
                    throw (Throwable) arg1;
                case 7:
                    arg1 = caughtError;
                    arg2 = api.java.lang.RuntimeException.$allocate();
                    arg3 = "Couldn\'t use Java reflection to implement protocol message reflection.";
                    ((api.java.lang.RuntimeException) arg2).$init(arg3, arg1);
                    throw (Throwable) arg2;
            }
        }
    }

    /** m(Lk8/q;Lk8/q;Lk8/j$b;ILk8/z$b;ZLjava/lang/Class;)Lk8/i$f; */
    public static Object m(Object arg1, Object arg2, Object arg3, int arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o10 = null;
        int i9 = 0, i11 = 0, i12 = 0;
        o2 = api.java.util.Collections.emptyList();
        o6 = api.k8.GeneratedMessageLite$f.$allocate();
        o4 = api.k8.GeneratedMessageLite$e.$allocate();
        i11 = 1;
        o7 = o4;
        o8 = arg3;
        i9 = arg4;
        o10 = arg5;
        i12 = arg6;
        ((api.k8.GeneratedMessageLite$e) o7).$init(o8, i9, o10, i11, i12);
        o0 = o6;
        o1 = arg1;
        o3 = arg2;
        o5 = arg7;
        ((api.k8.GeneratedMessageLite$f) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** n(Lk8/q;Ljava/lang/Object;Lk8/q;Lk8/j$b;ILk8/z$b;Ljava/lang/Class;)Lk8/i$f; */
    public static Object n(Object arg1, Object arg2, Object arg3, Object arg4, int arg5, Object arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i2 = 0, i4 = 0, i5 = 0;
        o6 = api.k8.GeneratedMessageLite$f.$allocate();
        o7 = api.k8.GeneratedMessageLite$e.$allocate();
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        o0 = o7;
        o1 = arg4;
        i2 = arg5;
        o3 = arg6;
        ((api.k8.GeneratedMessageLite$e) o0).$init(o1, i2, o3, i4, i5);
        o0 = o6;
        o1 = arg1;
        o2 = arg2;
        o3 = arg3;
        o4 = o7;
        o5 = arg7;
        ((api.k8.GeneratedMessageLite$f) o0).$init(o1, o2, o3, o4, o5);
        return o6;
    }

    /** p(Lk8/h;Lk8/q;Lk8/e;Lk8/f;Lk8/g;I)Z */
    public static int p(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, int arg6) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, oA5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0, iA2 = 0, iA3 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.k8.WireFormat.b(arg6);
                    i1 = api.k8.WireFormat.a(arg6);
                    arg2 = ((api.k8.ExtensionRegistryLite) arg5).b(arg2, i1);
                    i1 = 1;
                    i2 = 0;
                    o2 = null;
                    if (arg2 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    i3 = i2;
                    block = 8; continue;
                case 2:
                    o3 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    o3 = ((api.k8.GeneratedMessageLite$e) o3).a();
                    i3 = api.k8.FieldSet.l(o3, i2);
                    if (i0 != i3) { block = 4; continue; }
                case 3:
                    i0 = i2;
                    i3 = i0;
                    block = 8; continue;
                case 4:
                    o3 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    i4 = ((api.k8.GeneratedMessageLite$e) o3).k;
                    if (i4 == 0) { block = 1; continue; }
                case 5:
                    o3 = ((api.k8.GeneratedMessageLite$e) o3).j;
                    i3 = ((api.k8.WireFormat$b) o3).isPackable();
                    if (i3 == 0) { block = 1; continue; }
                case 6:
                    o3 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    o3 = ((api.k8.GeneratedMessageLite$e) o3).a();
                    i3 = api.k8.FieldSet.l(o3, i1);
                    if (i0 != i3) { block = 1; continue; }
                case 7:
                    i3 = i1;
                    i0 = i2;
                case 8:
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    iA0 = ((api.k8.CodedInputStream) arg3).P(arg6, arg4);
                    return iA0;
                case 10:
                    if (i3 == 0) { block = 19; continue; }
                case 11:
                    iA3 = ((api.k8.CodedInputStream) arg3).A();
                    iA3 = ((api.k8.CodedInputStream) arg3).j(iA3);
                    arg5 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg5 = ((api.k8.GeneratedMessageLite$e) arg5).a();
                    oA5 = api.k8.WireFormat$b.ENUM;
                    if (arg5 != oA5) { block = 16; continue; }
                case 12:
                    iA4 = ((api.k8.CodedInputStream) arg3).e();
                    if (iA4 <= 0) { block = 18; continue; }
                case 13:
                    iA4 = ((api.k8.CodedInputStream) arg3).n();
                    oA5 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    oA5 = ((api.k8.GeneratedMessageLite$e) oA5).d();
                    arg5 = ((api.k8.Internal$b) oA5).a(iA4);
                    if (arg5 != null) { block = 15; continue; }
                case 14:
                    return i1;
                case 15:
                    oA5 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg5 = ((api.k8.GeneratedMessageLite$f) arg2).f(arg5);
                    ((api.k8.FieldSet) arg1).a(oA5, arg5);
                    block = 12; continue;
                case 16:
                    iA4 = ((api.k8.CodedInputStream) arg3).e();
                    if (iA4 <= 0) { block = 18; continue; }
                case 17:
                    arg5 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg5 = ((api.k8.GeneratedMessageLite$e) arg5).a();
                    arg5 = api.k8.FieldSet.u(arg3, arg5, i2);
                    oA5 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    ((api.k8.FieldSet) arg1).a(oA5, arg5);
                    block = 16; continue;
                case 18:
                    ((api.k8.CodedInputStream) arg3).i(iA3);
                    block = 38; continue;
                case 19:
                    o0 = api.k8.GeneratedMessageLite$a.a;
                    o3 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    o3 = ((api.k8.GeneratedMessageLite$e) o3).b();
                    i3 = ((api.java.lang.Enum) o3).ordinal();
                    i0 = ((int[]) o0)[i3];
                    if (i0 == i1) { block = 25; continue; }
                case 20:
                    iA4 = 2;
                    if (i0 == iA4) { block = 22; continue; }
                case 21:
                    arg4 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg4 = ((api.k8.GeneratedMessageLite$e) arg4).a();
                    arg3 = api.k8.FieldSet.u(arg3, arg4, i2);
                    block = 35; continue;
                case 22:
                    iA2 = ((api.k8.CodedInputStream) arg3).n();
                    arg5 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg5 = ((api.k8.GeneratedMessageLite$e) arg5).d();
                    arg5 = ((api.k8.Internal$b) arg5).a(iA2);
                    if (arg5 != null) { block = 24; continue; }
                case 23:
                    ((api.k8.CodedOutputStream) arg4).o0(arg6);
                    ((api.k8.CodedOutputStream) arg4).y0(iA2);
                    return i1;
                case 24:
                    arg3 = arg5;
                    block = 35; continue;
                case 25:
                    arg4 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    iA3 = ((api.k8.GeneratedMessageLite$e) arg4).isRepeated();
                    if (iA3 != 0) { block = 28; continue; }
                case 26:
                    arg4 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg4 = ((api.k8.FieldSet) arg1).h(arg4);
                    arg4 = bridge.Runtime.cast(arg4, api.k8.MessageLite.class);
                    if (arg4 == null) { block = 28; continue; }
                case 27:
                    arg4 = ((api.k8.MessageLite) arg4).b();
                    block = 29; continue;
                case 28:
                    iA3 = 0;
                    arg4 = null;
                case 29:
                    if (arg4 != null) { block = 31; continue; }
                case 30:
                    arg4 = ((api.k8.GeneratedMessageLite$f) arg2).c();
                    arg4 = ((api.k8.MessageLite) arg4).d();
                case 31:
                    oA5 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    oA5 = ((api.k8.GeneratedMessageLite$e) oA5).a();
                    o0 = api.k8.WireFormat$b.GROUP;
                    if (oA5 != o0) { block = 33; continue; }
                case 32:
                    arg6 = ((api.k8.GeneratedMessageLite$f) arg2).d();
                    ((api.k8.CodedInputStream) arg3).r(arg6, arg4, arg5);
                    block = 34; continue;
                case 33:
                    ((api.k8.CodedInputStream) arg3).v(arg4, arg5);
                case 34:
                    arg3 = ((api.k8.MessageLite$a) arg4).build();
                case 35:
                    arg4 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    iA3 = ((api.k8.GeneratedMessageLite$e) arg4).isRepeated();
                    if (iA3 == 0) { block = 37; continue; }
                case 36:
                    arg4 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg2 = ((api.k8.GeneratedMessageLite$f) arg2).f(arg3);
                    ((api.k8.FieldSet) arg1).a(arg4, arg2);
                    block = 38; continue;
                case 37:
                    arg4 = ((api.k8.GeneratedMessageLite$f) arg2).d;
                    arg2 = ((api.k8.GeneratedMessageLite$f) arg2).f(arg3);
                    ((api.k8.FieldSet) arg1).v(arg4, arg2);
                case 38:
                    return i1;
            }
        }
    }

    /** e()Lk8/s; */
    public static Object e(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.UnsupportedOperationException.$allocate();
        o1 = "This is supposed to be overridden by subclasses.";
        ((api.java.lang.UnsupportedOperationException) o0).$init(o1);
        throw (Throwable) o0;
    }

    /** l()V */
    public static void l(Object self) throws Throwable {
        return;
    }

    /** o(Lk8/e;Lk8/f;Lk8/g;I)Z */
    public static int o(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.k8.CodedInputStream) arg1).P(arg4, arg2);
        return iA1;
    }
}
