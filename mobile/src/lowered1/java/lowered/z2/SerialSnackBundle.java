package lowered.z2;

/** SerialSnackBundle.kt (z2.a) */
public final class SerialSnackBundle {
    /** Ljava/lang/CharSequence; */
    public Object snackMessage;
    /** Ljava/lang/CharSequence; */
    public Object snackActionText;
    /** Lt7/a; */
    public Object snackAction;
    /** Lt7/a; */
    public Object snackMessageAction;
    /** Lt7/a; */
    public Object onDismissSwipe;
    /** Lt7/a; */
    public Object onDismiss;
    /** Lt7/a; */
    public Object onShow;
    /** Lt7/a; */
    public Object shouldShowSnack;

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;)V */
    public static void initialize(Object self, Object snackMessage, Object snackActionText, Object snackAction, Object snackMessageAction, Object onDismissSwipe, Object onDismiss, Object onShow, Object shouldShowSnack) throws Throwable {
        Object o0 = null;
        o0 = "snackAction";
        api.kotlin.jvm.internal.Intrinsics.g(snackAction, o0);
        o0 = "onDismissSwipe";
        api.kotlin.jvm.internal.Intrinsics.g(onDismissSwipe, o0);
        o0 = "onDismiss";
        api.kotlin.jvm.internal.Intrinsics.g(onDismiss, o0);
        o0 = "shouldShowSnack";
        api.kotlin.jvm.internal.Intrinsics.g(shouldShowSnack, o0);
        ((api.java.lang.Object) self).$init();
        ((api.z2.SerialSnackBundle) self).snackMessage = snackMessage;
        ((api.z2.SerialSnackBundle) self).snackActionText = snackActionText;
        ((api.z2.SerialSnackBundle) self).snackAction = snackAction;
        ((api.z2.SerialSnackBundle) self).snackMessageAction = snackMessageAction;
        ((api.z2.SerialSnackBundle) self).onDismissSwipe = onDismissSwipe;
        ((api.z2.SerialSnackBundle) self).onDismiss = onDismiss;
        ((api.z2.SerialSnackBundle) self).onShow = onShow;
        ((api.z2.SerialSnackBundle) self).shouldShowSnack = shouldShowSnack;
        return;
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;ILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, Object arg8, int arg9, Object arg10) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg9 & 8;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o6 = o1;
                    block = 3; continue;
                case 2:
                    o6 = arg4;
                case 3:
                    i0 = arg9 & 64;
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o9 = o1;
                    block = 6; continue;
                case 5:
                    o9 = arg7;
                case 6:
                    o2 = self;
                    o3 = arg1;
                    o4 = arg2;
                    o5 = arg3;
                    o7 = arg5;
                    o8 = arg6;
                    o10 = arg8;
                    ((api.z2.SerialSnackBundle) o2).$init(o3, o4, o5, o6, o7, o8, o9, o10);
                    return;
            }
        }
    }

    /** a()Lt7/a; */
    public static Object getOnDismiss(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).onDismiss;
        return o0;
    }

    /** b()Lt7/a; */
    public static Object getOnDismissSwipe(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).onDismissSwipe;
        return o0;
    }

    /** c()Lt7/a; */
    public static Object getOnShow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).onShow;
        return o0;
    }

    /** d()Lt7/a; */
    public static Object getShouldShowSnack(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).shouldShowSnack;
        return o0;
    }

    /** e()Lt7/a; */
    public static Object getSnackAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).snackAction;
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
                    i1 = (other instanceof api.z2.SerialSnackBundle ? 1 : 0);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    other = bridge.Runtime.cast(other, api.z2.SerialSnackBundle.class);
                    o1 = ((api.z2.SerialSnackBundle) self).snackMessage;
                    o3 = ((api.z2.SerialSnackBundle) other).snackMessage;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    o1 = ((api.z2.SerialSnackBundle) self).snackActionText;
                    o3 = ((api.z2.SerialSnackBundle) other).snackActionText;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 8; continue; }
                case 7:
                    return i2;
                case 8:
                    o1 = ((api.z2.SerialSnackBundle) self).snackAction;
                    o3 = ((api.z2.SerialSnackBundle) other).snackAction;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    o1 = ((api.z2.SerialSnackBundle) self).snackMessageAction;
                    o3 = ((api.z2.SerialSnackBundle) other).snackMessageAction;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 12; continue; }
                case 11:
                    return i2;
                case 12:
                    o1 = ((api.z2.SerialSnackBundle) self).onDismissSwipe;
                    o3 = ((api.z2.SerialSnackBundle) other).onDismissSwipe;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 14; continue; }
                case 13:
                    return i2;
                case 14:
                    o1 = ((api.z2.SerialSnackBundle) self).onDismiss;
                    o3 = ((api.z2.SerialSnackBundle) other).onDismiss;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 16; continue; }
                case 15:
                    return i2;
                case 16:
                    o1 = ((api.z2.SerialSnackBundle) self).onShow;
                    o3 = ((api.z2.SerialSnackBundle) other).onShow;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 != 0) { block = 18; continue; }
                case 17:
                    return i2;
                case 18:
                    o1 = ((api.z2.SerialSnackBundle) self).shouldShowSnack;
                    other = ((api.z2.SerialSnackBundle) other).shouldShowSnack;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i0;
            }
        }
    }

    /** f()Ljava/lang/CharSequence; */
    public static Object getSnackActionText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).snackActionText;
        return o0;
    }

    /** g()Ljava/lang/CharSequence; */
    public static Object getSnackMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).snackMessage;
        return o0;
    }

    /** h()Lt7/a; */
    public static Object getSnackMessageAction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.z2.SerialSnackBundle) self).snackMessageAction;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.z2.SerialSnackBundle) self).snackMessage;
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
                    o2 = ((api.z2.SerialSnackBundle) self).snackActionText;
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    i2 = i1;
                    block = 6; continue;
                case 5:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 6:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.SerialSnackBundle) self).snackAction;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.SerialSnackBundle) self).snackMessageAction;
                    if (o2 != null) { block = 8; continue; }
                case 7:
                    i2 = i1;
                    block = 9; continue;
                case 8:
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                case 9:
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.SerialSnackBundle) self).onDismissSwipe;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.SerialSnackBundle) self).onDismiss;
                    i2 = ((api.java.lang.Object) o2).$hashCode();
                    i0 = i0 + i2;
                    i0 = i0 * 31;
                    o2 = ((api.z2.SerialSnackBundle) self).onShow;
                    if (o2 != null) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 12:
                    i0 = i0 + i1;
                    i0 = i0 * 31;
                    o1 = ((api.z2.SerialSnackBundle) self).shouldShowSnack;
                    i1 = ((api.java.lang.Object) o1).$hashCode();
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        o0 = ((api.z2.SerialSnackBundle) self).snackMessage;
        o1 = ((api.z2.SerialSnackBundle) self).snackActionText;
        o2 = ((api.z2.SerialSnackBundle) self).snackAction;
        o3 = ((api.z2.SerialSnackBundle) self).snackMessageAction;
        o4 = ((api.z2.SerialSnackBundle) self).onDismissSwipe;
        o5 = ((api.z2.SerialSnackBundle) self).onDismiss;
        o6 = ((api.z2.SerialSnackBundle) self).onShow;
        o7 = ((api.z2.SerialSnackBundle) self).shouldShowSnack;
        o8 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o8).$init();
        o9 = "SerialSnackBundle(snackMessage=";
        ((api.java.lang.StringBuilder) o8).append(o9);
        ((api.java.lang.StringBuilder) o8).append$2(o0);
        o0 = ", snackActionText=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o1);
        o0 = ", snackAction=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o2);
        o0 = ", snackMessageAction=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o3);
        o0 = ", onDismissSwipe=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o4);
        o0 = ", onDismiss=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o5);
        o0 = ", onShow=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o6);
        o0 = ", shouldShowSnack=";
        ((api.java.lang.StringBuilder) o8).append(o0);
        ((api.java.lang.StringBuilder) o8).append$2(o7);
        o0 = ")";
        ((api.java.lang.StringBuilder) o8).append(o0);
        o0 = ((api.java.lang.StringBuilder) o8).$toString();
        return o0;
    }
}
