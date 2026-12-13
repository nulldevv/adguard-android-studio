package com.adguard.android.p298ui.fragment.protection.dns;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.text.HtmlCompat;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import com.adguard.android.p298ui.fragment.protection.dns.DnsModuleFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.Arrays;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p026C5.OptionalHolder;
import p032D1.Links;
import p056F5.Localization;
import p081I0.OutboundProxy;
import p113L2.DnsModuleViewModel;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p351h2.DnsServerTypeExtensions;
import p354h5.Animation;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DnsModuleFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u0013\u0010\u0016\u001a\u00020\u000e*\u00020\nH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u001b\u001a\u00020\u000e*\u00020\n2\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u0018H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001b\u0010 \u001a\u00020\u000e*\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!R\u001b\u0010'\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010+R\u001b\u00101\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010$\u001a\u0004\b/\u00100R\u0018\u00105\u001a\u0004\u0018\u0001028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b3\u00104R\u0018\u00109\u001a\u0004\u0018\u0001068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b7\u00108¨\u0006:"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsModuleFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "I", "()Lz/e;", "onResume", "onDestroyView", "M", "(Landroid/view/View;)V", "LC5/b;", "LL2/d$b;", "configurationHolder", "P", "(Landroid/view/View;LC5/b;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "LL2/d$c;", "selectedServer", "O", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LL2/d$c;)V", "LD1/h;", "m", "Le7/g;", "J", "()LD1/h;", "links", "LF5/f;", "n", "K", "()LF5/f;", "localization", "LL2/d;", "o", "L", "()LL2/d;", "vm", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "Landroid/widget/ImageView;", "q", "Landroid/widget/ImageView;", "dnsIcon", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsModuleFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ImageView dnsIcon;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LL2/d$b;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6018a extends Lambda implements Function1<OptionalHolder<DnsModuleViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21852i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$a */
        /* JADX INFO: compiled from: DnsModuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsModuleFragment f21853e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsModuleViewModel.Configuration f21854i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsModuleFragment dnsModuleFragment, DnsModuleViewModel.Configuration configuration) {
                super(1);
                this.f21853e = dnsModuleFragment;
                this.f21854i = configuration;
            }

            /* JADX INFO: renamed from: a */
            public final void m21441a(boolean z9) {
                this.f21853e.m21436L().m7585o(z9);
                ImageView imageView = this.f21853e.dnsIcon;
                if (imageView != null) {
                    ViewColorStrategyExtensions.m13526g(imageView, this.f21854i.getColorStrategy());
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m21441a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$b */
        /* JADX INFO: compiled from: DnsModuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsModuleFragment f21855e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsModuleFragment dnsModuleFragment) {
                super(1);
                this.f21855e = dnsModuleFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21442a(Bundle initNavDestination) {
                Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
                BundleExtensions.m39803i(initNavDestination, this.f21855e.mo9433c());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                m21442a(bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$c */
        /* JADX INFO: compiled from: DnsModuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsModuleFragment f21856e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsModuleFragment dnsModuleFragment) {
                super(1);
                this.f21856e = dnsModuleFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21443a(boolean z9) {
                this.f21856e.m21436L().m7584n(z9);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m21443a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$d */
        /* JADX INFO: compiled from: DnsModuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsModuleFragment f21857e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(DnsModuleFragment dnsModuleFragment) {
                super(1);
                this.f21857e = dnsModuleFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21444a(Bundle initNavDestination) {
                Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
                BundleExtensions.m39803i(initNavDestination, this.f21857e.mo9433c());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                m21444a(bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$a$e */
        /* JADX INFO: compiled from: DnsModuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f21858e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(AnimationView animationView) {
                super(0);
                this.f21858e = animationView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f21858e.m24171e();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6018a(View view) {
            super(1);
            this.f21852i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21440a(OptionalHolder<DnsModuleViewModel.Configuration> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            DnsModuleViewModel.Configuration configurationM1363a = configurationHolder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            ImageView imageView = DnsModuleFragment.this.dnsIcon;
            if (imageView != null) {
                ViewColorStrategyExtensions.m13526g(imageView, configurationM1363a.getColorStrategy());
            }
            DnsModuleFragment.this.m21439P(this.f21852i, configurationHolder);
            TransitiveWarningHandler transitiveWarningHandler = DnsModuleFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
            View viewFindViewById = this.f21852i.findViewById(C7990f.f27567A6);
            ConstructITS constructITS = (ConstructITS) viewFindViewById;
            constructITS.m24350w(configurationM1363a.getDnsProtectionEnabled(), new a(DnsModuleFragment.this, configurationM1363a));
            Intrinsics3.m34264d(constructITS);
            ViewColorStrategyExtensions.m13527h(constructITS, configurationM1363a.getColorStrategy());
            StartImage.a.m37260a(constructITS, C7989e.f27432a1, false, 2, null);
            constructITS.setStartIconTintByColorStrategy(configurationM1363a.getColorStrategy());
            DnsModuleFragment dnsModuleFragment = DnsModuleFragment.this;
            View viewM14038m = NavigationFragment.m14038m(dnsModuleFragment, this.f21852i, C7990f.f27885d3, C7990f.f27969l, null, new b(dnsModuleFragment), 4, null);
            ConstructITDS constructITDS = (ConstructITDS) viewM14038m;
            constructITDS.m24276u(configurationM1363a.getDnsFilteringEnabled(), new c(DnsModuleFragment.this));
            ViewColorStrategyExtensions.m13527h(constructITDS, configurationM1363a.getColorStrategy());
            DnsModuleFragment dnsModuleFragment2 = DnsModuleFragment.this;
            DnsModuleFragment.this.m21438O((ConstructITI) NavigationFragment.m14038m(dnsModuleFragment2, this.f21852i, C7990f.f27613E8, C7990f.f27980m, null, new d(dnsModuleFragment2), 4, null), configurationM1363a.getSelectedServer());
            AnimationView animationView = (AnimationView) this.f21852i.findViewById(C7990f.f28109x7);
            Animation animation = Animation.f32811a;
            Intrinsics3.m34264d(animationView);
            animation.m29573n(animationView, new View[]{this.f21852i.findViewById(C7990f.f27679K8)}, new e(animationView));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DnsModuleViewModel.Configuration> optionalHolder) {
            m21440a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$b */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6019b implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21859a;

        public C6019b(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21859a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21859a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21859a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$c */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6020c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<DnsModuleViewModel.Configuration> f21861i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6020c(OptionalHolder<DnsModuleViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21861i = optionalHolder;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            OutboundProxy selectedProxy;
            Integer id;
            DnsModuleFragment dnsModuleFragment = DnsModuleFragment.this;
            int[] iArr = {C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5, C7990f.f27975l5, C7990f.f27986m5};
            int i10 = C7990f.f27598D4;
            Bundle bundle = new Bundle();
            DnsModuleViewModel.Configuration configurationM1363a = this.f21861i.m1363a();
            if (configurationM1363a != null && (selectedProxy = configurationM1363a.getSelectedProxy()) != null && (id = selectedProxy.getId()) != null) {
                bundle.putInt("current_proxy_id", id.intValue());
            }
            Unit unit = Unit.f31232a;
            dnsModuleFragment.m14047s(iArr, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$d */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6021d extends Lambda implements InterfaceC10177a<Unit> {
        public C6021d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(DnsModuleFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$e */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6022e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f21863e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$e$a */
        /* JADX INFO: compiled from: DnsModuleFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f21864e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f21864e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f21864e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6022e(View view) {
            super(0);
            this.f21863e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f21863e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f21863e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$f */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6023f extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsModuleViewModel.Configuration> f21865e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6023f(OptionalHolder<DnsModuleViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21865e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsModuleViewModel.Configuration configurationM1363a;
            DnsModuleViewModel.Configuration configurationM1363a2 = this.f21865e.m1363a();
            if (configurationM1363a2 != null) {
                z9 = configurationM1363a2.getPrivateDnsEnabled() && (configurationM1363a = this.f21865e.m1363a()) != null && configurationM1363a.getDnsProtectionEnabled();
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$g */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6024g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsModuleViewModel.Configuration> f21866e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6024g(OptionalHolder<DnsModuleViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21866e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsModuleViewModel.Configuration configurationM1363a;
            DnsModuleViewModel.Configuration configurationM1363a2 = this.f21866e.m1363a();
            if (configurationM1363a2 != null) {
                z9 = configurationM1363a2.getManualProxyEnabled() && (configurationM1363a = this.f21866e.m1363a()) != null && configurationM1363a.getDnsProtectionEnabled();
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$h */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6025h extends Lambda implements InterfaceC10177a<Unit> {
        public C6025h() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsModuleFragment.this.m21436L().m7580g();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$i */
    /* JADX INFO: compiled from: DnsModuleFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6026i extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsModuleViewModel.Configuration> f21868e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6026i(OptionalHolder<DnsModuleViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21868e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:11:0x0022  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsModuleViewModel.Configuration configurationM1363a;
            DnsModuleViewModel.Configuration configurationM1363a2 = this.f21868e.m1363a();
            if (configurationM1363a2 != null) {
                z9 = configurationM1363a2.getFakeDnsEnabled() && (configurationM1363a = this.f21868e.m1363a()) != null && configurationM1363a.getDnsProtectionEnabled();
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$j */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6027j extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21869e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6027j(String str) {
            super(0);
            this.f21869e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f21869e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$k */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6028k extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21870e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6028k(String str) {
            super(0);
            this.f21870e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f21870e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsModuleFragment$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6029l extends Lambda implements InterfaceC10177a<DnsModuleViewModel> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21871e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6029l(String str) {
            super(0);
            this.f21871e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [L2.d, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final DnsModuleViewModel invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(DnsModuleViewModel.class), this.f21871e);
        }
    }

    public DnsModuleFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C6027j(null));
        this.localization = LazyJVM.m27662b(new C6028k(null));
        this.vm = LazyJVM.m27662b(new C6029l(null));
    }

    /* JADX INFO: renamed from: J */
    private final Links m21432J() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: K */
    private final Localization m21433K() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: N */
    public static final void m21434N(View view, DnsModuleFragment this$0, View view2) {
        Intrinsics3.m34267g(view, "$view");
        Intrinsics3.m34267g(this$0, "this$0");
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m21432J().mo1629S("screen_dns_main"), null, false, 12, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: I, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.DnsProtectionScreen;
    }

    /* JADX INFO: renamed from: L */
    public final DnsModuleViewModel m21436L() {
        return (DnsModuleViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final void m21437M(View view) {
        RealTimeLiveData<OptionalHolder<DnsModuleViewModel.Configuration>> realTimeLiveDataM7581h = m21436L().m7581h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM7581h.observe(viewLifecycleOwner, new C6019b(new C6018a(view)));
    }

    /* JADX INFO: renamed from: O */
    public final void m21438O(ConstructITI constructITI, DnsModuleViewModel.c cVar) {
        String string;
        if (cVar instanceof DnsModuleViewModel.c.a) {
            DnsModuleViewModel.c.a aVar = (DnsModuleViewModel.c.a) cVar;
            string = aVar.getServer().getName() + " (" + constructITI.getContext().getString(DnsServerTypeExtensions.m29512a(aVar.getServer().getType())) + ")";
        } else if (cVar instanceof DnsModuleViewModel.c.b) {
            DnsModuleViewModel.c.b bVar = (DnsModuleViewModel.c.b) cVar;
            string = bVar.getDnsProvider().m6258f(m21433K()) + " (" + constructITI.getContext().getString(DnsServerTypeExtensions.m29512a(bVar.getServer().getType())) + ")";
        } else {
            if (!Intrinsics3.m34262b(cVar, DnsModuleViewModel.c.C10953c.f6553a)) {
                throw new NoWhenBranchMatchedException();
            }
            string = constructITI.getContext().getString(C7996l.f28743Et);
            Intrinsics3.m34266f(string, "getString(...)");
        }
        constructITI.setMiddleSummary(FragmentExtensions.m23996e(this, C7996l.f29628Zu, new Object[]{string}, null, 4, null));
    }

    /* JADX INFO: renamed from: P */
    public final void m21439P(View view, OptionalHolder<DnsModuleViewModel.Configuration> optionalHolder) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C6021d c6021d = new C6021d();
        C6022e c6022e = new C6022e(view);
        C6020c c6020c = new C6020c(optionalHolder);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29843ev;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{view.getContext().getString(C7996l.f29929gv)}, 1)), 63)), view.getContext().getText(C7996l.f29757cv), (InterfaceC10177a) c6022e, (InterfaceC10177a) c6022e, (InterfaceC10177a) new C6023f(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i11 = C7996l.f29843ev;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[]{view.getContext().getString(C7996l.f29886fv)}, 1)), 63)), view.getContext().getText(C7996l.f29715bv), (InterfaceC10177a) c6021d, (InterfaceC10177a) c6021d, (InterfaceC10177a) new C6024g(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i12 = C7996l.f29800dv;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f29672av), (InterfaceC10177a) new C6025h(), (InterfaceC10177a) c6020c, (InterfaceC10177a) new C6026i(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28156D0, container, false);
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
        m21436L().m7583k();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        view.findViewById(C7990f.f27608E3).setOnClickListener(new View.OnClickListener() { // from class: h2.E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                DnsModuleFragment.m21434N(view, this, view2);
            }
        });
        this.dnsIcon = (ImageView) view.findViewById(C7990f.f27896e3);
        m21437M(view);
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21436L(), null, 1, null);
    }
}
