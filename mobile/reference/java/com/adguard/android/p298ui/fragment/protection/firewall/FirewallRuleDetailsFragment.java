package com.adguard.android.p298ui.fragment.protection.firewall;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.LayoutRes;
import androidx.annotation.StringRes;
import androidx.core.app.NotificationCompat;
import androidx.core.text.HtmlCompat;
import androidx.core.view.ViewGroup2;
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
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.firewall.FirewallRuleDetailsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.skydoves.balloon.Balloon;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p008A7.KFunction;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p046E5.Icon;
import p070H.CustomFirewallRuleBundle;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p129M8.Sequence2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7988d;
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
import p334f7._Collections;
import p337g.AppExtensions;
import p343g5.Clipboard;
import p343g5.RealTimeLiveData;
import p362i2.FirewallIconsState;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p538y3.DimensionExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p554I2.FirewallRuleDetailsViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1384v;
import p557N4.C1386x;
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
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000Ê\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u0000 {2\u00020\u00012\u00020\u0002:#|}~\u007f\u0080\u0001\u0081\u0001\u0082\u0001\u0083\u0001\u0084\u0001\u0085\u0001\u0086\u0001\u0087\u0001ahlptx{\u0088\u0001\u0089\u0001\u008a\u0001\u008b\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J%\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0002¢\u0006\u0004\b\u000b\u0010\fJ%\u0010\u0010\u001a\u00020\u000f2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u0018\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u00162\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\u0006\u0010\u0015\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00170\u00162\u0006\u0010\u0012\u001a\u00020\r2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ%\u0010 \u001a\u00020\u000f2\f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00162\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b \u0010!J\u001f\u0010&\u001a\u00020%2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\b&\u0010'JQ\u00100\u001a\u00020%2\u0006\u0010)\u001a\u00020(2\b\u0010*\u001a\u0004\u0018\u00010(2\u0006\u0010+\u001a\u00020(2\b\b\u0001\u0010,\u001a\u00020\r2\b\b\u0001\u0010-\u001a\u00020\r2\b\b\u0001\u0010.\u001a\u00020\r2\b\b\u0001\u0010/\u001a\u00020\rH\u0002¢\u0006\u0004\b0\u00101J\u001f\u00104\u001a\u00020\u000f2\u0006\u00102\u001a\u00020\u001e2\u0006\u00103\u001a\u00020%H\u0002¢\u0006\u0004\b4\u00105J\u000f\u00106\u001a\u00020\u000fH\u0002¢\u0006\u0004\b6\u0010\u0004J\u0019\u00107\u001a\u00020(2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b7\u00108J\u0019\u00109\u001a\u00020(2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013H\u0002¢\u0006\u0004\b9\u00108J\u001f\u0010;\u001a\u00020\u000f2\u0006\u0010:\u001a\u00020%2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b;\u0010<J\u0017\u0010=\u001a\u00020\u000f2\u0006\u0010\u001f\u001a\u00020\u001eH\u0002¢\u0006\u0004\b=\u0010>J7\u0010C\u001a\u00060?j\u0002`@*\u00060?j\u0002`@2\b\b\u0001\u0010A\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010\r2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bC\u0010DJ7\u0010E\u001a\u00060?j\u0002`@*\u00060?j\u0002`@2\b\b\u0001\u0010A\u001a\u00020\r2\b\u0010B\u001a\u0004\u0018\u00010%2\u0006\u0010$\u001a\u00020#H\u0002¢\u0006\u0004\bE\u0010FJ\u0017\u0010I\u001a\u00020\r2\u0006\u0010H\u001a\u00020GH\u0003¢\u0006\u0004\bI\u0010JJ\u0017\u0010K\u001a\u00020\r2\u0006\u0010H\u001a\u00020GH\u0003¢\u0006\u0004\bK\u0010JJ\u0017\u0010L\u001a\u00020\r2\u0006\u0010H\u001a\u00020GH\u0003¢\u0006\u0004\bL\u0010JJ\u0017\u0010M\u001a\u00020\r2\u0006\u0010H\u001a\u00020GH\u0003¢\u0006\u0004\bM\u0010JJ\u0017\u0010N\u001a\u00020\r2\u0006\u0010H\u001a\u00020GH\u0003¢\u0006\u0004\bN\u0010JJ-\u0010U\u001a\u0004\u0018\u00010\u001e2\u0006\u0010P\u001a\u00020O2\b\u0010R\u001a\u0004\u0018\u00010Q2\b\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bU\u0010VJ!\u0010X\u001a\u00020\u000f2\u0006\u0010W\u001a\u00020\u001e2\b\u0010T\u001a\u0004\u0018\u00010SH\u0016¢\u0006\u0004\bX\u0010YJ\u000f\u0010[\u001a\u00020ZH\u0016¢\u0006\u0004\b[\u0010\\J\u000f\u0010]\u001a\u00020\u000fH\u0016¢\u0006\u0004\b]\u0010\u0004J\u000f\u0010^\u001a\u00020\u000fH\u0016¢\u0006\u0004\b^\u0010\u0004J\u000f\u0010_\u001a\u00020\u000fH\u0016¢\u0006\u0004\b_\u0010\u0004R\u001b\u0010e\u001a\u00020`8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\ba\u0010b\u001a\u0004\bc\u0010dR'\u0010k\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020g0f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bh\u0010b\u001a\u0004\bi\u0010jR\u0018\u0010n\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bl\u0010mR\u001e\u0010r\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010o8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bp\u0010qR\u0018\u0010v\u001a\u0004\u0018\u00010s8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010z\u001a\u0004\u0018\u00010w8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bx\u0010y¨\u0006\u008c\u0001"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "LP1/j;", "LB2/a;", "<init>", "()V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/E$c;", "configurationHolder", "LN4/Q;", "v0", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "", "appUid", "Le7/E;", "w0", "(LC5/b;I)V", "uid", "LH/u;", "customFirewallRule", "configuration", "", "LN4/S;", "m0", "(ILH/u;LI2/E$c;)Ljava/util/List;", "n0", "(ILH/u;)Ljava/util/List;", "LI2/E$a;", "appInfos", "Landroid/view/View;", "sourceView", "y0", "(Ljava/util/List;Landroid/view/View;)V", "appInfo", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "o0", "(LI2/E$a;Landroid/content/Context;)Ljava/lang/String;", "", "trafficFilteringAllowed", "trafficFilteringAllowedByCustomRule", "trafficFilteringAllowedByGlobalRule", "trafficFilteringAllowedByCustomRuleDescription", "trafficFilteringAllowedByGlobalRuleDescription", "trafficFilteringBlockedByCustomRuleDescription", "trafficFilteringBlockedByGlobalRuleDescription", "r0", "(ZLjava/lang/Boolean;ZIIII)Ljava/lang/String;", "anchor", "message", "x0", "(Landroid/view/View;Ljava/lang/String;)V", "e0", "u0", "(LH/u;)Z", "t0", "privacyUrl", "z0", "(Ljava/lang/String;Landroid/view/View;)V", "A0", "(Landroid/view/View;)V", "Ljava/lang/StringBuilder;", "Lkotlin/text/StringBuilder;", "titleId", "value", "f0", "(Ljava/lang/StringBuilder;ILjava/lang/Integer;Landroid/content/Context;)Ljava/lang/StringBuilder;", "g0", "(Ljava/lang/StringBuilder;ILjava/lang/String;Landroid/content/Context;)Ljava/lang/StringBuilder;", "Li2/j;", "iconState", "k0", "(Li2/j;)I", "h0", "l0", "i0", "j0", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "p0", "()Lz/e;", "onDestroyView", "onResume", "onPause", "LI2/E;", "m", "Le7/g;", "s0", "()LI2/E;", "vm", "Lx5/n;", "LE5/b;", "n", "q0", "()Lx5/n;", "iconCache", "o", "LN4/Q;", "recyclerAssistant", "Lkotlin/Function0;", "p", "Lt7/a;", "showAppsListInGroup", "LA2/b;", "q", "LA2/b;", "transitiveWarningHandler", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$c;", "r", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$c;", "currentlyShownBalloon", "s", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", IntegerTokenConverter.CONVERTER_KEY, "j", "k", "l", "u", "v", "w", "x", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallRuleDetailsFragment extends BackButtonTelemetryTrackingFragment implements RelatedToUsageAccess {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public InterfaceC10177a<Unit> showAppsListInGroup;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public BalloonBundle currentlyShownBalloon;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6187A extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ RecyclerView f22418i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ OptionalHolder<FirewallRuleDetailsViewModel.c> f22419j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22420e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m21889a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(Collections4.m28627p(Reflection.m34216b(C6201a.class), Reflection.m34216b(C6211k.class), Reflection.m34216b(C6209i.class), Reflection.m34216b(C6202b.class), Reflection.m34216b(C6219s.class), Reflection.m34216b(C6218r.class), Reflection.m34216b(C6214n.class)));
                divider.getHideBetweenTypes().m8759g(CollectionsJVM.m28616e(Tuples3.m27680a(Reflection.m34216b(C6218r.class), Reflection.m34216b(C6212l.class))));
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C6219s.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m21889a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22421e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ RecyclerView f22422i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b$a */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22423e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ RecyclerView f22424i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11434a extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11434a f22425e = new C11434a();

                    public C11434a() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf(swipeIf instanceof InterfaceC6217q);
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$b$a$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11435b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FirewallRuleDetailsFragment f22426e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ RecyclerView f22427i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11435b(FirewallRuleDetailsFragment firewallRuleDetailsFragment, RecyclerView recyclerView) {
                        super(1);
                        this.f22426e = firewallRuleDetailsFragment;
                        this.f22427i = recyclerView;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21893a(AbstractC1350S<?> action) {
                        Intrinsics3.m34267g(action, "$this$action");
                        if (action instanceof C6222v) {
                            FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this.f22426e.m21882s0();
                            Context context = this.f22427i.getContext();
                            Intrinsics3.m34266f(context, "getContext(...)");
                            firewallRuleDetailsViewModelM21882s0.m4791t(context, ((C6222v) action).getUid(), null);
                            return;
                        }
                        if (action instanceof C6205e) {
                            FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s1 = this.f22426e.m21882s0();
                            Context context2 = this.f22427i.getContext();
                            Intrinsics3.m34266f(context2, "getContext(...)");
                            firewallRuleDetailsViewModelM21882s1.m4785n(context2, ((C6205e) action).getUid(), null);
                            return;
                        }
                        if (action instanceof C6224x) {
                            FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s2 = this.f22426e.m21882s0();
                            Context context3 = this.f22427i.getContext();
                            Intrinsics3.m34266f(context3, "getContext(...)");
                            firewallRuleDetailsViewModelM21882s2.m4792u(context3, ((C6224x) action).getUid(), null);
                            return;
                        }
                        if (action instanceof C6207g) {
                            FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s3 = this.f22426e.m21882s0();
                            Context context4 = this.f22427i.getContext();
                            Intrinsics3.m34266f(context4, "getContext(...)");
                            firewallRuleDetailsViewModelM21882s3.m4786o(context4, ((C6207g) action).getUid(), null);
                            return;
                        }
                        if (action instanceof C6216p) {
                            FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s4 = this.f22426e.m21882s0();
                            Context context5 = this.f22427i.getContext();
                            Intrinsics3.m34266f(context5, "getContext(...)");
                            firewallRuleDetailsViewModelM21882s4.m4790s(context5, ((C6216p) action).getUid(), null);
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21893a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, RecyclerView recyclerView) {
                    super(1);
                    this.f22423e = firewallRuleDetailsFragment;
                    this.f22424i = recyclerView;
                }

                /* JADX INFO: renamed from: a */
                public final void m21891a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    remove.m8751i(C11434a.f22425e);
                    remove.m8743a(new C11435b(this.f22423e, this.f22424i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m21891a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FirewallRuleDetailsFragment firewallRuleDetailsFragment, RecyclerView recyclerView) {
                super(1);
                this.f22421e = firewallRuleDetailsFragment;
                this.f22422i = recyclerView;
            }

            /* JADX INFO: renamed from: a */
            public final void m21890a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                onSwipe.m8758c(SwipeHandlers2.Both, new a(this.f22421e, this.f22422i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m21890a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$A$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<FirewallRuleDetailsViewModel.c> f22428e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsFragment f22429i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(OptionalHolder<FirewallRuleDetailsViewModel.c> optionalHolder, FirewallRuleDetailsFragment firewallRuleDetailsFragment) {
                super(1);
                this.f22428e = optionalHolder;
                this.f22429i = firewallRuleDetailsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                FirewallRuleDetailsViewModel.c cVarM1363a = this.f22428e.m1363a();
                if (cVarM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f22429i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                C6201a c6201a = new C6201a(this.f22429i, cVarM1363a);
                if (cVarM1363a instanceof FirewallRuleDetailsViewModel.c.b) {
                    FragmentExtensions.m23993b(this.f22429i, false, null, 3, null);
                    return;
                }
                if (cVarM1363a instanceof FirewallRuleDetailsViewModel.c.C10905c) {
                    boolean zM21884u0 = this.f22429i.m21884u0(cVarM1363a.getCustomFirewallRule());
                    boolean zM21883t0 = this.f22429i.m21883t0(cVarM1363a.getCustomFirewallRule());
                    FirewallRuleDetailsViewModel.c.C10905c c10905c = (FirewallRuleDetailsViewModel.c.C10905c) cVarM1363a;
                    entities.add(new C6211k(this.f22429i, cVarM1363a.getUid(), c10905c.getAppInfo(), c10905c.getPackageName(), c10905c.getAppName(), cVarM1363a.getColorStrategy()));
                    entities.add(c6201a);
                    entities.add(this.f22429i.new C6219s(C7996l.f29644a9, Integer.valueOf(C7996l.f29601Z8), zM21884u0));
                    if (!zM21884u0) {
                        entities.add(this.f22429i.new C6214n());
                    }
                    entities.addAll(this.f22429i.m21877m0(cVarM1363a.getUid(), cVarM1363a.getCustomFirewallRule(), cVarM1363a));
                    if (!zM21883t0) {
                        entities.add(new C6219s(this.f22429i, C7996l.f29815e9, null, false, 6, null));
                    }
                    entities.addAll(this.f22429i.m21878n0(cVarM1363a.getUid(), cVarM1363a.getCustomFirewallRule()));
                    return;
                }
                if (cVarM1363a instanceof FirewallRuleDetailsViewModel.c.a) {
                    boolean zM21884u1 = this.f22429i.m21884u0(cVarM1363a.getCustomFirewallRule());
                    boolean zM21883t1 = this.f22429i.m21883t0(cVarM1363a.getCustomFirewallRule());
                    OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
                    int uid = cVarM1363a.getUid();
                    Context context = this.f22429i.getContext();
                    FirewallRuleDetailsViewModel.c.a aVar = (FirewallRuleDetailsViewModel.c.a) cVarM1363a;
                    List<Tuples<String, String>> listM4815q = aVar.m4815q();
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM4815q, 10));
                    Iterator<T> it = listM4815q.iterator();
                    while (it.hasNext()) {
                        arrayList.add((String) ((Tuples) it.next()).m27667d());
                    }
                    entities.add(new C6209i(this.f22429i, cVarM1363a.getUid(), aVar.m4814p(), (String) ((Tuples) _Collections.m28214l0(aVar.m4815q())).m27666c(), AppExtensions.m28727b(uid, context, arrayList), cVarM1363a.getColorStrategy()));
                    entities.add(c6201a);
                    FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22429i;
                    List<Tuples<String, String>> listM4815q2 = aVar.m4815q();
                    FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.f22429i;
                    ArrayList arrayList2 = new ArrayList(Iterables2.m28635x(listM4815q2, 10));
                    for (Iterator it2 = listM4815q2.iterator(); it2.hasNext(); it2 = it2) {
                        Tuples tuples = (Tuples) it2.next();
                        arrayList2.add(new C6212l(firewallRuleDetailsFragment2, (String) tuples.m27666c(), (String) tuples.m27667d(), optionalHolder, cVarM1363a.getColorStrategy()));
                    }
                    C6202b c6202b = new C6202b(firewallRuleDetailsFragment, arrayList2, new Holder(Boolean.FALSE));
                    optionalHolder.m1367e(c6202b);
                    entities.add(c6202b);
                    entities.add(this.f22429i.new C6219s(C7996l.f29644a9, Integer.valueOf(C7996l.f29601Z8), zM21884u1));
                    if (!zM21884u1) {
                        entities.add(this.f22429i.new C6214n());
                    }
                    entities.addAll(this.f22429i.m21877m0(cVarM1363a.getUid(), cVarM1363a.getCustomFirewallRule(), cVarM1363a));
                    if (!zM21883t1) {
                        entities.add(new C6219s(this.f22429i, C7996l.f29815e9, null, false, 6, null));
                    }
                    entities.addAll(this.f22429i.m21878n0(cVarM1363a.getUid(), cVarM1363a.getCustomFirewallRule()));
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6187A(RecyclerView recyclerView, OptionalHolder<FirewallRuleDetailsViewModel.c> optionalHolder) {
            super(1);
            this.f22418i = recyclerView;
            this.f22419j = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m21888a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8718q(a.f22420e);
            linearRecycler.m8723v(new b(FirewallRuleDetailsFragment.this, this.f22418i));
            linearRecycler.m8719r(new c(this.f22419j, FirewallRuleDetailsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21888a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$B */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6188B extends FunctionReferenceImpl implements InterfaceC10177a<FirewallRuleDetailsViewModel.c> {
        public C6188B(Object obj) {
            super(0, obj, OptionalHolder.class, "get", "get()Ljava/lang/Object;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FirewallRuleDetailsViewModel.c invoke() {
            return (FirewallRuleDetailsViewModel.c) ((OptionalHolder) this.receiver).m1363a();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$C */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6189C extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ KFunction<FirewallRuleDetailsViewModel.c> f22431i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f22432j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ int f22433k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6189C(KFunction<? extends FirewallRuleDetailsViewModel.c> kFunction, Context context, int i10) {
            super(1);
            this.f22431i = kFunction;
            this.f22432j = context;
            this.f22433k = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m21895a(View it) {
            Intrinsics3.m34267g(it, "it");
            TransitiveWarningHandler transitiveWarningHandler = FirewallRuleDetailsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m104b();
            }
            FirewallRuleDetailsFragment.this.transitiveWarningHandler = null;
            FirewallRuleDetailsViewModel.c cVar = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22431i).invoke();
            if (cVar != null) {
                FirewallRuleDetailsFragment firewallRuleDetailsFragment = FirewallRuleDetailsFragment.this;
                Context context = this.f22432j;
                int i10 = this.f22433k;
                if (!cVar.getCustomFirewallRulesEnabled()) {
                    firewallRuleDetailsFragment.m21882s0().m4787p(context, i10);
                    return;
                }
                if (!cVar.getUsageAccessGiven()) {
                    firewallRuleDetailsFragment.m21873z0(cVar.getPrivacyUrl(), it);
                } else if (!cVar.getFirewallProtectionEnabled()) {
                    firewallRuleDetailsFragment.m21882s0().m4789r(context, i10);
                } else {
                    if (cVar.getTrafficRoutingEnabled()) {
                        return;
                    }
                    firewallRuleDetailsFragment.m21882s0().m4788q(context, i10);
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21895a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$D */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6190D extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<FirewallRuleDetailsViewModel.c> f22434e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallRuleDetailsFragment f22435i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ int f22436j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6190D(KFunction<? extends FirewallRuleDetailsViewModel.c> kFunction, FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
            super(1);
            this.f22434e = kFunction;
            this.f22435i = firewallRuleDetailsFragment;
            this.f22436j = i10;
        }

        /* JADX INFO: renamed from: a */
        public final void m21896a(View it) {
            FirewallRuleDetailsViewModel.c cVar;
            Intrinsics3.m34267g(it, "it");
            FirewallRuleDetailsViewModel.c cVar2 = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22434e).invoke();
            if (cVar2 == null || !cVar2.getCustomFirewallRulesEnabled()) {
                this.f22435i.m14045o(C7990f.f27697M4, BundleExtensions.m39803i(new Bundle(), this.f22435i.mo9433c()));
                return;
            }
            FirewallRuleDetailsViewModel.c cVar3 = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22434e).invoke();
            if (cVar3 == null || !cVar3.getUsageAccessGiven() || (cVar = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22434e).invoke()) == null || !cVar.getFirewallProtectionEnabled()) {
                this.f22435i.m14045o(C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), this.f22435i.mo9433c()));
                return;
            }
            FirewallRuleDetailsViewModel.c cVar4 = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22434e).invoke();
            if (cVar4 != null && cVar4.getTrafficRoutingEnabled()) {
                this.f22435i.m14045o(C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), this.f22435i.mo9433c()));
                return;
            }
            FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22435i;
            int i10 = C7990f.f28068u;
            Bundle bundle = new Bundle();
            int i11 = this.f22436j;
            FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.f22435i;
            bundle.putInt("uid", i11);
            BundleExtensions.m39803i(bundle, firewallRuleDetailsFragment2.mo9433c());
            Unit unit = Unit.f31232a;
            firewallRuleDetailsFragment.m14045o(i10, bundle);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21896a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$E */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6191E extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<FirewallRuleDetailsViewModel.c> f22437e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6191E(KFunction<? extends FirewallRuleDetailsViewModel.c> kFunction) {
            super(0);
            this.f22437e = kFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            FirewallRuleDetailsViewModel.c cVar;
            FirewallRuleDetailsViewModel.c cVar2;
            FirewallRuleDetailsViewModel.c cVar3;
            FirewallRuleDetailsViewModel.c cVar4 = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22437e).invoke();
            boolean z9 = true;
            if (cVar4 != null && cVar4.getCustomFirewallRulesEnabled() && (cVar = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22437e).invoke()) != null && cVar.getUsageAccessGiven() && (cVar2 = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22437e).invoke()) != null && cVar2.getFirewallProtectionEnabled() && (cVar3 = (FirewallRuleDetailsViewModel.c) ((InterfaceC10177a) this.f22437e).invoke()) != null && cVar3.getTrafficRoutingEnabled()) {
                z9 = false;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6192F extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ List<FirewallRuleDetailsViewModel.AppInfo> f22438e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallRuleDetailsFragment f22439i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Ref4<String> f22440j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FragmentActivity f22441k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LC4/e;", "Ly4/b;", "Le7/E;", "a", "(LC4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<MessageViewPackager<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<FirewallRuleDetailsViewModel.AppInfo> f22442e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsFragment f22443i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<String> f22444j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11436a extends Lambda implements Function1<Context, CharSequence> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ List<FirewallRuleDetailsViewModel.AppInfo> f22445e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FirewallRuleDetailsFragment f22446i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<String> f22447j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/E$a;", "it", "", "a", "(LI2/E$a;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11437a extends Lambda implements Function1<FirewallRuleDetailsViewModel.AppInfo, CharSequence> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FirewallRuleDetailsFragment f22448e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Context f22449i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11437a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, Context context) {
                        super(1);
                        this.f22448e = firewallRuleDetailsFragment;
                        this.f22449i = context;
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final CharSequence invoke(FirewallRuleDetailsViewModel.AppInfo it) {
                        Intrinsics3.m34267g(it, "it");
                        return this.f22448e.m21879o0(it, this.f22449i);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11436a(List<FirewallRuleDetailsViewModel.AppInfo> list, FirewallRuleDetailsFragment firewallRuleDetailsFragment, Ref4<String> ref4) {
                    super(1);
                    this.f22445e = list;
                    this.f22446i = firewallRuleDetailsFragment;
                    this.f22447j = ref4;
                }

                /* JADX WARN: Type inference failed for: r11v1, types: [T, java.lang.CharSequence, java.lang.String] */
                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final CharSequence invoke(Context context) {
                    Intrinsics3.m34267g(context, "$this$null");
                    ?? M28223u0 = _Collections.m28223u0(this.f22445e, "\n\n", null, null, 0, null, new C11437a(this.f22446i, context), 30, null);
                    this.f22447j.f36707e = M28223u0;
                    return M28223u0;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(List<FirewallRuleDetailsViewModel.AppInfo> list, FirewallRuleDetailsFragment firewallRuleDetailsFragment, Ref4<String> ref4) {
                super(1);
                this.f22442e = list;
                this.f22443i = firewallRuleDetailsFragment;
                this.f22444j = ref4;
            }

            /* JADX INFO: renamed from: a */
            public final void m21898a(MessageViewPackager<Dialog> invoke) {
                Intrinsics3.m34267g(invoke, "$this$invoke");
                invoke.getText().m29806j(new C11436a(this.f22442e, this.f22443i, this.f22444j));
                invoke.m1312g(4);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(MessageViewPackager<Dialog> messageViewPackager) {
                m21898a(messageViewPackager);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22450e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f22451i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref4<String> f22452j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$F$b$a */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22453e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ FragmentActivity f22454i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Ref4<String> f22455j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FragmentActivity fragmentActivity, Ref4<String> ref4) {
                    super(1);
                    this.f22453e = firewallRuleDetailsFragment;
                    this.f22454i = fragmentActivity;
                    this.f22455j = ref4;
                }

                /* JADX INFO: renamed from: c */
                public static final void m21903c(FirewallRuleDetailsFragment this$0, FragmentActivity activity, Ref4 technicalInformation, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(activity, "$activity");
                    Intrinsics3.m34267g(technicalInformation, "$technicalInformation");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    View view = this$0.getView();
                    if (view != null) {
                        Clipboard.m28999b(Clipboard.f32337a, activity, view, (CharSequence) technicalInformation.f36707e, 0, 8, null);
                        new Snack(view).m14362r(C7996l.f28600Bf);
                        dialog.dismiss();
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m21904b(Buttons2 neutral) {
                    Intrinsics3.m34267g(neutral, "$this$neutral");
                    neutral.getText().m29804h(C7996l.f29594Z1);
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22453e;
                    final FragmentActivity fragmentActivity = this.f22454i;
                    final Ref4<String> ref4 = this.f22455j;
                    neutral.m1757e(new DialogInterface.b() { // from class: i2.B
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            FirewallRuleDetailsFragment.C6192F.b.a.m21903c(firewallRuleDetailsFragment, fragmentActivity, ref4, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m21904b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FragmentActivity fragmentActivity, Ref4<String> ref4) {
                super(1);
                this.f22450e = firewallRuleDetailsFragment;
                this.f22451i = fragmentActivity;
                this.f22452j = ref4;
            }

            /* JADX INFO: renamed from: a */
            public final void m21901a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1770o(new a(this.f22450e, this.f22451i, this.f22452j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m21901a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6192F(List<FirewallRuleDetailsViewModel.AppInfo> list, FirewallRuleDetailsFragment firewallRuleDetailsFragment, Ref4<String> ref4, FragmentActivity fragmentActivity) {
            super(1);
            this.f22438e = list;
            this.f22439i = firewallRuleDetailsFragment;
            this.f22440j = ref4;
            this.f22441k = fragmentActivity;
        }

        /* JADX INFO: renamed from: a */
        public final void m21897a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30287p9);
            defaultDialog.m1281o().m1318j(new a(this.f22438e, this.f22439i, this.f22440j));
            defaultDialog.m1296A(new b(this.f22439i, this.f22441k, this.f22440j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21897a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$G */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6193G extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22457i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6193G(View view) {
            super(0);
            this.f22457i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsFragment.this.m21836A0(this.f22457i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$H */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6194H extends Lambda implements InterfaceC10177a<Unit> {
        public C6194H() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallRuleDetailsFragment.this.m21882s0().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, FirewallRuleDetailsFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$I */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6195I extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22459e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6195I(String str) {
            super(0);
            this.f22459e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f22459e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$J */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6196J extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22460e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6196J(String str) {
            super(0);
            this.f22460e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22460e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$K */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6197K extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22461e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6197K(Fragment fragment) {
            super(0);
            this.f22461e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22461e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$L */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6198L extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22462e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6198L(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22462e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22462e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$M */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6199M extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22463e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6199M(Lazy5 lazy5) {
            super(0);
            this.f22463e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22463e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$N */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6200N extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22464e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22465i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6200N(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22464e = interfaceC10177a;
            this.f22465i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22464e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22465i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "LI2/E$c;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;LI2/E$c;)V", "g", "LI2/E$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6201a extends AbstractC1350S<C6201a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final FirewallRuleDetailsViewModel.c configuration;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FirewallRuleDetailsFragment f22467h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "f", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22468e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22469i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FirewallRuleDetailsViewModel.c cVar) {
                super(3);
                this.f22468e = firewallRuleDetailsFragment;
                this.f22469i = cVar;
            }

            /* JADX INFO: renamed from: g */
            public static final void m21911g(FirewallRuleDetailsFragment this$0, ImageView this_apply, String ruleDescriptionForState, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(this_apply, "$this_apply");
                Intrinsics3.m34267g(ruleDescriptionForState, "$ruleDescriptionForState");
                this$0.m21886x0(this_apply, ruleDescriptionForState);
            }

            /* JADX INFO: renamed from: h */
            public static final void m21912h(FirewallRuleDetailsFragment this$0, ImageView this_apply, String ruleDescriptionForState, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(this_apply, "$this_apply");
                Intrinsics3.m34267g(ruleDescriptionForState, "$ruleDescriptionForState");
                this$0.m21886x0(this_apply, ruleDescriptionForState);
            }

            /* JADX INFO: renamed from: i */
            public static final void m21913i(FirewallRuleDetailsFragment this$0, ImageView this_apply, String ruleDescriptionForState, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(this_apply, "$this_apply");
                Intrinsics3.m34267g(ruleDescriptionForState, "$ruleDescriptionForState");
                this$0.m21886x0(this_apply, ruleDescriptionForState);
            }

            /* JADX INFO: renamed from: j */
            public static final void m21914j(FirewallRuleDetailsFragment this$0, ImageView this_apply, String ruleDescriptionForState, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(this_apply, "$this_apply");
                Intrinsics3.m34267g(ruleDescriptionForState, "$ruleDescriptionForState");
                this$0.m21886x0(this_apply, ruleDescriptionForState);
            }

            /* JADX INFO: renamed from: l */
            public static final void m21915l(FirewallRuleDetailsFragment this$0, ImageView this_apply, String ruleDescriptionForState, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(this_apply, "$this_apply");
                Intrinsics3.m34267g(ruleDescriptionForState, "$ruleDescriptionForState");
                this$0.m21886x0(this_apply, ruleDescriptionForState);
            }

            /* JADX INFO: renamed from: f */
            public final void m21916f(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                final ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27857aa);
                if (imageView != null) {
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22468e;
                    FirewallRuleDetailsViewModel.c cVar = this.f22469i;
                    boolean filteringForAppEnabled = cVar.getFilteringForAppEnabled();
                    CustomFirewallRuleBundle customFirewallRule = cVar.getCustomFirewallRule();
                    final String strM21881r0 = firewallRuleDetailsFragment.m21881r0(filteringForAppEnabled, customFirewallRule != null ? customFirewallRule.getInternetOnWiFiIsAllowed() : null, cVar.getGlobalFirewallRule().getInternetOnWiFiIsAllowed(), C7996l.f28588B9, C7996l.f28631C9, C7996l.f28674D9, C7996l.f28717E9);
                    imageView.setImageResource(firewallRuleDetailsFragment.m21869k0(cVar.getIconForWifiInternetAccessState()));
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: i2.m
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.C6201a.a.m21911g(firewallRuleDetailsFragment, imageView, strM21881r0, view2);
                        }
                    });
                    imageView.setContentDescription(strM21881r0);
                }
                final ImageView imageView2 = (ImageView) aVar.m8778b(C7990f.f27869ba);
                if (imageView2 != null) {
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.f22468e;
                    FirewallRuleDetailsViewModel.c cVar2 = this.f22469i;
                    boolean filteringForAppEnabled2 = cVar2.getFilteringForAppEnabled();
                    CustomFirewallRuleBundle customFirewallRule2 = cVar2.getCustomFirewallRule();
                    final String strM21881r1 = firewallRuleDetailsFragment2.m21881r0(filteringForAppEnabled2, customFirewallRule2 != null ? customFirewallRule2.getInternetOnWiFiIsAllowedWhenScreenTurnedOff() : null, cVar2.getGlobalFirewallRule().getInternetOnWiFiIsAllowedWhenScreenTurnedOff(), C7996l.f28803G9, C7996l.f28846H9, C7996l.f28888I9, C7996l.f28930J9);
                    imageView2.setImageResource(firewallRuleDetailsFragment2.m21870l0(cVar2.getIconForWifiInternetAccessWhenScreenTurnedOffState()));
                    imageView2.setOnClickListener(new View.OnClickListener() { // from class: i2.n
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.C6201a.a.m21912h(firewallRuleDetailsFragment2, imageView2, strM21881r1, view2);
                        }
                    });
                    imageView2.setContentDescription(strM21881r1);
                }
                final ImageView imageView3 = (ImageView) aVar.m8778b(C7990f.f27749R1);
                if (imageView3 != null) {
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment3 = this.f22468e;
                    FirewallRuleDetailsViewModel.c cVar3 = this.f22469i;
                    boolean filteringForAppEnabled3 = cVar3.getFilteringForAppEnabled();
                    CustomFirewallRuleBundle customFirewallRule3 = cVar3.getCustomFirewallRule();
                    final String strM21881r2 = firewallRuleDetailsFragment3.m21881r0(filteringForAppEnabled3, customFirewallRule3 != null ? customFirewallRule3.getInternetOnCellularIsAllowed() : null, cVar3.getGlobalFirewallRule().getInternetOnCellularIsAllowed(), C7996l.f29858f9, C7996l.f29901g9, C7996l.f29944h9, C7996l.f29987i9);
                    imageView3.setImageResource(firewallRuleDetailsFragment3.m21866h0(cVar3.getIconForCellularInternetAccessState()));
                    imageView3.setOnClickListener(new View.OnClickListener() { // from class: i2.o
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.C6201a.a.m21913i(firewallRuleDetailsFragment3, imageView3, strM21881r2, view2);
                        }
                    });
                    imageView3.setContentDescription(strM21881r2);
                }
                final ImageView imageView4 = (ImageView) aVar.m8778b(C7990f.f27760S1);
                if (imageView4 != null) {
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment4 = this.f22468e;
                    FirewallRuleDetailsViewModel.c cVar4 = this.f22469i;
                    boolean filteringForAppEnabled4 = cVar4.getFilteringForAppEnabled();
                    CustomFirewallRuleBundle customFirewallRule4 = cVar4.getCustomFirewallRule();
                    final String strM21881r3 = firewallRuleDetailsFragment4.m21881r0(filteringForAppEnabled4, customFirewallRule4 != null ? customFirewallRule4.getInternetOnCellularIsAllowed() : null, cVar4.getGlobalFirewallRule().getInternetOnCellularIsAllowed(), C7996l.f30072k9, C7996l.f30115l9, C7996l.f30158m9, C7996l.f30201n9);
                    imageView4.setImageResource(firewallRuleDetailsFragment4.m21867i0(cVar4.getIconForCellularInternetAccessWhenScreenTurnedOffState()));
                    imageView4.setOnClickListener(new View.OnClickListener() { // from class: i2.p
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.C6201a.a.m21914j(firewallRuleDetailsFragment4, imageView4, strM21881r3, view2);
                        }
                    });
                    imageView4.setContentDescription(strM21881r3);
                }
                final ImageView imageView5 = (ImageView) aVar.m8778b(C7990f.f28011o8);
                if (imageView5 != null) {
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment5 = this.f22468e;
                    FirewallRuleDetailsViewModel.c cVar5 = this.f22469i;
                    boolean filteringForAppEnabled5 = cVar5.getFilteringForAppEnabled();
                    CustomFirewallRuleBundle customFirewallRule5 = cVar5.getCustomFirewallRule();
                    final String strM21881r4 = firewallRuleDetailsFragment5.m21881r0(filteringForAppEnabled5, customFirewallRule5 != null ? customFirewallRule5.getInternetRoamingState() : null, cVar5.getGlobalFirewallRule().getInternetOnCellularIsAllowed(), C7996l.f30330q9, C7996l.f30373r9, C7996l.f30416s9, C7996l.f30459t9);
                    imageView5.setImageResource(firewallRuleDetailsFragment5.m21868j0(cVar5.getIconForRoamingInternetState()));
                    imageView5.setOnClickListener(new View.OnClickListener() { // from class: i2.q
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.C6201a.a.m21915l(firewallRuleDetailsFragment5, imageView5, strM21881r4, view2);
                        }
                    });
                    imageView5.setContentDescription(strM21881r4);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21916f(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6201a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22470e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6201a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$a$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6201a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22471e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(FirewallRuleDetailsViewModel.c cVar) {
                super(1);
                this.f22471e = cVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6201a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22471e.getGlobalFirewallRule(), it.configuration.getGlobalFirewallRule()) && Intrinsics3.m34262b(this.f22471e.getCustomFirewallRule(), it.configuration.getCustomFirewallRule()));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6201a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FirewallRuleDetailsViewModel.c configuration) {
            super(C7991g.f28473z3, new a(firewallRuleDetailsFragment, configuration), null, b.f22470e, new c(configuration), false, 36, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f22467h = firewallRuleDetailsFragment;
            this.configuration = configuration;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B'\u0012\u0010\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR!\u0010\u0005\u001a\f\u0012\b\u0012\u00060\u0004R\u00020\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;", "inGroupApps", "LC5/a;", "", "openedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/util/List;LC5/a;)V", "g", "Ljava/util/List;", "getInGroupApps", "()Ljava/util/List;", "h", "LC5/a;", IntegerTokenConverter.CONVERTER_KEY, "()LC5/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6202b extends AbstractC1350S<C6202b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final List<C6212l> inGroupApps;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallRuleDetailsFragment f22474i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22475e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<C6212l> f22476i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f22477j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11438a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f22478e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f22479i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ TextView f22480j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function2<TextView, Integer, Unit> f22481k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ RecyclerAdapter.b f22482l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ UniversalViewHolder.a f22483m;

                /* JADX INFO: renamed from: n */
                public final /* synthetic */ List<C6212l> f22484n;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11438a(Holder<Boolean> holder, ImageView imageView, TextView textView, Function2<? super TextView, ? super Integer, Unit> function2, RecyclerAdapter.b bVar, UniversalViewHolder.a aVar, List<C6212l> list) {
                    super(0);
                    this.f22478e = holder;
                    this.f22479i = imageView;
                    this.f22480j = textView;
                    this.f22481k = function2;
                    this.f22482l = bVar;
                    this.f22483m = aVar;
                    this.f22484n = list;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    boolean zBooleanValue = this.f22478e.m1361a().booleanValue();
                    Holder<Boolean> holder = this.f22478e;
                    holder.m1362b(Boolean.valueOf(!holder.m1361a().booleanValue()));
                    if (zBooleanValue) {
                        ImageView imageView = this.f22479i;
                        if (imageView != null) {
                            imageView.setImageResource(C7989e.f27466h0);
                        }
                        TextView textView = this.f22480j;
                        if (textView != null) {
                            this.f22481k.mo40893invoke(textView, Integer.valueOf(C7996l.f29729c9));
                        }
                        this.f22482l.m8640m(this.f22483m, this.f22484n.size() + 1);
                        return;
                    }
                    ImageView imageView2 = this.f22479i;
                    if (imageView2 != null) {
                        imageView2.setImageResource(C7989e.f27481k0);
                    }
                    TextView textView2 = this.f22480j;
                    if (textView2 != null) {
                        this.f22481k.mo40893invoke(textView2, Integer.valueOf(C7996l.f29687b9));
                    }
                    this.f22482l.m8631d(this.f22483m, _Collections.m28174H0(CollectionsJVM.m28616e(C6218r.f22622g), this.f22484n));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$a$b */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Landroid/widget/TextView;", "", "stringRes", "Le7/E;", "a", "(Landroid/widget/TextView;I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<TextView, Integer, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ List<C6212l> f22485e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(List<C6212l> list) {
                    super(2);
                    this.f22485e = list;
                }

                /* JADX INFO: renamed from: a */
                public final void m21923a(TextView textView, int i10) {
                    Intrinsics3.m34267g(textView, "$this$null");
                    textView.setText(textView.getContext().getString(i10, Integer.valueOf(this.f22485e.size())));
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(TextView textView, Integer num) {
                    m21923a(textView, num.intValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, List<C6212l> list, Holder<Boolean> holder) {
                super(3);
                this.f22475e = firewallRuleDetailsFragment;
                this.f22476i = list;
                this.f22477j = holder;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21921c(FirewallRuleDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                InterfaceC10177a interfaceC10177a = this$0.showAppsListInGroup;
                if (interfaceC10177a != null) {
                    interfaceC10177a.invoke();
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m21922b(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
                ImageView imageView;
                TextView textView;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                ImageView imageView2 = (ImageView) aVar.m8778b(C7990f.f27797V5);
                if (imageView2 != null) {
                    imageView2.setImageResource(C7989e.f27466h0);
                    imageView = imageView2;
                } else {
                    imageView = null;
                }
                b bVar = new b(this.f22476i);
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27712N8);
                if (textView2 != null) {
                    bVar.mo40893invoke(textView2, Integer.valueOf(C7996l.f29729c9));
                    textView = textView2;
                } else {
                    textView = null;
                }
                this.f22475e.showAppsListInGroup = new C11438a(this.f22477j, imageView, textView, bVar, assistant, aVar, this.f22476i);
                final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22475e;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.r
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallRuleDetailsFragment.C6202b.a.m21921c(firewallRuleDetailsFragment, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21922b(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "a", "()Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C6202b> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22486e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ List<C6212l> f22487i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FirewallRuleDetailsFragment firewallRuleDetailsFragment, List<C6212l> list) {
                super(0);
                this.f22486e = firewallRuleDetailsFragment;
                this.f22487i = list;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6202b invoke() {
                return new C6202b(this.f22486e, this.f22487i, new Holder(Boolean.FALSE));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6202b, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22488e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6202b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$b$d */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C6202b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f22489e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(Holder<Boolean> holder) {
                super(1);
                this.f22489e = holder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6202b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22489e.m1361a().booleanValue() == it.m21919i().m1361a().booleanValue());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6202b(FirewallRuleDetailsFragment firewallRuleDetailsFragment, List<C6212l> inGroupApps, Holder<Boolean> openedHolder) {
            super(C7991g.f28466y3, new a(firewallRuleDetailsFragment, inGroupApps, openedHolder), new b(firewallRuleDetailsFragment, inGroupApps), c.f22488e, new d(openedHolder), false, 32, null);
            Intrinsics3.m34267g(inGroupApps, "inGroupApps");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            this.f22474i = firewallRuleDetailsFragment;
            this.inGroupApps = inGroupApps;
            this.openedHolder = openedHolder;
        }

        /* JADX INFO: renamed from: i */
        public final Holder<Boolean> m21919i() {
            return this.openedHolder;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$c, reason: from toString */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$c;", "", "Landroid/view/View;", "anchor", "Lcom/skydoves/balloon/Balloon;", "balloon", "<init>", "(Landroid/view/View;Lcom/skydoves/balloon/Balloon;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Landroid/view/View;", "()Landroid/view/View;", "b", "Lcom/skydoves/balloon/Balloon;", "()Lcom/skydoves/balloon/Balloon;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class BalloonBundle {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final View anchor;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final Balloon balloon;

        public BalloonBundle(View anchor, Balloon balloon) {
            Intrinsics3.m34267g(anchor, "anchor");
            Intrinsics3.m34267g(balloon, "balloon");
            this.anchor = anchor;
            this.balloon = balloon;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final View getAnchor() {
            return this.anchor;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final Balloon getBalloon() {
            return this.balloon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BalloonBundle)) {
                return false;
            }
            BalloonBundle balloonBundle = (BalloonBundle) other;
            return Intrinsics3.m34262b(this.anchor, balloonBundle.anchor) && Intrinsics3.m34262b(this.balloon, balloonBundle.balloon);
        }

        public int hashCode() {
            return (this.anchor.hashCode() * 31) + this.balloon.hashCode();
        }

        public String toString() {
            return "BalloonBundle(anchor=" + this.anchor + ", balloon=" + this.balloon + ")";
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$d */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$d;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "", "uid", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;I)V", "g", "I", "getUid", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6204d extends C1384v<C6204d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$d$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22494e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22495i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                super(3);
                this.f22494e = firewallRuleDetailsFragment;
                this.f22495i = i10;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21930c(FirewallRuleDetailsFragment this$0, ConstructITI view, int i10, View view2) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "$view");
                FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this$0.m21882s0();
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                firewallRuleDetailsViewModelM21882s0.m4785n(context, i10, Boolean.TRUE);
            }

            /* JADX INFO: renamed from: b */
            public final void m21931b(UniversalViewHolder.a bindViewHolder, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30029j9);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitleColorByAttr(C7986b.f27275I);
                final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22494e;
                final int i10 = this.f22495i;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.s
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallRuleDetailsFragment.C6204d.a.m21930c(firewallRuleDetailsFragment, view, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21931b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$d$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6204d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22496e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6204d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$d$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6204d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22497e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6204d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6204d(int i10) {
            super(new a(FirewallRuleDetailsFragment.this, i10), null, b.f22496e, c.f22497e, false, 18, null);
            this.uid = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$e;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;", "", "uid", "", "value", "LI2/E$c;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IZLI2/E$c;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "LI2/E$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6205e extends C1386x<C6205e> implements InterfaceC6217q {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean value;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final FirewallRuleDetailsViewModel.c configuration;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FirewallRuleDetailsFragment f22501j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22502e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22503i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22504j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f22505k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11439a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22506e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITS f22507i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f22508j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ FirewallRuleDetailsViewModel.c f22509k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11439a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, ConstructITS constructITS, int i10, FirewallRuleDetailsViewModel.c cVar) {
                    super(1);
                    this.f22506e = firewallRuleDetailsFragment;
                    this.f22507i = constructITS;
                    this.f22508j = i10;
                    this.f22509k = cVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m21938a(boolean z9) {
                    FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this.f22506e.m21882s0();
                    Context context = this.f22507i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    firewallRuleDetailsViewModelM21882s0.m4785n(context, this.f22508j, Boolean.valueOf(z9));
                    this.f22506e.m21866h0(this.f22509k.getIconForCellularInternetAccessState());
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21938a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FirewallRuleDetailsViewModel.c cVar, boolean z9, int i10) {
                super(3);
                this.f22502e = firewallRuleDetailsFragment;
                this.f22503i = cVar;
                this.f22504j = z9;
                this.f22505k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m21937a(UniversalViewHolder.a bindViewHolder, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30029j9);
                StartImage.a.m37260a(view, this.f22502e.m21866h0(this.f22503i.getIconForCellularInternetAccessState()), false, 2, null);
                view.m24350w(this.f22504j, new C11439a(this.f22502e, view, this.f22505k, this.f22503i));
                ViewColorStrategyExtensions.m13527h(view, this.f22503i.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m21937a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$e;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6205e, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22510e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6205e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$e$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$e;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6205e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22511e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22512i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, FirewallRuleDetailsViewModel.c cVar) {
                super(1);
                this.f22511e = z9;
                this.f22512i = cVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6205e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22511e == it.value && this.f22512i.getColorStrategy() == it.configuration.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6205e(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, boolean z9, FirewallRuleDetailsViewModel.c configuration) {
            super(new a(firewallRuleDetailsFragment, configuration, z9, i10), null, b.f22510e, new c(z9, configuration), false, 18, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f22501j = firewallRuleDetailsFragment;
            this.uid = i10;
            this.value = z9;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$f */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$f;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "", "uid", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;I)V", "g", "I", "getUid", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6206f extends C1384v<C6206f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$f$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22515e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22516i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                super(3);
                this.f22515e = firewallRuleDetailsFragment;
                this.f22516i = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m21942c(FirewallRuleDetailsFragment this$0, ConstructITI view, int i10, View view2) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "$view");
                FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this$0.m21882s0();
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                firewallRuleDetailsViewModelM21882s0.m4786o(context, i10, Boolean.TRUE);
            }

            /* JADX INFO: renamed from: b */
            public final void m21943b(UniversalViewHolder.a bindViewHolder, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30244o9);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitleColorByAttr(C7986b.f27275I);
                final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22515e;
                final int i10 = this.f22516i;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.t
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallRuleDetailsFragment.C6206f.a.m21942c(firewallRuleDetailsFragment, view, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21943b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$f$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$f;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6206f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22517e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6206f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$f$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$f;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6206f, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22518e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6206f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6206f(int i10) {
            super(new a(FirewallRuleDetailsFragment.this, i10), null, b.f22517e, c.f22518e, false, 18, null);
            this.uid = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$g */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$g;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;", "", "uid", "", "value", "LI2/E$c;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IZLI2/E$c;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "LI2/E$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6207g extends C1386x<C6207g> implements InterfaceC6217q {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean value;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final FirewallRuleDetailsViewModel.c configuration;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FirewallRuleDetailsFragment f22522j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$g$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22523e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22524i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22525j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f22526k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11440a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22527e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITS f22528i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f22529j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ FirewallRuleDetailsViewModel.c f22530k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11440a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, ConstructITS constructITS, int i10, FirewallRuleDetailsViewModel.c cVar) {
                    super(1);
                    this.f22527e = firewallRuleDetailsFragment;
                    this.f22528i = constructITS;
                    this.f22529j = i10;
                    this.f22530k = cVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m21950a(boolean z9) {
                    FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this.f22527e.m21882s0();
                    Context context = this.f22528i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    firewallRuleDetailsViewModelM21882s0.m4786o(context, this.f22529j, Boolean.valueOf(z9));
                    this.f22527e.m21867i0(this.f22530k.getIconForCellularInternetAccessWhenScreenTurnedOffState());
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21950a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FirewallRuleDetailsViewModel.c cVar, boolean z9, int i10) {
                super(3);
                this.f22523e = firewallRuleDetailsFragment;
                this.f22524i = cVar;
                this.f22525j = z9;
                this.f22526k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m21949a(UniversalViewHolder.a bindViewHolder, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30244o9);
                StartImage.a.m37260a(view, this.f22523e.m21867i0(this.f22524i.getIconForCellularInternetAccessWhenScreenTurnedOffState()), false, 2, null);
                view.m24350w(this.f22525j, new C11440a(this.f22523e, view, this.f22526k, this.f22524i));
                ViewColorStrategyExtensions.m13527h(view, this.f22524i.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m21949a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$g$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$g;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6207g, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22531e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6207g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$g$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$g;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6207g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22532e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22533i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, FirewallRuleDetailsViewModel.c cVar) {
                super(1);
                this.f22532e = z9;
                this.f22533i = cVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6207g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22532e == it.value && this.f22533i.getColorStrategy() == it.configuration.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6207g(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, boolean z9, FirewallRuleDetailsViewModel.c configuration) {
            super(new a(firewallRuleDetailsFragment, configuration, z9, i10), null, b.f22531e, new c(z9, configuration), false, 18, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f22522j = firewallRuleDetailsFragment;
            this.uid = i10;
            this.value = z9;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\u0010\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001R\u00020\u0002B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\n\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$i;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "uid", "", "LI2/E$a;", "appInfos", "", "packageName", "appNames", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/util/List;Ljava/lang/String;Ljava/lang/String;LX4/a;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6209i extends AbstractC6210j<C6209i> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String appNames;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FirewallRuleDetailsFragment f22536k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$i$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22537e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22538i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22539j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f22540k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, String str, ColorStrategy colorStrategy, String str2) {
                super(3);
                this.f22537e = firewallRuleDetailsFragment;
                this.f22538i = str;
                this.f22539j = colorStrategy;
                this.f22540k = str2;
            }

            /* JADX INFO: renamed from: d */
            public static final void m21955d(FirewallRuleDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                InterfaceC10177a interfaceC10177a = this$0.showAppsListInGroup;
                if (interfaceC10177a != null) {
                    interfaceC10177a.invoke();
                }
            }

            /* JADX INFO: renamed from: e */
            public static final void m21956e(FirewallRuleDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                InterfaceC10177a interfaceC10177a = this$0.showAppsListInGroup;
                if (interfaceC10177a != null) {
                    interfaceC10177a.invoke();
                }
            }

            /* JADX INFO: renamed from: c */
            public final void m21957c(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27803W0);
                if (imageView != null) {
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22537e;
                    imageView.setImageDrawable(ViewColorStrategyExtensions.m13522c(firewallRuleDetailsFragment.m21871q0(), this.f22538i, this.f22539j));
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: i2.u
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.C6209i.a.m21955d(firewallRuleDetailsFragment, view2);
                        }
                    });
                }
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    String str = this.f22540k;
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.f22537e;
                    textView.setText(str);
                    textView.setOnClickListener(new View.OnClickListener() { // from class: i2.v
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.C6209i.a.m21956e(firewallRuleDetailsFragment2, view2);
                        }
                    });
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27990m9);
                if (textView2 == null) {
                    return;
                }
                textView2.setText(FragmentExtensions.m23996e(this.f22537e, C7996l.f29772d9, new Object[0], null, 4, null));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21957c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6209i(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, List<FirewallRuleDetailsViewModel.AppInfo> list, String packageName, String appNames, ColorStrategy colorStrategy) {
            super(firewallRuleDetailsFragment, C7991g.f28138A3, i10, list, new a(firewallRuleDetailsFragment, packageName, colorStrategy, appNames));
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appNames, "appNames");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22536k = firewallRuleDetailsFragment;
            this.appNames = appNames;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b¢\u0004\u0018\u0000*\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003BQ\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007\u0012&\u0010\u0011\u001a\"\u0012\b\u0012\u00060\u000bR\u00020\f\u0012\u0004\u0012\u00020\r\u0012\b\u0012\u00060\u000eR\u00020\u000f\u0012\u0004\u0012\u00020\u00100\n¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "LN4/S;", "", "layoutId", "uid", "", "LI2/E$a;", "appInfos", "Lkotlin/Function3;", "LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "LN4/P$b;", "LN4/P;", "Le7/E;", "bindViewHolder", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IILjava/util/List;Lt7/o;)V", "g", "I", "getUid", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public abstract class AbstractC6210j<T extends AbstractC6210j<T>> extends AbstractC1350S<T> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ FirewallRuleDetailsFragment f22542h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u000b\u001a\u00020\n\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001*\u00060\u0003R\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00052\n\u0010\t\u001a\u00060\u0007R\u00020\bH\n¢\u0006\u0004\b\u000b\u0010\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> f22543e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsFragment f22544i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f22545j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ List<FirewallRuleDetailsViewModel.AppInfo> f22546k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11441a extends Lambda implements Function1<PopupPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22547e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f22548i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ List<FirewallRuleDetailsViewModel.AppInfo> f22549j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ View f22550k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ ImageView f22551l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11442a extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ FirewallRuleDetailsFragment f22552e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f22553i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11443a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ FirewallRuleDetailsFragment f22554e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ int f22555i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11443a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                            super(0);
                            this.f22554e = firewallRuleDetailsFragment;
                            this.f22555i = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22554e;
                            int[] iArr = {C7990f.f27974l4};
                            int i10 = C7990f.f27985m4;
                            Bundle bundle = new Bundle();
                            int i11 = this.f22555i;
                            FirewallRuleDetailsFragment firewallRuleDetailsFragment2 = this.f22554e;
                            bundle.putInt("uid", i11);
                            BundleExtensions.m39803i(bundle, firewallRuleDetailsFragment2.mo9433c());
                            Unit unit = Unit.f31232a;
                            firewallRuleDetailsFragment.m14047s(iArr, i10, bundle);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11442a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                        super(1);
                        this.f22552e = firewallRuleDetailsFragment;
                        this.f22553i = i10;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21964a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11443a(this.f22552e, this.f22553i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m21964a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b */
                /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ List<FirewallRuleDetailsViewModel.AppInfo> f22556e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ View f22557i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ FirewallRuleDetailsFragment f22558j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ ImageView f22559k;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11444a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ List<FirewallRuleDetailsViewModel.AppInfo> f22560e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ View f22561i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ FirewallRuleDetailsFragment f22562j;

                        /* JADX INFO: renamed from: k */
                        public final /* synthetic */ ImageView f22563k;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11444a(List<FirewallRuleDetailsViewModel.AppInfo> list, View view, FirewallRuleDetailsFragment firewallRuleDetailsFragment, ImageView imageView) {
                            super(0);
                            this.f22560e = list;
                            this.f22561i = view;
                            this.f22562j = firewallRuleDetailsFragment;
                            this.f22563k = imageView;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX WARN: Multi-variable type inference failed */
                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            Unit unit;
                            List<FirewallRuleDetailsViewModel.AppInfo> list = this.f22560e;
                            if (list != null) {
                                FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22562j;
                                ImageView imageView = this.f22563k;
                                Intrinsics3.m34264d(imageView);
                                firewallRuleDetailsFragment.m21887y0(list, imageView);
                                unit = Unit.f31232a;
                            } else {
                                unit = null;
                            }
                            if (unit == null) {
                                ((Snack) new Snack(this.f22561i).m14362r(C7996l.f30545v9)).m14369y();
                            }
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(List<FirewallRuleDetailsViewModel.AppInfo> list, View view, FirewallRuleDetailsFragment firewallRuleDetailsFragment, ImageView imageView) {
                        super(1);
                        this.f22556e = list;
                        this.f22557i = view;
                        this.f22558j = firewallRuleDetailsFragment;
                        this.f22559k = imageView;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21965a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11444a(this.f22556e, this.f22557i, this.f22558j, this.f22559k));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m21965a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$c */
                /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001*\u00020\u0003H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ View f22564e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ FirewallRuleDetailsFragment f22565i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ int f22566j;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$a$a$c$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u0003\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11445a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ FirewallRuleDetailsFragment f22567e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ int f22568i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11445a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                            super(0);
                            this.f22567e = firewallRuleDetailsFragment;
                            this.f22568i = i10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f22567e.m21882s0().m4784m(this.f22568i);
                            FragmentExtensions.m23999h(this.f22567e);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(View view, FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                        super(1);
                        this.f22564e = view;
                        this.f22565i = firewallRuleDetailsFragment;
                        this.f22566j = i10;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21966a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        Context context = this.f22564e.getContext();
                        Intrinsics3.m34266f(context, "getContext(...)");
                        item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                        item.m7702f(new C11445a(this.f22565i, this.f22566j));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m21966a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11441a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, List<FirewallRuleDetailsViewModel.AppInfo> list, View view, ImageView imageView) {
                    super(1);
                    this.f22547e = firewallRuleDetailsFragment;
                    this.f22548i = i10;
                    this.f22549j = list;
                    this.f22550k = view;
                    this.f22551l = imageView;
                }

                /* JADX INFO: renamed from: a */
                public final void m21963a(PopupPackager popup) {
                    Intrinsics3.m34267g(popup, "$this$popup");
                    popup.m7708c(C7990f.f27960k1, new C11442a(this.f22547e, this.f22548i));
                    popup.m7708c(C7990f.f28056s9, new b(this.f22549j, this.f22550k, this.f22547e, this.f22551l));
                    popup.m7708c(C7990f.f27879c8, new c(this.f22550k, this.f22547e, this.f22548i));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
                    m21963a(popupPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(InterfaceC10191o<? super UniversalViewHolder.a, ? super View, ? super RecyclerAdapter.b, Unit> interfaceC10191o, FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, List<FirewallRuleDetailsViewModel.AppInfo> list) {
                super(3);
                this.f22543e = interfaceC10191o;
                this.f22544i = firewallRuleDetailsFragment;
                this.f22545j = i10;
                this.f22546k = list;
            }

            /* JADX INFO: renamed from: d */
            public static final void m21960d(FirewallRuleDetailsFragment this$0, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                FragmentExtensions.m23999h(this$0);
            }

            /* JADX INFO: renamed from: e */
            public static final void m21961e(PopupInterface2 popup, View view) {
                Intrinsics3.m34267g(popup, "$popup");
                popup.show();
            }

            /* JADX INFO: renamed from: c */
            public final void m21962c(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27993n1);
                if (imageView != null) {
                    final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22544i;
                    imageView.setOnClickListener(new View.OnClickListener() { // from class: i2.w
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            FirewallRuleDetailsFragment.AbstractC6210j.a.m21960d(firewallRuleDetailsFragment, view2);
                        }
                    });
                }
                ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27944i7);
                Intrinsics3.m34264d(imageView2);
                final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(imageView2, C7992h.f28484i, new C11441a(this.f22544i, this.f22545j, this.f22546k, view, imageView2));
                imageView2.setOnClickListener(new View.OnClickListener() { // from class: i2.x
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallRuleDetailsFragment.AbstractC6210j.a.m21961e(popupInterface2M7711a, view2);
                    }
                });
                this.f22543e.invoke(aVar, view, assistant);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21962c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<T, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22569e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(T it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$j$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0012\b\u0000\u0010\u0002*\f\u0012\u0004\u0012\u00028\u00000\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "T", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<T, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22570e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(T it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AbstractC6210j(@LayoutRes FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, int i11, List<FirewallRuleDetailsViewModel.AppInfo> list, InterfaceC10191o<? super UniversalViewHolder.a, ? super View, ? super RecyclerAdapter.b, Unit> bindViewHolder) {
            super(i10, new a(bindViewHolder, firewallRuleDetailsFragment, i11, list), null, b.f22569e, c.f22570e, false, 36, null);
            Intrinsics3.m34267g(bindViewHolder, "bindViewHolder");
            this.f22542h = firewallRuleDetailsFragment;
            this.uid = i11;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0082\u0004\u0018\u00002\u0010\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001R\u00020\u0002B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\t\u001a\u00020\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000fR\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$k;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$j;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "uid", "LI2/E$a;", "appInfo", "", "packageName", "appName", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILI2/E$a;Ljava/lang/String;Ljava/lang/String;LX4/a;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "j", "k", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6211k extends AbstractC6210j<C6211k> {

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final String appName;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ FirewallRuleDetailsFragment f22574l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$k$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22575e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22576i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ColorStrategy f22577j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f22578k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, String str, ColorStrategy colorStrategy, String str2) {
                super(3);
                this.f22575e = firewallRuleDetailsFragment;
                this.f22576i = str;
                this.f22577j = colorStrategy;
                this.f22578k = str2;
            }

            /* JADX INFO: renamed from: a */
            public final void m21969a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27803W0);
                if (imageView != null) {
                    imageView.setImageDrawable(ViewColorStrategyExtensions.m13522c(this.f22575e.m21871q0(), this.f22576i, this.f22577j));
                }
                TextView textView = (TextView) aVar.m8778b(C7990f.f28133z9);
                if (textView != null) {
                    textView.setText(this.f22578k);
                }
                View view2 = this.f22575e.getView();
                if (view2 == null) {
                    return;
                }
                view2.setContentDescription(this.f22578k);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21969a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6211k(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, FirewallRuleDetailsViewModel.AppInfo appInfo, String packageName, String appName, ColorStrategy colorStrategy) {
            super(firewallRuleDetailsFragment, C7991g.f28138A3, i10, appInfo != null ? CollectionsJVM.m28616e(appInfo) : null, new a(firewallRuleDetailsFragment, packageName, colorStrategy, appName));
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(appName, "appName");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22574l = firewallRuleDetailsFragment;
            this.packageName = packageName;
            this.appName = appName;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B1\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0010\u0010\b\u001a\f\u0012\b\u0012\u00060\u0007R\u00020\u00020\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\u0012\u0010\u0010R!\u0010\b\u001a\f\u0012\b\u0012\u00060\u0007R\u00020\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "packageName", Action.NAME_ATTRIBUTE, "LC5/b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$b;", "appGroupHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;Ljava/lang/String;Ljava/lang/String;LC5/b;LX4/a;)V", "g", "Ljava/lang/String;", "k", "()Ljava/lang/String;", "h", "j", IntegerTokenConverter.CONVERTER_KEY, "LC5/b;", "getAppGroupHolder", "()LC5/b;", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6212l extends C1384v<C6212l> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String name;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final OptionalHolder<C6202b> appGroupHolder;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ FirewallRuleDetailsFragment f22583k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22584e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsFragment f22585i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22586j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f22587k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, FirewallRuleDetailsFragment firewallRuleDetailsFragment, String str2, ColorStrategy colorStrategy) {
                super(3);
                this.f22584e = str;
                this.f22585i = firewallRuleDetailsFragment;
                this.f22586j = str2;
                this.f22587k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m21973a(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f22584e);
                StartImage.a.m37261b(view, ViewColorStrategyExtensions.m13522c(this.f22585i.m21871q0(), this.f22586j, this.f22587k), false, 2, null);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21973a(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "a", "()Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements InterfaceC10177a<C6212l> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22588e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f22589i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f22590j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ OptionalHolder<C6202b> f22591k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f22592l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FirewallRuleDetailsFragment firewallRuleDetailsFragment, String str, String str2, OptionalHolder<C6202b> optionalHolder, ColorStrategy colorStrategy) {
                super(0);
                this.f22588e = firewallRuleDetailsFragment;
                this.f22589i = str;
                this.f22590j = str2;
                this.f22591k = optionalHolder;
                this.f22592l = colorStrategy;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final C6212l invoke() {
                return new C6212l(this.f22588e, this.f22589i, this.f22590j, new OptionalHolder(this.f22591k.m1363a()), this.f22592l);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6212l, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22593e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(String str) {
                super(1);
                this.f22593e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6212l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22593e, it.getPackageName()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$l$d */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$l;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<C6212l, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f22594e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f22595i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(String str, ColorStrategy colorStrategy) {
                super(1);
                this.f22594e = str;
                this.f22595i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6212l it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22594e, it.getName()) && this.f22595i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6212l(FirewallRuleDetailsFragment firewallRuleDetailsFragment, String packageName, String name, OptionalHolder<C6202b> appGroupHolder, ColorStrategy colorStrategy) {
            super(new a(name, firewallRuleDetailsFragment, packageName, colorStrategy), new b(firewallRuleDetailsFragment, name, packageName, appGroupHolder, colorStrategy), new c(packageName), new d(name, colorStrategy), false, 16, null);
            Intrinsics3.m34267g(packageName, "packageName");
            Intrinsics3.m34267g(name, "name");
            Intrinsics3.m34267g(appGroupHolder, "appGroupHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f22583k = firewallRuleDetailsFragment;
            this.packageName = packageName;
            this.name = name;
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

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$m */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\t\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$m;", "Landroid/view/View$OnTouchListener;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)V", "Landroid/view/View;", "v", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class ViewOnTouchListenerC6213m implements View.OnTouchListener {
        public ViewOnTouchListenerC6213m() {
        }

        @Override // android.view.View.OnTouchListener
        @SuppressLint({"ClickableViewAccessibility"})
        public boolean onTouch(View v10, MotionEvent event) {
            Balloon balloon;
            if (event == null || event.getAction() != 0) {
                return false;
            }
            BalloonBundle balloonBundle = FirewallRuleDetailsFragment.this.currentlyShownBalloon;
            if (balloonBundle != null && (balloon = balloonBundle.getBalloon()) != null) {
                balloon.m25984D();
            }
            FirewallRuleDetailsFragment.this.currentlyShownBalloon = null;
            return false;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6214n extends AbstractC1350S<C6214n> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22598e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21977a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21977a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6214n, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22599e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6214n it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$n$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$n;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6214n, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22600e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6214n it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6214n() {
            super(C7991g.f28145B3, a.f22598e, null, b.f22599e, c.f22600e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$o */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$o;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "", "uid", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;I)V", "g", "I", "getUid", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6215o extends C1384v<C6215o> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$o$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22603e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22604i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                super(3);
                this.f22603e = firewallRuleDetailsFragment;
                this.f22604i = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m21981c(FirewallRuleDetailsFragment this$0, ConstructITI view, int i10, View view2) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "$view");
                FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this$0.m21882s0();
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                firewallRuleDetailsViewModelM21882s0.m4790s(context, i10, Boolean.TRUE);
            }

            /* JADX INFO: renamed from: b */
            public final void m21982b(UniversalViewHolder.a bindViewHolder, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f30502u9);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitleColorByAttr(C7986b.f27275I);
                final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22603e;
                final int i10 = this.f22604i;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.y
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallRuleDetailsFragment.C6215o.a.m21981c(firewallRuleDetailsFragment, view, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21982b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$o$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$o;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6215o, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22605e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6215o it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$o$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$o;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$o;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6215o, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22606e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6215o it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6215o(int i10) {
            super(new a(FirewallRuleDetailsFragment.this, i10), null, b.f22605e, c.f22606e, false, 18, null);
            this.uid = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$p;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;", "", "uid", "", "value", "LI2/E$c;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IZLI2/E$c;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "LI2/E$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6216p extends C1386x<C6216p> implements InterfaceC6217q {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean value;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final FirewallRuleDetailsViewModel.c configuration;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FirewallRuleDetailsFragment f22610j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22611e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22612i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22613j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f22614k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11446a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22615e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITS f22616i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f22617j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ FirewallRuleDetailsViewModel.c f22618k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11446a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, ConstructITS constructITS, int i10, FirewallRuleDetailsViewModel.c cVar) {
                    super(1);
                    this.f22615e = firewallRuleDetailsFragment;
                    this.f22616i = constructITS;
                    this.f22617j = i10;
                    this.f22618k = cVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m21989a(boolean z9) {
                    FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this.f22615e.m21882s0();
                    Context context = this.f22616i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    firewallRuleDetailsViewModelM21882s0.m4790s(context, this.f22617j, Boolean.valueOf(z9));
                    this.f22615e.m21868j0(this.f22618k.getIconForRoamingInternetState());
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21989a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FirewallRuleDetailsViewModel.c cVar, boolean z9, int i10) {
                super(3);
                this.f22611e = firewallRuleDetailsFragment;
                this.f22612i = cVar;
                this.f22613j = z9;
                this.f22614k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m21988a(UniversalViewHolder.a bindViewHolder, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, this.f22611e.m21868j0(this.f22612i.getIconForRoamingInternetState()), false, 2, null);
                view.setMiddleTitle(C7996l.f30502u9);
                view.m24350w(this.f22613j, new C11446a(this.f22611e, view, this.f22614k, this.f22612i));
                ViewColorStrategyExtensions.m13527h(view, this.f22612i.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m21988a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$p;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$p;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6216p, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22619e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6216p it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$p$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$p;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$p;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6216p, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22620e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22621i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, FirewallRuleDetailsViewModel.c cVar) {
                super(1);
                this.f22620e = z9;
                this.f22621i = cVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6216p it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22620e == it.value && this.f22621i.getColorStrategy() == it.configuration.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6216p(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, boolean z9, FirewallRuleDetailsViewModel.c configuration) {
            super(new a(firewallRuleDetailsFragment, configuration, z9, i10), null, b.f22619e, new c(z9, configuration), false, 18, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f22610j = firewallRuleDetailsFragment;
            this.uid = i10;
            this.value = z9;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$q */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\bb\u0018\u00002\u00020\u0001¨\u0006\u0002"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;", "", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public interface InterfaceC6217q {
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$r */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÂ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$r;", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6218r extends AbstractC1350S<C6218r> {

        /* JADX INFO: renamed from: g */
        public static final C6218r f22622g = new C6218r();

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$r$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22623e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21992a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21992a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$r$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$r;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$r;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6218r, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22624e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6218r it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$r$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$r;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$r;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6218r, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22625e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6218r it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6218r() {
            super(C7991g.f28152C3, a.f22623e, null, b.f22624e, c.f22625e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$t */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6220t {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22635a;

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
            f22635a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$u */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$u;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "", "uid", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;I)V", "g", "I", "getUid", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6221u extends C1384v<C6221u> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$u$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22638e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22639i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                super(3);
                this.f22638e = firewallRuleDetailsFragment;
                this.f22639i = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22000c(FirewallRuleDetailsFragment this$0, ConstructITI view, int i10, View view2) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "$view");
                FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this$0.m21882s0();
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                firewallRuleDetailsViewModelM21882s0.m4791t(context, i10, Boolean.TRUE);
            }

            /* JADX INFO: renamed from: b */
            public final void m22001b(UniversalViewHolder.a bindViewHolder, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28760F9);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitleColorByAttr(C7986b.f27275I);
                final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22638e;
                final int i10 = this.f22639i;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.z
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallRuleDetailsFragment.C6221u.a.m22000c(firewallRuleDetailsFragment, view, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22001b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$u$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$u;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$u;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6221u, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22640e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6221u it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$u$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$u;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$u;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6221u, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22641e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6221u it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6221u(int i10) {
            super(new a(FirewallRuleDetailsFragment.this, i10), null, b.f22640e, c.f22641e, false, 18, null);
            this.uid = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$v */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;", "", "uid", "", "value", "LI2/E$c;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IZLI2/E$c;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "LI2/E$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6222v extends C1386x<C6222v> implements InterfaceC6217q {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean value;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final FirewallRuleDetailsViewModel.c configuration;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FirewallRuleDetailsFragment f22645j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$v$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22646e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22647i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22648j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f22649k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$v$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11447a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22650e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITS f22651i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f22652j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ FirewallRuleDetailsViewModel.c f22653k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11447a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, ConstructITS constructITS, int i10, FirewallRuleDetailsViewModel.c cVar) {
                    super(1);
                    this.f22650e = firewallRuleDetailsFragment;
                    this.f22651i = constructITS;
                    this.f22652j = i10;
                    this.f22653k = cVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m22008a(boolean z9) {
                    FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this.f22650e.m21882s0();
                    Context context = this.f22651i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    firewallRuleDetailsViewModelM21882s0.m4791t(context, this.f22652j, Boolean.valueOf(z9));
                    this.f22650e.m21869k0(this.f22653k.getIconForWifiInternetAccessState());
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22008a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FirewallRuleDetailsViewModel.c cVar, boolean z9, int i10) {
                super(3);
                this.f22646e = firewallRuleDetailsFragment;
                this.f22647i = cVar;
                this.f22648j = z9;
                this.f22649k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m22007a(UniversalViewHolder.a bindViewHolder, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28760F9);
                StartImage.a.m37260a(view, this.f22646e.m21869k0(this.f22647i.getIconForWifiInternetAccessState()), false, 2, null);
                view.m24350w(this.f22648j, new C11447a(this.f22646e, view, this.f22649k, this.f22647i));
                ViewColorStrategyExtensions.m13527h(view, this.f22647i.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m22007a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$v$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6222v, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22654e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6222v it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$v$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$v;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6222v, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22655e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22656i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, FirewallRuleDetailsViewModel.c cVar) {
                super(1);
                this.f22655e = z9;
                this.f22656i = cVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6222v it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22655e == it.value && this.f22656i.getColorStrategy() == it.configuration.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6222v(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, boolean z9, FirewallRuleDetailsViewModel.c configuration) {
            super(new a(firewallRuleDetailsFragment, configuration, z9, i10), null, b.f22654e, new c(z9, configuration), false, 18, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f22645j = firewallRuleDetailsFragment;
            this.uid = i10;
            this.value = z9;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$w */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$w;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "", "uid", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;I)V", "g", "I", "getUid", "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6223w extends C1384v<C6223w> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$w$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22659e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f22660i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10) {
                super(3);
                this.f22659e = firewallRuleDetailsFragment;
                this.f22660i = i10;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: c */
            public static final void m22012c(FirewallRuleDetailsFragment this$0, ConstructITI view, int i10, View view2) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "$view");
                FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this$0.m21882s0();
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                firewallRuleDetailsViewModelM21882s0.m4792u(context, i10, Boolean.TRUE);
            }

            /* JADX INFO: renamed from: b */
            public final void m22013b(UniversalViewHolder.a bindViewHolder, final ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28972K9);
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitleColorByAttr(C7986b.f27275I);
                final FirewallRuleDetailsFragment firewallRuleDetailsFragment = this.f22659e;
                final int i10 = this.f22660i;
                view.setOnClickListener(new View.OnClickListener() { // from class: i2.A
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        FirewallRuleDetailsFragment.C6223w.a.m22012c(firewallRuleDetailsFragment, view, i10, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m22013b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$w$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$w;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$w;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6223w, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22661e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6223w it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$w$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$w;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$w;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6223w, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22662e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6223w it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6223w(int i10) {
            super(new a(FirewallRuleDetailsFragment.this, i10), null, b.f22661e, c.f22662e, false, 18, null);
            this.uid = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$x */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u00012\u00020\u0003B\u001f\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$x;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$q;", "", "uid", "", "value", "LI2/E$c;", "configuration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;IZLI2/E$c;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "LI2/E$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6224x extends C1386x<C6224x> implements InterfaceC6217q {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int uid;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean value;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final FirewallRuleDetailsViewModel.c configuration;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FirewallRuleDetailsFragment f22666j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$x$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FirewallRuleDetailsFragment f22667e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22668i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22669j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ int f22670k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$x$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11448a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FirewallRuleDetailsFragment f22671e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructITS f22672i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ int f22673j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ FirewallRuleDetailsViewModel.c f22674k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11448a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, ConstructITS constructITS, int i10, FirewallRuleDetailsViewModel.c cVar) {
                    super(1);
                    this.f22671e = firewallRuleDetailsFragment;
                    this.f22672i = constructITS;
                    this.f22673j = i10;
                    this.f22674k = cVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m22020a(boolean z9) {
                    FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = this.f22671e.m21882s0();
                    Context context = this.f22672i.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    firewallRuleDetailsViewModelM21882s0.m4792u(context, this.f22673j, Boolean.valueOf(z9));
                    this.f22671e.m21870l0(this.f22674k.getIconForWifiInternetAccessWhenScreenTurnedOffState());
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m22020a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FirewallRuleDetailsFragment firewallRuleDetailsFragment, FirewallRuleDetailsViewModel.c cVar, boolean z9, int i10) {
                super(3);
                this.f22667e = firewallRuleDetailsFragment;
                this.f22668i = cVar;
                this.f22669j = z9;
                this.f22670k = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m22019a(UniversalViewHolder.a bindViewHolder, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(bindViewHolder, "$this$bindViewHolder");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(C7996l.f28972K9);
                StartImage.a.m37260a(view, this.f22667e.m21870l0(this.f22668i.getIconForWifiInternetAccessWhenScreenTurnedOffState()), false, 2, null);
                view.m24350w(this.f22669j, new C11448a(this.f22667e, view, this.f22670k, this.f22668i));
                ViewColorStrategyExtensions.m13527h(view, this.f22668i.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m22019a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$x$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$x;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6224x, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22675e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6224x it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$x$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$x;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$x;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6224x, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22676e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FirewallRuleDetailsViewModel.c f22677i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, FirewallRuleDetailsViewModel.c cVar) {
                super(1);
                this.f22676e = z9;
                this.f22677i = cVar;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6224x it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22676e == it.value && this.f22677i.getColorStrategy() == it.configuration.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6224x(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, boolean z9, FirewallRuleDetailsViewModel.c configuration) {
            super(new a(firewallRuleDetailsFragment, configuration, z9, i10), null, b.f22675e, new c(z9, configuration), false, 18, null);
            Intrinsics3.m34267g(configuration, "configuration");
            this.f22666j = firewallRuleDetailsFragment;
            this.uid = i10;
            this.value = z9;
            this.configuration = configuration;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getUid() {
            return this.uid;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$y */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/E$c;", "configuration", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6225y extends Lambda implements Function1<OptionalHolder<FirewallRuleDetailsViewModel.c>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f22679i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f22680j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6225y(int i10, RecyclerView recyclerView) {
            super(1);
            this.f22679i = i10;
            this.f22680j = recyclerView;
        }

        /* JADX INFO: renamed from: a */
        public final void m22023a(OptionalHolder<FirewallRuleDetailsViewModel.c> configuration) {
            Unit unit;
            Intrinsics3.m34267g(configuration, "configuration");
            FirewallRuleDetailsFragment.this.m21885w0(configuration, this.f22679i);
            RecyclerAssistant recyclerAssistant = FirewallRuleDetailsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                unit = Unit.f31232a;
            } else {
                unit = null;
            }
            if (unit == null) {
                FirewallRuleDetailsFragment firewallRuleDetailsFragment = FirewallRuleDetailsFragment.this;
                RecyclerView recyclerView = this.f22680j;
                Intrinsics3.m34264d(recyclerView);
                firewallRuleDetailsFragment.recyclerAssistant = firewallRuleDetailsFragment.m21872v0(recyclerView, configuration);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<FirewallRuleDetailsViewModel.c> optionalHolder) {
            m22023a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$z */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6226z implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22681a;

        public C6226z(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22681a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22681a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22681a.invoke(obj);
        }
    }

    public FirewallRuleDetailsFragment() {
        C6196J c6196j = new C6196J(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6198L(new C6197K(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FirewallRuleDetailsViewModel.class), new C6199M(lazy5M27661a), new C6200N(null, lazy5M27661a), c6196j);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6195I(null));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: A0 */
    public final void m21836A0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, 0, 0, 0, null, 60, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    @DrawableRes
    /* JADX INFO: renamed from: h0 */
    public final int m21866h0(FirewallIconsState iconState) {
        int i10 = C6220t.f22635a[iconState.ordinal()];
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

    /* JADX INFO: Access modifiers changed from: private */
    @DrawableRes
    /* JADX INFO: renamed from: i0 */
    public final int m21867i0(FirewallIconsState iconState) {
        int i10 = C6220t.f22635a[iconState.ordinal()];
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

    /* JADX INFO: Access modifiers changed from: private */
    @DrawableRes
    /* JADX INFO: renamed from: j0 */
    public final int m21868j0(FirewallIconsState iconState) {
        int i10 = C6220t.f22635a[iconState.ordinal()];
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

    /* JADX INFO: Access modifiers changed from: private */
    @DrawableRes
    /* JADX INFO: renamed from: k0 */
    public final int m21869k0(FirewallIconsState iconState) {
        int i10 = C6220t.f22635a[iconState.ordinal()];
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

    /* JADX INFO: Access modifiers changed from: private */
    @DrawableRes
    /* JADX INFO: renamed from: l0 */
    public final int m21870l0(FirewallIconsState iconState) {
        int i10 = C6220t.f22635a[iconState.ordinal()];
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

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: q0 */
    public final MemCache<String, Icon> m21871q0() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: v0 */
    public final RecyclerAssistant m21872v0(RecyclerView recyclerView, OptionalHolder<FirewallRuleDetailsViewModel.c> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6187A(recyclerView, configurationHolder), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: z0 */
    public final void m21873z0(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C6193G(sourceView), new C6194H(), null, 32, null);
    }

    /* JADX INFO: renamed from: e0 */
    public final void m21874e0() {
        Sequence2<View> children;
        ViewOnTouchListenerC6213m viewOnTouchListenerC6213m = new ViewOnTouchListenerC6213m();
        View view = getView();
        if (view != null) {
            view.setOnTouchListener(viewOnTouchListenerC6213m);
            ViewGroup viewGroup = view instanceof ViewGroup ? (ViewGroup) view : null;
            if (viewGroup == null || (children = ViewGroup2.getChildren(viewGroup)) == null) {
                return;
            }
            Iterator<View> it = children.iterator();
            while (it.hasNext()) {
                it.next().setOnTouchListener(viewOnTouchListenerC6213m);
            }
        }
    }

    /* JADX INFO: renamed from: f0 */
    public final StringBuilder m21875f0(StringBuilder sb, @StringRes int i10, Integer num, Context context) {
        if (num != null) {
            Object[] objArr = {num};
            String string = null;
            if (i10 != 0) {
                try {
                    string = context.getString(i10, Arrays.copyOf(objArr, 1));
                } catch (Throwable unused) {
                }
            }
            sb.append((CharSequence) string);
            Intrinsics3.m34266f(sb, "append(...)");
            sb.append('\n');
            Intrinsics3.m34266f(sb, "append(...)");
        }
        return sb;
    }

    /* JADX INFO: renamed from: g0 */
    public final StringBuilder m21876g0(StringBuilder sb, @StringRes int i10, String str, Context context) {
        if (str != null && str.length() != 0) {
            Object[] objArr = {str};
            String string = null;
            if (i10 != 0) {
                try {
                    string = context.getString(i10, Arrays.copyOf(objArr, 1));
                } catch (Throwable unused) {
                }
            }
            sb.append((CharSequence) string);
        }
        return sb;
    }

    /* JADX INFO: renamed from: m0 */
    public final List<AbstractC1350S<?>> m21877m0(int uid, CustomFirewallRuleBundle customFirewallRule, FirewallRuleDetailsViewModel.c configuration) {
        Boolean internetRoamingState;
        Boolean internetOnCellularIsAllowedWhenScreenTurnedOff;
        Boolean internetOnCellularIsAllowed;
        Boolean internetOnWiFiIsAllowedWhenScreenTurnedOff;
        Boolean internetOnWiFiIsAllowed;
        C6216p c6216p = null;
        C6222v c6222v = (customFirewallRule == null || (internetOnWiFiIsAllowed = customFirewallRule.getInternetOnWiFiIsAllowed()) == null) ? null : new C6222v(this, uid, internetOnWiFiIsAllowed.booleanValue(), configuration);
        C6224x c6224x = (customFirewallRule == null || (internetOnWiFiIsAllowedWhenScreenTurnedOff = customFirewallRule.getInternetOnWiFiIsAllowedWhenScreenTurnedOff()) == null) ? null : new C6224x(this, uid, internetOnWiFiIsAllowedWhenScreenTurnedOff.booleanValue(), configuration);
        C6205e c6205e = (customFirewallRule == null || (internetOnCellularIsAllowed = customFirewallRule.getInternetOnCellularIsAllowed()) == null) ? null : new C6205e(this, uid, internetOnCellularIsAllowed.booleanValue(), configuration);
        C6207g c6207g = (customFirewallRule == null || (internetOnCellularIsAllowedWhenScreenTurnedOff = customFirewallRule.getInternetOnCellularIsAllowedWhenScreenTurnedOff()) == null) ? null : new C6207g(this, uid, internetOnCellularIsAllowedWhenScreenTurnedOff.booleanValue(), configuration);
        if (customFirewallRule != null && (internetRoamingState = customFirewallRule.getInternetRoamingState()) != null) {
            c6216p = new C6216p(this, uid, internetRoamingState.booleanValue(), configuration);
        }
        return Collections4.m28629r(c6222v, c6224x, c6205e, c6207g, c6216p);
    }

    /* JADX INFO: renamed from: n0 */
    public final List<AbstractC1350S<?>> m21878n0(int uid, CustomFirewallRuleBundle customFirewallRule) {
        List listM28614c = CollectionsJVM.m28614c();
        if ((customFirewallRule != null ? customFirewallRule.getInternetOnWiFiIsAllowed() : null) == null) {
            listM28614c.add(new C6221u(uid));
        }
        if ((customFirewallRule != null ? customFirewallRule.getInternetOnWiFiIsAllowedWhenScreenTurnedOff() : null) == null) {
            listM28614c.add(new C6223w(uid));
        }
        if ((customFirewallRule != null ? customFirewallRule.getInternetOnCellularIsAllowed() : null) == null) {
            listM28614c.add(new C6204d(uid));
        }
        if ((customFirewallRule != null ? customFirewallRule.getInternetOnCellularIsAllowedWhenScreenTurnedOff() : null) == null) {
            listM28614c.add(new C6206f(uid));
        }
        if ((customFirewallRule != null ? customFirewallRule.getInternetRoamingState() : null) == null) {
            listM28614c.add(new C6215o(uid));
        }
        return CollectionsJVM.m28612a(listM28614c);
    }

    /* JADX INFO: renamed from: o0 */
    public final String m21879o0(FirewallRuleDetailsViewModel.AppInfo appInfo, Context context) {
        StringBuilder sb = new StringBuilder();
        int i10 = C7996l.f29637a2;
        Object[] objArr = {appInfo.getPackageName()};
        String string = null;
        if (i10 != 0) {
            try {
                string = context.getString(i10, Arrays.copyOf(objArr, 1));
            } catch (Throwable unused) {
            }
        }
        if (string == null) {
            string = "";
        }
        sb.append((CharSequence) string);
        Intrinsics3.m34266f(sb, "append(...)");
        sb.append('\n');
        Intrinsics3.m34266f(sb, "append(...)");
        StringBuilder sbM21876g0 = m21876g0(m21875f0(m21875f0(m21875f0(sb, C7996l.f29552Y1, appInfo.getCategory(), context), C7996l.f29722c2, Integer.valueOf(appInfo.getUid()), context), C7996l.f29680b2, Integer.valueOf(appInfo.getTargetSdk()), context), C7996l.f29765d2, appInfo.getVersionName(), context);
        sbM21876g0.append('\n');
        Intrinsics3.m34266f(sbM21876g0, "append(...)");
        String string2 = m21876g0(sbM21876g0, C7996l.f29510X1, String.valueOf(appInfo.getBuildVersion()), context).toString();
        Intrinsics3.m34266f(string2, "toString(...)");
        return string2;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28253T0, container, false);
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
        Balloon balloon;
        super.onPause();
        BalloonBundle balloonBundle = this.currentlyShownBalloon;
        if (balloonBundle == null || (balloon = balloonBundle.getBalloon()) == null) {
            return;
        }
        balloon.m25984D();
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        int i10 = arguments.getInt("app_uid_key");
        View view = getView();
        if (view != null) {
            FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = m21882s0();
            Context context = view.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            FirewallRuleDetailsViewModel.m4778j(firewallRuleDetailsViewModelM21882s0, context, i10, false, 4, null);
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Bundle arguments = getArguments();
        if (arguments == null) {
            FragmentExtensions.m23993b(this, false, null, 3, null);
            return;
        }
        int i10 = arguments.getInt("app_uid_key");
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        RealTimeLiveData<OptionalHolder<FirewallRuleDetailsViewModel.c>> realTimeLiveDataM4781g = m21882s0().m4781g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM4781g.observe(viewLifecycleOwner, new C6226z(new C6225y(i10, recyclerView)));
        FirewallRuleDetailsViewModel firewallRuleDetailsViewModelM21882s0 = m21882s0();
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        FirewallRuleDetailsViewModel.m4778j(firewallRuleDetailsViewModelM21882s0, context, i10, false, 4, null);
        m21874e0();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: p0, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.CustomFirewallRulesScreen;
    }

    /* JADX INFO: renamed from: r0 */
    public final String m21881r0(boolean trafficFilteringAllowed, Boolean trafficFilteringAllowedByCustomRule, boolean trafficFilteringAllowedByGlobalRule, @StringRes int trafficFilteringAllowedByCustomRuleDescription, @StringRes int trafficFilteringAllowedByGlobalRuleDescription, @StringRes int trafficFilteringBlockedByCustomRuleDescription, @StringRes int trafficFilteringBlockedByGlobalRuleDescription) {
        int i10;
        if (trafficFilteringAllowed) {
            if (!Intrinsics3.m34262b(trafficFilteringAllowedByCustomRule, Boolean.TRUE)) {
                if (Intrinsics3.m34262b(trafficFilteringAllowedByCustomRule, Boolean.FALSE)) {
                    i10 = trafficFilteringBlockedByCustomRuleDescription;
                } else {
                    i10 = trafficFilteringAllowedByGlobalRule ? trafficFilteringAllowedByGlobalRuleDescription : trafficFilteringBlockedByGlobalRuleDescription;
                }
            }
            return FragmentExtensions.m23996e(this, i10, new Object[0], null, 4, null);
        }
        trafficFilteringAllowedByCustomRuleDescription = C7996l.f29559Y8;
        i10 = trafficFilteringAllowedByCustomRuleDescription;
        return FragmentExtensions.m23996e(this, i10, new Object[0], null, 4, null);
    }

    /* JADX INFO: renamed from: s0 */
    public final FirewallRuleDetailsViewModel m21882s0() {
        return (FirewallRuleDetailsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: t0 */
    public final boolean m21883t0(CustomFirewallRuleBundle customFirewallRule) {
        List listM28627p = Collections4.m28627p(Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnWiFiIsAllowed() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnWiFiIsAllowedWhenScreenTurnedOff() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnCellularIsAllowed() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnCellularIsAllowedWhenScreenTurnedOff() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetRoamingState() : null) != null));
        if (!(listM28627p instanceof Collection) || !listM28627p.isEmpty()) {
            Iterator it = listM28627p.iterator();
            while (it.hasNext()) {
                if (!((Boolean) it.next()).booleanValue()) {
                    return false;
                }
            }
        }
        return true;
    }

    /* JADX INFO: renamed from: u0 */
    public final boolean m21884u0(CustomFirewallRuleBundle customFirewallRule) {
        List listM28627p = Collections4.m28627p(Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnWiFiIsAllowed() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnWiFiIsAllowedWhenScreenTurnedOff() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnCellularIsAllowed() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetOnCellularIsAllowedWhenScreenTurnedOff() : null) != null), Boolean.valueOf((customFirewallRule != null ? customFirewallRule.getInternetRoamingState() : null) != null));
        if (!(listM28627p instanceof Collection) || !listM28627p.isEmpty()) {
            Iterator it = listM28627p.iterator();
            while (it.hasNext()) {
                if (((Boolean) it.next()).booleanValue()) {
                    return true;
                }
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: w0 */
    public final void m21885w0(OptionalHolder<FirewallRuleDetailsViewModel.c> configurationHolder, int appUid) {
        Context context;
        int i10;
        int i11;
        FirewallRuleDetailsViewModel.c cVarInvoke;
        FirewallRuleDetailsViewModel.c cVarInvoke2;
        FirewallRuleDetailsViewModel.c cVarInvoke3;
        if (this.transitiveWarningHandler == null && (context = getContext()) != null) {
            C6188B c6188b = new C6188B(configurationHolder);
            FirewallRuleDetailsViewModel.c cVarInvoke4 = c6188b.invoke();
            if (cVarInvoke4 == null || !cVarInvoke4.getUsageAccessGiven() || (cVarInvoke3 = c6188b.invoke()) == null || !cVarInvoke3.getFirewallProtectionEnabled()) {
                i10 = C7996l.f30631x9;
            } else {
                FirewallRuleDetailsViewModel.c cVarInvoke5 = c6188b.invoke();
                if (cVarInvoke5 == null || !cVarInvoke5.getCustomFirewallRulesEnabled()) {
                    i10 = C7996l.f30588w9;
                } else {
                    FirewallRuleDetailsViewModel.c cVarInvoke6 = c6188b.invoke();
                    i10 = (cVarInvoke6 == null || !cVarInvoke6.getTrafficRoutingEnabled()) ? C7996l.f30717z9 : C7996l.f30631x9;
                }
            }
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
            FirewallRuleDetailsViewModel.c cVarInvoke7 = c6188b.invoke();
            if (cVarInvoke7 == null || !cVarInvoke7.getCustomFirewallRulesEnabled() || (cVarInvoke = c6188b.invoke()) == null || !cVarInvoke.getUsageAccessGiven() || (cVarInvoke2 = c6188b.invoke()) == null || !cVarInvoke2.getFirewallProtectionEnabled()) {
                i11 = C7996l.f28545A9;
            } else {
                FirewallRuleDetailsViewModel.c cVarInvoke8 = c6188b.invoke();
                i11 = (cVarInvoke8 == null || !cVarInvoke8.getTrafficRoutingEnabled()) ? C7996l.f30674y9 : C7996l.f28545A9;
            }
            List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, context.getText(i11), (Function1) new C6189C(c6188b, context, appUid), (Function1) new C6190D(c6188b, this, appUid), (InterfaceC10177a) new C6191E(c6188b), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null));
            View view = getView();
            this.transitiveWarningHandler = view != null ? new TransitiveWarningHandler(view, listM28616e) : null;
        }
    }

    /* JADX INFO: renamed from: x0 */
    public final void m21886x0(View anchor, String message) {
        BalloonBundle balloonBundle = this.currentlyShownBalloon;
        if (balloonBundle != null) {
            if (Intrinsics3.m34262b(anchor, balloonBundle.getAnchor())) {
                return;
            } else {
                balloonBundle.getBalloon().m25984D();
            }
        }
        Context context = getContext();
        if (context == null) {
            return;
        }
        Balloon.C7840b c7840b = new Balloon.C7840b(context);
        c7840b.text = message;
        c7840b.dismissWhenClicked = true;
        c7840b.dismissWhenOverlayClicked = false;
        c7840b.dismissWhenLifecycleOnPause = false;
        c7840b.arrowHeight = 0;
        c7840b.arrowWidth = 0;
        c7840b.m26029d(false);
        c7840b.m26030e(DimensionExtensions.m40374c(context, C7988d.f27310c, 0));
        c7840b.m26040o(DimensionExtensions.m40373b(context, C7986b.f27300u));
        c7840b.m26039n(ColorExtensions.m40365a(context, C7986b.f27297r));
        c7840b.m26034i(DimensionExtensions.m40375d(context, C7986b.f27278L));
        c7840b.m26038m(DimensionExtensions.m40375d(context, C7986b.f27279M));
        c7840b.m26028c(ColorExtensions.m40365a(context, C7986b.f27294o));
        Balloon balloonM26026a = c7840b.m26026a();
        Balloon.m25971n0(balloonM26026a, anchor, 0, 0, 6, null);
        this.currentlyShownBalloon = new BalloonBundle(anchor, balloonM26026a);
    }

    /* JADX INFO: renamed from: y0 */
    public final void m21887y0(List<FirewallRuleDetailsViewModel.AppInfo> appInfos, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        Ref4 ref4 = new Ref4();
        ref4.f36707e = "";
        DefaultDialogPackager2.m1302b(activity, "Technical information dialog", null, sourceView, new C6192F(appInfos, this, ref4, activity), 4, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s */
    /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "", "titleId", "summaryId", "", "showSummary", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;ILjava/lang/Integer;Z)V", "g", "I", "getTitleId", "()I", "h", "Ljava/lang/Integer;", "getSummaryId", "()Ljava/lang/Integer;", IntegerTokenConverter.CONVERTER_KEY, "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6219s extends AbstractC1350S<C6219s> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int titleId;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Integer summaryId;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final boolean showSummary;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$a */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f22630e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Integer f22631i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f22632j;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, Integer num, boolean z9) {
                super(3);
                this.f22630e = i10;
                this.f22631i = num;
                this.f22632j = z9;
            }

            /* JADX INFO: renamed from: a */
            public final void m21996a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) view.findViewById(C7990f.f27607E2);
                if (textView != null) {
                    textView.setText(this.f22630e);
                }
                View viewFindViewById = view.findViewById(C7990f.f27618F2);
                Integer num = this.f22631i;
                boolean z9 = this.f22632j;
                TextView textView2 = (TextView) viewFindViewById;
                if (num == null || !z9) {
                    textView2.setVisibility(8);
                } else {
                    textView2.setVisibility(0);
                    textView2.setText(num.intValue());
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21996a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$b */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6219s, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22633e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6219s it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallRuleDetailsFragment$s$c */
        /* JADX INFO: compiled from: FirewallRuleDetailsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/FirewallRuleDetailsFragment$s;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6219s, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f22634e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9) {
                super(1);
                this.f22634e = z9;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6219s it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22634e == it.getShowSummary());
            }
        }

        public C6219s(int i10, Integer num, boolean z9) {
            super(C7991g.f28159D3, new a(i10, num, z9), null, b.f22633e, new c(z9), false, 36, null);
            this.titleId = i10;
            this.summaryId = num;
            this.showSummary = z9;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getShowSummary() {
            return this.showSummary;
        }

        public /* synthetic */ C6219s(FirewallRuleDetailsFragment firewallRuleDetailsFragment, int i10, Integer num, boolean z9, int i11, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? false : z9);
        }
    }
}
