package lowered.o2;

/** RowSnapshot.kt (o2.s0) */
public final class RowSnapshot {
    /** Ljava/lang/Boolean; */
    public Object state;
    /** Lo2/F0; */
    public Object summary;
    /** Lo2/F0; */
    public Object note;
    /** LX4/a; */
    public Object colorStrategy;
    /** Lo2/r0; */
    public Object snack;
    /** Lo2/n0; */
    public Object customContent;
    public long version;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i9 = 0, i10 = 0;
        long l7 = 0L;
        i9 = 127;
        i10 = 0;
        o10 = null;
        i1 = 0;
        o1 = null;
        i2 = 0;
        o2 = null;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        i5 = 0;
        o5 = null;
        i6 = 0;
        o6 = null;
        l7 = 0L;
        o0 = self;
        ((api.o2.RowSnapshot) o0).$init(o1, o2, o3, o4, o5, o6, l7, i9, o10);
        return;
    }

    /** <init>(Ljava/lang/Boolean;Lo2/F0;Lo2/F0;LX4/a;Lo2/r0;Lo2/n0;J)V */
    public static void initialize$2(Object self, Object state, Object summary, Object note, Object colorStrategy, Object snack, Object customContent, long version) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.o2.RowSnapshot) self).state = state;
        ((api.o2.RowSnapshot) self).summary = summary;
        ((api.o2.RowSnapshot) self).note = note;
        ((api.o2.RowSnapshot) self).colorStrategy = colorStrategy;
        ((api.o2.RowSnapshot) self).snack = snack;
        ((api.o2.RowSnapshot) self).customContent = customContent;
        ((api.o2.RowSnapshot) self).version = version;
        return;
    }

    /** <init>(Ljava/lang/Boolean;Lo2/F0;Lo2/F0;LX4/a;Lo2/r0;Lo2/n0;JILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, long arg7, int arg8, Object arg9) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, oA7 = null;
        int i0 = 0, iA1 = 0, iA10 = 0;
        long lA8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA10 = arg8 & 1;
                    i0 = 0;
                    o0 = null;
                    if (iA10 == 0) { block = 2; continue; }
                case 1:
                    arg9 = o0;
                    block = 3; continue;
                case 2:
                    arg9 = arg1;
                case 3:
                    iA1 = arg8 & 2;
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    o1 = o0;
                    block = 6; continue;
                case 5:
                    o1 = arg2;
                case 6:
                    iA1 = arg8 & 4;
                    if (iA1 == 0) { block = 8; continue; }
                case 7:
                    o2 = o0;
                    block = 9; continue;
                case 8:
                    o2 = arg3;
                case 9:
                    iA1 = arg8 & 8;
                    if (iA1 == 0) { block = 11; continue; }
                case 10:
                    o3 = o0;
                    block = 12; continue;
                case 11:
                    o3 = arg4;
                case 12:
                    iA1 = arg8 & 16;
                    if (iA1 == 0) { block = 14; continue; }
                case 13:
                    o4 = o0;
                    block = 15; continue;
                case 14:
                    o4 = arg5;
                case 15:
                    iA1 = arg8 & 32;
                    if (iA1 == 0) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    o0 = arg6;
                case 18:
                    iA1 = arg8 & 64;
                    if (iA1 == 0) { block = 20; continue; }
                case 19:
                    arg7 = 0L;
                case 20:
                    lA8 = arg7;
                    arg1 = self;
                    arg2 = arg9;
                    arg3 = o1;
                    arg4 = o2;
                    arg5 = o3;
                    arg6 = o4;
                    oA7 = o0;
                    ((api.o2.RowSnapshot) arg1).$init(arg2, arg3, arg4, arg5, arg6, oA7, lA8);
                    return;
            }
        }
    }

    /** a()LX4/a; */
    public static Object getColorStrategy(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnapshot) self).colorStrategy;
        return o0;
    }

    /** b()Lo2/n0; */
    public static Object getCustomContent(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnapshot) self).customContent;
        return o0;
    }

    /** c()Lo2/F0; */
    public static Object getNote(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnapshot) self).note;
        return o0;
    }

    /** d()Lo2/r0; */
    public static Object getSnack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnapshot) self).snack;
        return o0;
    }

    /** e()Ljava/lang/Boolean; */
    public static Object getState(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnapshot) self).state;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        long l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.o2.RowSnapshot ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.o2.RowSnapshot.class);
                    o1 = ((api.o2.RowSnapshot) self).state;
                    o3 = ((api.o2.RowSnapshot) other).state;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.o2.RowSnapshot) self).summary;
                    o3 = ((api.o2.RowSnapshot) other).summary;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.o2.RowSnapshot) self).note;
                    o3 = ((api.o2.RowSnapshot) other).note;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.o2.RowSnapshot) self).colorStrategy;
                    o3 = ((api.o2.RowSnapshot) other).colorStrategy;
                    if (o1 == o3) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.o2.RowSnapshot) self).snack;
                    o3 = ((api.o2.RowSnapshot) other).snack;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.o2.RowSnapshot) self).customContent;
                    o3 = ((api.o2.RowSnapshot) other).customContent;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    l3 = ((api.o2.RowSnapshot) self).version;
                    l5 = ((api.o2.RowSnapshot) other).version;
                    iA1 = Long.compare(l3, l5);
                    if (iA1 == 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    return i0;
            }
        }
    }

    /** f()Lo2/F0; */
    public static Object getSummary(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnapshot) self).summary;
        return o0;
    }

    /** g()J */
    public static long getVersion(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.o2.RowSnapshot) self).version;
        return l0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.o2.RowSnapshot) self).state;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.o2.RowSnapshot) self).summary;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.o2.RowSnapshot) self).note;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.o2.RowSnapshot) self).colorStrategy;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    i2 = i1;
                    block = 12; continue;
                case 11:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.o2.RowSnapshot) self).snack;
                    if (o2 != null) { block = 14; continue; }
                case 13:
                    i2 = i1;
                    block = 15; continue;
                case 14:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 15:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.o2.RowSnapshot) self).customContent;
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    block = 18; continue;
                case 17:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 18:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    l1 = ((api.o2.RowSnapshot) self).version;
                    i1 = api.java.lang.Long.$hashCode(l1);
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o8 = null, o9 = null;
        long l6 = 0L;
        o0 = ((api.o2.RowSnapshot) self).state;
        o1 = ((api.o2.RowSnapshot) self).summary;
        o2 = ((api.o2.RowSnapshot) self).note;
        o3 = ((api.o2.RowSnapshot) self).colorStrategy;
        o4 = ((api.o2.RowSnapshot) self).snack;
        o5 = ((api.o2.RowSnapshot) self).customContent;
        l6 = ((api.o2.RowSnapshot) self).version;
        o8 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o8).$init();
        o9 = "RowSnapshot(state=";
        ((api.java.lang.StringBuilder) o8).append(o9);
        ((api.java.lang.StringBuilder) o8).append$2(o0);
        o0 = ", summary=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o1);
        o0 = ", note=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o2);
        o0 = ", colorStrategy=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o3);
        o0 = ", snack=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o4);
        o0 = ", customContent=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o5);
        o0 = ", version=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append(l6);
        o0 = ")";
        ((api.java.lang.StringBuilder) o8).append(o0);
        o0 = ((api.java.lang.StringBuilder) o8).$toString();
        return o0;
    }
}
