package lowered.com.adguard.android.ui.fragment;

/** UpdatesFragment.kt (com.adguard.android.ui.fragment.UpdatesFragment$q) */
public final class UpdatesFragment$q {
    /** Landroid/view/View; */
    public Object e;
    /** Lcom/adguard/android/ui/fragment/UpdatesFragment; */
    public Object i;

    /** <init>(Landroid/view/View;Lcom/adguard/android/ui/fragment/UpdatesFragment;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).e = arg1;
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i = arg2;
        iA1 = 1;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;Landroid/view/View;)V */
    public static void a(Object arg1, Object arg2, Object arg3) throws Throwable {
        api.com.adguard.android.ui.fragment.UpdatesFragment$q.b(arg1, arg2, arg3);
        return;
    }

    /** b(Lcom/adguard/android/ui/fragment/UpdatesFragment;Li/c;Landroid/view/View;)V */
    public static void b(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.U(arg1);
                    o1 = api.z.EventName.UpdateAppClick;
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment) arg1).j0();
                    ((api.M5.TelemetryViewModel) o0).a(o1, o2);
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.i.AppBackendUpdateInfo) arg2).b();
                    o4 = o1;
                    block = 3; continue;
                case 2:
                    o4 = o0;
                case 3:
                    if (o4 == null) { block = 8; continue; }
                case 4:
                    i1 = 0;
                    o1 = null;
                    i2 = 2;
                    o3 = ".apk";
                    i1 = api.N8.o.w(o4, o3, i1, i2, o0);
                    i2 = 1;
                    if (i1 != i2) { block = 8; continue; }
                case 5:
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.U(arg1);
                    if (arg2 == null) { block = 7; continue; }
                case 6:
                    o0 = ((api.i.AppBackendUpdateInfo) arg2).c();
                case 7:
                    ((api.I2.UpdatesViewModel) arg1).T(o4, o0);
                    block = 17; continue;
                case 8:
                    if (o4 == null) { block = 12; continue; }
                case 9:
                    iA1 = ((api.java.lang.CharSequence) o4).length();
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    block = 12; continue;
                case 11:
                    o2 = api.g5.Navigation.a;
                    o3 = ((api.android.view.View) arg3).getContext();
                    arg1 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(o3, arg1);
                    i7 = 12;
                    i8 = 0;
                    o8 = null;
                    i5 = 0;
                    o5 = null;
                    i6 = 0;
                    o6 = null;
                    api.g5.Navigation.F(o2, o3, o4, o5, i6, i7, o8);
                    block = 17; continue;
                case 12:
                    arg2 = api.com.adguard.android.ui.fragment.UpdatesFragment.N(arg1);
                    if (arg2 == null) { block = 14; continue; }
                case 13:
                    ((api.b5.SnackbarWrapper) arg2).a();
                case 14:
                    arg2 = api.a5.Snack$h.$allocate();
                    api.kotlin.jvm.internal.Intrinsics.d(arg3);
                    ((api.a5.Snack$h) arg2).$init(arg3);
                    iA2 = api.e.l.KE;
                    arg2 = ((api.a5.AbstractSnackBuilder) arg2).r(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.a5.Snack$h.class);
                    iA2 = api.e.l.JE;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$q$b.$allocate();
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$q$b) o0).$init(arg1);
                    arg2 = ((api.a5.DefaultSnackBuilder) arg2).D(iA2, o0);
                    arg2 = bridge.Runtime.cast(arg2, api.a5.Snack$h.class);
                    iA2 = -2;
                    arg2 = ((api.a5.AbstractSnackBuilder) arg2).k(iA2);
                    arg2 = bridge.Runtime.cast(arg2, api.a5.Snack$h.class);
                    arg2 = ((api.a5.AbstractSnackBuilder) arg2).j();
                    arg2 = bridge.Runtime.cast(arg2, api.b5.DefaultSnackbarWrapper.class);
                    if (arg2 == null) { block = 16; continue; }
                case 15:
                    ((api.b5.SnackbarWrapper) arg2).d();
                case 16:
                    api.com.adguard.android.ui.fragment.UpdatesFragment.Z(arg1, arg2);
                case 17:
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1) throws Throwable {
        ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).invoke(arg1);
        arg1 = api.e7.Unit.a;
        return arg1;
    }

    /** invoke(Ljava/lang/Object;)V */
    public static void invoke$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null;
        int i0 = 0, i1 = 0, i2 = 0, i4 = 0, i5 = 0, i7 = 0, i8 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "it";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).e;
                    i0 = (arg1 instanceof api.android.view.ViewGroup ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.android.view.ViewGroup.class);
                    block = 3; continue;
                case 2:
                    arg1 = o1;
                case 3:
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    api.com.adguard.android.ui.fragment.UpdatesFragment.D(o0, arg1);
                    o0 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment.U(o0);
                    o0 = ((api.I2.UpdatesViewModel) o0).getAppUpdateLiveData();
                    o0 = ((api.androidx.lifecycle.LiveData) o0).getValue();
                    i2 = (o0 instanceof api.I2.UpdatesViewModel$a$d ? 1 : 0);
                    if (i2 == 0) { block = 7; continue; }
                case 6:
                    o0 = bridge.Runtime.cast(o0, api.I2.UpdatesViewModel$a$d.class);
                    block = 8; continue;
                case 7:
                    o0 = o1;
                case 8:
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    o0 = ((api.I2.UpdatesViewModel$a$d) o0).a();
                    block = 11; continue;
                case 10:
                    o0 = o1;
                case 11:
                    if (o0 != null) { block = 15; continue; }
                case 12:
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.E(arg1);
                    if (arg1 == null) { block = 14; continue; }
                case 13:
                    o0 = api.com.adguard.android.ui.fragment.UpdatesFragment$a.Error;
                    ((api.J5.StateBox) arg1).a(o0);
                case 14:
                    return;
                case 15:
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(o2);
                    o3 = "updateApplicationView";
                    if (o2 != null) { block = 17; continue; }
                case 16:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o2 = o1;
                case 17:
                    o4 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    i5 = api.e.l.hE;
                    o6 = ((api.i.AppBackendUpdateInfo) o0).d();
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o6};
                    i8 = 4;
                    i9 = 0;
                    o9 = null;
                    i7 = 0;
                    o7 = null;
                    o4 = api.com.adguard.mobile.multikit.common.ui.extension.FragmentExtensions.e(o4, i5, o6, o7, i8, o9);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o2).setMiddleSummary(o4);
                    o2 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    o2 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(o2);
                    if (o2 != null) { block = 19; continue; }
                case 18:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o2 = o1;
                case 19:
                    arg1 = ((api.android.view.View) arg1).getContext();
                    o4 = "getContext(...)";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o4);
                    i4 = api.e.l.iE;
                    o5 = "showDialog";
                    o6 = new api.java.lang.Object[] {(api.java.lang.Object) o5};
                    if (i4 != 0) { block = 21; continue; }
                case 20:
                    arg1 = o1;
                    block = 22; continue;
                case 21:
                    i7 = 1;
                    o6 = api.java.util.Arrays.copyOf(o6, i7);
                    arg1 = ((api.android.content.Context) arg1).getString(i4, o6);
                    i4 = 63;
                    arg1 = api.androidx.core.text.HtmlCompat.fromHtml(arg1, i4);
                case 22:
                    if (arg1 == null) { block = 24; continue; }
                case 23:
                    arg1 = api.com.adguard.android.extension.CharSequenceExtensionsKt.a(arg1);
                    block = 25; continue;
                case 24:
                    arg1 = o1;
                case 25:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) o2).setMiddleNote(arg1);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 27; continue; }
                case 26:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    arg1 = o1;
                case 27:
                    o2 = api.j5.CustomizableLinkMovementMethod.$allocate();
                    o4 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    o4 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(o4);
                    if (o4 != null) { block = 29; continue; }
                case 28:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    o4 = o1;
                case 29:
                    o6 = api.com.adguard.android.ui.fragment.UpdatesFragment$q$a.$allocate();
                    o7 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    ((api.com.adguard.android.ui.fragment.UpdatesFragment$q$a) o6).$init(o7, o0);
                    o5 = api.e7.Tuples$t.a(o5, o6);
                    o5 = new api.e7.Tuples$n[] {(api.e7.Tuples$n) o5};
                    ((api.j5.CustomizableLinkMovementMethod) o2).$init(o4, o5);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setMiddleNoteMovementMethod(o2);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 31; continue; }
                case 30:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    arg1 = o1;
                case 31:
                    i2 = api.e.e.d1;
                    i4 = 2;
                    i5 = 0;
                    o5 = null;
                    api.p5.StartImage$a.a(arg1, i2, i5, i4, o1);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.P(arg1);
                    if (arg1 != null) { block = 33; continue; }
                case 32:
                    api.kotlin.jvm.internal.Intrinsics.x(o3);
                    arg1 = o1;
                case 33:
                    i2 = 8;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructITI) arg1).setEndIconVisibility(i2);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.O(arg1);
                    o2 = "updateAppButton";
                    if (arg1 != null) { block = 35; continue; }
                case 34:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    arg1 = o1;
                case 35:
                    ((api.android.view.View) arg1).setVisibility(i5);
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    arg1 = api.com.adguard.android.ui.fragment.UpdatesFragment.O(arg1);
                    if (arg1 != null) { block = 37; continue; }
                case 36:
                    api.kotlin.jvm.internal.Intrinsics.x(o2);
                    block = 38; continue;
                case 37:
                    o1 = arg1;
                case 38:
                    arg1 = ((api.com.adguard.android.ui.fragment.UpdatesFragment$q) self).i;
                    o2 = api.P1.K0.$allocate();
                    ((api.P1.K0) o2).$init(arg1, o0);
                    ((api.android.view.View) o1).setOnClickListener(o2);
                    return;
            }
        }
    }
}
