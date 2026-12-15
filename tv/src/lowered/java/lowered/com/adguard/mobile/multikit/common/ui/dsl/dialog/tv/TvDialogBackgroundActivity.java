package lowered.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv;

/** TvDialogBackgroundActivity.kt (com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) */
public final class TvDialogBackgroundActivity {
    /** Lcom/adguard/mobile/multikit/common/ui/dsl/dialog/tv/TvDialogBackgroundActivity$a; */
    public static Object u;
    /** LF2/a; */
    public static Object v;
    public static int w;
    /** Lm6/g; */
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
        o0 = api.F2.AsyncLoggerDecorator.$allocate();
        o1 = api.F2.LoggerFactory.a;
        o2 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.class;
        o2 = api.kotlin.jvm.internal.Reflection.b(o2);
        o1 = ((api.F2.LoggerFactory) o1).b(o2);
        ((api.F2.AsyncLoggerDecorator) o0).$init(o1);
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.v = o0;
        i0 = api.l2.b.Z;
        api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity.w = i0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.Q3.SymbioticActivity) self).$init();
        o0 = api.y2.d.a;
        o0 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d.$allocate();
        i1 = 0;
        o1 = null;
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$d) o0).$init(o1);
        o0 = api.m6.h.a(o0);
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).bus = o0;
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).subscriptions = o0;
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
                    ((api.F2.AsyncLoggerDecorator) o0).warn(o1);
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** u()Lp2/e; */
    public static Object getBus(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).bus;
        o0 = ((api.m6.Lazy$g) o0).getValue();
        o0 = bridge.Runtime.cast(o0, api.p2.Bus.class);
        return o0;
    }

    /** C(LH3/a;)V */
    public static void C(Object self, Object event) throws Throwable {
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H3.TvDialogCloseEvent) event).a();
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

    /** D(LH3/c;)V */
    public static void D(Object self, Object event) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        long l0 = 0L, l2 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    l0 = ((api.H3.TvDialogOpenAnimationFinishedEvent) event).a();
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

    /** k(Landroid/os/Bundle;)V */
    public static void k(Object self, Object savedInstanceState) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        long l0 = 0L, l1 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.Q3.SymbioticActivity) self).$parent$k(savedInstanceState);
                    iA1 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).E();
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
                    i1 = api.l2.b.Y;
                    i1 = api.B2.ColorExtensions.a(self, i1);
                    ((api.android.graphics.drawable.ColorDrawable) o0).$init(i1);
                    ((api.android.view.Window) savedInstanceState).setBackgroundDrawable(o0);
                    iA1 = api.l2.f.j;
                    ((api.Q3.SymbioticActivity) self).setContentView(iA1);
                    iA1 = api.l2.e.i;
                    savedInstanceState = ((api.androidx.appcompat.app.AppCompatActivity) self).findViewById(iA1);
                    savedInstanceState = bridge.Runtime.cast(savedInstanceState, api.android.view.ViewGroup.class);
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).dialogContainer = savedInstanceState;
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).subscriptions;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).getBus();
                    o5 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$b.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$b) o5).$init(self);
                    o1 = api.H3.TvDialogOpenAnimationFinishedEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    i4 = 1;
                    o0 = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
                    ((api.java.util.ArrayList) savedInstanceState).add(o0);
                    savedInstanceState = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).subscriptions;
                    o0 = ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity) self).getBus();
                    o5 = api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c.$allocate();
                    ((api.com.adguard.mobile.multikit.common.ui.dsl.dialog.tv.TvDialogBackgroundActivity$c) o5).$init(self);
                    o1 = api.H3.TvDialogCloseEvent.class;
                    o1 = api.kotlin.jvm.internal.Reflection.b(o1);
                    o0 = ((api.p2.Bus) o0).c(o1, i2, i3, i4, o5);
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
        api.p2.Bus$a.b(o0, o1, i4, i2, o3);
        return;
    }
}
