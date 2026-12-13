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
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.dns.DnsFilterDetailsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.support.Ellipsize;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Map;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p056F5.Localization;
import p081I0.OutboundProxy;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p225W4.ShadowExtensions2;
import p225W4.VisibilityExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p264a3.DateFormatter;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p427o1.DnsFilterWithMeta;
import p438p1.FilterTag;
import p442p5.EndImage;
import p442p5.StartImage;
import p449q1.LocalizationInfo;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.MapExtensions;
import p528x3.StringExtensions3;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.DnsFilterDetailsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\u0018\u0000 32\u00020\u0001:\b456789:;B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u000f\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0005\u0010\u0003J!\u0010\u000b\u001a\u00020\n*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\r\u001a\u00020\u0004*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0015\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001a\u0010\u0003J\u000f\u0010\u001b\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001b\u0010\u0003J\u001f\u0010\u001f\u001a\u00020\u00042\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u0018\u0010/\u001a\u0004\u0018\u00010,8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b-\u0010.R\u0018\u00102\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b0\u00101¨\u0006<"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;", "LZ4/k;", "<init>", "()V", "Le7/E;", "J", "Landroid/view/View;", "LC5/b;", "LI2/t$b;", "configurationHolder", "LN4/Q;", "K", "(Landroid/view/View;LC5/b;)LN4/Q;", "L", "(Landroid/view/View;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "Lo1/b;", "filterWithMeta", "sourceView", "M", "(Lo1/b;Landroid/view/View;)V", "LI2/t;", "j", "Le7/g;", "I", "()LI2/t;", "vm", "LF5/f;", "k", "H", "()LF5/f;", "localization", "LA2/b;", "l", "LA2/b;", "transitiveWarningHandler", "m", "LN4/Q;", "recyclerAssistant", "n", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DnsFilterDetailsFragment extends NavigationFragment {

    /* JADX INFO: renamed from: o */
    public static final AsyncLoggerDecorator f21613o = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(DnsFilterDetailsFragment.class)));

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 localization;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$A */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5958A extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21618e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5958A(String str) {
            super(0);
            this.f21618e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21618e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$B */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5959B extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21619e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5959B(Fragment fragment) {
            super(0);
            this.f21619e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21619e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$C */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5960C extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21620e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5960C(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21620e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21620e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$D */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5961D extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21621e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5961D(Lazy5 lazy5) {
            super(0);
            this.f21621e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21621e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$E */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5962E extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21622e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21623i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5962E(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21622e = interfaceC10177a;
            this.f21623i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21622e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21623i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;", "LI2/t$b;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;LI2/t$b;)V", "g", "LI2/t$b;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5964b extends AbstractC1350S<C5964b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final DnsFilterDetailsViewModel.Configuration configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ DnsFilterDetailsFragment f21625h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterDetailsFragment f21626e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFilterDetailsViewModel.Configuration f21627i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11392a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFilterDetailsFragment f21628e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsFilterDetailsViewModel.Configuration f21629i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11392a(DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterDetailsViewModel.Configuration configuration) {
                    super(1);
                    this.f21628e = dnsFilterDetailsFragment;
                    this.f21629i = configuration;
                }

                /* JADX INFO: renamed from: a */
                public final void m21285a(boolean z9) {
                    this.f21628e.m21277I().m6094s(this.f21629i.getDnsFilterWithMeta(), z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21285a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b */
            /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<PopupPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ View f21630e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsFilterDetailsFragment f21631i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ DnsFilterDetailsViewModel.Configuration f21632j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11393a extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ View f21633e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DnsFilterDetailsFragment f21634i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ DnsFilterDetailsViewModel.Configuration f21635j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$a$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11394a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ DnsFilterDetailsFragment f21636e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ DnsFilterDetailsViewModel.Configuration f21637i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ View f21638j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11394a(DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterDetailsViewModel.Configuration configuration, View view) {
                            super(0);
                            this.f21636e = dnsFilterDetailsFragment;
                            this.f21637i = configuration;
                            this.f21638j = view;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f21636e.m21278M(this.f21637i.getDnsFilterWithMeta(), this.f21638j);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11393a(View view, DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterDetailsViewModel.Configuration configuration) {
                        super(1);
                        this.f21633e = view;
                        this.f21634i = dnsFilterDetailsFragment;
                        this.f21635j = configuration;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21287a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        Context context = this.f21633e.getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                        item.m7702f(new C11394a(this.f21634i, this.f21635j, this.f21633e));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m21287a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(View view, DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterDetailsViewModel.Configuration configuration) {
                    super(1);
                    this.f21630e = view;
                    this.f21631i = dnsFilterDetailsFragment;
                    this.f21632j = configuration;
                }

                /* JADX INFO: renamed from: a */
                public final void m21286a(PopupPackager popup) {
                    Intrinsics3.m34267g(popup, "$this$popup");
                    popup.m7708c(C7990f.f27855a8, new C11393a(this.f21630e, this.f21631i, this.f21632j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
                    m21286a(popupPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterDetailsViewModel.Configuration configuration) {
                super(3);
                this.f21626e = dnsFilterDetailsFragment;
                this.f21627i = configuration;
            }

            /* JADX INFO: renamed from: d */
            public static final void m21282d(DnsFilterDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m21270J();
            }

            /* JADX INFO: renamed from: e */
            public static final void m21283e(PopupInterface2 popup, View view) {
                Intrinsics3.m34267g(popup, "$popup");
                popup.show();
            }

            /* JADX INFO: renamed from: c */
            public final void m21284c(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                String strM6086j = this.f21626e.m21277I().m6086j(this.f21627i.getDnsFilterWithMeta().getFilter());
                View viewM8778b = aVar.m8778b(C7990f.f27993n1);
                if (viewM8778b != null) {
                    final DnsFilterDetailsFragment dnsFilterDetailsFragment = this.f21626e;
                    viewM8778b.setOnClickListener(new View.OnClickListener() { // from class: h2.l
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            DnsFilterDetailsFragment.C5964b.a.m21282d(dnsFilterDetailsFragment, view2);
                        }
                    });
                }
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(strM6086j);
                }
                ConstructITS constructITS = (ConstructITS) aVar.m8778b(C7990f.f27567A6);
                if (constructITS != null) {
                    DnsFilterDetailsViewModel.Configuration configuration = this.f21627i;
                    DnsFilterDetailsFragment dnsFilterDetailsFragment2 = this.f21626e;
                    constructITS.setMiddleTitle(strM6086j);
                    constructITS.setCheckedQuietly(configuration.getDnsFilterWithMeta().getMeta().getEnabled());
                    constructITS.setOnSwitchCheckedChangeListener(new C11392a(dnsFilterDetailsFragment2, configuration));
                    ViewColorStrategyExtensions.m13527h(constructITS, configuration.getColorStrategy());
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27862b3);
                if (textView2 != null) {
                    DnsFilterDetailsViewModel.Configuration configuration2 = this.f21627i;
                    DnsFilterDetailsFragment dnsFilterDetailsFragment3 = this.f21626e;
                    String description = configuration2.getDnsFilterWithMeta().getFilter().getDescription();
                    if (description == null || description.length() == 0) {
                        VisibilityExtensions.m13035b(textView2, false, 1, null);
                    } else {
                        VisibilityExtensions.m13036c(textView2);
                        textView2.setText(dnsFilterDetailsFragment3.m21277I().m6085i(configuration2.getDnsFilterWithMeta().getFilter()));
                    }
                }
                View viewM8778b2 = aVar.m8778b(C7990f.f27944i7);
                if (viewM8778b2 != null) {
                    DnsFilterDetailsViewModel.Configuration configuration3 = this.f21627i;
                    DnsFilterDetailsFragment dnsFilterDetailsFragment4 = this.f21626e;
                    if (!configuration3.getIsCustomFilter()) {
                        VisibilityExtensions.m13035b(viewM8778b2, false, 1, null);
                        return;
                    }
                    VisibilityExtensions.m13036c(viewM8778b2);
                    final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(viewM8778b2, C7992h.f28480e, new b(viewM8778b2, dnsFilterDetailsFragment4, configuration3));
                    viewM8778b2.setOnClickListener(new View.OnClickListener() { // from class: h2.m
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            DnsFilterDetailsFragment.C5964b.a.m21283e(popupInterface2M7711a, view2);
                        }
                    });
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21284c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5964b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21639e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5964b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$b$c */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b;", "Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5964b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterDetailsViewModel.Configuration f21640e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(DnsFilterDetailsViewModel.Configuration configuration) {
                super(1);
                this.f21640e = configuration;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5964b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.configuration.getColorStrategy() == this.f21640e.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5964b(DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterDetailsViewModel.Configuration configuration) {
            super(C7991g.f28312c3, new a(dnsFilterDetailsFragment, configuration), null, b.f21639e, new c(configuration), false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f21625h = dnsFilterDetailsFragment;
            this.configuration = configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$c */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$c;", "LN4/v;", "", "homepageUrl", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;LX4/a;)V", "g", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5965c extends C1384v<C5965c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$c$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21642e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21643i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ColorStrategy colorStrategy) {
                super(3);
                this.f21642e = str;
                this.f21643i = colorStrategy;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m21292c(ConstructITI view, String homepageUrl, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(homepageUrl, "$homepageUrl");
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, homepageUrl, null, false, 12, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m21293b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28927J6);
                view.setMiddleSummary(this.f21642e);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setMiddleSummarySingleLine(false);
                view.setMiddleSummaryMaxLines(2);
                view.setMiddleSummaryEllipsize(Ellipsize.End);
                final String str = this.f21642e;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.n
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsFilterDetailsFragment.C5965c.a.m21292c(view, str, view2);
                    }
                });
                StartImage.a.m37260a(view, C7989e.f27469h3, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21643i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21293b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$c$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5965c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21644e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5965c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$c$c */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$c;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5965c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f21645e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f21645e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5965c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f21645e == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5965c(String homepageUrl, ColorStrategy colorStrategy) {
            super(new a(homepageUrl, colorStrategy), null, b.f21644e, new c(colorStrategy), false, 18, null);
            Intrinsics3.m34267g(homepageUrl, "homepageUrl");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$d */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$d;", "LN4/v;", "", "date", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;LX4/a;)V", "g", "Ljava/lang/String;", "h", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5966d extends C1384v<C5966d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String date;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$d$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21648e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21649i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ColorStrategy colorStrategy) {
                super(3);
                this.f21648e = str;
                this.f21649i = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m21298a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28913It);
                view.setMiddleSummary(this.f21648e);
                StartImage.a.m37260a(view, C7989e.f27536v0, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21649i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21298a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$d$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$d;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5966d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21650e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5966d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$d$c */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$d;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5966d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21651e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21652i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, ColorStrategy colorStrategy) {
                super(1);
                this.f21651e = str;
                this.f21652i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5966d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f21651e, it.date) && this.f21652i == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5966d(String date, ColorStrategy colorStrategy) {
            super(new a(date, colorStrategy), null, b.f21650e, new c(date, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(date, "date");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.date = date;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$e;", "LN4/v;", "", "rulesCount", "LX4/a;", "colorStrategy", "<init>", "(ILX4/a;)V", "g", "I", "h", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5967e extends C1384v<C5967e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int rulesCount;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f21655e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21656i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, ColorStrategy colorStrategy) {
                super(3);
                this.f21655e = i10;
                this.f21656i = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m21303a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29137O6);
                view.setMiddleSummary(String.valueOf(this.f21655e));
                StartImage.a.m37260a(view, C7989e.f27324C1, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21656i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21303a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$e;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5967e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21657e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5967e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$e$c */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$e;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5967e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f21658e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21659i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10, ColorStrategy colorStrategy) {
                super(1);
                this.f21658e = i10;
                this.f21659i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5967e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f21658e == it.rulesCount && this.f21659i == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5967e(int i10, ColorStrategy colorStrategy) {
            super(new a(i10, colorStrategy), null, b.f21657e, new c(i10, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.rulesCount = i10;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$f;", "LN4/v;", "", "sourceUrl", "LX4/a;", "colorStrategy", "<init>", "(Ljava/lang/String;LX4/a;)V", "g", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5968f extends C1384v<C5968f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f21661e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21662i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, ColorStrategy colorStrategy) {
                super(3);
                this.f21661e = str;
                this.f21662i = colorStrategy;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m21308c(ConstructITI view, String sourceUrl, View view2) {
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(sourceUrl, "$sourceUrl");
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                Navigation2.m29027F(navigation2, context, sourceUrl, null, false, 12, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m21309b(UniversalViewHolder.a aVar, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29557Y6);
                view.setMiddleSummary(this.f21661e);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setMiddleSummarySingleLine(false);
                view.setMiddleSummaryMaxLines(2);
                view.setMiddleSummaryEllipsize(Ellipsize.End);
                final String str = this.f21661e;
                view.setOnClickListener(new View.OnClickListener() { // from class: h2.o
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        DnsFilterDetailsFragment.C5968f.a.m21308c(view, str, view2);
                    }
                });
                StartImage.a.m37260a(view, C7989e.f27334E1, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21662i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21309b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$f;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5968f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21663e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5968f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$f$c */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$f;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5968f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f21664e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ColorStrategy colorStrategy) {
                super(1);
                this.f21664e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5968f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f21664e == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5968f(String sourceUrl, ColorStrategy colorStrategy) {
            super(new a(sourceUrl, colorStrategy), null, b.f21663e, new c(colorStrategy), false, 18, null);
            Intrinsics3.m34267g(sourceUrl, "sourceUrl");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$g */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$g;", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5969g extends AbstractC1350S<C5969g> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$g$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f21665e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21312a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21312a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$g$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$g;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5969g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21666e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5969g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$g$c */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$g;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5969g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21667e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5969g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5969g() {
            super(C7991g.f28424s3, a.f21665e, null, b.f21666e, c.f21667e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$h */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$h;", "LN4/v;", "Lp1/c;", "tag", "Lq1/a;", "localization", "LX4/a;", "colorStrategy", "<init>", "(Lp1/c;Lq1/a;LX4/a;)V", "g", "Lp1/c;", "h", "Lq1/a;", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5970h extends C1384v<C5970h> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FilterTag tag;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final LocalizationInfo localization;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$h$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ LocalizationInfo f21671e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FilterTag f21672i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f21673j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(LocalizationInfo localizationInfo, FilterTag filterTag, ColorStrategy colorStrategy) {
                super(3);
                this.f21671e = localizationInfo;
                this.f21672i = filterTag;
                this.f21673j = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m21318a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setClickable(false);
                view.m24298s(this.f21671e.getName(), this.f21671e.getDescription());
                StartImage.a.m37260a(view, this.f21672i.m37222e() ? C7989e.f27454e3 : C7989e.f27363K0, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f21673j);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21318a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$h$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$h;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5970h, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21674e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5970h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$h$c */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$h;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/dns/DnsFilterDetailsFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5970h, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterTag f21675e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ LocalizationInfo f21676i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f21677j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FilterTag filterTag, LocalizationInfo localizationInfo, ColorStrategy colorStrategy) {
                super(1);
                this.f21675e = filterTag;
                this.f21676i = localizationInfo;
                this.f21677j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5970h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f21675e, it.tag) && Intrinsics3.m34262b(this.f21676i, it.localization) && this.f21677j == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5970h(FilterTag tag, LocalizationInfo localization, ColorStrategy colorStrategy) {
            super(new a(localization, tag, colorStrategy), null, b.f21674e, new c(tag, localization, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(tag, "tag");
            Intrinsics3.m34267g(localization, "localization");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.tag = tag;
            this.localization = localization;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$i */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/t$b;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5971i extends Lambda implements Function1<OptionalHolder<DnsFilterDetailsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f21679i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5971i(View view) {
            super(1);
            this.f21679i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m21321a(OptionalHolder<DnsFilterDetailsViewModel.Configuration> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            if (configurationHolder.m1363a() == null) {
                FragmentExtensions.m23993b(DnsFilterDetailsFragment.this, false, null, 3, null);
                return;
            }
            DnsFilterDetailsFragment.this.m21272L(this.f21679i, configurationHolder);
            TransitiveWarningHandler transitiveWarningHandler = DnsFilterDetailsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
            RecyclerAssistant recyclerAssistant = DnsFilterDetailsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
            } else {
                DnsFilterDetailsFragment dnsFilterDetailsFragment = DnsFilterDetailsFragment.this;
                dnsFilterDetailsFragment.recyclerAssistant = dnsFilterDetailsFragment.m21271K(this.f21679i, configurationHolder);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
            m21321a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$j */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5972j implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21680a;

        public C5972j(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21680a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21680a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21680a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5973k extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21681e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterDetailsFragment f21682i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21683e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFilterDetailsFragment f21684i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder, DnsFilterDetailsFragment dnsFilterDetailsFragment) {
                super(1);
                this.f21683e = optionalHolder;
                this.f21684i = dnsFilterDetailsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                String str;
                String strM14341c;
                Intrinsics3.m34267g(entities, "$this$entities");
                DnsFilterDetailsViewModel.Configuration configurationM1363a = this.f21683e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                DnsFilterWithMeta dnsFilterWithMeta = configurationM1363a.getDnsFilterWithMeta();
                entities.add(new C5964b(this.f21684i, configurationM1363a));
                Date lastTimeDownloaded = dnsFilterWithMeta.getFilter().getLastTimeDownloaded();
                if (lastTimeDownloaded != null && (strM14341c = DateFormatter.m14341c(DateFormatter.f12866a, lastTimeDownloaded, DnsFilterDetailsFragment.f21613o, this.f21684i.m21269H(), null, 4, null)) != null) {
                    entities.add(new C5966d(strM14341c, configurationM1363a.getColorStrategy()));
                }
                Integer rulesCount = configurationM1363a.getRulesCount();
                if (rulesCount != null) {
                    entities.add(new C5967e(rulesCount.intValue(), configurationM1363a.getColorStrategy()));
                }
                String str2 = (String) StringExtensions3.m39841e(dnsFilterWithMeta.getFilter().getHomepage());
                if (str2 != null) {
                    entities.add(new C5965c(str2, configurationM1363a.getColorStrategy()));
                }
                String subscriptionUrl = dnsFilterWithMeta.getFilter().getSubscriptionUrl();
                if (subscriptionUrl != null && (str = (String) StringExtensions3.m39841e(subscriptionUrl)) != null) {
                    entities.add(new C5968f(str, configurationM1363a.getColorStrategy()));
                }
                Map mapM39828b = MapExtensions.m39828b(configurationM1363a.m6105j());
                if (mapM39828b == null) {
                    return;
                }
                entities.add(new C5969g());
                ArrayList arrayList = new ArrayList(mapM39828b.size());
                for (Map.Entry entry : mapM39828b.entrySet()) {
                    arrayList.add(new C5970h((FilterTag) entry.getKey(), (LocalizationInfo) entry.getValue(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$k$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f21685e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21323a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.getHideBetweenTypes().m8759g(CollectionsJVM.m28616e(Tuples3.m27680a(Reflection.m34216b(C5970h.class), Reflection.m34216b(C5969g.class))));
                divider.m8577d().m8766g(Collections4.m28627p(Reflection.m34216b(C5964b.class), Reflection.m34216b(C5969g.class)));
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5969g.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m21323a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5973k(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder, DnsFilterDetailsFragment dnsFilterDetailsFragment) {
            super(1);
            this.f21681e = optionalHolder;
            this.f21682i = dnsFilterDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21322a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f21681e, this.f21682i));
            linearRecycler.m8718q(b.f21685e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21322a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$l */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5974l extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21687i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5974l(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21687i = optionalHolder;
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
            DnsFilterDetailsFragment dnsFilterDetailsFragment = DnsFilterDetailsFragment.this;
            int[] iArr = {C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5, C7990f.f27975l5, C7990f.f27986m5};
            int i10 = C7990f.f27598D4;
            Bundle bundle = new Bundle();
            DnsFilterDetailsViewModel.Configuration configurationM1363a = this.f21687i.m1363a();
            if (configurationM1363a != null && (selectedProxy = configurationM1363a.getSelectedProxy()) != null && (id = selectedProxy.getId()) != null) {
                bundle.putInt("current_proxy_id", id.intValue());
            }
            Unit unit = Unit.f31232a;
            dnsFilterDetailsFragment.m14047s(iArr, i10, bundle);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$m */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5975m extends Lambda implements InterfaceC10177a<Unit> {
        public C5975m() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14042t(DnsFilterDetailsFragment.this, new int[]{C7990f.f27909f5, C7990f.f27642H4, C7990f.f27898e5}, C7990f.f28008o5, null, 4, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$n */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5976n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f21689e;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$n$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f21690e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f21690e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) ((Snack) new Snack(this.f21690e).m14362r(C7996l.f30486tu)).m14356k(0)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5976n(View view) {
            super(0);
            this.f21689e = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2 navigation2 = Navigation2.f32346a;
            Context context = this.f21689e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            navigation2.m29053u(context, new a(this.f21689e));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$o */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5977o extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21691e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5977o(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21691e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterDetailsViewModel.Configuration configurationM1363a = this.f21691e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getFakeDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$p */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5978p extends Lambda implements InterfaceC10177a<Unit> {
        public C5978p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterDetailsFragment.this.m21277I().m6092q();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$q */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5979q extends Lambda implements InterfaceC10177a<Unit> {
        public C5979q() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DnsFilterDetailsFragment.this, C7990f.f28073u4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$r */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5980r extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21694e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5980r(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21694e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterDetailsViewModel.Configuration configurationM1363a = this.f21694e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getDnsFilteringEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$s */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5981s extends Lambda implements InterfaceC10177a<Unit> {
        public C5981s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterDetailsFragment.this.m21277I().m6093r();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$t */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5982t extends Lambda implements InterfaceC10177a<Unit> {
        public C5982t() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(DnsFilterDetailsFragment.this, C7990f.f28084v4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$u */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5983u extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21697e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5983u(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21697e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterDetailsViewModel.Configuration configurationM1363a = this.f21697e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && !configurationM1363a.getDnsProtectionEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$v */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5984v extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21698e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5984v(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21698e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterDetailsViewModel.Configuration configurationM1363a = this.f21698e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getManualProxyEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$w */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5985w extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<DnsFilterDetailsViewModel.Configuration> f21699e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5985w(OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f21699e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            DnsFilterDetailsViewModel.Configuration configurationM1363a = this.f21699e.m1363a();
            boolean z9 = false;
            if (configurationM1363a != null && configurationM1363a.getPrivateDnsEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$x */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5986x extends Lambda implements InterfaceC10177a<Unit> {
        public C5986x() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            DnsFilterDetailsFragment.this.m21277I().m6083g();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$y */
    /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5987y extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ DnsFilterWithMeta f21701e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ DnsFilterDetailsFragment f21702i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$y$a */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterWithMeta f21703e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(DnsFilterWithMeta dnsFilterWithMeta) {
                super(1);
                this.f21703e = dnsFilterWithMeta;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context context) {
                Intrinsics3.m34267g(context, "$this$null");
                int i10 = C7996l.f28829Gt;
                Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this.f21703e.getFilter().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String()}, 1)), 63);
                return spannedFromHtml == null ? "" : spannedFromHtml;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$y$b */
        /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DnsFilterDetailsFragment f21704e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DnsFilterWithMeta f21705i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$y$b$a */
            /* JADX INFO: compiled from: DnsFilterDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ DnsFilterDetailsFragment f21706e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ DnsFilterWithMeta f21707i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterWithMeta dnsFilterWithMeta) {
                    super(1);
                    this.f21706e = dnsFilterDetailsFragment;
                    this.f21707i = dnsFilterWithMeta;
                }

                /* JADX INFO: renamed from: c */
                public static final void m21328c(DnsFilterDetailsFragment this$0, DnsFilterWithMeta filterWithMeta, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(filterWithMeta, "$filterWithMeta");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m21277I().m6091p(filterWithMeta);
                    dialog.dismiss();
                    this$0.m21270J();
                }

                /* JADX INFO: renamed from: b */
                public final void m21329b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f28786Ft);
                    final DnsFilterDetailsFragment dnsFilterDetailsFragment = this.f21706e;
                    final DnsFilterWithMeta dnsFilterWithMeta = this.f21707i;
                    negative.m1757e(new DialogInterface.b() { // from class: h2.p
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            DnsFilterDetailsFragment.C5987y.b.a.m21328c(dnsFilterDetailsFragment, dnsFilterWithMeta, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m21329b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(DnsFilterDetailsFragment dnsFilterDetailsFragment, DnsFilterWithMeta dnsFilterWithMeta) {
                super(1);
                this.f21704e = dnsFilterDetailsFragment;
                this.f21705i = dnsFilterWithMeta;
            }

            /* JADX INFO: renamed from: a */
            public final void m21326a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new a(this.f21704e, this.f21705i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m21326a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5987y(DnsFilterWithMeta dnsFilterWithMeta, DnsFilterDetailsFragment dnsFilterDetailsFragment) {
            super(1);
            this.f21701e = dnsFilterWithMeta;
            this.f21702i = dnsFilterDetailsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21324a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28871Ht);
            defaultDialog.m1281o().m1317i(new a(this.f21701e));
            defaultDialog.m1296A(new b(this.f21702i, this.f21701e));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21324a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.dns.DnsFilterDetailsFragment$z */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5988z extends Lambda implements InterfaceC10177a<Localization> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21708e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5988z(String str) {
            super(0);
            this.f21708e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [F5.f, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Localization invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Localization.class), this.f21708e);
        }
    }

    public DnsFilterDetailsFragment() {
        C5958A c5958a = new C5958A(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5960C(new C5959B(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(DnsFilterDetailsViewModel.class), new C5961D(lazy5M27661a), new C5962E(null, lazy5M27661a), c5958a);
        DI di = DI.f41138a;
        this.localization = LazyJVM.m27662b(new C5988z(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: H */
    public final Localization m21269H() {
        return (Localization) this.localization.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: J */
    public final void m21270J() {
        FragmentExtensions.m23999h(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: K */
    public final RecyclerAssistant m21271K(View view, OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        RecyclerView recyclerView = (RecyclerView) viewFindViewById;
        Intrinsics3.m34264d(recyclerView);
        ShadowExtensions2.m13023f(recyclerView, new View[0], null, 2, null);
        Intrinsics3.m34266f(viewFindViewById, "also(...)");
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5973k(optionalHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: L */
    public final void m21272L(View view, OptionalHolder<DnsFilterDetailsViewModel.Configuration> optionalHolder) {
        int i10;
        Spanned spannedFromHtml;
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C5975m c5975m = new C5975m();
        C5976n c5976n = new C5976n(view);
        C5974l c5974l = new C5974l(optionalHolder);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int i11 = C7996l.f29123Nt;
        TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle((CharSequence) (i11 == 0 ? null : HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f28955Jt), (InterfaceC10177a) new C5978p(), (InterfaceC10177a) new C5979q(), (InterfaceC10177a) new C5980r(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        int i12 = C7996l.f29165Ot;
        TransitiveWarningBundle transitiveWarningBundle2 = new TransitiveWarningBundle((CharSequence) (i12 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i12, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f28997Kt), (InterfaceC10177a) new C5981s(), (InterfaceC10177a) new C5982t(), (InterfaceC10177a) new C5983u(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context3 = view.getContext();
        Intrinsics3.m34266f(context3, "getContext(...)");
        int i13 = C7996l.f29207Pt;
        TransitiveWarningBundle transitiveWarningBundle3 = new TransitiveWarningBundle((CharSequence) (i13 == 0 ? null : HtmlCompat.fromHtml(context3.getString(i13, Arrays.copyOf(new Object[0], 0)), 63)), view.getContext().getText(C7996l.f29039Lt), (InterfaceC10177a) c5975m, (InterfaceC10177a) c5975m, (InterfaceC10177a) new C5984v(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context4 = view.getContext();
        Intrinsics3.m34266f(context4, "getContext(...)");
        int i14 = C7996l.f29249Qt;
        Object[] objArr = new Object[0];
        if (i14 == 0) {
            spannedFromHtml = null;
            i10 = 63;
        } else {
            String string = context4.getString(i14, Arrays.copyOf(objArr, 0));
            i10 = 63;
            spannedFromHtml = HtmlCompat.fromHtml(string, 63);
        }
        TransitiveWarningBundle transitiveWarningBundle4 = new TransitiveWarningBundle((CharSequence) spannedFromHtml, view.getContext().getText(C7996l.f29081Mt), (InterfaceC10177a) c5976n, (InterfaceC10177a) c5976n, (InterfaceC10177a) new C5985w(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
        Context context5 = view.getContext();
        Intrinsics3.m34266f(context5, "getContext(...)");
        int i15 = C7996l.f29800dv;
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, Collections4.m28627p(transitiveWarningBundle, transitiveWarningBundle2, transitiveWarningBundle3, transitiveWarningBundle4, new TransitiveWarningBundle((CharSequence) (i15 == 0 ? null : HtmlCompat.fromHtml(context5.getString(i15, Arrays.copyOf(new Object[0], 0)), i10)), view.getContext().getText(C7996l.f29672av), (InterfaceC10177a) new C5986x(), (InterfaceC10177a) c5974l, (InterfaceC10177a) new C5977o(optionalHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: I */
    public final DnsFilterDetailsViewModel m21277I() {
        return (DnsFilterDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: M */
    public final void m21278M(DnsFilterWithMeta filterWithMeta, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Remove DNS filter", null, sourceView, new C5987y(filterWithMeta, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28239Q4, container, false);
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
        Bundle arguments = getArguments();
        if (arguments == null) {
            m21270J();
        } else {
            m21277I().m6089m(arguments.getInt("dns_filter_key"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        RealTimeLiveData<OptionalHolder<DnsFilterDetailsViewModel.Configuration>> realTimeLiveDataM6084h = m21277I().m6084h();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM6084h.observe(viewLifecycleOwner, new C5972j(new C5971i(view)));
    }
}
