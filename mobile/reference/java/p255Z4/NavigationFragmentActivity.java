package p255Z4;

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
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p195T4.SymbioticActivity;
import p323e7.Unit;
import p334f7._Collections;
import p363i3.C8499f;
import p488t7.InterfaceC10177a;
import p528x3.BundleExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: Z4.l, reason: use source file name */
/* JADX INFO: compiled from: NavigationFragmentActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\b&\u0018\u0000 32\u00020\u0001:\u00014B%\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB\u001b\b\u0016\u0012\u0006\u0010\t\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0014¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\u0015\u0010\u000eJ\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0016H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\fH\u0015¢\u0006\u0004\b\u001a\u0010\u0010J\u000f\u0010\u001b\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001b\u0010\u0010J\u000f\u0010\u001c\u001a\u00020\fH\u0007¢\u0006\u0004\b\u001c\u0010\u0010J%\u0010\u001f\u001a\u00020\f2\b\b\u0001\u0010\u001d\u001a\u00020\u00042\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u0016H\u0004¢\u0006\u0004\b\u001f\u0010 J\u0019\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010!H\u0002¢\u0006\u0004\b&\u0010'J\u0019\u0010(\u001a\u00020\f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b(\u0010\u0014R \u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u0014\u0010\u0006\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010$R$\u00102\u001a\u0004\u0018\u00010,8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101¨\u00065"}, m34209d2 = {"LZ4/l;", "LT4/d;", "Lkotlin/Function1;", "Landroid/app/Activity;", "", "navGraphIdLambda", "navHostId", "<init>", "(Lkotlin/jvm/functions/Function1;I)V", "navGraphId", "(II)V", "layoutResID", "Le7/E;", "w", "(I)V", "v", "()V", "Landroid/content/Intent;", "intent", "s", "(Landroid/content/Intent;)V", "Q", "Landroid/os/Bundle;", "savedInstanceState", "u", "(Landroid/os/Bundle;)V", "L", "O", "N", "resId", "args", "M", "(ILandroid/os/Bundle;)V", "Landroidx/fragment/app/Fragment;", "fragment", "", "I", "(Landroidx/fragment/app/Fragment;)Z", "J", "()Landroidx/fragment/app/Fragment;", "P", "q", "Lkotlin/jvm/functions/Function1;", "r", "Landroidx/navigation/NavController;", "Landroidx/navigation/NavController;", "K", "()Landroidx/navigation/NavController;", "setNavController", "(Landroidx/navigation/NavController;)V", "navController", "t", "b", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public abstract class NavigationFragmentActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: u */
    public static final AsyncLoggerDecorator f12699u = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(NavigationFragmentActivity.class)));

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final Function1<Activity, Integer> navGraphIdLambda;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final int navHostId;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public NavController navController;

    /* JADX INFO: renamed from: Z4.l$a */
    /* JADX INFO: compiled from: NavigationFragmentActivity.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/app/Activity;", "it", "", "a", "(Landroid/app/Activity;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<Activity, Integer> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f12703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i10) {
            super(1);
            this.f12703e = i10;
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(Activity it) {
            Intrinsics3.m34267g(it, "it");
            return Integer.valueOf(this.f12703e);
        }
    }

    /* JADX INFO: renamed from: Z4.l$c */
    /* JADX INFO: compiled from: NavigationFragmentActivity.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragmentActivity.this.mo14055L();
        }
    }

    public /* synthetic */ NavigationFragmentActivity(Function1 function1, int i10, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this((Function1<? super Activity, Integer>) function1, (i11 & 2) != 0 ? C8499f.f33200K : i10);
    }

    /* JADX INFO: renamed from: I */
    public final boolean m14052I(Fragment fragment) {
        return (fragment instanceof NavigationFragment) && ((NavigationFragment) fragment).mo14048v();
    }

    /* JADX INFO: renamed from: J */
    public final Fragment m14053J() {
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(this.navHostId);
        if (fragmentFindFragmentById == null || (childFragmentManager = fragmentFindFragmentById.getChildFragmentManager()) == null || (fragments = childFragmentManager.getFragments()) == null) {
            return null;
        }
        return (Fragment) _Collections.m28216n0(fragments);
    }

    /* JADX INFO: renamed from: K, reason: from getter */
    public final NavController getNavController() {
        return this.navController;
    }

    @MainThread
    /* JADX INFO: renamed from: L */
    public void mo14055L() {
        Fragment fragmentM14053J = m14053J();
        if (fragmentM14053J == null) {
            f12699u.warn("Unable to find current fragment!");
            return;
        }
        if (m14052I(fragmentM14053J)) {
            return;
        }
        Integer numM39795a = BundleExtensions.m39795a(fragmentM14053J.getArguments());
        if (numM39795a == null) {
            m14057N();
            return;
        }
        int iIntValue = numM39795a.intValue();
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack(iIntValue, false)) {
            try {
                NavController navController2 = this.navController;
                if (navController2 != null) {
                    navController2.navigate(iIntValue);
                }
            } catch (Exception e10) {
                f12699u.warn("Failed to navigate to back destination " + iIntValue, e10);
                m14057N();
            }
        }
    }

    /* JADX INFO: renamed from: M */
    public final void m14056M(@IdRes int resId, Bundle args) {
        NavController navController = this.navController;
        if (navController != null) {
            navController.navigate(resId, args);
        }
    }

    @MainThread
    /* JADX INFO: renamed from: N */
    public final void m14057N() {
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack()) {
            finishAfterTransition();
        }
    }

    @MainThread
    /* JADX INFO: renamed from: O */
    public final void m14058O() {
        Fragment fragmentM14053J = m14053J();
        if (fragmentM14053J == null) {
            m14057N();
            return;
        }
        Integer numM39795a = BundleExtensions.m39795a(fragmentM14053J.getArguments());
        if (numM39795a == null) {
            m14057N();
            return;
        }
        int iIntValue = numM39795a.intValue();
        NavController navController = this.navController;
        if (navController == null || !navController.popBackStack(iIntValue, false)) {
            try {
                NavController navController2 = this.navController;
                if (navController2 != null) {
                    navController2.navigate(iIntValue);
                }
            } catch (Exception e10) {
                f12699u.warn("Failed to navigate to back destination " + iIntValue, e10);
                m14057N();
            }
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m14059P(Intent intent) {
        NavDestination currentDestination;
        NavigationCommand navigationCommandM14033a = NavigationCommand.INSTANCE.m14033a(intent);
        if (navigationCommandM14033a == null || navigationCommandM14033a.getDestination() == 0) {
            return;
        }
        NavController navController = this.navController;
        if (navController == null || (currentDestination = navController.getCurrentDestination()) == null || currentDestination.getId() != navigationCommandM14033a.getDestination()) {
            for (int i10 : navigationCommandM14033a.getWayPoints()) {
                m14056M(i10, navigationCommandM14033a.getArgs());
            }
            m14056M(navigationCommandM14033a.getDestination(), navigationCommandM14033a.getArgs());
        }
    }

    /* JADX INFO: renamed from: Q */
    public void mo14060Q(int navGraphId) {
        NavController navController = this.navController;
        if (navController != null) {
            navController.setGraph(navGraphId);
        }
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: s */
    public void mo11518s(Intent intent) {
        super.mo11518s(intent);
        m14059P(intent);
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: u */
    public void mo11520u(Bundle savedInstanceState) {
        Intrinsics3.m34267g(savedInstanceState, "savedInstanceState");
        super.mo11520u(savedInstanceState);
        NavController navController = this.navController;
        if (navController != null) {
            navController.restoreState(savedInstanceState);
        }
        NavigationCommand.INSTANCE.m14033a(getIntent());
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: v */
    public void mo11521v() {
        super.mo11521v();
        m14059P(getIntent());
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: w */
    public void mo11522w(int layoutResID) {
        super.mo11522w(layoutResID);
        this.navController = androidx.navigation.Activity.findNavController(this, this.navHostId);
        mo14060Q(this.navGraphIdLambda.invoke(this).intValue());
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(this.navHostId);
        if (fragmentFindFragmentById != null) {
            HostBackCallback.m14028a(this, fragmentFindFragmentById, new c());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public NavigationFragmentActivity(Function1<? super Activity, Integer> navGraphIdLambda, @IdRes int i10) {
        Intrinsics3.m34267g(navGraphIdLambda, "navGraphIdLambda");
        this.navGraphIdLambda = navGraphIdLambda;
        this.navHostId = i10;
    }

    public NavigationFragmentActivity(int i10, int i11) {
        this(new a(i10), i11);
    }

    public /* synthetic */ NavigationFragmentActivity(int i10, int i11, int i12, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, (i12 & 2) != 0 ? C8499f.f33200K : i11);
    }
}
