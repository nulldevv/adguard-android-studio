package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity */
public final class TvDialogBackgroundActivity {
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity$a; */
    public static Object u;
    /** LF2/a; */
    public static Object v;
    public static int w;
    /** Lm6/g; */
    public Object q;
    /** Landroid/view/ViewGroup; */
    public Object r;
    public long s;
    /** Ljava/util/ArrayList; */
    public Object t;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.u = o0;
        o0 = api.F2.a.$allocate();
        o1 = api.F2.q.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.class;
        o2 = api.kotlin.jvm.internal.G.b(o2);
        o1 = ((api.F2.q) o1).b(o2);
        ((api.F2.a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.v = o0;
        i0 = api.l2.b.Z;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.w = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Q3.d) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).q = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).t = o0;
        return;
    }

    /** A(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity;LH3/a;)V */
    public static void A(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) arg1).C(arg2);
        return;
    }

    /** B(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity;LH3/c;)V */
    public static void B(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) arg1).D(arg2);
        return;
    }

    /** E()Z */
    public static int E(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.TypedValue.$allocate();
                    ((api.android.util.TypedValue) o0).$init();
                    o1 = ((api.android.content.Context) self).getApplicationContext();
                    o1 = ((api.android.content.Context) o1).getTheme();
                    i2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.w;
                    i3 = 1;
                    i1 = ((api.android.content.res.Resources$Theme) o1).resolveAttribute(i2, o0, i3);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.android.util.TypedValue) o0).data;
                    ((api.androidx.appcompat.app.AppCompatActivity) self).setTheme(i0);
                    return i3;
                case 2:
                    o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.v;
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    o3 = "Can\'t resolve the ";
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    ((api.java.lang.StringBuilder) o1).append(i2);
                    o2 = " attribute, finish and return";
                    ((api.java.lang.StringBuilder) o1).append(o2);
                    o1 = ((api.java.lang.StringBuilder) o1).$toString();
                    ((api.F2.a) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** u()Lp2/e; */
    public static Object u(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).q;
        o0 = ((api.m6.g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.e.class);
        return o0;
    }

    /** C(LH3/a;)V */
    public static void C(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H3.a) arg1).a();
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).s;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).r;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 5:
                    ((api.android.app.Activity) self).finish();
                    return;
            }
        }
    }

    /** D(LH3/c;)V */
    public static void D(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H3.c) arg1).a();
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).s;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).r;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }

    /** k(Landroid/os/Bundle;)V */
    public static void k(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.d) self).$parent$k(arg1);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).E();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    arg1 = ((api.android.app.Activity) self).getIntent();
                    o0 = "timestamp";
                    l1 = 0L;
                    l0 = ((api.android.content.Intent) arg1).getLongExtra(o0, l1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).s = l0;
                    arg1 = ((api.android.app.Activity) self).getWindow();
                    o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    i1 = api.l2.b.Y;
                    i1 = api.B2.c.a(self, i1);
                    ((api.android.graphics.drawable.ColorDrawable) o0).$init(i1);
                    ((api.android.view.Window) arg1).setBackgroundDrawable(o0);
                    iA1 = api.l2.f.j;
                    ((api.Q3.d) self).setContentView(iA1);
                    iA1 = api.l2.e.i;
                    arg1 = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).r = arg1;
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).t;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).u();
                    o5 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$b) o5).$init(self);
                    o1 = api.H3.c.class;
                    o1 = api.kotlin.jvm.internal.G.b(o1);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    o0 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) arg1).add(o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).t;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).u();
                    o5 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c) o5).$init(self);
                    o1 = api.H3.a.class;
                    o1 = api.kotlin.jvm.internal.G.b(o1);
                    o0 = ((api.p2.e) o0).c(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) arg1).add(o0);
                    arg1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).r;
                    if (arg1 != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }

    /** onDestroy()V */
    public static void onDestroy(Object self) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i2 = 0, i3 = 0, i4 = 0;
        ((api.androidx.appcompat.app.AppCompatActivity) self).$parent$onDestroy();
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).u();
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).t;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.p2.e$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
