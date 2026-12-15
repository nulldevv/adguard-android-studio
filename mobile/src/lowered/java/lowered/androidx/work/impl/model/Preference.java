package lowered.androidx.work.impl.model;

/** Preference.kt (androidx.work.impl.model.Preference) */
public final class Preference {
    public String key;
    /** Ljava/lang/Long; */
    public Object value;

    /** <init>(Ljava/lang/String;Ljava/lang/Long;)V */
    public static void initialize(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        ((api.java.lang.Object) self).$init();
        ((api.androidx.work.impl.model.Preference) self).key = key;
        ((api.androidx.work.impl.model.Preference) self).value = value;
        return;
    }

    /** <init>(Ljava/lang/String;Z)V */
    public static void initialize$2(Object self, Object key, int value) throws Throwable {
        Object o0 = null, oA2 = null;
        long l0 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "key";
                    api.kotlin.jvm.internal.Intrinsics.g(key, o0);
                    if (value == 0) { block = 2; continue; }
                case 1:
                    l0 = 1L;
                    block = 3; continue;
                case 2:
                    l0 = 0L;
                case 3:
                    oA2 = api.java.lang.Long.valueOf(l0);
                    ((api.androidx.work.impl.model.Preference) self).$init(key, oA2);
                    return;
            }
        }
    }

    /** copy$default(Landroidx/work/impl/model/Preference;Ljava/lang/String;Ljava/lang/Long;ILjava/lang/Object;)Landroidx/work/impl/model/Preference; */
    public static Object copy$default(Object arg1, Object arg2, Object arg3, int arg4, Object arg5) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg4 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg2 = ((api.androidx.work.impl.model.Preference) arg1).key;
                case 2:
                    arg4 = arg4 & 2;
                    if (arg4 == 0) { block = 4; continue; }
                case 3:
                    arg3 = ((api.androidx.work.impl.model.Preference) arg1).value;
                case 4:
                    arg1 = ((api.androidx.work.impl.model.Preference) arg1).copy(arg2, arg3);
                    return arg1;
            }
        }
    }

    /** component1()Ljava/lang/String; */
    public static Object component1(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.Preference) self).key;
        return o0;
    }

    /** component2()Ljava/lang/Long; */
    public static Object component2(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.Preference) self).value;
        return o0;
    }

    /** copy(Ljava/lang/String;Ljava/lang/Long;)Landroidx/work/impl/model/Preference; */
    public static Object copy(Object self, Object key, Object value) throws Throwable {
        Object o0 = null;
        o0 = "key";
        api.kotlin.jvm.internal.Intrinsics.g(key, o0);
        o0 = api.androidx.work.impl.model.Preference.$allocate();
        ((api.androidx.work.impl.model.Preference) o0).$init(key, value);
        return o0;
    }

    /** equals(Ljava/lang/Object;)Z */
    public static int $equals(Object self, Object other) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (self != other) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    i1 = (other instanceof api.androidx.work.impl.model.Preference ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.androidx.work.impl.model.Preference.class);
                    o1 = ((api.androidx.work.impl.model.Preference) self).key;
                    o3 = ((api.androidx.work.impl.model.Preference) other).key;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.androidx.work.impl.model.Preference) self).value;
                    other = ((api.androidx.work.impl.model.Preference) other).value;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** getKey()Ljava/lang/String; */
    public static Object getKey(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.Preference) self).key;
        return o0;
    }

    /** getValue()Ljava/lang/Long; */
    public static Object getValue(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.work.impl.model.Preference) self).value;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.work.impl.model.Preference) self).key;
                    i0 = ((api.java.lang.String) o0).$hashCode();
                    i0 = i0 * 31;
                    o1 = ((api.androidx.work.impl.model.Preference) self).value;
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
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Preference(key=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.Preference) self).key;
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ", value=";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.work.impl.model.Preference) self).value;
        ((api.java.lang.StringBuilder) o0).append$2(o1);
        i1 = 41;
        ((api.java.lang.StringBuilder) o0).append$3(i1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
