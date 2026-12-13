package com.adguard.android.p298ui.fragment.protection.dns;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.URLUtil;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.text.HtmlCompat;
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
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.fragment.protection.dns.DnsFiltersFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Iterator;
import java.util.List;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.SceneDialogPackager2;
import p025C4.SceneDialogPackager3;
import p026C5.OptionalHolder;
import p030D.FilterRemovalResult;
import p035D4.DialogProgressAnimation;
import p045E4.ActButtons;
import p045E4.ActButtons3;
import p045E4.ActViewConfiguration2;
import p045E4.ActViewConfiguration3;
import p055F4.DefaultActPackager;
import p056F5.Localization;
import p081I0.OutboundProxy;
import p113L2.DnsFilterViewModel;
import p139N8.StringsJVM;
import p233X2.UserFilterType;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
import p264a3.DateFormatter;
import p266a5.Snack;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p337g.DialogExtensions;
import p343g5.FileManagerWrapper;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p407m3.Bus;
import p407m3.ChannelExtensions;
import p407m3.Threading;
import p427o1.DnsFilterWithMeta;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p534y.DnsFilterInfo;
import p534y.DnsFilteringManager;
import p539y4.DialogInterface;
import p539y4.RequestResult3;
import p539y4.SceneDialog;
import p544z.EventRefererPage;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1334B;
import p557N4.C1379q;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers5;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.reflect.KClass;

