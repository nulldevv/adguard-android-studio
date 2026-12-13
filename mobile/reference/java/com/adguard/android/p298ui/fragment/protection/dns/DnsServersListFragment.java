package com.adguard.android.p298ui.fragment.protection.dns;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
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
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.dns.DnsServersListFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p056F5.Localization;
import p081I0.OutboundProxy;
import p084I3.DnsProvider;
import p084I3.DnsServer;
import p084I3.FeaturedDnsServer;
import p113L2.DnsServersViewModel;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
import p266a5.Snack;
import p266a5.SnackMessageBuilder;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p351h2.AddDnsServerData;
import p351h2.DnsServerNavigationEvents2;
import p351h2.DnsServersListFragment2;
import p351h2.DnsServersListFragment3;
import p407m3.Bus;
import p440p3.Subscription2;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p544z.EventRefererPage;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1337E;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers4;
import p557N4.SwipeHandlers5;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DnsServersListFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0005XYZ[\\B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0015\u0010\u0003J\u000f\u0010\u0016\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0016\u0010\u0003J\u0017\u0010\u0019\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u001c\u001a\u00020\u001bH\u0002¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\u001f2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b%\u0010&J\u0019\u0010)\u001a\u00020\u000e2\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J!\u0010+\u001a\u00020\u000e*\u00020\n2\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0!H\u0002¢\u0006\u0004\b+\u0010,J\u001f\u00100\u001a\u00060/R\u00020\u0000*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b0\u00101J%\u00104\u001a\f\u0012\b\u0012\u000603R\u00020\u000002*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b4\u00105J%\u00106\u001a\f\u0012\b\u0012\u000603R\u00020\u000002*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b6\u00105J%\u00108\u001a\f\u0012\b\u0012\u000607R\u00020\u000002*\u00020\"2\u0006\u0010.\u001a\u00020-H\u0002¢\u0006\u0004\b8\u00105R\u0018\u0010 \u001a\u0004\u0018\u00010\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010=\u001a\u0004\u0018\u00010$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u0018\u0010A\u001a\u0004\u0018\u00010>8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010KR\u001b\u0010Q\u001a\u00020M8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010D\u001a\u0004\bO\u0010PR$\u0010W\u001a\u0012\u0012\u0004\u0012\u00020S0Rj\b\u0012\u0004\u0012\u00020S`T8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bU\u0010V¨\u0006]"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "LZ4/m;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "R", "()Lz/e;", "onResume", "onPause", "onDestroyView", "Lh2/b;", "dnsServerEvent", "X", "(Lh2/b;)V", "Lh2/a;", "dnsServerData", "W", "(Lh2/a;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LL2/f$e;", "configurationHolder", "LN4/Q;", "Z", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "", "serverName", "b0", "(Ljava/lang/String;)V", "a0", "(Landroid/view/View;LC5/b;)V", "", "warningIsShown", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;", "Q", "(LL2/f$e;Z)Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;", "", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;", "P", "(LL2/f$e;Z)Ljava/util/List;", "U", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;", "S", "k", "Landroidx/recyclerview/widget/RecyclerView;", "l", "LN4/Q;", "assistant", "LA2/b;", "m", "LA2/b;", "transitiveWarningHandler", "Lm3/e;", "n", "Le7/g;", "w", "()Lm3/e;", "bus", "LL2/f;", "o", "V", "()LL2/f;", "vm", "LF5/f;", "p", "T", "()LF5/f;", "localization", "Ljava/util/ArrayList;", "Lp3/a;", "Lkotlin/collections/ArrayList;", "q", "Ljava/util/ArrayList;", "subscriptions", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsServersListFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final ArrayList<Subscription2> subscriptions;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$A */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6052A extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsServersViewModel.Configuration> f21951e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6052A(OptionalHolder<DnsServersViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21951e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsServersViewModel.Configuration configurationM1363a = this.f21951e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getFakeDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$B */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6053B extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21952e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6053B(String str) {
            super(0);
            this.f21952e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f21952e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$C */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6054C extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21953e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6054C(String str) {
            super(0);
            this.f21953e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f21953e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$D */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6055D extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21954e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6055D(String str) {
            super(0);
            this.f21954e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21954e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$E */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6056E extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21955e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6056E(Fragment fragment) {
            super(0);
            this.f21955e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21955e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$F */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6057F extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21956e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6057F(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21956e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21956e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$G */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6058G extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21957e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6058G(Lazy5 lazy5) {
            super(0);
            this.f21957e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21957e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$H */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6059H extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21958e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21959i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6059H(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21958e = interfaceC10177a;
            this.f21959i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21958e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21959i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$a */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;", "LN4/A;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6060a extends C1333A<C6060a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$a$a */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServersListFragment f21961e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsServersListFragment dnsServersListFragment) {
                super(3);
                this.f21961e = dnsServersListFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21528c(DnsServersListFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f28002o, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m21529b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28998Ku);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                final DnsServersListFragment dnsServersListFragment = this.f21961e;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.L
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsServersListFragment.C6060a.a.m21528c(dnsServersListFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21529b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$a$b */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6060a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21962e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6060a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$a$c */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6060a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21963e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6060a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6060a() {
            super(C7991g.f28319d3, new a(DnsServersListFragment.this), null, b.f21962e, c.f21963e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B5\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u000e\u001a\u0004\b\u0014\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u000e\u001a\u0004\b\u0016\u0010\u0010R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0017\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;", "LN4/E;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "", "selected", "LC5/a;", "selectedHolder", "integrationOrOutboundProxyEnabled", "warningIsShown", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;ZLC5/a;ZZLX4/a;)V", "g", "Z", "getSelected", "()Z", "h", "LC5/a;", IntegerTokenConverter.CONVERTER_KEY, "k", "j", "getWarningIsShown", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6061b extends C1337E<C6061b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean selected;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> selectedHolder;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean integrationOrOutboundProxyEnabled;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean warningIsShown;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ DnsServersListFragment f21969l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f21970e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f21971i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f21972j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f21973k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ DnsServersListFragment f21974l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ boolean f21975m;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsServersListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11410a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f21976e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsServersListFragment f21977i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ boolean f21978j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11410a(Holder<Boolean> holder, DnsServersListFragment dnsServersListFragment, boolean z9) {
                    super(1);
                    this.f21976e = holder;
                    this.f21977i = dnsServersListFragment;
                    this.f21978j = z9;
                }

                /* JADX INFO: renamed from: a */
                public final void m21538a(boolean z9) {
                    this.f21976e.m1362b(Boolean.TRUE);
                    this.f21977i.m21523V().m7650I();
                    if (this.f21978j) {
                        return;
                    }
                    DnsServersListFragment dnsServersListFragment = this.f21977i;
                    dnsServersListFragment.m21526b0(FragmentExtensions.m23996e(dnsServersListFragment, C7996l.f28956Ju, new Object[0], null, 4, null));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21538a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9, boolean z10, ColorStrategy colorStrategy, Holder<Boolean> holder, DnsServersListFragment dnsServersListFragment, boolean z11) {
                super(3);
                this.f21970e = z9;
                this.f21971i = z10;
                this.f21972j = colorStrategy;
                this.f21973k = holder;
                this.f21974l = dnsServersListFragment;
                this.f21975m = z11;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m21536c(DnsServersListFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                NavigationFragment.m14040p(this$0, C7990f.f27991n, null, 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m21537b(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                int i10;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28956Ju);
                if (this.f21970e) {
                    i10 = this.f21971i ? C7996l.f28830Gu : C7996l.f28872Hu;
                } else {
                    i10 = C7996l.f28914Iu;
                }
                view.setMiddleSummary(i10);
                view.setCompoundButtonTalkback(C7996l.f28956Ju);
                view.m24380v(this.f21970e, new C11410a(this.f21973k, this.f21974l, this.f21975m));
                final DnsServersListFragment dnsServersListFragment = this.f21974l;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.M
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsServersListFragment.C6061b.a.m21536c(dnsServersListFragment, view2);
                    }
                });
                ViewColorStrategyExtensions.m13524e(view, this.f21972j);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m21537b(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$b */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6061b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21979e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6061b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$b$c */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6061b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f21980e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f21981i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f21982j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f21980e = holder;
                this.f21981i = z9;
                this.f21982j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6061b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f21980e.m1361a().booleanValue() == ((Boolean) it.selectedHolder.m1361a()).booleanValue() && this.f21981i == it.getIntegrationOrOutboundProxyEnabled() && it.getColorStrategy() == this.f21982j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6061b(DnsServersListFragment dnsServersListFragment, boolean z9, Holder<Boolean> selectedHolder, boolean z10, boolean z11, ColorStrategy colorStrategy) {
            super(C7991g.f28326e3, new a(z9, z10, colorStrategy, selectedHolder, dnsServersListFragment, z11), null, b.f21979e, new c(selectedHolder, z10, colorStrategy), false, 36, null);
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f21969l = dnsServersListFragment;
            this.selected = z9;
            this.selectedHolder = selectedHolder;
            this.integrationOrOutboundProxyEnabled = z10;
            this.warningIsShown = z11;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final boolean getIntegrationOrOutboundProxyEnabled() {
            return this.integrationOrOutboundProxyEnabled;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;", "LN4/E;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "LI3/a;", "provider", "LC5/a;", "", "selectedHolder", "warningIsShown", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/a;LC5/a;ZLX4/a;)V", "g", "LI3/a;", "h", "LC5/a;", IntegerTokenConverter.CONVERTER_KEY, "Z", "getWarningIsShown", "()Z", "j", "LX4/a;", "k", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6062c extends C1337E<C6062c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DnsProvider provider;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> selectedHolder;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean warningIsShown;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ DnsServersListFragment f21987k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsProvider f21988e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsServersListFragment f21989i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f21990j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f21991k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f21992l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsServersListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11411a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f21993e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsServersListFragment f21994i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DnsProvider f21995j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f21996k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11411a(Holder<Boolean> holder, DnsServersListFragment dnsServersListFragment, DnsProvider dnsProvider, boolean z9) {
                    super(1);
                    this.f21993e = holder;
                    this.f21994i = dnsServersListFragment;
                    this.f21995j = dnsProvider;
                    this.f21996k = z9;
                }

                /* JADX INFO: renamed from: a */
                public final void m21547a(boolean z9) {
                    this.f21993e.m1362b(Boolean.TRUE);
                    this.f21994i.m21523V().m7647F(this.f21995j);
                    if (this.f21996k) {
                        return;
                    }
                    DnsServersListFragment dnsServersListFragment = this.f21994i;
                    dnsServersListFragment.m21526b0(this.f21995j.m6258f(dnsServersListFragment.m21510T()));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21547a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsProvider dnsProvider, DnsServersListFragment dnsServersListFragment, Holder<Boolean> holder, ColorStrategy colorStrategy, boolean z9) {
                super(3);
                this.f21988e = dnsProvider;
                this.f21989i = dnsServersListFragment;
                this.f21990j = holder;
                this.f21991k = colorStrategy;
                this.f21992l = z9;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21545c(DnsProvider provider, ConstructRTI view, DnsServersListFragment this$0, View view2) {
                Intrinsics3.m34267g(provider, "$provider");
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(this$0, "this$0");
                if (provider.m6259g().isEmpty()) {
                    view.setChecked(true);
                    return;
                }
                int i10 = C7990f.f28013p;
                Bundle bundle = new Bundle();
                bundle.putInt("provider_id", provider.getId());
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m21546b(UniversalViewHolder.a aVar, final ConstructRTI view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.setMiddleTitle(this.f21988e.m6258f(this.f21989i.m21510T()));
                view.setMiddleSummary(this.f21988e.m6257e(this.f21989i.m21510T()));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setEndIconVisibility(this.f21988e.m6259g().isEmpty() ? 8 : 0);
                view.m24380v(this.f21990j.m1361a().booleanValue(), new C11411a(this.f21990j, this.f21989i, this.f21988e, this.f21992l));
                view.setCompoundButtonTalkback(this.f21988e.m6258f(this.f21989i.m21510T()));
                final DnsProvider dnsProvider = this.f21988e;
                final DnsServersListFragment dnsServersListFragment = this.f21989i;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.N
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsServersListFragment.C6062c.a.m21545c(dnsProvider, view, dnsServersListFragment, view2);
                    }
                });
                ViewColorStrategyExtensions.m13524e(view, this.f21991k);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m21546b(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$b */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6062c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsProvider f21997e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsProvider dnsProvider) {
                super(1);
                this.f21997e = dnsProvider;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6062c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.provider.getId() == this.f21997e.getId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$c$c */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6062c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f21998e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21999i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f21998e = holder;
                this.f21999i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6062c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f21998e.m1361a().booleanValue() == ((Boolean) it.selectedHolder.m1361a()).booleanValue() && it.getColorStrategy() == this.f21999i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6062c(DnsServersListFragment dnsServersListFragment, DnsProvider provider, Holder<Boolean> selectedHolder, boolean z9, ColorStrategy colorStrategy) {
            super(C7991g.f28305b3, new a(provider, dnsServersListFragment, selectedHolder, colorStrategy, z9), null, new b(provider), new c(selectedHolder, colorStrategy), false, 36, null);
            Intrinsics3.m34267g(provider, "provider");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f21987k = dnsServersListFragment;
            this.provider = provider;
            this.selectedHolder = selectedHolder;
            this.warningIsShown = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B-\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;", "LN4/E;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "LI3/b;", "server", "LC5/a;", "", "selectedHolder", "warningIsShown", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;LI3/b;LC5/a;ZLX4/a;)V", "g", "LI3/b;", "k", "()LI3/b;", "setServer", "(LI3/b;)V", "h", "LC5/a;", IntegerTokenConverter.CONVERTER_KEY, "Z", "getWarningIsShown", "()Z", "j", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6063d extends C1337E<C6063d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public DnsServer server;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> selectedHolder;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean warningIsShown;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ DnsServersListFragment f22004k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f22005e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f22006i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22007j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ DnsServersListFragment f22008k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f22009l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsServersListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11412a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f22010e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsServersListFragment f22011i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DnsServer f22012j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f22013k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11412a(Holder<Boolean> holder, DnsServersListFragment dnsServersListFragment, DnsServer dnsServer, boolean z9) {
                    super(1);
                    this.f22010e = holder;
                    this.f22011i = dnsServersListFragment;
                    this.f22012j = dnsServer;
                    this.f22013k = z9;
                }

                /* JADX INFO: renamed from: a */
                public final void m21556a(boolean z9) {
                    this.f22010e.m1362b(Boolean.TRUE);
                    this.f22011i.m21523V().m7649H(this.f22012j);
                    if (this.f22013k) {
                        return;
                    }
                    this.f22011i.m21526b0(this.f22012j.getName());
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21556a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsServer dnsServer, Holder<Boolean> holder, ColorStrategy colorStrategy, DnsServersListFragment dnsServersListFragment, boolean z9) {
                super(3);
                this.f22005e = dnsServer;
                this.f22006i = holder;
                this.f22007j = colorStrategy;
                this.f22008k = dnsServersListFragment;
                this.f22009l = z9;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21554c(DnsServer server, ConstructRTI view, DnsServersListFragment this$0, View view2) {
                Intrinsics3.m34267g(server, "$server");
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(this$0, "this$0");
                List<String> listM6263d = server.m6263d();
                if (listM6263d != null && listM6263d.isEmpty()) {
                    view.setChecked(true);
                    return;
                }
                int i10 = C7990f.f28002o;
                Bundle bundle = new Bundle();
                bundle.putInt("server_id", server.getId());
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m21555b(UniversalViewHolder.a aVar, final ConstructRTI view, RecyclerAdapter.b assistant) {
                String strM28223u0;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.setMiddleTitle(this.f22005e.getName());
                List<String> listM6263d = this.f22005e.m6263d();
                if (listM6263d == null || (strM28223u0 = _Collections.m28223u0(listM6263d, "\n", null, null, 0, null, null, 62, null)) == null) {
                    strM28223u0 = "";
                }
                view.setMiddleSummary(strM28223u0);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.m24380v(this.f22006i.m1361a().booleanValue(), new C11412a(this.f22006i, this.f22008k, this.f22005e, this.f22009l));
                view.setCompoundButtonTalkback(this.f22005e.getName());
                final DnsServer dnsServer = this.f22005e;
                final DnsServersListFragment dnsServersListFragment = this.f22008k;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.O
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsServersListFragment.C6063d.a.m21554c(dnsServer, view, dnsServersListFragment, view2);
                    }
                });
                ViewColorStrategyExtensions.m13524e(view, this.f22007j);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m21555b(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$b */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6063d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f22014e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsServer dnsServer) {
                super(1);
                this.f22014e = dnsServer;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6063d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getServer().getId() == this.f22014e.getId());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$d$c */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6063d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServer f22015e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f22016i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22017j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsServer dnsServer, Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f22015e = dnsServer;
                this.f22016i = holder;
                this.f22017j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6063d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getServer().getName(), this.f22015e.getName()) && Intrinsics3.m34262b(it.getServer().m6263d(), this.f22015e.m6263d()) && this.f22016i.m1361a().booleanValue() == ((Boolean) it.selectedHolder.m1361a()).booleanValue() && it.colorStrategy == this.f22017j);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6063d(DnsServersListFragment dnsServersListFragment, DnsServer server, Holder<Boolean> selectedHolder, boolean z9, ColorStrategy colorStrategy) {
            super(C7991g.f28305b3, new a(server, selectedHolder, colorStrategy, dnsServersListFragment, z9), null, new b(server), new c(server, selectedHolder, colorStrategy), false, 36, null);
            Intrinsics3.m34267g(server, "server");
            Intrinsics3.m34267g(selectedHolder, "selectedHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22004k = dnsServersListFragment;
            this.server = server;
            this.selectedHolder = selectedHolder;
            this.warningIsShown = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final DnsServer getServer() {
            return this.server;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$e */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0011\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "", "titleId", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;I)V", "g", "I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6064e extends AbstractC1350S<C6064e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int titleId;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$e$a */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22020e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(3);
                this.f22020e = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m21559a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f22020e);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21559a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$e$b */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6064e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22021e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6064e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$e$c */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsServersListFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6064e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22022e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6064e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6064e(int i10) {
            super(C7991g.f28333f3, new a(i10), null, b.f22021e, c.f22022e, false, 36, null);
            this.titleId = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$f */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6065f extends FunctionReferenceImpl implements Function1<DnsServerNavigationEvents2, Unit> {
        public C6065f(Object obj) {
            super(1, obj, DnsServersListFragment.class, "onAddDnsServerEvent", "onAddDnsServerEvent(Lcom/adguard/android/ui/fragment/protection/dns/AddDnsServerEvent;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m21562b(DnsServerNavigationEvents2 p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsServersListFragment) this.receiver).m21525X(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DnsServerNavigationEvents2 dnsServerNavigationEvents2) {
            m21562b(dnsServerNavigationEvents2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$g */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6066g extends FunctionReferenceImpl implements Function1<AddDnsServerData, Unit> {
        public C6066g(Object obj) {
            super(1, obj, DnsServersListFragment.class, "onAddDnsServerData", "onAddDnsServerData(Lcom/adguard/android/ui/fragment/protection/dns/AddDnsServerData;)V", 0);
        }

        /* JADX INFO: renamed from: b */
        public final void m21563b(AddDnsServerData p10) {
            Intrinsics3.m34267g(p10, "p0");
            ((DnsServersListFragment) this.receiver).m21524W(p10);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AddDnsServerData addDnsServerData) {
            m21563b(addDnsServerData);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$h */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LL2/f$e;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6067h extends Lambda implements Function1<OptionalHolder<DnsServersViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22024i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6067h(View view) {
            super(1);
            this.f22024i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21564a(OptionalHolder<DnsServersViewModel.Configuration> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            RecyclerAssistant recyclerAssistant = DnsServersListFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            DnsServersListFragment.this.m21513a0(this.f22024i, configurationHolder);
            DnsServersListFragment dnsServersListFragment = DnsServersListFragment.this;
            RecyclerView recyclerView = dnsServersListFragment.recyclerView;
            dnsServersListFragment.assistant = recyclerView != null ? DnsServersListFragment.this.m21512Z(recyclerView, configurationHolder) : null;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DnsServersViewModel.Configuration> optionalHolder) {
            m21564a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$i */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6068i implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22025a;

        public C6068i(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22025a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22025a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22025a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6069j extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsServersViewModel.Configuration> f22026e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsServersListFragment f22027i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$a */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<DnsServersViewModel.Configuration> f22028e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsServersListFragment f22029i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<DnsServersViewModel.Configuration> optionalHolder, DnsServersListFragment dnsServersListFragment) {
                super(1);
                this.f22028e = optionalHolder;
                this.f22029i = dnsServersListFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                DnsServersViewModel.Configuration configurationM1363a = this.f22028e.m1363a();
                boolean z9 = false;
                if (configurationM1363a == null) {
                    FragmentExtensions.m23993b(this.f22029i, false, null, 3, null);
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f22029i.transitiveWarningHandler;
                if (transitiveWarningHandler != null && transitiveWarningHandler.m105c()) {
                    z9 = true;
                }
                entities.add(this.f22029i.m21519Q(configurationM1363a, z9));
                entities.add(this.f22029i.new C6064e(C7996l.f29250Qu));
                entities.addAll(this.f22029i.m21518P(configurationM1363a, z9));
                entities.add(this.f22029i.new C6064e(C7996l.f29334Su));
                entities.addAll(this.f22029i.m21522U(configurationM1363a, z9));
                entities.add(this.f22029i.new C6064e(C7996l.f29292Ru));
                entities.add(this.f22029i.new C6060a());
                entities.addAll(this.f22029i.m21521S(configurationM1363a, z9));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$b */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f22030e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21566a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(Collections4.m28627p(Reflection.m34216b(C6060a.class), Reflection.m34216b(C6064e.class)));
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6064e.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m21566a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsServersListFragment f22031e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<DnsServersViewModel.Configuration> f22032i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a */
            /* JADX INFO: compiled from: DnsServersListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsServersListFragment f22033e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ OptionalHolder<DnsServersViewModel.Configuration> f22034i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsServersListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11413a extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref2 f22035e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DnsServersListFragment f22036i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ OptionalHolder<DnsServersViewModel.g> f22037j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ OptionalHolder<DnsServersViewModel.Configuration> f22038k;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11413a(Ref2 ref2, DnsServersListFragment dnsServersListFragment, OptionalHolder<DnsServersViewModel.g> optionalHolder, OptionalHolder<DnsServersViewModel.Configuration> optionalHolder2) {
                        super(1);
                        this.f22035e = ref2;
                        this.f22036i = dnsServersListFragment;
                        this.f22037j = optionalHolder;
                        this.f22038k = optionalHolder2;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21569a(AbstractC1350S<?> action) {
                        DnsServersViewModel.g selectedServer;
                        Intrinsics3.m34267g(action, "$this$action");
                        if (action instanceof C6063d) {
                            C6063d c6063d = (C6063d) action;
                            this.f22035e.f36705e = this.f22036i.m21523V().m7644C(c6063d.getServer().getId());
                            OptionalHolder<DnsServersViewModel.g> optionalHolder = this.f22037j;
                            DnsServersViewModel.Configuration configurationM1363a = this.f22038k.m1363a();
                            DnsServersViewModel.g gVar = null;
                            if (configurationM1363a != null && (selectedServer = configurationM1363a.getSelectedServer()) != null) {
                                if (!(selectedServer instanceof DnsServersViewModel.g.c) || ((DnsServersViewModel.g.c) selectedServer).getSelectedServerId() != c6063d.getServer().getId()) {
                                    selectedServer = null;
                                }
                                if (selectedServer != null) {
                                    this.f22036i.m21523V().m7651J();
                                    gVar = selectedServer;
                                }
                            }
                            optionalHolder.m1367e(gVar);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21569a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$b */
                /* JADX INFO: compiled from: DnsServersListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ DnsServersListFragment f22039e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref2 f22040i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ OptionalHolder<DnsServersViewModel.g> f22041j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(DnsServersListFragment dnsServersListFragment, Ref2 ref2, OptionalHolder<DnsServersViewModel.g> optionalHolder) {
                        super(1);
                        this.f22039e = dnsServersListFragment;
                        this.f22040i = ref2;
                        this.f22041j = optionalHolder;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21570a(AbstractC1350S<?> undo) {
                        Intrinsics3.m34267g(undo, "$this$undo");
                        if (undo instanceof C6063d) {
                            C6063d c6063d = (C6063d) undo;
                            this.f22039e.m21523V().m7645D(c6063d.getServer(), this.f22040i.f36705e);
                            if (this.f22041j.m1363a() != null) {
                                this.f22039e.m21523V().m7649H(c6063d.getServer());
                                this.f22041j.m1366d();
                            }
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21570a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$a$c, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsServersListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11414c extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11414c f22042e = new C11414c();

                    public C11414c() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf(swipeIf instanceof C6063d);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(DnsServersListFragment dnsServersListFragment, OptionalHolder<DnsServersViewModel.Configuration> optionalHolder) {
                    super(1);
                    this.f22033e = dnsServersListFragment;
                    this.f22034i = optionalHolder;
                }

                /* JADX INFO: renamed from: a */
                public final void m21568a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
                    Ref2 ref2 = new Ref2();
                    ref2.f36705e = -1;
                    remove.getSnackMessageText().m29804h(C7996l.f29166Ou);
                    remove.m8743a(new C11413a(ref2, this.f22033e, optionalHolder, this.f22034i));
                    remove.m8752j(new b(this.f22033e, ref2, optionalHolder));
                    remove.m8751i(C11414c.f22042e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m21568a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$b */
            /* JADX INFO: compiled from: DnsServersListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/c0;", "Le7/E;", "a", "(LN4/c0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<SwipeHandlers4, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsServersListFragment f22043e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$b$a */
                /* JADX INFO: compiled from: DnsServersListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ DnsServersListFragment f22044e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public a(DnsServersListFragment dnsServersListFragment) {
                        super(1);
                        this.f22044e = dnsServersListFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21573a(AbstractC1350S<?> action) {
                        Intrinsics3.m34267g(action, "$this$action");
                        if (action instanceof C6063d) {
                            DnsServersListFragment dnsServersListFragment = this.f22044e;
                            int i10 = C7990f.f28002o;
                            Bundle bundle = new Bundle();
                            bundle.putInt("server_id", ((C6063d) action).getServer().getId());
                            Unit unit = Unit.f31232a;
                            dnsServersListFragment.m14045o(i10, bundle);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21573a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$j$c$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsServersListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11415b extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11415b f22045e = new C11415b();

                    public C11415b() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf(swipeIf instanceof C6063d);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DnsServersListFragment dnsServersListFragment) {
                    super(1);
                    this.f22043e = dnsServersListFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21572a(SwipeHandlers4 edit) {
                    Intrinsics3.m34267g(edit, "$this$edit");
                    edit.m8743a(new a(this.f22043e));
                    edit.m8751i(C11415b.f22045e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers4 swipeHandlers4) {
                    m21572a(swipeHandlers4);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsServersListFragment dnsServersListFragment, OptionalHolder<DnsServersViewModel.Configuration> optionalHolder) {
                super(1);
                this.f22031e = dnsServersListFragment;
                this.f22032i = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m21567a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                onSwipe.m8758c(SwipeHandlers2.Left, new a(this.f22031e, this.f22032i));
                onSwipe.m8756a(SwipeHandlers2.Right, new b(this.f22031e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m21567a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6069j(OptionalHolder<DnsServersViewModel.Configuration> optionalHolder, DnsServersListFragment dnsServersListFragment) {
            super(1);
            this.f22026e = optionalHolder;
            this.f22027i = dnsServersListFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21565a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f22026e, this.f22027i));
            linearRecycler.m8718q(b.f22030e);
            linearRecycler.m8723v(new c(this.f22027i, this.f22026e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21565a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$k */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6070k extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22046e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6070k(OptionalHolder optionalHolder) {
            super(0);
            this.f22046e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22046e.m1363a();
            if (configuration == null || configuration.getDnsProtectionEnabled()) {
                z9 = false;
            } else {
                DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22046e.m1363a();
                if ((configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.b) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$l */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6071l extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22047e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6071l(OptionalHolder optionalHolder) {
            super(0);
            this.f22047e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22047e.m1363a();
            if (configuration == null || configuration.getDnsProtectionEnabled()) {
                z9 = false;
            } else {
                DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22047e.m1363a();
                if ((configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.a) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$m */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6072m extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22048e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6072m(OptionalHolder optionalHolder) {
            super(0);
            this.f22048e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22048e.m1363a();
            if (configuration == null || configuration.getDnsProtectionEnabled()) {
                z9 = false;
            } else {
                DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22048e.m1363a();
                if ((configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.d) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$n */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6073n extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22049e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6073n(OptionalHolder optionalHolder) {
            super(0);
            this.f22049e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22049e.m1363a();
            if (configuration == null || configuration.getDnsProtectionEnabled()) {
                z9 = false;
            } else {
                DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22049e.m1363a();
                if ((configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.c) {
                    z9 = true;
                } else {
                    z9 = false;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$o */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6074o extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22050e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6074o(OptionalHolder optionalHolder) {
            super(0);
            this.f22050e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22050e.m1363a();
            if (configuration != null) {
                if (configuration.getManualProxyEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22050e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.b;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$p */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6075p extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22051e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6075p(OptionalHolder optionalHolder) {
            super(0);
            this.f22051e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22051e.m1363a();
            if (configuration != null) {
                if (configuration.getManualProxyEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22051e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.a;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$q */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6076q extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22052e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6076q(OptionalHolder optionalHolder) {
            super(0);
            this.f22052e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22052e.m1363a();
            if (configuration != null) {
                if (configuration.getManualProxyEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22052e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.d;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$r */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6077r extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22053e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6077r(OptionalHolder optionalHolder) {
            super(0);
            this.f22053e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22053e.m1363a();
            if (configuration != null) {
                if (configuration.getManualProxyEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22053e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.c;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$s */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6078s extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22054e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6078s(OptionalHolder optionalHolder) {
            super(0);
            this.f22054e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22054e.m1363a();
            if (configuration != null) {
                if (configuration.getPrivateDnsEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22054e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.b;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$t */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6079t extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22055e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6079t(OptionalHolder optionalHolder) {
            super(0);
            this.f22055e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22055e.m1363a();
            if (configuration != null) {
                if (configuration.getPrivateDnsEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22055e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.a;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$u */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6080u extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22056e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6080u(OptionalHolder optionalHolder) {
            super(0);
            this.f22056e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22056e.m1363a();
            if (configuration != null) {
                if (configuration.getPrivateDnsEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22056e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.d;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$v */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LL2/f$g;", "T", "", "invoke", "()Ljava/lang/Boolean;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6081v extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder f22057e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6081v(OptionalHolder optionalHolder) {
            super(0);
            this.f22057e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        /* JADX WARN: Code duplicated, block: B:13:0x0026  */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            boolean z9;
            DnsServersViewModel.Configuration configuration = (DnsServersViewModel.Configuration) this.f22057e.m1363a();
            if (configuration != null) {
                if (configuration.getPrivateDnsEnabled()) {
                    DnsServersViewModel.Configuration configuration2 = (DnsServersViewModel.Configuration) this.f22057e.m1363a();
                    z9 = (configuration2 != null ? configuration2.getSelectedServer() : null) instanceof DnsServersViewModel.g.c;
                }
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$w */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6082w extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<DnsServersViewModel.Configuration> f22059i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6082w(OptionalHolder<DnsServersViewModel.Configuration> optionalHolder) {
            super(0);
            this.f22059i = optionalHolder;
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
            DnsServersListFragment dnsServersListFragment = DnsServersListFragment.this;
            int[] iArr = {C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5, C7990f.f27975l5, C7990f.f27986m5};
            int i10 = C7990f.f27598D4;
            Bundle bundle = new Bundle();
            DnsServersViewModel.Configuration configurationM1363a = this.f22059i.m1363a();
            if (configurationM1363a != null && (selectedProxy = configurationM1363a.getSelectedProxy()) != null && (id = selectedProxy.getId()) != null) {
                bundle.putInt("current_proxy_id", id.intValue());
            }
            Unit unit = Unit.f31232a;
            dnsServersListFragment.m14047s(iArr, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$x */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6083x extends Lambda implements InterfaceC10177a<Unit> {
        public C6083x() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(DnsServersListFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$y */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6084y extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f22061e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$y$a */
        /* JADX INFO: compiled from: DnsServersListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f22062e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f22062e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f22062e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6084y(View view) {
            super(0);
            this.f22061e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f22061e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f22061e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsServersListFragment$z */
    /* JADX INFO: compiled from: DnsServersListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6085z extends Lambda implements InterfaceC10177a<Unit> {
        public C6085z() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsServersListFragment.this.m21523V().m7655r();
        }
    }

    public DnsServersListFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C6053B(null));
        C6055D c6055d = new C6055D(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6057F(new C6056E(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(DnsServersViewModel.class), new C6058G(lazy5M27661a), new C6059H(null, lazy5M27661a), c6055d);
        this.localization = LazyJVM.m27662b(new C6054C(null));
        this.subscriptions = new ArrayList<>();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final Localization m21510T() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: renamed from: Y */
    public static final void m21511Y(DnsServersListFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final RecyclerAssistant m21512Z(RecyclerView recyclerView, OptionalHolder<DnsServersViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6069j(configurationHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final void m21513a0(View view, OptionalHolder<DnsServersViewModel.Configuration> optionalHolder) {
        char c10;
        Spanned spannedFromHtml;
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C6083x c6083x = new C6083x();
        C6084y c6084y = new C6084y(view);
        C6082w c6082w = new C6082w(optionalHolder);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i10 = C7996l.f29502Wu;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), context.getText(C7996l.f29376Tu), (InterfaceC10177a) new DnsServersListFragment2(this), (InterfaceC10177a) new DnsServersListFragment3(this), (InterfaceC10177a) new C6070k(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i11 = C7996l.f29502Wu;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), context2.getText(C7996l.f29376Tu), (InterfaceC10177a) new DnsServersListFragment2(this), (InterfaceC10177a) new DnsServersListFragment3(this), (InterfaceC10177a) new C6071l(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i12 = C7996l.f29502Wu;
        TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), context3.getText(C7996l.f29376Tu), (InterfaceC10177a) new DnsServersListFragment2(this), (InterfaceC10177a) new DnsServersListFragment3(this), (InterfaceC10177a) new C6072m(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context4 = view.getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        int i13 = C7996l.f29502Wu;
        TransitiveWarningBundle transitiveWarningBundle4 = new TransitiveWarningBundle((CharSequence) (i13 == 0 ? null : HtmlCompat.fromHtml(context4.getString(i13, Arrays.copyOf(new Object[0], 0)), 63)), context4.getText(C7996l.f29376Tu), (InterfaceC10177a) new DnsServersListFragment2(this), (InterfaceC10177a) new DnsServersListFragment3(this), (InterfaceC10177a) new C6073n(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context5 = view.getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        int i14 = C7996l.f29544Xu;
        TransitiveWarningBundle transitiveWarningBundle5 = new TransitiveWarningBundle((CharSequence) (i14 == 0 ? null : HtmlCompat.fromHtml(context5.getString(i14, Arrays.copyOf(new Object[0], 0)), 63)), context5.getText(C7996l.f29418Uu), (InterfaceC10177a) c6083x, (InterfaceC10177a) c6083x, (InterfaceC10177a) new C6074o(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context6 = view.getContext();
        Intrinsics3.m34266f(context6, "getContext(...)");
        int i15 = C7996l.f29544Xu;
        TransitiveWarningBundle transitiveWarningBundle6 = new TransitiveWarningBundle((CharSequence) (i15 == 0 ? null : HtmlCompat.fromHtml(context6.getString(i15, Arrays.copyOf(new Object[0], 0)), 63)), context6.getText(C7996l.f29418Uu), (InterfaceC10177a) c6083x, (InterfaceC10177a) c6083x, (InterfaceC10177a) new C6075p(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context7 = view.getContext();
        Intrinsics3.m34266f(context7, "getContext(...)");
        int i16 = C7996l.f29544Xu;
        TransitiveWarningBundle transitiveWarningBundle7 = new TransitiveWarningBundle((CharSequence) (i16 == 0 ? null : HtmlCompat.fromHtml(context7.getString(i16, Arrays.copyOf(new Object[0], 0)), 63)), context7.getText(C7996l.f29418Uu), (InterfaceC10177a) c6083x, (InterfaceC10177a) c6083x, (InterfaceC10177a) new C6076q(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context8 = view.getContext();
        Intrinsics3.m34266f(context8, "getContext(...)");
        int i17 = C7996l.f29544Xu;
        Object[] objArr = new Object[0];
        if (i17 == 0) {
            spannedFromHtml = null;
            c10 = '?';
        } else {
            c10 = '?';
            spannedFromHtml = HtmlCompat.fromHtml(context8.getString(i17, Arrays.copyOf(objArr, 0)), 63);
        }
        TransitiveWarningBundle transitiveWarningBundle8 = new TransitiveWarningBundle((CharSequence) spannedFromHtml, context8.getText(C7996l.f29418Uu), (InterfaceC10177a) c6083x, (InterfaceC10177a) c6083x, (InterfaceC10177a) new C6077r(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context9 = view.getContext();
        Intrinsics3.m34266f(context9, "getContext(...)");
        int i18 = C7996l.f29800dv;
        TransitiveWarningBundle transitiveWarningBundle9 = new TransitiveWarningBundle((CharSequence) (i18 == 0 ? null : HtmlCompat.fromHtml(context9.getString(i18, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f29672av), (InterfaceC10177a) new C6085z(), (InterfaceC10177a) c6082w, (InterfaceC10177a) new C6052A(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context10 = view.getContext();
        Intrinsics3.m34266f(context10, "getContext(...)");
        int i19 = C7996l.f29586Yu;
        TransitiveWarningBundle transitiveWarningBundle10 = new TransitiveWarningBundle((CharSequence) (i19 == 0 ? null : HtmlCompat.fromHtml(context10.getString(i19, Arrays.copyOf(new Object[0], 0)), 63)), context10.getText(C7996l.f29460Vu), (InterfaceC10177a) c6084y, (InterfaceC10177a) c6084y, (InterfaceC10177a) new C6078s(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context11 = view.getContext();
        Intrinsics3.m34266f(context11, "getContext(...)");
        int i20 = C7996l.f29586Yu;
        TransitiveWarningBundle transitiveWarningBundle11 = new TransitiveWarningBundle((CharSequence) (i20 == 0 ? null : HtmlCompat.fromHtml(context11.getString(i20, Arrays.copyOf(new Object[0], 0)), 63)), context11.getText(C7996l.f29460Vu), (InterfaceC10177a) c6084y, (InterfaceC10177a) c6084y, (InterfaceC10177a) new C6079t(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context12 = view.getContext();
        Intrinsics3.m34266f(context12, "getContext(...)");
        int i21 = C7996l.f29586Yu;
        TransitiveWarningBundle transitiveWarningBundle12 = new TransitiveWarningBundle((CharSequence) (i21 == 0 ? null : HtmlCompat.fromHtml(context12.getString(i21, Arrays.copyOf(new Object[0], 0)), 63)), context12.getText(C7996l.f29460Vu), (InterfaceC10177a) c6084y, (InterfaceC10177a) c6084y, (InterfaceC10177a) new C6080u(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context13 = view.getContext();
        Intrinsics3.m34266f(context13, "getContext(...)");
        int i22 = C7996l.f29586Yu;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, transitiveWarningBundle4, transitiveWarningBundle5, transitiveWarningBundle6, transitiveWarningBundle7, transitiveWarningBundle8, transitiveWarningBundle9, transitiveWarningBundle10, transitiveWarningBundle11, transitiveWarningBundle12, new TransitiveWarningBundle((CharSequence) (i22 == 0 ? null : HtmlCompat.fromHtml(context13.getString(i22, Arrays.copyOf(new Object[0], 0)), 63)), context13.getText(C7996l.f29460Vu), (InterfaceC10177a) c6084y, (InterfaceC10177a) c6084y, (InterfaceC10177a) new C6081v(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: w */
    private final Bus m21514w() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final List<C6062c> m21518P(DnsServersViewModel.Configuration configuration, boolean z9) {
        List<DnsProvider> listM7664a = configuration.m7664a();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM7664a, 10));
        for (DnsProvider dnsProvider : listM7664a) {
            List<FeaturedDnsServer> listM6259g = dnsProvider.m6259g();
            boolean z10 = false;
            if (!(listM6259g instanceof Collection) || !listM6259g.isEmpty()) {
                for (FeaturedDnsServer featuredDnsServer : listM6259g) {
                    if ((configuration.getSelectedServer() instanceof DnsServersViewModel.g.a) && ((DnsServersViewModel.g.a) configuration.getSelectedServer()).getSelectedServerId() == featuredDnsServer.getId()) {
                        z10 = true;
                        break;
                    }
                }
            }
            arrayList.add(new C6062c(this, dnsProvider, new Holder(Boolean.valueOf(z10)), z9, configuration.getColorStrategy()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: Q */
    public final C6061b m21519Q(DnsServersViewModel.Configuration configuration, boolean z9) {
        boolean zM34262b = Intrinsics3.m34262b(configuration.getSelectedServer(), DnsServersViewModel.g.b.f6626a);
        return new C6061b(this, zM34262b, new Holder(Boolean.valueOf(zM34262b)), configuration.getIntegrationOrOutboundProxyEnabled(), z9, configuration.getColorStrategy());
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.DnsServerScreen;
    }

    /* JADX INFO: renamed from: S */
    public final List<C6063d> m21521S(DnsServersViewModel.Configuration configuration, boolean z9) {
        List<DnsServer> listM7666c = configuration.m7666c();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM7666c, 10));
        for (DnsServer dnsServer : listM7666c) {
            boolean z10 = false;
            if ((configuration.getSelectedServer() instanceof DnsServersViewModel.g.c) && dnsServer.getId() == ((DnsServersViewModel.g.c) configuration.getSelectedServer()).getSelectedServerId()) {
                z10 = true;
            }
            arrayList.add(new C6063d(this, dnsServer, new Holder(Boolean.valueOf(z10)), z9, configuration.getColorStrategy()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: U */
    public final List<C6062c> m21522U(DnsServersViewModel.Configuration configuration, boolean z9) {
        List<DnsProvider> listM7671h = configuration.m7671h();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM7671h, 10));
        for (DnsProvider dnsProvider : listM7671h) {
            List<FeaturedDnsServer> listM6259g = dnsProvider.m6259g();
            boolean z10 = false;
            if (!(listM6259g instanceof Collection) || !listM6259g.isEmpty()) {
                for (FeaturedDnsServer featuredDnsServer : listM6259g) {
                    if ((configuration.getSelectedServer() instanceof DnsServersViewModel.g.d) && ((DnsServersViewModel.g.d) configuration.getSelectedServer()).getSelectedServerId() == featuredDnsServer.getId()) {
                        z10 = true;
                        break;
                    }
                }
            }
            arrayList.add(new C6062c(this, dnsProvider, new Holder(Boolean.valueOf(z10)), z9, configuration.getColorStrategy()));
        }
        return arrayList;
    }

    /* JADX INFO: renamed from: V */
    public final DnsServersViewModel m21523V() {
        return (DnsServersViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: W */
    public final void m21524W(AddDnsServerData dnsServerData) {
        DnsServersViewModel.f fVarM7646E = m21523V().m7646E(dnsServerData.getAddress());
        if (fVarM7646E instanceof DnsServersViewModel.f.b) {
            m21526b0(((DnsServersViewModel.f.b) fVarM7646E).getProvider().m6258f(m21510T()));
        } else if (fVarM7646E instanceof DnsServersViewModel.f.a) {
            m21526b0(((DnsServersViewModel.f.a) fVarM7646E).getServer().getName());
        } else if (Intrinsics3.m34262b(fVarM7646E, DnsServersViewModel.f.c.f6624a)) {
            int i10 = C7990f.f28002o;
            Bundle bundle = new Bundle();
            bundle.putString("server_upstream", dnsServerData.getAddress());
            bundle.putString("server_name", dnsServerData.getName());
            Unit unit = Unit.f31232a;
            m14045o(i10, bundle);
        }
        m21514w().mo35004d(Reflection.m34216b(AddDnsServerData.class));
    }

    /* JADX INFO: renamed from: X */
    public final void m21525X(DnsServerNavigationEvents2 dnsServerEvent) {
        int i10 = C7990f.f28002o;
        Bundle bundle = new Bundle();
        bundle.putString("server_upstream", m21523V().m7654q(dnsServerEvent.getStamp()));
        Unit unit = Unit.f31232a;
        m14045o(i10, bundle);
        m21514w().mo35004d(Reflection.m34216b(DnsServerNavigationEvents2.class));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: b0 */
    public final void m21526b0(String serverName) {
        View view;
        Context context = getContext();
        if (context == null || (view = getView()) == null) {
            return;
        }
        Snack snack = (Snack) SnackMessageBuilder.a.m14393b(new Snack(view), C7989e.f27432a1, false, 2, null);
        String string = context.getString(C7996l.f29208Pu, serverName);
        Intrinsics3.m34266f(string, "getString(...)");
        ((Snack) snack.m14366v(string)).m14369y();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28169F0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
        this.assistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        Bus.a.m35008c(m21514w(), this.subscriptions, false, 2, null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m21523V().m7660z();
        this.subscriptions.add(m21514w().mo35002b(Reflection.m34216b(DnsServerNavigationEvents2.class), true, true, true, new C6065f(this)));
        this.subscriptions.add(m21514w().mo35002b(Reflection.m34216b(AddDnsServerData.class), true, true, true, new C6066g(this)));
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        View viewFindViewById = collapsingView.findViewById(C7990f.f27993n1);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: h2.K
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    DnsServersListFragment.m21511Y(this.f32674e, view2);
                }
            });
        }
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9)))));
        this.recyclerView = (RecyclerView) view.findViewById(C7990f.f27907f3);
        RealTimeLiveData<OptionalHolder<DnsServersViewModel.Configuration>> realTimeLiveDataM7659v = m21523V().m7659v();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM7659v.observe(viewLifecycleOwner, new C6068i(new C6067h(view)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21523V(), null, 1, null);
    }
}
