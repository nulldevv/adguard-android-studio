package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** TvDialogBackgroundActivity.kt (com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) */
public final class TvDialogBackgroundActivity {
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity$a; */
    public static Object u;
    /** LC3/a; */
    public static Object v;
    public static int w;
    /** Le7/g; */
    public Object bus;
    /** Landroid/view/ViewGroup; */
    public Object dialogContainer;
    public long code;
    /** Ljava/util/ArrayList; */
    public Object subscriptions;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$a.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$a) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.u = o0;
        o0 = api.C3.AsyncLoggerDecorator.$allocate();
        o1 = api.C3.LoggerFactory.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.C3.LoggerFactory) o1).b(o2);
        ((api.C3.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.v = o0;
        i0 = api.i3.b.j0;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.w = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.T4.SymbioticActivity) self).$init();
        o0 = api.v3.d.a;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d) o0).$init(o1);
        o0 = api.e7.h.b(o0);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).bus = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).subscriptions = o0;
        return;
    }

    /** B()Lm3/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).bus;
        o0 = ((api.e7.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.m3.Bus$e.class);
        return o0;
    }

    /** I(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity;LH4/a;)V */
    public static void I(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) arg1).K(arg2);
        return;
    }

    /** J(Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity;LH4/c;)V */
    public static void J(Object arg1, Object arg2) throws Throwable {
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) arg1).L(arg2);
        return;
    }

    /** M()Z */
    public static int M(Object self) throws Throwable {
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
                    ((api.C3.AsyncLoggerDecorator) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** K(LH4/a;)V */
    public static void K(Object self, Object event) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H4.TvDialogCloseEvent) event).a();
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).code;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    event = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).dialogContainer;
                    if (event != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 8;
                    ((api.android.view.View) event).setVisibility(i0);
                case 5:
                    ((api.android.app.Activity) self).finish();
                    return;
            }
        }
    }

    /** L(LH4/c;)V */
    public static void L(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H4.TvDialogOpenAnimationFinishedEvent) event).a();
                    l2 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).code;
                    iA1 = Long.compare(l0, l2);
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    event = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).dialogContainer;
                    if (event != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) event).setVisibility(i0);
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
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).getBus();
        o1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).subscriptions;
        i2 = 2;
        i3 = 0;
        o3 = null;
        i4 = 0;
        o4 = null;
        api.m3.Bus$a.c(o0, o1, i4, i2, o3);
        return;
    }

    /** r(Landroid/os/Bundle;)V */
    public static void r(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.T4.SymbioticActivity) self).$parent$r(savedInstanceState);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).M();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.android.app.Activity) self).finish();
                    return;
                case 2:
                    savedInstanceState = ((api.android.app.Activity) self).getIntent();
                    o0 = "timestamp";
                    l1 = 0L;
                    l0 = ((api.android.content.Intent) savedInstanceState).getLongExtra(o0, l1);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).code = l0;
                    savedInstanceState = ((api.android.app.Activity) self).getWindow();
                    o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    i1 = api.i3.b.i0;
                    i1 = api.y3.ColorExtensions.a(self, i1);
                    ((api.android.graphics.drawable.ColorDrawable) o0).$init(i1);
                    ((api.android.view.Window) savedInstanceState).setBackgroundDrawable(o0);
                    iA1 = api.i3.g.C;
                    ((api.T4.SymbioticActivity) self).setContentView(iA1);
                    iA1 = api.i3.f.h;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).dialogContainer = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).subscriptions;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).getBus();
                    o5 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$b) o5).$init(self);
                    o1 = api.H4.TvDialogOpenAnimationFinishedEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    o0 = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) savedInstanceState).add(o0);
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).subscriptions;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).getBus();
                    o5 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c) o5).$init(self);
                    o1 = api.H4.TvDialogCloseEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o0 = ((api.m3.Bus$e) o0).b(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) savedInstanceState).add(o0);
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).dialogContainer;
                    if (savedInstanceState != null) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    i0 = 8;
                    ((api.android.view.View) savedInstanceState).setVisibility(i0);
                case 5:
                    return;
            }
        }
    }
}
