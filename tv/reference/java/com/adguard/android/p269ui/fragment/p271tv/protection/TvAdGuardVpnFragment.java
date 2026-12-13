package com.adguard.android.p269ui.fragment.p271tv.protection;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p516lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p516lifecycle.Lifecycle;
import androidx.p516lifecycle.LifecycleOwner;
import androidx.p516lifecycle.Observer;
import androidx.p516lifecycle.ViewModelProvider;
import androidx.p516lifecycle.ViewModelStore;
import androidx.p516lifecycle.ViewModelStoreOwner;
import androidx.p516lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.joran.action.Action;
import com.adguard.android.p269ui.fragment.p271tv.protection.TvAdGuardVpnFragment;
import com.adguard.mobile.multikit.common.p274ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p274ui.view.construct.p276tv.TvConstructITS;
import p016B6.InterfaceC0107a;
import p058G3.TvDialog3;
import p202W3.NavigationFragment;
import p251b2.TvAdGuardVpnViewModel;
import p263c4.MarketRedirectFallback;
import p263c4.Navigation2;
import p263c4.RealTimeLiveData;
import p284d4.Animation;
import p289e.C5310e;
import p289e.C5311f;
import p289e.C5312g;
import p289e.C5315j;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p376m6.Unit;
import p492y2.ViewModelFactory;
import p522kotlin.Function;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionAdapter;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: TvAdGuardVpnFragment.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\"\u001a\u00020\u000e2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000eH\u0002¢\u0006\u0004\b$\u0010\u0003J)\u0010(\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u001e2\b\u0010'\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b*\u0010+R\u001b\u00101\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00108\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b6\u00107R\u0018\u0010<\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b:\u0010;R\u0018\u0010@\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b>\u0010?R\u0018\u0010B\u001a\u0004\u0018\u0001098\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bA\u0010;¨\u0006C"}, m19802d2 = {"Lcom/adguard/android/ui/fragment/tv/protection/TvAdGuardVpnFragment;", "LW3/e;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Lm6/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "Lb2/c$c;", "config", "v", "(Lb2/c$c;)V", "Lb2/c$d;", "note", "w", "(Lb2/c$d;)V", "Lb2/c$e;", "effect", "y", "(Lb2/c$e;)V", "", Action.NAME_ATTRIBUTE, "", "navGraphId", "D", "(Ljava/lang/String;I)V", "B", "downloadUrl", "packageName", "sourceView", "C", "(Ljava/lang/String;Ljava/lang/String;Landroid/view/View;)V", "E", "(Ljava/lang/String;Landroid/view/View;)V", "Lb2/c;", "j", "Lm6/g;", "x", "()Lb2/c;", "vm", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "k", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "l", "Landroid/view/View;", "content", "Landroid/widget/Button;", "m", "Landroid/widget/Button;", "getVpnButton", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "n", "Lcom/adguard/mobile/multikit/common/ui/view/construct/tv/TvConstructITS;", "integrationSwitch", "o", "openVpnButton", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class TvAdGuardVpnFragment extends NavigationFragment {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public View content;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public Button getVpnButton;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TvConstructITS integrationSwitch;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public Button openVpnButton;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$a */
    /* JADX INFO: compiled from: TvAdGuardVpnFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class C4008a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f10395a;

        static {
            int[] iArr = new int[TvAdGuardVpnViewModel.d.values().length];
            try {
                iArr[TvAdGuardVpnViewModel.d.None.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TvAdGuardVpnViewModel.d.UpdateAdGuard.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TvAdGuardVpnViewModel.d.UpdateVpn.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TvAdGuardVpnViewModel.d.Failure.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f10395a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$b */
    /* JADX INFO: compiled from: TvAdGuardVpnFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"", "checked", "Lm6/E;", "a", "(Z)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4009b extends Lambda implements Function1<Boolean, Unit> {
        public C4009b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11593a(boolean z9) {
            TvConstructITS tvConstructITS = TvAdGuardVpnFragment.this.integrationSwitch;
            if (tvConstructITS != null) {
                tvConstructITS.setCheckedQuietly(!z9);
            }
            TvAdGuardVpnFragment.this.m11591x().m9740k();
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m11593a(bool.booleanValue());
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$c */
    /* JADX INFO: compiled from: TvAdGuardVpnFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/c$c;", "config", "Lm6/E;", "a", "(Lb2/c$c;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4010c extends Lambda implements Function1<TvAdGuardVpnViewModel.c, Unit> {
        public C4010c() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11594a(TvAdGuardVpnViewModel.c config) {
            View view;
            Intrinsics.m19859f(config, "config");
            AnimationView animationView = TvAdGuardVpnFragment.this.progress;
            if (animationView == null || (view = TvAdGuardVpnFragment.this.content) == null) {
                return;
            }
            TvAdGuardVpnFragment.this.m11589v(config);
            Animation.m14339o(Animation.f12118a, animationView, view, null, 4, null);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvAdGuardVpnViewModel.c cVar) {
            m11594a(cVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$d */
    /* JADX INFO: compiled from: TvAdGuardVpnFragment.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Lb2/c$e;", "effect", "Lm6/E;", "a", "(Lb2/c$e;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4011d extends Lambda implements Function1<TvAdGuardVpnViewModel.e, Unit> {
        public C4011d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m11595a(TvAdGuardVpnViewModel.e effect) {
            Intrinsics.m19859f(effect, "effect");
            TvAdGuardVpnFragment.this.m11592y(effect);
        }

        @Override // p522kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(TvAdGuardVpnViewModel.e eVar) {
            m11595a(eVar);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$e */
    /* JADX INFO: compiled from: TvAdGuardVpnFragment.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4012e extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f10400i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ View f10401j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4012e(String str, View view) {
            super(0);
            this.f10400i = str;
            this.f10401j = view;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TvAdGuardVpnFragment.this.m11588E(this.f10400i, this.f10401j);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$f */
    /* JADX INFO: compiled from: TvAdGuardVpnFragment.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public static final class C4013f implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f10402a;

        public C4013f(Function1 function) {
            Intrinsics.m19859f(function, "function");
            this.f10402a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics.m19854a(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p522kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f10402a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p516lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f10402a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$g */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4014g extends Lambda implements InterfaceC0107a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f10403e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4014g(String str) {
            super(0);
            this.f10403e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f10403e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4015h extends Lambda implements InterfaceC0107a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f10404e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4015h(Fragment fragment) {
            super(0);
            this.f10404e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final Fragment invoke() {
            return this.f10404e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$i */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4016i extends Lambda implements InterfaceC0107a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10405e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4016i(InterfaceC0107a interfaceC0107a) {
            super(0);
            this.f10405e = interfaceC0107a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f10405e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$j */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4017j extends Lambda implements InterfaceC0107a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f10406e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4017j(Lazy5 lazy5) {
            super(0);
            this.f10406e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m26431viewModels$lambda1(this.f10406e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.tv.protection.TvAdGuardVpnFragment$k */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C4018k extends Lambda implements InterfaceC0107a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC0107a f10407e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f10408i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4018k(InterfaceC0107a interfaceC0107a, Lazy5 lazy5) {
            super(0);
            this.f10407e = interfaceC0107a;
            this.f10408i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p016B6.InterfaceC0107a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC0107a interfaceC0107a = this.f10407e;
            if (interfaceC0107a != null && (creationExtras = (CreationExtras) interfaceC0107a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM26431viewModels$lambda1 = FragmentViewModelLazy.m26431viewModels$lambda1(this.f10408i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM26431viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM26431viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public TvAdGuardVpnFragment() {
        C4014g c4014g = new C4014g(null);
        Lazy5 lazy5M21606b = LazyJVM.m21606b(Lazy7.NONE, new C4016i(new C4015h(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m19809b(TvAdGuardVpnViewModel.class), new C4017j(lazy5M21606b), new C4018k(null, lazy5M21606b), c4014g);
    }

    /* JADX INFO: renamed from: A */
    public static final void m11574A(TvAdGuardVpnFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11591x().m9742m();
    }

    /* JADX INFO: renamed from: z */
    public static final void m11584z(TvAdGuardVpnFragment this$0, View view) {
        Intrinsics.m19859f(this$0, "this$0");
        this$0.m11591x().m9739j();
    }

    /* JADX INFO: renamed from: B */
    public final void m11585B() {
        Intent launchIntentForPackage;
        Context context = getContext();
        if (context == null || (launchIntentForPackage = context.getPackageManager().getLaunchIntentForPackage("com.adguard.vpn")) == null) {
            return;
        }
        startActivity(launchIntentForPackage);
    }

    /* JADX INFO: renamed from: C */
    public final void m11586C(String downloadUrl, String packageName, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2.f8517a.m10271k(activity, packageName, new MarketRedirectFallback.Direct(new C4012e(downloadUrl, sourceView)));
    }

    /* JADX INFO: renamed from: D */
    public final void m11587D(String name, int navGraphId) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        Intrinsics.m19858e(lifecycle, "<get-lifecycle>(...)");
        TvDialog3.m1732d(name, activity, lifecycle, navGraphId, 0, null, null, 48, null);
    }

    /* JADX INFO: renamed from: E */
    public final void m11588E(String downloadUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Lifecycle lifecycle = getLifecycle();
        int i9 = C5312g.f12482e;
        Bundle bundle = new Bundle();
        bundle.putString("tv-adguard-vpn-download-url", downloadUrl);
        Intrinsics.m19856c(lifecycle);
        TvDialog3.m1732d("Learn more about AdGuard VPN", activity, lifecycle, i9, 0, bundle, sourceView, 16, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.m19859f(inflater, "inflater");
        return inflater.inflate(C5311f.f12402J, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m11591x().m9743n();
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics.m19859f(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.progress = (AnimationView) view.findViewById(C5310e.f12326e1);
        this.content = view.findViewById(C5310e.f12308Z);
        this.getVpnButton = (Button) view.findViewById(C5310e.f12234A0);
        this.integrationSwitch = (TvConstructITS) view.findViewById(C5310e.f12252G0);
        this.openVpnButton = (Button) view.findViewById(C5310e.f12317b1);
        Button button = this.getVpnButton;
        if (button != null) {
            button.setOnClickListener(new View.OnClickListener() { // from class: K1.a
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvAdGuardVpnFragment.m11584z(this.f2528e, view2);
                }
            });
        }
        Button button2 = this.openVpnButton;
        if (button2 != null) {
            button2.setOnClickListener(new View.OnClickListener() { // from class: K1.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TvAdGuardVpnFragment.m11574A(this.f2529e, view2);
                }
            });
        }
        TvConstructITS tvConstructITS = this.integrationSwitch;
        if (tvConstructITS != null) {
            tvConstructITS.setOnSwitchCheckedChangeListener(new C4009b());
        }
        RealTimeLiveData<TvAdGuardVpnViewModel.c> realTimeLiveDataM9737h = m11591x().m9737h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9737h.observe(viewLifecycleOwner, new C4013f(new C4010c()));
        RealTimeLiveData<TvAdGuardVpnViewModel.e> realTimeLiveDataM9738i = m11591x().m9738i();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics.m19858e(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9738i.observe(viewLifecycleOwner2, new C4013f(new C4011d()));
    }

    /* JADX INFO: renamed from: v */
    public final void m11589v(TvAdGuardVpnViewModel.c config) {
        if (Intrinsics.m19854a(config, TvAdGuardVpnViewModel.c.a.f7960a)) {
            Button button = this.getVpnButton;
            if (button != null) {
                button.setVisibility(0);
            }
            TvConstructITS tvConstructITS = this.integrationSwitch;
            if (tvConstructITS != null) {
                tvConstructITS.setVisibility(8);
            }
            Button button2 = this.openVpnButton;
            if (button2 == null) {
                return;
            }
            button2.setVisibility(8);
            return;
        }
        if (config instanceof TvAdGuardVpnViewModel.c.Integration) {
            Button button3 = this.getVpnButton;
            if (button3 != null) {
                button3.setVisibility(8);
            }
            TvConstructITS tvConstructITS2 = this.integrationSwitch;
            if (tvConstructITS2 != null) {
                tvConstructITS2.setVisibility(0);
            }
            Button button4 = this.openVpnButton;
            if (button4 != null) {
                button4.setVisibility(0);
            }
            TvConstructITS tvConstructITS3 = this.integrationSwitch;
            if (tvConstructITS3 != null) {
                tvConstructITS3.setCheckedQuietly(((TvAdGuardVpnViewModel.c.Integration) config).getChecked());
            }
            m11590w(((TvAdGuardVpnViewModel.c.Integration) config).getNote());
        }
    }

    /* JADX INFO: renamed from: w */
    public final void m11590w(TvAdGuardVpnViewModel.d note) {
        TvConstructITS tvConstructITS = this.integrationSwitch;
        if (tvConstructITS == null) {
            return;
        }
        int i9 = C4008a.f10395a[note.ordinal()];
        if (i9 == 1) {
            tvConstructITS.setMiddleNote((CharSequence) null);
            return;
        }
        if (i9 == 2) {
            tvConstructITS.setMiddleNote(C5315j.f12624S2);
        } else if (i9 == 3) {
            tvConstructITS.setMiddleNote(C5315j.f12629T2);
        } else {
            if (i9 != 4) {
                return;
            }
            tvConstructITS.setMiddleNote(C5315j.f12619R2);
        }
    }

    /* JADX INFO: renamed from: x */
    public final TvAdGuardVpnViewModel m11591x() {
        return (TvAdGuardVpnViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: y */
    public final void m11592y(TvAdGuardVpnViewModel.e effect) {
        if (effect instanceof TvAdGuardVpnViewModel.e.RedirectToMarket) {
            TvAdGuardVpnViewModel.e.RedirectToMarket redirectToMarket = (TvAdGuardVpnViewModel.e.RedirectToMarket) effect;
            m11586C(redirectToMarket.getDownloadUrl(), redirectToMarket.getPackageName(), this.getVpnButton);
            return;
        }
        if (effect instanceof TvAdGuardVpnViewModel.e.ShowQrDialog) {
            m11588E(((TvAdGuardVpnViewModel.e.ShowQrDialog) effect).getDownloadUrl(), this.getVpnButton);
            return;
        }
        if (Intrinsics.m19854a(effect, TvAdGuardVpnViewModel.e.c.f7966a)) {
            m11587D("Disable integration", C5312g.f12490m);
            return;
        }
        if (Intrinsics.m19854a(effect, TvAdGuardVpnViewModel.e.C7754e.f7968a)) {
            m11587D("Update AdGuard", C5312g.f12499v);
        } else if (Intrinsics.m19854a(effect, TvAdGuardVpnViewModel.e.f.f7969a)) {
            m11587D("Update AdGuard VPN", C5312g.f12500w);
        } else if (Intrinsics.m19854a(effect, TvAdGuardVpnViewModel.e.a.f7963a)) {
            m11585B();
        }
    }
}
