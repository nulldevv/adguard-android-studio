package p255Z4;

import android.app.Activity;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import androidx.annotation.IdRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.MenuRes;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import androidx.navigation.p273ui.NavigationUI;
import androidx.p562lifecycle.ViewModelLazy;
import com.adguard.mobile.multikit.common.p300ui.extension.NavControllerExtensions;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;
import java.util.Set;
import p195T4.SymbioticActivity;
import p225W4.ListenerExtensions;
import p225W4.NavigationExtensions2;
import p323e7.Lazy5;
import p323e7.Unit;
import p496u4.BottomNavigationViewModel;
import p496u4.BottomSelectionIndicatorListener;
import p506v3.ActivityExtensions3;
import p506v3.ActivityViewModelLazy4;
import p506v3.ActivityViewModelLazy5;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z4.d, reason: use source file name */
/* JADX INFO: compiled from: BottomNavigationFragmentActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\"\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b&\u0018\u00002\u00020\u0001By\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004\u0012\b\b\u0001\u0010\b\u001a\u00020\u0004\u0012\b\b\u0001\u0010\t\u001a\u00020\u0004\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0001\u0010\u000b\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000f\u0010\u0010Be\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\u0006\u0010\b\u001a\u00020\u0004\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u000b\u001a\u00020\u0004\u0012\u000e\b\u0002\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\f\u0012\u000e\b\u0002\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f¢\u0006\u0004\b\u000f\u0010\u0013J\u0019\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0014¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u001b\u0010\u0018J\u0019\u0010\u001d\u001a\u00020\u00162\b\b\u0001\u0010\u001c\u001a\u00020\u0004H\u0004¢\u0006\u0004\b\u001d\u0010\u001eR\u0014\u0010\u0007\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001fR\u0014\u0010\b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\u001fR\u0014\u0010\t\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\u001fR\u0016\u0010\n\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010\u000b\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010\u001fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00040\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b'\u0010&R\"\u0010/\u001a\u00020(8\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.R\"\u00107\u001a\u0002008\u0004@\u0004X\u0084.¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010;\u001a\u0004\u0018\u0001008\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b9\u00104\"\u0004\b:\u00106R$\u0010C\u001a\u0004\u0018\u00010<8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@\"\u0004\bA\u0010BR\u001b\u0010I\u001a\u00020D8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bE\u0010F\u001a\u0004\bG\u0010HR\u001a\u0010N\u001a\u00020J8\u0014X\u0094\u0004¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b)\u0010M¨\u0006O"}, m34209d2 = {"LZ4/d;", "LZ4/l;", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "navGraphIdLambda", "navHostId", "layoutId", "bottomNavigationViewId", "bottomSelectionIndicatorId", "bottomDivLineId", "initialMenu", "", "destinationsWithoutBottomNav", "destinationsWithCustomWindowInsets", "<init>", "(Lkotlin/jvm/functions/Function1;IIIILjava/lang/Integer;ILjava/util/Set;Ljava/util/Set;)V", "navGraphId", "hideBottomNavFor", "(IIIIILjava/lang/Integer;ILjava/util/Set;Ljava/util/Set;)V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "v", "()V", "u", "id", "c0", "(I)V", "I", "w", "x", "y", "Ljava/lang/Integer;", "z", "A", "Ljava/util/Set;", "B", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "C", "Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "Y", "()Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "d0", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V", "bottomNavigationView", "Landroid/view/View;", "D", "Landroid/view/View;", "Z", "()Landroid/view/View;", "e0", "(Landroid/view/View;)V", "bottomSelectionIndicatorView", "E", "getBottomDivLine", "setBottomDivLine", "bottomDivLine", "Lu4/b;", "F", "Lu4/b;", "a0", "()Lu4/b;", "f0", "(Lu4/b;)V", "bottomSelectionListener", "Lu4/a;", "G", "Le7/g;", "b0", "()Lu4/a;", "vm", "LT4/d$a;", "H", "LT4/d$a;", "()LT4/d$a;", "edgeToEdgeParams", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class BottomNavigationFragmentActivity extends NavigationFragmentActivity {

    /* JADX INFO: renamed from: A, reason: from kotlin metadata */
    public final Set<Integer> destinationsWithoutBottomNav;

    /* JADX INFO: renamed from: B, reason: from kotlin metadata */
    public final Set<Integer> destinationsWithCustomWindowInsets;

    /* JADX INFO: renamed from: C, reason: from kotlin metadata */
    public BottomNavigationView bottomNavigationView;

    /* JADX INFO: renamed from: D, reason: from kotlin metadata */
    public View bottomSelectionIndicatorView;

    /* JADX INFO: renamed from: E, reason: from kotlin metadata */
    public View bottomDivLine;

    /* JADX INFO: renamed from: F, reason: from kotlin metadata */
    public BottomSelectionIndicatorListener bottomSelectionListener;

    /* JADX INFO: renamed from: G, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: H, reason: from kotlin metadata */
    public final SymbioticActivity.EdgeToEdgeParams edgeToEdgeParams;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final int layoutId;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public final int bottomNavigationViewId;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public final int bottomSelectionIndicatorId;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public final Integer bottomDivLineId;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public final int initialMenu;

    /* JADX INFO: renamed from: Z4.d$a */
    /* JADX INFO: compiled from: BottomNavigationFragmentActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/app/Activity;", "it", "", "a", "(Landroid/app/Activity;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Activity, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f12667e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10) {
            super(1);
            this.f12667e = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Activity it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(this.f12667e);
        }
    }

    /* JADX INFO: renamed from: Z4.d$b */
    /* JADX INFO: compiled from: BottomNavigationFragmentActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "it", "Le7/E;", "a", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<BottomNavigationView, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m14025a(BottomNavigationView it) {
            NavController navController;
            Intrinsics3.m34267g(it, "it");
            BottomSelectionIndicatorListener bottomSelectionListener = BottomNavigationFragmentActivity.this.getBottomSelectionListener();
            if (bottomSelectionListener != null && (navController = BottomNavigationFragmentActivity.this.getNavController()) != null) {
                navController.removeOnDestinationChangedListener(bottomSelectionListener);
            }
            BottomNavigationFragmentActivity bottomNavigationFragmentActivity = BottomNavigationFragmentActivity.this;
            BottomSelectionIndicatorListener bottomSelectionIndicatorListener = new BottomSelectionIndicatorListener(bottomNavigationFragmentActivity.m14017Z(), BottomNavigationFragmentActivity.this.m14016Y(), BottomNavigationFragmentActivity.this.m14019b0());
            NavController navController2 = BottomNavigationFragmentActivity.this.getNavController();
            if (navController2 != null) {
                navController2.addOnDestinationChangedListener(bottomSelectionIndicatorListener);
            }
            bottomNavigationFragmentActivity.m14023f0(bottomSelectionIndicatorListener);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BottomNavigationView bottomNavigationView) {
            m14025a(bottomNavigationView);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: Z4.d$c */
    /* JADX INFO: compiled from: BottomNavigationFragmentActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/google/android/material/bottomnavigation/BottomNavigationView;", "it", "Le7/E;", "a", "(Lcom/google/android/material/bottomnavigation/BottomNavigationView;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements Function1<BottomNavigationView, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f12670i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Integer f12671j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(int i10, Integer num) {
            super(1);
            this.f12670i = i10;
            this.f12671j = num;
        }

        /* JADX INFO: renamed from: a */
        public final void m14026a(BottomNavigationView it) {
            BottomSelectionIndicatorListener bottomSelectionListener;
            Intrinsics3.m34267g(it, "it");
            NavController navController = BottomNavigationFragmentActivity.this.getNavController();
            if (navController != null && (bottomSelectionListener = BottomNavigationFragmentActivity.this.getBottomSelectionListener()) != null) {
                bottomSelectionListener.m38337e(navController);
            }
            if (BottomNavigationFragmentActivity.this.m14016Y().getMenu().findItem(this.f12670i) != null) {
                int i10 = this.f12670i;
                Integer num = this.f12671j;
                if (num != null && i10 == num.intValue()) {
                    BottomNavigationFragmentActivity.this.m14016Y().setSelectedItemId(this.f12670i);
                    return;
                }
                NavController navController2 = BottomNavigationFragmentActivity.this.getNavController();
                Integer numM24003b = navController2 != null ? NavControllerExtensions.m24003b(navController2, this.f12671j, NavigationExtensions2.m13004a(BottomNavigationFragmentActivity.this.m14016Y())) : null;
                MenuItem menuItemFindItem = BottomNavigationFragmentActivity.this.m14016Y().getMenu().findItem(numM24003b != null ? numM24003b.intValue() : this.f12670i);
                if (menuItemFindItem == null) {
                    return;
                }
                menuItemFindItem.setChecked(true);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(BottomNavigationView bottomNavigationView) {
            m14026a(bottomNavigationView);
            return Unit.f31232a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BottomNavigationFragmentActivity(Function1<? super Activity, Integer> navGraphIdLambda, @IdRes int i10, @LayoutRes int i11, @IdRes int i12, @IdRes int i13, @IdRes Integer num, @MenuRes int i14, Set<Integer> destinationsWithoutBottomNav, Set<Integer> destinationsWithCustomWindowInsets) {
        super(navGraphIdLambda, i10);
        Intrinsics3.m34267g(navGraphIdLambda, "navGraphIdLambda");
        Intrinsics3.m34267g(destinationsWithoutBottomNav, "destinationsWithoutBottomNav");
        Intrinsics3.m34267g(destinationsWithCustomWindowInsets, "destinationsWithCustomWindowInsets");
        this.layoutId = i11;
        this.bottomNavigationViewId = i12;
        this.bottomSelectionIndicatorId = i13;
        this.bottomDivLineId = num;
        this.initialMenu = i14;
        this.destinationsWithoutBottomNav = destinationsWithoutBottomNav;
        this.destinationsWithCustomWindowInsets = destinationsWithCustomWindowInsets;
        this.vm = new ViewModelLazy(Reflection.m34216b(BottomNavigationViewModel.class), new ActivityViewModelLazy4(this), new ActivityExtensions3(null), new ActivityViewModelLazy5(null, this));
        this.edgeToEdgeParams = new SymbioticActivity.EdgeToEdgeParams(false, false, false, false, false, false, 61, null);
    }

    /* JADX INFO: renamed from: U */
    public static final void m14012U(BottomNavigationFragmentActivity this$0, MenuItem item) {
        NavController navController;
        NavDestination currentDestination;
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(item, "item");
        NavController navController2 = this$0.getNavController();
        if ((navController2 == null || (currentDestination = navController2.getCurrentDestination()) == null || item.getItemId() != currentDestination.getId()) && (navController = this$0.getNavController()) != null) {
            NavigationUI.onNavDestinationSelected(item, navController, false);
        }
    }

    /* JADX INFO: renamed from: V */
    public static final void m14013V(BottomNavigationFragmentActivity this$0, View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        BottomSelectionIndicatorListener bottomSelectionIndicatorListener;
        Intrinsics3.m34267g(this$0, "this$0");
        if (i12 - i10 == i16 - i14 || (bottomSelectionIndicatorListener = this$0.bottomSelectionListener) == null) {
            return;
        }
        bottomSelectionIndicatorListener.m38337e(this$0.getNavController());
    }

    /* JADX INFO: renamed from: W */
    public static final void m14014W(BottomNavigationFragmentActivity this$0, NavController navController, NavDestination destination, Bundle bundle) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(navController, "<anonymous parameter 0>");
        Intrinsics3.m34267g(destination, "destination");
        boolean zContains = this$0.destinationsWithoutBottomNav.contains(Integer.valueOf(destination.getId()));
        this$0.m14016Y().setVisibility(zContains ^ true ? 0 : 8);
        this$0.m14017Z().setVisibility(zContains ^ true ? 0 : 8);
        View view = this$0.bottomDivLine;
        if (view != null) {
            view.setVisibility(zContains ^ true ? 0 : 8);
        }
        this$0.m11516H(this$0.destinationsWithCustomWindowInsets.contains(Integer.valueOf(destination.getId())));
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: C, reason: from getter */
    public SymbioticActivity.EdgeToEdgeParams getEdgeToEdgeParams() {
        return this.edgeToEdgeParams;
    }

    /* JADX INFO: renamed from: Y */
    public final BottomNavigationView m14016Y() {
        BottomNavigationView bottomNavigationView = this.bottomNavigationView;
        if (bottomNavigationView != null) {
            return bottomNavigationView;
        }
        Intrinsics3.m34284x("bottomNavigationView");
        return null;
    }

    /* JADX INFO: renamed from: Z */
    public final View m14017Z() {
        View view = this.bottomSelectionIndicatorView;
        if (view != null) {
            return view;
        }
        Intrinsics3.m34284x("bottomSelectionIndicatorView");
        return null;
    }

    /* JADX INFO: renamed from: a0, reason: from getter */
    public final BottomSelectionIndicatorListener getBottomSelectionListener() {
        return this.bottomSelectionListener;
    }

    /* JADX INFO: renamed from: b0 */
    public final BottomNavigationViewModel m14019b0() {
        return (BottomNavigationViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m14020c0(@MenuRes int id) {
        NavDestination currentDestination;
        m14019b0().m38331c(id);
        int selectedItemId = m14016Y().getSelectedItemId();
        NavController navController = getNavController();
        Integer numValueOf = (navController == null || (currentDestination = navController.getCurrentDestination()) == null) ? null : Integer.valueOf(currentDestination.getId());
        m14016Y().getMenu().clear();
        m14016Y().inflateMenu(id);
        ListenerExtensions.m13000b(m14016Y(), new c(selectedItemId, numValueOf));
    }

    /* JADX INFO: renamed from: d0 */
    public final void m14021d0(BottomNavigationView bottomNavigationView) {
        Intrinsics3.m34267g(bottomNavigationView, "<set-?>");
        this.bottomNavigationView = bottomNavigationView;
    }

    /* JADX INFO: renamed from: e0 */
    public final void m14022e0(View view) {
        Intrinsics3.m34267g(view, "<set-?>");
        this.bottomSelectionIndicatorView = view;
    }

    /* JADX INFO: renamed from: f0 */
    public final void m14023f0(BottomSelectionIndicatorListener bottomSelectionIndicatorListener) {
        this.bottomSelectionListener = bottomSelectionIndicatorListener;
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        NavController navController;
        super.mo11517r(savedInstanceState);
        setContentView(this.layoutId);
        View viewFindViewById = findViewById(this.bottomNavigationViewId);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        m14021d0((BottomNavigationView) viewFindViewById);
        Integer num = this.bottomDivLineId;
        this.bottomDivLine = num != null ? findViewById(num.intValue()) : null;
        NavController navController2 = getNavController();
        if (navController2 != null) {
            NavigationUI.setupWithNavController((NavigationBarView) m14016Y(), navController2, false);
        }
        m14016Y().setOnItemReselectedListener(new NavigationBarView.OnItemReselectedListener() { // from class: Z4.a
            @Override // com.google.android.material.navigation.NavigationBarView.OnItemReselectedListener
            public final void onNavigationItemReselected(MenuItem menuItem) {
                BottomNavigationFragmentActivity.m14012U(this.f12651a, menuItem);
            }
        });
        View viewFindViewById2 = m14016Y().findViewById(this.bottomSelectionIndicatorId);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        m14022e0(viewFindViewById2);
        m14016Y().addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: Z4.b
            @Override // android.view.View.OnLayoutChangeListener
            public final void onLayoutChange(View view, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                BottomNavigationFragmentActivity.m14013V(this.f12652a, view, i10, i11, i12, i13, i14, i15, i16, i17);
            }
        });
        if (!(!this.destinationsWithoutBottomNav.isEmpty()) || (navController = getNavController()) == null) {
            return;
        }
        navController.addOnDestinationChangedListener(new NavController.OnDestinationChangedListener() { // from class: Z4.c
            @Override // androidx.navigation.NavController.OnDestinationChangedListener
            public final void onDestinationChanged(NavController navController3, NavDestination navDestination, Bundle bundle) {
                BottomNavigationFragmentActivity.m14014W(this.f12653a, navController3, navDestination, bundle);
            }
        });
    }

    @Override // p255Z4.NavigationFragmentActivity, p195T4.SymbioticActivity
    /* JADX INFO: renamed from: u */
    public void mo11520u(Bundle savedInstanceState) {
        Intrinsics3.m34267g(savedInstanceState, "savedInstanceState");
        if (m14019b0().getMenu() == 0) {
            m14019b0().m38331c(this.initialMenu);
        } else if (m14019b0().getMenu() != this.initialMenu) {
            m14020c0(m14019b0().getMenu());
        }
        super.mo11520u(savedInstanceState);
    }

    @Override // p255Z4.NavigationFragmentActivity, p195T4.SymbioticActivity
    /* JADX INFO: renamed from: v */
    public void mo11521v() {
        super.mo11521v();
        ListenerExtensions.m13000b(m14016Y(), new b());
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BottomNavigationFragmentActivity(int i10, int i11, int i12, int i13, int i14, Integer num, int i15, Set<Integer> hideBottomNavFor, Set<Integer> destinationsWithCustomWindowInsets) {
        this(new a(i10), i11, i12, i13, i14, num, i15, hideBottomNavFor, destinationsWithCustomWindowInsets);
        Intrinsics3.m34267g(hideBottomNavFor, "hideBottomNavFor");
        Intrinsics3.m34267g(destinationsWithCustomWindowInsets, "destinationsWithCustomWindowInsets");
    }
}
