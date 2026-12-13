package com.adguard.android.p298ui.activity;

import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.NavOptions;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.android.model.filter.FilterGroup;
import com.adguard.android.p298ui.activity.MainActivity;
import java.io.Serializable;
import java.util.Set;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration3;
import p255Z4.BottomNavigationFragmentActivity;
import p262a1.SettingsManager;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7993i;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.SetsJVM;
import p343g5.Navigation2;
import p359i.ApplicationUpdateManager;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p506v3.DI;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: MainActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u0015\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000 ;2\u00020\u0001:\u0002<=B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u000e\u0010\u0003J\u0017\u0010\u000f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000f\u0010\fJ\u000f\u0010\u0010\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0013\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0014\u0010\u0003J\u0017\u0010\u0015\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0015\u0010\fJ\u000f\u0010\u0016\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0017\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0017\u0010\fJ\u0017\u0010\u0018\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0018\u0010\fJ\u0017\u0010\u0019\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u0019\u0010\fJ\u0017\u0010\u001a\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001a\u0010\fJ\u0017\u0010\u001b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001b\u0010\fJ!\u0010\u001e\u001a\u0004\u0018\u00010\u001c2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ!\u0010!\u001a\u0004\u0018\u00010 2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b!\u0010\"J!\u0010$\u001a\u0004\u0018\u00010#2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b$\u0010%J\u000f\u0010&\u001a\u00020\u0006H\u0002¢\u0006\u0004\b&\u0010\u0003J\u000f\u0010'\u001a\u00020\u0006H\u0002¢\u0006\u0004\b'\u0010\u0003J\u000f\u0010(\u001a\u00020\u0006H\u0002¢\u0006\u0004\b(\u0010\u0003J\u000f\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b)\u0010\u0003J+\u0010-\u001a\u00020\u00062\u0006\u0010*\u001a\u00020#2\u0006\u0010+\u001a\u00020#2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b-\u0010.J3\u00101\u001a\u00020\u00062\f\b\u0001\u00100\u001a\u00020/\"\u00020#2\b\b\u0001\u0010+\u001a\u00020#2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b1\u00102J%\u00103\u001a\u00020\u00062\b\b\u0001\u0010+\u001a\u00020#2\n\b\u0002\u0010,\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u0006H\u0002¢\u0006\u0004\b5\u0010\u0003J\u000f\u00106\u001a\u00020\u0006H\u0002¢\u0006\u0004\b6\u0010\u0003J\u001f\u00109\u001a\u0002082\u0006\u00107\u001a\u00020\u001c2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b9\u0010:¨\u0006>"}, m34209d2 = {"Lcom/adguard/android/ui/activity/MainActivity;", "LZ4/d;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "s", "(Landroid/content/Intent;)V", "v", "t", "j0", "s0", "F0", "q0", "r0", "o0", "v0", "C0", "u0", "p0", "n0", "E0", "x0", "", Action.KEY_ATTRIBUTE, "i0", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/String;", "Ljava/io/Serializable;", "h0", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/io/Serializable;", "", "g0", "(Landroid/content/Intent;Ljava/lang/String;)Ljava/lang/Integer;", "t0", "m0", "D0", "w0", "parentId", "id", "bundle", "A0", "(IILandroid/os/Bundle;)V", "", "intermediateWaypoints", "l0", "([IILandroid/os/Bundle;)V", "y0", "(ILandroid/os/Bundle;)V", "z0", "G0", "extra", "", "k0", "(Ljava/lang/String;Landroid/content/Intent;)Z", "I", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class MainActivity extends BottomNavigationFragmentActivity {

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MainActivity$b */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/activity/MainActivity$b;", "", "<init>", "(Ljava/lang/String;I)V", "Nested", "Direct", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4569b {
        Nested,
        Direct;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4569b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.MainActivity$c */
    /* JADX INFO: compiled from: MainActivity.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4570c extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4570c f16198e = new C4570c();

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.MainActivity$c$a */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "a", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f16199e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17279a(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m17279a(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.activity.MainActivity$c$b */
        /* JADX INFO: compiled from: MainActivity.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f16200e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.activity.MainActivity$c$b$a */
            /* JADX INFO: compiled from: MainActivity.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f16201e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: c */
                public static final void m17282c(Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m17283b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30627x5);
                    positive.m1757e(new DialogInterface.b() { // from class: N1.k
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            MainActivity.C4570c.b.a.m17282c((Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m17283b(buttons2);
                    return Unit.f31232a;
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m17280a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(a.f16201e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m17280a(buttons3);
                return Unit.f31232a;
            }
        }

        public C4570c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m17278a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28307b5, a.f16199e);
            defaultDialog.m1296A(b.f16200e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m17278a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    public MainActivity() {
        super(C7993i.f28504d, C7990f.f27732P6, C7991g.f28322e, C7990f.f27743Q6, C7990f.f28103x1, Integer.valueOf(C7990f.f28092w1), C7992h.f28489n, (Set<Integer>) SetsJVM.m28320c(Integer.valueOf(C7990f.f28052s5)), (Set<Integer>) SetsJVM.m28320c(Integer.valueOf(C7990f.f28052s5)));
    }

    /* JADX INFO: renamed from: B0 */
    public static /* synthetic */ void m17251B0(MainActivity mainActivity, int i10, int i11, Bundle bundle, int i12, Object obj) {
        if ((i12 & 4) != 0) {
            bundle = null;
        }
        mainActivity.m17252A0(i10, i11, bundle);
    }

    /* JADX INFO: renamed from: A0 */
    public final void m17252A0(int parentId, int id, Bundle bundle) {
        NavController navController = getNavController();
        if (navController != null) {
            navController.navigate(parentId);
        }
        NavController navController2 = getNavController();
        if (navController2 != null) {
            navController2.navigate(id, bundle, NavOptions.Builder.setPopUpTo$default(new NavOptions.Builder(), id, true, false, 4, (Object) null).build());
        }
    }

    /* JADX INFO: renamed from: C0 */
    public final void m17253C0() {
        NavDestination currentDestination;
        int i10 = C7990f.f27953j5;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != i10) {
            int i11 = C7990f.f27964k5;
            Bundle bundle = new Bundle();
            bundle.putBoolean("navigate to private browser settings", true);
            Unit unit = Unit.f31232a;
            m17252A0(i11, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: D0 */
    public final void m17254D0() {
        Navigation2.m29032x(Navigation2.f32346a, this, PromoActivity.class, null, null, null, 0, 60, null);
    }

    /* JADX INFO: renamed from: E0 */
    public final void m17255E0(Intent intent) {
        NavDestination currentDestination;
        String strM17260i0 = m17260i0(intent, "search query");
        if (strM17260i0 == null) {
            return;
        }
        Serializable serializableM17259h0 = m17259h0(intent, "navigate strategy");
        if (serializableM17259h0 == null) {
            serializableM17259h0 = EnumC4569b.Nested;
        }
        int i10 = C7990f.f28041r5;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != i10) {
            Bundle bundle = new Bundle();
            bundle.putString("search query", strM17260i0);
            if (serializableM17259h0 == EnumC4569b.Nested) {
                m17252A0(C7990f.f28030q5, i10, bundle);
            } else if (serializableM17259h0 == EnumC4569b.Direct) {
                m17276y0(i10, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: F0 */
    public final void m17256F0() {
        NavDestination currentDestination;
        ((ApplicationUpdateManager) DI.f41138a.m39276f(Reflection.m34216b(ApplicationUpdateManager.class), null)).m29678Ab();
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f27566A5) {
            m17252A0(C7990f.f27741Q4, C7990f.f27566A5, Bundle.EMPTY);
        }
    }

    /* JADX INFO: renamed from: G0 */
    public final void m17257G0() {
        DefaultDialogPackager2.m1302b(this, "Youtube player disabled", null, null, C4570c.f16198e, 4, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final Integer m17258g0(Intent intent, String key) {
        Integer numValueOf = Integer.valueOf(intent.getIntExtra(key, -1));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return null;
        }
        intent.removeExtra(key);
        return numValueOf;
    }

    /* JADX INFO: renamed from: h0 */
    public final Serializable m17259h0(Intent intent, String key) {
        Serializable serializableExtra = intent.getSerializableExtra(key);
        if (serializableExtra == null) {
            return null;
        }
        intent.removeExtra(key);
        return serializableExtra;
    }

    /* JADX INFO: renamed from: i0 */
    public final String m17260i0(Intent intent, String key) {
        String stringExtra = intent.getStringExtra(key);
        if (stringExtra == null) {
            return null;
        }
        intent.removeExtra(key);
        return stringExtra;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m17261j0(Intent intent) {
        if (m17262k0("navigate to dns servers", intent)) {
            m17270s0();
            return;
        }
        if (m17262k0("navigate to updates fragment", intent)) {
            m17256F0();
            return;
        }
        if (m17262k0("navigate to custom filter group", intent)) {
            m17271t0();
            return;
        }
        if (m17262k0("navigate to apps management", intent)) {
            m17268q0();
            return;
        }
        if (m17262k0("navigate to apps operating through proxy", intent)) {
            m17269r0();
            return;
        }
        if (m17262k0("navigate to apply settings fragment", intent)) {
            m17266o0();
            return;
        }
        if (m17262k0("navigate to recent activity with search query", intent)) {
            m17255E0(intent);
            return;
        }
        if (m17262k0("navigate to firewall quick actions", intent)) {
            m17275x0(intent);
            return;
        }
        if (m17262k0("navigate to statistics for app", intent)) {
            m17265n0(intent);
            return;
        }
        if (m17262k0("navigate to apps management for app", intent)) {
            m17267p0(intent);
            return;
        }
        if (m17262k0("navigate to custom firewall rules for app", intent)) {
            m17272u0(intent);
            return;
        }
        if (m17262k0("navigate to statistics for domain", intent)) {
            m17273v0(intent);
            return;
        }
        if (m17262k0("navigate to private browser settings", intent)) {
            m17253C0();
            return;
        }
        if (m17262k0("navigate to about license", intent)) {
            m17264m0();
            return;
        }
        if (m17262k0("navigate to promo activity", intent)) {
            m17254D0();
            return;
        }
        if (m17262k0("navigate to extensions", intent)) {
            m17274w0();
        } else if (m17262k0("navigate to import settings by link", intent)) {
            m17277z0();
        } else if (m17262k0("open disabled youtube player dialog", intent)) {
            m17257G0();
        }
    }

    /* JADX INFO: renamed from: k0 */
    public final boolean m17262k0(String extra, Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra(extra, false);
        intent.removeExtra(extra);
        return booleanExtra;
    }

    /* JADX INFO: renamed from: l0 */
    public final void m17263l0(@IdRes int[] intermediateWaypoints, @IdRes int id, Bundle bundle) {
        for (int i10 : intermediateWaypoints) {
            NavController navController = getNavController();
            if (navController != null) {
                navController.navigate(i10);
            }
        }
        NavController navController2 = getNavController();
        if (navController2 != null) {
            navController2.navigate(id, bundle, NavOptions.Builder.setPopUpTo$default(new NavOptions.Builder(), id, true, false, 4, (Object) null).build());
        }
    }

    /* JADX INFO: renamed from: m0 */
    public final void m17264m0() {
        NavDestination currentDestination;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f27818X4) {
            m17251B0(this, C7990f.f27909f5, C7990f.f27818X4, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: n0 */
    public final void m17265n0(Intent intent) {
        NavDestination currentDestination;
        String strM17260i0 = m17260i0(intent, "package name");
        if (strM17260i0 == null) {
            return;
        }
        Serializable serializableM17259h0 = m17259h0(intent, "navigate strategy");
        if (serializableM17259h0 == null) {
            serializableM17259h0 = EnumC4569b.Nested;
        }
        int i10 = C7990f.f27952j4;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != i10) {
            Bundle bundle = new Bundle();
            bundle.putString("package_name", strM17260i0);
            if (serializableM17259h0 == EnumC4569b.Nested) {
                m17252A0(C7990f.f28030q5, i10, bundle);
            } else if (serializableM17259h0 == EnumC4569b.Direct) {
                m17276y0(i10, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: o0 */
    public final void m17266o0() {
        NavController navController;
        NavDestination currentDestination;
        NavController navController2 = getNavController();
        if ((navController2 == null || (currentDestination = navController2.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f27963k4) && (navController = getNavController()) != null) {
            int i10 = C7990f.f27963k4;
            Bundle bundle = new Bundle();
            bundle.putBoolean("navigate to onboarding", !((SettingsManager) DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), null)).mo14294r7());
            Unit unit = Unit.f31232a;
            navController.navigate(i10, bundle);
        }
    }

    /* JADX INFO: renamed from: p0 */
    public final void m17267p0(Intent intent) {
        NavDestination currentDestination;
        Integer numM17258g0 = m17258g0(intent, "uid");
        if (numM17258g0 != null) {
            int iIntValue = numM17258g0.intValue();
            Serializable serializableM17259h0 = m17259h0(intent, "navigate strategy");
            if (serializableM17259h0 == null) {
                serializableM17259h0 = EnumC4569b.Nested;
            }
            int i10 = C7990f.f27985m4;
            NavController navController = getNavController();
            if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != i10) {
                Bundle bundle = new Bundle();
                bundle.putInt("uid", iIntValue);
                if (serializableM17259h0 == EnumC4569b.Nested) {
                    m17252A0(C7990f.f27974l4, i10, bundle);
                } else if (serializableM17259h0 == EnumC4569b.Direct) {
                    m17276y0(i10, bundle);
                }
            }
        }
    }

    /* JADX INFO: renamed from: q0 */
    public final void m17268q0() {
        NavDestination currentDestination;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f27974l4) {
            m17251B0(this, C7990f.f27909f5, C7990f.f27974l4, null, 4, null);
        }
    }

    @Override // p255Z4.BottomNavigationFragmentActivity, p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        Intent intent;
        super.mo11517r(savedInstanceState);
        m14016Y().setItemIconTintList(null);
        if (savedInstanceState != null || (intent = getIntent()) == null) {
            return;
        }
        m17261j0(intent);
    }

    /* JADX INFO: renamed from: r0 */
    public final void m17269r0() {
        NavDestination currentDestination;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f27996n4) {
            m17251B0(this, C7990f.f27909f5, C7990f.f27996n4, null, 4, null);
        }
    }

    @Override // p255Z4.NavigationFragmentActivity, p195T4.SymbioticActivity
    /* JADX INFO: renamed from: s */
    public void mo11518s(Intent intent) {
        super.mo11518s(intent);
        if (intent != null) {
            m17261j0(intent);
        }
    }

    /* JADX INFO: renamed from: s0 */
    public final void m17270s0() {
        NavDestination currentDestination;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f28095w4) {
            m17252A0(C7990f.f27964k5, C7990f.f28095w4, Bundle.EMPTY);
        }
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: t */
    public void mo11519t() {
        super.mo11519t();
    }

    /* JADX INFO: renamed from: t0 */
    public final void m17271t0() {
        int i10 = C7990f.f27909f5;
        int i11 = C7990f.f27664J4;
        Bundle bundle = new Bundle();
        bundle.putInt("filter_group", FilterGroup.Custom.getCode());
        Unit unit = Unit.f31232a;
        m17252A0(i10, i11, bundle);
    }

    /* JADX INFO: renamed from: u0 */
    public final void m17272u0(Intent intent) {
        NavDestination currentDestination;
        Integer numM17258g0 = m17258g0(intent, "uid");
        if (numM17258g0 != null) {
            int iIntValue = numM17258g0.intValue();
            Serializable serializableM17259h0 = m17259h0(intent, "navigate strategy");
            if (serializableM17259h0 == null) {
                serializableM17259h0 = EnumC4569b.Nested;
            }
            int i10 = C7990f.f27719O4;
            NavController navController = getNavController();
            if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != i10) {
                Bundle bundle = new Bundle();
                bundle.putInt("app_uid_key", iIntValue);
                if (serializableM17259h0 == EnumC4569b.Nested) {
                    m17263l0(new int[]{C7990f.f27964k5, C7990f.f27686L4, C7990f.f27697M4}, i10, bundle);
                } else if (serializableM17259h0 == EnumC4569b.Direct) {
                    m17276y0(i10, bundle);
                }
            }
        }
    }

    @Override // p255Z4.BottomNavigationFragmentActivity, p255Z4.NavigationFragmentActivity, p195T4.SymbioticActivity
    /* JADX INFO: renamed from: v */
    public void mo11521v() {
        super.mo11521v();
    }

    /* JADX INFO: renamed from: v0 */
    public final void m17273v0(Intent intent) {
        String strM17260i0;
        NavDestination currentDestination;
        String strM17260i1 = m17260i0(intent, "domain");
        if (strM17260i1 == null || (strM17260i0 = m17260i0(intent, "company name")) == null) {
            return;
        }
        Serializable serializableM17259h0 = m17259h0(intent, "navigate strategy");
        if (serializableM17259h0 == null) {
            serializableM17259h0 = EnumC4569b.Nested;
        }
        int i10 = C7990f.f28106x4;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != i10) {
            Bundle bundle = new Bundle();
            bundle.putString("domain", strM17260i1);
            bundle.putString("company name", strM17260i0);
            if (serializableM17259h0 == EnumC4569b.Nested) {
                m17252A0(C7990f.f28030q5, i10, bundle);
            } else if (serializableM17259h0 == EnumC4569b.Direct) {
                m17276y0(i10, bundle);
            }
        }
    }

    /* JADX INFO: renamed from: w0 */
    public final void m17274w0() {
        NavDestination currentDestination;
        NavController navController = getNavController();
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f27620F4) {
            m17251B0(this, C7990f.f27909f5, C7990f.f27620F4, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m17275x0(Intent intent) {
        String strM17260i0 = m17260i0(intent, "firewall quick actions search query");
        if (strM17260i0 == null) {
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("search query", strM17260i0);
        m17263l0(new int[]{C7990f.f27964k5, C7990f.f27686L4}, C7990f.f27708N4, bundle);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m17276y0(@IdRes int id, Bundle bundle) {
        NavController navController = getNavController();
        if (navController != null) {
            navController.navigate(id, bundle, NavOptions.Builder.setPopUpTo$default(new NavOptions.Builder(), id, true, false, 4, (Object) null).build());
        }
    }

    /* JADX INFO: renamed from: z0 */
    public final void m17277z0() {
        NavController navController;
        NavDestination currentDestination;
        NavController navController2 = getNavController();
        if ((navController2 == null || (currentDestination = navController2.getCurrentDestination()) == null || currentDestination.getId() != C7990f.f27807W4) && (navController = getNavController()) != null) {
            navController.navigate(C7990f.f27807W4);
        }
    }
}
