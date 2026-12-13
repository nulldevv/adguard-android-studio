package com.adguard.android.p298ui.fragment.preferences.network.proxy;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.text.HtmlCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavController;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.LifecycleOwner;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.SavedStateHandle;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import androidx.recyclerview.widget.RecyclerView;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p046E5.Icon;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p145O4.PrimaryTransformStrategy;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.VisibilityExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7992h;
import p315e.C7994j;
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
import p337g.AppExtensions;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p348h.AppsProvider;
import p354h5.Animation;
import p367i7.Comparisons;
import p407m3.Threading;
import p442p5.MiddleImage;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.FragmentExtensions3;
import p506v3.ViewModelFactory;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p554I2.AppsOperatingThroughOutboundProxyViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1383u;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.CustomSettingsHandler;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RVFastScroller;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¤\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u0000 \u00142\u00020\u0001:\u0005VWXYZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0011\u0010\u0003J\u000f\u0010\u0012\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0012\u0010\u0003J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0003J\u001d\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001d\u0010\u001e\u001a\u00020\u000e2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u0017H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ#\u0010%\u001a\u00060$R\u00020\u00002\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020\u000e2\u0006\u0010'\u001a\u00020\nH\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b+\u0010)J\u0017\u0010,\u001a\u00020\u000e2\u0006\u0010*\u001a\u00020\nH\u0002¢\u0006\u0004\b,\u0010)R\u001b\u00102\u001a\u00020-8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R'\u00109\u001a\u000e\u0012\u0004\u0012\u000204\u0012\u0004\u0012\u000205038BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b6\u0010/\u001a\u0004\b7\u00108R\u001b\u0010>\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010/\u001a\u0004\b<\u0010=R\u0016\u0010B\u001a\u00020?8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b@\u0010AR\u0016\u0010F\u001a\u00020C8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bD\u0010ER\u0016\u0010J\u001a\u00020G8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\bH\u0010IR\u0018\u0010M\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bK\u0010LR\u0018\u0010Q\u001a\u0004\u0018\u00010N8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bO\u0010PR\u0014\u0010U\u001a\u00020R8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006["}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onDestroyView", "onPause", "", "v", "()Z", "W", "LC5/b;", "LI2/l$e;", "holder", "LN4/Q;", "Z", "(LC5/b;)LN4/Q;", "configurationHolder", "a0", "(LC5/b;)V", "LI2/l$c;", "groupToShow", "LX4/a;", "colorStrategy", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "S", "(LI2/l$c;LX4/a;)Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "option", "X", "(Landroid/view/View;)V", "sourceView", "c0", "b0", "LI2/l;", "m", "Le7/g;", "V", "()LI2/l;", "vm", "Lx5/n;", "", "LE5/b;", "n", "T", "()Lx5/n;", "iconCache", "Lm3/N;", "o", "U", "()Lm3/N;", "threading", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "Landroidx/recyclerview/widget/RecyclerView;", "q", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "r", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "progress", "s", "LN4/Q;", "recyclerAssistant", "LA2/b;", "t", "LA2/b;", "transitiveWarningHandler", "Lg5/q;", "u", "Lg5/q;", "softInputModeAssistant", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AppsOperatingThroughOutboundProxyFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: w */
    public static final Logger2 f20196w = LoggerFactory.f756a.m1215b(Reflection.m34216b(AppsOperatingThroughOutboundProxyFragment.class));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public AnimationView progress;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0015\u0010 \u001a\u0004\b\u001a\u0010!¨\u0006\""}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$a;", "LN4/x;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "", "trafficRoutingEnabled", "LC5/a;", "checkedHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;Ljava/lang/String;Ljava/lang/String;IZLC5/a;LX4/a;)V", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "h", "l", IntegerTokenConverter.CONVERTER_KEY, "I", "m", "()I", "j", "Z", "getTrafficRoutingEnabled", "()Z", "LC5/a;", "()LC5/a;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5619a extends C1386x<C5619a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Holder<Boolean> checkedHolder;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20212m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20213e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ boolean f20214i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20215j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f20216k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f20217l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Holder<Boolean> f20218m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ int f20219n;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11304a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f20220e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20221i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f20222j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11304a(Holder<Boolean> holder, AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, int i10) {
                    super(1);
                    this.f20220e = holder;
                    this.f20221i = appsOperatingThroughOutboundProxyFragment;
                    this.f20222j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m20345a(boolean z9) {
                    this.f20220e.m1362b(Boolean.valueOf(z9));
                    this.f20221i.m20336V().m5937g(this.f20222j, z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20345a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, boolean z9, AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, String str2, ColorStrategy colorStrategy, Holder<Boolean> holder, int i10) {
                super(3);
                this.f20213e = str;
                this.f20214i = z9;
                this.f20215j = appsOperatingThroughOutboundProxyFragment;
                this.f20216k = str2;
                this.f20217l = colorStrategy;
                this.f20218m = holder;
                this.f20219n = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m20344a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Drawable drawable;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f20213e);
                view.setMiddleNote(!this.f20214i ? FragmentExtensions.m23996e(this.f20215j, C7996l.f29445Vf, new Object[0], null, 4, null) : null);
                Icon icon = (Icon) this.f20215j.m20328T().m39907i(this.f20216k);
                StartImage.a.m37261b(view, (icon == null || (drawable = icon.getDrawable()) == null) ? null : ViewColorStrategyExtensions.m13525f(drawable, this.f20217l), false, 2, null);
                view.m24350w(this.f20218m.m1361a().booleanValue(), new C11304a(this.f20218m, this.f20215j, this.f20219n));
                ViewColorStrategyExtensions.m13527h(view, this.f20217l);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m20344a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$b */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5619a> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20223e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f20224i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f20225j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f20226k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f20227l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Holder<Boolean> f20228m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ ColorStrategy f20229n;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, String str, String str2, int i10, boolean z9, Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(0);
                this.f20223e = appsOperatingThroughOutboundProxyFragment;
                this.f20224i = str;
                this.f20225j = str2;
                this.f20226k = i10;
                this.f20227l = z9;
                this.f20228m = holder;
                this.f20229n = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5619a invoke() {
                return new C5619a(this.f20223e, this.f20224i, this.f20225j, this.f20226k, this.f20227l, new Holder(this.f20228m.m1361a()), this.f20229n);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$c */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5619a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20230e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f20230e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5619a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20230e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$a$d */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5619a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20231e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20232i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f20233j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f20234k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, int i10, Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f20231e = str;
                this.f20232i = i10;
                this.f20233j = holder;
                this.f20234k = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5619a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20231e, it.getName()) && this.f20232i == it.getUid() && this.f20233j.m1361a().booleanValue() == it.m20339i().m1361a().booleanValue() && this.f20234k == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5619a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, String name, String packageName, int i10, boolean z9, Holder<Boolean> checkedHolder, ColorStrategy colorStrategy) {
            super(new a(name, z9, appsOperatingThroughOutboundProxyFragment, packageName, colorStrategy, checkedHolder, i10), new b(appsOperatingThroughOutboundProxyFragment, name, packageName, i10, z9, checkedHolder, colorStrategy), new c(packageName), new d(name, i10, checkedHolder, colorStrategy), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(checkedHolder, "checkedHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f20212m = appsOperatingThroughOutboundProxyFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.trafficRoutingEnabled = z9;
            this.checkedHolder = checkedHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final Holder<Boolean> m20339i() {
            return this.checkedHolder;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u001a\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B]\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0010\u0010\u000e\u001a\f\u0012\b\u0012\u00060\rR\u00020\u00020\f\u0012\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\n\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001bR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001c\u0010$R!\u0010\u000e\u001a\f\u0012\b\u0012\u00060\rR\u00020\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001a\u0010%\u001a\u0004\b\"\u0010&R\u001d\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\b0\n8\u0006¢\u0006\f\n\u0004\b'\u0010#\u001a\u0004\b'\u0010$R\u0017\u0010\u0011\u001a\u00020\u00108\u0006¢\u0006\f\n\u0004\b\u001d\u0010(\u001a\u0004\b\u001e\u0010)¨\u0006*"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "LN4/u;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "", "uid", "", Action.NAME_ATTRIBUTE, "summary", "", "trafficRoutingEnabled", "LC5/a;", "checkedHolder", "", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;", "inGroupApps", "openedHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;ILjava/lang/String;Ljava/lang/String;ZLC5/a;Ljava/util/List;LC5/a;LX4/a;)V", "g", "I", "o", "()I", "h", "Ljava/lang/String;", "l", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "n", "j", "Z", "getTrafficRoutingEnabled", "()Z", "k", "LC5/a;", "()LC5/a;", "Ljava/util/List;", "()Ljava/util/List;", "m", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5620b extends C1383u<C5620b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String summary;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final boolean trafficRoutingEnabled;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Holder<Boolean> checkedHolder;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final List<C5622d> inGroupApps;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20243o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITIDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITIDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20244e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f20245i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f20246j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20247k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f20248l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ List<C5622d> f20249m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Holder<Boolean> f20250n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ ColorStrategy f20251o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ int f20252p;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11305a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f20253e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20254i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f20255j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11305a(Holder<Boolean> holder, AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, int i10) {
                    super(1);
                    this.f20253e = holder;
                    this.f20254i = appsOperatingThroughOutboundProxyFragment;
                    this.f20255j = i10;
                }

                /* JADX INFO: renamed from: a */
                public final void m20359a(boolean z9) {
                    this.f20253e.m1362b(Boolean.valueOf(z9));
                    this.f20254i.m20336V().m5937g(this.f20255j, z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20359a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$a$b */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "opened", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructITIDS f20256e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ConstructITIDS constructITIDS) {
                    super(1);
                    this.f20256e = constructITIDS;
                }

                /* JADX INFO: renamed from: a */
                public final void m20360a(boolean z9) {
                    MiddleImage.a.m37258a(this.f20256e, z9 ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20360a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, String str2, boolean z9, AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, Holder<Boolean> holder, List<C5622d> list, Holder<Boolean> holder2, ColorStrategy colorStrategy, int i10) {
                super(3);
                this.f20244e = str;
                this.f20245i = str2;
                this.f20246j = z9;
                this.f20247k = appsOperatingThroughOutboundProxyFragment;
                this.f20248l = holder;
                this.f20249m = list;
                this.f20250n = holder2;
                this.f20251o = colorStrategy;
                this.f20252p = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m20357c(Holder openedHolder, Function1 setMiddleIcon, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, List inGroupApps, View view) {
                Intrinsics3.m34267g(openedHolder, "$openedHolder");
                Intrinsics3.m34267g(setMiddleIcon, "$setMiddleIcon");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                Intrinsics3.m34267g(inGroupApps, "$inGroupApps");
                boolean zBooleanValue = ((Boolean) openedHolder.m1361a()).booleanValue();
                openedHolder.m1362b(Boolean.valueOf(!((Boolean) openedHolder.m1361a()).booleanValue()));
                setMiddleIcon.invoke(openedHolder.m1361a());
                if (zBooleanValue) {
                    assistant.m8640m(this_null, inGroupApps.size());
                } else {
                    assistant.m8631d(this_null, inGroupApps);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m20358b(final UniversalViewHolder.a aVar, ConstructITIDS view, final RecyclerAdapter.b assistant) {
                Drawable drawable;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.m24326t(this.f20244e, this.f20245i);
                view.setSwitchTalkback(this.f20244e);
                view.setMiddleNote(!this.f20246j ? FragmentExtensions.m23996e(this.f20247k, C7996l.f29445Vf, new Object[0], null, 4, null) : null);
                final b bVar = new b(view);
                bVar.invoke(this.f20248l.m1361a());
                List<C5622d> list = this.f20249m;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(((C5622d) it.next()).getPackageName());
                }
                String str = (String) _Collections.m28216n0(_Collections.m28183Q0(arrayList));
                if (str != null) {
                    AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment = this.f20247k;
                    ColorStrategy colorStrategy = this.f20251o;
                    Icon icon = (Icon) appsOperatingThroughOutboundProxyFragment.m20328T().m39907i(str);
                    StartImage.a.m37261b(view, (icon == null || (drawable = icon.getDrawable()) == null) ? null : ViewColorStrategyExtensions.m13525f(drawable, colorStrategy), false, 2, null);
                }
                view.m24327u(this.f20250n.m1361a().booleanValue(), new C11305a(this.f20250n, this.f20247k, this.f20252p));
                final Holder<Boolean> holder = this.f20248l;
                final List<C5622d> list2 = this.f20249m;
                view.setOnClickListener(new View.OnClickListener() { // from class: a2.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AppsOperatingThroughOutboundProxyFragment.C5620b.a.m20357c(holder, bVar, assistant, aVar, list2, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, this.f20251o);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITIDS constructITIDS, RecyclerAdapter.b bVar) {
                m20358b(aVar, constructITIDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$b */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5620b> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20257e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20258i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f20259j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f20260k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ boolean f20261l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Holder<Boolean> f20262m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ List<C5622d> f20263n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ ColorStrategy f20264o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, int i10, String str, String str2, boolean z9, Holder<Boolean> holder, List<C5622d> list, ColorStrategy colorStrategy) {
                super(0);
                this.f20257e = appsOperatingThroughOutboundProxyFragment;
                this.f20258i = i10;
                this.f20259j = str;
                this.f20260k = str2;
                this.f20261l = z9;
                this.f20262m = holder;
                this.f20263n = list;
                this.f20264o = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5620b invoke() {
                return new C5620b(this.f20257e, this.f20258i, this.f20259j, this.f20260k, this.f20261l, new Holder(this.f20262m.m1361a()), this.f20263n, new Holder(Boolean.FALSE), this.f20264o);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$c */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5620b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20265e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f20265e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5620b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20265e == it.getUid());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$b$d */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5620b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20266e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f20267i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f20268j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f20269k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f20270l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, String str2, Holder<Boolean> holder, Holder<Boolean> holder2, ColorStrategy colorStrategy) {
                super(1);
                this.f20266e = str;
                this.f20267i = str2;
                this.f20268j = holder;
                this.f20269k = holder2;
                this.f20270l = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5620b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20266e, it.getName()) && Intrinsics3.m34262b(this.f20267i, it.getSummary()) && this.f20268j.m1361a().booleanValue() == it.m20349i().m1361a().booleanValue() && this.f20269k.m1361a().booleanValue() == it.m20353m().m1361a().booleanValue() && this.f20270l == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5620b(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, int i10, String name, String summary, boolean z9, Holder<Boolean> checkedHolder, List<C5622d> inGroupApps, Holder<Boolean> openedHolder, ColorStrategy colorStrategy) {
            super(new a(name, summary, z9, appsOperatingThroughOutboundProxyFragment, openedHolder, inGroupApps, checkedHolder, colorStrategy, i10), new b(appsOperatingThroughOutboundProxyFragment, i10, name, summary, z9, checkedHolder, inGroupApps, colorStrategy), new c(i10), new d(name, summary, checkedHolder, openedHolder, colorStrategy), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(summary, "summary");
            Intrinsics3.m34267g(checkedHolder, "checkedHolder");
            Intrinsics3.m34267g(inGroupApps, "inGroupApps");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f20243o = appsOperatingThroughOutboundProxyFragment;
            this.uid = i10;
            this.name = name;
            this.summary = summary;
            this.trafficRoutingEnabled = z9;
            this.checkedHolder = checkedHolder;
            this.inGroupApps = inGroupApps;
            this.openedHolder = openedHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final Holder<Boolean> m20349i() {
            return this.checkedHolder;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k */
        public final List<C5622d> m20351k() {
            return this.inGroupApps;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: m */
        public final Holder<Boolean> m20353m() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final String getSummary() {
            return this.summary;
        }

        /* JADX INFO: renamed from: o, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B9\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0010\u001a\u0004\b\u0014\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0015\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u001c\u001a\u0004\b\u0019\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "", Action.NAME_ATTRIBUTE, "packageName", "", "uid", "LC5/b;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "appGroupHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;Ljava/lang/String;Ljava/lang/String;ILC5/b;LX4/a;)V", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "h", "l", IntegerTokenConverter.CONVERTER_KEY, "I", "m", "()I", "j", "LC5/b;", "()LC5/b;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5622d extends C1384v<C5622d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OptionalHolder<C5620b> appGroupHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20276l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20277e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20278i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f20279j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f20280k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, String str2, ColorStrategy colorStrategy) {
                super(3);
                this.f20277e = str;
                this.f20278i = appsOperatingThroughOutboundProxyFragment;
                this.f20279j = str2;
                this.f20280k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m20369a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Drawable drawable;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f20277e);
                Icon icon = (Icon) this.f20278i.m20328T().m39907i(this.f20279j);
                StartImage.a.m37261b(view, (icon == null || (drawable = icon.getDrawable()) == null) ? null : ViewColorStrategyExtensions.m13525f(drawable, this.f20280k), false, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20369a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$b */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "a", "()Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C5622d> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20281e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f20282i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f20283j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f20284k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ OptionalHolder<C5620b> f20285l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f20286m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, String str, String str2, int i10, OptionalHolder<C5620b> optionalHolder, ColorStrategy colorStrategy) {
                super(0);
                this.f20281e = appsOperatingThroughOutboundProxyFragment;
                this.f20282i = str;
                this.f20283j = str2;
                this.f20284k = i10;
                this.f20285l = optionalHolder;
                this.f20286m = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C5622d invoke() {
                return new C5622d(this.f20281e, this.f20282i, this.f20283j, this.f20284k, new OptionalHolder(this.f20285l.m1363a()), this.f20286m);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$c */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5622d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20287e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f20287e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5622d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20287e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$d$d */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C5622d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20288e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20289i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f20290j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, int i10, ColorStrategy colorStrategy) {
                super(1);
                this.f20288e = str;
                this.f20289i = i10;
                this.f20290j = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5622d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f20288e, it.getName()) && this.f20289i == it.getUid() && this.f20290j == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5622d(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, String name, String packageName, int i10, OptionalHolder<C5620b> appGroupHolder, ColorStrategy colorStrategy) {
            super(new a(name, appsOperatingThroughOutboundProxyFragment, packageName, colorStrategy), new b(appsOperatingThroughOutboundProxyFragment, name, packageName, i10, appGroupHolder, colorStrategy), new c(packageName), new d(name, i10, colorStrategy), false, 16, null);
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f20276l = appsOperatingThroughOutboundProxyFragment;
            this.name = name;
            this.packageName = packageName;
            this.uid = i10;
            this.appGroupHolder = appGroupHolder;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i */
        public final OptionalHolder<C5620b> m20364i() {
            return this.appGroupHolder;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* JADX INFO: renamed from: l, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$e */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5623e extends AbstractC1350S<C5623e> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$e$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20292e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m20373a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20373a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$e$b */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5623e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f20293e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5623e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$e$c */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5623e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f20294e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5623e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5623e() {
            super(C7991g.f28390n4, a.f20292e, null, b.f20293e, c.f20294e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/l$e;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5624f extends Lambda implements Function1<OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f20295e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20296i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ViewGroup f20297j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ View f20298k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ CollapsingView f20299l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ View f20300m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Parcelable f20301n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ConstructLEIT f20302o;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f20303e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(View view) {
                super(0);
                this.f20303e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f20303e.setEnabled(true);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$f$b */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CollapsingView f20304e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(CollapsingView collapsingView) {
                super(0);
                this.f20304e = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                CollapsingView collapsingView = this.f20304e;
                if (collapsingView != null) {
                    collapsingView.setExpanded(false);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5624f(ImageView imageView, AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, ViewGroup viewGroup, View view, CollapsingView collapsingView, View view2, Parcelable parcelable, ConstructLEIT constructLEIT) {
            super(1);
            this.f20295e = imageView;
            this.f20296i = appsOperatingThroughOutboundProxyFragment;
            this.f20297j = viewGroup;
            this.f20298k = view;
            this.f20299l = collapsingView;
            this.f20300m = view2;
            this.f20301n = parcelable;
            this.f20302o = constructLEIT;
        }

        /* JADX INFO: renamed from: a */
        public final void m20376a(OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> configurationHolder) {
            NavBackStackEntry currentBackStackEntry;
            SavedStateHandle savedStateHandle;
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            AppsOperatingThroughOutboundProxyViewModel.Configuration configurationM1363a = configurationHolder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            ViewColorStrategyExtensions.m13526g(this.f20295e, configurationM1363a.getColorStrategy());
            this.f20296i.m20334a0(configurationHolder);
            RecyclerAssistant recyclerAssistant = this.f20296i.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment = this.f20296i;
            appsOperatingThroughOutboundProxyFragment.recyclerAssistant = appsOperatingThroughOutboundProxyFragment.m20333Z(configurationHolder);
            Animation animation = Animation.f32811a;
            AnimationView animationView = this.f20296i.progress;
            RecyclerView recyclerView = null;
            if (animationView == null) {
                Intrinsics3.m34284x("progress");
                animationView = null;
            }
            ViewGroup viewGroup = this.f20297j;
            View view = this.f20298k;
            CollapsingView collapsingView = this.f20299l;
            RecyclerView recyclerView2 = this.f20296i.recyclerView;
            if (recyclerView2 == null) {
                Intrinsics3.m34284x("recyclerView");
                recyclerView2 = null;
            }
            animation.m29573n(animationView, new View[]{viewGroup, view, collapsingView, recyclerView2}, new a(this.f20298k));
            RecyclerView recyclerView3 = this.f20296i.recyclerView;
            if (recyclerView3 == null) {
                Intrinsics3.m34284x("recyclerView");
                recyclerView3 = null;
            }
            Context context = this.f20300m.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int iM40365a = ColorExtensions.m40365a(context, C7986b.f27305z);
            Context context2 = this.f20300m.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            new RVFastScroller(recyclerView3, iM40365a, ColorExtensions.m40365a(context2, C7986b.f27267A), new b(this.f20299l));
            if (this.f20301n != null) {
                RecyclerView recyclerView4 = this.f20296i.recyclerView;
                if (recyclerView4 == null) {
                    Intrinsics3.m34284x("recyclerView");
                } else {
                    recyclerView = recyclerView4;
                }
                RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
                if (layoutManager != null) {
                    layoutManager.onRestoreInstanceState(this.f20301n);
                }
                NavController navControllerM23994c = FragmentExtensions.m23994c(this.f20296i);
                if (navControllerM23994c == null || (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null || !Intrinsics3.m34262b(savedStateHandle.get("is_collapsing_view_collapsed"), Boolean.TRUE)) {
                    return;
                }
                CollapsingView collapsingView2 = this.f20299l;
                if (collapsingView2 != null) {
                    collapsingView2.setExpanded(false, false);
                }
                ConstructLEIT constructLEIT = this.f20302o;
                if (constructLEIT != null) {
                    VisibilityExtensions.m13036c(constructLEIT);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> optionalHolder) {
            m20376a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$g */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5625g implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20305a;

        public C5625g(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20305a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20305a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20305a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5626h extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20307i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20308e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f20309i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11306a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20310e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f20311i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11306a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, View view) {
                    super(0);
                    this.f20310e = appsOperatingThroughOutboundProxyFragment;
                    this.f20311i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20310e.m20338c0(this.f20311i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, View view) {
                super(1);
                this.f20308e = appsOperatingThroughOutboundProxyFragment;
                this.f20309i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m20378a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11306a(this.f20308e, this.f20309i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20378a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$b */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20312e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f20313i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$h$b$a */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20314e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ View f20315i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, View view) {
                    super(0);
                    this.f20314e = appsOperatingThroughOutboundProxyFragment;
                    this.f20315i = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20314e.m20337b0(this.f20315i);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, View view) {
                super(1);
                this.f20312e = appsOperatingThroughOutboundProxyFragment;
                this.f20313i = view;
            }

            /* JADX INFO: renamed from: a */
            public final void m20379a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f20312e, this.f20313i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m20379a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5626h(View view) {
            super(1);
            this.f20307i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20377a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f28028q3, new a(AppsOperatingThroughOutboundProxyFragment.this, this.f20307i));
            popup.m7708c(C7990f.f27794V2, new b(AppsOperatingThroughOutboundProxyFragment.this, this.f20307i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m20377a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5627i extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> f20317i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f20318e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20381a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5622d.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m20381a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> f20319e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20320i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$a */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5620b) t10).getName(), ((C5620b) t11).getName());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11307b<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5619a) t10).getName(), ((C5619a) t11).getName());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$c */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5620b) t10).getName(), ((C5620b) t11).getName());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$b$d */
            /* JADX INFO: compiled from: Comparisons.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d<T> implements Comparator {
                /* JADX WARN: Multi-variable type inference failed */
                @Override // java.util.Comparator
                public final int compare(T t10, T t11) {
                    return Comparisons.m29845d(((C5619a) t10).getName(), ((C5619a) t11).getName());
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> optionalHolder, AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment) {
                super(1);
                this.f20319e = optionalHolder;
                this.f20320i = appsOperatingThroughOutboundProxyFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AppsOperatingThroughOutboundProxyViewModel.Configuration configurationM1363a = this.f20319e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                List<AppsOperatingThroughOutboundProxyViewModel.AppGroupToShow> listM5958a = configurationM1363a.m5958a();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listM5958a) {
                    if (((AppsOperatingThroughOutboundProxyViewModel.AppGroupToShow) obj).getOperatingThroughOutboundProxyAllowed()) {
                        arrayList.add(obj);
                    }
                }
                AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment = this.f20320i;
                ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(arrayList, 10));
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    arrayList2.add(appsOperatingThroughOutboundProxyFragment.m20335S((AppsOperatingThroughOutboundProxyViewModel.AppGroupToShow) it.next(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList2, new a()));
                List<AppsOperatingThroughOutboundProxyViewModel.AppToShow> listM5959b = configurationM1363a.m5959b();
                ArrayList<AppsOperatingThroughOutboundProxyViewModel.AppToShow> arrayList3 = new ArrayList();
                for (Object obj2 : listM5959b) {
                    if (((AppsOperatingThroughOutboundProxyViewModel.AppToShow) obj2).getOperatingThroughOutboundProxyAllowed()) {
                        arrayList3.add(obj2);
                    }
                }
                AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment2 = this.f20320i;
                ArrayList arrayList4 = new ArrayList(Iterables2.m28635x(arrayList3, 10));
                for (AppsOperatingThroughOutboundProxyViewModel.AppToShow appToShow : arrayList3) {
                    arrayList4.add(new C5619a(appsOperatingThroughOutboundProxyFragment2, appToShow.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow.getApp().getPackageName(), appToShow.getApp().getUid(), appToShow.getTrafficRoutingEnabled(), new Holder(Boolean.valueOf(appToShow.getOperatingThroughOutboundProxyAllowed())), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList4, new C11307b()));
                List<AppsOperatingThroughOutboundProxyViewModel.AppGroupToShow> listM5958a2 = configurationM1363a.m5958a();
                ArrayList arrayList5 = new ArrayList();
                for (Object obj3 : listM5958a2) {
                    if (!((AppsOperatingThroughOutboundProxyViewModel.AppGroupToShow) obj3).getOperatingThroughOutboundProxyAllowed()) {
                        arrayList5.add(obj3);
                    }
                }
                AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment3 = this.f20320i;
                ArrayList arrayList6 = new ArrayList(Iterables2.m28635x(arrayList5, 10));
                Iterator it2 = arrayList5.iterator();
                while (it2.hasNext()) {
                    arrayList6.add(appsOperatingThroughOutboundProxyFragment3.m20335S((AppsOperatingThroughOutboundProxyViewModel.AppGroupToShow) it2.next(), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList6, new c()));
                List<AppsOperatingThroughOutboundProxyViewModel.AppToShow> listM5959b2 = configurationM1363a.m5959b();
                ArrayList<AppsOperatingThroughOutboundProxyViewModel.AppToShow> arrayList7 = new ArrayList();
                for (Object obj4 : listM5959b2) {
                    if (!((AppsOperatingThroughOutboundProxyViewModel.AppToShow) obj4).getOperatingThroughOutboundProxyAllowed()) {
                        arrayList7.add(obj4);
                    }
                }
                AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment4 = this.f20320i;
                ArrayList arrayList8 = new ArrayList(Iterables2.m28635x(arrayList7, 10));
                for (AppsOperatingThroughOutboundProxyViewModel.AppToShow appToShow2 : arrayList7) {
                    arrayList8.add(new C5619a(appsOperatingThroughOutboundProxyFragment4, appToShow2.getApp().getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), appToShow2.getApp().getPackageName(), appToShow2.getApp().getUid(), appToShow2.getTrafficRoutingEnabled(), new Holder(Boolean.valueOf(appToShow2.getOperatingThroughOutboundProxyAllowed())), configurationM1363a.getColorStrategy()));
                }
                entities.addAll(_Collections.m28185S0(arrayList8, new d()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$c */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20321e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$c$a */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<C5620b, String, Boolean> f20322e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function2<? super C5620b, ? super String, Boolean> function2) {
                    super(2);
                    this.f20322e = function2;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    C5620b c5620bM1363a;
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    boolean zBooleanValue = true;
                    if (filterWithNormalizedQuery instanceof C5619a) {
                        zBooleanValue = Strings2.m9014N(((C5619a) filterWithNormalizedQuery).getName(), query, true);
                    } else if (filterWithNormalizedQuery instanceof C5620b) {
                        zBooleanValue = this.f20322e.mo40893invoke(filterWithNormalizedQuery, query).booleanValue();
                    } else if (!(filterWithNormalizedQuery instanceof C5622d) || (c5620bM1363a = ((C5622d) filterWithNormalizedQuery).m20364i().m1363a()) == null || !this.f20322e.mo40893invoke(c5620bM1363a, query).booleanValue()) {
                        zBooleanValue = false;
                    }
                    return Boolean.valueOf(zBooleanValue);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$c$b */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f20323e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20384a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m20384a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;", "Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment;", "", "query", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/proxy/AppsOperatingThroughOutboundProxyFragment$b;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11308c extends Lambda implements Function2<C5620b, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final C11308c f20324e = new C11308c();

                public C11308c() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(C5620b c5620b, String query) {
                    Object next;
                    Intrinsics3.m34267g(c5620b, "$this$null");
                    Intrinsics3.m34267g(query, "query");
                    boolean z9 = true;
                    if (!Strings2.m9014N(c5620b.getName(), query, true)) {
                        Iterator<T> it = c5620b.m20351k().iterator();
                        do {
                            if (!it.hasNext()) {
                                next = null;
                                break;
                            }
                            next = it.next();
                        } while (!Strings2.m9014N(((C5622d) next).getName(), query, true));
                        if (next == null) {
                            z9 = false;
                        }
                    }
                    return Boolean.valueOf(z9);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment) {
                super(1);
                this.f20321e = appsOperatingThroughOutboundProxyFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20382a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, new a(C11308c.f20324e));
                search.m8672h(this.f20321e.new C5623e(), b.f20323e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m20382a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$d */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f20325e = new d();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$i$d$a */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F$a;", "Le7/E;", "a", "(LN4/F$a;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<CustomSettingsHandler.a, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f20326e = new a();

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m20387a(CustomSettingsHandler.a search) {
                    Intrinsics3.m34267g(search, "$this$search");
                    search.m8572c(PrimaryTransformStrategy.GetPrimary);
                    search.m8573d(true);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler.a aVar) {
                    m20387a(aVar);
                    return Unit.f31232a;
                }
            }

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20386a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8568i(PrimaryTransformStrategy.GetPrimary);
                customSettings.m8569j(true);
                customSettings.m8566g(a.f20326e);
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m20386a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5627i(OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> optionalHolder) {
            super(1);
            this.f20317i = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m20380a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8718q(a.f20318e);
            linearRecycler.m8719r(new b(this.f20317i, AppsOperatingThroughOutboundProxyFragment.this));
            ConstructLEIT constructLEIT = AppsOperatingThroughOutboundProxyFragment.this.searchView;
            if (constructLEIT == null) {
                Intrinsics3.m34284x("searchView");
                constructLEIT = null;
            }
            linearRecycler.m8727z(constructLEIT, new c(AppsOperatingThroughOutboundProxyFragment.this));
            linearRecycler.m8717p(d.f20325e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m20380a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$j */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5628j extends Lambda implements InterfaceC10177a<Unit> {
        public C5628j() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            TransitiveWarningHandler transitiveWarningHandler = AppsOperatingThroughOutboundProxyFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m105c();
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$k */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5629k extends Lambda implements InterfaceC10177a<Unit> {
        public C5629k() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsOperatingThroughOutboundProxyFragment.this.m20336V().m5946q(true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$l */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5630l extends Lambda implements InterfaceC10177a<Unit> {
        public C5630l() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            AppsOperatingThroughOutboundProxyFragment.this.m20330W();
            NavigationFragment.m14040p(AppsOperatingThroughOutboundProxyFragment.this, C7990f.f27975l5, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$m */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5631m extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> f20330e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5631m(OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> optionalHolder) {
            super(0);
            this.f20330e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            AppsOperatingThroughOutboundProxyViewModel.Configuration configurationM1363a;
            AppsOperatingThroughOutboundProxyViewModel.Configuration configurationM1363a2 = this.f20330e.m1363a();
            return Boolean.valueOf((configurationM1363a2 == null || configurationM1363a2.getOutboundProxyEnabled() || (configurationM1363a = this.f20330e.m1363a()) == null || configurationM1363a.getIntegrationEnabled()) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$n */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5632n extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$n$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20332e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$n$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11309a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20333e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$n$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11310a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20334e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DialogProgressAnimation f20335i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f20336j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$n$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11311a extends Lambda implements Function1<View, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11311a f20337e = new C11311a();

                        public C11311a() {
                            super(1);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: a */
                        public final void m20393a(View view) {
                            Intrinsics3.m34267g(view, "view");
                            ((Snack) new Snack(view).m14362r(C7996l.f28994Kq)).m14369y();
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(View view) {
                            m20393a(view);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11310a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                        super(0);
                        this.f20334e = appsOperatingThroughOutboundProxyFragment;
                        this.f20335i = dialogProgressAnimation;
                        this.f20336j = dialog;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f20334e.m20336V().m5938h();
                        this.f20335i.stop();
                        this.f20336j.dismiss();
                        FragmentExtensions3.m39304a(this.f20334e, AppsOperatingThroughOutboundProxyFragment.f20196w, C11311a.f20337e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11309a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment) {
                    super(1);
                    this.f20333e = appsOperatingThroughOutboundProxyFragment;
                }

                /* JADX INFO: renamed from: c */
                public static final void m20391c(AppsOperatingThroughOutboundProxyFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(progress, "progress");
                    progress.start();
                    this$0.m20329U().getBackground().mo34931d(new C11310a(this$0, progress, dialog));
                }

                /* JADX INFO: renamed from: b */
                public final void m20392b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f28740Eq);
                    final AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment = this.f20333e;
                    negative.m1757e(new DialogInterface.b() { // from class: a2.c
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AppsOperatingThroughOutboundProxyFragment.C5632n.a.C11309a.m20391c(appsOperatingThroughOutboundProxyFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20392b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment) {
                super(1);
                this.f20332e = appsOperatingThroughOutboundProxyFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20389a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11309a(this.f20332e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20389a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5632n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20388a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28826Gq);
            defaultDialog.m1281o().m1315g(C7996l.f28783Fq);
            defaultDialog.m1296A(new a(AppsOperatingThroughOutboundProxyFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20388a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o */
    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5633o extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o$a */
        /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20339e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11312a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20340e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11313a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AppsOperatingThroughOutboundProxyFragment f20341e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ DialogProgressAnimation f20342i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ Dialog f20343j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$o$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AppsOperatingThroughOutboundProxyFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11314a extends Lambda implements Function1<View, Unit> {

                        /* JADX INFO: renamed from: e */
                        public static final C11314a f20344e = new C11314a();

                        public C11314a() {
                            super(1);
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: a */
                        public final void m20399a(View view) {
                            Intrinsics3.m34267g(view, "view");
                            ((Snack) new Snack(view).m14362r(C7996l.f29036Lq)).m14369y();
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(View view) {
                            m20399a(view);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11313a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                        super(0);
                        this.f20341e = appsOperatingThroughOutboundProxyFragment;
                        this.f20342i = dialogProgressAnimation;
                        this.f20343j = dialog;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f20341e.m20336V().m5939i();
                        this.f20342i.stop();
                        this.f20343j.dismiss();
                        FragmentExtensions3.m39304a(this.f20341e, AppsOperatingThroughOutboundProxyFragment.f20196w, C11314a.f20344e);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11312a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment) {
                    super(1);
                    this.f20340e = appsOperatingThroughOutboundProxyFragment;
                }

                /* JADX INFO: Access modifiers changed from: private */
                /* JADX INFO: renamed from: c */
                public static final void m20397c(AppsOperatingThroughOutboundProxyFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(progress, "progress");
                    progress.start();
                    this$0.m20329U().getBackground().mo34931d(new C11313a(this$0, progress, dialog));
                }

                /* JADX INFO: renamed from: b */
                public final void m20398b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f28868Hq);
                    final AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment = this.f20340e;
                    positive.m1757e(new DialogInterface.b() { // from class: a2.d
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AppsOperatingThroughOutboundProxyFragment.C5633o.a.C11312a.m20397c(appsOperatingThroughOutboundProxyFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m20398b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AppsOperatingThroughOutboundProxyFragment appsOperatingThroughOutboundProxyFragment) {
                super(1);
                this.f20339e = appsOperatingThroughOutboundProxyFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20395a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new C11312a(this.f20339e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m20395a(buttons3);
                return Unit.f31232a;
            }
        }

        public C5633o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20394a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f28952Jq);
            defaultDialog.m1281o().m1315g(C7996l.f28910Iq);
            defaultDialog.m1296A(new a(AppsOperatingThroughOutboundProxyFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20394a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$p */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5634p extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20345e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5634p(String str) {
            super(0);
            this.f20345e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f20345e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$q */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5635q extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20346e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5635q(String str) {
            super(0);
            this.f20346e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f20346e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$r */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5636r extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20347e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5636r(String str) {
            super(0);
            this.f20347e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20347e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5637s extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20348e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5637s(Fragment fragment) {
            super(0);
            this.f20348e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20348e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5638t extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20349e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5638t(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20349e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20349e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$u */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5639u extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20350e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5639u(Lazy5 lazy5) {
            super(0);
            this.f20350e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20350e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.proxy.AppsOperatingThroughOutboundProxyFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5640v extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20351e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20352i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5640v(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20351e = interfaceC10177a;
            this.f20352i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20351e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20352i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AppsOperatingThroughOutboundProxyFragment() {
        C5636r c5636r = new C5636r(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5638t(new C5637s(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AppsOperatingThroughOutboundProxyViewModel.class), new C5639u(lazy5M27661a), new C5640v(null, lazy5M27661a), c5636r);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C5634p(null));
        this.threading = LazyJVM.m27662b(new C5635q(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final MemCache<String, Icon> m20328T() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final Threading m20329U() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m20330W() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recyclerView");
            recyclerView = null;
        }
        RecyclerView.LayoutManager layoutManager = recyclerView.getLayoutManager();
        savedStateHandle.set("recent_list_state", layoutManager != null ? layoutManager.onSaveInstanceState() : null);
    }

    /* JADX INFO: renamed from: X */
    private final void m20331X(View option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28478c, new C5626h(option));
        option.setOnClickListener(new View.OnClickListener() { // from class: a2.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AppsOperatingThroughOutboundProxyFragment.m20332Y(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: Y */
    public static final void m20332Y(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final RecyclerAssistant m20333Z(OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> holder) {
        RecyclerView recyclerView = this.recyclerView;
        if (recyclerView == null) {
            Intrinsics3.m34284x("recyclerView");
            recyclerView = null;
        }
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5627i(holder), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final void m20334a0(OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration> configurationHolder) {
        Context context = getContext();
        if (context == null) {
            return;
        }
        C5628j c5628j = new C5628j();
        if (this.transitiveWarningHandler != null) {
            c5628j.invoke();
            return;
        }
        int i10 = C7996l.f29120Nq;
        RecyclerView recyclerView = null;
        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
        if (spannedFromHtml == null) {
            c5628j.invoke();
            return;
        }
        List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, context.getText(C7996l.f29078Mq), (InterfaceC10177a) new C5629k(), (InterfaceC10177a) new C5630l(), (InterfaceC10177a) new C5631m(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null));
        RecyclerView recyclerView2 = this.recyclerView;
        if (recyclerView2 == null) {
            Intrinsics3.m34284x("recyclerView");
        } else {
            recyclerView = recyclerView2;
        }
        this.transitiveWarningHandler = new TransitiveWarningHandler(recyclerView, listM28616e);
        c5628j.invoke();
    }

    /* JADX INFO: renamed from: S */
    public final C5620b m20335S(AppsOperatingThroughOutboundProxyViewModel.AppGroupToShow groupToShow, ColorStrategy colorStrategy) {
        String strM40389c;
        String strM28726a = AppExtensions.m28726a(groupToShow.m5950a(), getContext());
        Context context = getContext();
        if (context == null || (strM40389c = StringExtensions4.m40389c(context, C7994j.f28509c, groupToShow.m5950a().size(), 0, Integer.valueOf(groupToShow.m5950a().size()))) == null) {
            strM40389c = "";
        }
        String str = strM40389c;
        OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
        List<AppsProvider.d> listM5950a = groupToShow.m5950a();
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5950a, 10));
        for (AppsProvider.d dVar : listM5950a) {
            arrayList.add(new C5622d(this, dVar.getCh.qos.logback.core.joran.action.Action.NAME_ATTRIBUTE java.lang.String(), dVar.getPackageName(), dVar.getUid(), optionalHolder, colorStrategy));
        }
        C5620b c5620b = new C5620b(this, groupToShow.getUid(), strM28726a, str, groupToShow.getTrafficRoutingEnabled(), new Holder(Boolean.valueOf(groupToShow.getOperatingThroughOutboundProxyAllowed())), arrayList, new Holder(Boolean.FALSE), colorStrategy);
        optionalHolder.m1367e(c5620b);
        return c5620b;
    }

    /* JADX INFO: renamed from: V */
    public final AppsOperatingThroughOutboundProxyViewModel m20336V() {
        return (AppsOperatingThroughOutboundProxyViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: b0 */
    public final void m20337b0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Disable 'Process through outbound proxy' for all apps", null, sourceView, new C5632n(), 4, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m20338c0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Enable 'Process through outbound proxy' for all apps", null, sourceView, new C5633o(), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28429t1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.recyclerAssistant = null;
        super.onDestroyView();
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m104b();
        }
        this.transitiveWarningHandler = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        CollapsingView collapsingView;
        super.onPause();
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
            return;
        }
        View view = getView();
        savedStateHandle.set("is_collapsing_view_collapsed", Boolean.valueOf((view == null || (collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2)) == null) ? false : collapsingView.m24229o()));
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        ConstructLEIT constructLEIT;
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        Parcelable parcelable = (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) ? null : (Parcelable) savedStateHandle.get("recent_list_state");
        View viewFindViewById2 = view.findViewById(C7990f.f28132z8);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        this.searchView = (ConstructLEIT) viewFindViewById2;
        View viewFindViewById3 = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        this.recyclerView = (RecyclerView) viewFindViewById3;
        View viewFindViewById4 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById4, "findViewById(...)");
        this.progress = (AnimationView) viewFindViewById4;
        View viewFindViewById5 = view.findViewById(C7990f.f27797V5);
        Intrinsics3.m34266f(viewFindViewById5, "findViewById(...)");
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ViewGroup viewGroup = (ViewGroup) view.findViewById(C7990f.f28099w8);
        View viewFindViewById6 = view.findViewById(C7990f.f27944i7);
        viewFindViewById6.setEnabled(false);
        Intrinsics3.m34264d(viewFindViewById6);
        m20331X(viewFindViewById6);
        RealTimeLiveData<OptionalHolder<AppsOperatingThroughOutboundProxyViewModel.Configuration>> realTimeLiveDataM5940j = m20336V().m5940j();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5940j.observe(viewLifecycleOwner, new C5625g(new C5624f((ImageView) viewFindViewById5, this, viewGroup, viewFindViewById6, collapsingView, view, parcelable, constructLEIT2)));
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT3 = this.searchView;
        if (constructLEIT3 == null) {
            Intrinsics3.m34284x("searchView");
            constructLEIT = null;
        } else {
            constructLEIT = constructLEIT3;
        }
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT, constructLEIT2, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f28099w8), Integer.valueOf(C7990f.f27990m9)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        m20336V().m5941k();
    }

    @Override // p255Z4.NavigationFragment
    /* JADX INFO: renamed from: v */
    public boolean mo14048v() {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        if (navControllerM23994c != null && (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) != null && (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) != null) {
            savedStateHandle.remove("recent_list_state");
            savedStateHandle.remove("is_collapsing_view_collapsed");
        }
        ConstructLEIT constructLEIT = this.searchView;
        if (constructLEIT == null) {
            Intrinsics3.m34284x("searchView");
            constructLEIT = null;
        }
        if (Intrinsics3.m34262b(constructLEIT.m24362t(), Boolean.TRUE)) {
            return true;
        }
        return super.mo14048v();
    }
}
