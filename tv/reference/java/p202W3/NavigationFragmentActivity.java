package p202W3;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavController;
import androidx.navigation.NavDestination;
import java.util.List;
import p003A2.BundleExtensions;
import p016B6.InterfaceC0107a;
import p148Q3.SymbioticActivity;
import p362l2.C6505e;
import p376m6.Unit;
import p386n6._Collections;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: W3.f, reason: use source file name */
/* JADX INFO: compiled from: NavigationFragmentActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 62\u00020\u0001:\u0001\"B%\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0015¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u0010J\u000f\u0010\u001d\u001a\u00020\u001cH\u0005¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001f\u0010\u0010J%\u0010\"\u001a\u00020\f2\b\b\u0001\u0010 \u001a\u00020\u00042\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\b\"\u0010#J\u0019\u0010&\u001a\u00020\u001c2\b\u0010%\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b&\u0010'J\u0011\u0010(\u001a\u0004\u0018\u00010$H\u0002¢\u0006\u0004\b(\u0010)J\u0019\u0010*\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b*\u0010\u0014R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b-\u0010\u0015R$\u00105\u001a\u0004\u0018\u00010.8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u00104¨\u00067"}, m19802d2 = {"LW3/f;", "LQ3/d;", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "navGraphIdLambda", "navHostId", "<init>", "(Lkotlin/jvm/functions/Function1;I)V", "navGraphId", "(II)V", "layoutResID", "Lm6/E;", "p", "(I)V", "o", "()V", "Landroid/content/Intent;", "intent", "l", "(Landroid/content/Intent;)V", "I", "Landroid/os/Bundle;", "savedInstanceState", "n", "(Landroid/os/Bundle;)V", "E", "G", "", "A", "()Z", "F", "resId", "args", "b", "(ILandroid/os/Bundle;)V", "Landroidx/fragment/app/Fragment;", "fragment", "B", "(Landroidx/fragment/app/Fragment;)Z", "C", "()Landroidx/fragment/app/Fragment;", "H", "q", "Lkotlin/jvm/functions/Function1;", "r", "Landroidx/navigation/NavController;", "s", "Landroidx/navigation/NavController;", "D", "()Landroidx/navigation/NavController;", "setNavController", "(Landroidx/navigation/NavController;)V", "navController", "t", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public abstract class NavigationFragmentActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: u */
    public static final AsyncLoggerDecorator f6113u = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(NavigationFragmentActivity.class)));

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Function1<Activity, Integer> navGraphIdLambda;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int navHostId;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public NavController navController;

    /* JADX INFO: renamed from: W3.f$a */
    /* JADX INFO: compiled from: NavigationFragmentActivity.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroid/app/Activity;", "it", "", "a", "(Landroid/app/Activity;)Ljava/lang/Integer;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Activity, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f6117e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i9) {
            super(1);
            this.f6117e = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Activity it) {
            Intrinsics.m19859f(it, "it");
            return Integer.valueOf(this.f6117e);
        }
    }

    /* JADX INFO: renamed from: W3.f$c */
    /* JADX INFO: compiled from: NavigationFragmentActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {
        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragmentActivity.this.mo7344E();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationFragmentActivity(Function1<? super Activity, Integer> navGraphIdLambda, @IdRes int i9) {
        Intrinsics.m19859f(navGraphIdLambda, "navGraphIdLambda");
        this.navGraphIdLambda = navGraphIdLambda;
        this.navHostId = i9;
    }

    @MainThread
    /* JADX INFO: renamed from: A */
    public final boolean m7340A() {
        return m7341B(m7342C());
    }

    /* JADX INFO: renamed from: B */
    public final boolean m7341B(Fragment fragment) {
        return (fragment instanceof NavigationFragment) && ((NavigationFragment) fragment).mo7336l();
    }

    /* JADX INFO: renamed from: C */
    public final Fragment m7342C() {
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(this.navHostId);
        if (fragmentFindFragmentById == null || (childFragmentManager = fragmentFindFragmentById.getChildFragmentManager()) == null || (fragments = childFragmentManager.getFragments()) == null) {
            return null;
        }
        return (Fragment) _Collections.m21925o0(fragments);
    }

    /* JADX INFO: renamed from: D, reason: from getter */
    public final NavController getNavController() {
        return this.navController;
    }

    @MainThread
    /* JADX INFO: renamed from: E */
    public void mo7344E() {
        Fragment fragmentM7342C = m7342C();
        if (fragmentM7342C == null) {
            f6113u.warn("Unable to find current fragment!");
            return;
        }
        if (m7341B(fragmentM7342C)) {
            return;
        }
        Integer numM69a = BundleExtensions.m69a(fragmentM7342C.getArguments());
        if (numM69a == null) {
            m7345F();
            return;
        }
        int iIntValue = numM69a.intValue();
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack(iIntValue, false)) {
            try {
                NavController navController2 = this.navController;
                if (navController2 != null) {
                    navController2.navigate(iIntValue);
                }
            } catch (Exception e9) {
                f6113u.warn("Failed to navigate to back destination " + iIntValue, e9);
                m7345F();
            }
        }
    }

    @MainThread
    /* JADX INFO: renamed from: F */
    public final void m7345F() {
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack()) {
            finishAfterTransition();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: G */
    public final void m7346G() {
        Fragment fragmentM7342C = m7342C();
        if (fragmentM7342C == null) {
            m7345F();
            return;
        }
        Integer numM69a = BundleExtensions.m69a(fragmentM7342C.getArguments());
        if (numM69a == null) {
            m7345F();
            return;
        }
        int iIntValue = numM69a.intValue();
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack(iIntValue, false)) {
            try {
                NavController navController2 = this.navController;
                if (navController2 != null) {
                    navController2.navigate(iIntValue);
                }
            } catch (Exception e9) {
                f6113u.warn("Failed to navigate to back destination " + iIntValue, e9);
                m7345F();
            }
        }
    }

    /* JADX INFO: renamed from: H */
    public final void m7347H(Intent intent) {
        NavDestination currentDestination;
        NavigationCommand navigationCommandM7325a = NavigationCommand.INSTANCE.m7325a(intent);
        if (navigationCommandM7325a == null || navigationCommandM7325a.getDestination() == 0) {
            return;
        }
        NavController navController = this.navController;
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != navigationCommandM7325a.getDestination()) {
            for (int i9 : navigationCommandM7325a.getWayPoints()) {
                m7349b(i9, navigationCommandM7325a.getArgs());
            }
            m7349b(navigationCommandM7325a.getDestination(), navigationCommandM7325a.getArgs());
        }
    }

    /* JADX INFO: renamed from: I */
    public void m7348I(int navGraphId) {
        NavController navController = this.navController;
        if (navController != null) {
            navController.setGraph(navGraphId);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m7349b(@IdRes int resId, Bundle args) {
        NavController navController = this.navController;
        if (navController != null) {
            navController.navigate(resId, args);
        }
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: l */
    public void mo5422l(Intent intent) {
        super.mo5422l(intent);
        m7347H(intent);
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: n */
    public void mo5424n(Bundle savedInstanceState) {
        Intrinsics.m19859f(savedInstanceState, "savedInstanceState");
        super.mo5424n(savedInstanceState);
        NavController navController = this.navController;
        if (navController != null) {
            navController.restoreState(savedInstanceState);
        }
        NavigationCommand.INSTANCE.m7325a(getIntent());
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: o */
    public void mo5425o() {
        super.mo5425o();
        m7347H(getIntent());
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: p */
    public void mo5426p(int layoutResID) {
        super.mo5426p(layoutResID);
        this.navController = androidx.navigation.Activity.findNavController(this, this.navHostId);
        m7348I(this.navGraphIdLambda.invoke(this).intValue());
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(this.navHostId);
        if (fragmentFindFragmentById != null) {
            HostBackCallback.m7320a(this, fragmentFindFragmentById, new c());
        }
    }

    public NavigationFragmentActivity(int i9, int i10) {
        this(new a(i9), i10);
    }

    public /* synthetic */ NavigationFragmentActivity(int i9, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i9, (i11 & 2) != 0 ? C6505e.f17017M : i10);
    }
}
