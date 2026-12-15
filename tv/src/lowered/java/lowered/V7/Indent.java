package lowered.V7;

/** Indent.kt (V7.q) */
public final class Indent {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.V7.Appendable) self).$init();
        return;
    }

    /** c(Ljava/lang/String;)Lkotlin/jvm/functions/Function1; */
    public static Object c(Object indent) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) indent).length();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    indent = api.V7.Indent$a.e;
                    block = 3; continue;
                case 2:
                    o0 = api.V7.Indent$b.$allocate();
                    ((api.V7.Indent$b) o0).$init(indent);
                    indent = o0;
                case 3:
                    return indent;
            }
        }
    }

    /** d(Ljava/lang/String;)I */
    public static int d(Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = -1;
                    if (i1 >= i0) { block = 5; continue; }
                case 2:
                    i3 = ((api.java.lang.CharSequence) arg1).charAt(i1);
                    i3 = api.V7.a.c(i3);
                    i3 = i3 ^ 1;
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = i2;
                case 6:
                    if (i1 != i2) { block = 8; continue; }
                case 7:
                    i1 = ((api.java.lang.String) arg1).length();
                case 8:
                    return i1;
            }
        }
    }

    /** e(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object e(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "indent";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        arg1 = api.V7.Strings$y.j0(arg1);
        o0 = api.V7.Indent$c.$allocate();
        ((api.V7.Indent$c) o0).$init(arg2);
        o1 = api.U7.k.y(arg1, o0);
        i8 = 62;
        i9 = 0;
        o9 = null;
        o2 = "\n";
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        i7 = 0;
        o7 = null;
        arg1 = api.U7.k.w(o1, o2, o3, o4, i5, o6, o7, i8, o9);
        return arg1;
    }

    /** f(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String; */
    public static Object f(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "newIndent";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = api.V7.Strings$y.k0(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) o0).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o4 = o3;
                    o4 = bridge.Runtime.cast(o4, api.java.lang.String.class);
                    i4 = api.V7.o.y(o4);
                    i4 = i4 ^ 1;
                    if (i4 == 0) { block = 1; continue; }
                case 3:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 4:
                    o2 = api.java.util.ArrayList.$allocate();
                    i3 = 10;
                    i3 = api.n6.q.x(o1, i3);
                    ((api.java.util.ArrayList) o2).$init(i3);
                    o1 = ((api.java.lang.Iterable) o1).iterator();
                case 5:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 7; continue; }
                case 6:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.String.class);
                    i3 = api.V7.Indent.d(o3);
                    o3 = api.java.lang.Integer.valueOf(i3);
                    ((api.java.util.Collection) o2).add(o3);
                    block = 5; continue;
                case 7:
                    o1 = api.n6.q.C0(o2);
                    o1 = bridge.Runtime.cast(o1, api.java.lang.Integer.class);
                    i2 = 0;
                    o2 = null;
                    if (o1 == null) { block = 9; continue; }
                case 8:
                    i1 = ((api.java.lang.Integer) o1).intValue();
                    block = 10; continue;
                case 9:
                    i1 = i2;
                case 10:
                    iA0 = ((api.java.lang.String) arg1).length();
                    i3 = ((api.java.lang.String) arg2).length();
                    i4 = ((api.java.util.List) o0).size();
                    i3 = i3 * i4;
                    iA0 = iA0 + i3;
                    arg2 = api.V7.Indent.c(arg2);
                    i3 = api.n6.q.o(o0);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    o0 = ((api.java.lang.Iterable) o0).iterator();
                case 11:
                    i5 = ((api.java.util.Iterator) o0).hasNext();
                    if (i5 == 0) { block = 25; continue; }
                case 12:
                    o5 = ((api.java.util.Iterator) o0).next();
                    i6 = i2 + 1;
                    if (i2 >= 0) { block = 14; continue; }
                case 13:
                    api.n6.q.w();
                case 14:
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    if (i2 == 0) { block = 16; continue; }
                case 15:
                    if (i2 != i3) { block = 18; continue; }
                case 16:
                    i2 = api.V7.o.y(o5);
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    i5 = 0;
                    o5 = null;
                    block = 22; continue;
                case 18:
                    o2 = api.V7.A.h1(o5, i1);
                    if (o2 == null) { block = 22; continue; }
                case 19:
                    o2 = ((api.kotlin.jvm.functions.Function1) arg2).invoke(o2);
                    o2 = bridge.Runtime.cast(o2, api.java.lang.String.class);
                    if (o2 != null) { block = 21; continue; }
                case 20:
                    block = 22; continue;
                case 21:
                    o5 = o2;
                case 22:
                    if (o5 == null) { block = 24; continue; }
                case 23:
                    ((api.java.util.Collection) o4).add(o5);
                case 24:
                    i2 = i6;
                    block = 11; continue;
                case 25:
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init(iA0);
                    i12 = 124;
                    i13 = 0;
                    o13 = null;
                    o6 = "\n";
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    i10 = 0;
                    o10 = null;
                    i11 = 0;
                    o11 = null;
                    arg1 = api.n6.q.t0(o4, o5, o6, o7, o8, i9, o10, o11, i12, o13);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.StringBuilder.class);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                    arg2 = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/lang/String; */
    public static Object g(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "";
        arg1 = api.V7.Indent.f(arg1, o0);
        return arg1;
    }
}
