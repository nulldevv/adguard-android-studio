package com.adguard.android.p298ui.fragment.protection.firewall;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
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
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.firewall.AppRulesFragment;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDIIIIII;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIIIIII;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p008A7.KFunction;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p046E5.Icon;
import p070H.CustomFirewallRuleBundle;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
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
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p337g.AppExtensions;
import p343g5.RealTimeLiveData;
import p348h.AppsProvider;
import p354h5.Animation;
import p362i2.FirewallIconsState;
import p367i7.Comparisons;
import p442p5.EndImage;
import p442p5.FifthBottomImage;
import p442p5.FirstBottomImage;
import p442p5.FourthBottomImage;
import p442p5.MiddleImage;
import p442p5.MiddleTextBlock;
import p442p5.SecondBottomImage;
import p442p5.StartImage;
import p442p5.ThirdBottomImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p554I2.FirewallAppRulesViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1381s;
import p557N4.C1382t;
import p557N4.C1384v;
import p557N4.C1385w;
import p557N4.C1386x;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers5;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppRulesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000ð\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u00012\u00020\u0002:\ntuvwxyz{|}B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u000f\u0010\u0004J\u001d\u0010\u0011\u001a\u00020\u00102\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u001f\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010 \u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u0017\u0010$\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b&\u0010%J\u0017\u0010'\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b'\u0010%J\u0017\u0010(\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b(\u0010%J\u0017\u0010)\u001a\u00020\u001e2\u0006\u0010#\u001a\u00020\"H\u0003¢\u0006\u0004\b)\u0010%JK\u00102\u001a\u000601R\u00020\u0000*\b\u0012\u0004\u0012\u00020+0*2\u0006\u0010-\u001a\u00020,2\u001c\b\u0002\u00100\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*\u0012\u0004\u0012\u00020/\u0018\u00010.2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b2\u00103J=\u00106\u001a\u000605R\u00020\u0000*\u0002042\u001c\b\u0002\u00100\u001a\u0016\u0012\n\u0012\b\u0012\u0004\u0012\u00020+0*\u0012\u0004\u0012\u00020/\u0018\u00010.2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b6\u00107JI\u0010B\u001a\u00020\u0007\" \b\u0000\u0010&*\u00020\u0015*\u000208*\u000209*\u00020:*\u00020;*\u00020<*\u00020=2\u0006\u0010>\u001a\u00028\u00002\u0006\u0010?\u001a\u00020/2\u0006\u0010A\u001a\u00020@H\u0002¢\u0006\u0004\bB\u0010CJ\u001f\u0010E\u001a\u00020\u00072\u0006\u0010D\u001a\u00020/2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010G\u001a\u00020\u00072\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\bG\u0010HJ-\u0010O\u001a\u0004\u0018\u00010\u00152\u0006\u0010J\u001a\u00020I2\b\u0010L\u001a\u0004\u0018\u00010K2\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bO\u0010PJ!\u0010Q\u001a\u00020\u00072\u0006\u0010>\u001a\u00020\u00152\b\u0010N\u001a\u0004\u0018\u00010MH\u0016¢\u0006\u0004\bQ\u0010RJ\u000f\u0010T\u001a\u00020SH\u0016¢\u0006\u0004\bT\u0010UJ\u000f\u0010V\u001a\u00020\u0007H\u0016¢\u0006\u0004\bV\u0010\u0004J\u000f\u0010W\u001a\u00020\u0007H\u0016¢\u0006\u0004\bW\u0010\u0004J\u000f\u0010X\u001a\u00020\u0007H\u0016¢\u0006\u0004\bX\u0010\u0004R'\u0010_\u001a\u000e\u0012\u0004\u0012\u00020/\u0012\u0004\u0012\u00020Z0Y8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\b]\u0010^R\u001b\u0010d\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010\\\u001a\u0004\bb\u0010cR\u0018\u0010h\u001a\u0004\u0018\u00010e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bf\u0010gR\u0018\u0010k\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bi\u0010jR\u0016\u0010o\u001a\u00020l8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bm\u0010nR\u0016\u0010s\u001a\u00020p8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bq\u0010r¨\u0006~"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "LP1/j;", "LB2/a;", "<init>", "()V", "Landroid/widget/ImageView;", "option", "Le7/E;", "e0", "(Landroid/widget/ImageView;)V", "LC5/a;", "LI2/B$f;", "configurationHolder", "h0", "(LC5/a;)V", "j0", "LN4/Q;", "g0", "(LC5/a;)LN4/Q;", "LX4/a;", "colorStrategy", "Landroid/view/View;", "sourceView", "i0", "(LX4/a;Landroid/view/View;)V", "screenColorStrategy", "", "trafficFilteringAllowed", "a0", "(LX4/a;Z)LX4/a;", "", "uid", "c0", "(I)V", "Li2/j;", "iconState", "W", "(Li2/j;)I", "T", "X", "U", "V", "", "Lh/d$d;", "Ly4/b;", "dialog", "Lkotlin/Function1;", "", "getCustomLabel", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;", "o0", "(Ljava/util/List;Ly4/b;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;", "LI2/B$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;", "m0", "(LI2/B$c;Lkotlin/jvm/functions/Function1;LX4/a;)Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;", "Lp5/g;", "Lp5/k;", "Lp5/n;", "Lp5/h;", "Lp5/f;", "Lp5/j;", "view", "label", "LI2/B$g;", "firewallAppSettings", "d0", "(Landroid/view/View;Ljava/lang/String;LI2/B$g;)V", "privacyUrl", "k0", "(Ljava/lang/String;Landroid/view/View;)V", "l0", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "Y", "()Lz/e;", "onResume", "onPause", "onDestroyView", "Lx5/n;", "LE5/b;", "m", "Le7/g;", "Z", "()Lx5/n;", "iconCache", "LI2/B;", "n", "b0", "()LI2/B;", "vm", "LA2/b;", "o", "LA2/b;", "transitiveWarningHandler", "p", "LN4/Q;", "assistant", "Landroidx/recyclerview/widget/RecyclerView;", "q", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "r", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppRulesFragment extends BackButtonTelemetryTrackingFragment implements RelatedToUsageAccess {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$A */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6086A extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22070e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6086A(Lazy5 lazy5) {
            super(0);
            this.f22070e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22070e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$B */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6087B extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22071e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22072i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6087B(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22071e = interfaceC10177a;
            this.f22072i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22071e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22072i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0092\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001b\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;", "LN4/w;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "", "uid", "", "label", "packageName", "LI2/B$g;", "firewallAppSettings", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;Ljava/lang/String;LI2/B$g;LX4/a;)V", "g", "I", "l", "()I", "h", "Ljava/lang/String;", "k", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "getPackageName", "j", "LI2/B$g;", "()LI2/B$g;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public class C6088a extends C1385w<C6088a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String label;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AppRulesFragment f22078l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIIIIII;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIIIIII, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppRulesFragment f22079e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22080i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ FirewallAppRulesViewModel.FirewallAppSettings f22081j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f22082k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f22083l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f22084m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppRulesFragment appRulesFragment, String str, FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings, String str2, ColorStrategy colorStrategy, int i10) {
                super(3);
                this.f22079e = appRulesFragment;
                this.f22080i = str;
                this.f22081j = firewallAppSettings;
                this.f22082k = str2;
                this.f22083l = colorStrategy;
                this.f22084m = i10;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21621c(AppRulesFragment this$0, int i10, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                this$0.m21609c0(i10);
            }

            /* JADX INFO: renamed from: b */
            public final void m21622b(UniversalViewHolder.a aVar, ConstructITIIIIII view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f22079e.m21610d0(view, this.f22080i, this.f22081j);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22079e.m21593Z(), this.f22082k, this.f22083l), false, 2, null);
                final AppRulesFragment appRulesFragment = this.f22079e;
                final int i10 = this.f22084m;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppRulesFragment.C6088a.a.m21621c(appRulesFragment, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIIIIII constructITIIIIII, RecyclerAdapter.b bVar) {
                m21622b(aVar, constructITIIIIII, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6088a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22085e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f22085e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6088a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22085e == it.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$a$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6088a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallAppRulesViewModel.FirewallAppSettings f22086e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22087i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings, ColorStrategy colorStrategy) {
                super(1);
                this.f22086e = firewallAppSettings;
                this.f22087i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6088a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22086e, it.getFirewallAppSettings()) && this.f22087i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6088a(AppRulesFragment appRulesFragment, int i10, String label, String packageName, FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings, ColorStrategy colorStrategy) {
            super(new a(appRulesFragment, label, firewallAppSettings, packageName, colorStrategy, i10), null, new b(i10), new c(firewallAppSettings, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(label, "label");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(firewallAppSettings, "firewallAppSettings");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22078l = appRulesFragment;
            this.uid = i10;
            this.label = label;
            this.packageName = packageName;
            this.firewallAppSettings = firewallAppSettings;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final FirewallAppRulesViewModel.FirewallAppSettings getFirewallAppSettings() {
            return this.firewallAppSettings;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$c */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;", "LN4/A;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;LX4/a;)V", "g", "LX4/a;", "getColorStrategy", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6090c extends C1333A<C6090c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AppRulesFragment f22116h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$c$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppRulesFragment f22117e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22118i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppRulesFragment appRulesFragment, ColorStrategy colorStrategy) {
                super(3);
                this.f22117e = appRulesFragment;
                this.f22118i = colorStrategy;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21639c(AppRulesFragment this$0, ColorStrategy colorStrategy, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(colorStrategy, "$colorStrategy");
                Intrinsics3.m34264d(view);
                this$0.m21613i0(colorStrategy, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m21640b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29097N8);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                final AppRulesFragment appRulesFragment = this.f22117e;
                final ColorStrategy colorStrategy = this.f22118i;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppRulesFragment.C6090c.a.m21639c(appRulesFragment, colorStrategy, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21640b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$c$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6090c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22119e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6090c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$c$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6090c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22120e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6090c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6090c(AppRulesFragment appRulesFragment, ColorStrategy colorStrategy) {
            super(C7991g.f28465y2, new a(appRulesFragment, colorStrategy), null, b.f22119e, c.f22120e, false, 36, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22116h = appRulesFragment;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u000f\u001a\u0004\b\u0013\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016¨\u0006\u0017"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "", "uid", "", "label", "packageName", "Ly4/b;", "dialog", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;Ljava/lang/String;Ly4/b;LX4/a;)V", "g", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "h", "k", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6091d extends C1384v<C6091d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String label;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AppRulesFragment f22124j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppRulesFragment f22125e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22126i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22127j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f22128k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f22129l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Dialog f22130m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppRulesFragment appRulesFragment, String str, ColorStrategy colorStrategy, String str2, int i10, Dialog dialog) {
                super(3);
                this.f22125e = appRulesFragment;
                this.f22126i = str;
                this.f22127j = colorStrategy;
                this.f22128k = str2;
                this.f22129l = i10;
                this.f22130m = dialog;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21647c(AppRulesFragment this$0, int i10, Dialog dialog, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(dialog, "$dialog");
                this$0.m21609c0(i10);
                dialog.dismiss();
            }

            /* JADX INFO: renamed from: b */
            public final void m21648b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22125e.m21593Z(), this.f22126i, this.f22127j), false, 2, null);
                view.setMiddleTitle(this.f22128k);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final AppRulesFragment appRulesFragment = this.f22125e;
                final int i10 = this.f22129l;
                final Dialog dialog = this.f22130m;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.e
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppRulesFragment.C6091d.a.m21647c(appRulesFragment, i10, dialog, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21648b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6091d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22131e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f22131e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6091d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getPackageName(), this.f22131e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$d$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6091d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22132e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22133i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22134j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, String str2, ColorStrategy colorStrategy) {
                super(1);
                this.f22132e = str;
                this.f22133i = str2;
                this.f22134j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6091d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22132e, it.getLabel()) && Intrinsics3.m34262b(this.f22133i, it.getPackageName()) && this.f22134j == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6091d(AppRulesFragment appRulesFragment, int i10, String label, String packageName, Dialog dialog, ColorStrategy colorStrategy) {
            super(new a(appRulesFragment, packageName, colorStrategy, label, i10, dialog), null, new b(packageName), new c(label, packageName, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(label, "label");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(dialog, "dialog");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22124j = appRulesFragment;
            this.label = label;
            this.packageName = packageName;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\u0010\f\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\u00020\n\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010\f\u001a\f\u0012\b\u0012\u00060\u000bR\u00020\u00020\n8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b\u001b\u0010 ¨\u0006!"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;", "LN4/s;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "", "uid", "", "label", "LC5/a;", "", "openedHolder", "", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;", "inGroupApps", "Ly4/b;", "dialog", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;LC5/a;Ljava/util/List;Ly4/b;LX4/a;)V", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "h", "LC5/a;", "l", "()LC5/a;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/List;", "j", "()Ljava/util/List;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6092e extends C1381s<C6092e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String label;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final List<C6093f> inGroupApps;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AppRulesFragment f22139k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIDI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<C6093f> f22140e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f22141i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22142j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AppRulesFragment f22143k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f22144l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ int f22145m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Dialog f22146n;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11417a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppRulesFragment f22147e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f22148i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Dialog f22149j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11417a(AppRulesFragment appRulesFragment, int i10, Dialog dialog) {
                    super(0);
                    this.f22147e = appRulesFragment;
                    this.f22148i = i10;
                    this.f22149j = dialog;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f22147e.m21609c0(this.f22148i);
                    this.f22149j.dismiss();
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$a$b */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "opened", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITIDI f22150e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ConstructITIDI constructITIDI) {
                    super(1);
                    this.f22150e = constructITIDI;
                }

                /* JADX INFO: renamed from: a */
                public final void m21658a(boolean z9) {
                    MiddleImage.a.m37258a(this.f22150e, z9 ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21658a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<C6093f> list, Holder<Boolean> holder, String str, AppRulesFragment appRulesFragment, ColorStrategy colorStrategy, int i10, Dialog dialog) {
                super(3);
                this.f22140e = list;
                this.f22141i = holder;
                this.f22142j = str;
                this.f22143k = appRulesFragment;
                this.f22144l = colorStrategy;
                this.f22145m = i10;
                this.f22146n = dialog;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21656c(Holder openedHolder, Function1 setMiddleIcon, ConstructITIDI view, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, List inGroupApps, View view2) {
                Intrinsics3.m34267g(openedHolder, "$openedHolder");
                Intrinsics3.m34267g(setMiddleIcon, "$setMiddleIcon");
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                Intrinsics3.m34267g(inGroupApps, "$inGroupApps");
                boolean zBooleanValue = ((Boolean) openedHolder.m1361a()).booleanValue();
                openedHolder.m1362b(Boolean.valueOf(!((Boolean) openedHolder.m1361a()).booleanValue()));
                setMiddleIcon.invoke(openedHolder.m1361a());
                if (zBooleanValue) {
                    MiddleImage.a.m37258a(view, C7989e.f27466h0, false, 2, null);
                    assistant.m8640m(this_null, inGroupApps.size());
                } else {
                    MiddleImage.a.m37258a(view, C7989e.f27481k0, false, 2, null);
                    assistant.m8631d(this_null, inGroupApps);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m21657b(final UniversalViewHolder.a aVar, final ConstructITIDI view, final RecyclerAdapter.b assistant) {
                String packageName;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                final b bVar = new b(view);
                C6093f c6093f = (C6093f) _Collections.m28216n0(this.f22140e);
                if (c6093f == null || (packageName = c6093f.getPackageName()) == null) {
                    StartImage.a.m37260a(view, C7989e.f27451e0, false, 2, null);
                } else {
                    StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22143k.m21593Z(), packageName, this.f22144l), false, 2, null);
                }
                bVar.invoke(this.f22141i.m1361a());
                view.setMiddleTitle(this.f22142j);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setEndIconClickListener(new C11417a(this.f22143k, this.f22145m, this.f22146n));
                final Holder<Boolean> holder = this.f22141i;
                final List<C6093f> list = this.f22140e;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppRulesFragment.C6092e.a.m21656c(holder, bVar, view, assistant, aVar, list, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIDI constructITIDI, RecyclerAdapter.b bVar) {
                m21657b(aVar, constructITIDI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6092e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22151e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f22151e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6092e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getLabel(), this.f22151e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$e$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6092e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f22152e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22153i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f22152e = holder;
                this.f22153i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6092e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22152e.m1361a().booleanValue() == it.m21654l().m1361a().booleanValue() && this.f22153i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6092e(AppRulesFragment appRulesFragment, int i10, String label, Holder<Boolean> openedHolder, List<C6093f> inGroupApps, Dialog dialog, ColorStrategy colorStrategy) {
            super(new a(inGroupApps, openedHolder, label, appRulesFragment, colorStrategy, i10, dialog), null, new b(label), new c(openedHolder, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(label, "label");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(inGroupApps, "inGroupApps");
            Intrinsics3.m34267g(dialog, "dialog");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22139k = appRulesFragment;
            this.label = label;
            this.openedHolder = openedHolder;
            this.inGroupApps = inGroupApps;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j */
        public final List<C6093f> m21652j() {
            return this.inGroupApps;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: l */
        public final Holder<Boolean> m21654l() {
            return this.openedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u001c\u001a\u0004\b\u0015\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "LC5/b;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$e;", "appGroupHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;LX4/a;)V", "g", "Ljava/lang/String;", "j", "()Ljava/lang/String;", "h", "k", IntegerTokenConverter.CONVERTER_KEY, "I", "getUid", "()I", "LC5/b;", "getAppGroupHolder", "()LC5/b;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6093f extends C1384v<C6093f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OptionalHolder<C6092e> appGroupHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AppRulesFragment f22159l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22160e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppRulesFragment f22161i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22162j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f22163k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, AppRulesFragment appRulesFragment, String str2, ColorStrategy colorStrategy) {
                super(3);
                this.f22160e = str;
                this.f22161i = appRulesFragment;
                this.f22162j = str2;
                this.f22163k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m21664a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f22160e);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22161i.m21593Z(), this.f22162j, this.f22163k), false, 2, null);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21664a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "a", "()Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C6093f> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppRulesFragment f22164e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22165i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22166j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f22167k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<C6092e> f22168l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f22169m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppRulesFragment appRulesFragment, String str, String str2, int i10, OptionalHolder<C6092e> optionalHolder, ColorStrategy colorStrategy) {
                super(0);
                this.f22164e = appRulesFragment;
                this.f22165i = str;
                this.f22166j = str2;
                this.f22167k = i10;
                this.f22168l = optionalHolder;
                this.f22169m = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6093f invoke() {
                return new C6093f(this.f22164e, this.f22165i, this.f22166j, this.f22167k, new OptionalHolder(this.f22168l.m1363a()), this.f22169m);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$f$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6093f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22170e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22171i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, ColorStrategy colorStrategy) {
                super(1);
                this.f22170e = str;
                this.f22171i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6093f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22170e, it.getPackageName()) && this.f22171i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6093f(AppRulesFragment appRulesFragment, String name, String packageName, int i10, OptionalHolder<C6092e> appGroupHolder, ColorStrategy colorStrategy) {
            super(new a(name, appRulesFragment, packageName, colorStrategy), new b(appRulesFragment, name, packageName, i10, appGroupHolder, colorStrategy), new c(packageName, colorStrategy), null, false, 24, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22159l = appRulesFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.appGroupHolder = appGroupHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0015\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "LC5/b;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;", "appGroupHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;LX4/a;)V", "g", "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "h", "j", IntegerTokenConverter.CONVERTER_KEY, "I", "getUid", "()I", "LC5/b;", "getAppGroupHolder", "()LC5/b;", "k", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6094g extends C1384v<C6094g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OptionalHolder<C6089b> appGroupHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AppRulesFragment f22177l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22178e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppRulesFragment f22179i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22180j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f22181k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, AppRulesFragment appRulesFragment, String str2, ColorStrategy colorStrategy) {
                super(3);
                this.f22178e = str;
                this.f22179i = appRulesFragment;
                this.f22180j = str2;
                this.f22181k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m21669a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f22178e);
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22179i.m21593Z(), this.f22180j, this.f22181k), false, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21669a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "a", "()Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C6094g> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppRulesFragment f22182e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22183i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22184j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f22185k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<C6089b> f22186l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f22187m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppRulesFragment appRulesFragment, String str, String str2, int i10, OptionalHolder<C6089b> optionalHolder, ColorStrategy colorStrategy) {
                super(0);
                this.f22182e = appRulesFragment;
                this.f22183i = str;
                this.f22184j = str2;
                this.f22185k = i10;
                this.f22186l = optionalHolder;
                this.f22187m = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6094g invoke() {
                return new C6094g(this.f22182e, this.f22183i, this.f22184j, this.f22185k, new OptionalHolder(this.f22186l.m1363a()), this.f22187m);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6094g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22188e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f22188e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6094g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22188e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$g$d */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C6094g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ColorStrategy f22189e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ColorStrategy colorStrategy) {
                super(1);
                this.f22189e = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6094g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22189e == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6094g(AppRulesFragment appRulesFragment, String name, String packageName, int i10, OptionalHolder<C6089b> appGroupHolder, ColorStrategy colorStrategy) {
            super(new a(name, appRulesFragment, packageName, colorStrategy), new b(appRulesFragment, name, packageName, i10, appGroupHolder, colorStrategy), new c(packageName), new d(colorStrategy), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22177l = appRulesFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.appGroupHolder = appGroupHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$h */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$h;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6095h extends AbstractC1350S<C6095h> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$h$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22191e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21673a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21673a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C6095h() {
            super(C7991g.f28383m4, a.f22191e, null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$i */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6096i extends AbstractC1350S<C6096i> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$i$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22193e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21674a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21674a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$i$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6096i, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22194e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6096i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$i$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$i;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6096i, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22195e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6096i it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6096i() {
            super(C7991g.f28472z2, a.f22193e, null, b.f22194e, c.f22195e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "", "checked", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ZLX4/a;)V", "g", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "h", "LX4/a;", "j", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6097j extends C1386x<C6097j> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final boolean checked;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppRulesFragment f22198i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22199e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22200i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppRulesFragment f22201j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11418a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppRulesFragment f22202e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11418a(AppRulesFragment appRulesFragment) {
                    super(1);
                    this.f22202e = appRulesFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21680a(boolean z9) {
                    this.f22202e.m21608b0().m4678z(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21680a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9, ColorStrategy colorStrategy, AppRulesFragment appRulesFragment) {
                super(3);
                this.f22199e = z9;
                this.f22200i = colorStrategy;
                this.f22201j = appRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21679a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f29433V8);
                view.m24350w(this.f22199e, new C11418a(this.f22201j));
                StartImage.a.m37260a(view, C7989e.f27441c0, false, 2, null);
                view.setStartIconTintByColorStrategy(this.f22200i);
                ViewColorStrategyExtensions.m13527h(view, this.f22200i);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m21679a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6097j, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22203e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6097j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$j$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6097j, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22204e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22205i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f22204e = z9;
                this.f22205i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6097j it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22204e == it.getChecked() && this.f22205i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6097j(AppRulesFragment appRulesFragment, boolean z9, ColorStrategy colorStrategy) {
            super(new a(z9, colorStrategy, appRulesFragment), null, b.f22203e, new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22198i = appRulesFragment;
            this.checked = z9;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$k */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6098k {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22206a;

        static {
            int[] iArr = new int[FirewallIconsState.values().length];
            try {
                iArr[FirewallIconsState.On.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FirewallIconsState.Off.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FirewallIconsState.OnNeutral.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FirewallIconsState.OffNeutral.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f22206a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$l */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/a;", "LI2/B$f;", "configuration", "Le7/E;", "a", "(LC5/a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6099l extends Lambda implements Function1<Holder<FirewallAppRulesViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f22208i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ CollapsingView f22209j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6099l(ImageView imageView, CollapsingView collapsingView) {
            super(1);
            this.f22208i = imageView;
            this.f22209j = collapsingView;
        }

        /* JADX INFO: renamed from: a */
        public final void m21683a(Holder<FirewallAppRulesViewModel.Configuration> configuration) {
            AnimationView animationView;
            Intrinsics3.m34267g(configuration, "configuration");
            AppRulesFragment.this.m21612h0(configuration);
            ImageView imageView = this.f22208i;
            if (imageView != null) {
                imageView.setImageResource(C7989e.f27446d0);
                ViewColorStrategyExtensions.m13526g(imageView, configuration.m1361a().getColorStrategy());
            }
            RecyclerAssistant recyclerAssistant = AppRulesFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            AppRulesFragment appRulesFragment = AppRulesFragment.this;
            appRulesFragment.assistant = appRulesFragment.m21611g0(configuration);
            Animation animation = Animation.f32811a;
            AnimationView animationView2 = AppRulesFragment.this.preloader;
            RecyclerView recyclerView = null;
            if (animationView2 == null) {
                Intrinsics3.m34284x("preloader");
                animationView = null;
            } else {
                animationView = animationView2;
            }
            RecyclerView recyclerView2 = AppRulesFragment.this.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recyclerView");
            } else {
                recyclerView = recyclerView2;
            }
            Animation.m29564q(animation, animationView, new View[]{recyclerView, this.f22209j}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Holder<FirewallAppRulesViewModel.Configuration> holder) {
            m21683a(holder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$m */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6100m implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22210a;

        public C6100m(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22210a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22210a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22210a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6101n extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f22212i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f22213e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f22214i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppRulesFragment f22215j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11419a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f22216e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f22217i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AppRulesFragment f22218j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11420a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AppRulesFragment f22219e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppRulesFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11421a extends Lambda implements Function1<Buttons3, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ AppRulesFragment f22220e;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$n$a$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AppRulesFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11422a extends Lambda implements Function1<Buttons2, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ AppRulesFragment f22221e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11422a(AppRulesFragment appRulesFragment) {
                                super(1);
                                this.f22221e = appRulesFragment;
                            }

                            /* JADX INFO: renamed from: c */
                            public static final void m21689c(AppRulesFragment this$0, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                                Intrinsics3.m34267g(this$0, "this$0");
                                Intrinsics3.m34267g(dialog, "dialog");
                                Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                                if (!this$0.m21608b0().m4675w()) {
                                    this$0.m21596j0();
                                }
                                dialog.dismiss();
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m21690b(Buttons2 negative) {
                                Intrinsics3.m34267g(negative, "$this$negative");
                                negative.getText().m29804h(C7996l.f29223Q8);
                                final AppRulesFragment appRulesFragment = this.f22221e;
                                negative.m1757e(new DialogInterface.b() { // from class: i2.g
                                    @Override // p539y4.DialogInterface.b
                                    /* JADX INFO: renamed from: a */
                                    public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                        AppRulesFragment.C6101n.a.C11419a.C11420a.C11421a.C11422a.m21689c(appRulesFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                                    }
                                });
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                                m21690b(buttons2);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11421a(AppRulesFragment appRulesFragment) {
                            super(1);
                            this.f22220e = appRulesFragment;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m21687a(Buttons3 buttons) {
                            Intrinsics3.m34267g(buttons, "$this$buttons");
                            buttons.m1769m(new C11422a(this.f22220e));
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                            m21687a(buttons3);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11420a(AppRulesFragment appRulesFragment) {
                        super(1);
                        this.f22219e = appRulesFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21686a(DefaultDialogPackager defaultDialog) {
                        Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                        defaultDialog.getTitle().m29804h(C7996l.f29307S8);
                        defaultDialog.m1281o().m1315g(C7996l.f29265R8);
                        defaultDialog.m1296A(new C11421a(this.f22219e));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                        m21686a(defaultDialogPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11419a(FragmentActivity fragmentActivity, ImageView imageView, AppRulesFragment appRulesFragment) {
                    super(0);
                    this.f22216e = fragmentActivity;
                    this.f22217i = imageView;
                    this.f22218j = appRulesFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DefaultDialogPackager2.m1302b(this.f22216e, "Remove Firewall UserRules dialog", null, this.f22217i, new C11420a(this.f22218j), 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageView imageView, FragmentActivity fragmentActivity, AppRulesFragment appRulesFragment) {
                super(1);
                this.f22213e = imageView;
                this.f22214i = fragmentActivity;
                this.f22215j = appRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21685a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f22213e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new C11419a(this.f22214i, this.f22213e, this.f22215j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m21685a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6101n(ImageView imageView) {
            super(1);
            this.f22212i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m21684a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            FragmentActivity activity = AppRulesFragment.this.getActivity();
            if (activity == null) {
                return;
            }
            popup.m7708c(C7990f.f27867b8, new a(this.f22212i, activity, AppRulesFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m21684a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6102o extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Holder<FirewallAppRulesViewModel.Configuration> f22223i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppRulesFragment f22224e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<FirewallAppRulesViewModel.Configuration> f22225i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11423a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C6089b) t10).getLabel(), ((C6089b) t11).getLabel());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$a$b */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C6088a) t10).getLabel(), ((C6088a) t11).getLabel());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppRulesFragment appRulesFragment, Holder<FirewallAppRulesViewModel.Configuration> holder) {
                super(1);
                this.f22224e = appRulesFragment;
                this.f22225i = holder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                TransitiveWarningHandler transitiveWarningHandler = this.f22224e.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                FirewallAppRulesViewModel.Configuration configurationM1361a = this.f22225i.m1361a();
                entities.add(new C6097j(this.f22224e, configurationM1361a.getCustomFirewallRulesEnabled(), configurationM1361a.getColorStrategy()));
                entities.add(this.f22224e.new C6096i());
                entities.add(new C6090c(this.f22224e, configurationM1361a.getColorStrategy()));
                List<FirewallAppRulesViewModel.AppGroupToShow> listM4690c = configurationM1361a.m4690c();
                AppRulesFragment appRulesFragment = this.f22224e;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM4690c, 10));
                for (FirewallAppRulesViewModel.AppGroupToShow appGroupToShow : listM4690c) {
                    arrayList.add(AppRulesFragment.m21599n0(appRulesFragment, appGroupToShow, null, appRulesFragment.m21607a0(configurationM1361a.getColorStrategy(), appGroupToShow.getFirewallAppSettings().getTrafficFilteringAllowed()), 1, null));
                }
                for (C6089b c6089b : _Collections.m28185S0(arrayList, new C11423a())) {
                    entities.add(c6089b);
                    if (c6089b.getOpened()) {
                        entities.addAll(c6089b.m21628l());
                    }
                }
                List<FirewallAppRulesViewModel.AppToShow> listM4691d = configurationM1361a.m4691d();
                AppRulesFragment appRulesFragment2 = this.f22224e;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM4691d, 10));
                for (FirewallAppRulesViewModel.AppToShow appToShow : listM4691d) {
                    arrayList2.add(new C6088a(appRulesFragment2, appToShow.getApp().getUid(), appToShow.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow.getApp().getPackageName(), appToShow.getFirewallAppSettings(), appRulesFragment2.m21607a0(configurationM1361a.getColorStrategy(), appToShow.getFirewallAppSettings().getTrafficFilteringAllowed())));
                }
                entities.addAll(_Collections.m28185S0(arrayList2, new b()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f22226e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21692a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6097j.class)));
                divider.m8576c().m8766g(Collections4.m28627p(Reflection.m34216b(C6097j.class), Reflection.m34216b(C6090c.class)));
                divider.getHideBetweenTypes().m8759g(CollectionsJVM.m28616e(Tuples3.m27680a(Reflection.m34216b(C6094g.class), Reflection.m34216b(C6094g.class))));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m21692a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppRulesFragment f22227e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c$a */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppRulesFragment f22228e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11424a extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<CustomFirewallRuleBundle> f22229e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ AppRulesFragment f22230i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11424a(Ref4<CustomFirewallRuleBundle> ref4, AppRulesFragment appRulesFragment) {
                        super(1);
                        this.f22229e = ref4;
                        this.f22230i = appRulesFragment;
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m21695a(AbstractC1350S<?> action) {
                        T tM4676x;
                        Intrinsics3.m34267g(action, "$this$action");
                        Ref4<CustomFirewallRuleBundle> ref4 = this.f22229e;
                        if (action instanceof C6088a) {
                            tM4676x = this.f22230i.m21608b0().m4676x(((C6088a) action).getUid());
                        } else {
                            if (!(action instanceof C6089b)) {
                                return;
                            }
                            C6089b c6089b = (C6089b) action;
                            CustomFirewallRuleBundle customFirewallRuleBundleM4676x = this.f22230i.m21608b0().m4676x(c6089b.getUid());
                            c6089b.m21625i();
                            tM4676x = customFirewallRuleBundleM4676x;
                        }
                        ref4.f36707e = tM4676x;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21695a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c$a$b */
                /* JADX INFO: compiled from: AppRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Ref4<CustomFirewallRuleBundle> f22231e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ AppRulesFragment f22232i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(Ref4<CustomFirewallRuleBundle> ref4, AppRulesFragment appRulesFragment) {
                        super(1);
                        this.f22231e = ref4;
                        this.f22232i = appRulesFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21696a(AbstractC1350S<?> undo) {
                        Intrinsics3.m34267g(undo, "$this$undo");
                        CustomFirewallRuleBundle customFirewallRuleBundle = this.f22231e.f36707e;
                        if (customFirewallRuleBundle == null) {
                            return;
                        }
                        if (undo instanceof C6088a) {
                            this.f22232i.m21608b0().m4663i(((C6088a) undo).getUid(), customFirewallRuleBundle);
                        } else if (undo instanceof C6089b) {
                            this.f22232i.m21608b0().m4663i(((C6089b) undo).getUid(), customFirewallRuleBundle);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21696a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$o$c$a$c, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11425c extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11425c f22233e = new C11425c();

                    public C11425c() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf((swipeIf instanceof C6088a) || (swipeIf instanceof C6089b));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppRulesFragment appRulesFragment) {
                    super(1);
                    this.f22228e = appRulesFragment;
                }

                /* JADX INFO: renamed from: a */
                public final void m21694a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    remove.getSnackMessageText().m29804h(C7996l.f29391U8);
                    Ref4 ref4 = new Ref4();
                    remove.m8743a(new C11424a(ref4, this.f22228e));
                    remove.m8752j(new b(ref4, this.f22228e));
                    remove.m8751i(C11425c.f22233e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m21694a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AppRulesFragment appRulesFragment) {
                super(1);
                this.f22227e = appRulesFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21693a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                onSwipe.m8758c(SwipeHandlers2.Both, new a(this.f22227e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m21693a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6102o(Holder<FirewallAppRulesViewModel.Configuration> holder) {
            super(1);
            this.f22223i = holder;
        }

        /* JADX INFO: renamed from: a */
        public final void m21691a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(AppRulesFragment.this, this.f22223i));
            linearRecycler.m8718q(b.f22226e);
            linearRecycler.m8723v(new c(AppRulesFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21691a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$p */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6103p extends FunctionReferenceImpl implements InterfaceC10177a<FirewallAppRulesViewModel.Configuration> {
        public C6103p(Object obj) {
            super(0, obj, Holder.class, "get", "get()Ljava/lang/Object;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FirewallAppRulesViewModel.Configuration invoke() {
            return (FirewallAppRulesViewModel.Configuration) ((Holder) this.receiver).m1361a();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$q */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6104q extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<FirewallAppRulesViewModel.Configuration> f22234e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppRulesFragment f22235i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6104q(KFunction<FirewallAppRulesViewModel.Configuration> kFunction, AppRulesFragment appRulesFragment) {
            super(1);
            this.f22234e = kFunction;
            this.f22235i = appRulesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21699a(View it) {
            Intrinsics3.m34267g(it, "it");
            FirewallAppRulesViewModel.Configuration configuration = (FirewallAppRulesViewModel.Configuration) ((InterfaceC10177a) this.f22234e).invoke();
            if (!configuration.getUsageAccessGiven()) {
                this.f22235i.m21597k0(configuration.getPrivacyUrl(), it);
            } else {
                if (configuration.getFirewallProtectionEnabled()) {
                    return;
                }
                this.f22235i.m21608b0().m4662A();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21699a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$r */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6105r extends Lambda implements Function1<View, Unit> {
        public C6105r() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21700a(View it) {
            Intrinsics3.m34267g(it, "it");
            AppRulesFragment.this.m14045o(C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), AppRulesFragment.this.mo9433c()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21700a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$s */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6106s extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<FirewallAppRulesViewModel.Configuration> f22237e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6106s(KFunction<FirewallAppRulesViewModel.Configuration> kFunction) {
            super(0);
            this.f22237e = kFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            FirewallAppRulesViewModel.Configuration configuration = (FirewallAppRulesViewModel.Configuration) ((InterfaceC10177a) this.f22237e).invoke();
            return Boolean.valueOf((configuration.getUsageAccessGiven() && configuration.getFirewallProtectionEnabled()) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6107t extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<AppsProvider.d> f22238e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppRulesFragment f22239i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ColorStrategy f22240j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Map<Integer, Boolean> f22241k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<AppsProvider.d> f22242e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppRulesFragment f22243i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22244j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Map<Integer, Boolean> f22245k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11426a extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f22246e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ List<AppsProvider.d> f22247i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AppRulesFragment f22248j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Dialog f22249k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ColorStrategy f22250l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Map<Integer, Boolean> f22251m;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11427a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ List<AppsProvider.d> f22252e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ AppRulesFragment f22253i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f22254j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ ColorStrategy f22255k;

                    /* JADX INFO: renamed from: l */
                    public final /* synthetic */ Map<Integer, Boolean> f22256l;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: Comparisons.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11428a<T> implements Comparator {
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t10, T t11) {
                            return Comparisons.m29845d(((C6092e) t10).getLabel(), ((C6092e) t11).getLabel());
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$a$b */
                    /* JADX INFO: compiled from: Comparisons.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class b<T> implements Comparator {
                        /* JADX WARN: Multi-variable type inference failed */
                        @Override // java.util.Comparator
                        public final int compare(T t10, T t11) {
                            return Comparisons.m29845d(((C6091d) t10).getLabel(), ((C6091d) t11).getLabel());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11427a(List<AppsProvider.d> list, AppRulesFragment appRulesFragment, Dialog dialog, ColorStrategy colorStrategy, Map<Integer, Boolean> map) {
                        super(1);
                        this.f22252e = list;
                        this.f22253i = appRulesFragment;
                        this.f22254j = dialog;
                        this.f22255k = colorStrategy;
                        this.f22256l = map;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                        invoke2(list);
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(List<AbstractC1350S<?>> entities) {
                        boolean z9;
                        Intrinsics3.m34267g(entities, "$this$entities");
                        List<AppsProvider.d> list = this.f22252e;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        for (Object obj : list) {
                            Integer numValueOf = Integer.valueOf(((AppsProvider.d) obj).getUid());
                            Object arrayList = linkedHashMap.get(numValueOf);
                            if (arrayList == null) {
                                arrayList = new ArrayList();
                                linkedHashMap.put(numValueOf, arrayList);
                            }
                            ((List) arrayList).add(obj);
                        }
                        Collection collectionValues = linkedHashMap.values();
                        ArrayList arrayList2 = new ArrayList();
                        Iterator it = collectionValues.iterator();
                        while (true) {
                            z9 = true;
                            if (!it.hasNext()) {
                                break;
                            }
                            Object next = it.next();
                            if (((List) next).size() > 1) {
                                arrayList2.add(next);
                            }
                        }
                        ArrayList arrayList3 = new ArrayList();
                        for (Object obj2 : collectionValues) {
                            if (((List) obj2).size() == 1) {
                                arrayList3.add(obj2);
                            }
                        }
                        ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                        Iterator it2 = arrayList3.iterator();
                        while (it2.hasNext()) {
                            arrayList4.add((AppsProvider.d) ((List) it2.next()).get(0));
                        }
                        Tuples tuples = new Tuples(arrayList2, arrayList4);
                        List<List> list2 = (List) tuples.m27664a();
                        List<AppsProvider.d> list3 = (List) tuples.m27665b();
                        AppRulesFragment appRulesFragment = this.f22253i;
                        Dialog dialog = this.f22254j;
                        ColorStrategy colorStrategy = this.f22255k;
                        Map<Integer, Boolean> map = this.f22256l;
                        ArrayList arrayList5 = new ArrayList(Iterables2.m28635x(list2, 10));
                        for (List list4 : list2) {
                            Boolean bool = map.get(Integer.valueOf(((AppsProvider.d) _Collections.m28214l0(list4)).getUid()));
                            boolean zBooleanValue = bool != null ? bool.booleanValue() : z9;
                            ArrayList arrayList6 = arrayList5;
                            arrayList6.add(AppRulesFragment.m21600p0(appRulesFragment, list4, dialog, null, appRulesFragment.m21607a0(colorStrategy, zBooleanValue), 2, null));
                            arrayList5 = arrayList6;
                            map = map;
                            z9 = true;
                        }
                        entities.addAll(_Collections.m28185S0(arrayList5, new C11428a()));
                        AppRulesFragment appRulesFragment2 = this.f22253i;
                        Dialog dialog2 = this.f22254j;
                        ColorStrategy colorStrategy2 = this.f22255k;
                        Map<Integer, Boolean> map2 = this.f22256l;
                        ArrayList arrayList7 = new ArrayList(Iterables2.m28635x(list3, 10));
                        for (AppsProvider.d dVar : list3) {
                            int uid = dVar.getUid();
                            String str = dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String();
                            String packageName = dVar.getPackageName();
                            Boolean bool2 = map2.get(Integer.valueOf(dVar.getUid()));
                            arrayList7.add(new C6091d(appRulesFragment2, uid, str, packageName, dialog2, appRulesFragment2.m21607a0(colorStrategy2, bool2 != null ? bool2.booleanValue() : true)));
                        }
                        entities.addAll(_Collections.m28185S0(arrayList7, new b()));
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$b */
                /* JADX INFO: compiled from: AppRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final b f22257e = new b();

                    public b() {
                        super(1);
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21708a(DividerHandlers divider) {
                        Intrinsics3.m34267g(divider, "$this$divider");
                        divider.getHideBetweenTypes().m8759g(CollectionsJVM.m28616e(Tuples3.m27680a(Reflection.m34216b(C6093f.class), Reflection.m34216b(C6093f.class))));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                        m21708a(dividerHandlers);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c */
                /* JADX INFO: compiled from: AppRulesFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<SearchHandlers, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AppRulesFragment f22258e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppRulesFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11429a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                        /* JADX INFO: renamed from: e */
                        public static final C11429a f22259e = new C11429a();

                        public C11429a() {
                            super(2);
                        }

                        @Override // p568kotlin.jvm.functions.Function2
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                            Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                            Intrinsics3.m34267g(query, "query");
                            boolean z9 = false;
                            if (filterWithNormalizedQuery instanceof C6092e) {
                                List<C6093f> listM21652j = ((C6092e) filterWithNormalizedQuery).m21652j();
                                ArrayList<Tuples> arrayList = new ArrayList(Iterables2.m28635x(listM21652j, 10));
                                for (C6093f c6093f : listM21652j) {
                                    arrayList.add(Tuples3.m27680a(c6093f.getName(), c6093f.getPackageName()));
                                }
                                if (!arrayList.isEmpty()) {
                                    for (Tuples tuples : arrayList) {
                                        if (Strings2.m9014N((CharSequence) tuples.m27666c(), query, true) || Strings2.m9014N((CharSequence) tuples.m27667d(), query, true)) {
                                            z9 = true;
                                            break;
                                        }
                                    }
                                }
                            } else if (filterWithNormalizedQuery instanceof C6091d) {
                                C6091d c6091d = (C6091d) filterWithNormalizedQuery;
                                if (Strings2.m9014N(c6091d.getLabel(), query, true) || Strings2.m9014N(c6091d.getPackageName(), query, true)) {
                                    z9 = true;
                                    break;
                                }
                            }
                            return Boolean.valueOf(z9);
                        }
                    }

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$b */
                    /* JADX INFO: compiled from: AppRulesFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final b f22260e = new b();

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$t$a$a$c$b$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AppRulesFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11430a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                            /* JADX INFO: renamed from: e */
                            public static final C11430a f22261e = new C11430a();

                            public C11430a() {
                                super(1);
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final Boolean invoke(List<? extends AbstractC1350S<?>> list) {
                                Intrinsics3.m34267g(list, "list");
                                return Boolean.valueOf(list.isEmpty());
                            }
                        }

                        public b() {
                            super(1);
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m21711a(PlaceholderHandler placeholder) {
                            Intrinsics3.m34267g(placeholder, "$this$placeholder");
                            placeholder.m8589c(C11430a.f22261e);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                            m21711a(placeholderHandler);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(AppRulesFragment appRulesFragment) {
                        super(1);
                        this.f22258e = appRulesFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21709a(SearchHandlers search) {
                        Intrinsics3.m34267g(search, "$this$search");
                        SearchQueryNormalization.m37725a(search, C11429a.f22259e);
                        search.m8672h(this.f22258e.new C6095h(), b.f22260e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                        m21709a(searchHandlers);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11426a(ConstructLEIT constructLEIT, List<AppsProvider.d> list, AppRulesFragment appRulesFragment, Dialog dialog, ColorStrategy colorStrategy, Map<Integer, Boolean> map) {
                    super(1);
                    this.f22246e = constructLEIT;
                    this.f22247i = list;
                    this.f22248j = appRulesFragment;
                    this.f22249k = dialog;
                    this.f22250l = colorStrategy;
                    this.f22251m = map;
                }

                /* JADX INFO: renamed from: a */
                public final void m21707a(LinearRecyclerPackager linearRecycler) {
                    Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
                    linearRecycler.m8719r(new C11427a(this.f22247i, this.f22248j, this.f22249k, this.f22250l, this.f22251m));
                    linearRecycler.m8718q(b.f22257e);
                    ConstructLEIT searchView = this.f22246e;
                    Intrinsics3.m34266f(searchView, "$searchView");
                    linearRecycler.m8727z(searchView, new c(this.f22248j));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
                    m21707a(linearRecyclerPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<AppsProvider.d> list, AppRulesFragment appRulesFragment, ColorStrategy colorStrategy, Map<Integer, Boolean> map) {
                super(1);
                this.f22242e = list;
                this.f22243i = appRulesFragment;
                this.f22244j = colorStrategy;
                this.f22245k = map;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21705c(List installedAppsWithoutRules, AppRulesFragment this$0, ColorStrategy colorStrategy, Map filterTrafficStates, View view, Dialog dialog) {
                Intrinsics3.m34267g(installedAppsWithoutRules, "$installedAppsWithoutRules");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(colorStrategy, "$colorStrategy");
                Intrinsics3.m34267g(filterTrafficStates, "$filterTrafficStates");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
                RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
                if (recyclerView == null) {
                    return;
                }
                LinearRecyclerPackager2.m8586d(recyclerView, null, new C11426a(constructLEIT, installedAppsWithoutRules, this$0, dialog, colorStrategy, filterTrafficStates), 2, null);
            }

            /* JADX INFO: renamed from: b */
            public final void m21706b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                customView.m1808c(true);
                final List<AppsProvider.d> list = this.f22242e;
                final AppRulesFragment appRulesFragment = this.f22243i;
                final ColorStrategy colorStrategy = this.f22244j;
                final Map<Integer, Boolean> map = this.f22245k;
                customView.m1806a(new ViewConfiguration() { // from class: i2.i
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AppRulesFragment.C6107t.a.m21705c(list, appRulesFragment, colorStrategy, map, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m21706b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6107t(List<AppsProvider.d> list, AppRulesFragment appRulesFragment, ColorStrategy colorStrategy, Map<Integer, Boolean> map) {
            super(1);
            this.f22238e = list;
            this.f22239i = appRulesFragment;
            this.f22240j = colorStrategy;
            this.f22241k = map;
        }

        /* JADX INFO: renamed from: c */
        public static final void m21702c(AppRulesFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m21608b0().m7881b(EventRefererPage.AddAppToCustomFirewallRulesDialog, this$0.mo9433c());
        }

        /* JADX INFO: renamed from: b */
        public final void m21703b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29181P8);
            defaultDialog.m1281o().m1315g(C7996l.f29139O8);
            defaultDialog.m1298C(C7991g.f28405p5, new a(this.f22238e, this.f22239i, this.f22240j, this.f22241k));
            final AppRulesFragment appRulesFragment = this.f22239i;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: i2.h
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    AppRulesFragment.C6107t.m21702c(appRulesFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21703b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$u */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6108u extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22263i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6108u(View view) {
            super(0);
            this.f22263i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppRulesFragment.this.m21598l0(this.f22263i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$v */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6109v extends Lambda implements InterfaceC10177a<Unit> {
        public C6109v() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppRulesFragment.this.m21608b0().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, AppRulesFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$w */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6110w extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22265e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6110w(String str) {
            super(0);
            this.f22265e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f22265e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$x */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6111x extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22266e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6111x(String str) {
            super(0);
            this.f22266e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22266e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6112y extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22267e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6112y(Fragment fragment) {
            super(0);
            this.f22267e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22267e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$z */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6113z extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22268e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6113z(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22268e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22268e.invoke();
        }
    }

    public AppRulesFragment() {
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6110w(null));
        C6111x c6111x = new C6111x(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6113z(new C6112y(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FirewallAppRulesViewModel.class), new C6086A(lazy5M27661a), new C6087B(null, lazy5M27661a), c6111x);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final MemCache<String, Icon> m21593Z() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: renamed from: e0 */
    private final void m21594e0(ImageView option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28481f, new C6101n(option));
        option.setOnClickListener(new View.OnClickListener() { // from class: i2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppRulesFragment.m21595f0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public static final void m21595f0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: j0 */
    public final void m21596j0() {
        View view = getView();
        if (view == null) {
            return;
        }
        ((Snack) ((Snack) new Snack(view).m14362r(C7996l.f29349T8)).m14356k(-1)).m14369y();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: k0 */
    public final void m21597k0(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C6108u(sourceView), new C6109v(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: l0 */
    public final void m21598l0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, 0, 0, 0, null, 60, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: n0 */
    public static /* synthetic */ C6089b m21599n0(AppRulesFragment appRulesFragment, FirewallAppRulesViewModel.AppGroupToShow appGroupToShow, Function1 function1, ColorStrategy colorStrategy, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            function1 = null;
        }
        return appRulesFragment.m21614m0(appGroupToShow, function1, colorStrategy);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: p0 */
    public static /* synthetic */ C6092e m21600p0(AppRulesFragment appRulesFragment, List list, Dialog dialog, Function1 function1, ColorStrategy colorStrategy, int i10, Object obj) {
        if ((i10 & 2) != 0) {
            function1 = null;
        }
        return appRulesFragment.m21615o0(list, dialog, function1, colorStrategy);
    }

    @DrawableRes
    /* JADX INFO: renamed from: T */
    public final int m21601T(FirewallIconsState iconState) {
        int i10 = C6098k.f22206a[iconState.ordinal()];
        if (i10 == 1) {
            return C7989e.f27343G0;
        }
        if (i10 == 2) {
            return C7989e.f27333E0;
        }
        if (i10 == 3) {
            return C7989e.f27348H0;
        }
        if (i10 == 4) {
            return C7989e.f27338F0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @DrawableRes
    /* JADX INFO: renamed from: U */
    public final int m21602U(FirewallIconsState iconState) {
        int i10 = C6098k.f22206a[iconState.ordinal()];
        if (i10 == 1) {
            return C7989e.f27323C0;
        }
        if (i10 == 2) {
            return C7989e.f27313A0;
        }
        if (i10 == 3) {
            return C7989e.f27328D0;
        }
        if (i10 == 4) {
            return C7989e.f27318B0;
        }
        throw new NoWhenBranchMatchedException();
    }

    @DrawableRes
    /* JADX INFO: renamed from: V */
    public final int m21603V(FirewallIconsState iconState) {
        int i10 = C6098k.f22206a[iconState.ordinal()];
        if (i10 == 1) {
            return C7989e.f27538v2;
        }
        if (i10 == 2) {
            return C7989e.f27528t2;
        }
        if (i10 == 3) {
            return C7989e.f27543w2;
        }
        if (i10 == 4) {
            return C7989e.f27533u2;
        }
        throw new NoWhenBranchMatchedException();
    }

    @DrawableRes
    /* JADX INFO: renamed from: W */
    public final int m21604W(FirewallIconsState iconState) {
        int i10 = C6098k.f22206a[iconState.ordinal()];
        if (i10 == 1) {
            return C7989e.f27509p3;
        }
        if (i10 == 2) {
            return C7989e.f27499n3;
        }
        if (i10 == 3) {
            return C7989e.f27514q3;
        }
        if (i10 == 4) {
            return C7989e.f27504o3;
        }
        throw new NoWhenBranchMatchedException();
    }

    @DrawableRes
    /* JADX INFO: renamed from: X */
    public final int m21605X(FirewallIconsState iconState) {
        int i10 = C6098k.f22206a[iconState.ordinal()];
        if (i10 == 1) {
            return C7989e.f27489l3;
        }
        if (i10 == 2) {
            return C7989e.f27479j3;
        }
        if (i10 == 3) {
            return C7989e.f27494m3;
        }
        if (i10 == 4) {
            return C7989e.f27484k3;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: Y, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.CustomFirewallRulesScreen;
    }

    /* JADX INFO: renamed from: a0 */
    public final ColorStrategy m21607a0(ColorStrategy screenColorStrategy, boolean trafficFilteringAllowed) {
        return trafficFilteringAllowed ? screenColorStrategy : ColorStrategy.GrayedOut;
    }

    /* JADX INFO: renamed from: b0 */
    public final FirewallAppRulesViewModel m21608b0() {
        return (FirewallAppRulesViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: c0 */
    public final void m21609c0(int uid) {
        int i10 = C7990f.f28057t;
        Bundle bundle = new Bundle();
        bundle.putInt("app_uid_key", uid);
        Unit unit = Unit.f31232a;
        m14045o(i10, bundle);
    }

    /* JADX INFO: renamed from: d0 */
    public final <T extends View & FirstBottomImage & SecondBottomImage & ThirdBottomImage & FourthBottomImage & FifthBottomImage & MiddleTextBlock> void m21610d0(T view, String label, FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings) {
        view.setMiddleTitle(label);
        FirstBottomImage.a.m37256a(view, m21604W(firewallAppSettings.getIconForWifiInternetAccessState()), false, 2, null);
        SecondBottomImage.a.m37259a(view, m21605X(firewallAppSettings.getIconForWifiInternetAccessWhenScreenTurnedOffState()), false, 2, null);
        ThirdBottomImage.a.m37262a(view, m21601T(firewallAppSettings.getIconForCellularInternetAccessState()), false, 2, null);
        FourthBottomImage.a.m37257a(view, m21602U(firewallAppSettings.getIconForCellularInternetAccessWhenScreenTurnedOffState()), false, 2, null);
        FifthBottomImage.a.m37255a(view, m21603V(firewallAppSettings.getIconForRoamingInternetState()), false, 2, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final RecyclerAssistant m21611g0(Holder<FirewallAppRulesViewModel.Configuration> configurationHolder) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recyclerView");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6102o(configurationHolder), 2, null);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m21612h0(Holder<FirewallAppRulesViewModel.Configuration> configurationHolder) {
        Context context;
        View view;
        if (this.transitiveWarningHandler == null && (context = getContext()) != null) {
            C6103p c6103p = new C6103p(configurationHolder);
            int i10 = C7996l.f29517X8;
            List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), context.getText(C7996l.f29475W8), (Function1) new C6104q(c6103p, this), (Function1) new C6105r(), (InterfaceC10177a) new C6106s(c6103p), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null));
            Fragment parentFragment = getParentFragment();
            this.transitiveWarningHandler = (parentFragment == null || (view = parentFragment.getView()) == null) ? null : new TransitiveWarningHandler(view, listM28616e);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m21613i0(ColorStrategy colorStrategy, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Add a new firewall app rule", null, sourceView, new C6107t(m21608b0().m4674v(), this, colorStrategy, m21608b0().m4673u()), 4, null);
    }

    /* JADX INFO: renamed from: m0 */
    public final C6089b m21614m0(FirewallAppRulesViewModel.AppGroupToShow appGroupToShow, Function1<? super List<AppsProvider.d>, String> function1, ColorStrategy colorStrategy) {
        String strM28726a;
        if (function1 == null || (strM28726a = function1.invoke(appGroupToShow.m4681a())) == null) {
            strM28726a = AppExtensions.m28726a(appGroupToShow.m4681a(), getContext());
        }
        String str = strM28726a;
        OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
        int uid = appGroupToShow.getUid();
        FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings = appGroupToShow.getFirewallAppSettings();
        List<AppsProvider.d> listM4681a = appGroupToShow.m4681a();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM4681a, 10));
        for (AppsProvider.d dVar : listM4681a) {
            arrayList.add(new C6094g(this, dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName(), dVar.getUid(), optionalHolder, colorStrategy));
        }
        C6089b c6089b = new C6089b(this, uid, str, firewallAppSettings, arrayList, appGroupToShow.getOpened(), colorStrategy);
        optionalHolder.m1367e(c6089b);
        return c6089b;
    }

    /* JADX INFO: renamed from: o0 */
    public final C6092e m21615o0(List<AppsProvider.d> list, Dialog dialog, Function1<? super List<AppsProvider.d>, String> function1, ColorStrategy colorStrategy) {
        String strM28726a;
        if (function1 == null || (strM28726a = function1.invoke(list)) == null) {
            strM28726a = AppExtensions.m28726a(list, getContext());
        }
        String str = strM28726a;
        OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
        int uid = ((AppsProvider.d) _Collections.m28214l0(list)).getUid();
        Holder holder = new Holder(Boolean.FALSE);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
        for (AppsProvider.d dVar : list) {
            arrayList.add(new C6093f(this, dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName(), dVar.getUid(), optionalHolder, colorStrategy));
        }
        return new C6092e(this, uid, str, holder, arrayList, dialog, colorStrategy);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28229P0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.assistant = null;
        super.onDestroyView();
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m21608b0().m4671r();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) collapsingView.findViewById(C7990f.f27797V5);
        ImageView imageView2 = (ImageView) collapsingView.findViewById(C7990f.f27944i7);
        if (imageView2 != null) {
            m21594e0(imageView2);
        }
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9)))));
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(C7990f.f28076u7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.preloader = (AnimationView) viewFindViewById2;
        RealTimeLiveData<Holder<FirewallAppRulesViewModel.Configuration>> realTimeLiveDataM4666l = m21608b0().m4666l();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4666l.observe(viewLifecycleOwner, new C6100m(new C6099l(imageView, collapsingView)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21608b0(), null, 1, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b */
    /* JADX INFO: compiled from: AppRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0092\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BW\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\nR\u00020\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0015BC\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0010\u0010\u000b\u001a\f\u0012\b\u0012\u00060\nR\u00020\u00020\t\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0014\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0017\u0010!\u001a\u0004\b\"\u0010#R!\u0010\u000b\u001a\f\u0012\b\u0012\u00060\nR\u00020\u00020\t8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\"\u0010(\u001a\u0004\b)\u0010*R#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b&\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0013\u001a\u00020\u00128\u0006¢\u0006\f\n\u0004\b\u001f\u0010.\u001a\u0004\b$\u0010/¨\u00060"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;", "LN4/t;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "", "uid", "", "label", "LI2/B$g;", "firewallAppSettings", "", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$g;", "inGroupApps", "", "opened", "LC5/b;", "Lkotlin/Function0;", "Le7/E;", "closePayloadHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;LI2/B$g;Ljava/util/List;ZLC5/b;LX4/a;)V", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;ILjava/lang/String;LI2/B$g;Ljava/util/List;ZLX4/a;)V", IntegerTokenConverter.CONVERTER_KEY, "()V", "g", "I", "o", "()I", "h", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "LI2/B$g;", "k", "()LI2/B$g;", "j", "Ljava/util/List;", "l", "()Ljava/util/List;", "Z", "n", "()Z", "LC5/b;", "getClosePayloadHolder", "()LC5/b;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public class C6089b extends C1382t<C6089b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String label;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final List<C6094g> inGroupApps;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final boolean opened;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final OptionalHolder<InterfaceC10177a<Unit>> closePayloadHolder;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDIIIIII;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDIIIIII;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIDIIIIII, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22096e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<C6094g> f22097i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ OptionalHolder<InterfaceC10177a<Unit>> f22098j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AppRulesFragment f22099k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ String f22100l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ FirewallAppRulesViewModel.FirewallAppSettings f22101m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ColorStrategy f22102n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ int f22103o;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11416a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecyclerAdapter.b f22104e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UniversalViewHolder.a f22105i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ List<C6094g> f22106j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11416a(RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, List<C6094g> list) {
                    super(0);
                    this.f22104e = bVar;
                    this.f22105i = aVar;
                    this.f22106j = list;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f22104e.m8640m(this.f22105i, this.f22106j.size());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$b */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppRulesFragment f22107e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f22108i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(AppRulesFragment appRulesFragment, int i10) {
                    super(0);
                    this.f22107e = appRulesFragment;
                    this.f22108i = i10;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f22107e.m21609c0(this.f22108i);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$a$c */
            /* JADX INFO: compiled from: AppRulesFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "opened", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITIDIIIIII f22109e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(ConstructITIDIIIIII constructITIDIIIIII) {
                    super(1);
                    this.f22109e = constructITIDIIIIII;
                }

                /* JADX INFO: renamed from: a */
                public final void m21635a(boolean z9) {
                    MiddleImage.a.m37258a(this.f22109e, z9 ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21635a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9, List<C6094g> list, OptionalHolder<InterfaceC10177a<Unit>> optionalHolder, AppRulesFragment appRulesFragment, String str, FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings, ColorStrategy colorStrategy, int i10) {
                super(3);
                this.f22096e = z9;
                this.f22097i = list;
                this.f22098j = optionalHolder;
                this.f22099k = appRulesFragment;
                this.f22100l = str;
                this.f22101m = firewallAppSettings;
                this.f22102n = colorStrategy;
                this.f22103o = i10;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21633c(boolean z9, AppRulesFragment this$0, int i10, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                if (z9) {
                    this$0.m21608b0().m4664j(i10);
                } else {
                    this$0.m21608b0().m4670q(i10);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m21634b(UniversalViewHolder.a aVar, ConstructITIDIIIIII view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                new c(view).invoke(Boolean.valueOf(this.f22096e));
                List<C6094g> list = this.f22097i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C6094g) it.next()).getPackageName());
                }
                String str = (String) _Collections.m28216n0(_Collections.m28183Q0(arrayList));
                if (str != null) {
                    AppRulesFragment appRulesFragment = this.f22099k;
                    StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(appRulesFragment.m21593Z(), str, this.f22102n), false, 2, null);
                }
                this.f22098j.m1367e(new C11416a(assistant, aVar, this.f22097i));
                this.f22099k.m21610d0(view, this.f22100l, this.f22101m);
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                view.setEndIconClickListener(new b(this.f22099k, this.f22103o));
                final boolean z9 = this.f22096e;
                final AppRulesFragment appRulesFragment2 = this.f22099k;
                final int i10 = this.f22103o;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppRulesFragment.C6089b.a.m21633c(z9, appRulesFragment2, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIDIIIIII constructITIDIIIIII, RecyclerAdapter.b bVar) {
                m21634b(aVar, constructITIDIIIIII, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$b */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6089b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22110e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f22110e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6089b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22110e == it.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.AppRulesFragment$b$c */
        /* JADX INFO: compiled from: AppRulesFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/AppRulesFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6089b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22111e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallAppRulesViewModel.FirewallAppSettings f22112i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22113j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f22114k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str, FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings, boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f22111e = str;
                this.f22112i = firewallAppSettings;
                this.f22113j = z9;
                this.f22114k = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6089b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22111e, it.getLabel()) && Intrinsics3.m34262b(this.f22112i, it.getFirewallAppSettings()) && this.f22113j == it.getOpened() && this.f22114k == it.getColorStrategy());
            }
        }

        public C6089b(int i10, String str, FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings, List<C6094g> list, boolean z9, OptionalHolder<InterfaceC10177a<Unit>> optionalHolder, ColorStrategy colorStrategy) {
            super(new a(z9, list, optionalHolder, AppRulesFragment.this, str, firewallAppSettings, colorStrategy, i10), null, new b(i10), new c(str, firewallAppSettings, z9, colorStrategy), false, 18, null);
            this.uid = i10;
            this.label = str;
            this.firewallAppSettings = firewallAppSettings;
            this.inGroupApps = list;
            this.opened = z9;
            this.closePayloadHolder = optionalHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final void m21625i() {
            if (this.opened) {
                InterfaceC10177a<Unit> interfaceC10177aM1363a = this.closePayloadHolder.m1363a();
                if (interfaceC10177aM1363a != null) {
                    interfaceC10177aM1363a.invoke();
                }
                AppRulesFragment.this.m21608b0().m4664j(this.uid);
            }
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final FirewallAppRulesViewModel.FirewallAppSettings getFirewallAppSettings() {
            return this.firewallAppSettings;
        }

        /* JADX INFO: renamed from: l */
        public final List<C6094g> m21628l() {
            return this.inGroupApps;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final boolean getOpened() {
            return this.opened;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final int getUid() {
            return this.uid;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C6089b(AppRulesFragment appRulesFragment, int i10, String label, FirewallAppRulesViewModel.FirewallAppSettings firewallAppSettings, List<C6094g> inGroupApps, boolean z9, ColorStrategy colorStrategy) {
            this(i10, label, firewallAppSettings, inGroupApps, z9, new OptionalHolder(null, 1, null), colorStrategy);
            Intrinsics3.m34267g(label, "label");
            Intrinsics3.m34267g(firewallAppSettings, "firewallAppSettings");
            Intrinsics3.m34267g(inGroupApps, "inGroupApps");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        }
    }
}
