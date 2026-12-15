package lowered.A2;

/** TransitiveWarningBundle.kt (A2.a) */
public final class TransitiveWarningBundle {
    /** Ljava/lang/CharSequence; */
    public Object snackMessage;
    /** Ljava/lang/CharSequence; */
    public Object snackActionText;
    /** Lkotlin/jvm/functions/Function1; */
    public Object snackButtonActionWithView;
    /** Lkotlin/jvm/functions/Function1; */
    public Object snackActionWithView;
    /** Lt7/a; */
    public Object transitiveRestriction;
    /** Lt7/a; */
    public Object onClose;
    /** Lt7/a; */
    public Object onShow;
    public int startIcon;
    public boolean showSnackOnlyOnce;
    public int duration;

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZI)V */
    public static void initialize(Object self, Object snackMessage, Object snackActionText, Object snackButtonActionWithView, Object snackActionWithView, Object transitiveRestriction, Object onClose, Object onShow, int startIcon, int showSnackOnlyOnce, int duration) throws Throwable {
        Object o0 = null;
        o0 = "snackActionWithView";
        api.kotlin.jvm.internal.Intrinsics.g(snackActionWithView, o0);
        o0 = "transitiveRestriction";
        api.kotlin.jvm.internal.Intrinsics.g(transitiveRestriction, o0);
        ((api.java.lang.Object) self).$init();
        ((api.A2.TransitiveWarningBundle) self).snackMessage = snackMessage;
        ((api.A2.TransitiveWarningBundle) self).snackActionText = snackActionText;
        ((api.A2.TransitiveWarningBundle) self).snackButtonActionWithView = snackButtonActionWithView;
        ((api.A2.TransitiveWarningBundle) self).snackActionWithView = snackActionWithView;
        ((api.A2.TransitiveWarningBundle) self).transitiveRestriction = transitiveRestriction;
        ((api.A2.TransitiveWarningBundle) self).onClose = onClose;
        ((api.A2.TransitiveWarningBundle) self).onShow = onShow;
        ((api.A2.TransitiveWarningBundle) self).startIcon = startIcon;
        ((api.A2.TransitiveWarningBundle) self).showSnackOnlyOnce = showSnackOnlyOnce;
        ((api.A2.TransitiveWarningBundle) self).duration = duration;
        return;
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 32;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o9 = o2;
                    block = 3; continue;
                case 2:
                    o9 = arg6;
                case 3:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o10 = o2;
                    block = 6; continue;
                case 5:
                    o10 = arg7;
                case 6:
                    i1 = i0 & 128;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i11 = i2;
                    block = 9; continue;
                case 8:
                    i11 = arg8;
                case 9:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i12 = i2;
                    block = 12; continue;
                case 11:
                    i12 = arg9;
                case 12:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = -2;
                    i13 = i0;
                    block = 15; continue;
                case 14:
                    i13 = arg10;
                case 15:
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    ((api.A2.TransitiveWarningBundle) o3).$init(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13);
                    return;
            }
        }
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZI)V */
    public static void initialize$3(Object self, Object snackMessage, Object snackActionText, Object snackButtonAction, Object snackAction, Object transitiveRestriction, Object onClose, Object onShow, int startIcon, int showSnackOnlyOnce, int duration) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null;
        int i10 = 0, i11 = 0, i12 = 0;
        o0 = snackAction;
        o1 = "snackAction";
        api.kotlin.jvm.internal.Intrinsics.g(o0, o1);
        o1 = "transitiveRestriction";
        o7 = transitiveRestriction;
        api.kotlin.jvm.internal.Intrinsics.g(o7, o1);
        o5 = api.A2.TransitiveWarningBundle$a.$allocate();
        o1 = snackButtonAction;
        ((api.A2.TransitiveWarningBundle$a) o5).$init(o1);
        o6 = api.A2.TransitiveWarningBundle$b.$allocate();
        ((api.A2.TransitiveWarningBundle$b) o6).$init(o0);
        o2 = self;
        o3 = snackMessage;
        o4 = snackActionText;
        o8 = onClose;
        o9 = onShow;
        i10 = startIcon;
        i11 = showSnackOnlyOnce;
        i12 = duration;
        ((api.A2.TransitiveWarningBundle) o2).$init(o3, o4, o5, o6, o7, o8, o9, i10, i11, i12);
        return;
    }

    /** <init>(Ljava/lang/CharSequence;Ljava/lang/CharSequence;Lt7/a;Lt7/a;Lt7/a;Lt7/a;Lt7/a;IZIILkotlin/jvm/internal/h;)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, Object arg3, Object arg4, Object arg5, Object arg6, Object arg7, int arg8, int arg9, int arg10, int arg11, Object arg12) throws Throwable {
        Object o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null;
        int i0 = 0, i1 = 0, i2 = 0, i11 = 0, i12 = 0, i13 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg11;
                    i1 = i0 & 32;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o9 = o2;
                    block = 3; continue;
                case 2:
                    o9 = arg6;
                case 3:
                    i1 = i0 & 64;
                    if (i1 == 0) { block = 5; continue; }
                case 4:
                    o10 = o2;
                    block = 6; continue;
                case 5:
                    o10 = arg7;
                case 6:
                    i1 = i0 & 128;
                    i2 = 0;
                    o2 = null;
                    if (i1 == 0) { block = 8; continue; }
                case 7:
                    i11 = i2;
                    block = 9; continue;
                case 8:
                    i11 = arg8;
                case 9:
                    i1 = i0 & 256;
                    if (i1 == 0) { block = 11; continue; }
                case 10:
                    i12 = i2;
                    block = 12; continue;
                case 11:
                    i12 = arg9;
                case 12:
                    i0 = i0 & 512;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    i0 = -2;
                    i13 = i0;
                    block = 15; continue;
                case 14:
                    i13 = arg10;
                case 15:
                    o3 = self;
                    o4 = arg1;
                    o5 = arg2;
                    o6 = arg3;
                    o7 = arg4;
                    o8 = arg5;
                    ((api.A2.TransitiveWarningBundle) o3).$init$2(o4, o5, o6, o7, o8, o9, o10, i11, i12, i13);
                    return;
            }
        }
    }

    /** a()I */
    public static int getDuration(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A2.TransitiveWarningBundle) self).duration;
        return i0;
    }

    /** b()Lt7/a; */
    public static Object getOnClose(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.TransitiveWarningBundle) self).onClose;
        return o0;
    }

    /** c()Lt7/a; */
    public static Object getOnShow(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.TransitiveWarningBundle) self).onShow;
        return o0;
    }

    /** d()Z */
    public static int getShowSnackOnlyOnce(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A2.TransitiveWarningBundle) self).showSnackOnlyOnce;
        return i0;
    }

    /** e()Ljava/lang/CharSequence; */
    public static Object getSnackActionText(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.TransitiveWarningBundle) self).snackActionText;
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
                    if (other == null) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.lang.Object) other).$getClass();
                    block = 5; continue;
                case 4:
                    i1 = 0;
                    o1 = null;
                case 5:
                    o2 = api.A2.TransitiveWarningBundle.class;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o2, o1);
                    i2 = 0;
                    o2 = null;
                    if (i1 != 0) { block = 7; continue; }
                case 6:
                    return i2;
                case 7:
                    o1 = "null cannot be cast to non-null type com.adguard.android.ui.support.transitive_warning.TransitiveWarningBundle";
                    api.kotlin.jvm.internal.Intrinsics.e(other, o1);
                    other = bridge.Runtime.cast(other, api.A2.TransitiveWarningBundle.class);
                    o1 = ((api.A2.TransitiveWarningBundle) self).snackMessage;
                    o3 = ((api.A2.TransitiveWarningBundle) other).snackMessage;
                    i1 = api.kotlin.jvm.internal.Intrinsics.b(o1, o3);
                    if (i1 == 0) { block = 10; continue; }
                case 8:
                    o1 = ((api.A2.TransitiveWarningBundle) self).snackActionText;
                    other = ((api.A2.TransitiveWarningBundle) other).snackActionText;
                    iA1 = api.kotlin.jvm.internal.Intrinsics.b(o1, other);
                    if (iA1 == 0) { block = 10; continue; }
                case 9:
                    return i0;
                case 10:
                    return i2;
            }
        }
    }

    /** f()Lkotlin/jvm/functions/Function1; */
    public static Object getSnackActionWithView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.TransitiveWarningBundle) self).snackActionWithView;
        return o0;
    }

    /** g()Lkotlin/jvm/functions/Function1; */
    public static Object getSnackButtonActionWithView(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.TransitiveWarningBundle) self).snackButtonActionWithView;
        return o0;
    }

    /** h()Ljava/lang/CharSequence; */
    public static Object getSnackMessage(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.TransitiveWarningBundle) self).snackMessage;
        return o0;
    }

    /** hashCode()I */
    public static int $hashCode(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.A2.TransitiveWarningBundle) self).snackMessage;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.java.lang.Object) o0).$hashCode();
                    block = 3; continue;
                case 2:
                    i0 = i1;
                case 3:
                    i0 = i0 * 31;
                    o2 = ((api.A2.TransitiveWarningBundle) self).snackActionText;
                    if (o2 == null) { block = 5; continue; }
                case 4:
                    i1 = ((api.java.lang.Object) o2).$hashCode();
                case 5:
                    i0 = i0 + i1;
                    return i0;
            }
        }
    }

    /** i()I */
    public static int getStartIcon(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.A2.TransitiveWarningBundle) self).startIcon;
        return i0;
    }

    /** j()Lt7/a; */
    public static Object getTransitiveRestriction(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.A2.TransitiveWarningBundle) self).transitiveRestriction;
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o10 = null, o11 = null;
        int i7 = 0, i8 = 0, i9 = 0;
        o0 = ((api.A2.TransitiveWarningBundle) self).snackMessage;
        o1 = ((api.A2.TransitiveWarningBundle) self).snackActionText;
        o2 = ((api.A2.TransitiveWarningBundle) self).snackButtonActionWithView;
        o3 = ((api.A2.TransitiveWarningBundle) self).snackActionWithView;
        o4 = ((api.A2.TransitiveWarningBundle) self).transitiveRestriction;
        o5 = ((api.A2.TransitiveWarningBundle) self).onClose;
        o6 = ((api.A2.TransitiveWarningBundle) self).onShow;
        i7 = ((api.A2.TransitiveWarningBundle) self).startIcon;
        i8 = ((api.A2.TransitiveWarningBundle) self).showSnackOnlyOnce;
        i9 = ((api.A2.TransitiveWarningBundle) self).duration;
        o10 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o10).$init();
        o11 = "TransitiveWarningBundle(snackMessage=";
        ((api.java.lang.StringBuilder) o10).append(o11);
        ((api.java.lang.StringBuilder) o10).append$2(o0);
        o0 = ", snackActionText=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o1);
        o0 = ", snackButtonActionWithView=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o2);
        o0 = ", snackActionWithView=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o3);
        o0 = ", transitiveRestriction=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o4);
        o0 = ", onClose=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o5);
        o0 = ", onShow=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(o6);
        o0 = ", startIcon=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(i7);
        o0 = ", showSnackOnlyOnce=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append$2(i8);
        o0 = ", duration=";
        ((api.java.lang.StringBuilder) o10).append(o0);
        ((api.java.lang.StringBuilder) o10).append(i9);
        o0 = ")";
        ((api.java.lang.StringBuilder) o10).append(o0);
        o0 = ((api.java.lang.StringBuilder) o10).$toString();
        return o0;
    }
}
