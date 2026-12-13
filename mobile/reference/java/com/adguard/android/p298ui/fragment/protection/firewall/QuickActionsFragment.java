package com.adguard.android.p298ui.fragment.protection.firewall;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.content.ContextCompat;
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
import com.adguard.android.p298ui.fragment.protection.firewall.QuickActionsFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingViewOrchestrator;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlinx.datetime.internal.dateCalculations;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p008A7.KFunction;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p026C5.OptionalHolder;
import p046E5.Icon;
import p115L4.PopupInterface2;
import p115L4.PopupItem;
import p115L4.PopupPackager;
import p115L4.PopupPackager2;
import p139N8.Strings2;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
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
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p334f7._Collections;
import p343g5.RealTimeLiveData;
import p343g5.SoftInputModeAssistant;
import p354h5.Animation;
import p461r2.SearchQueryNormalization;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p530x5.MemCache;
import p538y3.ColorExtensions;
import p538y3.StringExtensions4;
import p544z.EventRefererPage;
import p554I2.QuickActionsViewModel;
import p557N4.AbstractC1350S;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.PlaceholderHandler;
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
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: QuickActionsFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 Q2\u00020\u00012\u00020\u0002:\u0005RSTUVB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\r\u001a\u00020\u00072\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ-\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u0017\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010#\u001a\u00020\u00072\u0006\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\u00072\u0006\u0010\"\u001a\u00020\u0005H\u0002¢\u0006\u0004\b%\u0010\tJ\u0013\u0010(\u001a\u00020'*\u00020&H\u0002¢\u0006\u0004\b(\u0010)J-\u00100\u001a\u0004\u0018\u00010\u00052\u0006\u0010+\u001a\u00020*2\b\u0010-\u001a\u0004\u0018\u00010,2\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b0\u00101J!\u00103\u001a\u00020\u00072\u0006\u00102\u001a\u00020\u00052\b\u0010/\u001a\u0004\u0018\u00010.H\u0016¢\u0006\u0004\b3\u00104J\u000f\u00106\u001a\u000205H\u0016¢\u0006\u0004\b6\u00107J\u000f\u00108\u001a\u00020\u0007H\u0016¢\u0006\u0004\b8\u0010\u0004J\u000f\u00109\u001a\u00020\u0007H\u0016¢\u0006\u0004\b9\u0010\u0004R\u001b\u0010?\u001a\u00020:8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>R'\u0010E\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020A0@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bB\u0010<\u001a\u0004\bC\u0010DR\u0018\u0010H\u001a\u0004\u0018\u00010\u00138\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0018\u0010L\u001a\u0004\u0018\u00010I8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010KR\u0014\u0010P\u001a\u00020M8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bN\u0010O¨\u0006W"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;", "LP1/j;", "LB2/a;", "<init>", "()V", "Landroid/view/View;", "option", "Le7/E;", "b0", "(Landroid/view/View;)V", "LC5/b;", "LI2/W$e;", "configurationHolder", "e0", "(LC5/b;)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;", "searchView", "LN4/Q;", "d0", "(Landroidx/recyclerview/widget/RecyclerView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructLEIT;LC5/b;)LN4/Q;", "Landroid/widget/TextView;", "counter", "", "count", "X", "(Landroid/widget/TextView;I)V", "", "time", "", "V", "(J)Ljava/lang/String;", "privacyUrl", "sourceView", "f0", "(Ljava/lang/String;Landroid/view/View;)V", "g0", "LI2/W$f;", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;", "h0", "(LI2/W$f;)Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "T", "()Lz/e;", "onResume", "onDestroyView", "LI2/W;", "m", "Le7/g;", "W", "()LI2/W;", "vm", "Lx5/n;", "LE5/b;", "n", "U", "()Lx5/n;", "iconCache", "o", "LN4/Q;", "recyclerAssistant", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "Lg5/q;", "q", "Lg5/q;", "softInputModeAssistant", "r", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class QuickActionsFragment extends BackButtonTelemetryTrackingFragment implements RelatedToUsageAccess {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 iconCache;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant recyclerAssistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public final SoftInputModeAssistant softInputModeAssistant;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$a */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\u0018\u00002\u00020\u0001BA\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0013\u0010\u000fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010\r\u001a\u0004\b\f\u0010\u000fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;", "", "", "networkIcon", "buttonText", "descriptionText", "reasonText", "buttonBackground", "LX4/a;", "colorStrategy", "<init>", "(IIIIILX4/a;)V", "a", "I", "e", "()I", "b", "c", DateTokenConverter.CONVERTER_KEY, "f", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6227a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int networkIcon;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int buttonText;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int descriptionText;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int reasonText;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final int buttonBackground;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        public C6227a(@DrawableRes int i10, @StringRes int i11, @StringRes int i12, @StringRes int i13, @DrawableRes int i14, ColorStrategy colorStrategy) {
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.networkIcon = i10;
            this.buttonText = i11;
            this.descriptionText = i12;
            this.reasonText = i13;
            this.buttonBackground = i14;
            this.colorStrategy = colorStrategy;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getButtonBackground() {
            return this.buttonBackground;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getButtonText() {
            return this.buttonText;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: d, reason: from getter */
        public final int getDescriptionText() {
            return this.descriptionText;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getNetworkIcon() {
            return this.networkIcon;
        }

        /* JADX INFO: renamed from: f, reason: from getter */
        public final int getReasonText() {
            return this.reasonText;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$c */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$c;", "LN4/S;", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C6229c extends AbstractC1350S<C6229c> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$c$a */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22694e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22063a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22063a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        public C6229c() {
            super(C7991g.f28292Z3, a.f22694e, null, null, null, false, 60, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$d */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$d;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6230d extends AbstractC1350S<C6230d> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$d$a */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "<anonymous parameter 0>", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f22696e = new a();

            public a() {
                super(3);
            }

            /* JADX INFO: renamed from: a */
            public final void m22064a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "<anonymous parameter 0>");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22064a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$d$b */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6230d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f22697e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6230d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$d$c */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6230d, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final c f22698e = new c();

            public c() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6230d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        public C6230d() {
            super(C7991g.f28390n4, a.f22696e, null, b.f22697e, c.f22698e, false, 36, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$e;", "LN4/S;", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;", "LI2/W$f;", "info", "Landroid/graphics/drawable/Drawable;", "appIcon", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;", "cardConfiguration", "<init>", "(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;LI2/W$f;Landroid/graphics/drawable/Drawable;Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;)V", "g", "LI2/W$f;", "j", "()LI2/W$f;", "h", "Landroid/graphics/drawable/Drawable;", IntegerTokenConverter.CONVERTER_KEY, "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C6231e extends AbstractC1350S<C6231e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final QuickActionsViewModel.QuickActionCardInfo info;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final Drawable appIcon;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final C6227a cardConfiguration;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ QuickActionsFragment f22702j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "c", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22703e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Drawable f22704i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ C6227a f22705j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ QuickActionsFragment f22706k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11449a extends Lambda implements Function1<PopupPackager, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ QuickActionsFragment f22707e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22708i;

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: QuickActionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11450a extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ QuickActionsFragment f22709e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22710i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: QuickActionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11451a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ QuickActionsFragment f22711e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22712i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11451a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                            super(0);
                            this.f22711e = quickActionsFragment;
                            this.f22712i = quickActionCardInfo;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            QuickActionsFragment quickActionsFragment = this.f22711e;
                            int[] iArr = {C7990f.f28030q5};
                            int i10 = C7990f.f28041r5;
                            Bundle bundle = new Bundle();
                            bundle.putString("search query", this.f22712i.getPackageName());
                            Unit unit = Unit.f31232a;
                            quickActionsFragment.m14047s(iArr, i10, bundle);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11450a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                        super(1);
                        this.f22709e = quickActionsFragment;
                        this.f22710i = quickActionCardInfo;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22075a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11451a(this.f22709e, this.f22710i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m22075a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b */
                /* JADX INFO: compiled from: QuickActionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class b extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ QuickActionsFragment f22713e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22714i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$b$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: QuickActionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11452a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ QuickActionsFragment f22715e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22716i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11452a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                            super(0);
                            this.f22715e = quickActionsFragment;
                            this.f22716i = quickActionCardInfo;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            QuickActionsFragment quickActionsFragment = this.f22715e;
                            int i10 = C7990f.f27719O4;
                            Bundle bundle = new Bundle();
                            bundle.putInt("app_uid_key", this.f22716i.getActivity().getUid());
                            Unit unit = Unit.f31232a;
                            quickActionsFragment.m14045o(i10, bundle);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public b(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                        super(1);
                        this.f22713e = quickActionsFragment;
                        this.f22714i = quickActionCardInfo;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22076a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11452a(this.f22713e, this.f22714i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m22076a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c */
                /* JADX INFO: compiled from: QuickActionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class c extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ QuickActionsFragment f22717e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22718i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$c$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: QuickActionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11453a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ QuickActionsFragment f22719e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22720i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11453a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                            super(0);
                            this.f22719e = quickActionsFragment;
                            this.f22720i = quickActionCardInfo;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            QuickActionsFragment quickActionsFragment = this.f22719e;
                            int[] iArr = {C7990f.f27974l4};
                            int i10 = C7990f.f27985m4;
                            Bundle bundle = new Bundle();
                            QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo = this.f22720i;
                            QuickActionsFragment quickActionsFragment2 = this.f22719e;
                            bundle.putInt("uid", quickActionCardInfo.getActivity().getUid());
                            BundleExtensions.m39803i(bundle, quickActionsFragment2.mo9433c());
                            Unit unit = Unit.f31232a;
                            quickActionsFragment.m14047s(iArr, i10, bundle);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public c(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                        super(1);
                        this.f22717e = quickActionsFragment;
                        this.f22718i = quickActionCardInfo;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22077a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11453a(this.f22717e, this.f22718i));
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m22077a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$d */
                /* JADX INFO: compiled from: QuickActionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class d extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22721e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ QuickActionsFragment f22722i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$d$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: QuickActionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11454a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ QuickActionsFragment f22723e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22724i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11454a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                            super(0);
                            this.f22723e = quickActionsFragment;
                            this.f22724i = quickActionCardInfo;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f22723e.m22054W().m5298F(this.f22724i.getActivity().getUid(), !this.f22724i.getNotificationEnabled());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public d(QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo, QuickActionsFragment quickActionsFragment) {
                        super(1);
                        this.f22721e = quickActionCardInfo;
                        this.f22722i = quickActionsFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22078a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11454a(this.f22722i, this.f22721e));
                        item.m7704h(this.f22721e.getNotificationEnabled());
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m22078a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$e */
                /* JADX INFO: compiled from: QuickActionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class e extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22725e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ QuickActionsFragment f22726i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$e$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: QuickActionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11455a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ QuickActionsFragment f22727e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22728i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11455a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                            super(0);
                            this.f22727e = quickActionsFragment;
                            this.f22728i = quickActionCardInfo;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f22727e.m22054W().m5298F(this.f22728i.getActivity().getUid(), !this.f22728i.getNotificationEnabled());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public e(QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo, QuickActionsFragment quickActionsFragment) {
                        super(1);
                        this.f22725e = quickActionCardInfo;
                        this.f22726i = quickActionsFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22079a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11455a(this.f22726i, this.f22725e));
                        item.m7704h(!this.f22725e.getNotificationEnabled());
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m22079a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$f */
                /* JADX INFO: compiled from: QuickActionsFragment.kt */
                @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class f extends Lambda implements Function1<PopupItem, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22729e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ QuickActionsFragment f22730i;

                    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$a$a$f$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: QuickActionsFragment.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11456a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ QuickActionsFragment f22731e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22732i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11456a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                            super(0);
                            this.f22731e = quickActionsFragment;
                            this.f22732i = quickActionCardInfo;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f22731e.m22054W().m5299p(this.f22732i.getActivity().getUid(), this.f22732i.getPackageName());
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public f(QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo, QuickActionsFragment quickActionsFragment) {
                        super(1);
                        this.f22729e = quickActionCardInfo;
                        this.f22730i = quickActionsFragment;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m22080a(PopupItem item) {
                        Intrinsics3.m34267g(item, "$this$item");
                        item.m7702f(new C11456a(this.f22730i, this.f22729e));
                        item.m7704h((this.f22729e.getIsTemporaryAllowed() || this.f22729e.getFirewallState().getHasAccess()) ? false : true);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                        m22080a(popupItem);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11449a(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                    super(1);
                    this.f22707e = quickActionsFragment;
                    this.f22708i = quickActionCardInfo;
                }

                /* JADX INFO: renamed from: a */
                public final void m22074a(PopupPackager popup) {
                    Intrinsics3.m34267g(popup, "$this$popup");
                    popup.m7708c(C7990f.f27777T7, new C11450a(this.f22707e, this.f22708i));
                    popup.m7708c(C7990f.f27784U3, new b(this.f22707e, this.f22708i));
                    popup.m7708c(C7990f.f27960k1, new c(this.f22707e, this.f22708i));
                    popup.m7708c(C7990f.f27721O6, new d(this.f22708i, this.f22707e));
                    popup.m7708c(C7990f.f27680K9, new e(this.f22708i, this.f22707e));
                    popup.m7708c(C7990f.f27737Q0, new f(this.f22708i, this.f22707e));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
                    m22074a(popupPackager);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo, Drawable drawable, C6227a c6227a, QuickActionsFragment quickActionsFragment) {
                super(3);
                this.f22703e = quickActionCardInfo;
                this.f22704i = drawable;
                this.f22705j = c6227a;
                this.f22706k = quickActionsFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m22071d(QuickActionsFragment this$0, QuickActionsViewModel.QuickActionCardInfo info, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(info, "$info");
                this$0.m22054W().m5300q(info.getActivity().getUid(), info.getFirewallState());
            }

            /* JADX INFO: renamed from: e */
            public static final void m22072e(PopupInterface2 popup, View view) {
                Intrinsics3.m34267g(popup, "$popup");
                popup.show();
            }

            /* JADX INFO: renamed from: c */
            public final void m22073c(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = (TextView) aVar.m8778b(C7990f.f27836Z0);
                if (textView != null) {
                    textView.setText(_Collections.m28223u0(this.f22703e.m5318b(), ", ", null, null, 0, null, null, 62, null));
                }
                ImageView imageView = (ImageView) aVar.m8778b(C7990f.f27803W0);
                if (imageView != null) {
                    imageView.setImageDrawable(this.f22704i);
                }
                ImageView imageView2 = (ImageView) aVar.m8778b(C7990f.f27754R6);
                if (imageView2 != null) {
                    C6227a c6227a = this.f22705j;
                    imageView2.setImageResource(c6227a.getNetworkIcon());
                    ViewColorStrategyExtensions.m13526g(imageView2, c6227a.getColorStrategy());
                }
                TextView textView2 = (TextView) aVar.m8778b(C7990f.f27717O2);
                if (textView2 != null) {
                    textView2.setText(this.f22705j.getDescriptionText());
                }
                TextView textView3 = (TextView) aVar.m8778b(C7990f.f27766S7);
                if (textView3 != null) {
                    textView3.setText(this.f22705j.getReasonText());
                }
                TextView textView4 = (TextView) aVar.m8778b(C7990f.f28100w9);
                if (textView4 != null) {
                    textView4.setText(this.f22706k.m22053V(this.f22703e.getTimeStamp()));
                }
                Button button = (Button) aVar.m8778b(C7990f.f27584C1);
                if (button != null) {
                    C6227a c6227a2 = this.f22705j;
                    final QuickActionsFragment quickActionsFragment = this.f22706k;
                    final QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo = this.f22703e;
                    button.setBackground(ContextCompat.getDrawable(button.getContext(), c6227a2.getButtonBackground()));
                    ViewColorStrategyExtensions.m13523d(button, c6227a2.getColorStrategy());
                    button.setText(c6227a2.getButtonText());
                    button.setOnClickListener(new View.OnClickListener() { // from class: i2.G
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            QuickActionsFragment.C6231e.a.m22071d(quickActionsFragment, quickActionCardInfo, view2);
                        }
                    });
                }
                ImageView imageView3 = (ImageView) aVar.m8778b(C7990f.f27710N6);
                if (imageView3 != null) {
                    imageView3.setVisibility(!this.f22703e.getNotificationEnabled() ? 0 : 4);
                }
                ImageView imageView4 = (ImageView) view.findViewById(C7990f.f27679K8);
                Intrinsics3.m34264d(imageView4);
                final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(imageView4, C7992h.f28483h, new C11449a(this.f22706k, this.f22703e));
                imageView4.setOnClickListener(new View.OnClickListener() { // from class: i2.H
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        QuickActionsFragment.C6231e.a.m22072e(popupInterface2M7711a, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m22073c(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$b */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$e;", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C6231e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22733e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
                super(1);
                this.f22733e = quickActionCardInfo;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6231e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(Intrinsics3.m34262b(this.f22733e.getActivity(), it.getInfo().getActivity()));
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$e$c */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$e;", "Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/firewall/QuickActionsFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C6231e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ QuickActionsViewModel.QuickActionCardInfo f22734e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ C6227a f22735i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo, C6227a c6227a) {
                super(1);
                this.f22734e = quickActionCardInfo;
                this.f22735i = c6227a;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C6231e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f22734e.getFirewallState() == it.getInfo().getFirewallState() && this.f22735i.getNetworkIcon() == it.cardConfiguration.getNetworkIcon());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6231e(QuickActionsFragment quickActionsFragment, QuickActionsViewModel.QuickActionCardInfo info, Drawable drawable, C6227a cardConfiguration) {
            super(C7991g.f28286Y3, new a(info, drawable, cardConfiguration, quickActionsFragment), null, new b(info), new c(info, cardConfiguration), false, 36, null);
            Intrinsics3.m34267g(info, "info");
            Intrinsics3.m34267g(cardConfiguration, "cardConfiguration");
            this.f22702j = quickActionsFragment;
            this.info = info;
            this.appIcon = drawable;
            this.cardConfiguration = cardConfiguration;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final QuickActionsViewModel.QuickActionCardInfo getInfo() {
            return this.info;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$f */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6232f {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22736a;

        static {
            int[] iArr = new int[QuickActionsViewModel.c.values().length];
            try {
                iArr[QuickActionsViewModel.c.HasNoAccessToWiFiDueToGlobalRule.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasNoAccessToCellularDueToGlobalRule.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasAccessToWiFiDueToGlobalRule.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasAccessToCellularDueToGlobalRule.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasNoAccessToWiFiDueToCustomRule.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasNoAccessToCellularDueToCustomRule.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasAccessToWiFiDueToCustomRule.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasAccessToCellularDueToCustomRule.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasAccessToCellularDueToTemporarilyUnblock.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[QuickActionsViewModel.c.HasAccessToWiFiDueToTemporarilyUnblock.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            f22736a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$g */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/W$e;", "configuration", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6233g extends Lambda implements Function1<OptionalHolder<QuickActionsViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ImageView f22737e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ QuickActionsFragment f22738i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ RecyclerView f22739j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstructLEIT f22740k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ String f22741l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ AnimationView f22742m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ConstraintLayout f22743n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ CollapsingView f22744o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ TextView f22745p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ ConstructLEIT f22746q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6233g(ImageView imageView, QuickActionsFragment quickActionsFragment, RecyclerView recyclerView, ConstructLEIT constructLEIT, String str, AnimationView animationView, ConstraintLayout constraintLayout, CollapsingView collapsingView, TextView textView, ConstructLEIT constructLEIT2) {
            super(1);
            this.f22737e = imageView;
            this.f22738i = quickActionsFragment;
            this.f22739j = recyclerView;
            this.f22740k = constructLEIT;
            this.f22741l = str;
            this.f22742m = animationView;
            this.f22743n = constraintLayout;
            this.f22744o = collapsingView;
            this.f22745p = textView;
            this.f22746q = constructLEIT2;
        }

        /* JADX INFO: renamed from: a */
        public final void m22083a(OptionalHolder<QuickActionsViewModel.Configuration> configuration) {
            Intrinsics3.m34267g(configuration, "configuration");
            QuickActionsViewModel.Configuration configurationM1363a = configuration.m1363a();
            int newActionCardsCount = configurationM1363a != null ? configurationM1363a.getNewActionCardsCount() : 0;
            ImageView icon = this.f22737e;
            Intrinsics3.m34266f(icon, "$icon");
            QuickActionsViewModel.Configuration configurationM1363a2 = configuration.m1363a();
            ViewColorStrategyExtensions.m13526g(icon, configurationM1363a2 != null ? configurationM1363a2.getHeaderColorStrategy() : null);
            RecyclerAssistant recyclerAssistant = this.f22738i.recyclerAssistant;
            if (recyclerAssistant != null) {
                QuickActionsFragment quickActionsFragment = this.f22738i;
                TextView textView = this.f22745p;
                recyclerAssistant.m8658a();
                Intrinsics3.m34264d(textView);
                quickActionsFragment.m22055X(textView, newActionCardsCount);
                return;
            }
            this.f22738i.m22049e0(configuration);
            QuickActionsFragment quickActionsFragment2 = this.f22738i;
            RecyclerView recyclerView = this.f22739j;
            Intrinsics3.m34266f(recyclerView, "$recyclerView");
            ConstructLEIT search = this.f22740k;
            Intrinsics3.m34266f(search, "$search");
            quickActionsFragment2.recyclerAssistant = quickActionsFragment2.m22048d0(recyclerView, search, configuration);
            String str = this.f22741l;
            if (str != null) {
                this.f22740k.setText(str);
            }
            Animation animation = Animation.f32811a;
            AnimationView preloader = this.f22742m;
            Intrinsics3.m34266f(preloader, "$preloader");
            Animation.m29564q(animation, preloader, new View[]{this.f22743n, this.f22739j, this.f22744o}, null, 4, null);
            QuickActionsFragment quickActionsFragment3 = this.f22738i;
            TextView counter = this.f22745p;
            Intrinsics3.m34266f(counter, "$counter");
            quickActionsFragment3.m22055X(counter, newActionCardsCount);
            CollapsingViewOrchestrator collapsingViewOrchestrator = CollapsingViewOrchestrator.f25516a;
            CollapsingView collapsingView = this.f22744o;
            ConstructLEIT constructLEIT = this.f22740k;
            ConstructLEIT constructLEIT2 = this.f22746q;
            CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
            collapsingViewOrchestrator.m24242a(collapsingView, constructLEIT, constructLEIT2, MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27797V5), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f28099w8)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f27961k2), Integer.valueOf(C7990f.f27972l2)))));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<QuickActionsViewModel.Configuration> optionalHolder) {
            m22083a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$h */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6234h implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22747a;

        public C6234h(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22747a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22747a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22747a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/e;", "Le7/E;", "a", "(LL4/e;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6235i extends Lambda implements Function1<PopupPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22749i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$a */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ QuickActionsFragment f22750e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11457a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ QuickActionsFragment f22751e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11457a(QuickActionsFragment quickActionsFragment) {
                    super(0);
                    this.f22751e = quickActionsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f22751e.m22054W().m5303t(QuickActionsViewModel.b.Blocked);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(QuickActionsFragment quickActionsFragment) {
                super(1);
                this.f22750e = quickActionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22085a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new C11457a(this.f22750e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m22085a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$b */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ QuickActionsFragment f22752e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$b$a */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ QuickActionsFragment f22753e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(QuickActionsFragment quickActionsFragment) {
                    super(0);
                    this.f22753e = quickActionsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f22753e.m22054W().m5303t(QuickActionsViewModel.b.Allowed);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(QuickActionsFragment quickActionsFragment) {
                super(1);
                this.f22752e = quickActionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22086a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f22752e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m22086a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$c */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ QuickActionsFragment f22754e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$c$a */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ QuickActionsFragment f22755e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(QuickActionsFragment quickActionsFragment) {
                    super(0);
                    this.f22755e = quickActionsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f22755e.m22054W().m5303t(QuickActionsViewModel.b.All);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(QuickActionsFragment quickActionsFragment) {
                super(1);
                this.f22754e = quickActionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22087a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                item.m7702f(new a(this.f22754e));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m22087a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$d */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LL4/c;", "Le7/E;", "a", "(LL4/c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<PopupItem, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f22756e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ QuickActionsFragment f22757i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$i$d$a */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ QuickActionsFragment f22758e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(QuickActionsFragment quickActionsFragment) {
                    super(0);
                    this.f22758e = quickActionsFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f22758e.m22054W().m5301r();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(View view, QuickActionsFragment quickActionsFragment) {
                super(1);
                this.f22756e = view;
                this.f22757i = quickActionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22088a(PopupItem item) {
                Intrinsics3.m34267g(item, "$this$item");
                Context context = this.f22756e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                item.m7703g(Integer.valueOf(ColorExtensions.m40365a(context, C7986b.f27273G)));
                item.m7702f(new a(this.f22757i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PopupItem popupItem) {
                m22088a(popupItem);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6235i(View view) {
            super(1);
            this.f22749i = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m22084a(PopupPackager popup) {
            Intrinsics3.m34267g(popup, "$this$popup");
            popup.m7708c(C7990f.f27652I3, new a(QuickActionsFragment.this));
            popup.m7708c(C7990f.f27641H3, new b(QuickActionsFragment.this));
            popup.m7708c(C7990f.f27630G3, new c(QuickActionsFragment.this));
            popup.m7708c(C7990f.f27873c2, new d(this.f22749i, QuickActionsFragment.this));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(PopupPackager popupPackager) {
            m22084a(popupPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6236j extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructLEIT f22759e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ OptionalHolder<QuickActionsViewModel.Configuration> f22760i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ QuickActionsFragment f22761j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$a */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<QuickActionsViewModel.Configuration> f22762e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ QuickActionsFragment f22763i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<QuickActionsViewModel.Configuration> optionalHolder, QuickActionsFragment quickActionsFragment) {
                super(1);
                this.f22762e = optionalHolder;
                this.f22763i = quickActionsFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                QuickActionsViewModel.Configuration configurationM1363a = this.f22762e.m1363a();
                if (configurationM1363a == null) {
                    return;
                }
                TransitiveWarningHandler transitiveWarningHandler = this.f22763i.transitiveWarningHandler;
                if (transitiveWarningHandler != null) {
                    transitiveWarningHandler.m105c();
                }
                List<QuickActionsViewModel.QuickActionCardInfo> listM5310a = configurationM1363a.m5310a();
                QuickActionsFragment quickActionsFragment = this.f22763i;
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5310a, 10));
                for (QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo : listM5310a) {
                    arrayList.add(new C6231e(quickActionsFragment, quickActionCardInfo, ViewColorStrategyExtensions.m13522c(quickActionsFragment.m22042U(), quickActionCardInfo.getPackageName(), quickActionCardInfo.getColorStrategy()), quickActionsFragment.m22056h0(quickActionCardInfo)));
                }
                entities.addAll(arrayList);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$b */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f22764e = new b();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$b$a */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "it", "", "a", "(LN4/S;I)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, Integer, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f22765e = new a();

                public a() {
                    super(2);
                }

                /* JADX INFO: renamed from: a */
                public final Boolean m22091a(AbstractC1350S<?> hideIf, int i10) {
                    Intrinsics3.m34267g(hideIf, "$this$hideIf");
                    return Boolean.TRUE;
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Boolean mo40893invoke(AbstractC1350S<?> abstractC1350S, Integer num) {
                    return m22091a(abstractC1350S, num.intValue());
                }
            }

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22090a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8578e(a.f22765e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m22090a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$c */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<PlaceholderHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f22766e = new c();

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$c$a */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"", "LN4/S;", "list", "", "a", "(Ljava/util/List;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function1<List<? extends AbstractC1350S<?>>, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f22767e = new a();

                public a() {
                    super(1);
                }

                @Override // p568kotlin.jvm.functions.Function1
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean invoke(List<? extends AbstractC1350S<?>> list) {
                    Intrinsics3.m34267g(list, "list");
                    return Boolean.valueOf(list.isEmpty());
                }
            }

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m22092a(PlaceholderHandler placeholder) {
                Intrinsics3.m34267g(placeholder, "$this$placeholder");
                placeholder.m8589c(a.f22767e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                m22092a(placeholderHandler);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d */
        /* JADX INFO: compiled from: QuickActionsFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/U;", "Le7/E;", "a", "(LN4/U;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<SearchHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ QuickActionsFragment f22768e;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d$a */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LN4/S;", "", "query", "", "a", "(LN4/S;Ljava/lang/String;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements Function2<AbstractC1350S<?>, String, Boolean> {

                /* JADX INFO: renamed from: e */
                public static final a f22769e = new a();

                public a() {
                    super(2);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Boolean mo40893invoke(AbstractC1350S<?> filterWithNormalizedQuery, String query) {
                    Intrinsics3.m34267g(filterWithNormalizedQuery, "$this$filterWithNormalizedQuery");
                    Intrinsics3.m34267g(query, "query");
                    boolean z9 = false;
                    if (filterWithNormalizedQuery instanceof C6231e) {
                        QuickActionsViewModel.QuickActionCardInfo info = ((C6231e) filterWithNormalizedQuery).getInfo();
                        List<String> listM5318b = info.m5318b();
                        if (!(listM5318b instanceof Collection) || !listM5318b.isEmpty()) {
                            Iterator<T> it = listM5318b.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    if (Strings2.m9014N((String) it.next(), query, true)) {
                                    }
                                } else if (Strings2.m9014N(info.getPackageName(), query, true)) {
                                }
                                z9 = true;
                            }
                        } else if (Strings2.m9014N(info.getPackageName(), query, true)) {
                            z9 = true;
                        }
                    }
                    return Boolean.valueOf(z9);
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$j$d$b */
            /* JADX INFO: compiled from: QuickActionsFragment.kt */
            @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/L;", "Le7/E;", "a", "(LN4/L;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements Function1<PlaceholderHandler, Unit> {

                /* JADX INFO: renamed from: e */
                public static final b f22770e = new b();

                public b() {
                    super(1);
                }

                /* JADX INFO: renamed from: a */
                public final void m22096a(PlaceholderHandler placeholder) {
                    Intrinsics3.m34267g(placeholder, "$this$placeholder");
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(PlaceholderHandler placeholderHandler) {
                    m22096a(placeholderHandler);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(QuickActionsFragment quickActionsFragment) {
                super(1);
                this.f22768e = quickActionsFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m22094a(SearchHandlers search) {
                Intrinsics3.m34267g(search, "$this$search");
                SearchQueryNormalization.m37725a(search, a.f22769e);
                search.m8672h(this.f22768e.new C6230d(), b.f22770e);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(SearchHandlers searchHandlers) {
                m22094a(searchHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6236j(ConstructLEIT constructLEIT, OptionalHolder<QuickActionsViewModel.Configuration> optionalHolder, QuickActionsFragment quickActionsFragment) {
            super(1);
            this.f22759e = constructLEIT;
            this.f22760i = optionalHolder;
            this.f22761j = quickActionsFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m22089a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f22760i, this.f22761j));
            linearRecycler.m8718q(b.f22764e);
            linearRecycler.m8725x(new C6229c(), c.f22766e);
            linearRecycler.m8727z(this.f22759e, new d(this.f22761j));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m22089a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$k */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6237k extends FunctionReferenceImpl implements InterfaceC10177a<QuickActionsViewModel.Configuration> {
        public C6237k(Object obj) {
            super(0, obj, OptionalHolder.class, "get", "get()Ljava/lang/Object;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final QuickActionsViewModel.Configuration invoke() {
            return (QuickActionsViewModel.Configuration) ((OptionalHolder) this.receiver).m1363a();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$l */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6238l extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ KFunction<QuickActionsViewModel.Configuration> f22772i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6238l(KFunction<QuickActionsViewModel.Configuration> kFunction) {
            super(1);
            this.f22772i = kFunction;
        }

        /* JADX INFO: renamed from: a */
        public final void m22098a(View it) {
            Intrinsics3.m34267g(it, "it");
            TransitiveWarningHandler transitiveWarningHandler = QuickActionsFragment.this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m104b();
            }
            QuickActionsViewModel.Configuration configuration = (QuickActionsViewModel.Configuration) ((InterfaceC10177a) this.f22772i).invoke();
            if (configuration != null) {
                QuickActionsFragment quickActionsFragment = QuickActionsFragment.this;
                if (!configuration.getUsageAccessGiven()) {
                    quickActionsFragment.m22050f0(configuration.getPrivacyUrl(), it);
                } else {
                    if (configuration.getFirewallProtectionEnabled()) {
                        return;
                    }
                    quickActionsFragment.m22054W().m5297E();
                }
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m22098a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$m */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6239m extends Lambda implements Function1<View, Unit> {
        public C6239m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m22099a(View it) {
            Intrinsics3.m34267g(it, "it");
            QuickActionsFragment.this.m14045o(C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), QuickActionsFragment.this.mo9433c()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m22099a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$n */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6240n extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<QuickActionsViewModel.Configuration> f22774e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6240n(KFunction<QuickActionsViewModel.Configuration> kFunction) {
            super(0);
            this.f22774e = kFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            QuickActionsViewModel.Configuration configuration = (QuickActionsViewModel.Configuration) ((InterfaceC10177a) this.f22774e).invoke();
            boolean z9 = true;
            if (configuration != null && configuration.getUsageAccessGiven() && configuration.getFirewallProtectionEnabled()) {
                z9 = false;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$o */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6241o extends Lambda implements InterfaceC10177a<Unit> {
        public C6241o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsFragment.this.m22054W().m5296D();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$p */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6242p extends Lambda implements InterfaceC10177a<Unit> {
        public C6242p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsFragment.this.m14045o(C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), QuickActionsFragment.this.mo9433c()));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$q */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6243q extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<QuickActionsViewModel.Configuration> f22777e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6243q(KFunction<QuickActionsViewModel.Configuration> kFunction) {
            super(0);
            this.f22777e = kFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            QuickActionsViewModel.Configuration configuration = (QuickActionsViewModel.Configuration) ((InterfaceC10177a) this.f22777e).invoke();
            boolean z9 = false;
            if (configuration != null && !configuration.getCustomFirewallRulesEnabled()) {
                z9 = true;
            }
            return Boolean.valueOf(z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$r */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6244r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22779i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6244r(View view) {
            super(0);
            this.f22779i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsFragment.this.m22051g0(this.f22779i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$s */
    /* JADX INFO: compiled from: QuickActionsFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6245s extends Lambda implements InterfaceC10177a<Unit> {
        public C6245s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            QuickActionsFragment.this.m22054W().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, QuickActionsFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$t */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6246t extends Lambda implements InterfaceC10177a<MemCache<String, Icon>> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22781e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6246t(String str) {
            super(0);
            this.f22781e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x5.n<java.lang.String, E5.b>] */
        @Override // p488t7.InterfaceC10177a
        public final MemCache<String, Icon> invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(MemCache.class), this.f22781e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$u */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6247u extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22782e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6247u(String str) {
            super(0);
            this.f22782e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22782e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6248v extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22783e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6248v(Fragment fragment) {
            super(0);
            this.f22783e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22783e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6249w extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22784e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6249w(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22784e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22784e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6250x extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22785e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6250x(Lazy5 lazy5) {
            super(0);
            this.f22785e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22785e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.QuickActionsFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6251y extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22786e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22787i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6251y(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22786e = interfaceC10177a;
            this.f22787i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22786e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22787i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public QuickActionsFragment() {
        C6247u c6247u = new C6247u(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6249w(new C6248v(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(QuickActionsViewModel.class), new C6250x(lazy5M27661a), new C6251y(null, lazy5M27661a), c6247u);
        DI di = DI.f41138a;
        this.iconCache = LazyJVM.m27662b(new C6246t(null));
        this.softInputModeAssistant = new SoftInputModeAssistant(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: U */
    public final MemCache<String, Icon> m22042U() {
        return (MemCache) this.iconCache.getValue();
    }

    /* JADX INFO: renamed from: Y */
    public static final void m22043Y(TextView counter, QuickActionsFragment this$0, View view) {
        Intrinsics3.m34267g(counter, "$counter");
        Intrinsics3.m34267g(this$0, "this$0");
        counter.setVisibility(8);
        counter.setOnClickListener(new View.OnClickListener() { // from class: i2.F
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                QuickActionsFragment.m22044Z(view2);
            }
        });
        this$0.m22054W().m5294B();
    }

    /* JADX INFO: renamed from: b0 */
    private final void m22046b0(View option) {
        final PopupInterface2 popupInterface2M7711a = PopupPackager2.m7711a(option, C7992h.f28482g, new C6235i(option));
        option.setOnClickListener(new View.OnClickListener() { // from class: i2.E
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuickActionsFragment.m22047c0(popupInterface2M7711a, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c0 */
    public static final void m22047c0(PopupInterface2 popup, View view) {
        Intrinsics3.m34267g(popup, "$popup");
        popup.show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: d0 */
    public final RecyclerAssistant m22048d0(RecyclerView recyclerView, ConstructLEIT searchView, OptionalHolder<QuickActionsViewModel.Configuration> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C6236j(searchView, configurationHolder, this), 2, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: e0 */
    public final void m22049e0(OptionalHolder<QuickActionsViewModel.Configuration> configurationHolder) {
        Context context;
        View view;
        if (this.transitiveWarningHandler == null && (context = getContext()) != null) {
            C6237k c6237k = new C6237k(configurationHolder);
            TransitiveWarningBundle transitiveWarningBundle = new TransitiveWarningBundle(context.getText(C7996l.f28767Fa), context.getText(C7996l.f28724Ea), (Function1) new C6238l(c6237k), (Function1) new C6239m(), (InterfaceC10177a) new C6240n(c6237k), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, false, 0, 992, (DefaultConstructorMarker) null);
            int i10 = C7996l.f28810Ga;
            TransitiveWarningHandler transitiveWarningHandler = null;
            List listM28627p = Collections4.m28627p(transitiveWarningBundle, new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), context.getText(C7996l.f28724Ea), (InterfaceC10177a) new C6241o(), (InterfaceC10177a) new C6242p(), (InterfaceC10177a) new C6243q(c6237k), (InterfaceC10177a) null, (InterfaceC10177a) null, C7989e.f27454e3, false, 0, 864, (DefaultConstructorMarker) null));
            Fragment parentFragment = getParentFragment();
            if (parentFragment != null && (view = parentFragment.getView()) != null) {
                transitiveWarningHandler = new TransitiveWarningHandler(view, listM28627p);
            }
            this.transitiveWarningHandler = transitiveWarningHandler;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: f0 */
    public final void m22050f0(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C6244r(sourceView), new C6245s(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g0 */
    public final void m22051g0(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, 0, 0, 0, null, 60, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: T, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.QuickActionsFirewallScreen;
    }

    /* JADX INFO: renamed from: V */
    public final String m22053V(long time) {
        long jCurrentTimeMillis = (System.currentTimeMillis() - time) / ((long) 1000);
        long j10 = 60;
        if (jCurrentTimeMillis < j10) {
            return FragmentExtensions.m23996e(this, C7996l.f28638Ca, new Object[0], null, 4, null);
        }
        long j11 = dateCalculations.SECONDS_PER_HOUR;
        if (jCurrentTimeMillis < j11) {
            return FragmentExtensions.m23996e(this, C7996l.f28681Da, new Object[]{Long.valueOf(jCurrentTimeMillis / j10)}, null, 4, null);
        }
        if (jCurrentTimeMillis < dateCalculations.SECONDS_PER_DAY) {
            return FragmentExtensions.m23996e(this, C7996l.f28595Ba, new Object[]{Long.valueOf(jCurrentTimeMillis / j11)}, null, 4, null);
        }
        return jCurrentTimeMillis < ((long) 172800) ? FragmentExtensions.m23996e(this, C7996l.f28894Ia, new Object[0], null, 4, null) : FragmentExtensions.m23996e(this, C7996l.f30337qa, new Object[0], null, 4, null);
    }

    /* JADX INFO: renamed from: W */
    public final QuickActionsViewModel m22054W() {
        return (QuickActionsViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: X */
    public final void m22055X(final TextView counter, int count) {
        if (count <= 0) {
            counter.setVisibility(8);
            counter.setOnClickListener(new View.OnClickListener() { // from class: i2.D
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    QuickActionsFragment.m22045a0(view);
                }
            });
            return;
        }
        counter.setVisibility(0);
        Context context = counter.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        counter.setText(StringExtensions4.m40389c(context, C7994j.f28510d, count, 0, Integer.valueOf(count)));
        counter.setOnClickListener(new View.OnClickListener() { // from class: i2.C
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                QuickActionsFragment.m22043Y(counter, this, view);
            }
        });
    }

    /* JADX INFO: renamed from: h0 */
    public final C6227a m22056h0(QuickActionsViewModel.QuickActionCardInfo quickActionCardInfo) {
        switch (C6232f.f22736a[quickActionCardInfo.getFirewallState().ordinal()]) {
            case 1:
                return new C6227a(C7989e.f27499n3, C7996l.f28852Ha, C7996l.f30681ya, C7996l.f30595wa, C7989e.f27336E3, quickActionCardInfo.getColorStrategy());
            case 2:
                return new C6227a(C7989e.f27333E0, C7996l.f28852Ha, C7996l.f30638xa, C7996l.f30595wa, C7989e.f27336E3, quickActionCardInfo.getColorStrategy());
            case 3:
                return new C6227a(C7989e.f27509p3, C7996l.f30509ua, C7996l.f28552Aa, C7996l.f30423sa, C7989e.f27331D3, quickActionCardInfo.getColorStrategy());
            case 4:
                return new C6227a(C7989e.f27343G0, C7996l.f30509ua, C7996l.f30724za, C7996l.f30423sa, C7989e.f27331D3, quickActionCardInfo.getColorStrategy());
            case 5:
                return new C6227a(C7989e.f27499n3, C7996l.f28852Ha, C7996l.f30681ya, C7996l.f30552va, C7989e.f27336E3, quickActionCardInfo.getColorStrategy());
            case 6:
                return new C6227a(C7989e.f27333E0, C7996l.f28852Ha, C7996l.f30638xa, C7996l.f30552va, C7989e.f27336E3, quickActionCardInfo.getColorStrategy());
            case 7:
                return new C6227a(C7989e.f27509p3, C7996l.f30509ua, C7996l.f28552Aa, C7996l.f30380ra, C7989e.f27331D3, quickActionCardInfo.getColorStrategy());
            case 8:
                return new C6227a(C7989e.f27343G0, C7996l.f30509ua, C7996l.f30724za, C7996l.f30380ra, C7989e.f27331D3, quickActionCardInfo.getColorStrategy());
            case 9:
                return new C6227a(C7989e.f27343G0, C7996l.f30509ua, C7996l.f30724za, C7996l.f30466ta, C7989e.f27331D3, quickActionCardInfo.getColorStrategy());
            case 10:
                return new C6227a(C7989e.f27509p3, C7996l.f30509ua, C7996l.f28552Aa, C7996l.f30466ta, C7989e.f27331D3, quickActionCardInfo.getColorStrategy());
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28247S0, container, false);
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
    public void onResume() {
        super.onResume();
        m22054W().m5308z();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        String str;
        String string;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        SoftInputModeAssistant softInputModeAssistant = this.softInputModeAssistant;
        View viewFindViewById = view.findViewById(C7990f.f27788U7);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        softInputModeAssistant.m29073A((RecyclerView) viewFindViewById);
        RecyclerView recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f28132z8);
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28076u7);
        TextView textView = (TextView) view.findViewById(C7990f.f27798V6);
        ConstraintLayout constraintLayout = (ConstraintLayout) view.findViewById(C7990f.f28099w8);
        ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f27961k2);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27797V5);
        Bundle arguments = getArguments();
        if (arguments == null || (string = arguments.getString("search query")) == null) {
            str = null;
        } else {
            Bundle arguments2 = getArguments();
            if (arguments2 != null) {
                arguments2.remove("search query");
            }
            str = string;
        }
        View viewFindViewById2 = view.findViewById(C7990f.f27944i7);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        m22046b0(viewFindViewById2);
        RealTimeLiveData<OptionalHolder<QuickActionsViewModel.Configuration>> realTimeLiveDataM5305v = m22054W().m5305v();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5305v.observe(viewLifecycleOwner, new C6234h(new C6233g(imageView, this, recyclerView, constructLEIT, str, animationView, constraintLayout, collapsingView, textView, constructLEIT2)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m22054W(), null, 1, null);
    }

    /* JADX INFO: renamed from: Z */
    public static final void m22044Z(View view) {
    }

    /* JADX INFO: renamed from: a0 */
    public static final void m22045a0(View view) {
    }
}
