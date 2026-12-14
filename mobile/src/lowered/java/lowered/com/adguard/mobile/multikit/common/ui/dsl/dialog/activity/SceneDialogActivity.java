package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity */
public final class SceneDialogActivity {
    /** LC3/a; */
    public static Object A;
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/activity/SceneDialogActivity$b; */
    public static Object z;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$b.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$b) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity.z = o0;
        o0 = api.C3.a.$allocate();
        o1 = api.C3.q.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity.class;
        o2 = api.kotlin.jvm.internal.H.b(o2);
        o1 = ((api.C3.q) o1).b(o2);
        ((api.C3.a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity.A = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$a.e;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).$init(o0);
        return;
    }

    /** V()I */
    public static int V(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.i3.g.v;
        return i0;
    }

    /** X()V */
    public static void X(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
        o0 = bridge.Runtime.cast(o0, api.I4.k.class);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).U();
        ((api.I4.k) o0).x(o1, self);
        return;
    }

    /** a()V */
    public static void a(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
        o0 = bridge.Runtime.cast(o0, api.I4.k.class);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).U();
        ((api.I4.k) o0).x(o1, self);
        return;
    }

    /** a0()V */
    public static void a0(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
        o0 = bridge.Runtime.cast(o0, api.I4.k.class);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).U();
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$d) o2).$init(self);
        ((api.I4.k) o0).C(o1, self, o2);
        return;
    }

    /** dismiss()V */
    public static void dismiss(Object self) throws Throwable {
        Object o0 = null, o3 = null, o5 = null;
        int i4 = 0, i5 = 0;
        long l1 = 0L;
        o3 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$c.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$c) o3).$init(self);
        i4 = 1;
        i5 = 0;
        o5 = null;
        l1 = 0L;
        o0 = self;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.P(o0, l1, o3, i4, o5);
        return;
    }

    /** e(I)V */
    public static void e(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
        o0 = bridge.Runtime.cast(o0, api.I4.k.class);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).U();
        ((api.I4.k) o0).A(o1, self, arg1);
        return;
    }

    /** h(I)V */
    public static void h(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = api.g5.b.a;
        ((api.g5.b) o0).g(self, arg1);
        return;
    }

    /** h0(Landroid/content/Intent;)Z */
    public static int h0(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "intent";
                    api.kotlin.jvm.internal.p.g(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
                    o0 = bridge.Runtime.cast(o0, api.I4.k.class);
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$e) o1).$init(self);
                    ((api.I4.k) o0).F(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
                    o0 = bridge.Runtime.cast(o0, api.I4.k.class);
                    i0 = ((api.I4.k) o0).i();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    return iA1;
                case 2:
                    o0 = "timestamp";
                    l1 = -1L;
                    l3 = ((api.android.content.Intent) arg1).getLongExtra(o0, l1);
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity.A;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Dialog Confirmation code is ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append(l3);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.a) o0).debug(o5);
                    o5 = "scenes";
                    o5 = ((api.android.content.Intent) arg1).getSerializableExtra(o5);
                    i6 = (o5 instanceof api.java.util.ArrayList ? 1 : 0);
                    i7 = 0;
                    o7 = null;
                    if (i6 == 0) { block = 4; continue; }
                case 3:
                    o5 = bridge.Runtime.cast(o5, api.java.util.ArrayList.class);
                    block = 5; continue;
                case 4:
                    o5 = o7;
                case 5:
                    if (o5 == null) { block = 7; continue; }
                case 6:
                    o7 = api.D4.b.$allocate();
                    ((api.D4.b) o7).$init(o5);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Requested dialog scenes are ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o7);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.C3.a) o0).debug(o5);
                case 7:
                    i0 = Long.compare(l3, l1);
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    if (o7 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
                    o0 = bridge.Runtime.cast(o0, api.I4.k.class);
                    o1 = "dialog_name";
                    arg1 = ((api.android.content.Intent) arg1).getStringExtra(o1);
                    ((api.I4.a) o0).j(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
                    arg1 = bridge.Runtime.cast(arg1, api.I4.k.class);
                    ((api.I4.k) arg1).E(l3, o7, self);
                case 10:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).W();
                    arg1 = bridge.Runtime.cast(arg1, api.I4.k.class);
                    iA1 = ((api.I4.k) arg1).i();
                    return iA1;
            }
        }
    }
}
