package lowered.w2;

/** BeforeSendData.kt (w2.a) */
public final class BeforeSendData {
    /** Ljava/util/Map; */
    public Object tags;
    /** Ljava/util/Map; */
    public Object extras;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        i0 = 0;
        o0 = null;
        i1 = 3;
        ((api.w2.BeforeSendData) self).$init(o0, o0, i1, o0);
        return;
    }

    /** <init>(Ljava/util/Map;Ljava/util/Map;)V */
    public static void initialize$2(Object self, Object tags, Object extras) throws Throwable {
        Object o0 = null;
        o0 = "tags";
        api.kotlin.jvm.internal.Intrinsics.f(tags, o0);
        o0 = "extras";
        api.kotlin.jvm.internal.Intrinsics.f(extras, o0);
        ((api.java.lang.Object) self).$init();
        ((api.w2.BeforeSendData) self).tags = tags;
        ((api.w2.BeforeSendData) self).extras = extras;
        return;
    }

    /** <init>(Ljava/util/Map;Ljava/util/Map;ILkotlin/jvm/internal/h;)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        int iA4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA4 = arg3 & 1;
                    if (iA4 == 0) { block = 2; continue; }
                case 1:
                    arg1 = api.n6.L.h();
                case 2:
                    arg3 = arg3 & 2;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    arg2 = api.n6.L.h();
                case 4:
                    ((api.w2.BeforeSendData) self).$init(arg1, arg2);
                    return;
            }
        }
    }

    /** a()Ljava/util/Map; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w2.BeforeSendData) self).extras;
        return o0;
    }

    /** b()Ljava/util/Map; */
    public static Object getTags(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.w2.BeforeSendData) self).tags;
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
                    i1 = (other instanceof api.w2.BeforeSendData ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.w2.BeforeSendData.class);
                    o1 = ((api.w2.BeforeSendData) self).tags;
                    o3 = ((api.w2.BeforeSendData) other).tags;
                    i1 = api.kotlin.jvm.internal.Intrinsics.a(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.w2.BeforeSendData) self).extras;
                    other = ((api.w2.BeforeSendData) other).extras;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.a(o1, other);
                    if (iA1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.w2.BeforeSendData) self).tags;
        i0 = ((api.java.lang.Object) o0).$hashCode();
        i0 = i0 * 31;
        o1 = ((api.w2.BeforeSendData) self).extras;
        i1 = ((api.java.lang.Object) o1).$hashCode();
        i0 = i0 + i1;
        return i0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.w2.BeforeSendData) self).tags;
        o1 = ((api.w2.BeforeSendData) self).extras;
        o2 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o2).$init();
        o3 = "BeforeSendData(tags=";
        ((api.java.lang.StringBuilder) o2).append(o3);
        ((api.java.lang.StringBuilder) o2).append$2(o0);
        o0 = ", extras=";
        ((api.java.lang.StringBuilder) o2).append(o0);
        ((api.java.lang.StringBuilder) o2).append$2(o1);
        o0 = ")";
        ((api.java.lang.StringBuilder) o2).append(o0);
        o0 = ((api.java.lang.StringBuilder) o2).$toString();
        return o0;
    }
}
