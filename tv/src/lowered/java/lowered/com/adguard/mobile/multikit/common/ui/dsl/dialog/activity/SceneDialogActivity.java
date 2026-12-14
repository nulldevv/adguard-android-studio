package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity;

/** com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity */
public final class SceneDialogActivity {
    /** LF2/a; */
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
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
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

    /** N()I */
    public static int N(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.l2.f.g;
        return i0;
    }

    /** P()V */
    public static void P(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
        o0 = bridge.Runtime.cast(o0, api.I3.k.class);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).M();
        ((api.I3.k) o0).x(o1, self);
        return;
    }

    /** S()V */
    public static void S(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
        o0 = bridge.Runtime.cast(o0, api.I3.k.class);
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).M();
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$d.$allocate();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$d) o2).$init(self);
        ((api.I3.k) o0).C(o1, self, o2);
        return;
    }

    /** Z(Landroid/content/Intent;)Z */
    public static int Z(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i6 = 0, i7 = 0, iA1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "intent";
                    api.kotlin.jvm.internal.p.f(arg1, o0);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    o0 = bridge.Runtime.cast(o0, api.I3.k.class);
                    o1 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$e.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.SceneDialogActivity$e) o1).$init(self);
                    ((api.I3.k) o0).F(o1);
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    o0 = bridge.Runtime.cast(o0, api.I3.k.class);
                    i0 = ((api.I3.k) o0).i();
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
                    ((api.F2.a) o0).debug(o5);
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
                    o7 = api.E3.b.$allocate();
                    ((api.E3.b) o7).$init(o5);
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "Requested dialog scenes are ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o7);
                    o5 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.F2.a) o0).debug(o5);
                case 7:
                    i0 = Long.compare(l3, l1);
                    if (i0 == 0) { block = 10; continue; }
                case 8:
                    if (o7 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    o0 = bridge.Runtime.cast(o0, api.I3.k.class);
                    o1 = "dialog_name";
                    arg1 = ((api.android.content.Intent) arg1).getStringExtra(o1);
                    ((api.I3.a) o0).j(arg1);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    arg1 = bridge.Runtime.cast(arg1, api.I3.k.class);
                    ((api.I3.k) arg1).E(l3, o7, self);
                case 10:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a) self).O();
                    arg1 = bridge.Runtime.cast(arg1, api.I3.k.class);
                    iA1 = ((api.I3.k) arg1).i();
                    return iA1;
            }
        }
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
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.activity.a.H(o0, l1, o3, i4, o5);
        return;
    }
}
