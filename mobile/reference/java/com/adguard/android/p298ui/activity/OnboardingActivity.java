package com.adguard.android.p298ui.activity;

import android.os.Bundle;
import androidx.navigation.NavController;
import androidx.navigation.NavGraph;
import androidx.p561activity.ComponentActivity;
import androidx.p562lifecycle.ViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingDisplayStrategy;
import com.adguard.android.p298ui.viewmodel.onboarding.OnboardingViewModel;
import p255Z4.NavigationFragmentActivity;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7993i;
import p323e7.Lazy5;
import p323e7.NoWhenBranchMatchedException;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: OnboardingActivity.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u0014B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0014¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\r8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/activity/OnboardingActivity;", "LZ4/l;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "Le7/E;", "r", "(Landroid/os/Bundle;)V", "", "navGraphId", "Q", "(I)V", "Lcom/adguard/android/ui/viewmodel/onboarding/a;", "v", "Le7/g;", "R", "()Lcom/adguard/android/ui/viewmodel/onboarding/a;", "vm", "w", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class OnboardingActivity extends NavigationFragmentActivity {

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.OnboardingActivity$b */
    /* JADX INFO: compiled from: OnboardingActivity.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C4586b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f16234a;

        static {
            int[] iArr = new int[OnboardingDisplayStrategy.values().length];
            try {
                iArr[OnboardingDisplayStrategy.Base.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingDisplayStrategy.Additional.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[OnboardingDisplayStrategy.Full.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f16234a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.OnboardingActivity$c */
    /* JADX INFO: compiled from: ActivityExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/c", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4587c extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f16235e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4587c(String str) {
            super(0);
            this.f16235e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f16235e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.OnboardingActivity$d */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/a", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4588d extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ComponentActivity f16236e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4588d(ComponentActivity componentActivity) {
            super(0);
            this.f16236e = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return this.f16236e.getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.activity.OnboardingActivity$e */
    /* JADX INFO: compiled from: ActivityViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/b", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4589e extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f16237e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ComponentActivity f16238i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4589e(InterfaceC10177a interfaceC10177a, ComponentActivity componentActivity) {
            super(0);
            this.f16237e = interfaceC10177a;
            this.f16238i = componentActivity;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f16237e;
            return (interfaceC10177a == null || (creationExtras = (CreationExtras) interfaceC10177a.invoke()) == null) ? this.f16238i.getDefaultViewModelCreationExtras() : creationExtras;
        }
    }

    public OnboardingActivity() {
        super(C7993i.f28505e, 0, 2, (DefaultConstructorMarker) null);
        this.vm = new ViewModelLazy(Reflection.m34216b(OnboardingViewModel.class), new C4588d(this), new C4587c(null), new C4589e(null, this));
    }

    @Override // p255Z4.NavigationFragmentActivity
    /* JADX INFO: renamed from: Q */
    public void mo14060Q(int navGraphId) {
        int i10;
        NavController navController = getNavController();
        if (navController != null) {
            NavGraph navGraphInflate = navController.getNavInflater().inflate(navGraphId);
            int i11 = C4586b.f16234a[m17311R().getStrategy().ordinal()];
            if (i11 == 1) {
                i10 = C7990f.f27889d7;
            } else if (i11 == 2) {
                i10 = C7990f.f27878c7;
            } else {
                if (i11 != 3) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = C7990f.f27889d7;
            }
            navGraphInflate.setStartDestination(i10);
            navController.setGraph(navGraphInflate);
        }
    }

    /* JADX INFO: renamed from: R */
    public final OnboardingViewModel m17311R() {
        return (OnboardingViewModel) this.vm.getValue();
    }

    @Override // p195T4.SymbioticActivity
    /* JADX INFO: renamed from: r */
    public void mo11517r(Bundle savedInstanceState) {
        super.mo11517r(savedInstanceState);
        m17311R().m23648S(getIntent().getIntExtra("display_strategy_code", OnboardingDisplayStrategy.Base.getCode()));
        m17311R().m23643N(getIntent().getBooleanExtra("navigated_from_preferences", false));
        setContentView(C7991g.f28227O4);
    }
}
