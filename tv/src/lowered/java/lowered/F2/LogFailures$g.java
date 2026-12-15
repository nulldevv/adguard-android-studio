package lowered.F2;

/** LogFailures.kt (F2.g) */
public final class LogFailures$g {
    /** LF2/g; */
    public static Object a;
    /** Ljava/lang/Object; */
    public static Object labelBudgetsLock;
    /** Ljava/util/HashMap; */
    public static Object labelBudgets;
    /** Lkotlin/jvm/functions/Function1; */
    public static volatile Object d;
    /** Lkotlin/jvm/functions/Function1; */
    public static volatile Object e;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.F2.LogFailures$g.$allocate();
        ((api.F2.LogFailures$g) o0).$init();
        api.F2.LogFailures$g.a = o0;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.F2.LogFailures$g.labelBudgetsLock = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        api.F2.LogFailures$g.labelBudgets = o0;
        o0 = api.F2.LogFailures$b$g$b.e;
        api.F2.LogFailures$g.platformChannel = o0;
        o0 = api.F2.LogFailures$c.e;
        api.F2.LogFailures$g.platformLogEntry = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object a(Object self, Object source, Object what, Object failure) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(source, o0);
                    o0 = "what";
                    api.kotlin.jvm.internal.Intrinsics.f(what, o0);
                    o0 = "failure";
                    api.kotlin.jvm.internal.Intrinsics.f(failure, o0);
                case 1:
                    try {
                        source = ((api.F2.LogFailures$g) self).c(source, what, failure);
                    } catch (caught.api.java.lang.Exception error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    source = ((api.F2.LogFailures$g) self).e(source, what, failure);
                case 4:
                    return source;
            }
        }
    }

    /** b(Ljava/lang/String;)Ljava/util/List; */
    public static Object b(Object self, Object line) throws Throwable {
        Object o0 = null, o2 = null, o4 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.F2.LogFailures$g) self).j(line);
                    i1 = 900;
                    if (i0 > i1) { block = 2; continue; }
                case 1:
                    line = api.n6.q.e(line);
                    return line;
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                case 3:
                    i6 = ((api.java.lang.String) line).length();
                    o7 = "substring(...)";
                    if (i3 >= i6) { block = 12; continue; }
                case 4:
                    i6 = ((api.java.lang.String) line).charAt(i3);
                    i6 = api.java.lang.Character.isHighSurrogate(i6);
                    if (i6 == 0) { block = 8; continue; }
                case 5:
                    i6 = i3 + 1;
                    i8 = ((api.java.lang.String) line).length();
                    if (i6 >= i8) { block = 8; continue; }
                case 6:
                    i6 = ((api.java.lang.String) line).charAt(i6);
                    i6 = api.java.lang.Character.isLowSurrogate(i6);
                    if (i6 == 0) { block = 8; continue; }
                case 7:
                    i6 = 2;
                    block = 9; continue;
                case 8:
                    i6 = 1;
                case 9:
                    i6 = i6 + i3;
                    o8 = ((api.java.lang.String) line).substring(i3, i6);
                    api.kotlin.jvm.internal.Intrinsics.e(o8, o7);
                    i8 = ((api.F2.LogFailures$g) self).j(o8);
                    i9 = i5 + i8;
                    if (i9 <= i1) { block = 11; continue; }
                case 10:
                    o4 = ((api.java.lang.String) line).substring(i4, i3);
                    api.kotlin.jvm.internal.Intrinsics.e(o4, o7);
                    ((api.java.util.Collection) o0).add(o4);
                    i5 = i2;
                    i4 = i3;
                case 11:
                    i5 = i5 + i8;
                    i3 = i6;
                    block = 3; continue;
                case 12:
                    line = ((api.java.lang.String) line).substring(i4);
                    api.kotlin.jvm.internal.Intrinsics.e(line, o7);
                    ((api.java.util.Collection) o0).add(line);
                    return o0;
            }
        }
    }

    /** c(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object c(Object self, Object source, Object what, Object failure) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = api.F2.LogFailures$g.a;
                    source = ((api.F2.LogFailures$g) o1).e(source, what, failure);
                    ((api.java.lang.StringBuilder) o0).append(source);
                    source = new api.java.lang.Throwable[] {(api.java.lang.Throwable) failure};
                    source = api.n6.q.s(source);
                    what = ((api.java.lang.Throwable) failure).getCause();
                case 1:
                    if (what == null) { block = 11; continue; }
                case 2:
                    i1 = (source instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i1 = ((api.java.util.Collection) source).isEmpty();
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    block = 9; continue;
                case 5:
                    o1 = ((api.java.lang.Iterable) source).iterator();
                case 6:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.java.lang.Throwable.class);
                    if (o2 != what) { block = 6; continue; }
                case 8:
                    block = 11; continue;
                case 9:
                    i1 = ((api.java.util.List) source).size();
                    i2 = 8;
                    if (i1 > i2) { block = 11; continue; }
                case 10:
                    o1 = "\nCaused by: ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = api.F2.LogFailures$g.a;
                    o1 = ((api.F2.LogFailures$g) o1).i(what);
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    ((api.java.util.Collection) source).add(what);
                    what = ((api.java.lang.Throwable) what).getCause();
                    block = 1; continue;
                case 11:
                    if (what == null) { block = 13; continue; }
                case 12:
                    source = "\nCaused by: (the cause chain is cut here)";
                    ((api.java.lang.StringBuilder) o0).append(source);
                case 13:
                    source = api.F2.LogFailures$h.a(failure);
                    iA2 = 24;
                    source = api.n6.q.U0(source, iA2);
                    source = ((api.java.lang.Iterable) source).iterator();
                case 14:
                    iA2 = ((api.java.util.Iterator) source).hasNext();
                    if (iA2 == 0) { block = 16; continue; }
                case 15:
                    what = ((api.java.util.Iterator) source).next();
                    what = bridge.Runtime.cast(what, api.java.lang.String.class);
                    failure = "\n\tat ";
                    ((api.java.lang.StringBuilder) o0).append(failure);
                    ((api.java.lang.StringBuilder) o0).append(what);
                    block = 14; continue;
                case 16:
                    source = ((api.java.lang.StringBuilder) o0).$toString();
                    what = "toString(...)";
                    api.kotlin.jvm.internal.Intrinsics.e(source, what);
                    return source;
            }
        }
    }

    /** d()Lkotlin/jvm/functions/Function1; */
    public static Object getPlatformLogEntry(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.F2.LogFailures$g.platformLogEntry;
        return o0;
    }

    /** e(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)Ljava/lang/String; */
    public static Object e(Object self, Object source, Object what, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        arg3 = ((api.F2.LogFailures$g) self).i(arg3);
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Logging failure: ";
        ((api.java.lang.StringBuilder) o0).append(o1);
        ((api.java.lang.StringBuilder) o0).append(what);
        what = " failed in ";
        ((api.java.lang.StringBuilder) o0).append(what);
        ((api.java.lang.StringBuilder) o0).append(source);
        source = ": ";
        ((api.java.lang.StringBuilder) o0).append(source);
        ((api.java.lang.StringBuilder) o0).append(arg3);
        source = ((api.java.lang.StringBuilder) o0).$toString();
        return source;
    }

    /** f(Ljava/lang/String;Ljava/lang/String;)LF2/c; */
    public static Object f(Object self, Object label, Object what) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "label";
                    api.kotlin.jvm.internal.Intrinsics.f(label, o0);
                    o0 = "what";
                    api.kotlin.jvm.internal.Intrinsics.f(what, o0);
                    o0 = api.F2.LogFailures$g.labelBudgetsLock;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.F2.LogFailures$g.labelBudgets;
                        label = api.m6.Tuples$t.a(label, what);
                        what = ((api.java.util.Map) o1).get(label);
                        if (what != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        what = api.F2.c.$allocate();
                        ((api.F2.c) what).$init();
                        ((api.java.util.Map) o1).put(label, what);
                        block = 4; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        label = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        what = bridge.Runtime.cast(what, api.F2.c.class);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    bridge.Runtime.unlock(o0);
                    return what;
                case 6:
                    bridge.Runtime.unlock(o0);
                    throw (Throwable) label;
            }
        }
    }

    /** g(Ljava/lang/String;)Ljava/util/List; */
    public static Object g(Object self, Object line) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "line";
                    api.kotlin.jvm.internal.Intrinsics.f(line, o0);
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
                    o4 = line;
                    line = api.V7.o.C0(o4, o5, i6, i7, i8, o9);
                    o4 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o4).$init();
                    line = ((api.java.lang.Iterable) line).iterator();
                case 1:
                    i5 = ((api.java.util.Iterator) line).hasNext();
                    if (i5 == 0) { block = 3; continue; }
                case 2:
                    o5 = ((api.java.util.Iterator) line).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    o5 = ((api.F2.LogFailures$g) self).b(o5);
                    api.n6.q.C(o4, o5);
                    block = 1; continue;
                case 3:
                    line = ((api.java.util.List) o4).iterator();
                    i4 = i10;
                case 4:
                    i5 = ((api.java.util.Iterator) line).hasNext();
                    if (i5 == 0) { block = 11; continue; }
                case 5:
                    o5 = ((api.java.util.Iterator) line).next();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.String.class);
                    i6 = ((api.F2.LogFailures$g) self).j(o5);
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
                    api.V7.o.h(o1);
                    i4 = i10;
                case 8:
                    i7 = ((api.java.lang.CharSequence) o1).length();
                    if (i7 <= 0) { block = 10; continue; }
                case 9:
                    ((api.java.lang.StringBuilder) o1).append$2(i2);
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
                    line = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.java.util.Collection) o0).add(line);
                case 15:
                    return o0;
            }
        }
    }

    /** h(LF2/c;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V */
    public static void h(Object self, Object budget, Object source, Object what, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0, iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "budget";
                    api.kotlin.jvm.internal.Intrinsics.f(budget, o0);
                    o0 = "source";
                    api.kotlin.jvm.internal.Intrinsics.f(source, o0);
                    o0 = "what";
                    api.kotlin.jvm.internal.Intrinsics.f(what, o0);
                    o0 = "failure";
                    api.kotlin.jvm.internal.Intrinsics.f(arg4, o0);
                    budget = ((api.F2.c) budget).a();
                    o0 = api.F2.LogFailures$a$g$a.a;
                    iA1 = ((api.java.lang.Enum) budget).ordinal();
                    iA1 = ((int[]) o0)[iA1];
                    i0 = 1;
                    if (iA1 == i0) { block = 5; continue; }
                case 1:
                    iA4 = 2;
                    if (iA1 == iA4) { block = 3; continue; }
                case 2:
                    block = 6; continue;
                case 3:
                    budget = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) budget).$init();
                    arg4 = "Logging failure: further ";
                    ((api.java.lang.StringBuilder) budget).append(arg4);
                    ((api.java.lang.StringBuilder) budget).append(what);
                    what = " failures in ";
                    ((api.java.lang.StringBuilder) budget).append(what);
                    ((api.java.lang.StringBuilder) budget).append(source);
                    source = " are not reported";
                    ((api.java.lang.StringBuilder) budget).append(source);
                    budget = ((api.java.lang.StringBuilder) budget).$toString();
                case 4:
                    ((api.F2.LogFailures$g) self).k(budget);
                    block = 6; continue;
                case 5:
                    budget = ((api.F2.LogFailures$g) self).a(source, what, arg4);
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
                    o0 = api.kotlin.jvm.internal.Reflection.b(o0);
                    o0 = ((api.kotlin.reflect.KClass) o0).getQualifiedName();
                    if (o0 != null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    arg1 = api.kotlin.jvm.internal.Reflection.b(arg1);
                    o0 = ((api.kotlin.reflect.KClass) arg1).getSimpleName();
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
        arg1 = api.V7.o.u(arg1);
        iA1 = java.lang.reflect.Array.getLength(arg1);
        return iA1;
    }

    /** k(Ljava/lang/String;)V */
    public static void k(Object self, Object line) throws Throwable {
        Object o0 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "line";
                    api.kotlin.jvm.internal.Intrinsics.f(line, o0);
                case 1:
                    try {
                        o0 = api.F2.LogFailures$g.platformChannel;
                        ((api.kotlin.jvm.functions.Function1) o0).invoke(line);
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
