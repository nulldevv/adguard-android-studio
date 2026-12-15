package lowered.a8;

/** AbstractSignatureParts.kt (a8.a) */
public abstract class AbstractSignatureParts {

    /** h(Ljava/lang/Object;LE8/i;)Z */
    public abstract boolean h(Object arg1, Object arg2);

    /** i()LS7/a; */
    public abstract Object i();

    /** j(LE8/i;)Ljava/lang/Iterable; */
    public abstract Object j(Object arg1);

    /** l()Ljava/lang/Iterable; */
    public abstract Object l();

    /** m()LS7/b; */
    public abstract Object m();

    /** n()LS7/y; */
    public abstract Object n();

    /** o()Z */
    public abstract boolean o();

    /** p()Z */
    public abstract boolean p();

    /** q(LE8/i;)LE8/i; */
    public abstract Object q(Object arg1);

    /** s(LE8/i;)Li8/d; */
    public abstract Object s(Object arg1);

    /** u()Z */
    public abstract boolean u();

    /** v()LE8/o; */
    public abstract Object v();

    /** w(LE8/i;)Z */
    public abstract boolean w(Object arg1);

    /** x()Z */
    public abstract boolean x();

    /** y(LE8/i;LE8/i;)Z */
    public abstract boolean y(Object arg1, Object arg2);

