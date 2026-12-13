package com.adguard.android.p298ui.fragment.license_activation;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.graphics.Insets;
import androidx.core.view.OnApplyWindowInsetsListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.activity.MainActivity;
import com.adguard.android.p298ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.animation.LottieAnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.io.Serializable;
import p255Z4.NavigationTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7995k;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p337g.ActivityExtensions2;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p516w2.ActivationStrategy;
import p544z.EventRefererPage;
import p554I2.LicenseOrTrialSuccessActivationViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: LicenseOrTrialSuccessActivationFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001f2\u00020\u00012\u00020\u0002:\u0001 B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0018\u0010\u0004R\u001b\u0010\u001e\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006!"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/license_activation/LicenseOrTrialSuccessActivationFragment;", "LZ4/m;", "Lcom/adguard/mobile/multikit/common/telemetry/TelemetryTrackingAssistant;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "B", "()Lz/e;", "", "v", "()Z", "D", "LI2/N;", "k", "Le7/g;", "C", "()LI2/N;", "vm", "l", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class LicenseOrTrialSuccessActivationFragment extends NavigationTelemetryTrackingFragment implements TelemetryTrackingAssistant {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$b */
    /* JADX INFO: compiled from: LicenseOrTrialSuccessActivationFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/N$b;", "it", "Le7/E;", "a", "(LI2/N$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4858b extends Lambda implements Function1<LicenseOrTrialSuccessActivationViewModel.b, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f17156i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextView f17157j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstructITI f17158k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ View f17159l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ViewGroup f17160m;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4858b(TextView textView, TextView textView2, ConstructITI constructITI, View view, ViewGroup viewGroup) {
            super(1);
            this.f17156i = textView;
            this.f17157j = textView2;
            this.f17158k = constructITI;
            this.f17159l = view;
            this.f17160m = viewGroup;
        }

        /* JADX INFO: renamed from: a */
        public final void m18216a(LicenseOrTrialSuccessActivationViewModel.b it) {
            EventRefererPage eventRefererPage;
            String strM23996e;
            String strM23996e2;
            Intrinsics3.m34267g(it, "it");
            boolean z9 = it instanceof LicenseOrTrialSuccessActivationViewModel.b.a;
            if (z9) {
                eventRefererPage = EventRefererPage.FullVersionActivatedScreen;
            } else {
                if (!(it instanceof LicenseOrTrialSuccessActivationViewModel.b.Trial)) {
                    if (!(it instanceof LicenseOrTrialSuccessActivationViewModel.b.c)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FragmentExtensions.m23993b(LicenseOrTrialSuccessActivationFragment.this, false, null, 3, null);
                    return;
                }
                eventRefererPage = EventRefererPage.TrialStartedScreen;
            }
            TextView textView = this.f17156i;
            if (z9) {
                strM23996e = FragmentExtensions.m23996e(LicenseOrTrialSuccessActivationFragment.this, C7996l.f29763d0, new Object[0], null, 4, null);
            } else {
                if (!(it instanceof LicenseOrTrialSuccessActivationViewModel.b.Trial)) {
                    if (!(it instanceof LicenseOrTrialSuccessActivationViewModel.b.c)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FragmentExtensions.m23993b(LicenseOrTrialSuccessActivationFragment.this, false, null, 3, null);
                    return;
                }
                strM23996e = FragmentExtensions.m23996e(LicenseOrTrialSuccessActivationFragment.this, C7996l.f29806e0, new Object[0], null, 4, null);
            }
            textView.setText(strM23996e);
            if (z9) {
                this.f17157j.setVisibility(8);
            } else if (it instanceof LicenseOrTrialSuccessActivationViewModel.b.Trial) {
                this.f17157j.setVisibility(0);
                LicenseOrTrialSuccessActivationViewModel.b.Trial trial = (LicenseOrTrialSuccessActivationViewModel.b.Trial) it;
                this.f17157j.setText(trial.getExpirationDate() != null ? FragmentExtensions.m23996e(LicenseOrTrialSuccessActivationFragment.this, C7996l.f29678b0, new Object[]{trial.getExpirationDate()}, null, 4, null) : FragmentExtensions.m23996e(LicenseOrTrialSuccessActivationFragment.this, C7996l.f29720c0, new Object[0], null, 4, null));
            } else if (it instanceof LicenseOrTrialSuccessActivationViewModel.b.c) {
                FragmentExtensions.m23993b(LicenseOrTrialSuccessActivationFragment.this, false, null, 3, null);
                return;
            }
            ConstructITI constructITI = this.f17158k;
            if (z9) {
                strM23996e2 = FragmentExtensions.m23996e(LicenseOrTrialSuccessActivationFragment.this, C7996l.f29550Y, new Object[0], null, 4, null);
            } else {
                if (!(it instanceof LicenseOrTrialSuccessActivationViewModel.b.Trial)) {
                    if (!(it instanceof LicenseOrTrialSuccessActivationViewModel.b.c)) {
                        throw new NoWhenBranchMatchedException();
                    }
                    FragmentExtensions.m23993b(LicenseOrTrialSuccessActivationFragment.this, false, null, 3, null);
                    return;
                }
                strM23996e2 = FragmentExtensions.m23996e(LicenseOrTrialSuccessActivationFragment.this, C7996l.f29592Z, new Object[0], null, 4, null);
            }
            constructITI.setMiddleTitle(strM23996e2);
            Animation.m29565r(Animation.f32811a, new View[]{this.f17159l}, false, new View[]{this.f17160m}, false, null, 26, null);
            LicenseOrTrialSuccessActivationFragment licenseOrTrialSuccessActivationFragment = LicenseOrTrialSuccessActivationFragment.this;
            licenseOrTrialSuccessActivationFragment.mo9434i(licenseOrTrialSuccessActivationFragment.m18214C(), eventRefererPage);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LicenseOrTrialSuccessActivationViewModel.b bVar) {
            m18216a(bVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$c */
    /* JADX INFO: compiled from: LicenseOrTrialSuccessActivationFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C4859c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f17161a;

        public C4859c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f17161a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f17161a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f17161a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$d */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4860d extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f17162e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4860d(String str) {
            super(0);
            this.f17162e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f17162e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$e */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4861e extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f17163e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4861e(Fragment fragment) {
            super(0);
            this.f17163e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f17163e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$f */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4862f extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17164e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4862f(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f17164e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f17164e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$g */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4863g extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f17165e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4863g(Lazy5 lazy5) {
            super(0);
            this.f17165e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f17165e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.license_activation.LicenseOrTrialSuccessActivationFragment$h */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4864h extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f17166e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f17167i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4864h(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f17166e = interfaceC10177a;
            this.f17167i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f17166e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f17167i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public LicenseOrTrialSuccessActivationFragment() {
        C4860d c4860d = new C4860d(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C4862f(new C4861e(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(LicenseOrTrialSuccessActivationViewModel.class), new C4863g(lazy5M27661a), new C4864h(null, lazy5M27661a), c4860d);
    }

    /* JADX INFO: renamed from: E */
    public static final WindowInsetsCompat m18207E(View view, WindowInsetsCompat insets) {
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(insets, "insets");
        Insets insets2 = insets.getInsets(WindowInsetsCompat.Type.navigationBars());
        Intrinsics3.m34266f(insets2, "getInsets(...)");
        view.setPadding(view.getPaddingLeft(), view.getPaddingTop(), view.getPaddingRight(), insets2.bottom);
        return insets;
    }

    /* JADX INFO: renamed from: F */
    public static final void m18208F(LicenseOrTrialSuccessActivationFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18215D();
    }

    /* JADX INFO: renamed from: G */
    public static final void m18209G(LicenseOrTrialSuccessActivationFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m18215D();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.OtherActivityScreen;
    }

    /* JADX INFO: renamed from: C */
    public final LicenseOrTrialSuccessActivationViewModel m18214C() {
        return (LicenseOrTrialSuccessActivationViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: D */
    public final void m18215D() {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Navigation2 navigation2 = Navigation2.f32346a;
        Bundle bundle = new Bundle();
        bundle.putBoolean("navigate to about license", true);
        Unit unit = Unit.f31232a;
        Navigation2.m29032x(navigation2, activity, MainActivity.class, bundle, null, null, 0, 56, null);
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        FragmentActivity activity = getActivity();
        if (activity != null) {
            ActivityExtensions2.m28725a(activity);
        }
        return inflater.inflate(C7991g.f28303b1, container, false);
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intent intent;
        Bundle extras;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        FragmentActivity activity = getActivity();
        Serializable serializable = (activity == null || (intent = activity.getIntent()) == null || (extras = intent.getExtras()) == null) ? null : extras.getSerializable("LICENSE_OR_TRIAL_SUCCESS_ACTIVATION_STRATEGY_KEY");
        ActivationStrategy activationStrategy = serializable instanceof ActivationStrategy ? (ActivationStrategy) serializable : null;
        if (activationStrategy == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        TextView textView = (TextView) view.findViewById(C7990f.f28133z9);
        TextView textView2 = (TextView) view.findViewById(C7990f.f27990m9);
        ConstructITI constructITI = (ConstructITI) view.findViewById(C7990f.f27619F3);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C7990f.f28071u2);
        View viewFindViewById = view.findViewById(C7990f.f28109x7);
        ViewCompat.setOnApplyWindowInsetsListener(viewGroup, new OnApplyWindowInsetsListener() { // from class: S1.a
            @Override // androidx.core.view.OnApplyWindowInsetsListener
            public final WindowInsetsCompat onApplyWindowInsets(View view2, WindowInsetsCompat windowInsetsCompat) {
                return LicenseOrTrialSuccessActivationFragment.m18207E(view2, windowInsetsCompat);
            }
        });
        ((Button) view.findViewById(C7990f.f28065t7)).setOnClickListener(new View.OnClickListener() { // from class: S1.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LicenseOrTrialSuccessActivationFragment.m18208F(this.f8981e, view2);
            }
        });
        ((ImageView) view.findViewById(C7990f.f27939i2)).setOnClickListener(new View.OnClickListener() { // from class: S1.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LicenseOrTrialSuccessActivationFragment.m18209G(this.f8982e, view2);
            }
        });
        LottieAnimationView lottieAnimationView = (LottieAnimationView) view.findViewById(C7990f.f27759S0);
        lottieAnimationView.setAnimation(C7995k.f28528k);
        lottieAnimationView.m24196H();
        RealTimeLiveData<LicenseOrTrialSuccessActivationViewModel.b> realTimeLiveDataM5125f = m18214C().m5125f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5125f.observe(viewLifecycleOwner, new C4859c(new C4858b(textView, textView2, constructITI, viewFindViewById, viewGroup)));
        m18214C().m5126g(activationStrategy);
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        m18215D();
        return true;
    }
}
