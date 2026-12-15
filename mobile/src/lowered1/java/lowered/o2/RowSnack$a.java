package lowered.o2;

/** RowSnack.kt (o2.r0$a) */
public final class RowSnack$a {
    public int messageRes;
    public int actionRes;
    /** Lo2/B0; */
    public Object messageRoute;
    /** Lo2/B0; */
    public Object actionRoute;
    /** Lo2/w0; */
    public Object actionRequest;

    /** <init>(IILo2/B0;Lo2/B0;Lo2/w0;)V */
    public static void initialize(Object self, int messageRes, int actionRes, Object messageRoute, Object actionRoute, Object actionRequest) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.o2.RowSnack) self).$init(o0);
        ((api.o2.RowSnack$a) self).messageRes = messageRes;
        ((api.o2.RowSnack$a) self).actionRes = actionRes;
        ((api.o2.RowSnack$a) self).messageRoute = messageRoute;
        ((api.o2.RowSnack$a) self).actionRoute = actionRoute;
        ((api.o2.RowSnack$a) self).actionRequest = actionRequest;
        return;
    }

    /** <init>(IILo2/B0;Lo2/B0;Lo2/w0;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, int arg1, int arg2, Object arg3, Object arg4, Object arg5, int arg6, Object arg7) throws Throwable {
        Object o0 = null, o1 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA3 = 0, iA7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA7 = arg6 & 4;
                    i0 = 0;
                    o0 = null;
                    if (iA7 == 0) { block = 2; continue; }
                case 1:
                    o4 = o0;
                    block = 3; continue;
                case 2:
                    o4 = arg3;
                case 3:
                    iA3 = arg6 & 8;
                    if (iA3 == 0) { block = 5; continue; }
                case 4:
                    o5 = o0;
                    block = 6; continue;
                case 5:
                    o5 = arg4;
                case 6:
                    iA3 = arg6 & 16;
                    if (iA3 == 0) { block = 8; continue; }
                case 7:
                    o6 = o0;
                    block = 9; continue;
                case 8:
                    o6 = arg5;
                case 9:
                    o1 = self;
                    i2 = arg1;
                    i3 = arg2;
                    ((api.o2.RowSnack$a) o1).$init(i2, i3, o4, o5, o6);
                    return;
            }
        }
    }

    /** a()Lo2/w0; */
    public static Object getActionRequest(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnack$a) self).actionRequest;
        return o0;
    }

    /** b()I */
    public static int getActionRes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.RowSnack$a) self).actionRes;
        return i0;
    }

    /** c()Lo2/B0; */
    public static Object getActionRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnack$a) self).actionRoute;
        return o0;
    }

    /** d()I */
    public static int getMessageRes(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.o2.RowSnack$a) self).messageRes;
        return i0;
    }

    /** e()Lo2/B0; */
    public static Object getMessageRoute(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.o2.RowSnack$a) self).messageRoute;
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
                    i1 = (other instanceof api.o2.RowSnack$a ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.o2.RowSnack$a.class);
                    i1 = ((api.o2.RowSnack$a) self).messageRes;
                    i3 = ((api.o2.RowSnack$a) other).messageRes;
                    if (i1 == i3) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i1 = ((api.o2.RowSnack$a) self).actionRes;
                    i3 = ((api.o2.RowSnack$a) other).actionRes;
                    if (i1 == i3) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.o2.RowSnack$a) self).messageRoute;
                    o3 = ((api.o2.RowSnack$a) other).messageRoute;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.o2.RowSnack$a) self).actionRoute;
                    o3 = ((api.o2.RowSnack$a) other).actionRoute;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.o2.RowSnack$a) self).actionRequest;
                    other = ((api.o2.RowSnack$a) other).actionRequest;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    return i0;
            }
        }
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.o2.RowSnack$a) self).messageRes;
                    i0 = api.java.lang.Integer.$hashCode(i0);
                    i0 = i0 * 31;
                    i1 = ((api.o2.RowSnack$a) self).actionRes;
                    i1 = api.java.lang.Integer.$hashCode(i1);
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.RowSnack$a) self).messageRoute;
                    i2 = 0;
                    o2 = null;
                    if (o1 != null) { block = 2; continue; }
                case 1:
                    i1 = i2;
                    block = 3; continue;
                case 2:
                    i1 = ((api.o2.SettingRoute) o1).$hashCode();
                case 3:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.RowSnack$a) self).actionRoute;
                    if (o1 != null) { block = 5; continue; }
                case 4:
                    i1 = i2;
                    block = 6; continue;
                case 5:
                    i1 = ((api.o2.SettingRoute) o1).$hashCode();
                case 6:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.o2.RowSnack$a) self).actionRequest;
                    if (o1 != null) { block = 8; continue; }
                case 7:
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o1).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0;
        i0 = ((api.o2.RowSnack$a) self).messageRes;
        i1 = ((api.o2.RowSnack$a) self).actionRes;
        o2 = ((api.o2.RowSnack$a) self).messageRoute;
        o3 = ((api.o2.RowSnack$a) self).actionRoute;
        o4 = ((api.o2.RowSnack$a) self).actionRequest;
        o5 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o5).$init();
        o6 = "Action(messageRes=";
        ((api.java.lang.StringBuilder) o5).append(o6);
        ((api.java.lang.StringBuilder) o5).append(i0);
        o0 = ", actionRes=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append(i1);
        o0 = ", messageRoute=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o2);
        o0 = ", actionRoute=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o3);
        o0 = ", actionRequest=";
        ((api.java.lang.StringBuilder) o5).append(o0);
        ((api.java.lang.StringBuilder) o5).append$2(o4);
        o0 = ")";
        ((api.java.lang.StringBuilder) o5).append(o0);
        o0 = ((api.java.lang.StringBuilder) o5).$toString();
        return o0;
    }
}