    /** z(LE8/n;)Z */
    public abstract boolean z(Object arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(La8/a;LE8/i;LS7/y;)LS7/y; */
    public static Object a(Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = ((api.a8.AbstractSignatureParts) arg1).c(arg2, arg3);
        return arg1;
    }

    /** A(LE8/i;)Z */
    public static int A(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
        iA1 = 0;
        arg1 = null;
        return iA1;
    }

    /** B(La8/i;La8/i;)La8/i; */
    public static Object B(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return arg2;
                case 2:
                    if (arg2 != null) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i0 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).d();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    i0 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg2).d();
                    if (i0 != 0) { block = 7; continue; }
                case 6:
                    return arg2;
                case 7:
                    i0 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).d();
                    if (i0 != 0) { block = 10; continue; }
                case 8:
                    i0 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg2).d();
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    return arg1;
                case 10:
                    o0 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).c();
                    o1 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg2).c();
                    i0 = ((api.java.lang.Enum) o0).compareTo(o1);
                    if (i0 >= 0) { block = 12; continue; }
                case 11:
                    return arg2;
                case 12:
                    o0 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).c();
                    o1 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg2).c();
                    i0 = ((api.java.lang.Enum) o0).compareTo(o1);
                    if (i0 <= 0) { block = 14; continue; }
                case 13:
                    return arg1;
                case 14:
                    return arg2;
            }
        }
    }

    /** C(LE8/i;)Ljava/util/List; */
    public static Object C(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        o0 = ((api.a8.AbstractSignatureParts) self).v();
        o1 = api.a8.AbstractSignatureParts$a.$allocate();
        o2 = ((api.a8.AbstractSignatureParts) self).n();
        o2 = ((api.a8.AbstractSignatureParts) self).c(arg1, o2);
        i3 = 0;
        o3 = null;
        ((api.a8.AbstractSignatureParts$a) o1).$init(arg1, o2, o3);
        arg1 = api.a8.AbstractSignatureParts$d.$allocate();
        ((api.a8.AbstractSignatureParts$d) arg1).$init(self, o0);
        arg1 = ((api.a8.AbstractSignatureParts) self).f(o1, arg1);
        return arg1;
    }

    /** b(LE8/i;Ljava/lang/Iterable;La8/q;Z)Lkotlin/jvm/functions/Function1; */
    public static Object b(Object self, Object arg1, Object arg2, Object arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "<this>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = "overrides";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, o0);
                    o0 = ((api.a8.AbstractSignatureParts) self).C(arg1);
                    o1 = api.java.util.ArrayList.$allocate();
                    i2 = 10;
                    i2 = api.f7.q.x(arg2, i2);
                    ((api.java.util.ArrayList) o1).$init(i2);
                    o2 = ((api.java.lang.Iterable) arg2).iterator();
                case 1:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 3; continue; }
                case 2:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.E8.TypeSystemContext$i.class);
                    o3 = ((api.a8.AbstractSignatureParts) self).C(o3);
                    ((api.java.util.Collection) o1).add(o3);
                    block = 1; continue;
                case 3:
                    i2 = ((api.a8.AbstractSignatureParts) self).r();
                    i3 = 1;
                    if (i2 != 0) { block = 13; continue; }
                case 4:
                    i2 = ((api.a8.AbstractSignatureParts) self).x();
                    if (i2 == 0) { block = 12; continue; }
                case 5:
                    i2 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 8; continue; }
                case 6:
                    o2 = arg2;
                    o2 = bridge.Runtime.cast(o2, api.java.util.Collection.class);
                    i2 = ((api.java.util.Collection) o2).isEmpty();
                    if (i2 == 0) { block = 8; continue; }
                case 7:
                    block = 12; continue;
                case 8:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 9:
                    i2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 10:
                    o2 = ((api.java.util.Iterator) arg2).next();
                    o2 = bridge.Runtime.cast(o2, api.E8.TypeSystemContext$i.class);
                    i2 = ((api.a8.AbstractSignatureParts) self).y(arg1, o2);
                    i2 = i2 ^ i3;
                    if (i2 == 0) { block = 9; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = ((api.java.util.List) o0).size();
                    block = 14; continue;
                case 13:
                    iA1 = i3;
                case 14:
                    arg2 = new api.a8.e[iA1];
                    i2 = 0;
                    o2 = null;
                    i4 = i2;
                case 15:
                    if (i4 >= iA1) { block = 33; continue; }
                case 16:
                    o5 = ((api.java.util.List) o0).get(i4);
                    o5 = bridge.Runtime.cast(o5, api.a8.AbstractSignatureParts$a.class);
                    o5 = ((api.a8.AbstractSignatureParts) self).e(o5);
                    o6 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o6).$init();
                    o7 = ((api.java.lang.Iterable) o1).iterator();
                case 17:
                    i8 = ((api.java.util.Iterator) o7).hasNext();
                    if (i8 == 0) { block = 24; continue; }
                case 18:
                    o8 = ((api.java.util.Iterator) o7).next();
                    o8 = bridge.Runtime.cast(o8, api.java.util.List.class);
                    o8 = api.f7.q.o0(o8, i4);
                    o8 = bridge.Runtime.cast(o8, api.a8.AbstractSignatureParts$a.class);
                    if (o8 == null) { block = 21; continue; }
                case 19:
                    o8 = ((api.a8.AbstractSignatureParts$a) o8).b();
                    if (o8 == null) { block = 21; continue; }
                case 20:
                    o8 = ((api.a8.AbstractSignatureParts) self).d(o8);
                    block = 22; continue;
                case 21:
                    i8 = 0;
                    o8 = null;
                case 22:
                    if (o8 == null) { block = 17; continue; }
                case 23:
                    ((api.java.util.Collection) o6).add(o8);
                    block = 17; continue;
                case 24:
                    if (i4 != 0) { block = 27; continue; }
                case 25:
                    i7 = ((api.a8.AbstractSignatureParts) self).x();
                    if (i7 == 0) { block = 27; continue; }
                case 26:
                    i7 = i3;
                    block = 28; continue;
                case 27:
                    i7 = i2;
                case 28:
                    if (i4 != 0) { block = 31; continue; }
                case 29:
                    i8 = ((api.a8.AbstractSignatureParts) self).o();
                    if (i8 == 0) { block = 31; continue; }
                case 30:
                    i8 = i3;
                    block = 32; continue;
                case 31:
                    i8 = i2;
                case 32:
                    o5 = api.a8.s.a(o5, o6, i7, i8, arg4);
                    ((Object[]) arg2)[i4] = o5;
                    i4 = i4 + 1;
                    block = 15; continue;
                case 33:
                    arg1 = api.a8.AbstractSignatureParts$b.$allocate();
                    ((api.a8.AbstractSignatureParts$b) arg1).$init(arg3, arg2);
                    return arg1;
            }
        }
    }

    /** c(LE8/i;LS7/y;)LS7/y; */
    public static Object c(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.a8.AbstractSignatureParts) self).i();
        arg1 = ((api.a8.AbstractSignatureParts) self).j(arg1);
        arg1 = ((api.S7.AbstractAnnotationTypeQualifierResolver) o0).c(arg2, arg1);
        return arg1;
    }

    /** d(LE8/i;)La8/e; */
    public static Object d(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i1 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a8.AbstractSignatureParts) self).t(arg1);
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 4; continue; }
                case 1:
                    o2 = ((api.a8.AbstractSignatureParts) self).q(arg1);
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.a8.AbstractSignatureParts) self).t(o2);
                    block = 5; continue;
                case 3:
                    o2 = o1;
                    block = 5; continue;
                case 4:
                    o2 = o0;
                case 5:
                    o3 = ((api.a8.AbstractSignatureParts) self).v();
                    o4 = api.I7.JavaToKotlinClassMap.a;
                    o5 = ((api.E8.TypeSystemContext$o) o3).I(arg1);
                    o5 = ((api.a8.AbstractSignatureParts) self).s(o5);
                    i5 = ((api.I7.JavaToKotlinClassMap) o4).l(o5);
                    if (i5 == 0) { block = 7; continue; }
                case 6:
                    o1 = api.a8.f.READ_ONLY;
                    block = 9; continue;
                case 7:
                    o3 = ((api.E8.TypeSystemContext$o) o3).h(arg1);
                    o3 = ((api.a8.AbstractSignatureParts) self).s(o3);
                    i3 = ((api.I7.JavaToKotlinClassMap) o4).k(o3);
                    if (i3 == 0) { block = 9; continue; }
                case 8:
                    o1 = api.a8.f.MUTABLE;
                case 9:
                    o3 = ((api.a8.AbstractSignatureParts) self).v();
                    i3 = ((api.E8.TypeSystemContext$o) o3).e0(arg1);
                    i4 = 1;
                    i5 = 0;
                    o5 = null;
                    if (i3 != 0) { block = 13; continue; }
                case 10:
                    iA1 = ((api.a8.AbstractSignatureParts) self).A(arg1);
                    if (iA1 == 0) { block = 12; continue; }
                case 11:
                    block = 13; continue;
                case 12:
                    iA1 = i5;
                    block = 14; continue;
                case 13:
                    iA1 = i4;
                case 14:
                    o3 = api.a8.e.$allocate();
                    if (o2 == o0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i4 = i5;
                case 17:
                    ((api.a8.e) o3).$init(o2, o1, iA1, i4);
                    return o3;
            }
        }
    }

    /** e(La8/a$a;)La8/e; */
    public static Object e(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i6 = 0, i7 = 0, i9 = 0, i10 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a8.AbstractSignatureParts$a) arg1).b();
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.a8.AbstractSignatureParts) self).v();
                    o2 = ((api.a8.AbstractSignatureParts$a) arg1).c();
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.E8.TypeSystemContext$o) o0).w0(o2);
                    block = 4; continue;
                case 3:
                    o0 = o1;
                case 4:
                    o2 = api.E8.TypeSystemContext$t.IN;
                    if (o0 != o2) { block = 6; continue; }
                case 5:
                    arg1 = api.a8.e.e;
                    arg1 = ((api.a8.e$a) arg1).a();
                    return arg1;
                case 6:
                    o0 = ((api.a8.AbstractSignatureParts$a) arg1).c();
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    if (o0 != null) { block = 8; continue; }
                case 7:
                    i0 = i3;
                    block = 9; continue;
                case 8:
                    i0 = i2;
                case 9:
                    o4 = ((api.a8.AbstractSignatureParts$a) arg1).b();
                    if (o4 == null) { block = 11; continue; }
                case 10:
                    o4 = ((api.a8.AbstractSignatureParts) self).j(o4);
                    if (o4 != null) { block = 12; continue; }
                case 11:
                    o4 = api.f7.q.m();
                case 12:
                    o5 = ((api.a8.AbstractSignatureParts) self).v();
                    o6 = ((api.a8.AbstractSignatureParts$a) arg1).b();
                    if (o6 == null) { block = 15; continue; }
                case 13:
                    o6 = ((api.E8.TypeSystemContext$o) o5).p0(o6);
                    if (o6 == null) { block = 15; continue; }
                case 14:
                    o5 = ((api.E8.TypeSystemContext$o) o5).y0(o6);
                    block = 16; continue;
                case 15:
                    o5 = o1;
                case 16:
                    o6 = ((api.a8.AbstractSignatureParts) self).m();
                    o7 = api.S7.AnnotationQualifierApplicabilityType.TYPE_PARAMETER_BOUNDS;
                    if (o6 != o7) { block = 18; continue; }
                case 17:
                    i6 = i3;
                    block = 19; continue;
                case 18:
                    i6 = i2;
                case 19:
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    block = 31; continue;
                case 21:
                    if (i6 != 0) { block = 30; continue; }
                case 22:
                    i7 = ((api.a8.AbstractSignatureParts) self).p();
                    if (i7 == 0) { block = 30; continue; }
                case 23:
                    o7 = ((api.a8.AbstractSignatureParts$a) arg1).b();
                    if (o7 == null) { block = 30; continue; }
                case 24:
                    i7 = ((api.a8.AbstractSignatureParts) self).w(o7);
                    if (i7 != i3) { block = 30; continue; }
                case 25:
                    o7 = ((api.a8.AbstractSignatureParts) self).l();
                    o8 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o8).$init();
                    o7 = ((api.java.lang.Iterable) o7).iterator();
                case 26:
                    i9 = ((api.java.util.Iterator) o7).hasNext();
                    if (i9 == 0) { block = 29; continue; }
                case 27:
                    o9 = ((api.java.util.Iterator) o7).next();
                    o10 = ((api.a8.AbstractSignatureParts) self).i();
                    i10 = ((api.S7.AbstractAnnotationTypeQualifierResolver) o10).m(o9);
                    i10 = i10 ^ i3;
                    if (i10 == 0) { block = 26; continue; }
                case 28:
                    ((api.java.util.Collection) o8).add(o9);
                    block = 26; continue;
                case 29:
                    o4 = api.f7.q.H0(o8, o4);
                    block = 31; continue;
                case 30:
                    o7 = ((api.a8.AbstractSignatureParts) self).l();
                    o4 = api.f7.q.F0(o7, o4);
                case 31:
                    o7 = ((api.a8.AbstractSignatureParts) self).i();
                    o7 = ((api.S7.AbstractAnnotationTypeQualifierResolver) o7).e(o4);
                    o8 = ((api.a8.AbstractSignatureParts) self).i();
                    o9 = api.a8.AbstractSignatureParts$c.$allocate();
                    ((api.a8.AbstractSignatureParts$c) o9).$init(self, arg1);
                    o4 = ((api.S7.AbstractAnnotationTypeQualifierResolver) o8).f(o4, o9);
                    if (o4 == null) { block = 36; continue; }
                case 32:
                    arg1 = api.a8.e.$allocate();
                    o0 = ((api.a8.NullabilityQualifierWithMigrationStatus) o4).c();
                    o1 = ((api.a8.NullabilityQualifierWithMigrationStatus) o4).c();
                    o6 = api.a8.h.NOT_NULL;
                    if (o1 != o6) { block = 35; continue; }
                case 33:
                    if (o5 == null) { block = 35; continue; }
                case 34:
                    i2 = i3;
                case 35:
                    i1 = ((api.a8.NullabilityQualifierWithMigrationStatus) o4).d();
                    ((api.a8.e) arg1).$init(o0, o7, i2, i1);
                    return arg1;
                case 36:
                    if (i0 != 0) { block = 40; continue; }
                case 37:
                    if (i6 == 0) { block = 39; continue; }
                case 38:
                    block = 40; continue;
                case 39:
                    o0 = api.S7.AnnotationQualifierApplicabilityType.TYPE_USE;
                    block = 41; continue;
                case 40:
                    o0 = ((api.a8.AbstractSignatureParts) self).m();
                case 41:
                    o4 = ((api.a8.AbstractSignatureParts$a) arg1).a();
                    if (o4 == null) { block = 43; continue; }
                case 42:
                    o0 = ((api.S7.JavaTypeQualifiersByElementType) o4).a(o0);
                    block = 44; continue;
                case 43:
                    o0 = o1;
                case 44:
                    if (o5 == null) { block = 46; continue; }
                case 45:
                    o4 = ((api.a8.AbstractSignatureParts) self).k(o5);
                    block = 47; continue;
                case 46:
                    o4 = o1;
                case 47:
                    i6 = 2;
                    if (o4 == null) { block = 49; continue; }
                case 48:
                    o8 = api.a8.h.NOT_NULL;
                    o8 = api.a8.NullabilityQualifierWithMigrationStatus.b(o4, o8, i2, i6, o1);
                    if (o8 != null) { block = 52; continue; }
                case 49:
                    if (o0 == null) { block = 51; continue; }
                case 50:
                    o8 = ((api.S7.AnnotationQualifiersFqNames$r) o0).d();
                    block = 52; continue;
                case 51:
                    o8 = o1;
                case 52:
                    if (o4 == null) { block = 54; continue; }
                case 53:
                    o4 = ((api.a8.NullabilityQualifierWithMigrationStatus) o4).c();
                    block = 55; continue;
                case 54:
                    o4 = o1;
                case 55:
                    o9 = api.a8.h.NOT_NULL;
                    if (o4 == o9) { block = 61; continue; }
                case 56:
                    if (o5 == null) { block = 60; continue; }
                case 57:
                    if (o0 == null) { block = 60; continue; }
                case 58:
                    i0 = ((api.S7.AnnotationQualifiersFqNames$r) o0).c();
                    if (i0 != i3) { block = 60; continue; }
                case 59:
                    block = 61; continue;
                case 60:
                    i0 = i2;
                    block = 62; continue;
                case 61:
                    i0 = i3;
                case 62:
                    arg1 = ((api.a8.AbstractSignatureParts$a) arg1).c();
                    if (arg1 == null) { block = 66; continue; }
                case 63:
                    arg1 = ((api.a8.AbstractSignatureParts) self).k(arg1);
                    if (arg1 == null) { block = 66; continue; }
                case 64:
                    o4 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).c();
                    o5 = api.a8.h.NULLABLE;
                    if (o4 != o5) { block = 67; continue; }
                case 65:
                    o4 = api.a8.h.FORCE_FLEXIBILITY;
                    arg1 = api.a8.NullabilityQualifierWithMigrationStatus.b(arg1, o4, i2, i6, o1);
                    block = 67; continue;
                case 66:
                    arg1 = o1;
                case 67:
                    arg1 = ((api.a8.AbstractSignatureParts) self).B(arg1, o8);
                    o4 = api.a8.e.$allocate();
                    if (arg1 == null) { block = 69; continue; }
                case 68:
                    o1 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).c();
                case 69:
                    if (arg1 == null) { block = 72; continue; }
                case 70:
                    iA1 = ((api.a8.NullabilityQualifierWithMigrationStatus) arg1).d();
                    if (iA1 != i3) { block = 72; continue; }
                case 71:
                    i2 = i3;
                case 72:
                    ((api.a8.e) o4).$init(o1, o7, i0, i2);
                    return o4;
            }
        }
    }

    /** f(Ljava/lang/Object;Lkotlin/jvm/functions/Function1;)Ljava/util/List; */
    public static Object f(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0;
        o0 = api.java.util.ArrayList.$allocate();
        i1 = 1;
        ((api.java.util.ArrayList) o0).$init(i1);
        ((api.a8.AbstractSignatureParts) self).g(arg1, o0, arg2);
        return o0;
    }

    /** g(Ljava/lang/Object;Ljava/util/List;Lkotlin/jvm/functions/Function1;)V */
    public static void g(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.util.List) arg2).add(arg1);
                    arg1 = ((api.kotlin.jvm.functions.Function1) arg3).invoke(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Iterable.class);
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 2:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    ((api.a8.AbstractSignatureParts) self).g(o0, arg2, arg3);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** k(LE8/n;)La8/i; */
    public static Object k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a8.AbstractSignatureParts) self).v();
                    i1 = ((api.a8.AbstractSignatureParts) self).z(arg1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return o2;
                case 2:
                    arg1 = ((api.E8.TypeSystemContext$o) o0).x(arg1);
                    i1 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 3:
                    i3 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    block = 37; continue;
                case 5:
                    o3 = ((api.java.lang.Iterable) arg1).iterator();
                case 6:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 37; continue; }
                case 7:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.E8.TypeSystemContext$i.class);
                    i4 = ((api.E8.TypeSystemContext$o) o0).A0(o4);
                    if (i4 != 0) { block = 6; continue; }
                case 8:
                    if (i1 == 0) { block = 11; continue; }
                case 9:
                    i3 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i3 == 0) { block = 11; continue; }
                case 10:
                    block = 15; continue;
                case 11:
                    o3 = ((api.java.lang.Iterable) arg1).iterator();
                case 12:
                    i4 = ((api.java.util.Iterator) o3).hasNext();
                    if (i4 == 0) { block = 15; continue; }
                case 13:
                    o4 = ((api.java.util.Iterator) o3).next();
                    o4 = bridge.Runtime.cast(o4, api.E8.TypeSystemContext$i.class);
                    o4 = ((api.a8.AbstractSignatureParts) self).t(o4);
                    if (o4 == null) { block = 12; continue; }
                case 14:
                    o1 = arg1;
                    block = 25; continue;
                case 15:
                    if (i1 == 0) { block = 18; continue; }
                case 16:
                    i1 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i1 == 0) { block = 18; continue; }
                case 17:
                    block = 37; continue;
                case 18:
                    o1 = ((api.java.lang.Iterable) arg1).iterator();
                case 19:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 37; continue; }
                case 20:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o3 = bridge.Runtime.cast(o3, api.E8.TypeSystemContext$i.class);
                    o3 = ((api.a8.AbstractSignatureParts) self).q(o3);
                    if (o3 == null) { block = 19; continue; }
                case 21:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.java.lang.Iterable) arg1).iterator();
                case 22:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 25; continue; }
                case 23:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.E8.TypeSystemContext$i.class);
                    o3 = ((api.a8.AbstractSignatureParts) self).q(o3);
                    if (o3 == null) { block = 22; continue; }
                case 24:
                    ((api.java.util.Collection) o1).add(o3);
                    block = 22; continue;
                case 25:
                    i2 = (o1 instanceof api.java.util.Collection ? 1 : 0);
                    if (i2 == 0) { block = 28; continue; }
                case 26:
                    i2 = ((api.java.util.Collection) o1).isEmpty();
                    if (i2 == 0) { block = 28; continue; }
                case 27:
                    block = 32; continue;
                case 28:
                    o2 = ((api.java.lang.Iterable) o1).iterator();
                case 29:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 32; continue; }
                case 30:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.E8.TypeSystemContext$i.class);
                    i3 = ((api.E8.TypeSystemContext$o) o0).E0(o3);
                    if (i3 != 0) { block = 29; continue; }
                case 31:
                    o0 = api.a8.h.NOT_NULL;
                    block = 33; continue;
                case 32:
                    o0 = api.a8.h.NULLABLE;
                case 33:
                    o2 = api.a8.NullabilityQualifierWithMigrationStatus.$allocate();
                    if (o1 == arg1) { block = 35; continue; }
                case 34:
                    iA1 = 1;
                    block = 36; continue;
                case 35:
                    iA1 = 0;
                    arg1 = null;
                case 36:
                    ((api.a8.NullabilityQualifierWithMigrationStatus) o2).$init(o0, iA1);
                case 37:
                    return o2;
            }
        }
    }

    /** r()Z */
    public static int r(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** t(LE8/i;)La8/h; */
    public static Object t(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.a8.AbstractSignatureParts) self).v();
                    o1 = ((api.E8.TypeSystemContext$o) o0).I(arg1);
                    i1 = ((api.E8.TypeSystemContext$o) o0).n(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.a8.h.NULLABLE;
                    block = 5; continue;
                case 2:
                    arg1 = ((api.E8.TypeSystemContext$o) o0).h(arg1);
                    iA1 = ((api.E8.TypeSystemContext$o) o0).n(arg1);
                    if (iA1 != 0) { block = 4; continue; }
                case 3:
                    arg1 = api.a8.h.NOT_NULL;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return arg1;
            }
        }
    }
}
