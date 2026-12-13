package com.adguard.android.p298ui.fragment.private_browser_onboarding;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.android.p298ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment;
import java.util.Arrays;
import p152P1.BackButtonTelemetryTrackingFragment;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p488t7.InterfaceC10177a;
import p505v2.RelatedToPrivateBrowserOnboarding;
import p505v2.RelatedToPrivateBrowserOnboardingExtensions;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p554I2.PrivateBrowserOnboardingViewModel;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: PrivateBrowserOnboardingCreateWidgetFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J-\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\f\u0010\rJ!\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/private_browser_onboarding/PrivateBrowserOnboardingCreateWidgetFragment;", "LP1/j;", "Lv2/x;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "D", "()Lz/e;", "LI2/Q;", "m", "Le7/g;", "E", "()LI2/Q;", "vm", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateBrowserOnboardingCreateWidgetFragment extends BackButtonTelemetryTrackingFragment implements RelatedToPrivateBrowserOnboarding {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(PrivateBrowserOnboardingViewModel.class), new C5697b(this), new C5698c(null, this), new C5696a(null));

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$a */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5696a extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20512e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5696a(String str) {
            super(0);
            this.f20512e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20512e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$b */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5697b extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20513e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5697b(Fragment fragment) {
            super(0);
            this.f20513e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            ViewModelStore viewModelStore = this.f20513e.requireActivity().getViewModelStore();
            Intrinsics3.m34266f(viewModelStore, "requireActivity().viewModelStore");
            return viewModelStore;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.private_browser_onboarding.PrivateBrowserOnboardingCreateWidgetFragment$c */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5698c extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20514e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Fragment f20515i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5698c(InterfaceC10177a interfaceC10177a, Fragment fragment) {
            super(0);
            this.f20514e = interfaceC10177a;
            this.f20515i = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20514e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            CreationExtras defaultViewModelCreationExtras = this.f20515i.requireActivity().getDefaultViewModelCreationExtras();
            Intrinsics3.m34266f(defaultViewModelCreationExtras, "requireActivity().defaultViewModelCreationExtras");
            return defaultViewModelCreationExtras;
        }
    }

    /* JADX INFO: renamed from: F */
    public static final void m20509F(PrivateBrowserOnboardingCreateWidgetFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        RelatedToPrivateBrowserOnboardingExtensions.m39269a(this$0, this$0.getActivity(), this$0.m20512E(), this$0.mo9433c());
    }

    /* JADX INFO: renamed from: G */
    public static final void m20510G(PrivateBrowserOnboardingCreateWidgetFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        RelatedToPrivateBrowserOnboardingExtensions.m39269a(this$0, this$0.getActivity(), this$0.m20512E(), this$0.mo9433c());
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: D, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.PrivateBrowserOnboardingScreen;
    }

    /* JADX INFO: renamed from: E */
    public final PrivateBrowserOnboardingViewModel m20512E() {
        return (PrivateBrowserOnboardingViewModel) this.vm.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28242R1, container, false);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        View viewFindViewById = view.findViewById(C7990f.f27939i2);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28065t7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        Button button = (Button) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C7990f.f27990m9);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        TextView textView = (TextView) viewFindViewById3;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29670at;
        textView.setText(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63));
        imageView.setOnClickListener(new View.OnClickListener() { // from class: c2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PrivateBrowserOnboardingCreateWidgetFragment.m20509F(this.f14717e, view2);
            }
        });
        button.setOnClickListener(new View.OnClickListener() { // from class: c2.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                PrivateBrowserOnboardingCreateWidgetFragment.m20510G(this.f14718e, view2);
            }
        });
    }
}
