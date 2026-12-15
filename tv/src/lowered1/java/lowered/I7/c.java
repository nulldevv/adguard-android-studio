package lowered.I7;

/** AbstractTypeChecker.kt (I7.c) */
public final class c {
    /** LI7/c; */
    public static Object a;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.I7.c.$allocate();
        ((api.I7.c) o0).$init();
        api.I7.c.a = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(LI7/g0;LM7/j;LI7/g0$c;)Z */
    public static int a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "type";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "supertypesPolicy";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i1 = ((api.M7.TypeSystemContext$o) o0).j0(arg2);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i1 = ((api.M7.TypeSystemContext$o) o0).k0(arg2);
                    if (i1 == 0) { block = 25; continue; }
                case 2:
                    i1 = ((api.M7.TypeSystemContext$o) o0).g0(arg2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    block = 25; continue;
                case 4:
                    ((api.I7.AbstractTypeChecker$g0) arg1).k();
                    o1 = ((api.I7.AbstractTypeChecker$g0) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).i();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    ((api.java.util.ArrayDeque) o1).push(arg2);
                case 5:
                    i4 = ((api.java.util.Collection) o1).isEmpty();
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 24; continue; }
                case 6:
                    i4 = ((api.java.util.Set) o3).size();
                    i5 = 1000;
                    if (i4 > i5) { block = 23; continue; }
                case 7:
                    o4 = ((api.java.util.ArrayDeque) o1).pop();
                    o4 = bridge.Runtime.cast(o4, api.M7.TypeSystemContext$j.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    i5 = ((api.java.util.Set) o3).add(o4);
                    if (i5 == 0) { block = 5; continue; }
                case 8:
                    i5 = ((api.M7.TypeSystemContext$o) o0).k0(o4);
                    if (i5 == 0) { block = 10; continue; }
                case 9:
                    o5 = api.I7.AbstractTypeChecker$c$c.a;
                    block = 11; continue;
                case 10:
                    o5 = arg3;
                case 11:
                    o6 = api.I7.AbstractTypeChecker$c$c.a;
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    i6 = i6 ^ i2;
                    if (i6 == 0) { block = 13; continue; }
                case 12:
                    block = 14; continue;
                case 13:
                    i5 = 0;
                    o5 = null;
                case 14:
                    if (o5 != null) { block = 16; continue; }
                case 15:
                    block = 5; continue;
                case 16:
                    o6 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o4 = ((api.M7.TypeSystemContext$o) o6).f(o4);
                    o4 = ((api.M7.TypeSystemContext$o) o6).B0(o4);
                    o4 = ((api.java.util.Collection) o4).iterator();
                case 17:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 5; continue; }
                case 18:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.M7.TypeSystemContext$i.class);
                    o6 = ((api.I7.AbstractTypeChecker$c) o5).a(arg1, o6);
                    i7 = ((api.M7.TypeSystemContext$o) o0).j0(o6);
                    if (i7 == 0) { block = 20; continue; }
                case 19:
                    i7 = ((api.M7.TypeSystemContext$o) o0).k0(o6);
                    if (i7 == 0) { block = 21; continue; }
                case 20:
                    i7 = ((api.M7.TypeSystemContext$o) o0).g0(o6);
                    if (i7 == 0) { block = 22; continue; }
                case 21:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    block = 25; continue;
                case 22:
                    ((api.java.util.ArrayDeque) o1).add(o6);
                    block = 17; continue;
                case 23:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Too many supertypes for type: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ". Supertypes = ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    i10 = 63;
                    i11 = 0;
                    o11 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg2 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 24:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    i2 = 0;
                    o2 = null;
                case 25:
                    return i2;
            }
        }
    }

    /** b(LI7/g0;LM7/j;LM7/m;)Z */
    public static int b(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o11 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "state";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "start";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "end";
                    api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o1 = api.I7.c.a;
                    i1 = ((api.I7.c) o1).c(arg1, arg2, arg3);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    block = 21; continue;
                case 2:
                    ((api.I7.AbstractTypeChecker$g0) arg1).k();
                    o1 = ((api.I7.AbstractTypeChecker$g0) arg1).h();
                    api.kotlin.jvm.internal.Intrinsics.c(o1);
                    o3 = ((api.I7.AbstractTypeChecker$g0) arg1).i();
                    api.kotlin.jvm.internal.Intrinsics.c(o3);
                    ((api.java.util.ArrayDeque) o1).push(arg2);
                case 3:
                    i4 = ((api.java.util.Collection) o1).isEmpty();
                    i4 = i4 ^ i2;
                    if (i4 == 0) { block = 20; continue; }
                case 4:
                    i4 = ((api.java.util.Set) o3).size();
                    i5 = 1000;
                    if (i4 > i5) { block = 19; continue; }
                case 5:
                    o4 = ((api.java.util.ArrayDeque) o1).pop();
                    o4 = bridge.Runtime.cast(o4, api.M7.TypeSystemContext$j.class);
                    api.kotlin.jvm.internal.Intrinsics.c(o4);
                    i5 = ((api.java.util.Set) o3).add(o4);
                    if (i5 == 0) { block = 3; continue; }
                case 6:
                    i5 = ((api.M7.TypeSystemContext$o) o0).k0(o4);
                    if (i5 == 0) { block = 8; continue; }
                case 7:
                    o5 = api.I7.AbstractTypeChecker$c$c.a;
                    block = 9; continue;
                case 8:
                    o5 = api.I7.AbstractTypeChecker$c$b.a;
                case 9:
                    o6 = api.I7.AbstractTypeChecker$c$c.a;
                    i6 = api.kotlin.jvm.internal.Intrinsics.a(o5, o6);
                    i6 = i6 ^ i2;
                    if (i6 == 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i5 = 0;
                    o5 = null;
                case 12:
                    if (o5 != null) { block = 14; continue; }
                case 13:
                    block = 3; continue;
                case 14:
                    o6 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    o4 = ((api.M7.TypeSystemContext$o) o6).f(o4);
                    o4 = ((api.M7.TypeSystemContext$o) o6).B0(o4);
                    o4 = ((api.java.util.Collection) o4).iterator();
                case 15:
                    i6 = ((api.java.util.Iterator) o4).hasNext();
                    if (i6 == 0) { block = 3; continue; }
                case 16:
                    o6 = ((api.java.util.Iterator) o4).next();
                    o6 = bridge.Runtime.cast(o6, api.M7.TypeSystemContext$i.class);
                    o6 = ((api.I7.AbstractTypeChecker$c) o5).a(arg1, o6);
                    o7 = api.I7.c.a;
                    i7 = ((api.I7.c) o7).c(arg1, o6, arg3);
                    if (i7 == 0) { block = 18; continue; }
                case 17:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    block = 21; continue;
                case 18:
                    ((api.java.util.ArrayDeque) o1).add(o6);
                    block = 15; continue;
                case 19:
                    arg1 = api.java.lang.IllegalStateException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o0 = "Too many supertypes for type: ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    ((api.java.lang.StringBuilder) arg3).append$2(arg2);
                    arg2 = ". Supertypes = ";
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    i10 = 63;
                    i11 = 0;
                    o11 = null;
                    i4 = 0;
                    o4 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    i7 = 0;
                    o7 = null;
                    i8 = 0;
                    o8 = null;
                    i9 = 0;
                    o9 = null;
                    arg2 = api.n6.q.v0(o3, o4, o5, o6, i7, o8, o9, i10, o11);
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    arg2 = ((api.java.lang.Object) arg2).$toString();
                    ((api.java.lang.IllegalStateException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 20:
                    ((api.I7.AbstractTypeChecker$g0) arg1).e();
                    i2 = 0;
                    o2 = null;
                case 21:
                    return i2;
            }
        }
    }

    /** c(LI7/g0;LM7/j;LM7/m;)Z */
    public static int c(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i1 = ((api.M7.TypeSystemContext$o) o0).j(arg2);
                    i2 = 1;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i1 = ((api.M7.TypeSystemContext$o) o0).k0(arg2);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 4:
                    iA1 = ((api.I7.AbstractTypeChecker$g0) arg1).n();
                    if (iA1 == 0) { block = 7; continue; }
                case 5:
                    iA1 = ((api.M7.TypeSystemContext$o) o0).i(arg2);
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    arg1 = ((api.M7.TypeSystemContext$o) o0).f(arg2);
                    iA1 = ((api.M7.TypeSystemContext$o) o0).z0(arg1, arg3);
                    return iA1;
            }
        }
    }

    /** d(LI7/g0;LM7/j;LM7/j;)Z */
    public static int d(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "state";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "subType";
        api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
        o0 = "superType";
        api.kotlin.jvm.internal.Intrinsics.f(arg3, o0);
        iA1 = ((api.I7.c) self).e(arg1, arg2, arg3);
        return iA1;
    }

    /** e(LI7/g0;LM7/j;LM7/j;)Z */
    public static int e(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.I7.AbstractTypeChecker$g0) arg1).j();
                    i1 = api.I7.AbstractTypeChecker$f.b;
                    if (i1 == 0) { block = 6; continue; }
                case 1:
                    i1 = ((api.M7.TypeSystemContext$o) o0).e(arg2);
                    if (i1 != 0) { block = 4; continue; }
                case 2:
                    o1 = ((api.M7.TypeSystemContext$o) o0).f(arg2);
                    i1 = ((api.M7.TypeSystemContext$o) o0).u0(o1);
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    i1 = ((api.I7.AbstractTypeChecker$g0) arg1).l(arg2);
                case 4:
                    i1 = ((api.M7.TypeSystemContext$o) o0).e(arg3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    i1 = ((api.I7.AbstractTypeChecker$g0) arg1).l(arg3);
                case 6:
                    i1 = ((api.M7.TypeSystemContext$o) o0).k0(arg3);
                    i2 = 1;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    i1 = ((api.M7.TypeSystemContext$o) o0).g0(arg2);
                    if (i1 != 0) { block = 23; continue; }
                case 9:
                    i1 = ((api.M7.TypeSystemContext$o) o0).A(arg2);
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    block = 23; continue;
                case 11:
                    i1 = (arg2 instanceof api.M7.TypeSystemContext$d ? 1 : 0);
                    if (i1 == 0) { block = 14; continue; }
                case 12:
                    o1 = arg2;
                    o1 = bridge.Runtime.cast(o1, api.M7.TypeSystemContext$d.class);
                    i1 = ((api.M7.TypeSystemContext$o) o0).r0(o1);
                    if (i1 == 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = api.I7.c.a;
                    o3 = api.I7.AbstractTypeChecker$c$b.a;
                    i3 = ((api.I7.c) o1).a(arg1, arg2, o3);
                    if (i3 == 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    i2 = ((api.M7.TypeSystemContext$o) o0).g0(arg3);
                    i3 = 0;
                    o3 = null;
                    if (i2 == 0) { block = 18; continue; }
                case 17:
                    return i3;
                case 18:
                    o2 = api.I7.AbstractTypeChecker$c$d.a;
                    i2 = ((api.I7.c) o1).a(arg1, arg3, o2);
                    if (i2 == 0) { block = 20; continue; }
                case 19:
                    return i3;
                case 20:
                    i2 = ((api.M7.TypeSystemContext$o) o0).j0(arg2);
                    if (i2 == 0) { block = 22; continue; }
                case 21:
                    return i3;
                case 22:
                    arg3 = ((api.M7.TypeSystemContext$o) o0).f(arg3);
                    iA1 = ((api.I7.c) o1).b(arg1, arg2, arg3);
                    return iA1;
                case 23:
                    return i2;
            }
        }
    }
}
