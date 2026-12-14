package lowered.C3;

/** C3.g */
public final class g {
    /** LC3/g; */
    public static Object a;
    /** Ljava/lang/Object; */
    public static Object b;
    /** Ljava/util/HashMap; */
    public static Object c;
    /** Lkotlin/jvm/functions/Function1; */
    public static volatile Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public static volatile Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.C3.g.$allocate();
        ((api.C3.g) o0).$init();
        api.C3.g.a = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.C3.g.b = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.C3.g.c = o0;
        o0 = api.C3.g$b.e;
        api.C3.g.d = o0;
        o0 = api.C3.g$c.e;
        api.C3.g.e = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "what";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "failure";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                case 1:
                    try {
                        arg1 = ((api.C3.g) self).c(arg1, arg2, arg3);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = ((api.C3.g) self).e(arg1, arg2, arg3);
                case 4:
                    return arg1;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/util/List; */
    public static Object b(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.C3.g) self).j(arg1);
                    i1 = 900;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    arg1 = api.f7.q.e(arg1);
                    return arg1;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                case 3:
                    i6 = ((api.java.lang.String) arg1).length();
                    o7 = "substring(...)";
                    if (i3 >= i6) { block = 12; continue; }
                case 4:
                    i6 = ((api.java.lang.String) arg1).charAt(i3);
                    i6 = api.java.lang.Character.isHighSurrogate(i6);
                    if (i6 == 0) { block = 8; continue; }
                case 5:
                    i6 = i3 + 1;
                    i8 = ((api.java.lang.String) arg1).length();
                    if (i6 >= i8) { block = 8; continue; }
                case 6:
                    i6 = ((api.java.lang.String) arg1).charAt(i6);
                    i6 = api.java.lang.Character.isLowSurrogate(i6);
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    i6 = 2;
                    block = 9; continue;
                case 8:
                    i6 = 1;
                case 9:
                    i6 = i6 + i3;
                    o8 = ((api.java.lang.String) arg1).substring(i3, i6);
                    api.kotlin.jvm.internal.p.f(o8, o7);
                    i8 = ((api.C3.g) self).j(o8);
                    i9 = i5 + i8;
                    if (i9 <= i1) { block = 11; continue; }
                case 10:
                    o4 = ((api.java.lang.String) arg1).substring(i4, i3);
                    api.kotlin.jvm.internal.p.f(o4, o7);
                    ((api.java.util.Collection) o0).add(o4);
                    i5 = i2;
                    i4 = i3;
                case 11:
                    i5 = i5 + i8;
                    i3 = i6;
                    block = 3; continue;
                case 12:
                    arg1 = ((api.java.lang.String) arg1).substring(i4);
                    api.kotlin.jvm.internal.p.f(arg1, o7);
                    ((api.java.util.Collection) o0).add(arg1);
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.C3.g.a;
                    arg1 = ((api.C3.g) o1).e(arg1, arg2, arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    arg1 = new api.java.lang.Throwable[] {(api.java.lang.Throwable) arg3};
                    arg1 = api.f7.q.s(arg1);
                    arg2 = ((api.java.lang.Throwable) arg3).getCause();
                case 1:
                    if (arg2 == null) { block = 11; continue; }
                case 2:
                    i1 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Throwable.class);
                    if (o2 != arg2) { block = 6; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    i1 = ((api.java.util.List) arg1).size();
                    i2 = 8;
                    if (i1 > i2) { block = 11; continue; }
                case 10:
                    o1 = "\nCaused by: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.C3.g.a;
                    o1 = ((api.C3.g) o1).i(arg2);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.util.Collection) arg1).add(arg2);
                    arg2 = ((api.java.lang.Throwable) arg2).getCause();
                    block = 1; continue;
                case 11:
                    if (arg2 == null) { block = 13; continue; }
                case 12:
                    arg1 = "\nCaused by: (the cause chain is cut here)";
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                case 13:
                    arg1 = api.C3.h.a(arg3);
                    iA2 = 24;
                    arg1 = api.f7.q.U0(arg1, iA2);
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 14:
                    iA2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    arg2 = ((api.java.util.Iterator) arg1).next();
                    arg2 = bridge.Runtime.cast(arg2, api.java.lang.String.class);
                    arg3 = "\n\tat ";
                    ((api.java.lang.StringBuilder) o0).append(arg3);
                    ((api.java.lang.StringBuilder) o0).append(arg2);
                    block = 14; continue;
                case 16:
                    arg1 = ((api.java.lang.StringBuilder) o0).$toString();
                    arg2 = "toString(...)";
                    api.kotlin.jvm.internal.p.f(arg1, arg2);
                    return arg1;
            }
        }
    }

    /** d()Lkotlin/jvm/functions/Function1; */
    public static Object d(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.C3.g.e;
        return o0;
    }

    /** e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        arg3 = ((api.C3.g) self).i(arg3);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Logging failure: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(arg2);
        arg2 = " failed in ";
        ((api.java.lang.StringBuilder) o0).append(arg2);
        ((api.java.lang.StringBuilder) o0).append(arg1);
        arg1 = ": ";
        ((api.java.lang.StringBuilder) o0).append(arg1);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        arg1 = ((api.java.lang.StringBuilder) o0).$toString();
        return arg1;
    }

    /** f(Ljava/lang/String;Ljava/lang/String;)LC3/c; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "label";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "what";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = api.C3.g.b;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.C3.g.c;
                        arg1 = api.e7.t.a(arg1, arg2);
                        arg2 = ((api.java.util.Map) o1).get(arg1);
                        if (arg2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        arg2 = api.C3.c.$allocate();
                        ((api.C3.c) arg2).$init();
                        ((api.java.util.Map) o1).put(arg1, arg2);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        arg2 = bridge.Runtime.cast(arg2, api.C3.c.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return arg2;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) arg1;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/util/List; */
    public static Object g(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "line";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = 10;
                    i3 = 1;
                    o5 = new char[i3];
                    i10 = 0;
                    o10 = null;
                    ((char[]) o5)[i10] = (char) i2;
                    i8 = 6;
                    i9 = 0;
                    o9 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = arg1;
                    arg1 = api.N8.o.C0(o4, o5, i6, i7, i8, o9);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) arg1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = ((api.C3.g) self).b(o5);
                    api.f7.q.C(o4, o5);
                    block = 1; continue;
                case 3:
                    arg1 = ((api.java.util.List) o4).iterator();
                    i4 = i10;
                case 4:
                    i5 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) arg1).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i6 = ((api.C3.g) self).j(o5);
                    i7 = ((api.java.lang.CharSequence) o1).length();
                    if (i7 <= 0) { block = 8; continue; }
                case 6:
                    i7 = i4 + 1;
                    i7 = i7 + i6;
                    i8 = 900;
                    if (i7 <= i8) { block = 8; continue; }
                case 7:
                    o4 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.Collection) o0).add(o4);
                    api.N8.o.h(o1);
                    i4 = i10;
                case 8:
                    i7 = ((api.java.lang.CharSequence) o1).length();
                    if (i7 <= 0) { block = 10; continue; }
                case 9:
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    i4 = i4 + i3;
                case 10:
                    ((api.java.lang.StringBuilder) o1).append(o5);
                    i4 = i4 + i6;
                    block = 4; continue;
                case 11:
                    iA1 = ((api.java.lang.CharSequence) o1).length();
                    if (iA1 <= 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    iA1 = ((api.java.util.List) o0).isEmpty();
                    if (iA1 == 0) { block = 15; continue; }
                case 14:
                    arg1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.Collection) o0).add(arg1);
                case 15:
                    return o0;
            }
        }
    }

    /** h(LC3/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void h(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "budget";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = "source";
                    api.kotlin.jvm.internal.p.g(arg2, o0);
                    o0 = "what";
                    api.kotlin.jvm.internal.p.g(arg3, o0);
                    o0 = "failure";
                    api.kotlin.jvm.internal.p.g(arg4, o0);
                    arg1 = ((api.C3.c) arg1).a();
                    o0 = api.C3.g$a.a;
                    iA1 = ((api.java.lang.Enum) arg1).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 5; continue; }
                case 1:
                    iA4 = 2;
                    if (iA1 == iA4) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    arg1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg1).$init();
                    arg4 = "Logging failure: further ";
                    ((api.java.lang.StringBuilder) arg1).append(arg4);
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    arg3 = " failures in ";
                    ((api.java.lang.StringBuilder) arg1).append(arg3);
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg2 = " are not reported";
                    ((api.java.lang.StringBuilder) arg1).append(arg2);
                    arg1 = ((api.java.lang.StringBuilder) arg1).$toString();
                case 4:
                    ((api.C3.g) self).k(arg1);
                    block = 6; continue;
                case 5:
                    arg1 = ((api.C3.g) self).a(arg2, arg3, arg4);
                    block = 4; continue;
                case 6:
                    return;
            }
        }
    }

    /** i(Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object i(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o0 = api.kotlin.jvm.internal.H.b(o0);
                    o0 = ((api.kotlin.reflect.KClass) o0).d();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.H.b(arg1);
                    o0 = ((api.kotlin.reflect.KClass) arg1).o();
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = "Throwable";
                case 3:
                    return o0;
            }
        }
    }

    /** j(Ljava/lang/String;)I */
    public static int j(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = api.N8.o.u(arg1);
        iA1 = java.lang.reflect.Array.getLength(arg1);
        return iA1;
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "line";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                case 1:
                    try {
                        o0 = api.C3.g.d;
                        ((api.kotlin.jvm.functions.Function1) o0).invoke(arg1);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }
}
