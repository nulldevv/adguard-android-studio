package p148Q3;

import androidx.annotation.IdRes;
import androidx.annotation.MainThread;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
import java.util.List;
import p016B6.InterfaceC0107a;
import p193V3.TvFocusableNavigationFragment2;
import p202W3.HostBackCallback;
import p376m6.Unit;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: Q3.g, reason: use source file name */
/* JADX INFO: compiled from: TvSymbioticActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0016\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0014¢\u0006\u0004\b\b\u0010\u0005J\u000f\u0010\t\u001a\u00020\u0007H\u0015¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"LQ3/g;", "LQ3/d;", "", "navHostId", "<init>", "(I)V", "layoutResID", "Lm6/E;", "p", "A", "()V", "q", "I", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class TvSymbioticActivity extends SymbioticActivity {

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final int navHostId;

    /* JADX INFO: renamed from: Q3.g$a */
    /* JADX INFO: compiled from: TvSymbioticActivity.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Unit> {
        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvSymbioticActivity.this.mo5441A();
        }
    }

    public TvSymbioticActivity(@IdRes int i9) {
        this.navHostId = i9;
    }

    @MainThread
    /* JADX INFO: renamed from: A */
    public void mo5441A() {
        NavController navController;
        FragmentManager childFragmentManager;
        List<Fragment> fragments;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(this.navHostId);
        Fragment fragment = (fragmentFindFragmentById == null || (childFragmentManager = fragmentFindFragmentById.getChildFragmentManager()) == null || (fragments = childFragmentManager.getFragments()) == null) ? null : (Fragment) _Collections.m21925o0(fragments);
        if ((fragment instanceof TvFocusableNavigationFragment2) && ((TvFocusableNavigationFragment2) fragment).mo7336l()) {
            return;
        }
        NavHostFragment navHostFragment = fragmentFindFragmentById instanceof NavHostFragment ? (NavHostFragment) fragmentFindFragmentById : null;
        if (navHostFragment == null || (navController = navHostFragment.getNavController()) == null || !navController.popBackStack()) {
            finishAfterTransition();
        }
    }

    @Override // p148Q3.SymbioticActivity
    /* JADX INFO: renamed from: p */
    public void mo5426p(int layoutResID) {
        super.mo5426p(layoutResID);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(this.navHostId);
        if (fragmentFindFragmentById != null) {
            HostBackCallback.m7320a(this, fragmentFindFragmentById, new a());
        }
    }
}
