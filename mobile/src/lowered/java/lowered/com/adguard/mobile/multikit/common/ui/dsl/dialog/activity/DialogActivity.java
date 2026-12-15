package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** DialogActivity.kt (com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity) */
public final class DialogActivity {
    /** LC3/a; */
    public static Object A;
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/DialogActivity$b; */
    public static Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$b) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity.z = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity.A = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$a.e;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).$init(o0);
        return;
    }

    /** V()I */
    public static int V(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
        o0 = bridge.Runtime.cast(o0, api.I4.DialogViewModel$g.class);
        o0 = ((api.I4.DialogViewModel$g) o0).getInflater();
        i0 = ((api.A4.DialogInflater) o0).i();
        return i0;
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity) self).dismiss();
        return;
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
        o0 = bridge.Runtime.cast(o0, api.I4.DialogViewModel$g.class);
        o0 = ((api.I4.DialogViewModel$g) o0).getInflater();
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getDialogLayout();
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$d) o2).$init(self);
        o3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$e.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$e) o3).$init(self);
        ((api.A4.DialogInflater) o0).t(o1, self, o2, o3);
        return;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i4 = 0, i5 = 0;
        long l1 = 0L;
        o3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$c) o3).$init(self);
        i4 = 1;
        i5 = 0;
        o5 = null;
        l1 = 0L;
        o0 = self;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity.P(o0, l1, o3, i4, o5);
        return;
    }

    /** h0(Landroid/content/Intent;)Z */
    public static int h0(Object self, Object intent) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i7 = 0, i8 = 0, iA1 = 0;
        long l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "intent";
                    api.kotlin.jvm.internal.Intrinsics.g(intent, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    o0 = bridge.Runtime.cast(o0, api.I4.DialogViewModel$g.class);
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$f.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity$f) o1).$init(self);
                    ((api.I4.DialogViewModel$g) o0).r(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    o0 = bridge.Runtime.cast(o0, api.I4.DialogViewModel$g.class);
                    i0 = ((api.I4.DialogViewModel$g) o0).i();
                    i1 = 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = "timestamp";
                    l2 = -1L;
                    l4 = ((api.android.content.Intent) intent).getLongExtra(o0, l2);
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.DialogActivity.A;
                    o6 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o6).$init();
                    o7 = "Dialog Confirmation code is ";
                    ((api.java.lang.StringBuilder) o6).append(o7);
                    ((api.java.lang.StringBuilder) o6).append(l4);
                    o6 = ((api.java.lang.StringBuilder) o6).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o6);
                    o6 = "dialog_type";
                    o6 = ((api.android.content.Intent) intent).getSerializableExtra(o6);
                    i7 = (o6 instanceof api.y4.DialogType ? 1 : 0);
                    i8 = 0;
                    o8 = null;
                    if (i7 == 0) { block = 4; continue; }
                case 3:
                    o6 = bridge.Runtime.cast(o6, api.y4.DialogType.class);
                    block = 5; continue;
                case 4:
                    o6 = o8;
                case 5:
                    if (o6 == null) { block = 7; continue; }
                case 6:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    o8 = "Requested dialog type is ";
                    ((api.java.lang.StringBuilder) o7).append(o8);
                    ((api.java.lang.StringBuilder) o7).append$2(o6);
                    o7 = ((api.java.lang.StringBuilder) o7).$toString();
                    ((api.C3.AsyncLoggerDecorator) o0).debug(o7);
                    o8 = o6;
                case 7:
                    i0 = Long.compare(l4, l2);
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    if (o8 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    o0 = bridge.Runtime.cast(o0, api.I4.DialogViewModel$g.class);
                    o2 = "dialog_name";
                    intent = ((api.android.content.Intent) intent).getStringExtra(o2);
                    ((api.I4.AbstractDialogViewModel) o0).j(intent);
                    intent = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    intent = bridge.Runtime.cast(intent, api.I4.DialogViewModel$g.class);
                    ((api.I4.DialogViewModel$g) intent).q(l4, o8, self);
                    return i1;
                case 10:
                    intent = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.AbstractDialogActivity) self).getViewModel();
                    intent = bridge.Runtime.cast(intent, api.I4.DialogViewModel$g.class);
                    iA1 = ((api.I4.DialogViewModel$g) intent).i();
                    return iA1;
            }
        }
    }
}
