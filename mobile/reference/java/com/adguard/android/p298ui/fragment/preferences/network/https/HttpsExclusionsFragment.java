package com.adguard.android.p298ui.fragment.preferences.network.https;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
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
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.https.HttpsFilteringMode;
import com.adguard.android.p298ui.activity.HttpsCaActivationActivity;
import com.adguard.android.p298ui.fragment.preferences.network.https.HttpsExclusionsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructHybridCheckBox;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructCTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructHTI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p025C4.MessageViewPackager2;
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
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p183S2.HttpsExclusionsViewModel;
import p225W4.ConstructLEITExtensions;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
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
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p442p5.EndImage;
import p442p5.StartImage;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.FragmentExtensions3;
import p506v3.ViewModelFactory;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p557N4.AbstractC1350S;
import p557N4.C1333A;
import p557N4.C1378p;
import p557N4.CustomSettingsHandler;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
import p557N4.RVFastScroller;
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
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Ref;
import p568kotlin.jvm.internal.Ref2;
import p568kotlin.jvm.internal.Ref4;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¸\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 d2\u00020\u0001:\u0005efghiB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0010\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u0013\u0010\u0014JM\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00192\u0006\u0010\u0012\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJY\u0010#\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0018\u0010\u001a\u001a\u0014\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0\u00192\b\u0010 \u001a\u0004\u0018\u00010\u001f2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$Jo\u0010*\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00020\u00172\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u001e\u0010(\u001a\u001a\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b0'2\u0012\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\b0\u0015H\u0002¢\u0006\u0004\b*\u0010+J3\u00100\u001a\u00060/R\u00020\u00002\u0006\u0010,\u001a\u00020\u000e2\u0006\u0010%\u001a\u00020\u00162\u0006\u0010-\u001a\u00020\u00172\u0006\u0010.\u001a\u00020\u0017H\u0002¢\u0006\u0004\b0\u00101J/\u00106\u001a\u0002052\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r2\u0006\u00103\u001a\u0002022\b\u00104\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b6\u00107J\u0017\u00108\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b8\u00109J\u001b\u0010;\u001a\u00020\b*\u00020:2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b;\u0010<J\u0013\u0010=\u001a\u00020\u0006*\u00020\u0017H\u0002¢\u0006\u0004\b=\u0010>J!\u0010@\u001a\u00020\b*\u00020?2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b@\u0010AJ-\u0010H\u001a\u0004\u0018\u00010\u000b2\u0006\u0010C\u001a\u00020B2\b\u0010E\u001a\u0004\u0018\u00010D2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bH\u0010IJ!\u0010J\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010G\u001a\u0004\u0018\u00010FH\u0016¢\u0006\u0004\bJ\u0010KJ\u000f\u0010L\u001a\u00020\bH\u0016¢\u0006\u0004\bL\u0010\u0003J\u000f\u0010M\u001a\u00020\bH\u0016¢\u0006\u0004\bM\u0010\u0003R\u001b\u0010S\u001a\u00020N8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010P\u001a\u0004\bQ\u0010RR\u0018\u0010V\u001a\u0004\u0018\u0001058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bT\u0010UR\u0018\u00104\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bW\u0010XR\u0018\u0010\\\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010[R\u0018\u0010_\u001a\u0004\u0018\u00010\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b]\u0010^R\u0014\u0010c\u001a\u00020`8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\ba\u0010b¨\u0006j"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "LP1/j;", "<init>", "()V", "Landroid/widget/ImageView;", "option", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "mode", "Le7/E;", "Z", "(Landroid/widget/ImageView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "Landroid/view/View;", "view", "LC5/b;", "LS2/a$a;", "configurationHolder", "e0", "(Landroid/view/View;LC5/b;)V", "sourceView", "h0", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Landroid/view/View;)V", "Lkotlin/Function1;", "", "", "isRuleExists", "Lkotlin/Function2;", "addRule", "f0", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Landroid/view/View;)V", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "input", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;", "includeSubdomains", "Ly4/b;", "dialog", "X", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;Ly4/b;)V", "rule", "allSubdomains", "Lkotlin/Function3;", "editRule", "removeRule", "g0", "(Lcom/adguard/android/management/https/HttpsFilteringMode;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;Lt7/o;Lkotlin/jvm/functions/Function1;)V", "configuration", "enabled", "includedSubdomains", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;", "W", "(LS2/a$a;Ljava/lang/String;ZZ)Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "searchView", "LN4/Q;", "b0", "(LC5/b;Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;)LN4/Q;", "V", "(Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "Landroid/widget/TextView;", "c0", "(Landroid/widget/TextView;Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "i0", "(Z)Lcom/adguard/android/management/https/HttpsFilteringMode;", "LN4/b0;", "d0", "(LN4/b0;LC5/b;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "onResume", "onDestroyView", "LS2/a;", "m", "Le7/g;", "Y", "()LS2/a;", "vm", "n", "LN4/Q;", "recyclerAssistant", "o", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "q", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "httpsFilteringMode", "Lg5/q;", "r", "Lg5/q;", "softInputModeAssistant", "s", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class HttpsExclusionsFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: t */
    public static final AsyncLoggerDecorator f19433t = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(HttpsExclusionsFragment.class)));

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructLEIT searchView;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public HttpsFilteringMode httpsFilteringMode;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$a;", "LN4/A;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "Lcom/adguard/android/management/https/HttpsFilteringMode;", "exclusionsMode", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;Lcom/adguard/android/management/https/HttpsFilteringMode;)V", "g", "Lcom/adguard/android/management/https/HttpsFilteringMode;", IntegerTokenConverter.CONVERTER_KEY, "()Lcom/adguard/android/management/https/HttpsFilteringMode;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5492a extends C1333A<C5492a> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HttpsFilteringMode exclusionsMode;

        /* JADX INFO: renamed from: h */
        public final /* synthetic */ HttpsExclusionsFragment f19441h;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsExclusionsFragment f19442e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteringMode f19443i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "rule", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class C11256a extends Lambda implements Function1<String, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19444e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsFilteringMode f19445i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11256a(HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode) {
                    super(1);
                    this.f19444e = httpsExclusionsFragment;
                    this.f19445i = httpsFilteringMode;
                }

                @Override // p568kotlin.jvm.functions.Function1
                public final Boolean invoke(String rule) {
                    Intrinsics3.m34267g(rule, "rule");
                    return Boolean.valueOf(this.f19444e.m19859Y().m10571k(this.f19445i, rule));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$a$b */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "rule", "", "includeSubdomains", "Le7/E;", "a", "(Ljava/lang/String;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<String, Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19446e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsFilteringMode f19447i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode) {
                    super(2);
                    this.f19446e = httpsExclusionsFragment;
                    this.f19447i = httpsFilteringMode;
                }

                /* JADX INFO: renamed from: a */
                public final void m19872a(String rule, boolean z9) {
                    Intrinsics3.m34267g(rule, "rule");
                    this.f19446e.m19859Y().m10562b(this.f19447i, rule);
                    this.f19446e.m19859Y().m10579s(this.f19447i, rule, !z9);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(String str, Boolean bool) {
                    m19872a(str, bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode) {
                super(3);
                this.f19442e = httpsExclusionsFragment;
                this.f19443i = httpsFilteringMode;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19870c(HttpsExclusionsFragment this$0, HttpsFilteringMode exclusionsMode, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(exclusionsMode, "$exclusionsMode");
                C11256a c11256a = new C11256a(this$0, exclusionsMode);
                b bVar = new b(this$0, exclusionsMode);
                Intrinsics3.m34264d(view);
                this$0.m19864f0(exclusionsMode, c11256a, bVar, view);
            }

            /* JADX INFO: renamed from: b */
            public final void m19871b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                StartImage.a.m37260a(view, C7989e.f27438b2, false, 2, null);
                view.setMiddleTitle(C7996l.f29485Wd);
                final HttpsExclusionsFragment httpsExclusionsFragment = this.f19442e;
                final HttpsFilteringMode httpsFilteringMode = this.f19443i;
                view.setOnClickListener(new View.OnClickListener() { // from class: Z1.b
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HttpsExclusionsFragment.C5492a.a.m19870c(httpsExclusionsFragment, httpsFilteringMode, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m19871b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5492a, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19448e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5492a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$a$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$a;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$a;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5492a, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsFilteringMode f19449e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(HttpsFilteringMode httpsFilteringMode) {
                super(1);
                this.f19449e = httpsFilteringMode;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5492a it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f19449e == it.getExclusionsMode());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5492a(HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode exclusionsMode) {
            super(C7991g.f28219N2, new a(httpsExclusionsFragment, exclusionsMode), null, b.f19448e, new c(exclusionsMode), false, 36, null);
            Intrinsics3.m34267g(exclusionsMode, "exclusionsMode");
            this.f19441h = httpsExclusionsFragment;
            this.exclusionsMode = exclusionsMode;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final HttpsFilteringMode getExclusionsMode() {
            return this.exclusionsMode;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$d */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5495d extends AbstractC1350S<C5495d> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$d$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f19487e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m19891a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19891a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$d$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5495d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19488e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5495d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$d$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$d;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5495d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f19489e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5495d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C5495d() {
            super(C7991g.f28390n4, a.f19487e, null, b.f19488e, c.f19489e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$f */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5497f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f19506a;

        static {
            int[] iArr = new int[HttpsFilteringMode.values().length];
            try {
                iArr[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f19506a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$g */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5498g extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ CollapsingView f19507e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5498g(CollapsingView collapsingView) {
            super(0);
            this.f19507e = collapsingView;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            this.f19507e.setExpanded(false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$h */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LS2/a$a;", "configurationHolder", "Le7/E;", "b", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5499h extends Lambda implements Function1<OptionalHolder<HttpsExclusionsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f19509i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TextView f19510j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TextView f19511k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ View f19512l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ RecyclerView f19513m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ AnimationView f19514n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CollapsingView f19515o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5499h(ImageView imageView, TextView textView, TextView textView2, View view, RecyclerView recyclerView, AnimationView animationView, CollapsingView collapsingView) {
            super(1);
            this.f19509i = imageView;
            this.f19510j = textView;
            this.f19511k = textView2;
            this.f19512l = view;
            this.f19513m = recyclerView;
            this.f19514n = animationView;
            this.f19515o = collapsingView;
        }

        /* JADX INFO: renamed from: c */
        public static final void m19904c(HttpsExclusionsFragment this$0, ImageView imageView, TextView textView, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            HttpsFilteringMode httpsFilteringMode = this$0.httpsFilteringMode;
            if (httpsFilteringMode == null) {
                return;
            }
            this$0.m19856V(httpsFilteringMode);
            HttpsFilteringMode httpsFilteringMode2 = this$0.httpsFilteringMode;
            if (httpsFilteringMode2 == null) {
                return;
            }
            Intrinsics3.m34264d(imageView);
            this$0.m19860Z(imageView, httpsFilteringMode2);
            if (textView != null) {
                this$0.m19862c0(textView, httpsFilteringMode2);
            }
            this$0.m19859Y().m10577q(httpsFilteringMode2);
            this$0.m19859Y().m10572l(httpsFilteringMode2);
        }

        /* JADX INFO: renamed from: b */
        public final void m19905b(OptionalHolder<HttpsExclusionsViewModel.Configuration> configurationHolder) {
            Intrinsics3.m34267g(configurationHolder, "configurationHolder");
            HttpsExclusionsViewModel.Configuration configurationM1363a = configurationHolder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            HttpsExclusionsFragment.this.httpsFilteringMode = configurationM1363a.getExclusionsMode();
            HttpsFilteringMode exclusionsMode = configurationM1363a.getExclusionsMode();
            HttpsExclusionsFragment httpsExclusionsFragment = HttpsExclusionsFragment.this;
            ImageView contextMenu = this.f19509i;
            Intrinsics3.m34266f(contextMenu, "$contextMenu");
            httpsExclusionsFragment.m19860Z(contextMenu, exclusionsMode);
            TextView textView = this.f19510j;
            if (textView != null) {
                HttpsExclusionsFragment.this.m19862c0(textView, exclusionsMode);
            }
            TextView textView2 = this.f19511k;
            if (textView2 != null) {
                final HttpsExclusionsFragment httpsExclusionsFragment2 = HttpsExclusionsFragment.this;
                final ImageView imageView = this.f19509i;
                final TextView textView3 = this.f19510j;
                textView2.setOnClickListener(new View.OnClickListener() { // from class: Z1.d
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        HttpsExclusionsFragment.C5499h.m19904c(httpsExclusionsFragment2, imageView, textView3, view);
                    }
                });
            }
            RecyclerAssistant recyclerAssistant = HttpsExclusionsFragment.this.recyclerAssistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            HttpsExclusionsFragment.this.m19855e0(this.f19512l, configurationHolder);
            HttpsExclusionsFragment httpsExclusionsFragment3 = HttpsExclusionsFragment.this;
            RecyclerView recyclerView = this.f19513m;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            httpsExclusionsFragment3.recyclerAssistant = httpsExclusionsFragment3.m19861b0(configurationHolder, recyclerView, HttpsExclusionsFragment.this.searchView);
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f19514n;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f19513m, this.f19515o}, null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder) {
            m19905b(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$i */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5500i implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f19516a;

        public C5500i(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f19516a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f19516a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f19516a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5501j extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f19517e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsExclusionsFragment f19518i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ HttpsFilteringMode f19519j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ImageView f19520e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsExclusionsFragment f19521i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HttpsFilteringMode f19522j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$j$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11260a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19523e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsFilteringMode f19524i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ ImageView f19525j;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11260a(HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode, ImageView imageView) {
                    super(0);
                    this.f19523e = httpsExclusionsFragment;
                    this.f19524i = httpsFilteringMode;
                    this.f19525j = imageView;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19523e.m19866h0(this.f19524i, this.f19525j);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ImageView imageView, HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode) {
                super(1);
                this.f19520e = imageView;
                this.f19521i = httpsExclusionsFragment;
                this.f19522j = httpsFilteringMode;
            }

            /* JADX INFO: renamed from: a */
            public final void m19907a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f19520e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new C11260a(this.f19521i, this.f19522j, this.f19520e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m19907a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5501j(ImageView imageView, HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode) {
            super(1);
            this.f19517e = imageView;
            this.f19518i = httpsExclusionsFragment;
            this.f19519j = httpsFilteringMode;
        }

        /* JADX INFO: renamed from: a */
        public final void m19906a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f28000n8, new a(this.f19517e, this.f19518i, this.f19519j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m19906a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5502k extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f19526e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsExclusionsFragment f19527i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19528j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsExclusionsFragment f19529e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/V;", "Le7/E;", "a", "(LN4/V;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11261a extends Lambda implements Function1<SearchTransformHandlers, Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11261a f19530e = new C11261a();

                public C11261a() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19910a(SearchTransformHandlers entitiesToFilter) {
                    Intrinsics3.m34267g(entitiesToFilter, "$this$entitiesToFilter");
                    Collections4.m28627p(Reflection.m34216b(C5494c.class), Reflection.m34216b(C5496e.class));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(SearchTransformHandlers searchTransformHandlers) {
                    m19910a(searchTransformHandlers);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$a$b */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final b f19531e = new b();

                public b() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    boolean zM9014N = true;
                    if (filterWithNormalizedQuery instanceof C5494c) {
                        zM9014N = Strings2.m9014N(((C5494c) filterWithNormalizedQuery).getRule(), query, true);
                    } else if (filterWithNormalizedQuery instanceof C5496e) {
                        zM9014N = Strings2.m9014N(((C5496e) filterWithNormalizedQuery).getRule(), query, true);
                    }
                    return Boolean.valueOf(zM9014N);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$a$c */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final c f19532e = new c();

                public c() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m19912a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m19912a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsExclusionsFragment httpsExclusionsFragment) {
                super(1);
                this.f19529e = httpsExclusionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19909a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                search.m8665a(C11261a.f19530e);
                SearchQueryNormalization.m37725a(search, b.f19531e);
                search.m8672h(this.f19529e.new C5495d(), c.f19532e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m19909a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19533e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsExclusionsFragment f19534i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder, HttpsExclusionsFragment httpsExclusionsFragment) {
                super(1);
                this.f19533e = optionalHolder;
                this.f19534i = httpsExclusionsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                HttpsExclusionsViewModel.Configuration configurationM1363a = this.f19533e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f19534i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                entities.add(new C5492a(this.f19534i, configurationM1363a.getExclusionsMode()));
                List<HttpsExclusionsViewModel.PreparedRule> listM28174H0 = _Collections.m28174H0(configurationM1363a.m10581b(), configurationM1363a.m10585f());
                HttpsExclusionsFragment httpsExclusionsFragment = this.f19534i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM28174H0, 10));
                for (HttpsExclusionsViewModel.PreparedRule preparedRule : listM28174H0) {
                    arrayList.add(httpsExclusionsFragment.m19857W(configurationM1363a, preparedRule.getRule(), preparedRule.getEnabled(), preparedRule.getRuleIncludedSubdomains()));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f19535e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19913a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5492a.class)));
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5496e.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m19913a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$d */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/b0;", "Le7/E;", "a", "(LN4/b0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<SwipeHandlerGroups, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsExclusionsFragment f19536e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19537i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(HttpsExclusionsFragment httpsExclusionsFragment, OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder) {
                super(1);
                this.f19536e = httpsExclusionsFragment;
                this.f19537i = optionalHolder;
            }

            /* JADX INFO: renamed from: a */
            public final void m19914a(SwipeHandlerGroups onSwipe) {
                Intrinsics3.m34267g(onSwipe, "$this$onSwipe");
                this.f19536e.m19863d0(onSwipe, this.f19537i);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlerGroups swipeHandlerGroups) {
                m19914a(swipeHandlerGroups);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$k$e */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final e f19538e = new e();

            public e() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m19915a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m19915a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5502k(ConstructLEIT constructLEIT, HttpsExclusionsFragment httpsExclusionsFragment, OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder) {
            super(1);
            this.f19526e = constructLEIT;
            this.f19527i = httpsExclusionsFragment;
            this.f19528j = optionalHolder;
        }

        /* JADX INFO: renamed from: a */
        public final void m19908a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            ConstructLEIT constructLEIT = this.f19526e;
            if (constructLEIT == null) {
                return;
            }
            linearRecycler.m8727z(constructLEIT, new a(this.f19527i));
            linearRecycler.m8719r(new b(this.f19528j, this.f19527i));
            linearRecycler.m8718q(c.f19535e);
            linearRecycler.m8723v(new d(this.f19527i, this.f19528j));
            linearRecycler.m8717p(e.f19538e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m19908a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/c0;", "Le7/E;", "a", "(LN4/c0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5503l extends Lambda implements Function1<SwipeHandlers4, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19539e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsExclusionsFragment f19540i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19541e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsExclusionsFragment f19542i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"<anonymous>", "", "rule", "", "invoke", "(Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public static final class C11262a extends Lambda implements Function1<String, Boolean> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19543e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsExclusionsViewModel.Configuration f19544i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11262a(HttpsExclusionsFragment httpsExclusionsFragment, HttpsExclusionsViewModel.Configuration configuration) {
                    super(1);
                    this.f19543e = httpsExclusionsFragment;
                    this.f19544i = configuration;
                }

                @Override // p568kotlin.jvm.functions.Function1
                public final Boolean invoke(String rule) {
                    Intrinsics3.m34267g(rule, "rule");
                    return Boolean.valueOf(this.f19543e.m19859Y().m10571k(this.f19544i.getExclusionsMode(), rule));
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$b */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\n¢\u0006\u0004\b\u0006\u0010\u0007"}, m34209d2 = {"", "oldRule", "newRule", "", "includeSubdomains", "Le7/E;", "a", "(Ljava/lang/String;Ljava/lang/String;Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10191o<String, String, Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19545e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsExclusionsViewModel.Configuration f19546i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(HttpsExclusionsFragment httpsExclusionsFragment, HttpsExclusionsViewModel.Configuration configuration) {
                    super(3);
                    this.f19545e = httpsExclusionsFragment;
                    this.f19546i = configuration;
                }

                /* JADX INFO: renamed from: a */
                public final void m19918a(String oldRule, String newRule, boolean z9) {
                    Intrinsics3.m34267g(oldRule, "oldRule");
                    Intrinsics3.m34267g(newRule, "newRule");
                    this.f19545e.m19859Y().m10566f(this.f19546i.getExclusionsMode(), oldRule, newRule, z9);
                    this.f19545e.m19859Y().m10579s(this.f19546i.getExclusionsMode(), newRule, !z9);
                }

                @Override // p488t7.InterfaceC10191o
                public /* bridge */ /* synthetic */ Unit invoke(String str, String str2, Boolean bool) {
                    m19918a(str, str2, bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$a$c */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "rule", "Le7/E;", "a", "(Ljava/lang/String;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<String, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19547e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsExclusionsViewModel.Configuration f19548i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(HttpsExclusionsFragment httpsExclusionsFragment, HttpsExclusionsViewModel.Configuration configuration) {
                    super(1);
                    this.f19547e = httpsExclusionsFragment;
                    this.f19548i = configuration;
                }

                /* JADX INFO: renamed from: a */
                public final void m19919a(String rule) {
                    Intrinsics3.m34267g(rule, "rule");
                    this.f19547e.m19859Y().m10574n(this.f19548i.getExclusionsMode(), rule);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(String str) {
                    m19919a(str);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder, HttpsExclusionsFragment httpsExclusionsFragment) {
                super(1);
                this.f19541e = optionalHolder;
                this.f19542i = httpsExclusionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19917a(AbstractC1350S<?> action) {
                Intrinsics3.m34267g(action, "$this$action");
                HttpsExclusionsViewModel.Configuration configurationM1363a = this.f19541e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                C5494c c5494c = action instanceof C5494c ? (C5494c) action : null;
                if (c5494c != null) {
                    HttpsExclusionsFragment httpsExclusionsFragment = this.f19542i;
                    httpsExclusionsFragment.m19865g0(configurationM1363a.getExclusionsMode(), c5494c.getRule(), !httpsExclusionsFragment.m19859Y().m10570j(configurationM1363a.getExclusionsMode(), c5494c.getRule()), new C11262a(httpsExclusionsFragment, configurationM1363a), new b(httpsExclusionsFragment, configurationM1363a), new c(httpsExclusionsFragment, configurationM1363a));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                m19917a(abstractC1350S);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$l$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f19549e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                return Boolean.valueOf(swipeIf instanceof C5494c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5503l(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder, HttpsExclusionsFragment httpsExclusionsFragment) {
            super(1);
            this.f19539e = optionalHolder;
            this.f19540i = httpsExclusionsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19916a(SwipeHandlers4 edit) {
            Intrinsics3.m34267g(edit, "$this$edit");
            edit.m8743a(new a(this.f19539e, this.f19540i));
            edit.m8751i(b.f19549e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers4 swipeHandlers4) {
            m19916a(swipeHandlers4);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/d0;", "Le7/E;", "a", "(LN4/d0;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5504m extends Lambda implements Function1<SwipeHandlers5, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19550e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsExclusionsFragment f19551i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/content/Context;", "", "a", "(Landroid/content/Context;)Ljava/lang/CharSequence;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Context, CharSequence> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19552e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsExclusionsFragment f19553i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class C11263a {

                /* JADX INFO: renamed from: a */
                public static final /* synthetic */ int[] f19554a;

                static {
                    int[] iArr = new int[HttpsFilteringMode.values().length];
                    try {
                        iArr[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
                    } catch (NoSuchFieldError unused) {
                    }
                    try {
                        iArr[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
                    } catch (NoSuchFieldError unused2) {
                    }
                    f19554a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder, HttpsExclusionsFragment httpsExclusionsFragment) {
                super(1);
                this.f19552e = optionalHolder;
                this.f19553i = httpsExclusionsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final CharSequence invoke(Context set) {
                String strM23996e;
                Intrinsics3.m34267g(set, "$this$set");
                HttpsExclusionsViewModel.Configuration configurationM1363a = this.f19552e.m1363a();
                Integer numValueOf = null;
                HttpsFilteringMode exclusionsMode = configurationM1363a != null ? configurationM1363a.getExclusionsMode() : null;
                int i10 = exclusionsMode == null ? -1 : C11263a.f19554a[exclusionsMode.ordinal()];
                if (i10 == 1) {
                    numValueOf = Integer.valueOf(C7996l.f30126le);
                } else if (i10 == 2) {
                    numValueOf = Integer.valueOf(C7996l.f30169me);
                }
                return (numValueOf == null || (strM23996e = FragmentExtensions.m23996e(this.f19553i, numValueOf.intValue(), new Object[0], null, 4, null)) == null) ? "" : strM23996e;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19555e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref2 f19556i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref f19557j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ HttpsExclusionsFragment f19558k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder, Ref2 ref2, Ref ref, HttpsExclusionsFragment httpsExclusionsFragment) {
                super(1);
                this.f19555e = optionalHolder;
                this.f19556i = ref2;
                this.f19557j = ref;
                this.f19558k = httpsExclusionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m19923a(AbstractC1350S<?> action) {
                int iM10574n;
                Intrinsics3.m34267g(action, "$this$action");
                HttpsExclusionsViewModel.Configuration configurationM1363a = this.f19555e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                Ref2 ref2 = this.f19556i;
                C5494c c5494c = action instanceof C5494c ? (C5494c) action : null;
                if (c5494c != null) {
                    Ref ref = this.f19557j;
                    HttpsExclusionsFragment httpsExclusionsFragment = this.f19558k;
                    ref.f36704e = httpsExclusionsFragment.m19859Y().m10570j(configurationM1363a.getExclusionsMode(), c5494c.getRule());
                    iM10574n = httpsExclusionsFragment.m19859Y().m10574n(configurationM1363a.getExclusionsMode(), c5494c.getRule());
                    c5494c.m19881o();
                } else {
                    iM10574n = -1;
                }
                ref2.f36705e = iM10574n;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                m19923a(abstractC1350S);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "Le7/E;", "a", "(LN4/S;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<AbstractC1350S<?>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19559e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsExclusionsFragment f19560i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Ref2 f19561j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Ref f19562k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder, HttpsExclusionsFragment httpsExclusionsFragment, Ref2 ref2, Ref ref) {
                super(1);
                this.f19559e = optionalHolder;
                this.f19560i = httpsExclusionsFragment;
                this.f19561j = ref2;
                this.f19562k = ref;
            }

            /* JADX INFO: renamed from: a */
            public final void m19924a(AbstractC1350S<?> undo) {
                Intrinsics3.m34267g(undo, "$this$undo");
                HttpsExclusionsViewModel.Configuration configurationM1363a = this.f19559e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                C5494c c5494c = undo instanceof C5494c ? (C5494c) undo : null;
                if (c5494c != null) {
                    HttpsExclusionsFragment httpsExclusionsFragment = this.f19560i;
                    Ref2 ref2 = this.f19561j;
                    Ref ref = this.f19562k;
                    httpsExclusionsFragment.m19859Y().m10563c(configurationM1363a.getExclusionsMode(), c5494c.getRule(), ref2.f36705e);
                    httpsExclusionsFragment.m19859Y().m10579s(configurationM1363a.getExclusionsMode(), c5494c.getRule(), ref.f36704e);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC1350S<?> abstractC1350S) {
                m19924a(abstractC1350S);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$m$d */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<AbstractC1350S<?>, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final d f19563e = new d();

            public d() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(AbstractC1350S<?> swipeIf) {
                Intrinsics3.m34267g(swipeIf, "$this$swipeIf");
                return Boolean.valueOf(swipeIf instanceof C5494c);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5504m(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder, HttpsExclusionsFragment httpsExclusionsFragment) {
            super(1);
            this.f19550e = optionalHolder;
            this.f19551i = httpsExclusionsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m19921a(SwipeHandlers5 remove) {
            Intrinsics3.m34267g(remove, "$this$remove");
            Ref2 ref2 = new Ref2();
            ref2.f36705e = -1;
            Ref ref = new Ref();
            remove.getSnackMessageText().m1367e(new a(this.f19550e, this.f19551i));
            remove.m8743a(new b(this.f19550e, ref2, ref, this.f19551i));
            remove.m8752j(new c(this.f19550e, this.f19551i, ref2, ref));
            remove.m8751i(d.f19563e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(SwipeHandlers5 swipeHandlers5) {
            m19921a(swipeHandlers5);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$n */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5505n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsExclusionsViewModel.Configuration f19565i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5505n(HttpsExclusionsViewModel.Configuration configuration) {
            super(0);
            this.f19565i = configuration;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            HttpsFilteringMode httpsFilteringMode = HttpsExclusionsFragment.this.httpsFilteringMode;
            if (httpsFilteringMode == null) {
                return;
            }
            HttpsExclusionsFragment.this.m19859Y().m10576p(true, httpsFilteringMode);
            if (this.f19565i.getHttpsCertificateInstalled()) {
                return;
            }
            HttpsCaActivationActivity.Companion.m17219d(HttpsCaActivationActivity.INSTANCE, HttpsExclusionsFragment.this, false, null, 6, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$o */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5506o extends Lambda implements InterfaceC10177a<Unit> {
        public C5506o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            NavigationFragment.m14040p(HttpsExclusionsFragment.this, C7990f.f27796V4, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$p */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5507p extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<HttpsExclusionsViewModel.Configuration> f19567e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5507p(OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder) {
            super(0);
            this.f19567e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            HttpsExclusionsViewModel.Configuration configurationM1363a;
            HttpsExclusionsViewModel.Configuration configurationM1363a2 = this.f19567e.m1363a();
            return Boolean.valueOf(((configurationM1363a2 == null || configurationM1363a2.getHttpsFilteringEnabled()) && ((configurationM1363a = this.f19567e.m1363a()) == null || configurationM1363a.getHttpsCertificateInstalled())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5508q extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringMode f19568e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsExclusionsFragment f19569i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Function1<String, Boolean> f19570j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function2<String, Boolean, Unit> f19571k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f19572e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<ConstructCTI> f19573i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ HttpsExclusionsFragment f19574j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<String, Boolean> f19575k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function2<String, Boolean, Unit> f19576l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11264a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19577e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<ConstructLEIT> f19578i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Function1<String, Boolean> f19579j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function2<String, Boolean, Unit> f19580k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref4<ConstructCTI> f19581l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Dialog f19582m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11264a(HttpsExclusionsFragment httpsExclusionsFragment, Ref4<ConstructLEIT> ref4, Function1<? super String, Boolean> function1, Function2<? super String, ? super Boolean, Unit> function2, Ref4<ConstructCTI> ref5, Dialog dialog) {
                    super(0);
                    this.f19577e = httpsExclusionsFragment;
                    this.f19578i = ref4;
                    this.f19579j = function1;
                    this.f19580k = function2;
                    this.f19581l = ref5;
                    this.f19582m = dialog;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19577e.m19858X(this.f19578i.f36707e, this.f19579j, this.f19580k, this.f19581l.f36707e, this.f19582m);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(Ref4<ConstructLEIT> ref4, Ref4<ConstructCTI> ref5, HttpsExclusionsFragment httpsExclusionsFragment, Function1<? super String, Boolean> function1, Function2<? super String, ? super Boolean, Unit> function2) {
                super(1);
                this.f19572e = ref4;
                this.f19573i = ref5;
                this.f19574j = httpsExclusionsFragment;
                this.f19575k = function1;
                this.f19576l = function2;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v8, types: [T, android.view.View] */
            /* JADX WARN: Type inference failed for: r13v1, types: [T, android.view.View] */
            /* JADX INFO: renamed from: c */
            public static final void m19928c(Ref4 input, Ref4 includeSubdomains, HttpsExclusionsFragment this$0, Function1 isRuleExists, Function2 addRule, View view, Dialog dialog) {
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(includeSubdomains, "$includeSubdomains");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(isRuleExists, "$isRuleExists");
                Intrinsics3.m34267g(addRule, "$addRule");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                input.f36707e = view.findViewById(C7990f.f27888d6);
                ?? FindViewById = view.findViewById(C7990f.f27865b6);
                ((ConstructCTI) FindViewById).setChecked(true);
                includeSubdomains.f36707e = FindViewById;
                ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                if (constructLEIT != null) {
                    ConstructLEITExtensions.m12992b(constructLEIT, new C11264a(this$0, input, isRuleExists, addRule, includeSubdomains, dialog));
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m19929b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f19572e;
                final Ref4<ConstructCTI> ref5 = this.f19573i;
                final HttpsExclusionsFragment httpsExclusionsFragment = this.f19574j;
                final Function1<String, Boolean> function1 = this.f19575k;
                final Function2<String, Boolean, Unit> function2 = this.f19576l;
                customView.m1806a(new ViewConfiguration() { // from class: Z1.e
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        HttpsExclusionsFragment.C5508q.a.m19928c(ref4, ref5, httpsExclusionsFragment, function1, function2, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m19929b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsExclusionsFragment f19583e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<ConstructLEIT> f19584i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<String, Boolean> f19585j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function2<String, Boolean, Unit> f19586k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Ref4<ConstructCTI> f19587l;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$b$a */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19588e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Ref4<ConstructLEIT> f19589i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Function1<String, Boolean> f19590j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ Function2<String, Boolean, Unit> f19591k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Ref4<ConstructCTI> f19592l;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(HttpsExclusionsFragment httpsExclusionsFragment, Ref4<ConstructLEIT> ref4, Function1<? super String, Boolean> function1, Function2<? super String, ? super Boolean, Unit> function2, Ref4<ConstructCTI> ref5) {
                    super(1);
                    this.f19588e = httpsExclusionsFragment;
                    this.f19589i = ref4;
                    this.f19590j = function1;
                    this.f19591k = function2;
                    this.f19592l = ref5;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m19932c(HttpsExclusionsFragment this$0, Ref4 input, Function1 isRuleExists, Function2 addRule, Ref4 includeSubdomains, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(isRuleExists, "$isRuleExists");
                    Intrinsics3.m34267g(addRule, "$addRule");
                    Intrinsics3.m34267g(includeSubdomains, "$includeSubdomains");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19858X((ConstructLEIT) input.f36707e, isRuleExists, addRule, (ConstructCTI) includeSubdomains.f36707e, dialog);
                }

                /* JADX INFO: renamed from: b */
                public final void m19933b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29826ee);
                    final HttpsExclusionsFragment httpsExclusionsFragment = this.f19588e;
                    final Ref4<ConstructLEIT> ref4 = this.f19589i;
                    final Function1<String, Boolean> function1 = this.f19590j;
                    final Function2<String, Boolean, Unit> function2 = this.f19591k;
                    final Ref4<ConstructCTI> ref5 = this.f19592l;
                    positive.m1757e(new DialogInterface.b() { // from class: Z1.f
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsExclusionsFragment.C5508q.b.a.m19932c(httpsExclusionsFragment, ref4, function1, function2, ref5, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19933b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(HttpsExclusionsFragment httpsExclusionsFragment, Ref4<ConstructLEIT> ref4, Function1<? super String, Boolean> function1, Function2<? super String, ? super Boolean, Unit> function2, Ref4<ConstructCTI> ref5) {
                super(1);
                this.f19583e = httpsExclusionsFragment;
                this.f19584i = ref4;
                this.f19585j = function1;
                this.f19586k = function2;
                this.f19587l = ref5;
            }

            /* JADX INFO: renamed from: a */
            public final void m19930a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f19583e, this.f19584i, this.f19585j, this.f19586k, this.f19587l));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19930a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$q$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19593a;

            static {
                int[] iArr = new int[HttpsFilteringMode.values().length];
                try {
                    iArr[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f19593a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5508q(HttpsFilteringMode httpsFilteringMode, HttpsExclusionsFragment httpsExclusionsFragment, Function1<? super String, Boolean> function1, Function2<? super String, ? super Boolean, Unit> function2) {
            super(1);
            this.f19568e = httpsFilteringMode;
            this.f19569i = httpsExclusionsFragment;
            this.f19570j = function1;
            this.f19571k = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m19926a(DefaultDialogPackager defaultDialog) {
            int i10;
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f30040je);
            MessageViewPackager2<Dialog> messageViewPackager2M1281o = defaultDialog.m1281o();
            int i11 = c.f19593a[this.f19568e.ordinal()];
            if (i11 == 1) {
                i10 = C7996l.f29955he;
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = C7996l.f29998ie;
            }
            messageViewPackager2M1281o.m1315g(i10);
            Ref4 ref4 = new Ref4();
            Ref4 ref5 = new Ref4();
            defaultDialog.m1298C(C7991g.f28257T4, new a(ref4, ref5, this.f19569i, this.f19570j, this.f19571k));
            defaultDialog.m1296A(new b(this.f19569i, ref4, this.f19570j, this.f19571k, ref5));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19926a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5509r extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ HttpsFilteringMode f19594e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f19595i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ boolean f19596j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ Function1<String, Boolean> f19597k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ HttpsExclusionsFragment f19598l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ InterfaceC10191o<String, String, Boolean, Unit> f19599m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Function1<String, Unit> f19600n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "b", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f19601e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Ref4<ConstructCTI> f19602i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String f19603j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f19604k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(Ref4<ConstructLEIT> ref4, Ref4<ConstructCTI> ref5, String str, boolean z9) {
                super(1);
                this.f19601e = ref4;
                this.f19602i = ref5;
                this.f19603j = str;
                this.f19604k = z9;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v2, types: [T, android.view.View] */
            /* JADX INFO: renamed from: c */
            public static final void m19936c(Ref4 input, Ref4 includeSubdomains, String rule, boolean z9, View view, Dialog dialog) {
                T t10;
                Intrinsics3.m34267g(input, "$input");
                Intrinsics3.m34267g(includeSubdomains, "$includeSubdomains");
                Intrinsics3.m34267g(rule, "$rule");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "<anonymous parameter 1>");
                ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(rule);
                    t10 = constructLEIT;
                } else {
                    t10 = 0;
                }
                input.f36707e = t10;
                ?? FindViewById = view.findViewById(C7990f.f27865b6);
                ((ConstructCTI) FindViewById).setChecked(z9);
                includeSubdomains.f36707e = FindViewById;
            }

            /* JADX INFO: renamed from: b */
            public final void m19937b(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final Ref4<ConstructLEIT> ref4 = this.f19601e;
                final Ref4<ConstructCTI> ref5 = this.f19602i;
                final String str = this.f19603j;
                final boolean z9 = this.f19604k;
                customView.m1806a(new ViewConfiguration() { // from class: Z1.g
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        HttpsExclusionsFragment.C5509r.a.m19936c(ref4, ref5, str, z9, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m19937b(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Ref4<ConstructLEIT> f19605e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f19606i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Function1<String, Boolean> f19607j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ HttpsExclusionsFragment f19608k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ InterfaceC10191o<String, String, Boolean, Unit> f19609l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ Ref4<ConstructCTI> f19610m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Function1<String, Unit> f19611n;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$a */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Ref4<ConstructLEIT> f19612e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f19613i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ Function1<String, Boolean> f19614j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ HttpsExclusionsFragment f19615k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ InterfaceC10191o<String, String, Boolean, Unit> f19616l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ Ref4<ConstructCTI> f19617m;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Ref4<ConstructLEIT> ref4, String str, Function1<? super String, Boolean> function1, HttpsExclusionsFragment httpsExclusionsFragment, InterfaceC10191o<? super String, ? super String, ? super Boolean, Unit> interfaceC10191o, Ref4<ConstructCTI> ref5) {
                    super(1);
                    this.f19612e = ref4;
                    this.f19613i = str;
                    this.f19614j = function1;
                    this.f19615k = httpsExclusionsFragment;
                    this.f19616l = interfaceC10191o;
                    this.f19617m = ref5;
                }

                /* JADX WARN: Multi-variable type inference failed */
                /* JADX INFO: renamed from: c */
                public static final void m19940c(Ref4 input, String rule, Function1 isRuleExists, HttpsExclusionsFragment this$0, InterfaceC10191o editRule, Ref4 includeSubdomains, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    String trimmedText;
                    Intrinsics3.m34267g(input, "$input");
                    Intrinsics3.m34267g(rule, "$rule");
                    Intrinsics3.m34267g(isRuleExists, "$isRuleExists");
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(editRule, "$editRule");
                    Intrinsics3.m34267g(includeSubdomains, "$includeSubdomains");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    ConstructLEIT constructLEIT = (ConstructLEIT) input.f36707e;
                    if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                        dialog.dismiss();
                        return;
                    }
                    if (StringsJVM.m8997y(trimmedText)) {
                        ConstructLEIT constructLEIT2 = (ConstructLEIT) input.f36707e;
                        if (constructLEIT2 != null) {
                            constructLEIT2.m24367y(C7996l.f29611Zd, 1);
                            return;
                        }
                        return;
                    }
                    if (!Intrinsics3.m34262b(trimmedText, rule) && ((Boolean) isRuleExists.invoke(trimmedText)).booleanValue()) {
                        ConstructLEIT constructLEIT3 = (ConstructLEIT) input.f36707e;
                        if (constructLEIT3 != null) {
                            constructLEIT3.m24367y(C7996l.f29569Yd, 1);
                            return;
                        }
                        return;
                    }
                    if (this$0.m19859Y().m10564d(trimmedText)) {
                        ConstructCTI constructCTI = (ConstructCTI) includeSubdomains.f36707e;
                        editRule.invoke(rule, trimmedText, Boolean.valueOf(constructCTI != null ? constructCTI.isChecked() : false));
                        dialog.dismiss();
                    } else {
                        ConstructLEIT constructLEIT4 = (ConstructLEIT) input.f36707e;
                        if (constructLEIT4 != null) {
                            constructLEIT4.m24367y(C7996l.f29655ae, 1);
                        }
                    }
                }

                /* JADX INFO: renamed from: b */
                public final void m19941b(Buttons2 positive) {
                    Intrinsics3.m34267g(positive, "$this$positive");
                    positive.getText().m29804h(C7996l.f29912ge);
                    final Ref4<ConstructLEIT> ref4 = this.f19612e;
                    final String str = this.f19613i;
                    final Function1<String, Boolean> function1 = this.f19614j;
                    final HttpsExclusionsFragment httpsExclusionsFragment = this.f19615k;
                    final InterfaceC10191o<String, String, Boolean, Unit> interfaceC10191o = this.f19616l;
                    final Ref4<ConstructCTI> ref5 = this.f19617m;
                    positive.m1757e(new DialogInterface.b() { // from class: Z1.h
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsExclusionsFragment.C5509r.b.a.m19940c(ref4, str, function1, httpsExclusionsFragment, interfaceC10191o, ref5, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19941b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$b$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11265b extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function1<String, Unit> f19618e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ String f19619i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public C11265b(Function1<? super String, Unit> function1, String str) {
                    super(1);
                    this.f19618e = function1;
                    this.f19619i = str;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19943c(Function1 removeRule, String rule, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(removeRule, "$removeRule");
                    Intrinsics3.m34267g(rule, "$rule");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    removeRule.invoke(rule);
                    dialog.dismiss();
                }

                /* JADX INFO: renamed from: b */
                public final void m19944b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29869fe);
                    final Function1<String, Unit> function1 = this.f19618e;
                    final String str = this.f19619i;
                    negative.m1757e(new DialogInterface.b() { // from class: Z1.i
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsExclusionsFragment.C5509r.b.C11265b.m19943c(function1, str, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19944b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public b(Ref4<ConstructLEIT> ref4, String str, Function1<? super String, Boolean> function1, HttpsExclusionsFragment httpsExclusionsFragment, InterfaceC10191o<? super String, ? super String, ? super Boolean, Unit> interfaceC10191o, Ref4<ConstructCTI> ref5, Function1<? super String, Unit> function2) {
                super(1);
                this.f19605e = ref4;
                this.f19606i = str;
                this.f19607j = function1;
                this.f19608k = httpsExclusionsFragment;
                this.f19609l = interfaceC10191o;
                this.f19610m = ref5;
                this.f19611n = function2;
            }

            /* JADX INFO: renamed from: a */
            public final void m19938a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1771q(new a(this.f19605e, this.f19606i, this.f19607j, this.f19608k, this.f19609l, this.f19610m));
                buttons.m1769m(new C11265b(this.f19611n, this.f19606i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19938a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$r$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f19620a;

            static {
                int[] iArr = new int[HttpsFilteringMode.values().length];
                try {
                    iArr[HttpsFilteringMode.AllExceptDomainsFromList.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[HttpsFilteringMode.OnlyDomainsFromList.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f19620a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5509r(HttpsFilteringMode httpsFilteringMode, String str, boolean z9, Function1<? super String, Boolean> function1, HttpsExclusionsFragment httpsExclusionsFragment, InterfaceC10191o<? super String, ? super String, ? super Boolean, Unit> interfaceC10191o, Function1<? super String, Unit> function2) {
            super(1);
            this.f19594e = httpsFilteringMode;
            this.f19595i = str;
            this.f19596j = z9;
            this.f19597k = function1;
            this.f19598l = httpsExclusionsFragment;
            this.f19599m = interfaceC10191o;
            this.f19600n = function2;
        }

        /* JADX INFO: renamed from: a */
        public final void m19934a(DefaultDialogPackager defaultDialog) {
            int i10;
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29527Xd);
            MessageViewPackager2<Dialog> messageViewPackager2M1281o = defaultDialog.m1281o();
            int i11 = c.f19620a[this.f19594e.ordinal()];
            if (i11 == 1) {
                i10 = C7996l.f29955he;
            } else {
                if (i11 != 2) {
                    throw new NoWhenBranchMatchedException();
                }
                i10 = C7996l.f29998ie;
            }
            messageViewPackager2M1281o.m1315g(i10);
            Ref4 ref4 = new Ref4();
            Ref4 ref5 = new Ref4();
            defaultDialog.m1298C(C7991g.f28257T4, new a(ref4, ref5, this.f19595i, this.f19596j));
            defaultDialog.m1296A(new b(ref4, this.f19595i, this.f19597k, this.f19598l, this.f19599m, ref5, this.f19600n));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19934a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5510s extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ HttpsFilteringMode f19622i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/g;", "Le7/E;", "a", "(LD4/g;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Buttons3, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ HttpsExclusionsFragment f19623e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ HttpsFilteringMode f19624i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LD4/e;", "Le7/E;", "b", "(LD4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11266a extends Lambda implements Function1<Buttons2, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ HttpsExclusionsFragment f19625e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsFilteringMode f19626i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$s$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11267a extends Lambda implements Function1<View, Unit> {

                    /* JADX INFO: renamed from: e */
                    public static final C11267a f19627e = new C11267a();

                    public C11267a() {
                        super(1);
                    }

                    /* JADX WARN: Multi-variable type inference failed */
                    /* JADX INFO: renamed from: a */
                    public final void m19950a(View view) {
                        Intrinsics3.m34267g(view, "view");
                        ((Snack) new Snack(view).m14362r(C7996l.f30083ke)).m14369y();
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(View view) {
                        m19950a(view);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11266a(HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode) {
                    super(1);
                    this.f19625e = httpsExclusionsFragment;
                    this.f19626i = httpsFilteringMode;
                }

                /* JADX INFO: renamed from: c */
                public static final void m19948c(HttpsExclusionsFragment this$0, HttpsFilteringMode mode, Dialog dialog, DialogProgressAnimation dialogProgressAnimation) {
                    Intrinsics3.m34267g(this$0, "this$0");
                    Intrinsics3.m34267g(mode, "$mode");
                    Intrinsics3.m34267g(dialog, "dialog");
                    Intrinsics3.m34267g(dialogProgressAnimation, "<anonymous parameter 1>");
                    this$0.m19859Y().m10575o(mode);
                    dialog.dismiss();
                    FragmentExtensions3.m39304a(this$0, HttpsExclusionsFragment.f19433t, C11267a.f19627e);
                }

                /* JADX INFO: renamed from: b */
                public final void m19949b(Buttons2 negative) {
                    Intrinsics3.m34267g(negative, "$this$negative");
                    negative.getText().m29804h(C7996l.f29698be);
                    final HttpsExclusionsFragment httpsExclusionsFragment = this.f19625e;
                    final HttpsFilteringMode httpsFilteringMode = this.f19626i;
                    negative.m1757e(new DialogInterface.b() { // from class: Z1.j
                        @Override // p539y4.DialogInterface.b
                        /* JADX INFO: renamed from: a */
                        public final void mo699a(DialogInterface dialogInterface, DialogProgressAnimation dialogProgressAnimation) {
                            HttpsExclusionsFragment.C5510s.a.C11266a.m19948c(httpsExclusionsFragment, httpsFilteringMode, (Dialog) dialogInterface, dialogProgressAnimation);
                        }
                    });
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Buttons2 buttons2) {
                    m19949b(buttons2);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(HttpsExclusionsFragment httpsExclusionsFragment, HttpsFilteringMode httpsFilteringMode) {
                super(1);
                this.f19623e = httpsExclusionsFragment;
                this.f19624i = httpsFilteringMode;
            }

            /* JADX INFO: renamed from: a */
            public final void m19946a(Buttons3 buttons) {
                Intrinsics3.m34267g(buttons, "$this$buttons");
                buttons.m1769m(new C11266a(this.f19623e, this.f19624i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Buttons3 buttons3) {
                m19946a(buttons3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5510s(HttpsFilteringMode httpsFilteringMode) {
            super(1);
            this.f19622i = httpsFilteringMode;
        }

        /* JADX INFO: renamed from: a */
        public final void m19945a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.getTitle().m29804h(C7996l.f29783de);
            defaultDialog.m1281o().m1315g(C7996l.f29740ce);
            defaultDialog.m1296A(new a(HttpsExclusionsFragment.this, this.f19622i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m19945a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$t */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5511t extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f19628e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5511t(String str) {
            super(0);
            this.f19628e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f19628e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$u */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5512u extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f19629e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5512u(Fragment fragment) {
            super(0);
            this.f19629e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f19629e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5513v extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19630e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5513v(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f19630e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f19630e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5514w extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f19631e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5514w(Lazy5 lazy5) {
            super(0);
            this.f19631e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f19631e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5515x extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f19632e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f19633i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5515x(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f19632e = interfaceC10177a;
            this.f19633i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f19632e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f19633i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public HttpsExclusionsFragment() {
        C5511t c5511t = new C5511t(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5513v(new C5512u(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(HttpsExclusionsViewModel.class), new C5514w(lazy5M27661a), new C5515x(null, lazy5M27661a), c5511t);
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public static final void m19854a0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final void m19855e0(View view, OptionalHolder<HttpsExclusionsViewModel.Configuration> configurationHolder) {
        Context context;
        HttpsExclusionsViewModel.Configuration configurationM1363a;
        if (this.transitiveWarningHandler != null || (context = getContext()) == null || (configurationM1363a = configurationHolder.m1363a()) == null) {
            return;
        }
        int i10 = C7996l.f30341qe;
        Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63);
        if (spannedFromHtml == null) {
            return;
        }
        this.transitiveWarningHandler = new TransitiveWarningHandler(view, CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) spannedFromHtml, context.getText(C7996l.f30298pe), (InterfaceC10177a) new C5505n(configurationM1363a), (InterfaceC10177a) new C5506o(), (InterfaceC10177a) new C5507p(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null)));
    }

    /* JADX INFO: renamed from: V */
    public final void m19856V(HttpsFilteringMode mode) {
        HttpsFilteringMode httpsFilteringMode;
        int i10 = C5497f.f19506a[mode.ordinal()];
        if (i10 == 1) {
            httpsFilteringMode = HttpsFilteringMode.OnlyDomainsFromList;
        } else {
            if (i10 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            httpsFilteringMode = HttpsFilteringMode.AllExceptDomainsFromList;
        }
        this.httpsFilteringMode = httpsFilteringMode;
    }

    /* JADX INFO: renamed from: W */
    public final C5494c m19857W(HttpsExclusionsViewModel.Configuration configuration, String rule, boolean enabled, boolean includedSubdomains) {
        OptionalHolder optionalHolder = new OptionalHolder(null, 1, null);
        C5494c c5494c = new C5494c(this, configuration, new Holder(Boolean.valueOf(enabled)), rule, new Holder(Boolean.valueOf(includedSubdomains)), new Holder(Boolean.FALSE), new C5496e(this, new Holder(Boolean.valueOf(includedSubdomains)), rule, optionalHolder, configuration.getColorStrategy()));
        optionalHolder.m1367e(c5494c);
        return c5494c;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0015  */
    /* JADX INFO: renamed from: X */
    public final void m19858X(ConstructLEIT input, Function1<? super String, Boolean> isRuleExists, Function2<? super String, ? super Boolean, Unit> addRule, ConstructCTI includeSubdomains, Dialog dialog) {
        String lowerCase;
        String trimmedText;
        if (input == null || (trimmedText = input.getTrimmedText()) == null) {
            lowerCase = "";
        } else {
            lowerCase = trimmedText.toLowerCase(Locale.ROOT);
            Intrinsics3.m34266f(lowerCase, "toLowerCase(...)");
            if (lowerCase == null) {
                lowerCase = "";
            }
        }
        if (StringsJVM.m8997y(lowerCase)) {
            if (input != null) {
                input.m24367y(C7996l.f29611Zd, 1);
            }
        } else if (isRuleExists.invoke(lowerCase).booleanValue()) {
            if (input != null) {
                input.m24367y(C7996l.f29569Yd, 1);
            }
        } else if (m19859Y().m10564d(lowerCase)) {
            addRule.mo40893invoke(lowerCase, Boolean.valueOf(includeSubdomains != null ? includeSubdomains.isChecked() : false));
            dialog.dismiss();
        } else if (input != null) {
            input.m24367y(C7996l.f29655ae, 1);
        }
    }

    /* JADX INFO: renamed from: Y */
    public final HttpsExclusionsViewModel m19859Y() {
        return (HttpsExclusionsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: Z */
    public final void m19860Z(ImageView option, HttpsFilteringMode mode) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28485j, new C5501j(option, this, mode));
        option.setOnClickListener(new View.OnClickListener() { // from class: Z1.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HttpsExclusionsFragment.m19854a0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: renamed from: b0 */
    public final RecyclerAssistant m19861b0(OptionalHolder<HttpsExclusionsViewModel.Configuration> configurationHolder, RecyclerView recyclerView, ConstructLEIT searchView) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5502k(searchView, this, configurationHolder), 2, null);
    }

    /* JADX INFO: renamed from: c0 */
    public final void m19862c0(TextView textView, HttpsFilteringMode httpsFilteringMode) {
        int i10 = C5497f.f19506a[httpsFilteringMode.ordinal()];
        if (i10 == 1) {
            textView.setText(textView.getContext().getString(C7996l.f30212ne));
        } else {
            if (i10 != 2) {
                return;
            }
            Context context = textView.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            int i11 = C7996l.f30255oe;
            textView.setText(i11 == 0 ? null : HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(new Object[0], 0)), 63));
        }
    }

    /* JADX INFO: renamed from: d0 */
    public final void m19863d0(SwipeHandlerGroups swipeHandlerGroups, OptionalHolder<HttpsExclusionsViewModel.Configuration> optionalHolder) {
        swipeHandlerGroups.m8756a(SwipeHandlers2.Right, new C5503l(optionalHolder, this));
        swipeHandlerGroups.m8758c(SwipeHandlers2.Left, new C5504m(optionalHolder, this));
    }

    /* JADX INFO: renamed from: f0 */
    public final void m19864f0(HttpsFilteringMode mode, Function1<? super String, Boolean> isRuleExists, Function2<? super String, ? super Boolean, Unit> addRule, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Add a new Https exclusion, https mode: " + mode, null, sourceView, new C5508q(mode, this, isRuleExists, addRule), 4, null);
    }

    /* JADX INFO: renamed from: g0 */
    public final void m19865g0(HttpsFilteringMode mode, String rule, boolean allSubdomains, Function1<? super String, Boolean> isRuleExists, InterfaceC10191o<? super String, ? super String, ? super Boolean, Unit> editRule, Function1<? super String, Unit> removeRule) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Edit Https exclusion dialog", null, null, new C5509r(mode, rule, allSubdomains, isRuleExists, this, editRule, removeRule), 4, null);
    }

    /* JADX INFO: renamed from: h0 */
    public final void m19866h0(HttpsFilteringMode mode, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "HTTPS Exclusions reset to defaults dialog", null, sourceView, new C5510s(mode), 4, null);
    }

    /* JADX INFO: renamed from: i0 */
    public final HttpsFilteringMode m19867i0(boolean z9) {
        return z9 ? HttpsFilteringMode.AllExceptDomainsFromList : HttpsFilteringMode.OnlyDomainsFromList;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28464y1, container, false);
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
        this.searchView = null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        HttpsFilteringMode httpsFilteringMode = this.httpsFilteringMode;
        if (httpsFilteringMode != null) {
            m19859Y().m10572l(httpsFilteringMode);
        }
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        Bundle arguments = getArguments();
        HttpsFilteringMode httpsFilteringModeM19867i0 = null;
        if (arguments != null) {
            if (!arguments.containsKey("show_allowlist")) {
                arguments = null;
            }
            if (arguments != null) {
                httpsFilteringModeM19867i0 = m19867i0(arguments.getBoolean("show_allowlist", false));
            }
        }
        this.httpsFilteringMode = httpsFilteringModeM19867i0;
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) collapsingView.findViewById(C7990f.f28104x2);
        TextView textView = (TextView) collapsingView.findViewById(C7990f.f27990m9);
        TextView textView2 = (TextView) collapsingView.findViewById(C7990f.f27804W1);
        this.searchView = (ConstructLEIT) collapsingView.findViewById(C7990f.f28132z8);
        ConstructLEIT constructLEIT = (ConstructLEIT) collapsingView.findViewById(C7990f.f27961k2);
        CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
        ConstructLEIT constructLEIT2 = this.searchView;
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT2, constructLEIT, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27804W1), Integer.valueOf(C7990f.f28132z8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27972l2), Integer.valueOf(C7990f.f27961k2)))));
        Intrinsics3.m34264d(recyclerView);
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        int iM40365a = ColorExtensions.m40365a(context, C7986b.f27305z);
        Context context2 = view.getContext();
        Intrinsics3.m34266f(context2, "getContext(...)");
        new RVFastScroller(recyclerView, iM40365a, ColorExtensions.m40365a(context2, C7986b.f27267A), new C5498g(collapsingView));
        RealTimeLiveData<OptionalHolder<HttpsExclusionsViewModel.Configuration>> realTimeLiveDataM10567g = m19859Y().m10567g();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM10567g.observe(viewLifecycleOwner, new C5500i(new C5499h(imageView, textView, textView2, view, recyclerView, animationView, collapsingView)));
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BS\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b0\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011B9\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0010\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0012J\u0015\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u0004¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR!\u0010\n\u001a\f\u0012\b\u0012\u00060\tR\u00020\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R)\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\f0\u000b0\b8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\"\u0010!R\u0017\u0010\u000f\u001a\u00020\u000e8\u0006¢\u0006\f\n\u0004\b\u001c\u0010#\u001a\u0004\b\u001e\u0010$¨\u0006%"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "LC5/a;", "", "enabled", "", "rule", "LC5/b;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;", "exclusionEntityHolder", "Lkotlin/Function1;", "Le7/E;", "onExclusionEntityCheckedHolder", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/a;Ljava/lang/String;LC5/b;LC5/b;LX4/a;)V", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LC5/a;Ljava/lang/String;LC5/b;LX4/a;)V", "checked", "l", "(Z)V", "g", "LC5/a;", "j", "()LC5/a;", "h", "Ljava/lang/String;", "k", "()Ljava/lang/String;", IntegerTokenConverter.CONVERTER_KEY, "LC5/b;", "getExclusionEntityHolder", "()LC5/b;", "getOnExclusionEntityCheckedHolder", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5496e extends AbstractC1350S<C5496e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final Holder<Boolean> enabled;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final String rule;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final OptionalHolder<C5494c> exclusionEntityHolder;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final OptionalHolder<Function1<Boolean, Unit>> onExclusionEntityCheckedHolder;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<Function1<Boolean, Unit>> f19496e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19497i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f19498j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ OptionalHolder<C5494c> f19499k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11259a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructCTI f19500e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11259a(ConstructCTI constructCTI) {
                    super(1);
                    this.f19500e = constructCTI;
                }

                /* JADX INFO: renamed from: a */
                public final void m19899a(boolean z9) {
                    ConstructCTI constructCTI = this.f19500e;
                    if (constructCTI != null) {
                        constructCTI.setCheckedQuietly(z9);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19899a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$a$b */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f19501e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ OptionalHolder<C5494c> f19502i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(Holder<Boolean> holder, OptionalHolder<C5494c> optionalHolder) {
                    super(1);
                    this.f19501e = holder;
                    this.f19502i = optionalHolder;
                }

                /* JADX INFO: renamed from: a */
                public final void m19900a(boolean z9) {
                    this.f19501e.m1362b(Boolean.valueOf(z9));
                    C5494c c5494cM1363a = this.f19502i.m1363a();
                    if (c5494cM1363a != null) {
                        c5494cM1363a.m19882p(z9);
                    }
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19900a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<Function1<Boolean, Unit>> optionalHolder, ColorStrategy colorStrategy, Holder<Boolean> holder, OptionalHolder<C5494c> optionalHolder2) {
                super(3);
                this.f19496e = optionalHolder;
                this.f19497i = colorStrategy;
                this.f19498j = holder;
                this.f19499k = optionalHolder2;
            }

            /* JADX INFO: renamed from: a */
            public final void m19898a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                this.f19496e.m1367e(new C11259a((ConstructCTI) aVar.m8778b(C7990f.f27935h9)));
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                view.setBackgroundColor(ColorExtensions.m40365a(context, C7986b.f27286g));
                ConstructCTI constructCTI = (ConstructCTI) aVar.m8778b(C7990f.f27935h9);
                if (constructCTI != null) {
                    ColorStrategy colorStrategy = this.f19497i;
                    Holder<Boolean> holder = this.f19498j;
                    OptionalHolder<C5494c> optionalHolder = this.f19499k;
                    Context context2 = view.getContext();
                    Intrinsics3.m34266f(context2, "getContext(...)");
                    constructCTI.setBackgroundColor(ColorExtensions.m40365a(context2, C7986b.f27286g));
                    ViewColorStrategyExtensions.m13524e(constructCTI, colorStrategy);
                    constructCTI.m24260t(holder.m1361a().booleanValue(), new b(holder, optionalHolder));
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m19898a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5496e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19503e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f19503e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5496e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getRule(), this.f19503e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$e$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5496e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f19504e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f19505i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, ColorStrategy colorStrategy) {
                super(1);
                this.f19504e = holder;
                this.f19505i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5496e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.m19895j().m1361a().booleanValue() == this.f19504e.m1361a().booleanValue() && it.getColorStrategy() == this.f19505i);
            }
        }

        public C5496e(Holder<Boolean> holder, String str, OptionalHolder<C5494c> optionalHolder, OptionalHolder<Function1<Boolean, Unit>> optionalHolder2, ColorStrategy colorStrategy) {
            super(C7991g.f28178G3, new a(optionalHolder2, colorStrategy, holder, optionalHolder), null, new b(str), new c(holder, colorStrategy), false, 36, null);
            this.enabled = holder;
            this.rule = str;
            this.exclusionEntityHolder = optionalHolder;
            this.onExclusionEntityCheckedHolder = optionalHolder2;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: j */
        public final Holder<Boolean> m19895j() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final String getRule() {
            return this.rule;
        }

        /* JADX INFO: renamed from: l */
        public final void m19897l(boolean checked) {
            Function1<Boolean, Unit> function1M1363a = this.onExclusionEntityCheckedHolder.m1363a();
            if (function1M1363a != null) {
                function1M1363a.invoke(Boolean.valueOf(checked));
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C5496e(HttpsExclusionsFragment httpsExclusionsFragment, Holder<Boolean> enabled, String rule, OptionalHolder<C5494c> exclusionEntityHolder, ColorStrategy colorStrategy) {
            this(enabled, rule, exclusionEntityHolder, new OptionalHolder(null, 1, null), colorStrategy);
            Intrinsics3.m34267g(enabled, "enabled");
            Intrinsics3.m34267g(rule, "rule");
            Intrinsics3.m34267g(exclusionEntityHolder, "exclusionEntityHolder");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c */
    /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001e\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B}\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0010\r\u001a\u00060\fR\u00020\u0002\u0012\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e\u0012\u0018\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u00120\u000e¢\u0006\u0004\b\u0014\u0010\u0015BO\b\u0016\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\n\u0010\r\u001a\u00060\fR\u00020\u0002¢\u0006\u0004\b\u0014\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0010¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001a\u001a\u00020\u00102\u0006\u0010\u0019\u001a\u00020\u0006¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001e\u0010$\u001a\u0004\b%\u0010&R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\"\u0010!\u001a\u0004\b'\u0010#R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b'\u0010!\u001a\u0004\b(\u0010#R\u001b\u0010\r\u001a\u00060\fR\u00020\u00028\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R#\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b%\u0010,\u001a\u0004\b-\u0010.R)\u0010\u0013\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00100\u00120\u000e8\u0006¢\u0006\f\n\u0004\b*\u0010,\u001a\u0004\b/\u0010.¨\u00060"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;", "LN4/p;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "LS2/a$a;", "configuration", "LC5/a;", "", "enabled", "", "rule", "includedSubdomains", "openedHolder", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;", "subentity", "LC5/b;", "Lkotlin/Function0;", "Le7/E;", "closePayloadHolder", "Lkotlin/Function1;", "onSubdomainsIncludedEntityCheckedHolder", "<init>", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;LC5/a;Ljava/lang/String;LC5/a;LC5/a;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;LC5/b;LC5/b;)V", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;LS2/a$a;LC5/a;Ljava/lang/String;LC5/a;LC5/a;Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;)V", "o", "()V", "checked", "p", "(Z)V", "g", "LS2/a$a;", IntegerTokenConverter.CONVERTER_KEY, "()LS2/a$a;", "h", "LC5/a;", "j", "()LC5/a;", "Ljava/lang/String;", "m", "()Ljava/lang/String;", "k", "l", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;", "n", "()Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$e;", "LC5/b;", "getClosePayloadHolder", "()LC5/b;", "getOnSubdomainsIncludedEntityCheckedHolder", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5494c extends C1378p<C5494c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final HttpsExclusionsViewModel.Configuration configuration;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Holder<Boolean> enabled;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final String rule;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Holder<Boolean> includedSubdomains;

        /* JADX INFO: renamed from: k, reason: from kotlin metadata */
        public final Holder<Boolean> openedHolder;

        /* JADX INFO: renamed from: l, reason: from kotlin metadata */
        public final C5496e subentity;

        /* JADX INFO: renamed from: m, reason: from kotlin metadata */
        public final OptionalHolder<InterfaceC10177a<Unit>> closePayloadHolder;

        /* JADX INFO: renamed from: n, reason: from kotlin metadata */
        public final OptionalHolder<Function1<Boolean, Unit>> onSubdomainsIncludedEntityCheckedHolder;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;", "view", "LN4/P$b;", "LN4/P;", "assistant", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructHTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructHTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<InterfaceC10177a<Unit>> f19459e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ OptionalHolder<Function1<Boolean, Unit>> f19460i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f19461j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Holder<Boolean> f19462k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Holder<Boolean> f19463l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ String f19464m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ HttpsExclusionsViewModel.Configuration f19465n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ HttpsExclusionsFragment f19466o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ C5496e f19467p;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11257a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ RecyclerAdapter.b f19468e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ UniversalViewHolder.a f19469i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11257a(RecyclerAdapter.b bVar, UniversalViewHolder.a aVar) {
                    super(0);
                    this.f19468e = bVar;
                    this.f19469i = aVar;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f19468e.m8640m(this.f19469i, 1);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$b */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructHTI f19470e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ Holder<Boolean> f19471i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(ConstructHTI constructHTI, Holder<Boolean> holder) {
                    super(1);
                    this.f19470e = constructHTI;
                    this.f19471i = holder;
                }

                /* JADX INFO: renamed from: a */
                public final void m19886a(boolean z9) {
                    ConstructHybridCheckBox.EnumC6925c enumC6925c;
                    ConstructHTI constructHTI = this.f19470e;
                    if (z9 || this.f19471i.m1361a().booleanValue()) {
                        enumC6925c = ((!z9 || this.f19471i.m1361a().booleanValue()) && !z9 && this.f19471i.m1361a().booleanValue()) ? ConstructHybridCheckBox.EnumC6925c.Indeterminate : ConstructHybridCheckBox.EnumC6925c.Checked;
                    } else {
                        enumC6925c = ConstructHybridCheckBox.EnumC6925c.Unchecked;
                    }
                    constructHTI.setState(enumC6925c);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19886a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$c */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;", "it", "Le7/E;", "a", "(Lcom/adguard/mobile/multikit/common/ui/view/ConstructHybridCheckBox$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements Function1<ConstructHybridCheckBox.EnumC6925c, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Holder<Boolean> f19472e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ HttpsExclusionsFragment f19473i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ HttpsExclusionsViewModel.Configuration f19474j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ String f19475k;

                /* JADX INFO: renamed from: l */
                public final /* synthetic */ Holder<Boolean> f19476l;

                /* JADX INFO: renamed from: m */
                public final /* synthetic */ C5496e f19477m;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
                @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
                public /* synthetic */ class C11258a {

                    /* JADX INFO: renamed from: a */
                    public static final /* synthetic */ int[] f19478a;

                    static {
                        int[] iArr = new int[ConstructHybridCheckBox.EnumC6925c.values().length];
                        try {
                            iArr[ConstructHybridCheckBox.EnumC6925c.Unchecked.ordinal()] = 1;
                        } catch (NoSuchFieldError unused) {
                        }
                        try {
                            iArr[ConstructHybridCheckBox.EnumC6925c.Indeterminate.ordinal()] = 2;
                        } catch (NoSuchFieldError unused2) {
                        }
                        try {
                            iArr[ConstructHybridCheckBox.EnumC6925c.Checked.ordinal()] = 3;
                        } catch (NoSuchFieldError unused3) {
                        }
                        f19478a = iArr;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(Holder<Boolean> holder, HttpsExclusionsFragment httpsExclusionsFragment, HttpsExclusionsViewModel.Configuration configuration, String str, Holder<Boolean> holder2, C5496e c5496e) {
                    super(1);
                    this.f19472e = holder;
                    this.f19473i = httpsExclusionsFragment;
                    this.f19474j = configuration;
                    this.f19475k = str;
                    this.f19476l = holder2;
                    this.f19477m = c5496e;
                }

                /* JADX INFO: renamed from: a */
                public final void m19887a(ConstructHybridCheckBox.EnumC6925c it) {
                    Intrinsics3.m34267g(it, "it");
                    int[] iArr = C11258a.f19478a;
                    int i10 = iArr[it.ordinal()];
                    boolean z9 = false;
                    if (i10 == 1) {
                        Holder<Boolean> holder = this.f19472e;
                        Boolean bool = Boolean.FALSE;
                        holder.m1362b(bool);
                        this.f19473i.m19859Y().m10578r(this.f19474j.getExclusionsMode(), this.f19475k, false);
                        this.f19476l.m1362b(bool);
                        this.f19477m.m19895j().m1362b(bool);
                        this.f19473i.m19859Y().m10579s(this.f19474j.getExclusionsMode(), this.f19475k, true);
                    } else if (i10 == 2) {
                        if (!this.f19472e.m1361a().booleanValue()) {
                            this.f19472e.m1362b(Boolean.TRUE);
                            this.f19473i.m19859Y().m10578r(this.f19474j.getExclusionsMode(), this.f19475k, true);
                        }
                        Holder<Boolean> holder2 = this.f19476l;
                        Boolean bool2 = Boolean.FALSE;
                        holder2.m1362b(bool2);
                        this.f19477m.m19895j().m1362b(bool2);
                        this.f19473i.m19859Y().m10579s(this.f19474j.getExclusionsMode(), this.f19475k, true);
                    } else if (i10 == 3) {
                        Holder<Boolean> holder3 = this.f19472e;
                        Boolean bool3 = Boolean.TRUE;
                        holder3.m1362b(bool3);
                        this.f19473i.m19859Y().m10578r(this.f19474j.getExclusionsMode(), this.f19475k, true);
                        this.f19476l.m1362b(bool3);
                        this.f19477m.m19895j().m1362b(bool3);
                        this.f19473i.m19859Y().m10579s(this.f19474j.getExclusionsMode(), this.f19475k, false);
                    }
                    C5496e c5496e = this.f19477m;
                    int i11 = iArr[it.ordinal()];
                    if (i11 != 1 && i11 != 2) {
                        if (i11 != 3) {
                            throw new NoWhenBranchMatchedException();
                        }
                        z9 = true;
                    }
                    c5496e.m19897l(z9);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(ConstructHybridCheckBox.EnumC6925c enumC6925c) {
                    m19887a(enumC6925c);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$a$d */
            /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "opened", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class d extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructHTI f19479e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public d(ConstructHTI constructHTI) {
                    super(1);
                    this.f19479e = constructHTI;
                }

                /* JADX INFO: renamed from: a */
                public final void m19888a(boolean z9) {
                    EndImage.a.m37252a(this.f19479e, z9 ? C7989e.f27481k0 : C7989e.f27466h0, false, 2, null);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m19888a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<InterfaceC10177a<Unit>> optionalHolder, OptionalHolder<Function1<Boolean, Unit>> optionalHolder2, Holder<Boolean> holder, Holder<Boolean> holder2, Holder<Boolean> holder3, String str, HttpsExclusionsViewModel.Configuration configuration, HttpsExclusionsFragment httpsExclusionsFragment, C5496e c5496e) {
                super(3);
                this.f19459e = optionalHolder;
                this.f19460i = optionalHolder2;
                this.f19461j = holder;
                this.f19462k = holder2;
                this.f19463l = holder3;
                this.f19464m = str;
                this.f19465n = configuration;
                this.f19466o = httpsExclusionsFragment;
                this.f19467p = c5496e;
            }

            /* JADX INFO: renamed from: c */
            public static final void m19884c(Holder openedHolder, Function1 setEndIcon, ConstructHTI view, RecyclerAdapter.b assistant, UniversalViewHolder.a this_null, C5496e subentity, HttpsExclusionsFragment this$0, HttpsExclusionsViewModel.Configuration configuration, View view2) {
                Intrinsics3.m34267g(openedHolder, "$openedHolder");
                Intrinsics3.m34267g(setEndIcon, "$setEndIcon");
                Intrinsics3.m34267g(view, "$view");
                Intrinsics3.m34267g(assistant, "$assistant");
                Intrinsics3.m34267g(this_null, "$this_null");
                Intrinsics3.m34267g(subentity, "$subentity");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(configuration, "$configuration");
                boolean zBooleanValue = ((Boolean) openedHolder.m1361a()).booleanValue();
                openedHolder.m1362b(Boolean.valueOf(!((Boolean) openedHolder.m1361a()).booleanValue()));
                setEndIcon.invoke(openedHolder.m1361a());
                if (zBooleanValue) {
                    EndImage.a.m37252a(view, C7989e.f27466h0, false, 2, null);
                    assistant.m8640m(this_null, 1);
                } else {
                    EndImage.a.m37252a(view, C7989e.f27481k0, false, 2, null);
                    subentity.m19895j().m1362b(Boolean.valueOf(!this$0.m19859Y().m10570j(configuration.getExclusionsMode(), subentity.getRule())));
                    Unit unit = Unit.f31232a;
                    assistant.m8630c(this_null, subentity);
                }
            }

            /* JADX INFO: renamed from: b */
            public final void m19885b(final UniversalViewHolder.a aVar, final ConstructHTI view, final RecyclerAdapter.b assistant) {
                ConstructHybridCheckBox.EnumC6925c enumC6925c;
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(assistant, "assistant");
                this.f19459e.m1367e(new C11257a(assistant, aVar));
                this.f19460i.m1367e(new b(view, this.f19461j));
                if (this.f19461j.m1361a().booleanValue() && this.f19462k.m1361a().booleanValue()) {
                    enumC6925c = ConstructHybridCheckBox.EnumC6925c.Checked;
                } else {
                    enumC6925c = this.f19461j.m1361a().booleanValue() ? ConstructHybridCheckBox.EnumC6925c.Indeterminate : ConstructHybridCheckBox.EnumC6925c.Unchecked;
                }
                view.m24269t(enumC6925c, new c(this.f19461j, this.f19466o, this.f19465n, this.f19464m, this.f19462k, this.f19467p));
                final d dVar = new d(view);
                dVar.invoke(this.f19463l.m1361a());
                view.setMiddleTitle(this.f19464m);
                view.setCompoundButtonTalkback(this.f19464m);
                final Holder<Boolean> holder = this.f19463l;
                final C5496e c5496e = this.f19467p;
                final HttpsExclusionsFragment httpsExclusionsFragment = this.f19466o;
                final HttpsExclusionsViewModel.Configuration configuration = this.f19465n;
                view.setOnClickListener(new View.OnClickListener() { // from class: Z1.c
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        HttpsExclusionsFragment.C5494c.a.m19884c(holder, dVar, view, assistant, aVar, c5496e, httpsExclusionsFragment, configuration, view2);
                    }
                });
                ViewColorStrategyExtensions.m13524e(view, this.f19465n.getColorStrategy());
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructHTI constructHTI, RecyclerAdapter.b bVar) {
                m19885b(aVar, constructHTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$b */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5494c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f19480e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(1);
                this.f19480e = str;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5494c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(it.getRule(), this.f19480e));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.preferences.network.https.HttpsExclusionsFragment$c$c */
        /* JADX INFO: compiled from: HttpsExclusionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;", "Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/preferences/network/https/HttpsExclusionsFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5494c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ Holder<Boolean> f19481e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Holder<Boolean> f19482i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Holder<Boolean> f19483j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ C5496e f19484k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ HttpsExclusionsViewModel.Configuration f19485l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(Holder<Boolean> holder, Holder<Boolean> holder2, Holder<Boolean> holder3, C5496e c5496e, HttpsExclusionsViewModel.Configuration configuration) {
                super(1);
                this.f19481e = holder;
                this.f19482i = holder2;
                this.f19483j = holder3;
                this.f19484k = c5496e;
                this.f19485l = configuration;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5494c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(it.m19876j().m1361a().booleanValue() == this.f19481e.m1361a().booleanValue() && it.m19877k().m1361a().booleanValue() == this.f19482i.m1361a().booleanValue() && it.m19878l().m1361a().booleanValue() == this.f19483j.m1361a().booleanValue() && Intrinsics3.m34262b(it.getSubentity(), this.f19484k) && it.getConfiguration().getColorStrategy() == this.f19485l.getColorStrategy());
            }
        }

        public C5494c(HttpsExclusionsViewModel.Configuration configuration, Holder<Boolean> holder, String str, Holder<Boolean> holder2, Holder<Boolean> holder3, C5496e c5496e, OptionalHolder<InterfaceC10177a<Unit>> optionalHolder, OptionalHolder<Function1<Boolean, Unit>> optionalHolder2) {
            super(new a(optionalHolder, optionalHolder2, holder, holder2, holder3, str, configuration, HttpsExclusionsFragment.this, c5496e), null, new b(str), new c(holder, holder2, holder3, c5496e, configuration), false, 18, null);
            this.configuration = configuration;
            this.enabled = holder;
            this.rule = str;
            this.includedSubdomains = holder2;
            this.openedHolder = holder3;
            this.subentity = c5496e;
            this.closePayloadHolder = optionalHolder;
            this.onSubdomainsIncludedEntityCheckedHolder = optionalHolder2;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final HttpsExclusionsViewModel.Configuration getConfiguration() {
            return this.configuration;
        }

        /* JADX INFO: renamed from: j */
        public final Holder<Boolean> m19876j() {
            return this.enabled;
        }

        /* JADX INFO: renamed from: k */
        public final Holder<Boolean> m19877k() {
            return this.includedSubdomains;
        }

        /* JADX INFO: renamed from: l */
        public final Holder<Boolean> m19878l() {
            return this.openedHolder;
        }

        /* JADX INFO: renamed from: m, reason: from getter */
        public final String getRule() {
            return this.rule;
        }

        /* JADX INFO: renamed from: n, reason: from getter */
        public final C5496e getSubentity() {
            return this.subentity;
        }

        /* JADX INFO: renamed from: o */
        public final void m19881o() {
            if (this.openedHolder.m1361a().booleanValue()) {
                this.openedHolder.m1362b(Boolean.FALSE);
                InterfaceC10177a<Unit> interfaceC10177aM1363a = this.closePayloadHolder.m1363a();
                if (interfaceC10177aM1363a != null) {
                    interfaceC10177aM1363a.invoke();
                }
            }
        }

        /* JADX INFO: renamed from: p */
        public final void m19882p(boolean checked) {
            Function1<Boolean, Unit> function1M1363a = this.onSubdomainsIncludedEntityCheckedHolder.m1363a();
            if (function1M1363a != null) {
                function1M1363a.invoke(Boolean.valueOf(checked));
            }
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public C5494c(HttpsExclusionsFragment httpsExclusionsFragment, HttpsExclusionsViewModel.Configuration configuration, Holder<Boolean> enabled, String rule, Holder<Boolean> includedSubdomains, Holder<Boolean> openedHolder, C5496e subentity) {
            this(configuration, enabled, rule, includedSubdomains, openedHolder, subentity, new OptionalHolder(null, 1, null), new OptionalHolder(null, 1, null));
            Intrinsics3.m34267g(configuration, "configuration");
            Intrinsics3.m34267g(enabled, "enabled");
            Intrinsics3.m34267g(rule, "rule");
            Intrinsics3.m34267g(includedSubdomains, "includedSubdomains");
            Intrinsics3.m34267g(openedHolder, "openedHolder");
            Intrinsics3.m34267g(subentity, "subentity");
        }
    }
}
