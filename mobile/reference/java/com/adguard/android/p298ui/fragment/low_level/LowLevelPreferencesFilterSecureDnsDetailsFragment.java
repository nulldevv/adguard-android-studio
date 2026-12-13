package com.adguard.android.p298ui.fragment.low_level;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.storage.FilterSecureDnsType;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import java.util.Arrays;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p153P2.LowLevelPreferencesFilterSecureDnsViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\t\u001a\u00020\b*\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ-\u0010\u0011\u001a\u0004\u0018\u00010\u00042\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J!\u0010\u0014\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00042\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0003J\u0017\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\u001b\u0010\nJ/\u0010#\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0018\u0010.\u001a\u0004\u0018\u00010+8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b,\u0010-¨\u0006/"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/low_level/LowLevelPreferencesFilterSecureDnsDetailsFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/View;", "LC5/b;", "LP2/d$b;", "configurationHolder", "Le7/E;", "I", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "G", "(Landroid/view/View;)V", "holder", "J", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "Lcom/adguard/android/storage/FilterSecureDnsType;", "type", "", "selected", "LX4/a;", "colorStrategy", "H", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;Lcom/adguard/android/storage/FilterSecureDnsType;ZLX4/a;)V", "LP2/d;", "m", "Le7/g;", "F", "()LP2/d;", "viewModel", "LA2/b;", "n", "LA2/b;", "transitiveWarningHandler", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LowLevelPreferencesFilterSecureDnsDetailsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 viewModel;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$a */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LP2/d$b;", "holder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4924a extends Lambda implements Function1<OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f17361i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4924a(View view) {
            super(1);
            this.f17361i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m18334a(OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> holder) {
            Intrinsics3.m34267g(holder, "holder");
            LowLevelPreferencesFilterSecureDnsDetailsFragment.this.m18333J(this.f17361i, holder);
            LowLevelPreferencesFilterSecureDnsDetailsFragment.this.m18329I(this.f17361i, holder);
            TransitiveWarningHandler transitiveWarningHandler = LowLevelPreferencesFilterSecureDnsDetailsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> optionalHolder) {
            m18334a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$b */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4925b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17362a;

        public C4925b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17362a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17362a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17362a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$c */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4926c extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterSecureDnsType f17364i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4926c(FilterSecureDnsType filterSecureDnsType) {
            super(1);
            this.f17364i = filterSecureDnsType;
        }

        /* JADX INFO: renamed from: a */
        public final void m18335a(boolean z9) {
            LowLevelPreferencesFilterSecureDnsDetailsFragment.this.m18330F().m9515k(this.f17364i);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18335a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$d */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4927d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f17365e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$d$a */
        /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f17366e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f17366e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f17366e).m14362r(C7996l.f29580Yo)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4927d(View view) {
            super(0);
            this.f17365e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f17365e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f17365e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$e */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4928e extends Lambda implements InterfaceC10177a<Unit> {
        public C4928e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            LowLevelPreferencesFilterSecureDnsDetailsFragment.this.m18330F().m9511d();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$f */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4929f extends Lambda implements InterfaceC10177a<Unit> {
        public C4929f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(LowLevelPreferencesFilterSecureDnsDetailsFragment.this, new int[]{C7990f.f27964k5}, C7990f.f28084v4, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$g */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4930g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> f17369e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4930g(OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f17369e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            LowLevelPreferencesFilterSecureDnsViewModel.Configuration configurationM1363a = this.f17369e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getDnsProtectionEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$h */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4931h extends Lambda implements InterfaceC10177a<Unit> {
        public C4931h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(LowLevelPreferencesFilterSecureDnsDetailsFragment.this, C7990f.f28008o5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$i */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4932i extends Lambda implements InterfaceC10177a<Unit> {
        public C4932i() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(LowLevelPreferencesFilterSecureDnsDetailsFragment.this, C7990f.f28008o5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$j */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4933j extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> f17372e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4933j(OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f17372e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            LowLevelPreferencesFilterSecureDnsViewModel.Configuration configurationM1363a = this.f17372e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getManualProxyEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$k */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4934k extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> f17373e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4934k(OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f17373e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            LowLevelPreferencesFilterSecureDnsViewModel.Configuration configurationM1363a = this.f17373e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getPrivateDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$l */
    /* JADX INFO: compiled from: LowLevelPreferencesFilterSecureDnsDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4935l extends Lambda implements Function1<Boolean, Unit> {
        public C4935l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m18336a(boolean z9) {
            LowLevelPreferencesFilterSecureDnsDetailsFragment.this.m18330F().m9514j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m18336a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$m */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4936m extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17375e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4936m(String str) {
            super(0);
            this.f17375e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17375e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4937n extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17376e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4937n(Fragment fragment) {
            super(0);
            this.f17376e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17376e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4938o extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17377e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4938o(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17377e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17377e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4939p extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17378e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4939p(Lazy5 lazy5) {
            super(0);
            this.f17378e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17378e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.low_level.LowLevelPreferencesFilterSecureDnsDetailsFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4940q extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17379e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17380i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4940q(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17379e = interfaceC10177a;
            this.f17380i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17379e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17380i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public LowLevelPreferencesFilterSecureDnsDetailsFragment() {
        C4936m c4936m = new C4936m(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4938o(new C4937n(this)));
        this.viewModel = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(LowLevelPreferencesFilterSecureDnsViewModel.class), new C4939p(lazy5M27661a), new C4940q(null, lazy5M27661a), c4936m);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: I */
    public final void m18329I(View view, OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> optionalHolder) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C4927d c4927d = new C4927d(view);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29454Vo;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f29496Wo), (InterfaceC10177a) new C4928e(), (InterfaceC10177a) new C4929f(), (InterfaceC10177a) new C4930g(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i11 = C7996l.f28736Em;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f28779Fm), (InterfaceC10177a) new C4931h(), (InterfaceC10177a) new C4932i(), (InterfaceC10177a) new C4933j(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i12 = C7996l.f29666ap;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f29622Zo), (InterfaceC10177a) c4927d, (InterfaceC10177a) c4927d, (InterfaceC10177a) new C4934k(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: F */
    public final LowLevelPreferencesFilterSecureDnsViewModel m18330F() {
        return (LowLevelPreferencesFilterSecureDnsViewModel) this.viewModel.getValue();
    }

    /* JADX INFO: renamed from: G */
    public final void m18331G(View view) {
        RealTimeLiveData<OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration>> realTimeLiveDataM9512e = m18330F().m9512e();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM9512e.observe(viewLifecycleOwner, new C4925b(new C4924a(view)));
    }

    /* JADX INFO: renamed from: H */
    public final void m18332H(ConstructRTI view, FilterSecureDnsType type, boolean selected, ColorStrategy colorStrategy) {
        view.m24380v(selected, new C4926c(type));
        ViewColorStrategyExtensions.m13524e(view, colorStrategy);
    }

    /* JADX INFO: renamed from: J */
    public final void m18333J(View view, OptionalHolder<LowLevelPreferencesFilterSecureDnsViewModel.Configuration> holder) {
        LowLevelPreferencesFilterSecureDnsViewModel.Configuration configurationM1363a = holder.m1363a();
        if (configurationM1363a == null) {
            return;
        }
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
        constructITS.setMiddleTitle(C7996l.f29794dp);
        constructITS.setSwitchTalkback(C7996l.f29794dp);
        constructITS.m24350w(configurationM1363a.getFilterSecureDnsEnabled(), new C4935l());
        Intrinsics3.m34264d(constructITS);
        ViewColorStrategyExtensions.m13527h(constructITS, configurationM1363a.getColorStrategy());
        ConstructRTI constructRTI = (ConstructRTI) view.findViewById(C7990f.f27685L3);
        ConstructRTI constructRTI2 = (ConstructRTI) view.findViewById(C7990f.f27799V7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34264d(constructRTI);
        FilterSecureDnsType filterSecureDnsType = FilterSecureDnsType.FilterOnTheFly;
        m18332H(constructRTI, filterSecureDnsType, configurationM1363a.getFilterSecureDnsType() == filterSecureDnsType, configurationM1363a.getColorStrategy());
        Intrinsics3.m34264d(constructRTI2);
        FilterSecureDnsType filterSecureDnsType2 = FilterSecureDnsType.RedirectToDnsProxy;
        m18332H(constructRTI2, filterSecureDnsType2, configurationM1363a.getFilterSecureDnsType() == filterSecureDnsType2, configurationM1363a.getColorStrategy());
        Animation animation = Animation.f32811a;
        Intrinsics3.m34264d(animationView);
        Animation.m29564q(animation, animationView, new View[]{constructRTI, constructRTI2, constructITS}, null, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28182H1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m18330F().m9513g();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ((TextView) view.findViewById(C7990f.f28133z9)).setText(C7996l.f29794dp);
        ((TextView) view.findViewById(C7990f.f27990m9)).setText(C7996l.f29751cp);
        m18331G(view);
    }
}
