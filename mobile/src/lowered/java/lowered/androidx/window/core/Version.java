package lowered.androidx.window.core;

/** Version.kt (androidx.window.core.Version) */
public final class Version {
    /** Landroidx/window/core/Version; */
    public static Object CURRENT;
    /** Landroidx/window/core/Version$Companion; */
    public static Object Companion;
    /** Landroidx/window/core/Version; */
    public static Object UNKNOWN;
    /** Landroidx/window/core/Version; */
    public static Object VERSION_0_1;
    /** Landroidx/window/core/Version; */
    public static Object VERSION_1_0;
    public static final String VERSION_PATTERN_STRING = "(\\d+)(?:\\.(\\d+))(?:\\.(\\d+))(?:-(.+))?";
    /** Le7/g; */
    public Object bigInteger;
    public String description;
    public int major;
    public int minor;
    public int patch;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        o0 = api.androidx.window.core.Version$Companion.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.window.core.Version$Companion) o0).$init(o1);
        api.androidx.window.core.Version.Companion = o0;
        o0 = api.androidx.window.core.Version.$allocate();
        i1 = 0;
        o1 = null;
        o2 = "";
        ((api.androidx.window.core.Version) o0).$init(i1, i1, i1, o2);
        api.androidx.window.core.Version.UNKNOWN = o0;
        o0 = api.androidx.window.core.Version.$allocate();
        i3 = 1;
        ((api.androidx.window.core.Version) o0).$init(i1, i3, i1, o2);
        api.androidx.window.core.Version.VERSION_0_1 = o0;
        o0 = api.androidx.window.core.Version.$allocate();
        ((api.androidx.window.core.Version) o0).$init(i3, i1, i1, o2);
        api.androidx.window.core.Version.VERSION_1_0 = o0;
        api.androidx.window.core.Version.CURRENT = o0;
        return;
    }

    /** <init>(IIILjava/lang/String;)V */
    public static void initialize(Object self, int major, int minor, int patch, Object description) throws Throwable {
        Object oA1 = null;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.window.core.Version) self).major = major;
        ((api.androidx.window.core.Version) self).minor = minor;
        ((api.androidx.window.core.Version) self).patch = patch;
        ((api.androidx.window.core.Version) self).description = description;
        oA1 = api.androidx.window.core.Version$bigInteger$2.$allocate();
        ((api.androidx.window.core.Version$bigInteger$2) oA1).$init(self);
        oA1 = api.e7.h.b(oA1);
        ((api.androidx.window.core.Version) self).bigInteger = oA1;
        return;
    }

    /** <init>(IIILjava/lang/String;Lkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, int arg3, Object arg4, Object arg5) throws Throwable {
        ((api.androidx.window.core.Version) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** access$getCURRENT$cp()Landroidx/window/core/Version; */
    public static Object access$getCURRENT$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.CURRENT;
        return o0;
    }

    /** access$getUNKNOWN$cp()Landroidx/window/core/Version; */
    public static Object access$getUNKNOWN$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.UNKNOWN;
        return o0;
    }

    /** access$getVERSION_0_1$cp()Landroidx/window/core/Version; */
    public static Object access$getVERSION_0_1$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.VERSION_0_1;
        return o0;
    }

    /** access$getVERSION_1_0$cp()Landroidx/window/core/Version; */
    public static Object access$getVERSION_1_0$cp() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.VERSION_1_0;
        return o0;
    }

    /** getBigInteger()Ljava/math/BigInteger; */
    public static Object getBigInteger(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.window.core.Version) self).bigInteger;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o1 = "<get-bigInteger>(...)";
        api.kotlin.jvm.internal.Intrinsics.f(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.java.math.BigInteger.class);
        return o0;
    }

    /** parse(Ljava/lang/String;)Landroidx/window/core/Version; */
    public static Object parse(Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.window.core.Version.Companion;
        arg1 = ((api.androidx.window.core.Version$Companion) o0).parse(arg1);
        return arg1;
    }

    /** compareTo(Landroidx/window/core/Version;)I */
    public static int compareTo(Object self, Object other) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = "other";
        api.kotlin.jvm.internal.Intrinsics.g(other, o0);
        o0 = ((api.androidx.window.core.Version) self).getBigInteger();
        other = ((api.androidx.window.core.Version) other).getBigInteger();
        iA1 = ((api.java.math.BigInteger) o0).compareTo(other);
        return iA1;
    }

    /** compareTo(Ljava/lang/Object;)I */
    public static int compareTo$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        arg1 = bridge.Runtime.cast(arg1, api.androidx.window.core.Version.class);
        iA1 = ((api.androidx.window.core.Version) self).compareTo(arg1);
        return iA1;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (other instanceof api.androidx.window.core.Version ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.androidx.window.core.Version) self).major;
                    other = bridge.Runtime.cast(other, api.androidx.window.core.Version.class);
                    i2 = ((api.androidx.window.core.Version) other).major;
                    if (i0 != i2) { block = 6; continue; }
                case 3:
                    i0 = ((api.androidx.window.core.Version) self).minor;
                    i2 = ((api.androidx.window.core.Version) other).minor;
                    if (i0 != i2) { block = 6; continue; }
                case 4:
                    i0 = ((api.androidx.window.core.Version) self).patch;
                    iA1 = ((api.androidx.window.core.Version) other).patch;
                    if (i0 != iA1) { block = 6; continue; }
                case 5:
                    i1 = 1;
                case 6:
                    return i1;
            }
        }
    }

    /** getDescription()Ljava/lang/String; */
    public static Object getDescription(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.window.core.Version) self).description;
        return o0;
    }

    /** getMajor()I */
    public static int getMajor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.core.Version) self).major;
        return i0;
    }

    /** getMinor()I */
    public static int getMinor(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.core.Version) self).minor;
        return i0;
    }

    /** getPatch()I */
    public static int getPatch(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.window.core.Version) self).patch;
        return i0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = 527;
        i1 = ((api.androidx.window.core.Version) self).major;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.core.Version) self).minor;
        i0 = i0 + i1;
        i0 = i0 * 31;
        i1 = ((api.androidx.window.core.Version) self).patch;
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.window.core.Version) self).description;
                    i0 = api.N8.o.y(o0);
                    i0 = i0 ^ 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = "-";
                    o1 = ((api.androidx.window.core.Version) self).description;
                    o0 = api.kotlin.jvm.internal.Intrinsics.p(o0, o1);
                    block = 3; continue;
                case 2:
                    o0 = "";
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    i2 = ((api.androidx.window.core.Version) self).major;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    i2 = 46;
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    i3 = ((api.androidx.window.core.Version) self).minor;
                    ((api.java.lang.StringBuilder) o1).append(i3);
                    ((api.java.lang.StringBuilder) o1).append$3(i2);
                    i2 = ((api.androidx.window.core.Version) self).patch;
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    return o0;
            }
        }
    }
}