/* JADX INFO: compiled from: DnsFiltersFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0096\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u0000 J2\u00020\u0001:\u0006KLMNOPB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J%\u0010\n\u001a\u00020\t2\u0006\u0010\u0005\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\n\u0010\u000bJ!\u0010\u000e\u001a\u00020\r*\u00020\f2\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ-\u0010\u0016\u001a\u0004\u0018\u00010\f2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J!\u0010\u0019\u001a\u00020\r2\u0006\u0010\u0018\u001a\u00020\f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001e\u0010\u0003J\u000f\u0010\u001f\u001a\u00020\rH\u0016¢\u0006\u0004\b\u001f\u0010\u0003J\u0019\u0010#\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020 H\u0002¢\u0006\u0004\b#\u0010$JQ\u0010,\u001a\u00020\r2\u0014\u0010&\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\"0%2\u0012\u0010(\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020'0%2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\r0)2\b\u0010+\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b,\u0010-R\u001b\u00103\u001a\u00020.8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u00100\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b;\u0010<R\u001b\u0010B\u001a\u00020>8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b?\u00100\u001a\u0004\b@\u0010AR\u0018\u0010F\u001a\u0004\u0018\u00010C8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bD\u0010ER\u0018\u0010I\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006Q"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "LZ4/m;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LL2/c$b;", "configurationHolder", "LN4/Q;", "P", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/view/View;", "Le7/E;", "Q", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "K", "()Lz/e;", "onResume", "onDestroyView", "", "url", "Ly/b;", "O", "(Ljava/lang/String;)Ly/b;", "Lkotlin/Function1;", "getFilterInfo", "", "addCustomFilter", "Lkotlin/Function0;", "showErrorSnack", "sourceView", "R", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lt7/a;Landroid/view/View;)V", "Lm3/e;", "k", "Le7/g;", "w", "()Lm3/e;", "bus", "Lm3/N;", "l", "M", "()Lm3/N;", "threading", "LL2/c;", "m", "N", "()LL2/c;", "vm", "LF5/f;", "n", "L", "()LF5/f;", "localization", "LA2/b;", "o", "LA2/b;", "transitiveWarningHandler", "p", "LN4/Q;", "recyclerAssistant", "q", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsFiltersFragment extends NavigationTelemetryTrackingFragment {

    /* JADX INFO: renamed from: r */
    public static final AsyncLoggerDecorator f21710r = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsFiltersFragment.class)));

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$A */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5989A extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21717e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5989A(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21717e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21717e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$B */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5990B extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21718e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5990B(Lazy5 lazy5) {
            super(0);
            this.f21718e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21718e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$C */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5991C extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21719e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21720i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5991C(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21719e = interfaceC10177a;
            this.f21720i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21719e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21720i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$a;", "LN4/A;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5992a extends C1333A<C5992a> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFiltersFragment f21722e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "url", "Ly/b;", "a", "(Ljava/lang/String;)Ly/b;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11395a extends Lambda implements Function1<String, DnsFilterInfo> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFiltersFragment f21723e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11395a(DnsFiltersFragment dnsFiltersFragment) {
                    super(1);
                    this.f21723e = dnsFiltersFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final DnsFilterInfo invoke(String url) {
                    Intrinsics3.m34267g(url, "url");
                    return this.f21723e.m21350O(url);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a$a$b */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Ly/b;", "filterInfo", "", "a", "(Ly/b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<DnsFilterInfo, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFiltersFragment f21724e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(DnsFiltersFragment dnsFiltersFragment) {
                    super(1);
                    this.f21724e = dnsFiltersFragment;
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(DnsFilterInfo filterInfo) {
                    Intrinsics3.m34267g(filterInfo, "filterInfo");
                    return Boolean.valueOf(this.f21724e.m21349N().m7549h(filterInfo));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a$a$c */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITI f21725e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(ConstructITI constructITI) {
                    super(0);
                    this.f21725e = constructITI;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((Snack) new Snack(this.f21725e).m14362r(C7996l.f30729zf)).m14369y();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsFiltersFragment dnsFiltersFragment) {
                super(3);
                this.f21722e = dnsFiltersFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21353c(DnsFiltersFragment this$0, ConstructITI view, View view2) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "$view");
                this$0.m21351R(new C11395a(this$0), new b(this$0), new c(view), view2);
            }

            /* JADX INFO: renamed from: b */
            public final void m21354b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29756cu);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                final DnsFiltersFragment dnsFiltersFragment = this.f21722e;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.q
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsFiltersFragment.C5992a.a.m21353c(dnsFiltersFragment, view, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21354b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a$b */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$a;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5992a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21726e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5992a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$a$c */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$a;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5992a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21727e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5992a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5992a() {
            super(C7991g.f28264V, new a(DnsFiltersFragment.this), null, b.f21726e, c.f21727e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;", "LN4/q;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "Lo1/b;", "filterWithMeta", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;Lo1/b;LX4/a;)V", "g", "Lo1/b;", "j", "()Lo1/b;", "h", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5994c extends C1379q<C5994c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DnsFilterWithMeta filterWithMeta;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFiltersFragment f21730i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFiltersFragment f21731e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFilterWithMeta f21732i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f21733j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11396a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFiltersFragment f21734e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsFilterWithMeta f21735i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11396a(DnsFiltersFragment dnsFiltersFragment, DnsFilterWithMeta dnsFilterWithMeta) {
                    super(1);
                    this.f21734e = dnsFiltersFragment;
                    this.f21735i = dnsFilterWithMeta;
                }

                /* JADX INFO: renamed from: a */
                public final void m21364a(boolean z9) {
                    this.f21734e.m21349N().m7560x(this.f21735i, z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21364a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsFiltersFragment dnsFiltersFragment, DnsFilterWithMeta dnsFilterWithMeta, ColorStrategy colorStrategy) {
                super(3);
                this.f21731e = dnsFiltersFragment;
                this.f21732i = dnsFilterWithMeta;
                this.f21733j = colorStrategy;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21362c(DnsFiltersFragment this$0, DnsFilterWithMeta filterWithMeta, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(filterWithMeta, "$filterWithMeta");
                int i10 = C7990f.f27947j;
                Bundle bundle = new Bundle();
                bundle.putInt("dns_filter_key", filterWithMeta.m35470b());
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m21363b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
                String strM23996e;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                String strM7553m = this.f21731e.m21349N().m7553m(this.f21732i.getFilter());
                if (!StringsJVM.m8997y(this.f21732i.getFilter().getVersion())) {
                    DnsFiltersFragment dnsFiltersFragment = this.f21731e;
                    int i10 = C7996l.f30443su;
                    String version = this.f21732i.getFilter().getVersion();
                    Date lastTimeDownloaded = this.f21732i.getFilter().getLastTimeDownloaded();
                    strM23996e = FragmentExtensions.m23996e(dnsFiltersFragment, i10, new Object[]{version, lastTimeDownloaded != null ? DateFormatter.m14341c(DateFormatter.f12866a, lastTimeDownloaded, DnsFiltersFragment.f21710r, this.f21731e.m21340L(), null, 4, null) : null}, null, 4, null);
                } else {
                    DnsFiltersFragment dnsFiltersFragment2 = this.f21731e;
                    int i11 = C7996l.f30357qu;
                    Date lastTimeDownloaded2 = this.f21732i.getFilter().getLastTimeDownloaded();
                    strM23996e = FragmentExtensions.m23996e(dnsFiltersFragment2, i11, new Object[]{lastTimeDownloaded2 != null ? DateFormatter.m14341c(DateFormatter.f12866a, lastTimeDownloaded2, DnsFiltersFragment.f21710r, this.f21731e.m21340L(), null, 4, null) : null}, null, 4, null);
                }
                view.m24275t(strM7553m, strM23996e);
                view.setMiddleTitleSingleLine(true);
                view.setSwitchTalkback(this.f21732i.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String());
                view.setCheckedQuietly(this.f21732i.getMeta().getEnabled());
                view.setOnSwitchCheckedChangeListener(new C11396a(this.f21731e, this.f21732i));
                final DnsFiltersFragment dnsFiltersFragment3 = this.f21731e;
                final DnsFilterWithMeta dnsFilterWithMeta = this.f21732i;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsFiltersFragment.C5994c.a.m21362c(dnsFiltersFragment3, dnsFilterWithMeta, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, this.f21733j);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
                m21363b(aVar, constructITDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$b */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5994c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterWithMeta f21736e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsFilterWithMeta dnsFilterWithMeta) {
                super(1);
                this.f21736e = dnsFilterWithMeta;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5994c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getFilterWithMeta().m35470b() == this.f21736e.m35470b());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$c$c */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5994c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterWithMeta f21737e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21738i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsFilterWithMeta dnsFilterWithMeta, ColorStrategy colorStrategy) {
                super(1);
                this.f21737e = dnsFilterWithMeta;
                this.f21738i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5994c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.getFilterWithMeta().getMeta().getEnabled() == this.f21737e.getMeta().getEnabled() && it.colorStrategy == this.f21738i);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5994c(DnsFiltersFragment dnsFiltersFragment, DnsFilterWithMeta filterWithMeta, ColorStrategy colorStrategy) {
            super(new a(dnsFiltersFragment, filterWithMeta, colorStrategy), null, new b(filterWithMeta), new c(filterWithMeta, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(filterWithMeta, "filterWithMeta");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f21730i = dnsFiltersFragment;
            this.filterWithMeta = filterWithMeta;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final DnsFilterWithMeta getFilterWithMeta() {
            return this.filterWithMeta;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$d */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "LL2/c$b;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;LL2/c$b;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5995d extends AbstractC1350S<C5995d> {

        /* JADX INFO: renamed from: g */
        public final /* synthetic */ DnsFiltersFragment f21739g;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$d$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFiltersFragment f21740e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsFiltersFragment dnsFiltersFragment) {
                super(3);
                this.f21740e = dnsFiltersFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21368c(DnsFiltersFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: b */
            public final void m21369b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(C7996l.f29971hu);
                }
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27993n1);
                if (imageView != null) {
                    final DnsFiltersFragment dnsFiltersFragment = this.f21740e;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: h2.s
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            DnsFiltersFragment.C5995d.a.m21368c(dnsFiltersFragment, view2);
                        }
                    });
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 != null) {
                    textView2.setText(C7996l.f29842eu);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21369b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$d$b */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$d;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5995d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21741e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5995d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$d$c */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$d;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5995d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21742e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5995d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5995d(DnsFiltersFragment dnsFiltersFragment, DnsFilterViewModel.Configuration configuration) {
            super(C7991g.f28270W, new a(dnsFiltersFragment), null, b.f21741e, c.f21742e, false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f21739g = dnsFiltersFragment;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$e;", "LN4/B;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "LL2/c$b;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;LL2/c$b;)V", "g", "LL2/c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5996e extends C1334B<C5996e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DnsFilterViewModel.Configuration configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DnsFiltersFragment f21744h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterViewModel.Configuration f21745e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFiltersFragment f21746i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11397a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFiltersFragment f21747e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11397a(DnsFiltersFragment dnsFiltersFragment) {
                    super(1);
                    this.f21747e = dnsFiltersFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21374a(boolean z9) {
                    this.f21747e.m21349N().m7558v(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21374a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsFilterViewModel.Configuration configuration, DnsFiltersFragment dnsFiltersFragment) {
                super(3);
                this.f21745e = configuration;
                this.f21746i = dnsFiltersFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21373a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30013iu);
                view.setSwitchTalkback(C7996l.f30013iu);
                view.setCheckedQuietly(this.f21745e.getDnsFilteringEnabled());
                view.setOnSwitchCheckedChangeListener(new C11397a(this.f21746i));
                ViewColorStrategyExtensions.m13527h(view, this.f21745e.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m21373a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e$b */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$e;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5996e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21748e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5996e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$e$c */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$e;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5996e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterViewModel.Configuration f21749e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsFilterViewModel.Configuration configuration) {
                super(1);
                this.f21749e = configuration;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5996e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.configuration.getColorStrategy() == this.f21749e.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5996e(DnsFiltersFragment dnsFiltersFragment, DnsFilterViewModel.Configuration configuration) {
            super(C7991g.f28276X, new a(configuration, dnsFiltersFragment), null, b.f21748e, new c(configuration), false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f21744h = dnsFiltersFragment;
            this.configuration = configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$f;", "LN4/q;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "LL2/c$b;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;LL2/c$b;)V", "g", "LL2/c$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5997f extends C1379q<C5997f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DnsFilterViewModel.Configuration configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DnsFiltersFragment f21751h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterViewModel.Configuration f21752e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFiltersFragment f21753i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11398a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFiltersFragment f21754e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11398a(DnsFiltersFragment dnsFiltersFragment) {
                    super(1);
                    this.f21754e = dnsFiltersFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21381a(boolean z9) {
                    this.f21754e.m21349N().m7561y(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21381a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsFilterViewModel.Configuration configuration, DnsFiltersFragment dnsFiltersFragment) {
                super(3);
                this.f21752e = configuration;
                this.f21753i = dnsFiltersFragment;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21379c(DnsFiltersFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                int i10 = C7990f.f27958k;
                Bundle bundle = new Bundle();
                bundle.putSerializable("user_filter_mode", UserFilterType.DnsFilter);
                BundleExtensions.m39803i(bundle, this$0.mo9433c());
                Unit unit = Unit.f31232a;
                this$0.m14045o(i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m21380b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30056ju);
                view.setSwitchTalkback(C7996l.f30056ju);
                view.setMiddleSummary(C7996l.f29928gu);
                view.setCheckedQuietly(this.f21752e.getUserRulesEnabled());
                view.setOnSwitchCheckedChangeListener(new C11398a(this.f21753i));
                final DnsFiltersFragment dnsFiltersFragment = this.f21753i;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsFiltersFragment.C5997f.a.m21379c(dnsFiltersFragment, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, this.f21752e.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
                m21380b(aVar, constructITDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f$b */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$f;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5997f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21755e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5997f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$f$c */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$f;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFiltersFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5997f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterViewModel.Configuration f21756e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsFilterViewModel.Configuration configuration) {
                super(1);
                this.f21756e = configuration;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5997f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.configuration.getColorStrategy() == this.f21756e.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5997f(DnsFiltersFragment dnsFiltersFragment, DnsFilterViewModel.Configuration configuration) {
            super(new a(configuration, dnsFiltersFragment), null, b.f21755e, new c(configuration), false, 18, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f21751h = dnsFiltersFragment;
            this.configuration = configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$g */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LL2/c$b;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5998g extends Lambda implements Function1<OptionalHolder<DnsFilterViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21758i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5998g(View view) {
            super(1);
            this.f21758i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21384a(OptionalHolder<DnsFilterViewModel.Configuration> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            DnsFiltersFragment.this.m21343Q(this.f21758i, configurationHolder);
            TransitiveWarningHandler transitiveWarningHandler = DnsFiltersFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
            RecyclerAssistant recyclerAssistant = DnsFiltersFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            DnsFiltersFragment dnsFiltersFragment = DnsFiltersFragment.this;
            View viewFindViewById = this.f21758i.findViewById(C7990f.f27874c3);
            Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
            dnsFiltersFragment.recyclerAssistant = dnsFiltersFragment.m21342P((RecyclerView) viewFindViewById, configurationHolder);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder) {
            m21384a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$h */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5999h extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f21760i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5999h(String str) {
            super(0);
            this.f21760i = str;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFiltersFragment.this.m21349N().m7556t(this.f21760i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$i */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6000i implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21761a;

        public C6000i(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21761a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21761a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21761a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6001j extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterViewModel.Configuration> f21762e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFiltersFragment f21763i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<DnsFilterViewModel.Configuration> f21764e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFiltersFragment f21765i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder, DnsFiltersFragment dnsFiltersFragment) {
                super(1);
                this.f21764e = optionalHolder;
                this.f21765i = dnsFiltersFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                DnsFilterViewModel.Configuration configurationM1363a = this.f21764e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                entities.add(new C5995d(this.f21765i, configurationM1363a));
                entities.add(new C5996e(this.f21765i, configurationM1363a));
                entities.add(this.f21765i.new C5992a());
                entities.add(new C5997f(this.f21765i, configurationM1363a));
                List<DnsFilterWithMeta> listM7565c = configurationM1363a.m7565c();
                DnsFiltersFragment dnsFiltersFragment = this.f21765i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM7565c, 10));
                Iterator<T> it = listM7565c.iterator();
                while (it.hasNext()) {
                    arrayList.add(new C5994c(dnsFiltersFragment, (DnsFilterWithMeta) it.next(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$b */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f21766e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21386a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5996e.class)));
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5996e.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m21386a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFiltersFragment f21767e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFiltersFragment f21768e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11399a extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ DnsFiltersFragment f21769e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11399a(DnsFiltersFragment dnsFiltersFragment) {
                        super(1);
                        this.f21769e = dnsFiltersFragment;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf((swipeIf instanceof C5994c) && this.f21769e.m21349N().m7554o(((C5994c) swipeIf).getFilterWithMeta().getFilter()));
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$b */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ DnsFiltersFragment f21770e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref2 f21771i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref4<String> f21772j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(DnsFiltersFragment dnsFiltersFragment, Ref2 ref2, Ref4<String> ref4) {
                        super(1);
                        this.f21770e = dnsFiltersFragment;
                        this.f21771i = ref2;
                        this.f21772j = ref4;
                    }

                    /* JADX WARN: Type inference failed for: r4v5, types: [T, java.lang.String] */
                    /* JADX INFO: renamed from: a */
                    public final void m21390a(AbstractC1350S<?> action) {
                        Intrinsics3.m34267g(action, "$this$action");
                        C5994c c5994c = action instanceof C5994c ? (C5994c) action : null;
                        if (c5994c != null) {
                            DnsFiltersFragment dnsFiltersFragment = this.f21770e;
                            Ref2 ref2 = this.f21771i;
                            Ref4<String> ref4 = this.f21772j;
                            FilterRemovalResult filterRemovalResultM7557u = dnsFiltersFragment.m21349N().m7557u(c5994c.getFilterWithMeta());
                            ref2.f36705e = filterRemovalResultM7557u.getIndex();
                            ref4.f36707e = filterRemovalResultM7557u.getFilterBody();
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21390a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$j$c$a$c, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11400c extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ DnsFiltersFragment f21773e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref2 f21774i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref4<String> f21775j;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11400c(DnsFiltersFragment dnsFiltersFragment, Ref2 ref2, Ref4<String> ref4) {
                        super(1);
                        this.f21773e = dnsFiltersFragment;
                        this.f21774i = ref2;
                        this.f21775j = ref4;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21391a(AbstractC1350S<?> undo) {
                        Intrinsics3.m34267g(undo, "$this$undo");
                        C5994c c5994c = undo instanceof C5994c ? (C5994c) undo : null;
                        if (c5994c != null) {
                            this.f21773e.m21349N().m7550i(c5994c.getFilterWithMeta(), this.f21774i.f36705e, this.f21775j.f36707e);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21391a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(DnsFiltersFragment dnsFiltersFragment) {
                    super(1);
                    this.f21768e = dnsFiltersFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21388a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    Ref2 ref2 = new Ref2();
                    ref2.f36705e = -1;
                    Ref4 ref4 = new Ref4();
                    ref4.f36707e = "";
                    remove.m8751i(new C11399a(this.f21768e));
                    remove.m8743a(new b(this.f21768e, ref2, ref4));
                    remove.m8752j(new C11400c(this.f21768e, ref2, ref4));
                    remove.getSnackMessageText().m29804h(C7996l.f29799du);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m21388a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsFiltersFragment dnsFiltersFragment) {
                super(1);
                this.f21767e = dnsFiltersFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21387a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                onSwipe.m8758c(SwipeHandlers2.Both, new a(this.f21767e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m21387a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6001j(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder, DnsFiltersFragment dnsFiltersFragment) {
            super(1);
            this.f21762e = optionalHolder;
            this.f21763i = dnsFiltersFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21385a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f21762e, this.f21763i));
            linearRecycler.m8718q(b.f21766e);
            linearRecycler.m8723v(new c(this.f21763i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21385a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$k */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6002k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<DnsFilterViewModel.Configuration> f21777i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6002k(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21777i = optionalHolder;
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
            DnsFiltersFragment dnsFiltersFragment = DnsFiltersFragment.this;
            int[] iArr = {C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5, C7990f.f27975l5, C7990f.f27986m5};
            int i10 = C7990f.f27598D4;
            Bundle bundle = new Bundle();
            DnsFilterViewModel.Configuration configurationM1363a = this.f21777i.m1363a();
            if (configurationM1363a != null && (selectedProxy = configurationM1363a.getSelectedProxy()) != null && (id = selectedProxy.getId()) != null) {
                bundle.putInt("current_proxy_id", id.intValue());
            }
            Unit unit = Unit.f31232a;
            dnsFiltersFragment.m14047s(iArr, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$l */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6003l extends Lambda implements InterfaceC10177a<Unit> {
        public C6003l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(DnsFiltersFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$m */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6004m extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f21779e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$m$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f21780e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f21780e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f21780e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6004m(View view) {
            super(0);
            this.f21779e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f21779e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f21779e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$n */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6005n extends Lambda implements InterfaceC10177a<Unit> {
        public C6005n() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFiltersFragment.this.m21349N().m7559w();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$o */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6006o extends Lambda implements InterfaceC10177a<Unit> {
        public C6006o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFiltersFragment.this.m14045o(C7990f.f28084v4, BundleExtensions.m39803i(new Bundle(), DnsFiltersFragment.this.mo9433c()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$p */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6007p extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterViewModel.Configuration> f21783e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6007p(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21783e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterViewModel.Configuration configurationM1363a = this.f21783e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getDnsProtectionEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$q */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6008q extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterViewModel.Configuration> f21784e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6008q(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21784e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterViewModel.Configuration configurationM1363a = this.f21784e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getManualProxyEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$r */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6009r extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterViewModel.Configuration> f21785e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6009r(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21785e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterViewModel.Configuration configurationM1363a = this.f21785e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getPrivateDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$s */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6010s extends Lambda implements InterfaceC10177a<Unit> {
        public C6010s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFiltersFragment.this.m21349N().m7551k();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$t */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6011t extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterViewModel.Configuration> f21787e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6011t(OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21787e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterViewModel.Configuration configurationM1363a = this.f21787e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getFakeDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u */
    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/h;", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LC4/h;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6012u extends Lambda implements Function1<SceneDialogPackager2, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<String, DnsFilterInfo> f21789i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<DnsFilterInfo, Boolean> f21790j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ InterfaceC10177a<Unit> f21791k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<Function1<Uri, Unit>> f21792e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFiltersFragment f21793i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<DnsFilterInfo> f21794j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<String, DnsFilterInfo> f21795k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f21796l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11401a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f21797e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<Function1<Uri, Unit>> f21798i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/net/Uri;", "it", "Le7/E;", "a", "(Landroid/net/Uri;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11402a extends Lambda implements Function1<Uri, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ ConstructLEIT f21799e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11402a(ConstructLEIT constructLEIT) {
                        super(1);
                        this.f21799e = constructLEIT;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21403a(Uri uri) {
                        String string;
                        ConstructLEIT constructLEIT = this.f21799e;
                        if (uri == null || (string = uri.toString()) == null) {
                            string = "";
                        }
                        constructLEIT.setText(string);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(Uri uri) {
                        m21403a(uri);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11401a(Ref4<ConstructLEIT> ref4, Ref4<Function1<Uri, Unit>> ref5) {
                    super(1);
                    this.f21797e = ref4;
                    this.f21798i = ref5;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Type inference failed for: r4v4, types: [T, com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$a$a] */
                /* JADX INFO: renamed from: c */
                public static final void m21401c(Ref4 input, Ref4 textSetter, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(textSetter, "$textSetter");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    T t10 = 0;
                    ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                    if (constructLEIT != null) {
                        constructLEIT.setLabelText(C7996l.f29501Wt);
                        constructLEIT.setHint(C7996l.f29375Tt);
                        textSetter.f36707e = new C11402a(constructLEIT);
                        t10 = constructLEIT;
                    }
                    input.f36707e = t10;
                }

                /* JADX INFO: renamed from: b */
                public final void m21402b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ConstructLEIT> ref4 = this.f21797e;
                    final Ref4<Function1<Uri, Unit>> ref5 = this.f21798i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: h2.x
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            DnsFiltersFragment.C6012u.a.C11401a.m21401c(ref4, ref5, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m21402b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f21800e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsFiltersFragment f21801i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<DnsFilterInfo> f21802j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<String, DnsFilterInfo> f21803k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ int f21804l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11403a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ConstructLEIT> f21805e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DnsFiltersFragment f21806i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Ref4<DnsFilterInfo> f21807j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Function1<String, DnsFilterInfo> f21808k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ int f21809l;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11404a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<DnsFilterInfo> f21810e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ Function1<String, DnsFilterInfo> f21811i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ String f21812j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ DialogProgressAnimation f21813k;

                        /* JADX INFO: renamed from: l */
                        public final /* synthetic */ SceneDialog f21814l;

                        /* JADX INFO: renamed from: m */
                        public final /* synthetic */ int f21815m;

                        /* JADX INFO: renamed from: n */
                        public final /* synthetic */ DnsFiltersFragment f21816n;

                        /* JADX INFO: renamed from: o */
                        public final /* synthetic */ Ref4<ConstructLEIT> f21817o;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C11404a(Ref4<DnsFilterInfo> ref4, Function1<? super String, DnsFilterInfo> function1, String str, DialogProgressAnimation dialogProgressAnimation, SceneDialog sceneDialog, int i10, DnsFiltersFragment dnsFiltersFragment, Ref4<ConstructLEIT> ref5) {
                            super(0);
                            this.f21810e = ref4;
                            this.f21811i = function1;
                            this.f21812j = str;
                            this.f21813k = dialogProgressAnimation;
                            this.f21814l = sceneDialog;
                            this.f21815m = i10;
                            this.f21816n = dnsFiltersFragment;
                            this.f21817o = ref5;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: b */
                        public static final void m21409b(Ref4 input) {
                            Intrinsics3.m34267g(input, "$input");
                            ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                            if (constructLEIT != null) {
                                constructLEIT.m24367y(C7996l.f29417Ut, 1);
                            }
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX WARN: Type inference failed for: r1v1, types: [T, java.lang.Object] */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f21810e.f36707e = this.f21811i.invoke(this.f21812j);
                            this.f21813k.stop();
                            if (this.f21810e.f36707e != null) {
                                this.f21814l.mo23881e(this.f21815m);
                                return;
                            }
                            View view = this.f21816n.getView();
                            if (view != null) {
                                final Ref4<ConstructLEIT> ref4 = this.f21817o;
                                view.post(new Runnable() { // from class: h2.z
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        DnsFiltersFragment.C6012u.a.b.C11403a.C11404a.m21409b(ref4);
                                    }
                                });
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11403a(Ref4<ConstructLEIT> ref4, DnsFiltersFragment dnsFiltersFragment, Ref4<DnsFilterInfo> ref5, Function1<? super String, DnsFilterInfo> function1, int i10) {
                        super(1);
                        this.f21805e = ref4;
                        this.f21806i = dnsFiltersFragment;
                        this.f21807j = ref5;
                        this.f21808k = function1;
                        this.f21809l = i10;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m21406c(Ref4 input, DnsFiltersFragment this$0, Ref4 filterInfo, Function1 getFilterInfo, int i10, SceneDialog dialog, DialogProgressAnimation progress) {
                        String trimmedText;
                        ConstructLEIT constructLEIT;
                        ConstructLEIT constructLEIT2;
                        Intrinsics3.m34267g(input, "$input");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(filterInfo, "$filterInfo");
                        Intrinsics3.m34267g(getFilterInfo, "$getFilterInfo");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(progress, "progress");
                        ConstructLEIT constructLEIT3 = (ConstructLEIT) input.f36707e;
                        if (constructLEIT3 == null || (trimmedText = constructLEIT3.getTrimmedText()) == null) {
                            return;
                        }
                        boolean z9 = !StringsJVM.m8997y(trimmedText);
                        if (!z9 && (constructLEIT2 = (ConstructLEIT) input.f36707e) != null) {
                            constructLEIT2.m24367y(C7996l.f29459Vt, 1);
                        }
                        if (!z9) {
                            trimmedText = null;
                        }
                        if (trimmedText != null) {
                            boolean zIsValidUrl = URLUtil.isValidUrl(trimmedText);
                            if (!zIsValidUrl && (constructLEIT = (ConstructLEIT) input.f36707e) != null) {
                                constructLEIT.m24367y(C7996l.f29417Ut, 1);
                            }
                            String str = zIsValidUrl ? trimmedText : null;
                            if (str != null) {
                                progress.start();
                                this$0.m21341M().getBackground().mo34931d(new C11404a(filterInfo, getFilterInfo, str, progress, dialog, i10, this$0, input));
                            }
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m21407b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29333St);
                        final Ref4<ConstructLEIT> ref4 = this.f21805e;
                        final DnsFiltersFragment dnsFiltersFragment = this.f21806i;
                        final Ref4<DnsFilterInfo> ref5 = this.f21807j;
                        final Function1<String, DnsFilterInfo> function1 = this.f21808k;
                        final int i10 = this.f21809l;
                        positive.m2910d(new DialogInterface.b() { // from class: h2.y
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                DnsFiltersFragment.C6012u.a.b.C11403a.m21406c(ref4, dnsFiltersFragment, ref5, function1, i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m21407b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$a$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11405b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11405b f21818e = new C11405b();

                    public C11405b() {
                        super(1);
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m21411c(SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23882h(24);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m21412b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29291Rt);
                        neutral.m2910d(new DialogInterface.b() { // from class: h2.A
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                DnsFiltersFragment.C6012u.a.b.C11405b.m21411c((SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m21412b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(Ref4<ConstructLEIT> ref4, DnsFiltersFragment dnsFiltersFragment, Ref4<DnsFilterInfo> ref5, Function1<? super String, DnsFilterInfo> function1, int i10) {
                    super(1);
                    this.f21800e = ref4;
                    this.f21801i = dnsFiltersFragment;
                    this.f21802j = ref5;
                    this.f21803k = function1;
                    this.f21804l = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m21404a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2887w(true);
                    buttons.m2884q(new C11403a(this.f21800e, this.f21801i, this.f21802j, this.f21803k, this.f21804l));
                    buttons.m2883o(C11405b.f21818e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m21404a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref4<Function1<Uri, Unit>> ref4, DnsFiltersFragment dnsFiltersFragment, Ref4<DnsFilterInfo> ref5, Function1<? super String, DnsFilterInfo> function1, int i10) {
                super(1);
                this.f21792e = ref4;
                this.f21793i = dnsFiltersFragment;
                this.f21794j = ref5;
                this.f21795k = function1;
                this.f21796l = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m21399a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29714bu);
                Ref4 ref4 = new Ref4();
                defaultAct.m3166e(C7991g.f28162E, new C11401a(ref4, this.f21792e));
                defaultAct.m3165d(new b(ref4, this.f21793i, this.f21794j, this.f21795k, this.f21796l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m21399a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LF4/c;", "Le7/E;", "a", "(LF4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DefaultActPackager, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<DnsFilterInfo> f21819e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFiltersFragment f21820i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<DnsFilterInfo, Boolean> f21821j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ InterfaceC10177a<Unit> f21822k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f21823l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$a */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/e;", "Le7/E;", "b", "(LE4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<ActViewConfiguration2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f21824e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<DnsFilterInfo> f21825i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(Ref4<ConstructLEIT> ref4, Ref4<DnsFilterInfo> ref5) {
                    super(1);
                    this.f21824e = ref4;
                    this.f21825i = ref5;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m21415c(Ref4 input, Ref4 filterInfo, View view, SceneDialog sceneDialog) {
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(filterInfo, "$filterInfo");
                    Intrinsics3.m34267g(view, "view");
                    Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 1>");
                    T t10 = 0;
                    ConstructLEIT constructLEIT = view instanceof ConstructLEIT ? (ConstructLEIT) view : null;
                    if (constructLEIT != null) {
                        DnsFilterInfo dnsFilterInfo = (DnsFilterInfo) filterInfo.f36707e;
                        if (dnsFilterInfo != null) {
                            constructLEIT.setText(dnsFilterInfo.getTitle());
                        }
                        constructLEIT.setHint(C7996l.f29627Zt);
                        t10 = constructLEIT;
                    }
                    input.f36707e = t10;
                }

                /* JADX INFO: renamed from: b */
                public final void m21416b(ActViewConfiguration2 customView) {
                    Intrinsics3.m34267g(customView, "$this$customView");
                    final Ref4<ConstructLEIT> ref4 = this.f21824e;
                    final Ref4<DnsFilterInfo> ref5 = this.f21825i;
                    customView.m2894a(new ActViewConfiguration3() { // from class: h2.B
                        @Override // p045E4.ActViewConfiguration3
                        /* JADX INFO: renamed from: a */
                        public final void mo2897a(View view, SceneDialog sceneDialog) {
                            DnsFiltersFragment.C6012u.b.a.m21415c(ref4, ref5, view, sceneDialog);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActViewConfiguration2 actViewConfiguration2) {
                    m21416b(actViewConfiguration2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFiltersFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/b;", "Le7/E;", "a", "(LE4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11406b extends Lambda implements Function1<ActButtons, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f21826e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<DnsFilterInfo> f21827i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DnsFiltersFragment f21828j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<DnsFilterInfo, Boolean> f21829k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC10177a<Unit> f21830l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ int f21831m;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<ConstructLEIT> f21832e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<DnsFilterInfo> f21833i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ DnsFiltersFragment f21834j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ Function1<DnsFilterInfo, Boolean> f21835k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ InterfaceC10177a<Unit> f21836l;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11407a extends Lambda implements Function1<Integer, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<ConstructLEIT> f21837e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ DnsFiltersFragment f21838i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11407a(Ref4<ConstructLEIT> ref4, DnsFiltersFragment dnsFiltersFragment) {
                            super(1);
                            this.f21837e = ref4;
                            this.f21838i = dnsFiltersFragment;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m21421a(int i10) {
                            ConstructLEIT constructLEIT = this.f21837e.f36707e;
                            if (constructLEIT != null) {
                                constructLEIT.m24368z(FragmentExtensions.m23996e(this.f21838i, C7996l.f29346T5, new Object[]{Integer.valueOf(i10)}, null, 4, null), 1);
                            }
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            m21421a(num.intValue());
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public a(Ref4<ConstructLEIT> ref4, Ref4<DnsFilterInfo> ref5, DnsFiltersFragment dnsFiltersFragment, Function1<? super DnsFilterInfo, Boolean> function1, InterfaceC10177a<Unit> interfaceC10177a) {
                        super(1);
                        this.f21832e = ref4;
                        this.f21833i = ref5;
                        this.f21834j = dnsFiltersFragment;
                        this.f21835k = function1;
                        this.f21836l = interfaceC10177a;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: c */
                    public static final void m21419c(Ref4 input, Ref4 filterInfo, DnsFiltersFragment this$0, Function1 addCustomFilter, InterfaceC10177a showErrorSnack, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        String strM24363u;
                        Intrinsics3.m34267g(input, "$input");
                        Intrinsics3.m34267g(filterInfo, "$filterInfo");
                        Intrinsics3.m34267g(this$0, "this$0");
                        Intrinsics3.m34267g(addCustomFilter, "$addCustomFilter");
                        Intrinsics3.m34267g(showErrorSnack, "$showErrorSnack");
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                        if (constructLEIT == null || (strM24363u = constructLEIT.m24363u(new C11407a(input, this$0))) == null) {
                            return;
                        }
                        if (StringsJVM.m8997y(strM24363u)) {
                            ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                            if (constructLEIT2 != null) {
                                constructLEIT2.m24367y(C7996l.f29459Vt, 1);
                            }
                            strM24363u = null;
                        }
                        if (strM24363u != null) {
                            DnsFilterInfo dnsFilterInfo = (DnsFilterInfo) filterInfo.f36707e;
                            if (dnsFilterInfo != null) {
                                dnsFilterInfo.m40022f(strM24363u);
                                if (!((Boolean) addCustomFilter.invoke(dnsFilterInfo)).booleanValue()) {
                                    showErrorSnack.invoke();
                                }
                            }
                            dialog.dismiss();
                        }
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m21420b(ActButtons3 positive) {
                        Intrinsics3.m34267g(positive, "$this$positive");
                        positive.getText().m29804h(C7996l.f29543Xt);
                        final Ref4<ConstructLEIT> ref4 = this.f21832e;
                        final Ref4<DnsFilterInfo> ref5 = this.f21833i;
                        final DnsFiltersFragment dnsFiltersFragment = this.f21834j;
                        final Function1<DnsFilterInfo, Boolean> function1 = this.f21835k;
                        final InterfaceC10177a<Unit> interfaceC10177a = this.f21836l;
                        positive.m2910d(new DialogInterface.b() { // from class: h2.C
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                DnsFiltersFragment.C6012u.b.C11406b.a.m21419c(ref4, ref5, dnsFiltersFragment, function1, interfaceC10177a, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m21420b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$b$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsFiltersFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LE4/i;", "Le7/E;", "b", "(LE4/i;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11408b extends Lambda implements Function1<ActButtons3, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ int f21839e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11408b(int i10) {
                        super(1);
                        this.f21839e = i10;
                    }

                    /* JADX INFO: Access modifiers changed from: private */
                    /* JADX INFO: renamed from: c */
                    public static final void m21423c(int i10, SceneDialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                        Intrinsics3.m34267g(dialog, "dialog");
                        Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                        dialog.mo23881e(i10);
                    }

                    /* JADX INFO: renamed from: b */
                    public final void m21424b(ActButtons3 neutral) {
                        Intrinsics3.m34267g(neutral, "$this$neutral");
                        neutral.getText().m29804h(C7996l.f29585Yt);
                        final int i10 = this.f21839e;
                        neutral.m2910d(new DialogInterface.b() { // from class: h2.D
                            @Override // p539y4.DialogInterface.b
                            /* JADX INFO: renamed from: a */
                            public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                DnsFiltersFragment.C6012u.b.C11406b.C11408b.m21423c(i10, (SceneDialog) dialogInterface, dialogProgressAnimation);
                            }
                        });
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(ActButtons3 actButtons3) {
                        m21424b(actButtons3);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11406b(Ref4<ConstructLEIT> ref4, Ref4<DnsFilterInfo> ref5, DnsFiltersFragment dnsFiltersFragment, Function1<? super DnsFilterInfo, Boolean> function1, InterfaceC10177a<Unit> interfaceC10177a, int i10) {
                    super(1);
                    this.f21826e = ref4;
                    this.f21827i = ref5;
                    this.f21828j = dnsFiltersFragment;
                    this.f21829k = function1;
                    this.f21830l = interfaceC10177a;
                    this.f21831m = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m21417a(ActButtons buttons) {
                    Intrinsics3.m34267g(buttons, "$this$buttons");
                    buttons.m2884q(new a(this.f21826e, this.f21827i, this.f21828j, this.f21829k, this.f21830l));
                    buttons.m2883o(new C11408b(this.f21831m));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ActButtons actButtons) {
                    m21417a(actButtons);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref4<DnsFilterInfo> ref4, DnsFiltersFragment dnsFiltersFragment, Function1<? super DnsFilterInfo, Boolean> function1, InterfaceC10177a<Unit> interfaceC10177a, int i10) {
                super(1);
                this.f21819e = ref4;
                this.f21820i = dnsFiltersFragment;
                this.f21821j = function1;
                this.f21822k = interfaceC10177a;
                this.f21823l = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m21413a(DefaultActPackager defaultAct) {
                Intrinsics3.m34267g(defaultAct, "$this$defaultAct");
                defaultAct.getTitle().m29804h(C7996l.f29671au);
                Ref4 ref4 = new Ref4();
                defaultAct.m3166e(C7991g.f28371l, new a(ref4, this.f21819e));
                defaultAct.m3165d(new C11406b(ref4, this.f21819e, this.f21820i, this.f21821j, this.f21822k, this.f21823l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DefaultActPackager defaultActPackager) {
                m21413a(defaultActPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$u$c */
        /* JADX INFO: compiled from: DnsFiltersFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21840a;

            static {
                int[] iArr = new int[RequestResult3.values().length];
                try {
                    iArr[RequestResult3.Granted.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[RequestResult3.DeniedForever.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[RequestResult3.Denied.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f21840a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6012u(Function1<? super String, DnsFilterInfo> function1, Function1<? super DnsFilterInfo, Boolean> function2, InterfaceC10177a<Unit> interfaceC10177a) {
            super(1);
            this.f21789i = function1;
            this.f21790j = function2;
            this.f21791k = interfaceC10177a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: e */
        public static final void m21395e(Ref4 textSetter, int i10, int i11, Intent intent, Context context, SceneDialog sceneDialog) {
            Function1 function1;
            Intrinsics3.m34267g(textSetter, "$textSetter");
            Intrinsics3.m34267g(context, "<anonymous parameter 3>");
            Intrinsics3.m34267g(sceneDialog, "<anonymous parameter 4>");
            if (i11 == -1) {
                if ((intent != null ? intent.getData() : null) == null || i10 != 24 || (function1 = (Function1) textSetter.f36707e) == null) {
                    return;
                }
                function1.invoke(intent.getData());
            }
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* JADX INFO: renamed from: f */
        public static final void m21396f(SceneDialog dialog, FileManagerWrapper.a aVar, RequestResult3 requestResult) {
            Intrinsics3.m34267g(dialog, "dialog");
            Intrinsics3.m34267g(aVar, "<anonymous parameter 1>");
            Intrinsics3.m34267g(requestResult, "requestResult");
            int i10 = c.f21840a[requestResult.ordinal()];
            if (i10 == 1) {
                dialog.mo23882h(24);
            } else {
                if (i10 != 2) {
                    return;
                }
                DialogExtensions.m28735a(dialog, C7996l.f29885fu, C7996l.f30400ru, C7996l.f29304S5);
            }
        }

        /* JADX INFO: renamed from: g */
        public static final void m21397g(DnsFiltersFragment this$0, SceneDialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m21349N().m7881b(EventRefererPage.AddDnsFilterDialog, this$0.mo9433c());
        }

        /* JADX INFO: renamed from: d */
        public final void m21398d(SceneDialogPackager2 sceneDialog) {
            Intrinsics3.m34267g(sceneDialog, "$this$sceneDialog");
            int iM1333e = sceneDialog.m1333e();
            int iM1333e2 = sceneDialog.m1333e();
            Ref4 ref4 = new Ref4();
            final Ref4 ref5 = new Ref4();
            sceneDialog.m1334f(new DialogInterface.a() { // from class: h2.u
                @Override // p539y4.DialogInterface.a
                /* JADX INFO: renamed from: a */
                public final void mo12847a(int i10, int i11, Intent intent, Context context, DialogInterface dialogInterface) {
                    DnsFiltersFragment.C6012u.m21395e(ref5, i10, i11, intent, context, (SceneDialog) dialogInterface);
                }
            });
            sceneDialog.m1336h(new DialogInterface.e() { // from class: h2.v
                @Override // p539y4.DialogInterface.e
                /* JADX INFO: renamed from: a */
                public final void mo12848a(DialogInterface dialogInterface, FileManagerWrapper.a aVar, RequestResult3 requestResult3) {
                    DnsFiltersFragment.C6012u.m21396f((SceneDialog) dialogInterface, aVar, requestResult3);
                }
            });
            sceneDialog.m1329a(iM1333e, "Import a DNS filter", new a(ref5, DnsFiltersFragment.this, ref4, this.f21789i, iM1333e2));
            sceneDialog.m1329a(iM1333e2, "New custom DNS filter", new b(ref4, DnsFiltersFragment.this, this.f21790j, this.f21791k, iM1333e));
            final DnsFiltersFragment dnsFiltersFragment = DnsFiltersFragment.this;
            sceneDialog.m1337i(new DialogInterface.f() { // from class: h2.w
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    DnsFiltersFragment.C6012u.m21397g(dnsFiltersFragment, (SceneDialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SceneDialogPackager2 sceneDialogPackager2) {
            m21398d(sceneDialogPackager2);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$v */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6013v extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21841e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6013v(String str) {
            super(0);
            this.f21841e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f21841e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$w */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6014w extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21842e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6014w(String str) {
            super(0);
            this.f21842e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f21842e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$x */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6015x extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21843e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6015x(String str) {
            super(0);
            this.f21843e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f21843e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$y */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6016y extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21844e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6016y(String str) {
            super(0);
            this.f21844e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21844e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFiltersFragment$z */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6017z extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21845e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6017z(Fragment fragment) {
            super(0);
            this.f21845e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21845e;
        }
    }

    public DnsFiltersFragment() {
        DI di = DI.f41138a;
        this.bus = LazyJVM.m27662b(new C6013v(null));
        this.threading = LazyJVM.m27662b(new C6014w(null));
        C6016y c6016y = new C6016y(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5989A(new C6017z(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(DnsFilterViewModel.class), new C5990B(lazy5M27661a), new C5991C(null, lazy5M27661a), c6016y);
        this.localization = LazyJVM.m27662b(new C6015x(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final Localization m21340L() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: M */
    public final Threading m21341M() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: P */
    public final RecyclerAssistant m21342P(RecyclerView recyclerView, OptionalHolder<DnsFilterViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6001j(configurationHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final void m21343Q(View view, OptionalHolder<DnsFilterViewModel.Configuration> optionalHolder) {
        int i10;
        Spanned spannedFromHtml;
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C6003l c6003l = new C6003l();
        C6004m c6004m = new C6004m(view);
        C6002k c6002k = new C6002k(optionalHolder);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i11 = C7996l.f30228nu;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30099ku), (InterfaceC10177a) new C6005n(), (InterfaceC10177a) new C6006o(), (InterfaceC10177a) new C6007p(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i12 = C7996l.f30271ou;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f30142lu), (InterfaceC10177a) c6003l, (InterfaceC10177a) c6003l, (InterfaceC10177a) new C6008q(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i13 = C7996l.f30314pu;
        Object[] objArr = new Object[0];
        if (i13 == 0) {
            spannedFromHtml = null;
            i10 = 63;
        } else {
            String string = context3.getString(i13, Arrays.copyOf(objArr, 0));
            i10 = 63;
            spannedFromHtml = HtmlCompat.fromHtml(string, 63);
        }
        TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) spannedFromHtml, view.getContext().getText(C7996l.f30185mu), (InterfaceC10177a) c6004m, (InterfaceC10177a) c6004m, (InterfaceC10177a) new C6009r(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null);
        Context context4 = view.getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        int i14 = C7996l.f29800dv;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, new TransitiveWarningBundle((CharSequence) (i14 == 0 ? null : HtmlCompat.fromHtml(context4.getString(i14, Arrays.copyOf(new Object[0], 0)), i10)), view.getContext().getText(C7996l.f29672av), (InterfaceC10177a) new C6010s(), (InterfaceC10177a) c6002k, (InterfaceC10177a) new C6011t(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: w */
    private final Bus m21344w() {
        return (Bus) this.bus.getValue();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: K, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.DnsFiltersScreen;
    }

    /* JADX INFO: renamed from: N */
    public final DnsFilterViewModel m21349N() {
        return (DnsFilterViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final DnsFilterInfo m21350O(String url) {
        DnsFilteringManager.b bVar = (DnsFilteringManager.b) ChannelExtensions.m35016a(m21344w(), m21341M().getBackground(), 100000L, new KClass[]{Reflection.m34216b(DnsFilteringManager.b.class)}, (496 & 16) != 0 ? null : "Start getting a DNS filter info for '" + url + "'", (496 & 32) != 0 ? false : false, (496 & 64) != 0 ? false : false, (496 & 128) != 0 ? null : null, (496 & 256) != 0 ? null : new C5999h(url));
        if (bVar != null) {
            return bVar.getFilterInfo();
        }
        return null;
    }

    /* JADX INFO: renamed from: R */
    public final void m21351R(Function1<? super String, DnsFilterInfo> getFilterInfo, Function1<? super DnsFilterInfo, Boolean> addCustomFilter, InterfaceC10177a<Unit> showErrorSnack, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        SceneDialogPackager3.m1345b(activity, "Add a new DNS filter", null, sourceView, new C6012u(getFilterInfo, addCustomFilter, showErrorSnack), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28245R4, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
        this.recyclerAssistant = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m21349N().m7555q();
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RealTimeLiveData<OptionalHolder<DnsFilterViewModel.Configuration>> realTimeLiveDataM7552l = m21349N().m7552l();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM7552l.observe(viewLifecycleOwner, new C6000i(new C5998g(view)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21349N(), null, 1, null);
    }
}
