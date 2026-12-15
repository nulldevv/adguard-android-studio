package lowered.o2;

/** SettingText.kt (o2.F0$g) */
public final class SettingText$g {
    public int resId;
    /** Ljava/util/List; */
    public Object args;

    /** <init>(ILjava/util/List;)V */
    public static void initialize(Object self, int resId, Object args) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "args";
        api.kotlin.jvm.internal.Intrinsics.g(args, o0);
        i0 = 0;
        o0 = null;
        ((api.o2.SettingText) self).$init(o0);
        ((api.o2.SettingText$g) self).resId = resId;
        ((api.o2.SettingText$g) self).args = args;
        return;
    }

    /** <init>(ILjava/util/List;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 2; continue; }
                case 1:
                    arg2 = api.f7.q.m();
                case 2:
                    ((api.o2.SettingText$g) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** e()Ljava/util/List; */
    public static Object getArgs(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.SettingText$g) self).args;
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null;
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
                    i1 = (other instanceof api.o2.SettingText$g ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.o2.SettingText$g.class);
                    i1 = ((api.o2.SettingText$g) self).resId;
                    i3 = ((api.o2.SettingText$g) other).resId;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.o2.SettingText$g) self).args;
                    other = ((api.o2.SettingText$g) other).args;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** f()I */
    public static int getResId(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.SettingText$g) self).resId;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.o2.SettingText$g) self).resId;
        i0 = api.java.lang.Integer.$hashCode(i0);
        i0 = i0 * 31;
        o1 = ((api.o2.SettingText$g) self).args;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0;
        i0 = ((api.o2.SettingText$g) self).resId;
        o1 = ((api.o2.SettingText$g) self).args;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "Resource(resId=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append(i0);
        o0 = ", args=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
