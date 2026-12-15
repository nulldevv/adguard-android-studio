package lowered.o2;

/** SettingText.kt (o2.F0$d) */
public final class SettingText$d {
    public int pluralResId;
    public int count;
    /** Ljava/util/List; */
    public Object args;
    /** Ljava/lang/Integer; */
    public Object zeroResId;

    /** <init>(IILjava/util/List;Ljava/lang/Integer;)V */
    public static void initialize(Object self, int pluralResId, int count, Object args, Object zeroResId) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        i0 = 0;
        o0 = null;
        ((api.o2.SettingText) self).$init(o0);
        ((api.o2.SettingText$d) self).pluralResId = pluralResId;
        ((api.o2.SettingText$d) self).count = count;
        ((api.o2.SettingText$d) self).args = args;
        ((api.o2.SettingText$d) self).zeroResId = zeroResId;
        return;
    }

    /** <init>(IILjava/util/List;Ljava/lang/Integer;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3, Object arg4, int arg5, Object arg6) throws Throwable {
        int iA4 = 0, iA6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA6 = arg5 & 4;
                    if (iA6 == 0) { block = 2; continue; }
                case 1:
                    arg3 = api.f7.q.m();
                case 2:
                    arg5 = arg5 & 8;
                    if (arg5 == 0) { block = 4; continue; }
                case 3:
                    iA4 = 0;
                    arg4 = null;
                case 4:
                    ((api.o2.SettingText$d) self).$init(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object getArgs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingText$d) self).args;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.o2.SettingText$d ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.o2.SettingText$d.class);
                    i1 = ((api.o2.SettingText$d) self).pluralResId;
                    i3 = ((api.o2.SettingText$d) other).pluralResId;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.o2.SettingText$d) self).count;
                    i3 = ((api.o2.SettingText$d) other).count;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.o2.SettingText$d) self).args;
                    o3 = ((api.o2.SettingText$d) other).args;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.o2.SettingText$d) self).zeroResId;
                    other = ((api.o2.SettingText$d) other).zeroResId;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    return i0;
            }
        }
    }

    /** f()I */
    public static int getCount(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.SettingText$d) self).count;
        return i0;
    }

    /** g()I */
    public static int getPluralResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.SettingText$d) self).pluralResId;
        return i0;
    }

    /** h()Ljava/lang/Integer; */
    public static Object getZeroResId(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingText$d) self).zeroResId;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o2.SettingText$d) self).pluralResId;
                    i0 = api.java.lang.Integer.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.o2.SettingText$d) self).count;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingText$d) self).args;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.SettingText$d) self).zeroResId;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    block = 3; continue;
                case 2:
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.o2.SettingText$d) self).pluralResId;
        i1 = ((api.o2.SettingText$d) self).count;
        o2 = ((api.o2.SettingText$d) self).args;
        o3 = ((api.o2.SettingText$d) self).zeroResId;
        o4 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o4).$init();
        o5 = "Plural(pluralResId=";
        ((api.java.lang.StringBuilder) o4).append(o5);
        ((api.java.lang.StringBuilder) o4).append(i0);
        o0 = ", count=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append(i1);
        o0 = ", args=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o2);
        o0 = ", zeroResId=";
        ((api.java.lang.StringBuilder) o4).append(o0);
        ((api.java.lang.StringBuilder) o4).append$2(o3);
        o0 = ")";
        ((api.java.lang.StringBuilder) o4).append(o0);
        o0 = ((api.java.lang.StringBuilder) o4).$toString();
        return o0;
    }
}
