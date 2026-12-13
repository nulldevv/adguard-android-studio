package com.adguard.android.p298ui.fragment.protection.adblocking;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.StringRes;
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
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.fragment.protection.adblocking.AllowListFragment;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.Holder;
import p026C5.OptionalHolder;
import p035D4.Buttons2;
import p035D4.Buttons3;
import p035D4.DialogProgressAnimation;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p225W4.ConstructLEITExtensions;
import p225W4.ShadowExtensions2;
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
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p407m3.Threading;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p554I2.AllowListViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1376n;
import p557N4.C1384v;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RecyclerAdapter;
import p557N4.RecyclerAssistant;
import p557N4.SearchHandlers;
import p557N4.SearchTransformHandlers;
import p557N4.SwipeHandlerGroups;
import p557N4.SwipeHandlers2;
import p557N4.SwipeHandlers4;
import p557N4.SwipeHandlers5;
import p557N4.UniversalViewHolder;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AllowListFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¶\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001:\u0003abcB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ!\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0003J+\u0010\u001a\u001a\u00020\u000e*\b\u0012\u0004\u0012\u00020\u00160\u00152\b\b\u0001\u0010\u0018\u001a\u00020\u00172\b\b\u0002\u0010\u0019\u001a\u00020\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0087\u0002\u00101\u001a\u0002002\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u00162$\u0010\"\u001a \u0012\u0004\u0012\u00020\n\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0 \u0012\u0004\u0012\u00020\u000e0\u001f2*\u0010%\u001a&\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020$\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0 \u0012\u0004\u0012\u00020\u000e0#2$\u0010&\u001a \u0012\u0004\u0012\u00020!\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u000e0 \u0012\u0004\u0012\u00020\u000e0\u001f2\u001e\u0010'\u001a\u001a\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000e0#2\u0018\u0010(\u001a\u0014\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000e0\u001f2\u0012\u0010+\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0*0)2\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020!0*0)2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020.0-H\u0002¢\u0006\u0004\b1\u00102J+\u00105\u001a\u00020\u000e2\u0006\u00103\u001a\u00020\n2\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0 H\u0002¢\u0006\u0004\b5\u00106J3\u0010:\u001a\u00020\u000e2\u0006\u00107\u001a\u00020\u00162\u0012\u00104\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0 2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J3\u0010?\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020!2\u0006\u0010=\u001a\u00020$2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0 H\u0002¢\u0006\u0004\b?\u0010@JC\u0010A\u001a\u00020\u000e2\u0006\u0010<\u001a\u00020!2\u0006\u00107\u001a\u00020\u00162\u0006\u0010=\u001a\u00020$2\u0012\u0010>\u001a\u000e\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u000e0 2\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\bA\u0010BJ\u0017\u0010E\u001a\u00020\u000e2\u0006\u0010D\u001a\u00020CH\u0002¢\u0006\u0004\bE\u0010FJ\u000f\u0010G\u001a\u00020\u000eH\u0002¢\u0006\u0004\bG\u0010\u0003R\u001b\u0010M\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010J\u001a\u0004\bK\u0010LR\u001b\u0010R\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010J\u001a\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010TR\u0018\u0010X\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010WR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0014\u0010`\u001a\u00020]8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b^\u0010_¨\u0006d"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "LP1/j;", "<init>", "()V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "Le7/E;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "P", "()Lz/e;", "onDestroyView", "Ljava/lang/ref/WeakReference;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "", "mistakeId", "type", "W", "(Ljava/lang/ref/WeakReference;II)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "searchView", "Lkotlin/Function2;", "Lkotlin/Function1;", "", "showAddExclusionDialog", "Lkotlin/Function3;", "", "showEditExclusionDialog", "removeExclusion", "restoreExclusion", "setExclusionState", "Lkotlin/Function0;", "", "allExclusions", "disabledExclusions", "LC5/b;", "LI2/g$b;", "configurationHolder", "LN4/Q;", "U", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/o;Lkotlin/jvm/functions/Function2;Lt7/a;Lt7/a;LC5/b;)LN4/Q;", "sourceView", "addExclusionToRecycler", "V", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "inputView", "Ly4/b;", "dialog", "N", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Ly4/b;)V", "exclusion", "enabled", "editRuleInRecycler", "Y", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "O", "(Ljava/lang/String;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;ZLkotlin/jvm/functions/Function1;Ly4/b;)V", "Landroid/widget/ImageView;", "option", "S", "(Landroid/widget/ImageView;)V", "Z", "Lm3/N;", "m", "Le7/g;", "Q", "()Lm3/N;", "threading", "LI2/g;", "n", "R", "()LI2/g;", "vm", "o", "LN4/Q;", "recyclerAssistant", "p", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "collapsedSearchView", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "q", "Lcom/adguard/mobile/multikit/common/ui/view/collapsing/CollapsingView;", "collapsingView", "Lg5/q;", "r", "Lg5/q;", "softInputModeAssistant", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AllowListFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public ConstructLEIT collapsedSearchView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public CollapsingView collapsingView;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BY\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\n0\u0007\u0012$\u0010\u000e\u001a \u0012\u0004\u0012\u00020\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\n0\r\u0012\u0004\u0012\u00020\n0\u0007¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "", "title", "LX4/a;", "colorStrategy", "Lkotlin/Function2;", "", "", "Le7/E;", "setExclusionState", "Landroid/view/View;", "Lkotlin/Function1;", "showAddExclusionDialog", "<init>", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;ILX4/a;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;)V", "g", "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5879a extends C1384v<C5879a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ AllowListFragment f21255h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f21256e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Function2<View, Function1<? super String, Unit>, Unit> f21257i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AllowListFragment f21258j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function2<String, Boolean, Unit> f21259k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f21260l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "rule", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11358a extends Lambda implements Function1<String, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecyclerAdapter.b f21261e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllowListFragment f21262i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Function2<String, Boolean, Unit> f21263j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ ColorStrategy f21264k;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11358a(RecyclerAdapter.b bVar, AllowListFragment allowListFragment, Function2<? super String, ? super Boolean, Unit> function2, ColorStrategy colorStrategy) {
                    super(1);
                    this.f21261e = bVar;
                    this.f21262i = allowListFragment;
                    this.f21263j = function2;
                    this.f21264k = colorStrategy;
                }

                /* JADX INFO: renamed from: a */
                public final void m21076a(String rule) {
                    Intrinsics3.m34267g(rule, "rule");
                    this.f21261e.m8633f(new C5880b(this.f21262i, rule, true, (Function2<? super String, ? super Boolean, Unit>) this.f21263j, this.f21264k));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m21076a(str);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, Function2<? super View, ? super Function1<? super String, Unit>, Unit> function2, AllowListFragment allowListFragment, Function2<? super String, ? super Boolean, Unit> function3, ColorStrategy colorStrategy) {
                super(3);
                this.f21256e = i10;
                this.f21257i = function2;
                this.f21258j = allowListFragment;
                this.f21259k = function3;
                this.f21260l = colorStrategy;
            }

            /* JADX INFO: renamed from: c */
            public static final void m21074c(Function2 showAddExclusionDialog, ConstructITI view, RecyclerAdapter.b assistant, AllowListFragment this$0, Function2 setExclusionState, ColorStrategy colorStrategy, View view2) {
                Intrinsics3.m34267g(showAddExclusionDialog, "$showAddExclusionDialog");
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(setExclusionState, "$setExclusionState");
                Intrinsics3.m34267g(colorStrategy, "$colorStrategy");
                showAddExclusionDialog.mo40893invoke(view, new C11358a(assistant, this$0, setExclusionState, colorStrategy));
            }

            /* JADX INFO: renamed from: b */
            public final void m21075b(UniversalViewHolder.a aVar, final ConstructITI view, final RecyclerAdapter.b assistant) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                view.setMiddleTitle(this.f21256e);
                final Function2<View, Function1<? super String, Unit>, Unit> function2 = this.f21257i;
                final AllowListFragment allowListFragment = this.f21258j;
                final Function2<String, Boolean, Unit> function3 = this.f21259k;
                final ColorStrategy colorStrategy = this.f21260l;
                view.setOnClickListener(new View.OnClickListener() { // from class: e2.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        AllowListFragment.C5879a.a.m21074c(function2, view, assistant, allowListFragment, function3, colorStrategy, view2);
                    }
                });
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitleColorByAttr(C7986b.f27275I);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m21075b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5879a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21265e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5879a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$a$c */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5879a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21266e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5879a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5879a(@StringRes AllowListFragment allowListFragment, int i10, ColorStrategy colorStrategy, Function2<? super String, ? super Boolean, Unit> setExclusionState, Function2<? super View, ? super Function1<? super String, Unit>, Unit> showAddExclusionDialog) {
            super(new a(i10, showAddExclusionDialog, allowListFragment, setExclusionState, colorStrategy), null, b.f21265e, c.f21266e, false, 18, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(setExclusionState, "setExclusionState");
            Intrinsics3.m34267g(showAddExclusionDialog, "showAddExclusionDialog");
            this.f21255h = allowListFragment;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$c */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$c;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5881c extends AbstractC1350S<C5881c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$c$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f21285e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m21087a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m21087a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$c$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$c;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5881c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f21286e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5881c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$c$c */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$c;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5881c, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f21287e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5881c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5881c() {
            super(C7991g.f28390n4, a.f21285e, null, b.f21286e, c.f21287e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5882d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f21288e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllowListFragment f21289i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<String, Unit> f21290j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Dialog f21291k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$d$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21292a;

            static {
                int[] iArr = new int[AllowListViewModel.a.values().length];
                try {
                    iArr[AllowListViewModel.a.Added.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AllowListViewModel.a.NotValidError.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AllowListViewModel.a.DuplicateError.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AllowListViewModel.a.EmptyFieldError.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f21292a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5882d(ConstructLEIT constructLEIT, AllowListFragment allowListFragment, Function1<? super String, Unit> function1, Dialog dialog) {
            super(0);
            this.f21288e = constructLEIT;
            this.f21289i = allowListFragment;
            this.f21290j = function1;
            this.f21291k = dialog;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String trimmedText = this.f21288e.getTrimmedText();
            if (trimmedText == null) {
                trimmedText = "";
            }
            WeakReference<ConstructLEIT> weakReference = new WeakReference<>(this.f21288e);
            int i10 = a.f21292a[this.f21289i.m21066R().m5700h(trimmedText).m35048c().ordinal()];
            if (i10 == 1) {
                this.f21290j.invoke(trimmedText);
                RecyclerAssistant recyclerAssistant = this.f21289i.recyclerAssistant;
                if (recyclerAssistant != null) {
                    recyclerAssistant.m8658a();
                }
                this.f21291k.dismiss();
                return;
            }
            if (i10 == 2) {
                this.f21289i.m21070W(weakReference, C7996l.f30150m1, 1);
                return;
            }
            if (i10 == 3) {
                this.f21289i.m21070W(weakReference, C7996l.f30236o1, 1);
            } else if (i10 != 4) {
                this.f21289i.m21070W(weakReference, C7996l.f30150m1, 1);
            } else {
                this.f21289i.m21070W(weakReference, C7996l.f30193n1, 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$e */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5883e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f21293e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllowListFragment f21294i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f21295j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ boolean f21296k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function1<String, Unit> f21297l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Dialog f21298m;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$e$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f21299a;

            static {
                int[] iArr = new int[AllowListViewModel.a.values().length];
                try {
                    iArr[AllowListViewModel.a.Edited.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AllowListViewModel.a.SameValueError.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[AllowListViewModel.a.NotValidError.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[AllowListViewModel.a.DuplicateError.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[AllowListViewModel.a.EmptyFieldError.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f21299a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5883e(ConstructLEIT constructLEIT, AllowListFragment allowListFragment, String str, boolean z9, Function1<? super String, Unit> function1, Dialog dialog) {
            super(0);
            this.f21293e = constructLEIT;
            this.f21294i = allowListFragment;
            this.f21295j = str;
            this.f21296k = z9;
            this.f21297l = function1;
            this.f21298m = dialog;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            String trimmedText = this.f21293e.getTrimmedText();
            if (trimmedText == null) {
                trimmedText = "";
            }
            WeakReference<ConstructLEIT> weakReference = new WeakReference<>(this.f21293e);
            int i10 = a.f21299a[this.f21294i.m21066R().m5704l(this.f21295j, trimmedText, this.f21296k).m35048c().ordinal()];
            if (i10 == 1) {
                this.f21297l.invoke(trimmedText);
                RecyclerAssistant recyclerAssistant = this.f21294i.recyclerAssistant;
                if (recyclerAssistant != null) {
                    recyclerAssistant.m8658a();
                }
                this.f21298m.dismiss();
                return;
            }
            if (i10 == 2) {
                this.f21298m.dismiss();
                return;
            }
            if (i10 == 3) {
                this.f21294i.m21070W(weakReference, C7996l.f30150m1, 1);
                return;
            }
            if (i10 == 4) {
                this.f21294i.m21070W(weakReference, C7996l.f30236o1, 1);
            } else if (i10 != 5) {
                this.f21294i.m21070W(weakReference, C7996l.f30150m1, 1);
            } else {
                this.f21294i.m21070W(weakReference, C7996l.f30193n1, 1);
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/g$b;", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5884f extends Lambda implements Function1<OptionalHolder<AllowListViewModel.b>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f21300e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructITS f21301i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ AllowListFragment f21302j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ RecyclerView f21303k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConstructLEIT f21304l;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class a extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllowListFragment f21305e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AllowListFragment allowListFragment) {
                super(0);
                this.f21305e = allowListFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return this.f21305e.m21066R().m5708p();
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllowListFragment f21306e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AllowListFragment allowListFragment) {
                super(1);
                this.f21306e = allowListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21091a(boolean z9) {
                this.f21306e.m21066R().m5713v(z9);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m21091a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$c */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"Landroid/view/View;", "sourceView", "Lkotlin/Function1;", "", "Le7/E;", "onSaveAction", "a", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function2<View, Function1<? super String, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllowListFragment f21307e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AllowListFragment allowListFragment) {
                super(2);
                this.f21307e = allowListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21092a(View sourceView, Function1<? super String, Unit> onSaveAction) {
                Intrinsics3.m34267g(sourceView, "sourceView");
                Intrinsics3.m34267g(onSaveAction, "onSaveAction");
                this.f21307e.m21069V(sourceView, onSaveAction);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(View view, Function1<? super String, ? extends Unit> function1) {
                m21092a(view, function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$d */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00050\u0004H\n¢\u0006\u0004\b\u0007\u0010\b"}, m34209d2 = {"", "exclusion", "", "enabled", "Lkotlin/Function1;", "Le7/E;", "editRuleInRecycler", "a", "(Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10191o<String, Boolean, Function1<? super String, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllowListFragment f21308e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(AllowListFragment allowListFragment) {
                super(3);
                this.f21308e = allowListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21093a(String exclusion, boolean z9, Function1<? super String, Unit> editRuleInRecycler) {
                Intrinsics3.m34267g(exclusion, "exclusion");
                Intrinsics3.m34267g(editRuleInRecycler, "editRuleInRecycler");
                this.f21308e.m21071Y(exclusion, z9, editRuleInRecycler);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(String str, Boolean bool, Function1<? super String, ? extends Unit> function1) {
                m21093a(str, bool.booleanValue(), function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$e */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class e extends FunctionReferenceImpl implements Function2<String, Function1<? super Integer, ? extends Unit>, Unit> {
            public e(Object obj) {
                super(2, obj, AllowListViewModel.class, "removeExclusion", "removeExclusion(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m21094b(String p10, Function1<? super Integer, Unit> p11) {
                Intrinsics3.m34267g(p10, "p0");
                Intrinsics3.m34267g(p11, "p1");
                ((AllowListViewModel) this.receiver).m5711t(p10, p11);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Function1<? super Integer, ? extends Unit> function1) {
                m21094b(str, function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$f */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class f extends FunctionReferenceImpl implements InterfaceC10191o<Integer, String, Boolean, Unit> {
            public f(Object obj) {
                super(3, obj, AllowListViewModel.class, "restoreExclusion", "restoreExclusion(ILjava/lang/String;Z)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m21095b(int i10, String p10, boolean z9) {
                Intrinsics3.m34267g(p10, "p1");
                ((AllowListViewModel) this.receiver).m5712u(i10, p10, z9);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(Integer num, String str, Boolean bool) {
                m21095b(num.intValue(), str, bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$g */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class g extends FunctionReferenceImpl implements Function2<String, Boolean, Unit> {
            public g(Object obj) {
                super(2, obj, AllowListViewModel.class, "setExclusionState", "setExclusionState(Ljava/lang/String;Z)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m21096b(String p10, boolean z9) {
                Intrinsics3.m34267g(p10, "p0");
                ((AllowListViewModel) this.receiver).m5714w(p10, z9);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Boolean bool) {
                m21096b(str, bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$f$h */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001H\n¢\u0006\u0002\b\u0003"}, m34209d2 = {"<anonymous>", "", "", "invoke"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class h extends Lambda implements InterfaceC10177a<List<? extends String>> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllowListFragment f21309e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(AllowListFragment allowListFragment) {
                super(0);
                this.f21309e = allowListFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public final List<? extends String> invoke() {
                return this.f21309e.m21066R().m5706n();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5884f(ImageView imageView, ConstructITS constructITS, AllowListFragment allowListFragment, RecyclerView recyclerView, ConstructLEIT constructLEIT) {
            super(1);
            this.f21300e = imageView;
            this.f21301i = constructITS;
            this.f21302j = allowListFragment;
            this.f21303k = recyclerView;
            this.f21304l = constructLEIT;
        }

        /* JADX INFO: renamed from: a */
        public final void m21090a(OptionalHolder<AllowListViewModel.b> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            AllowListViewModel.b bVarM1363a = configurationHolder.m1363a();
            if (bVarM1363a == null) {
                return;
            }
            ImageView imageView = this.f21300e;
            if (imageView != null) {
                ViewColorStrategyExtensions.m13526g(imageView, bVarM1363a.getColorStrategy());
            }
            ViewColorStrategyExtensions.m13528i(this.f21301i, bVarM1363a.getColorStrategy(), C7989e.f27469h3, C7989e.f27474i3);
            this.f21301i.m24350w(bVarM1363a.getAllowListEnabled(), new b(this.f21302j));
            ConstructITS constructITS = this.f21301i;
            Intrinsics3.m34266f(constructITS, "$switch");
            ViewColorStrategyExtensions.m13527h(constructITS, bVarM1363a.getColorStrategy());
            RecyclerAssistant recyclerAssistant = this.f21302j.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            AllowListFragment allowListFragment = this.f21302j;
            RecyclerView recyclerView = this.f21303k;
            Intrinsics3.m34264d(recyclerView);
            ShadowExtensions2.m13025h(recyclerView, new View[0], null, 2, null);
            Unit unit = Unit.f31232a;
            Intrinsics3.m34266f(recyclerView, "also(...)");
            allowListFragment.recyclerAssistant = allowListFragment.m21068U(recyclerView, this.f21304l, new c(this.f21302j), new d(this.f21302j), new e(this.f21302j.m21066R()), new f(this.f21302j.m21066R()), new g(this.f21302j.m21066R()), new h(this.f21302j), new a(this.f21302j), configurationHolder);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<AllowListViewModel.b> optionalHolder) {
            m21090a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$g */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5885g implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f21310a;

        public C5885g(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f21310a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f21310a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f21310a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5886h extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f21312i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f21313e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f21314i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AllowListFragment f21315j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11360a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f21316e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f21317i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AllowListFragment f21318j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11361a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AllowListFragment f21319e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AllowListFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11362a extends Lambda implements Function1<Buttons3, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ AllowListFragment f21320e;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AllowListFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11363a extends Lambda implements Function1<Buttons2, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ AllowListFragment f21321e;

                            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$a$a$a$a$a$a, reason: collision with other inner class name */
                            /* JADX INFO: compiled from: AllowListFragment.kt */
                            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                            public static final class C11364a extends Lambda implements InterfaceC10177a<Unit> {

                                /* JADX INFO: renamed from: e */
                                public final /* synthetic */ AllowListFragment f21322e;

                                /* JADX INFO: renamed from: i */
                                public final /* synthetic */ DialogProgressAnimation f21323i;

                                /* JADX INFO: renamed from: j */
                                public final /* synthetic */ Dialog f21324j;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C11364a(AllowListFragment allowListFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                                    super(0);
                                    this.f21322e = allowListFragment;
                                    this.f21323i = dialogProgressAnimation;
                                    this.f21324j = dialog;
                                }

                                @Override // p488t7.InterfaceC10177a
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f31232a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    if (this.f21322e.m21066R().m5705m()) {
                                        RecyclerAssistant recyclerAssistant = this.f21322e.recyclerAssistant;
                                        if (recyclerAssistant != null) {
                                            recyclerAssistant.m8658a();
                                        }
                                    } else {
                                        this.f21322e.m21072Z();
                                    }
                                    this.f21323i.stop();
                                    this.f21324j.dismiss();
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11363a(AllowListFragment allowListFragment) {
                                super(1);
                                this.f21321e = allowListFragment;
                            }

                            /* JADX INFO: renamed from: c */
                            public static final void m21102c(AllowListFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                                Intrinsics3.m34267g(this$0, "this$0");
                                Intrinsics3.m34267g(dialog, "dialog");
                                Intrinsics3.m34267g(progress, "progress");
                                progress.start();
                                this$0.m21060Q().getBackground().mo34931d(new C11364a(this$0, progress, dialog));
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m21103b(Buttons2 positive) {
                                Intrinsics3.m34267g(positive, "$this$positive");
                                positive.getText().m29804h(C7996l.f30408s1);
                                final AllowListFragment allowListFragment = this.f21321e;
                                positive.m1757e(new DialogInterface.b() { // from class: e2.g
                                    @Override // p539y4.DialogInterface.b
                                    /* JADX INFO: renamed from: a */
                                    public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                        AllowListFragment.C5886h.a.C11360a.C11361a.C11362a.C11363a.m21102c(allowListFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                                    }
                                });
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                                m21103b(buttons2);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11362a(AllowListFragment allowListFragment) {
                            super(1);
                            this.f21320e = allowListFragment;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m21100a(Buttons3 buttons) {
                            Intrinsics3.m34267g(buttons, "$this$buttons");
                            buttons.m1771q(new C11363a(this.f21320e));
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                            m21100a(buttons3);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11361a(AllowListFragment allowListFragment) {
                        super(1);
                        this.f21319e = allowListFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21099a(DefaultDialogPackager defaultDialog) {
                        Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                        defaultDialog.getTitle().m29804h(C7996l.f30666y1);
                        defaultDialog.m1281o().m1315g(C7996l.f30537v1);
                        defaultDialog.m1296A(new C11362a(this.f21319e));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                        m21099a(defaultDialogPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11360a(FragmentActivity fragmentActivity, ImageView imageView, AllowListFragment allowListFragment) {
                    super(0);
                    this.f21316e = fragmentActivity;
                    this.f21317i = imageView;
                    this.f21318j = allowListFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DefaultDialogPackager2.m1302b(this.f21316e, "AllowList Enable all exclusions dialog", null, this.f21317i, new C11361a(this.f21318j), 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FragmentActivity fragmentActivity, ImageView imageView, AllowListFragment allowListFragment) {
                super(1);
                this.f21313e = fragmentActivity;
                this.f21314i = imageView;
                this.f21315j = allowListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21098a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11360a(this.f21313e, this.f21314i, this.f21315j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m21098a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FragmentActivity f21325e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f21326i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AllowListFragment f21327j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f21328e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f21329i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AllowListFragment f21330j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11365a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AllowListFragment f21331e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AllowListFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11366a extends Lambda implements Function1<Buttons3, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ AllowListFragment f21332e;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AllowListFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11367a extends Lambda implements Function1<Buttons2, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ AllowListFragment f21333e;

                            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$b$a$a$a$a$a, reason: collision with other inner class name */
                            /* JADX INFO: compiled from: AllowListFragment.kt */
                            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                            public static final class C11368a extends Lambda implements InterfaceC10177a<Unit> {

                                /* JADX INFO: renamed from: e */
                                public final /* synthetic */ AllowListFragment f21334e;

                                /* JADX INFO: renamed from: i */
                                public final /* synthetic */ DialogProgressAnimation f21335i;

                                /* JADX INFO: renamed from: j */
                                public final /* synthetic */ Dialog f21336j;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C11368a(AllowListFragment allowListFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                                    super(0);
                                    this.f21334e = allowListFragment;
                                    this.f21335i = dialogProgressAnimation;
                                    this.f21336j = dialog;
                                }

                                @Override // p488t7.InterfaceC10177a
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f31232a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    if (this.f21334e.m21066R().m5703k()) {
                                        RecyclerAssistant recyclerAssistant = this.f21334e.recyclerAssistant;
                                        if (recyclerAssistant != null) {
                                            recyclerAssistant.m8658a();
                                        }
                                    } else {
                                        this.f21334e.m21072Z();
                                    }
                                    this.f21335i.stop();
                                    this.f21336j.dismiss();
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11367a(AllowListFragment allowListFragment) {
                                super(1);
                                this.f21333e = allowListFragment;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            /* JADX INFO: renamed from: c */
                            public static final void m21108c(AllowListFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                                Intrinsics3.m34267g(this$0, "this$0");
                                Intrinsics3.m34267g(dialog, "dialog");
                                Intrinsics3.m34267g(progress, "progress");
                                progress.start();
                                this$0.m21060Q().getBackground().mo34931d(new C11368a(this$0, progress, dialog));
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m21109b(Buttons2 negative) {
                                Intrinsics3.m34267g(negative, "$this$negative");
                                negative.getText().m29804h(C7996l.f30365r1);
                                final AllowListFragment allowListFragment = this.f21333e;
                                negative.m1757e(new DialogInterface.b() { // from class: e2.h
                                    @Override // p539y4.DialogInterface.b
                                    /* JADX INFO: renamed from: a */
                                    public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                        AllowListFragment.C5886h.b.a.C11365a.C11366a.C11367a.m21108c(allowListFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                                    }
                                });
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                                m21109b(buttons2);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11366a(AllowListFragment allowListFragment) {
                            super(1);
                            this.f21332e = allowListFragment;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m21106a(Buttons3 buttons) {
                            Intrinsics3.m34267g(buttons, "$this$buttons");
                            buttons.m1774w(true);
                            buttons.m1769m(new C11367a(this.f21332e));
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                            m21106a(buttons3);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11365a(AllowListFragment allowListFragment) {
                        super(1);
                        this.f21331e = allowListFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21105a(DefaultDialogPackager defaultDialog) {
                        Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                        defaultDialog.getTitle().m29804h(C7996l.f30623x1);
                        defaultDialog.m1281o().m1315g(C7996l.f30494u1);
                        defaultDialog.m1296A(new C11366a(this.f21331e));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                        m21105a(defaultDialogPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FragmentActivity fragmentActivity, ImageView imageView, AllowListFragment allowListFragment) {
                    super(0);
                    this.f21328e = fragmentActivity;
                    this.f21329i = imageView;
                    this.f21330j = allowListFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DefaultDialogPackager2.m1302b(this.f21328e, "AllowList Disable all exclusions dialog", null, this.f21329i, new C11365a(this.f21330j), 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(FragmentActivity fragmentActivity, ImageView imageView, AllowListFragment allowListFragment) {
                super(1);
                this.f21325e = fragmentActivity;
                this.f21326i = imageView;
                this.f21327j = allowListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21104a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f21325e, this.f21326i, this.f21327j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m21104a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f21337e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ FragmentActivity f21338i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AllowListFragment f21339j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c$a */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ FragmentActivity f21340e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ImageView f21341i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ AllowListFragment f21342j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11369a extends Lambda implements Function1<DefaultDialogPackager, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ AllowListFragment f21343e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AllowListFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11370a extends Lambda implements Function1<Buttons3, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ AllowListFragment f21344e;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c$a$a$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AllowListFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11371a extends Lambda implements Function1<Buttons2, Unit> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ AllowListFragment f21345e;

                            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$h$c$a$a$a$a$a, reason: collision with other inner class name */
                            /* JADX INFO: compiled from: AllowListFragment.kt */
                            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                            public static final class C11372a extends Lambda implements InterfaceC10177a<Unit> {

                                /* JADX INFO: renamed from: e */
                                public final /* synthetic */ AllowListFragment f21346e;

                                /* JADX INFO: renamed from: i */
                                public final /* synthetic */ DialogProgressAnimation f21347i;

                                /* JADX INFO: renamed from: j */
                                public final /* synthetic */ Dialog f21348j;

                                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                                public C11372a(AllowListFragment allowListFragment, DialogProgressAnimation dialogProgressAnimation, Dialog dialog) {
                                    super(0);
                                    this.f21346e = allowListFragment;
                                    this.f21347i = dialogProgressAnimation;
                                    this.f21348j = dialog;
                                }

                                @Override // p488t7.InterfaceC10177a
                                public /* bridge */ /* synthetic */ Unit invoke() {
                                    invoke2();
                                    return Unit.f31232a;
                                }

                                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                                public final void invoke2() {
                                    if (this.f21346e.m21066R().m5702j()) {
                                        RecyclerAssistant recyclerAssistant = this.f21346e.recyclerAssistant;
                                        if (recyclerAssistant != null) {
                                            recyclerAssistant.m8658a();
                                        }
                                    } else {
                                        this.f21346e.m21072Z();
                                    }
                                    this.f21347i.stop();
                                    this.f21348j.dismiss();
                                }
                            }

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11371a(AllowListFragment allowListFragment) {
                                super(1);
                                this.f21345e = allowListFragment;
                            }

                            /* JADX INFO: Access modifiers changed from: private */
                            /* JADX INFO: renamed from: c */
                            public static final void m21114c(AllowListFragment this$0, Dialog dialog, DialogProgressAnimation progress) {
                                Intrinsics3.m34267g(this$0, "this$0");
                                Intrinsics3.m34267g(dialog, "dialog");
                                Intrinsics3.m34267g(progress, "progress");
                                progress.start();
                                this$0.m21060Q().getBackground().mo34931d(new C11372a(this$0, progress, dialog));
                            }

                            /* JADX INFO: renamed from: b */
                            public final void m21115b(Buttons2 negative) {
                                Intrinsics3.m34267g(negative, "$this$negative");
                                negative.getText().m29804h(C7996l.f30322q1);
                                final AllowListFragment allowListFragment = this.f21345e;
                                negative.m1757e(new DialogInterface.b() { // from class: e2.i
                                    @Override // p539y4.DialogInterface.b
                                    /* JADX INFO: renamed from: a */
                                    public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                                        AllowListFragment.C5886h.c.a.C11369a.C11370a.C11371a.m21114c(allowListFragment, (Dialog) dialogInterface, dialogProgressAnimation);
                                    }
                                });
                            }

                            @Override // p568kotlin.jvm.functions.Function1
                            public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                                m21115b(buttons2);
                                return Unit.f31232a;
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11370a(AllowListFragment allowListFragment) {
                            super(1);
                            this.f21344e = allowListFragment;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m21112a(Buttons3 buttons) {
                            Intrinsics3.m34267g(buttons, "$this$buttons");
                            buttons.m1774w(true);
                            buttons.m1769m(new C11371a(this.f21344e));
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                            m21112a(buttons3);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11369a(AllowListFragment allowListFragment) {
                        super(1);
                        this.f21343e = allowListFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21111a(DefaultDialogPackager defaultDialog) {
                        Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
                        defaultDialog.getTitle().m29804h(C7996l.f30580w1);
                        defaultDialog.m1281o().m1315g(C7996l.f30451t1);
                        defaultDialog.m1296A(new C11370a(this.f21343e));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
                        m21111a(defaultDialogPackager);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(FragmentActivity fragmentActivity, ImageView imageView, AllowListFragment allowListFragment) {
                    super(0);
                    this.f21340e = fragmentActivity;
                    this.f21341i = imageView;
                    this.f21342j = allowListFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    DefaultDialogPackager2.m1302b(this.f21340e, "AllowList Clear all exclusions dialog", null, this.f21341i, new C11369a(this.f21342j), 4, null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ImageView imageView, FragmentActivity fragmentActivity, AllowListFragment allowListFragment) {
                super(1);
                this.f21337e = imageView;
                this.f21338i = fragmentActivity;
                this.f21339j = allowListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21110a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f21337e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f21338i, this.f21337e, this.f21339j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m21110a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5886h(ImageView imageView) {
            super(1);
            this.f21312i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m21097a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            FragmentActivity activity = AllowListFragment.this.getActivity();
            if (activity == null) {
                return;
            }
            popup.m7708c(C7990f.f28006o3, new a(activity, this.f21312i, AllowListFragment.this));
            popup.m7708c(C7990f.f27772T2, new b(activity, this.f21312i, AllowListFragment.this));
            popup.m7708c(C7990f.f27884d2, new c(this.f21312i, activity, AllowListFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m21097a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5887i extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f21349e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<AllowListViewModel.b> f21350i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ InterfaceC10177a<List<String>> f21351j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ AllowListFragment f21352k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ Function2<String, Boolean, Unit> f21353l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ Function2<View, Function1<? super String, Unit>, Unit> f21354m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ InterfaceC10177a<List<String>> f21355n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ Function2<String, Function1<? super Integer, Unit>, Unit> f21356o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ InterfaceC10191o<Integer, String, Boolean, Unit> f21357p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ InterfaceC10191o<String, Boolean, Function1<? super String, Unit>, Unit> f21358q;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<AllowListViewModel.b> f21359e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10177a<List<String>> f21360i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AllowListFragment f21361j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function2<String, Boolean, Unit> f21362k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function2<View, Function1<? super String, Unit>, Unit> f21363l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ InterfaceC10177a<List<String>> f21364m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(OptionalHolder<AllowListViewModel.b> optionalHolder, InterfaceC10177a<? extends List<String>> interfaceC10177a, AllowListFragment allowListFragment, Function2<? super String, ? super Boolean, Unit> function2, Function2<? super View, ? super Function1<? super String, Unit>, Unit> function3, InterfaceC10177a<? extends List<String>> interfaceC10177a2) {
                super(1);
                this.f21359e = optionalHolder;
                this.f21360i = interfaceC10177a;
                this.f21361j = allowListFragment;
                this.f21362k = function2;
                this.f21363l = function3;
                this.f21364m = interfaceC10177a2;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                AllowListViewModel.b bVarM1363a = this.f21359e.m1363a();
                if (bVarM1363a == null) {
                    return;
                }
                List<String> listInvoke = this.f21360i.invoke();
                entities.add(new C5879a(this.f21361j, C7996l.f29936h1, bVarM1363a.getColorStrategy(), this.f21362k, this.f21363l));
                List<String> listInvoke2 = this.f21364m.invoke();
                AllowListFragment allowListFragment = this.f21361j;
                Function2<String, Boolean, Unit> function2 = this.f21362k;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listInvoke2, 10));
                for (String str : listInvoke2) {
                    arrayList.add(new C5880b(allowListFragment, str, !listInvoke.contains(str), function2, bVarM1363a.getColorStrategy()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AllowListFragment f21365e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$a */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/V;", "Le7/E;", "a", "(LN4/V;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SearchTransformHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final a f21366e = new a();

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u00002\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "it", "a", "(Ljava/util/List;)Ljava/util/List;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11373a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, List<? extends AbstractC1350S<?>>> {

                    /* JADX INFO: renamed from: e */
                    public static final C11373a f21367e = new C11373a();

                    public C11373a() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final List<AbstractC1350S<?>> invoke(List<? extends AbstractC1350S<?>> it) {
                        Intrinsics3.m34267g(it, "it");
                        ArrayList arrayList = new ArrayList();
                        for (Object obj : it) {
                            if (obj instanceof C5880b) {
                                arrayList.add(obj);
                            }
                        }
                        return arrayList;
                    }
                }

                public a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m21118a(SearchTransformHandlers entitiesToFilter) {
                    Intrinsics3.m34267g(entitiesToFilter, "$this$entitiesToFilter");
                    entitiesToFilter.m8678d(C11373a.f21367e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SearchTransformHandlers searchTransformHandlers) {
                    m21118a(searchTransformHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11374b extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final C11374b f21368e = new C11374b();

                public C11374b() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String it) {
                    Holder<String> holderM21081k;
                    String strM1361a;
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(it, "it");
                    C5880b c5880b = filterWithNormalizedQuery instanceof C5880b ? (C5880b) filterWithNormalizedQuery : null;
                    return Boolean.valueOf((c5880b == null || (holderM21081k = c5880b.m21081k()) == null || (strM1361a = holderM21081k.m1361a()) == null) ? false : Strings2.m9014N(strM1361a, it, true));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$b$c */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final c f21369e = new c();

                public c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m21121a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m21121a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(AllowListFragment allowListFragment) {
                super(1);
                this.f21365e = allowListFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m21117a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                search.m8665a(a.f21366e);
                SearchQueryNormalization.m37725a(search, C11374b.f21368e);
                search.m8672h(this.f21365e.new C5881c(), c.f21369e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m21117a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Function2<String, Function1<? super Integer, Unit>, Unit> f21370e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ InterfaceC10191o<Integer, String, Boolean, Unit> f21371i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ InterfaceC10191o<String, Boolean, Function1<? super String, Unit>, Unit> f21372j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<SwipeHandlers5, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<String, Function1<? super Integer, Unit>, Unit> f21373e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ InterfaceC10191o<Integer, String, Boolean, Unit> f21374i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11375a extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11375a f21375e = new C11375a();

                    public C11375a() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf(swipeIf instanceof C5880b);
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$b */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Function2<String, Function1<? super Integer, Unit>, Unit> f21376e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<InterfaceC10177a<Integer>> f21377i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AllowListFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(I)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11376a extends Lambda implements Function1<Integer, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Ref4<InterfaceC10177a<Integer>> f21378e;

                        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$b$a$a, reason: collision with other inner class name */
                        /* JADX INFO: compiled from: AllowListFragment.kt */
                        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
                        public static final class C11377a extends Lambda implements InterfaceC10177a<Integer> {

                            /* JADX INFO: renamed from: e */
                            public final /* synthetic */ int f21379e;

                            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                            public C11377a(int i10) {
                                super(0);
                                this.f21379e = i10;
                            }

                            @Override // p488t7.InterfaceC10177a
                            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                            public final Integer invoke() {
                                return Integer.valueOf(this.f21379e);
                            }
                        }

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11376a(Ref4<InterfaceC10177a<Integer>> ref4) {
                            super(1);
                            this.f21378e = ref4;
                        }

                        /* JADX WARN: Type inference failed for: r1v0, types: [T, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$b$a$a] */
                        /* JADX INFO: renamed from: a */
                        public final void m21126a(int i10) {
                            this.f21378e.f36707e = new C11377a(i10);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
                            m21126a(num.intValue());
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public b(Function2<? super String, ? super Function1<? super Integer, Unit>, Unit> function2, Ref4<InterfaceC10177a<Integer>> ref4) {
                        super(1);
                        this.f21376e = function2;
                        this.f21377i = ref4;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21125a(AbstractC1350S<?> action) {
                        Intrinsics3.m34267g(action, "$this$action");
                        C5880b c5880b = action instanceof C5880b ? (C5880b) action : null;
                        if (c5880b != null) {
                            this.f21376e.mo40893invoke(c5880b.m21081k().m1361a(), new C11376a(this.f21377i));
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21125a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$c, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11378c extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10191o<Integer, String, Boolean, Unit> f21380e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ Ref4<InterfaceC10177a<Integer>> f21381i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11378c(InterfaceC10191o<? super Integer, ? super String, ? super Boolean, Unit> interfaceC10191o, Ref4<InterfaceC10177a<Integer>> ref4) {
                        super(1);
                        this.f21380e = interfaceC10191o;
                        this.f21381i = ref4;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21128a(AbstractC1350S<?> undo) {
                        Intrinsics3.m34267g(undo, "$this$undo");
                        C5880b c5880b = undo instanceof C5880b ? (C5880b) undo : null;
                        if (c5880b != null) {
                            this.f21380e.invoke(this.f21381i.f36707e.invoke(), c5880b.m21081k().m1361a(), c5880b.m21080j().m1361a());
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21128a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$d */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"", "a", "()Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class d extends Lambda implements InterfaceC10177a<Integer> {

                    /* JADX INFO: renamed from: e */
                    public static final d f21382e = new d();

                    public d() {
                        super(0);
                    }

                    @Override // p488t7.InterfaceC10177a
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Integer invoke() {
                        return -1;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function2<? super String, ? super Function1<? super Integer, Unit>, Unit> function2, InterfaceC10191o<? super Integer, ? super String, ? super Boolean, Unit> interfaceC10191o) {
                    super(1);
                    this.f21373e = function2;
                    this.f21374i = interfaceC10191o;
                }

                /* JADX WARN: Type inference failed for: r1v0, types: [T, com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$a$d] */
                /* JADX INFO: renamed from: a */
                public final void m21123a(SwipeHandlers5 remove) {
                    Intrinsics3.m34267g(remove, "$this$remove");
                    Ref4 ref4 = new Ref4();
                    ref4.f36707e = d.f21382e;
                    remove.m8751i(C11375a.f21375e);
                    remove.m8743a(new b(this.f21373e, ref4));
                    remove.m8752j(new C11378c(this.f21374i, ref4));
                    remove.getSnackMessageText().m29804h(C7996l.f28537A1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
                    m21123a(swipeHandlers5);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/c0;", "Le7/E;", "a", "(LN4/c0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<SwipeHandlers4, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10191o<String, Boolean, Function1<? super String, Unit>, Unit> f21383e;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class a extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ InterfaceC10191o<String, Boolean, Function1<? super String, Unit>, Unit> f21384e;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AllowListFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "rule", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11379a extends Lambda implements Function1<String, Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ C5880b f21385e;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11379a(C5880b c5880b) {
                            super(1);
                            this.f21385e = c5880b;
                        }

                        /* JADX INFO: renamed from: a */
                        public final void m21132a(String rule) {
                            Intrinsics3.m34267g(rule, "rule");
                            this.f21385e.m21081k().m1362b(rule);
                        }

                        @Override // p568kotlin.jvm.functions.Function1
                        public /* bridge */ /* synthetic */ Unit invoke(String str) {
                            m21132a(str);
                            return Unit.f31232a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public a(InterfaceC10191o<? super String, ? super Boolean, ? super Function1<? super String, Unit>, Unit> interfaceC10191o) {
                        super(1);
                        this.f21384e = interfaceC10191o;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21131a(AbstractC1350S<?> action) {
                        Intrinsics3.m34267g(action, "$this$action");
                        C5880b c5880b = action instanceof C5880b ? (C5880b) action : null;
                        if (c5880b != null) {
                            this.f21384e.invoke(c5880b.m21081k().m1361a(), c5880b.m21080j().m1361a(), new C11379a(c5880b));
                        }
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                        m21131a(abstractC1350S);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$i$c$b$b, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11380b extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

                    /* JADX INFO: renamed from: e */
                    public static final C11380b f21386e = new C11380b();

                    public C11380b() {
                        super(1);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                    public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                        Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                        return Boolean.valueOf(swipeIf instanceof C5880b);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public b(InterfaceC10191o<? super String, ? super Boolean, ? super Function1<? super String, Unit>, Unit> interfaceC10191o) {
                    super(1);
                    this.f21383e = interfaceC10191o;
                }

                /* JADX INFO: renamed from: a */
                public final void m21130a(SwipeHandlers4 edit) {
                    Intrinsics3.m34267g(edit, "$this$edit");
                    edit.m8743a(new a(this.f21383e));
                    edit.m8751i(C11380b.f21386e);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers4 swipeHandlers4) {
                    m21130a(swipeHandlers4);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(Function2<? super String, ? super Function1<? super Integer, Unit>, Unit> function2, InterfaceC10191o<? super Integer, ? super String, ? super Boolean, Unit> interfaceC10191o, InterfaceC10191o<? super String, ? super Boolean, ? super Function1<? super String, Unit>, Unit> interfaceC10191o2) {
                super(1);
                this.f21370e = function2;
                this.f21371i = interfaceC10191o;
                this.f21372j = interfaceC10191o2;
            }

            /* JADX INFO: renamed from: a */
            public final void m21122a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                onSwipe.m8758c(SwipeHandlers2.Left, new a(this.f21370e, this.f21371i));
                onSwipe.m8756a(SwipeHandlers2.Right, new b(this.f21372j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m21122a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5887i(ConstructLEIT constructLEIT, OptionalHolder<AllowListViewModel.b> optionalHolder, InterfaceC10177a<? extends List<String>> interfaceC10177a, AllowListFragment allowListFragment, Function2<? super String, ? super Boolean, Unit> function2, Function2<? super View, ? super Function1<? super String, Unit>, Unit> function3, InterfaceC10177a<? extends List<String>> interfaceC10177a2, Function2<? super String, ? super Function1<? super Integer, Unit>, Unit> function4, InterfaceC10191o<? super Integer, ? super String, ? super Boolean, Unit> interfaceC10191o, InterfaceC10191o<? super String, ? super Boolean, ? super Function1<? super String, Unit>, Unit> interfaceC10191o2) {
            super(1);
            this.f21349e = constructLEIT;
            this.f21350i = optionalHolder;
            this.f21351j = interfaceC10177a;
            this.f21352k = allowListFragment;
            this.f21353l = function2;
            this.f21354m = function3;
            this.f21355n = interfaceC10177a2;
            this.f21356o = function4;
            this.f21357p = interfaceC10191o;
            this.f21358q = interfaceC10191o2;
        }

        /* JADX INFO: renamed from: a */
        public final void m21116a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f21350i, this.f21351j, this.f21352k, this.f21353l, this.f21354m, this.f21355n));
            linearRecycler.m8727z(this.f21349e, new b(this.f21352k));
            linearRecycler.m8723v(new c(this.f21356o, this.f21357p, this.f21358q));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m21116a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "b", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5888j extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Function1<String, Unit> f21388i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f21389e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllowListFragment f21390i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<String, Unit> f21391j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11381a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllowListFragment f21392e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ConstructLEIT f21393i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Dialog f21394j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function1<String, Unit> f21395k;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "domain", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11382a extends Lambda implements Function1<String, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Function1<String, Unit> f21396e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11382a(Function1<? super String, Unit> function1) {
                        super(1);
                        this.f21396e = function1;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21140a(String domain) {
                        Intrinsics3.m34267g(domain, "domain");
                        this.f21396e.invoke(domain);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        m21140a(str);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11381a(AllowListFragment allowListFragment, ConstructLEIT constructLEIT, Dialog dialog, Function1<? super String, Unit> function1) {
                    super(0);
                    this.f21392e = allowListFragment;
                    this.f21393i = constructLEIT;
                    this.f21394j = dialog;
                    this.f21395k = function1;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    AllowListFragment allowListFragment = this.f21392e;
                    ConstructLEIT inputView = this.f21393i;
                    Intrinsics3.m34266f(inputView, "$inputView");
                    allowListFragment.m21063N(inputView, new C11382a(this.f21395k), this.f21394j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref4<ConstructLEIT> ref4, AllowListFragment allowListFragment, Function1<? super String, Unit> function1) {
                super(1);
                this.f21389e = ref4;
                this.f21390i = allowListFragment;
                this.f21391j = function1;
            }

            /* JADX WARN: Type inference failed for: r5v1, types: [T, android.view.View] */
            /* JADX INFO: renamed from: c */
            public static final void m21138c(Ref4 input, AllowListFragment this$0, Function1 addExclusionToRecycler, View view, Dialog dialog) {
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(addExclusionToRecycler, "$addExclusionToRecycler");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                ?? FindViewById = view.findViewById(C7990f.f27888d6);
                ConstructLEIT constructLEIT = (ConstructLEIT) FindViewById;
                Intrinsics3.m34264d(constructLEIT);
                ConstructLEITExtensions.m12992b(constructLEIT, new C11381a(this$0, constructLEIT, dialog, addExclusionToRecycler));
                input.f36707e = FindViewById;
            }

            /* JADX INFO: renamed from: b */
            public final void m21139b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f21389e;
                final AllowListFragment allowListFragment = this.f21390i;
                final Function1<String, Unit> function1 = this.f21391j;
                customView.m1806a(new ViewConfiguration() { // from class: e2.k
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AllowListFragment.C5888j.a.m21138c(ref4, allowListFragment, function1, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m21139b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f21397e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllowListFragment f21398i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<String, Unit> f21399j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b$a */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f21400e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllowListFragment f21401i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Function1<String, Unit> f21402j;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$j$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "domain", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11383a extends Lambda implements Function1<String, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Function1<String, Unit> f21403e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11383a(Function1<? super String, Unit> function1) {
                        super(1);
                        this.f21403e = function1;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21145a(String domain) {
                        Intrinsics3.m34267g(domain, "domain");
                        this.f21403e.invoke(domain);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        m21145a(str);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Ref4<ConstructLEIT> ref4, AllowListFragment allowListFragment, Function1<? super String, Unit> function1) {
                    super(1);
                    this.f21400e = ref4;
                    this.f21401i = allowListFragment;
                    this.f21402j = function1;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m21143c(Ref4 input, AllowListFragment this$0, Function1 addExclusionToRecycler, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(addExclusionToRecycler, "$addExclusionToRecycler");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                    if (constructLEIT == null) {
                        return;
                    }
                    this$0.m21063N(constructLEIT, new C11383a(addExclusionToRecycler), dialog);
                }

                /* JADX INFO: renamed from: b */
                public final void m21144b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30021j1);
                    final Ref4<ConstructLEIT> ref4 = this.f21400e;
                    final AllowListFragment allowListFragment = this.f21401i;
                    final Function1<String, Unit> function1 = this.f21402j;
                    positive.m1757e(new DialogInterface.b() { // from class: e2.l
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AllowListFragment.C5888j.b.a.m21143c(ref4, allowListFragment, function1, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m21144b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref4<ConstructLEIT> ref4, AllowListFragment allowListFragment, Function1<? super String, Unit> function1) {
                super(1);
                this.f21397e = ref4;
                this.f21398i = allowListFragment;
                this.f21399j = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m21141a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f21397e, this.f21398i, this.f21399j));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m21141a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5888j(Function1<? super String, Unit> function1) {
            super(1);
            this.f21388i = function1;
        }

        /* JADX INFO: renamed from: c */
        public static final void m21135c(AllowListFragment this$0, Dialog it) {
            Intrinsics3.m34267g(this$0, "this$0");
            Intrinsics3.m34267g(it, "it");
            this$0.m21066R().m7881b(EventRefererPage.AddWebsiteToAllowListDialog, this$0.mo9433c());
        }

        /* JADX INFO: renamed from: b */
        public final void m21136b(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29936h1);
            defaultDialog.m1281o().m1315g(C7996l.f29979i1);
            Ref4 ref4 = new Ref4();
            defaultDialog.m1298C(C7991g.f28364k, new a(ref4, AllowListFragment.this, this.f21388i));
            defaultDialog.m1296A(new b(ref4, AllowListFragment.this, this.f21388i));
            final AllowListFragment allowListFragment = AllowListFragment.this;
            defaultDialog.m1290x(new DialogInterface.f() { // from class: e2.j
                @Override // p539y4.DialogInterface.f
                /* JADX INFO: renamed from: a */
                public final void mo700a(DialogInterface dialogInterface) {
                    AllowListFragment.C5888j.m21135c(allowListFragment, (Dialog) dialogInterface);
                }
            });
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21136b(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5889k extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21404e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ AllowListFragment f21405i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f21406j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<String, Unit> f21407k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f21408e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f21409i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AllowListFragment f21410j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f21411k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<String, Unit> f21412l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11384a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ AllowListFragment f21413e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f21414i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ConstructLEIT f21415j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f21416k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Dialog f21417l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Function1<String, Unit> f21418m;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "domain", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11385a extends Lambda implements Function1<String, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Function1<String, Unit> f21419e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11385a(Function1<? super String, Unit> function1) {
                        super(1);
                        this.f21419e = function1;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21150a(String domain) {
                        Intrinsics3.m34267g(domain, "domain");
                        this.f21419e.invoke(domain);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        m21150a(str);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11384a(AllowListFragment allowListFragment, String str, ConstructLEIT constructLEIT, boolean z9, Dialog dialog, Function1<? super String, Unit> function1) {
                    super(0);
                    this.f21413e = allowListFragment;
                    this.f21414i = str;
                    this.f21415j = constructLEIT;
                    this.f21416k = z9;
                    this.f21417l = dialog;
                    this.f21418m = function1;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f21413e.m21064O(this.f21414i, this.f21415j, this.f21416k, new C11385a(this.f21418m), this.f21417l);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref4<ConstructLEIT> ref4, String str, AllowListFragment allowListFragment, boolean z9, Function1<? super String, Unit> function1) {
                super(1);
                this.f21408e = ref4;
                this.f21409i = str;
                this.f21410j = allowListFragment;
                this.f21411k = z9;
                this.f21412l = function1;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: c */
            public static final void m21148c(Ref4 input, String exclusion, AllowListFragment this$0, boolean z9, Function1 editRuleInRecycler, View view, Dialog dialog) {
                T t10;
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(exclusion, "$exclusion");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(editRuleInRecycler, "$editRuleInRecycler");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(exclusion);
                    ConstructLEITExtensions.m12992b(constructLEIT, new C11384a(this$0, exclusion, constructLEIT, z9, dialog, editRuleInRecycler));
                    t10 = constructLEIT;
                } else {
                    t10 = 0;
                }
                input.f36707e = t10;
            }

            /* JADX INFO: renamed from: b */
            public final void m21149b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f21408e;
                final String str = this.f21409i;
                final AllowListFragment allowListFragment = this.f21410j;
                final boolean z9 = this.f21411k;
                final Function1<String, Unit> function1 = this.f21412l;
                customView.m1806a(new ViewConfiguration() { // from class: e2.m
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        AllowListFragment.C5889k.a.m21148c(ref4, str, allowListFragment, z9, function1, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m21149b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f21420e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AllowListFragment f21421i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f21422j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f21423k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<String, Unit> f21424l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f21425e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AllowListFragment f21426i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ String f21427j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ boolean f21428k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Function1<String, Unit> f21429l;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$k$b$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AllowListFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "domain", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11386a extends Lambda implements Function1<String, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ Function1<String, Unit> f21430e;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11386a(Function1<? super String, Unit> function1) {
                        super(1);
                        this.f21430e = function1;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m21155a(String domain) {
                        Intrinsics3.m34267g(domain, "domain");
                        this.f21430e.invoke(domain);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        m21155a(str);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Ref4<ConstructLEIT> ref4, AllowListFragment allowListFragment, String str, boolean z9, Function1<? super String, Unit> function1) {
                    super(1);
                    this.f21425e = ref4;
                    this.f21426i = allowListFragment;
                    this.f21427j = str;
                    this.f21428k = z9;
                    this.f21429l = function1;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m21153c(Ref4 input, AllowListFragment this$0, String exclusion, boolean z9, Function1 editRuleInRecycler, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(exclusion, "$exclusion");
                    Intrinsics3.m34267g(editRuleInRecycler, "$editRuleInRecycler");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                    if (constructLEIT == null) {
                        return;
                    }
                    this$0.m21064O(exclusion, constructLEIT, z9, new C11386a(editRuleInRecycler), dialog);
                }

                /* JADX INFO: renamed from: b */
                public final void m21154b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f30064k1);
                    final Ref4<ConstructLEIT> ref4 = this.f21425e;
                    final AllowListFragment allowListFragment = this.f21426i;
                    final String str = this.f21427j;
                    final boolean z9 = this.f21428k;
                    final Function1<String, Unit> function1 = this.f21429l;
                    positive.m1757e(new DialogInterface.b() { // from class: e2.n
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            AllowListFragment.C5889k.b.a.m21153c(ref4, allowListFragment, str, z9, function1, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m21154b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref4<ConstructLEIT> ref4, AllowListFragment allowListFragment, String str, boolean z9, Function1<? super String, Unit> function1) {
                super(1);
                this.f21420e = ref4;
                this.f21421i = allowListFragment;
                this.f21422j = str;
                this.f21423k = z9;
                this.f21424l = function1;
            }

            /* JADX INFO: renamed from: a */
            public final void m21151a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f21420e, this.f21421i, this.f21422j, this.f21423k, this.f21424l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m21151a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5889k(String str, AllowListFragment allowListFragment, boolean z9, Function1<? super String, Unit> function1) {
            super(1);
            this.f21404e = str;
            this.f21405i = allowListFragment;
            this.f21406j = z9;
            this.f21407k = function1;
        }

        /* JADX INFO: renamed from: a */
        public final void m21146a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30279p1);
            defaultDialog.m1281o().m1315g(C7996l.f30107l1);
            Ref4 ref4 = new Ref4();
            defaultDialog.m1298C(C7991g.f28364k, new a(ref4, this.f21404e, this.f21405i, this.f21406j, this.f21407k));
            defaultDialog.m1296A(new b(ref4, this.f21405i, this.f21404e, this.f21406j, this.f21407k));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m21146a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$l */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5890l extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21431e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5890l(String str) {
            super(0);
            this.f21431e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f21431e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$m */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5891m extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f21432e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5891m(String str) {
            super(0);
            this.f21432e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f21432e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$n */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5892n extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f21433e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5892n(Fragment fragment) {
            super(0);
            this.f21433e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f21433e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$o */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5893o extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21434e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5893o(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f21434e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f21434e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$p */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5894p extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f21435e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5894p(Lazy5 lazy5) {
            super(0);
            this.f21435e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f21435e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5895q extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f21436e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f21437i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5895q(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f21436e = interfaceC10177a;
            this.f21437i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f21436e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f21437i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public AllowListFragment() {
        DI di = DI.f41138a;
        this.threading = LazyJVM.m27662b(new C5890l(null));
        C5891m c5891m = new C5891m(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5893o(new C5892n(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(AllowListViewModel.class), new C5894p(lazy5M27661a), new C5895q(null, lazy5M27661a), c5891m);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Q */
    public final Threading m21060Q() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public static final void m21061T(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: renamed from: X */
    public static final void m21062X(ConstructLEIT it, int i10, int i11) {
        Intrinsics3.m34267g(it, "$it");
        it.m24367y(i10, i11);
    }

    /* JADX INFO: renamed from: N */
    public final void m21063N(ConstructLEIT inputView, Function1<? super String, Unit> addExclusionToRecycler, Dialog dialog) {
        m21060Q().getBackground().mo34931d(new C5882d(inputView, this, addExclusionToRecycler, dialog));
    }

    /* JADX INFO: renamed from: O */
    public final void m21064O(String exclusion, ConstructLEIT inputView, boolean enabled, Function1<? super String, Unit> editRuleInRecycler, Dialog dialog) {
        m21060Q().getBackground().mo34931d(new C5883e(inputView, this, exclusion, enabled, editRuleInRecycler, dialog));
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: P, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.WebsiteAllowListScreen;
    }

    /* JADX INFO: renamed from: R */
    public final AllowListViewModel m21066R() {
        return (AllowListViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: S */
    public final void m21067S(ImageView option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28500y, new C5886h(option));
        option.setOnClickListener(new View.OnClickListener() { // from class: e2.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                AllowListFragment.m21061T(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: U */
    public final RecyclerAssistant m21068U(RecyclerView recyclerView, ConstructLEIT searchView, Function2<? super View, ? super Function1<? super String, Unit>, Unit> showAddExclusionDialog, InterfaceC10191o<? super String, ? super Boolean, ? super Function1<? super String, Unit>, Unit> showEditExclusionDialog, Function2<? super String, ? super Function1<? super Integer, Unit>, Unit> removeExclusion, InterfaceC10191o<? super Integer, ? super String, ? super Boolean, Unit> restoreExclusion, Function2<? super String, ? super Boolean, Unit> setExclusionState, InterfaceC10177a<? extends List<String>> allExclusions, InterfaceC10177a<? extends List<String>> disabledExclusions, OptionalHolder<AllowListViewModel.b> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5887i(searchView, configurationHolder, disabledExclusions, this, setExclusionState, showAddExclusionDialog, allExclusions, removeExclusion, restoreExclusion, showEditExclusionDialog), 2, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m21069V(View sourceView, Function1<? super String, Unit> addExclusionToRecycler) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Add exclusion dialog", null, sourceView, new C5888j(addExclusionToRecycler), 4, null);
    }

    /* JADX INFO: renamed from: W */
    public final void m21070W(WeakReference<ConstructLEIT> weakReference, @StringRes final int i10, final int i11) {
        Intrinsics3.m34267g(weakReference, "<this>");
        final ConstructLEIT constructLEIT = weakReference.get();
        if (constructLEIT != null) {
            constructLEIT.post(new Runnable() { // from class: e2.e
                @Override // java.lang.Runnable
                public final void run() {
                    AllowListFragment.m21062X(constructLEIT, i10, i11);
                }
            });
        }
    }

    /* JADX INFO: renamed from: Y */
    public final void m21071Y(String exclusion, boolean enabled, Function1<? super String, Unit> editRuleInRecycler) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Edit exclusion", null, null, new C5889k(exclusion, this, enabled, editRuleInRecycler), 4, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX INFO: renamed from: Z */
    public final void m21072Z() {
        View view = getView();
        if (view == null) {
            return;
        }
        ((Snack) ((Snack) new Snack(view).m14362r(C7996l.f30709z1)).m14356k(-1)).m14369y();
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28290Z1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        this.recyclerAssistant = null;
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        View viewFindViewById2 = view.findViewById(C7990f.f28132z8);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        ConstructLEIT constructLEIT = (ConstructLEIT) viewFindViewById2;
        this.collapsedSearchView = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        this.collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27567A6);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        ImageView imageView2 = (ImageView) view.findViewById(C7990f.f27944i7);
        if (imageView2 != null) {
            m21067S(imageView2);
        }
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        CollapsingView collapsingView = this.collapsingView;
        ConstructLEIT constructLEIT2 = this.collapsedSearchView;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT, constructLEIT2, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27567A6), Integer.valueOf(C7990f.f27816X2), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        RealTimeLiveData<OptionalHolder<AllowListViewModel.b>> realTimeLiveDataM5707o = m21066R().m5707o();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5707o.observe(viewLifecycleOwner, new C5885g(new C5884f(imageView, constructITS, this, recyclerView, constructLEIT)));
        m21066R().m5710r();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21066R(), null, 1, null);
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b */
    /* JADX INFO: compiled from: AllowListFragment.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BG\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eB;\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0011\u001a\u0004\b\u0015\u0010\u0013R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$b;", "LN4/n;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "LC5/a;", "", "host", "", "enabled", "Lkotlin/Function2;", "Le7/E;", "setExclusionState", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;LC5/a;LC5/a;Lkotlin/jvm/functions/Function2;LX4/a;)V", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;Ljava/lang/String;ZLkotlin/jvm/functions/Function2;LX4/a;)V", "g", "LC5/a;", "k", "()LC5/a;", "h", "j", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5880b extends C1376n<C5880b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Holder<String> host;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructCITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<String> f21271e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f21272i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ AllowListFragment f21273j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f21274k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function2<String, Boolean, Unit> f21275l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11359a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f21276e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Function2<String, Boolean, Unit> f21277i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Holder<String> f21278j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11359a(Holder<Boolean> holder, Function2<? super String, ? super Boolean, Unit> function2, Holder<String> holder2) {
                    super(1);
                    this.f21276e = holder;
                    this.f21277i = function2;
                    this.f21278j = holder2;
                }

                /* JADX INFO: renamed from: a */
                public final void m21083a(boolean z9) {
                    this.f21276e.m1362b(Boolean.valueOf(z9));
                    this.f21277i.mo40893invoke(this.f21278j.m1361a(), Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m21083a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$a$b */
            /* JADX INFO: compiled from: AllowListFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/graphics/drawable/Drawable;", "it", "Le7/E;", "a", "(Landroid/graphics/drawable/Drawable;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Drawable, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructCITI f21279e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ColorStrategy f21280i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ConstructCITI constructCITI, ColorStrategy colorStrategy) {
                    super(1);
                    this.f21279e = constructCITI;
                    this.f21280i = colorStrategy;
                }

                /* JADX INFO: renamed from: a */
                public final void m21084a(Drawable drawable) {
                    StartImage.a.m37261b(this.f21279e, drawable != null ? ViewColorStrategyExtensions.m13525f(drawable, this.f21280i) : null, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Drawable drawable) {
                    m21084a(drawable);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Holder<String> holder, Holder<Boolean> holder2, AllowListFragment allowListFragment, ColorStrategy colorStrategy, Function2<? super String, ? super Boolean, Unit> function2) {
                super(3);
                this.f21271e = holder;
                this.f21272i = holder2;
                this.f21273j = allowListFragment;
                this.f21274k = colorStrategy;
                this.f21275l = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m21082a(UniversalViewHolder.a aVar, ConstructCITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f21271e.m1361a());
                view.setMiddleTitleSingleLine(true);
                view.m24253t(this.f21272i.m1361a().booleanValue(), new C11359a(this.f21272i, this.f21275l, this.f21271e));
                view.setCompoundButtonTalkback(this.f21271e.m1361a());
                this.f21273j.m21066R().m5709q(this.f21271e.m1361a(), new b(view, this.f21274k));
                ViewColorStrategyExtensions.m13524e(view, this.f21274k);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructCITI constructCITI, RecyclerAdapter.b bVar) {
                m21082a(aVar, constructCITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$b */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$b;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5880b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<String> f21281e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(Holder<String> holder) {
                super(1);
                this.f21281e = holder;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5880b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.m21081k().m1361a(), this.f21281e.m1361a()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.adblocking.AllowListFragment$b$c */
        /* JADX INFO: compiled from: AllowListFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$b;", "Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/adblocking/AllowListFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5880b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<String> f21282e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f21283i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<String> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f21282e = holder;
                this.f21283i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5880b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.m21081k(), this.f21282e) && it.getColorStrategy() == this.f21283i);
            }
        }

        public C5880b(Holder<String> holder, Holder<Boolean> holder2, Function2<? super String, ? super Boolean, Unit> function2, ColorStrategy colorStrategy) {
            super(new a(holder, holder2, AllowListFragment.this, colorStrategy, function2), null, new b(holder), new c(holder, colorStrategy), false, 18, null);
            this.host = holder;
            this.enabled = holder2;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j */
        public final Holder<Boolean> m21080j() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<String> m21081k() {
            return this.host;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C5880b(AllowListFragment allowListFragment, String host, boolean z9, Function2<? super String, ? super Boolean, Unit> setExclusionState, ColorStrategy colorStrategy) {
            this((Holder<String>) new Holder(host), (Holder<Boolean>) new Holder(Boolean.valueOf(z9)), setExclusionState, colorStrategy);
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(setExclusionState, "setExclusionState");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        }
    }
}
