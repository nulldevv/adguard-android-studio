package com.adguard.android.p269ui.activity.p270tv;

import android.R;
import android.content.Intent;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.annotation.IdRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.core.view.GravityCompat;
import androidx.drawerlayout.widget.DrawerLayout;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.p516lifecycle.Lifecycle;
import com.adguard.android.p269ui.activity.p270tv.TvMainActivity;
import com.adguard.mobile.multikit.common.p274ui.view.p277tv.TvNavigationDrawerView;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import p012B2.ColorExtensions;
import p016B6.InterfaceC0107a;
import p058G3.TvDialog3;
import p181U0.SettingsManager;
import p202W3.NavigationFragmentActivity;
import p289e.C5307b;
import p289e.C5309d;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Tuples2;
import p376m6.Unit;
import p386n6.Collections5;
import p386n6.CollectionsJVM;
import p386n6.Sets2;
import p386n6._Collections;
import p434s4.TvNavigationTopViewItem;
import p434s4.TvNavigationViewItem;
import p492y2.DI;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvMainActivity.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 B2\u00020\u0001:\u0001CB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\u000b\u001a\u00020\u00062\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u0014\u0010\u0003J3\u0010\u0019\u001a&\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00170\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00180\u00160\u0015H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001b\u0010\u0003J\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010\u0003J\u000f\u0010!\u001a\u00020\u0006H\u0002¢\u0006\u0004\b!\u0010\u0003J%\u0010$\u001a\u00020\u00062\b\b\u0001\u0010\"\u001a\u00020\r2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0004H\u0002¢\u0006\u0004\b$\u0010%J\u001f\u0010(\u001a\u00020\u00112\u0006\u0010'\u001a\u00020&2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010*\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b*\u0010\fJ\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0003R\u0018\u00100\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b.\u0010/R\u0018\u00104\u001a\u0004\u0018\u0001018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b2\u00103R\u0018\u00108\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u001b\u0010>\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u0018\u0010A\u001a\u0004\u0018\u00010\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@¨\u0006D"}, m19802d2 = {"Lcom/adguard/android/ui/activity/tv/TvMainActivity;", "LW3/f;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Lm6/E;", "k", "(Landroid/os/Bundle;)V", "Landroid/content/Intent;", "intent", "l", "(Landroid/content/Intent;)V", "", "keyCode", "Landroid/view/KeyEvent;", NotificationCompat.CATEGORY_EVENT, "", "onKeyDown", "(ILandroid/view/KeyEvent;)Z", "E", "Lm6/s;", "", "Ls4/e;", "Ls4/f;", "P", "()Lm6/s;", "Y", "Landroid/view/View;", "rootView", "Z", "(Landroid/view/View;)V", "X", "O", "navigateId", "bundle", "T", "(ILandroid/os/Bundle;)V", "", "extra", "S", "(Ljava/lang/String;Landroid/content/Intent;)Z", "R", "W", "V", "Landroidx/drawerlayout/widget/DrawerLayout;", "v", "Landroidx/drawerlayout/widget/DrawerLayout;", "navDrawer", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;", "w", "Lcom/adguard/mobile/multikit/common/ui/view/tv/TvNavigationDrawerView;", "navigationView", "Landroidx/constraintlayout/widget/ConstraintLayout;", "x", "Landroidx/constraintlayout/widget/ConstraintLayout;", "mainSideBar", "LU0/a;", "y", "Lm6/g;", "Q", "()LU0/a;", "settingsManager", "z", "Landroid/view/View;", "lastFocusedView", "A", "a", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvMainActivity extends NavigationFragmentActivity {

    /* JADX INFO: renamed from: B */
    public static final Set<Integer> f9687B = Sets2.m22034i(Integer.valueOf(C5310e.f12292T1), Integer.valueOf(C5310e.f12289S1), Integer.valueOf(C5310e.f12301W1), Integer.valueOf(C5310e.f12298V1));

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public DrawerLayout navDrawer;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public TvNavigationDrawerView navigationView;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public ConstraintLayout mainSideBar;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public View lastFocusedView;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$b */
    /* JADX INFO: compiled from: TvMainActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3721b extends Lambda implements Function1<View, Unit> {
        public C3721b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11055a(View it) {
            Intrinsics.m19859f(it, "it");
            NavController navController = TvMainActivity.this.getNavController();
            if (navController != null) {
                navController.navigate(C5310e.f12301W1);
            }
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11055a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$c */
    /* JADX INFO: compiled from: TvMainActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3722c extends Lambda implements Function1<View, Unit> {
        public C3722c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11056a(View it) {
            Intrinsics.m19859f(it, "it");
            TvMainActivity.m11043U(TvMainActivity.this, C5310e.f12292T1, null, 2, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11056a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$d */
    /* JADX INFO: compiled from: TvMainActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3723d extends Lambda implements Function1<View, Unit> {
        public C3723d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11057a(View it) {
            Intrinsics.m19859f(it, "it");
            TvMainActivity.m11043U(TvMainActivity.this, C5310e.f12298V1, null, 2, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11057a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$e */
    /* JADX INFO: compiled from: TvMainActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3724e extends Lambda implements Function1<View, Unit> {
        public C3724e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11058a(View it) {
            Intrinsics.m19859f(it, "it");
            TvMainActivity.m11043U(TvMainActivity.this, C5310e.f12289S1, null, 2, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11058a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$f */
    /* JADX INFO: compiled from: TvMainActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/view/View;", "it", "Lm6/E;", "a", "(Landroid/view/View;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3725f extends Lambda implements Function1<View, Unit> {
        public C3725f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11059a(View it) {
            Intrinsics.m19859f(it, "it");
            TvMainActivity tvMainActivity = TvMainActivity.this;
            Lifecycle lifecycle = tvMainActivity.getLifecycle();
            Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
            TvDialog3.m1732d("TV Updates", tvMainActivity, lifecycle, C5312g.f12501x, 0, null, it, 48, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m11059a(view);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$g */
    /* JADX INFO: compiled from: TvMainActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3726g extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public static final C3726g f9698e = new C3726g();

        public C3726g() {
            super(0);
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$h */
    /* JADX INFO: compiled from: TvMainActivity.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001f\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m19802d2 = {"com/adguard/android/ui/activity/tv/TvMainActivity$h", "Landroidx/drawerlayout/widget/DrawerLayout$DrawerListener;", "Landroid/view/View;", "drawerView", "", "slideOffset", "Lm6/E;", "onDrawerSlide", "(Landroid/view/View;F)V", "onDrawerOpened", "(Landroid/view/View;)V", "onDrawerClosed", "", "newState", "onDrawerStateChanged", "(I)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C3727h implements DrawerLayout.DrawerListener {
        public C3727h() {
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerClosed(View drawerView) {
            Intrinsics.m19859f(drawerView, "drawerView");
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerOpened(View drawerView) {
            Intrinsics.m19859f(drawerView, "drawerView");
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerSlide(View drawerView, float slideOffset) {
            Intrinsics.m19859f(drawerView, "drawerView");
        }

        @Override // androidx.drawerlayout.widget.DrawerLayout.DrawerListener
        public void onDrawerStateChanged(int newState) {
            ConstraintLayout constraintLayout;
            if (newState != 0) {
                if (newState == 2 && (constraintLayout = TvMainActivity.this.mainSideBar) != null) {
                    constraintLayout.setFocusable(false);
                    return;
                }
                return;
            }
            ConstraintLayout constraintLayout2 = TvMainActivity.this.mainSideBar;
            if (constraintLayout2 == null) {
                return;
            }
            constraintLayout2.setFocusable(true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.tv.TvMainActivity$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3728i extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9700e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3728i(String str) {
            super(0);
            this.f9700e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9700e);
        }
    }

    public TvMainActivity() {
        super(C5312g.f12503z, C5310e.f12303X0);
        DI di = DI.f21784a;
        this.settingsManager = LazyJVM.m21605a(new C3728i(null));
    }

    /* JADX INFO: renamed from: L */
    public static final void m11039L(TvMainActivity this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11052X();
    }

    /* JADX INFO: renamed from: Q */
    private final SettingsManager m11042Q() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: U */
    public static /* synthetic */ void m11043U(TvMainActivity tvMainActivity, int i9, Bundle bundle, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            bundle = null;
        }
        tvMainActivity.m11049T(i9, bundle);
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m11044a0(TvMainActivity this$0, View view, View view2) {
        Intrinsics.m19859f(this$0, "this$0");
        if (view == null || view2 == null || view2.getId() != C5310e.f12374u1) {
            return;
        }
        this$0.lastFocusedView = view;
        this$0.m11052X();
    }

    @Override // p202W3.NavigationFragmentActivity
    /* JADX INFO: renamed from: E */
    public void mo7344E() {
        NavDestination currentDestination;
        DrawerLayout drawerLayout = this.navDrawer;
        boolean z9 = false;
        if (drawerLayout != null && drawerLayout.isDrawerVisible(GravityCompat.START)) {
            z9 = true;
        }
        NavController navController = getNavController();
        Integer numValueOf = (navController == null || (currentDestination = navController.getCurrentDestination()) == null) ? null : Integer.valueOf(currentDestination.getId());
        if (z9) {
            int i9 = C5310e.f12292T1;
            if (numValueOf != null && numValueOf.intValue() == i9) {
                finish();
                return;
            }
        }
        if (z9) {
            TvNavigationDrawerView tvNavigationDrawerView = this.navigationView;
            if (tvNavigationDrawerView != null) {
                tvNavigationDrawerView.m12421P();
                return;
            }
            return;
        }
        if (!_Collections.m21905b0(f9687B, numValueOf)) {
            super.mo7344E();
        } else {
            if (m7340A()) {
                return;
            }
            this.lastFocusedView = getCurrentFocus();
            m11052X();
        }
    }

    /* JADX INFO: renamed from: O */
    public final void m11045O() {
        DrawerLayout drawerLayout = this.navDrawer;
        if (drawerLayout != null) {
            drawerLayout.closeDrawer(GravityCompat.START);
        }
        View view = this.lastFocusedView;
        if (view != null) {
            view.requestFocus();
        }
        this.lastFocusedView = null;
    }

    /* JADX INFO: renamed from: P */
    public final Tuples2<List<TvNavigationTopViewItem>, List<TvNavigationViewItem>, List<TvNavigationViewItem>> m11046P() {
        String lowerCase;
        int i9 = C5315j.f12673c;
        Integer numValueOf = Integer.valueOf(C5315j.f12808y2);
        String strMo6433M = m11042Q().mo6433M();
        if (strMo6433M != null) {
            lowerCase = strMo6433M.toLowerCase(Locale.ROOT);
            Intrinsics.m19858e(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = null;
        }
        return new Tuples2<>(CollectionsJVM.m22317e(new TvNavigationTopViewItem(i9, numValueOf, lowerCase, C5309d.f12207a, C3726g.f9698e)), Collections5.m22328p(new TvNavigationViewItem(C5315j.f12814z2, null, C5309d.f12228v, Integer.valueOf(C5310e.f12292T1), new C3722c()), new TvNavigationViewItem(C5315j.f12553G2, null, C5309d.f12229w, Integer.valueOf(C5310e.f12298V1), new C3723d()), new TvNavigationViewItem(C5315j.f12676c2, null, C5309d.f12227u, Integer.valueOf(C5310e.f12289S1), new C3724e()), new TvNavigationViewItem(C5315j.f12768r4, null, C5309d.f12231y, null, new C3725f())), CollectionsJVM.m22317e(new TvNavigationViewItem(C5315j.f12762q4, null, C5309d.f12230x, Integer.valueOf(C5310e.f12301W1), new C3721b())));
    }

    /* JADX INFO: renamed from: R */
    public final void m11047R(Intent intent) {
        if (m11048S("navigate to tv dns servers", intent)) {
            m11051W();
        } else if (m11048S("navigate to tv about license", intent)) {
            m11050V();
        }
    }

    /* JADX INFO: renamed from: S */
    public final boolean m11048S(String extra, Intent intent) {
        boolean booleanExtra = intent.getBooleanExtra(extra, false);
        intent.removeExtra(extra);
        return booleanExtra;
    }

    /* JADX INFO: renamed from: T */
    public final void m11049T(@IdRes int navigateId, Bundle bundle) {
        NavController navController;
        NavDestination currentDestination;
        NavController navController2 = getNavController();
        if ((navController2 == null || (currentDestination = navController2.getCurrentDestination()) == null || currentDestination.getId() != navigateId) && (navController = getNavController()) != null) {
            navController.navigate(navigateId, bundle);
        }
    }

    /* JADX INFO: renamed from: V */
    public final void m11050V() {
        m11043U(this, C5310e.f12295U1, null, 2, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m11051W() {
        int i9 = C5310e.f12298V1;
        Bundle bundle = new Bundle();
        bundle.putBoolean("tv-add-dns-server", true);
        Unit unit = Unit.f18551a;
        m11049T(i9, bundle);
    }

    /* JADX INFO: renamed from: X */
    public final void m11052X() {
        DrawerLayout drawerLayout = this.navDrawer;
        if (drawerLayout != null) {
            drawerLayout.openDrawer(GravityCompat.START);
        }
        TvNavigationDrawerView tvNavigationDrawerView = this.navigationView;
        if (tvNavigationDrawerView != null) {
            tvNavigationDrawerView.m12420O();
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m11053Y() {
        DrawerLayout drawerLayout = this.navDrawer;
        if (drawerLayout != null) {
            drawerLayout.addDrawerListener(new C3727h());
        }
    }

    /* JADX INFO: renamed from: Z */
    public final void m11054Z(View rootView) {
        rootView.getViewTreeObserver().addOnGlobalFocusChangeListener(new ViewTreeObserver.OnGlobalFocusChangeListener() { // from class: E1.e
            @Override // android.view.ViewTreeObserver.OnGlobalFocusChangeListener
            public final void onGlobalFocusChanged(View view, View view2) {
                TvMainActivity.m11044a0(this.f955e, view, view2);
            }
        });
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: k */
    public void mo5421k(Bundle savedInstanceState) {
        TvNavigationDrawerView tvNavigationDrawerView;
        super.mo5421k(savedInstanceState);
        setContentView(C5311f.f12423c);
        this.navigationView = (TvNavigationDrawerView) findViewById(C5310e.f12309Z0);
        this.navDrawer = (DrawerLayout) findViewById(C5310e.f12361q0);
        this.mainSideBar = (ConstraintLayout) findViewById(C5310e.f12374u1);
        Tuples2<List<TvNavigationTopViewItem>, List<TvNavigationViewItem>, List<TvNavigationViewItem>> tuples2M11046P = m11046P();
        List<TvNavigationTopViewItem> listM21618a = tuples2M11046P.m21618a();
        List<TvNavigationViewItem> listM21619b = tuples2M11046P.m21619b();
        List<TvNavigationViewItem> listM21620c = tuples2M11046P.m21620c();
        DrawerLayout drawerLayout = this.navDrawer;
        if (drawerLayout != null) {
            drawerLayout.setScrimColor(ColorExtensions.m275a(this, C5307b.f12202k));
        }
        NavController navController = getNavController();
        if (navController != null && (tvNavigationDrawerView = this.navigationView) != null) {
            tvNavigationDrawerView.setupWithNavController(navController);
        }
        TvNavigationDrawerView tvNavigationDrawerView2 = this.navigationView;
        if (tvNavigationDrawerView2 != null) {
            tvNavigationDrawerView2.m12422Q(listM21618a, listM21619b, listM21620c, this.navDrawer);
        }
        ConstraintLayout constraintLayout = this.mainSideBar;
        if (constraintLayout != null) {
            constraintLayout.setOnClickListener(new View.OnClickListener() { // from class: E1.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    TvMainActivity.m11039L(this.f954e, view);
                }
            });
        }
        m11053Y();
        View viewFindViewById = findViewById(R.id.content);
        Intrinsics.m19858e(viewFindViewById, "findViewById(...)");
        m11054Z(viewFindViewById);
        Intent intent = getIntent();
        if (intent != null) {
            m11047R(intent);
        }
    }

    @Override // p202W3.NavigationFragmentActivity, p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: l */
    public void mo5422l(Intent intent) {
        super.mo5422l(intent);
        if (intent != null) {
            m11047R(intent);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity, android.view.KeyEvent.Callback
    public boolean onKeyDown(int keyCode, KeyEvent event) {
        if (keyCode == 4) {
            return super.onKeyDown(keyCode, event);
        }
        DrawerLayout drawerLayout = this.navDrawer;
        if (drawerLayout != null && !drawerLayout.isDrawerVisible(GravityCompat.START)) {
            return false;
        }
        if (keyCode == 22) {
            ConstraintLayout constraintLayout = this.mainSideBar;
            if (constraintLayout == null || constraintLayout.isFocusable()) {
                m11045O();
                return false;
            }
            m11045O();
        } else {
            TvNavigationDrawerView tvNavigationDrawerView = this.navigationView;
            if (tvNavigationDrawerView != null) {
                return tvNavigationDrawerView.m12419N(keyCode, event, this.navDrawer);
            }
        }
        return true;
    }
}
