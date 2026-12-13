package com.adguard.android.p298ui.fragment.protection;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.Editable;
import android.text.Spanned;
import android.text.TextWatcher;
import android.text.method.LinkMovementMethod;
import android.text.method.MovementMethod;
import android.util.Patterns;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.IdRes;
import androidx.annotation.StringRes;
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
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.extension.CharSequenceExtensions;
import com.adguard.android.management.filtering.StealthModeLevel;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.protection.TrackingProtectionFragment;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.ConstructEditText;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructLEIT;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructRTI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Pattern;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p025C4.DefaultDialogPackager;
import p025C4.DefaultDialogPackager2;
import p026C5.OptionalHolder;
import p032D1.Links;
import p035D4.ViewConfiguration;
import p035D4.ViewConfiguration3;
import p066G5.C0661e;
import p066G5.NetworkerCommonPart;
import p139N8.StringNumberConversions;
import p139N8.StringsJVM;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ColorStrategy;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p266a5.Snack;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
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
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p438p1.FilterWithMeta;
import p442p5.EndImage;
import p488t7.InterfaceC10177a;
import p488t7.InterfaceC10191o;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p528x3.CollectionExtensions;
import p538y3.ColorExtensions;
import p539y4.Dialog;
import p539y4.DialogInterface;
import p544z.EventRefererPage;
import p554I2.TrackingProtectionViewModel;
import p557N4.AbstractC1350S;
import p557N4.C1379q;
import p557N4.C1384v;
import p557N4.C1386x;
import p557N4.C1387y;
import p557N4.CustomSettingsHandler;
import p557N4.DividerHandlers;
import p557N4.LinearRecyclerPackager;
import p557N4.LinearRecyclerPackager2;
import p557N4.RVFastScroller;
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

/* JADX INFO: compiled from: TrackingProtectionFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 V2\u00020\u0001:\bWXYZ[\\]^B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ%\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\u000b2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J%\u0010\u0015\u001a\u00020\b2\u0006\u0010\u0014\u001a\u00020\u00132\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u001b\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001d\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001d\u0010\u001cJ\u001f\u0010\u001f\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001f\u0010 J\u001f\u0010!\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b!\u0010 J\u001f\u0010\"\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u001e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\"\u0010 J%\u0010&\u001a\u00020\b*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0#2\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010'J%\u0010(\u001a\u00020\b*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030$0#2\u0006\u0010%\u001a\u00020\u000eH\u0002¢\u0006\u0004\b(\u0010'J\u001b\u0010*\u001a\u00020\u001e*\u00020)2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b*\u0010+J\u001d\u0010-\u001a\u0004\u0018\u00010,*\u00020)2\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b-\u0010.J-\u00105\u001a\u0004\u0018\u00010\u00192\u0006\u00100\u001a\u00020/2\b\u00102\u001a\u0004\u0018\u0001012\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b5\u00106J!\u00108\u001a\u00020\b2\u0006\u00107\u001a\u00020\u00192\b\u00104\u001a\u0004\u0018\u000103H\u0016¢\u0006\u0004\b8\u00109J\u000f\u0010;\u001a\u00020:H\u0016¢\u0006\u0004\b;\u0010<J\u000f\u0010=\u001a\u00020\bH\u0016¢\u0006\u0004\b=\u0010\u0003J\u000f\u0010>\u001a\u00020\bH\u0016¢\u0006\u0004\b>\u0010\u0003J\u000f\u0010?\u001a\u00020\u0006H\u0016¢\u0006\u0004\b?\u0010@J\u000f\u0010A\u001a\u00020\bH\u0016¢\u0006\u0004\bA\u0010\u0003R\u001b\u0010G\u001a\u00020B8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u001b\u0010L\u001a\u00020H8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bI\u0010D\u001a\u0004\bJ\u0010KR\u0018\u0010O\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bM\u0010NR\u0018\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bP\u0010QR\u0018\u0010U\u001a\u0004\u0018\u00010R8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bS\u0010T¨\u0006_"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "LP1/j;", "<init>", "()V", "Landroid/widget/ImageView;", "trackingProtectionIcon", "", "enabled", "Le7/E;", "g0", "(Landroid/widget/ImageView;Z)V", "Landroidx/recyclerview/widget/RecyclerView;", "recyclerView", "LC5/b;", "LI2/b0$a;", "configurationHolder", "LN4/Q;", "h0", "(Landroidx/recyclerview/widget/RecyclerView;LC5/b;)LN4/Q;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "i0", "(Landroid/content/Context;LC5/b;)V", "", "currentValue", "Landroid/view/View;", "sourceView", "n0", "(ILandroid/view/View;)V", "j0", "", "k0", "(Ljava/lang/String;Landroid/view/View;)V", "l0", "m0", "", "LN4/S;", "configuration", "Y", "(Ljava/util/List;LI2/b0$a;)V", "X", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "c0", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/String;", "", "b0", "(Lcom/adguard/android/management/filtering/StealthModeLevel;Landroid/content/Context;)Ljava/lang/CharSequence;", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "Z", "()Lz/e;", "onResume", "onPause", "v", "()Z", "onDestroyView", "LD1/h;", "m", "Le7/g;", "a0", "()LD1/h;", "links", "LI2/b0;", "n", "d0", "()LI2/b0;", "vm", "o", "LN4/Q;", "assistant", "p", "Landroidx/recyclerview/widget/RecyclerView;", "LA2/b;", "q", "LA2/b;", "transitiveWarningHandler", "r", "a", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "f", "g", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class TrackingProtectionFragment extends BackButtonTelemetryTrackingFragment {

    /* JADX INFO: renamed from: s */
    public static final Pattern f20711s = Pattern.compile("^(?:(?i:http|https|rtsp|ftp)://)?" + Patterns.DOMAIN_NAME.pattern() + "$");

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 links;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public RecyclerAssistant assistant;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public RecyclerView recyclerView;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$A */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5766A extends Lambda implements Function1<Boolean, Unit> {
        public C5766A() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20687a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5507y(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20687a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$B */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5767B extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionViewModel.a f20719i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5767B(TrackingProtectionViewModel.a aVar) {
            super(1);
            this.f20719i = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20688a(View it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionFragment.this.m20686n0(this.f20719i.getThirdPartyCookieValue(), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20688a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$C */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5768C extends Lambda implements Function1<Boolean, Unit> {
        public C5768C() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20689a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5506x(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20689a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$D */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5769D extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionViewModel.a f20722i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5769D(TrackingProtectionViewModel.a aVar) {
            super(1);
            this.f20722i = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20690a(View it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionFragment.this.m20682j0(this.f20722i.getFirstPartyCookieValue(), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20690a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LC5/b;", "LI2/b0$a;", "configuration", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5770E extends Lambda implements Function1<OptionalHolder<TrackingProtectionViewModel.a>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20724i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstructITS f20725j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ImageView f20726k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ AnimationView f20727l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ CollapsingView f20728m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ Parcelable f20729n;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TrackingProtectionFragment f20730e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ImageView f20731i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TrackingProtectionFragment trackingProtectionFragment, ImageView imageView) {
                super(1);
                this.f20730e = trackingProtectionFragment;
                this.f20731i = imageView;
            }

            /* JADX INFO: renamed from: a */
            public final void m20692a(boolean z9) {
                this.f20730e.m20679d0().m5483A(z9);
                ImageView imageView = this.f20731i;
                if (imageView != null) {
                    this.f20730e.m20680g0(imageView, z9);
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20692a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructITS f20732e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionFragment f20733i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ConstructITS constructITS, TrackingProtectionFragment trackingProtectionFragment) {
                super(1);
                this.f20732e = constructITS;
                this.f20733i = trackingProtectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20693a(boolean z9) {
                this.f20732e.setCheckedQuietly(false);
                Navigation2.m29032x(Navigation2.f32346a, this.f20732e.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f20733i.mo9433c()), null, null, 0, 56, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20693a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AnimationView f20734e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ Parcelable f20735i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ TrackingProtectionFragment f20736j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ CollapsingView f20737k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(AnimationView animationView, Parcelable parcelable, TrackingProtectionFragment trackingProtectionFragment, CollapsingView collapsingView) {
                super(0);
                this.f20734e = animationView;
                this.f20735i = parcelable;
                this.f20736j = trackingProtectionFragment;
                this.f20737k = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                NavBackStackEntry currentBackStackEntry;
                SavedStateHandle savedStateHandle;
                RecyclerView.LayoutManager layoutManager;
                this.f20734e.m24171e();
                if (this.f20735i != null) {
                    RecyclerView recyclerView = this.f20736j.recyclerView;
                    if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                        layoutManager.onRestoreInstanceState(this.f20735i);
                    }
                    NavController navControllerM23994c = FragmentExtensions.m23994c(this.f20736j);
                    if (navControllerM23994c == null || (currentBackStackEntry = navControllerM23994c.getCurrentBackStackEntry()) == null || (savedStateHandle = currentBackStackEntry.getSavedStateHandle()) == null || !Intrinsics3.m34262b(savedStateHandle.get("is_collapsing_view_collapsed"), Boolean.TRUE)) {
                        return;
                    }
                    this.f20737k.setExpanded(false, false);
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$E$d */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ CollapsingView f20738e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(CollapsingView collapsingView) {
                super(0);
                this.f20738e = collapsingView;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f20738e.setExpanded(false);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5770E(View view, ConstructITS constructITS, ImageView imageView, AnimationView animationView, CollapsingView collapsingView, Parcelable parcelable) {
            super(1);
            this.f20724i = view;
            this.f20725j = constructITS;
            this.f20726k = imageView;
            this.f20727l = animationView;
            this.f20728m = collapsingView;
            this.f20729n = parcelable;
        }

        /* JADX INFO: renamed from: a */
        public final void m20691a(OptionalHolder<TrackingProtectionViewModel.a> configuration) {
            Intrinsics3.m34267g(configuration, "configuration");
            TrackingProtectionFragment trackingProtectionFragment = TrackingProtectionFragment.this;
            Context context = this.f20724i.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            trackingProtectionFragment.m20681i0(context, configuration);
            TrackingProtectionViewModel.a aVarM1363a = configuration.m1363a();
            if (aVarM1363a != null) {
                TrackingProtectionFragment trackingProtectionFragment2 = TrackingProtectionFragment.this;
                ConstructITS constructITS = this.f20725j;
                ImageView imageView = this.f20726k;
                if (aVarM1363a.getFullFunctionalityAvailable()) {
                    TransitiveWarningHandler transitiveWarningHandler = trackingProtectionFragment2.transitiveWarningHandler;
                    if (transitiveWarningHandler != null) {
                        transitiveWarningHandler.m104b();
                    }
                    if (constructITS != null) {
                        constructITS.m24350w(aVarM1363a.getTrackingProtectionEnabled(), new a(trackingProtectionFragment2, imageView));
                    }
                    if (imageView != null) {
                        trackingProtectionFragment2.m20680g0(imageView, aVarM1363a.getTrackingProtectionEnabled());
                    }
                } else {
                    TransitiveWarningHandler transitiveWarningHandler2 = trackingProtectionFragment2.transitiveWarningHandler;
                    if (transitiveWarningHandler2 != null) {
                        transitiveWarningHandler2.m105c();
                    }
                    if (constructITS != null) {
                        constructITS.m24350w(false, new b(constructITS, trackingProtectionFragment2));
                    }
                    if (imageView != null) {
                        trackingProtectionFragment2.m20680g0(imageView, false);
                    }
                }
            }
            RecyclerAssistant recyclerAssistant = TrackingProtectionFragment.this.assistant;
            if (recyclerAssistant != null) {
                recyclerAssistant.m8658a();
                return;
            }
            RecyclerView recyclerView = TrackingProtectionFragment.this.recyclerView;
            if (recyclerView != null) {
                TrackingProtectionFragment trackingProtectionFragment3 = TrackingProtectionFragment.this;
                AnimationView animationView = this.f20727l;
                CollapsingView collapsingView = this.f20728m;
                View view = this.f20724i;
                Parcelable parcelable = this.f20729n;
                trackingProtectionFragment3.assistant = trackingProtectionFragment3.m20673h0(recyclerView, configuration);
                Animation animation = Animation.f32811a;
                Intrinsics3.m34264d(animationView);
                animation.m29573n(animationView, new View[]{recyclerView, collapsingView}, new c(animationView, parcelable, trackingProtectionFragment3, collapsingView));
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                int iM40365a = ColorExtensions.m40365a(context2, C7986b.f27305z);
                Context context3 = view.getContext();
                Intrinsics3.m34266f(context3, "getContext(...)");
                new RVFastScroller(recyclerView, iM40365a, ColorExtensions.m40365a(context3, C7986b.f27267A), new d(collapsingView));
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<TrackingProtectionViewModel.a> optionalHolder) {
            m20691a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$F */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5771F implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20739a;

        public C5771F(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20739a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20739a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20739a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$G */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/J;", "Le7/E;", "a", "(LN4/J;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5772G extends Lambda implements Function1<LinearRecyclerPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionViewModel.a> f20740e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionFragment f20741i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$G$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u0002*\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "LN4/S;", "Le7/E;", "invoke", "(Ljava/util/List;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<List<AbstractC1350S<?>>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ OptionalHolder<TrackingProtectionViewModel.a> f20742e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionFragment f20743i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(OptionalHolder<TrackingProtectionViewModel.a> optionalHolder, TrackingProtectionFragment trackingProtectionFragment) {
                super(1);
                this.f20742e = optionalHolder;
                this.f20743i = trackingProtectionFragment;
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(List<AbstractC1350S<?>> list) {
                invoke2(list);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(List<AbstractC1350S<?>> entities) {
                Intrinsics3.m34267g(entities, "$this$entities");
                TrackingProtectionViewModel.a aVarM1363a = this.f20742e.m1363a();
                if (aVarM1363a == null) {
                    return;
                }
                this.f20743i.m20675Y(entities, aVarM1363a);
                if (aVarM1363a.getSelectedStealthModeLevel() == StealthModeLevel.Custom) {
                    this.f20743i.m20674X(entities, aVarM1363a);
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$G$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/H;", "Le7/E;", "a", "(LN4/H;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<DividerHandlers, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f20744e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20695a(DividerHandlers divider) {
                Intrinsics3.m34267g(divider, "$this$divider");
                divider.m8577d().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5793h.class)));
                divider.m8576c().m8766g(CollectionsJVM.m28616e(Reflection.m34216b(C5793h.class)));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(DividerHandlers dividerHandlers) {
                m20695a(dividerHandlers);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$G$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/F;", "Le7/E;", "a", "(LN4/F;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<CustomSettingsHandler, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f20745e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m20696a(CustomSettingsHandler customSettings) {
                Intrinsics3.m34267g(customSettings, "$this$customSettings");
                customSettings.m8567h(false);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CustomSettingsHandler customSettingsHandler) {
                m20696a(customSettingsHandler);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5772G(OptionalHolder<TrackingProtectionViewModel.a> optionalHolder, TrackingProtectionFragment trackingProtectionFragment) {
            super(1);
            this.f20740e = optionalHolder;
            this.f20741i = trackingProtectionFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20694a(LinearRecyclerPackager linearRecycler) {
            Intrinsics3.m34267g(linearRecycler, "$this$linearRecycler");
            linearRecycler.m8719r(new a(this.f20740e, this.f20741i));
            linearRecycler.m8718q(b.f20744e);
            linearRecycler.m8717p(c.f20745e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(LinearRecyclerPackager linearRecyclerPackager) {
            m20694a(linearRecyclerPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$H */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5773H extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Context f20746e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionFragment f20747i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5773H(Context context, TrackingProtectionFragment trackingProtectionFragment) {
            super(0);
            this.f20746e = context;
            this.f20747i = trackingProtectionFragment;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.m29032x(Navigation2.f32346a, this.f20746e, PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f20747i.mo9433c()), null, null, 0, 56, null);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$I */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5774I extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ OptionalHolder<TrackingProtectionViewModel.a> f20748e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5774I(OptionalHolder<TrackingProtectionViewModel.a> optionalHolder) {
            super(0);
            this.f20748e = optionalHolder;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            TrackingProtectionViewModel.a aVarM1363a = this.f20748e.m1363a();
            boolean z9 = false;
            if (aVarM1363a != null && aVarM1363a.getFullFunctionalityAvailable()) {
                z9 = true;
            }
            return Boolean.valueOf(!z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5777L extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ String f20760i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$L$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TrackingProtectionFragment f20761e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f20762i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TrackingProtectionFragment trackingProtectionFragment, String str) {
                super(1);
                this.f20761e = trackingProtectionFragment;
                this.f20762i = str;
            }

            /* JADX INFO: renamed from: d */
            public static final void m20712d(final TrackingProtectionFragment this$0, String currentValue, View view, final Dialog dialog) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(currentValue, "$currentValue");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                TextView textView = (TextView) view.findViewById(C7990f.f27990m9);
                final ConstructLEIT constructLEIT = null;
                if (textView != null) {
                    Context context = textView.getContext();
                    Intrinsics3.m34266f(context, "getContext(...)");
                    int i10 = C7996l.f29478WB;
                    Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[]{this$0.m20670a0().mo1620J()}, 1)), 63);
                    textView.setText(spannedFromHtml != null ? CharSequenceExtensions.m16438a(spannedFromHtml) : null);
                    textView.setMovementMethod(LinkMovementMethod.getInstance());
                }
                ConstructLEIT constructLEIT2 = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT2 != null) {
                    constructLEIT2.setText(currentValue);
                    constructLEIT = constructLEIT2;
                }
                Button button = (Button) view.findViewById(C7990f.f27584C1);
                if (button != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: d2.n
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TrackingProtectionFragment.C5777L.a.m20713e(constructLEIT, this$0, dialog, view2);
                        }
                    });
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: e */
            public static final void m20713e(ConstructLEIT constructLEIT, TrackingProtectionFragment this$0, Dialog dialog, View view) {
                String trimmedText;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(dialog, "$dialog");
                String str = null;
                if (constructLEIT != null && (trimmedText = constructLEIT.getTrimmedText()) != null && (!StringsJVM.m8997y(trimmedText))) {
                    str = trimmedText;
                }
                this$0.m20679d0().m5496n(str);
                dialog.dismiss();
                View view2 = this$0.getView();
                if (view2 == null) {
                    return;
                }
                ((Snack) ((Snack) new Snack(view2).m14362r(C7996l.f28890IB)).m14356k(-1)).m14369y();
            }

            /* JADX INFO: renamed from: c */
            public final void m20714c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final TrackingProtectionFragment trackingProtectionFragment = this.f20761e;
                final String str = this.f20762i;
                customView.m1806a(new ViewConfiguration() { // from class: d2.m
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        TrackingProtectionFragment.C5777L.a.m20712d(trackingProtectionFragment, str, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m20714c(viewConfiguration3);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5777L(String str) {
            super(1);
            this.f20760i = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m20709a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28222O, new a(TrackingProtectionFragment.this, this.f20760i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20709a(defaultDialogPackager);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$O */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5780O extends Lambda implements InterfaceC10177a<Links> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20773e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5780O(String str) {
            super(0);
            this.f20773e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [D1.h, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final Links invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Links.class), this.f20773e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$P */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5781P extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20774e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5781P(String str) {
            super(0);
            this.f20774e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20774e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$Q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5782Q extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20775e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5782Q(Fragment fragment) {
            super(0);
            this.f20775e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20775e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$R */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5783R extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20776e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5783R(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20776e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20776e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$S */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5784S extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20777e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5784S(Lazy5 lazy5) {
            super(0);
            this.f20777e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20777e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$T */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5785T extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20778e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20779i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5785T(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20778e = interfaceC10177a;
            this.f20779i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20778e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20779i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001Bw\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0012\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000f0\u000e\u0012\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR#\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u000f0\u000e8\u0006¢\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"¨\u0006#"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;", "LN4/q;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "", "title", "summary", "note", "", "", "parameters", "", "checked", "LX4/a;", "colorStrategy", "Lkotlin/Function1;", "Le7/E;", "onCheckedChanged", "Landroid/view/View;", "onClick", "<init>", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZLX4/a;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "LX4/a;", "j", "()LX4/a;", "Lkotlin/jvm/functions/Function1;", "getOnClick", "()Lkotlin/jvm/functions/Function1;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5787b extends C1379q<C5787b> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean checked;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final Function1<View, Unit> onClick;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TrackingProtectionFragment f20784k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20785e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20786i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Integer f20787j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f20788k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<Boolean, Unit> f20789l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f20790m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Object[] f20791n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ Function1<View, Unit> f20792o;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, Integer num, boolean z9, Function1<? super Boolean, Unit> function1, ColorStrategy colorStrategy, Object[] objArr, Function1<? super View, Unit> function2) {
                super(3);
                this.f20785e = i10;
                this.f20786i = i11;
                this.f20787j = num;
                this.f20788k = z9;
                this.f20789l = function1;
                this.f20790m = colorStrategy;
                this.f20791n = objArr;
                this.f20792o = function2;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20731c(Function1 onClick, View view) {
                Intrinsics3.m34267g(onClick, "$onClick");
                Intrinsics3.m34264d(view);
                onClick.invoke(view);
            }

            /* JADX INFO: renamed from: b */
            public final void m20732b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.m24274s(this.f20785e, this.f20786i);
                Integer num = this.f20787j;
                if (num != null) {
                    Object[] objArr = this.f20791n;
                    view.setMiddleNote(view.getContext().getString(num.intValue(), Arrays.copyOf(objArr, objArr.length)));
                } else {
                    view.setMiddleNote((String) null);
                }
                view.setMiddleNoteColorByAttr(C7986b.f27299t);
                view.m24276u(this.f20788k, this.f20789l);
                final Function1<View, Unit> function1 = this.f20792o;
                view.setOnClickListener(new View.OnClickListener() { // from class: d2.f
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionFragment.C5787b.a.m20731c(function1, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, this.f20790m);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
                m20732b(aVar, constructITDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5787b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20793e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20793e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5787b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20793e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$b$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$b;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5787b, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f20794e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20795i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f20794e = z9;
                this.f20795i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5787b it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20794e == it.getChecked() && this.f20795i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5787b(@StringRes TrackingProtectionFragment trackingProtectionFragment, @StringRes int i10, @StringRes int i11, Integer num, Object[] parameters, boolean z9, ColorStrategy colorStrategy, Function1<? super Boolean, Unit> onCheckedChanged, Function1<? super View, Unit> onClick) {
            super(new a(i10, i11, num, z9, onCheckedChanged, colorStrategy, parameters, onClick), null, new b(i10), new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(parameters, "parameters");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(onCheckedChanged, "onCheckedChanged");
            Intrinsics3.m34267g(onClick, "onClick");
            this.f20784k = trackingProtectionFragment;
            this.title = i10;
            this.checked = z9;
            this.colorStrategy = colorStrategy;
            this.onClick = onClick;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final boolean getChecked() {
            return this.checked;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final ColorStrategy getColorStrategy() {
            return this.colorStrategy;
        }

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001Bm\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u0016\u0010\t\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\b0\u0007\"\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\b\u0001\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00100\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001c\u0010\u0017R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u001f¨\u0006 "}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;", "LN4/q;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "", "title", "summary", "note", "", "", "parameters", "", "checked", "navRes", "LX4/a;", "colorStrategy", "Lkotlin/Function1;", "Le7/E;", "onCheckedChanged", "<init>", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/lang/Integer;[Ljava/lang/Object;ZILX4/a;Lkotlin/jvm/functions/Function1;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "getNavRes", "j", "LX4/a;", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5788c extends C1379q<C5788c> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean checked;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final int navRes;

        /* JADX INFO: renamed from: j, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ TrackingProtectionFragment f20800k;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITDS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20801e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20802i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ Integer f20803j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f20804k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<Boolean, Unit> f20805l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f20806m;

            /* JADX INFO: renamed from: n */
            public final /* synthetic */ Object[] f20807n;

            /* JADX INFO: renamed from: o */
            public final /* synthetic */ TrackingProtectionFragment f20808o;

            /* JADX INFO: renamed from: p */
            public final /* synthetic */ int f20809p;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, Integer num, boolean z9, Function1<? super Boolean, Unit> function1, ColorStrategy colorStrategy, Object[] objArr, TrackingProtectionFragment trackingProtectionFragment, int i12) {
                super(3);
                this.f20801e = i10;
                this.f20802i = i11;
                this.f20803j = num;
                this.f20804k = z9;
                this.f20805l = function1;
                this.f20806m = colorStrategy;
                this.f20807n = objArr;
                this.f20808o = trackingProtectionFragment;
                this.f20809p = i12;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20739c(TrackingProtectionFragment this$0, int i10, View view) {
                NavBackStackEntry previousBackStackEntry;
                SavedStateHandle savedStateHandle;
                RecyclerView.LayoutManager layoutManager;
                Intrinsics3.m34267g(this$0, "this$0");
                Parcelable parcelableOnSaveInstanceState = null;
                NavigationFragment.m14040p(this$0, i10, null, 2, null);
                NavController navControllerM23994c = FragmentExtensions.m23994c(this$0);
                if (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) {
                    return;
                }
                RecyclerView recyclerView = this$0.recyclerView;
                if (recyclerView != null && (layoutManager = recyclerView.getLayoutManager()) != null) {
                    parcelableOnSaveInstanceState = layoutManager.onSaveInstanceState();
                }
                savedStateHandle.set("recent_list_state", parcelableOnSaveInstanceState);
            }

            /* JADX INFO: renamed from: b */
            public final void m20740b(UniversalViewHolder.a aVar, ConstructITDS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.m24274s(this.f20801e, this.f20802i);
                Integer num = this.f20803j;
                if (num != null) {
                    Object[] objArr = this.f20807n;
                    view.setMiddleNote(view.getContext().getString(num.intValue(), Arrays.copyOf(objArr, objArr.length)));
                } else {
                    view.setMiddleNote((String) null);
                }
                view.setMiddleNoteColorByAttr(C7986b.f27299t);
                view.m24276u(this.f20804k, this.f20805l);
                final TrackingProtectionFragment trackingProtectionFragment = this.f20808o;
                final int i10 = this.f20809p;
                view.setOnClickListener(new View.OnClickListener() { // from class: d2.g
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionFragment.C5788c.a.m20739c(trackingProtectionFragment, i10, view2);
                    }
                });
                ViewColorStrategyExtensions.m13527h(view, this.f20806m);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITDS constructITDS, RecyclerAdapter.b bVar) {
                m20740b(aVar, constructITDS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5788c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20810e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20810e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5788c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20810e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$c$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$c;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5788c, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f20811e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20812i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f20811e = z9;
                this.f20812i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5788c it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20811e == it.getChecked() && this.f20812i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5788c(@StringRes TrackingProtectionFragment trackingProtectionFragment, @StringRes int i10, @StringRes int i11, Integer num, Object[] parameters, @IdRes boolean z9, int i12, ColorStrategy colorStrategy, Function1<? super Boolean, Unit> onCheckedChanged) {
            super(new a(i10, i11, num, z9, onCheckedChanged, colorStrategy, parameters, trackingProtectionFragment, i12), null, new b(i10), new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(parameters, "parameters");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(onCheckedChanged, "onCheckedChanged");
            this.f20800k = trackingProtectionFragment;
            this.title = i10;
            this.checked = z9;
            this.navRes = i12;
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

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u000b0\n¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "", "title", "summary", "", "checked", "LX4/a;", "colorStrategy", "Lkotlin/Function1;", "Le7/E;", "onCheckedChanged", "<init>", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IIZLX4/a;Lkotlin/jvm/functions/Function1;)V", "g", "I", "k", "()I", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "LX4/a;", "j", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5789d extends C1386x<C5789d> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean checked;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TrackingProtectionFragment f20816j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20817e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20818i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f20819j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ Function1<Boolean, Unit> f20820k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ ColorStrategy f20821l;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, boolean z9, Function1<? super Boolean, Unit> function1, ColorStrategy colorStrategy) {
                super(3);
                this.f20817e = i10;
                this.f20818i = i11;
                this.f20819j = z9;
                this.f20820k = function1;
                this.f20821l = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m20746a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.m24349v(this.f20817e, this.f20818i);
                view.m24350w(this.f20819j, this.f20820k);
                ViewColorStrategyExtensions.m13527h(view, this.f20821l);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m20746a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5789d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20822e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20822e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5789d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20822e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$d$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$d;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5789d, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f20823e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20824i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f20823e = z9;
                this.f20824i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5789d it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20823e == it.getChecked() && this.f20824i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5789d(TrackingProtectionFragment trackingProtectionFragment, int i10, int i11, boolean z9, ColorStrategy colorStrategy, Function1<? super Boolean, Unit> onCheckedChanged) {
            super(new a(i10, i11, z9, onCheckedChanged, colorStrategy), null, new b(i10), new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(onCheckedChanged, "onCheckedChanged");
            this.f20816j = trackingProtectionFragment;
            this.title = i10;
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

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001BW\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u0016\u0010\b\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\u00070\u0006\"\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u000e0\r¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e¨\u0006\u001f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;", "LN4/x;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "", "title", "summary", "", "", "summaryParameters", "", "checked", "LX4/a;", "colorStrategy", "Lkotlin/Function1;", "Le7/E;", "onCheckedChanged", "<init>", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;II[Ljava/lang/String;ZLX4/a;Lkotlin/jvm/functions/Function1;)V", "g", "I", "k", "()I", "setTitle", "(I)V", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "()Z", "LX4/a;", "j", "()LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5790e extends C1386x<C5790e> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean checked;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TrackingProtectionFragment f20828j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITS, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20829e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ int f20830i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ String[] f20831j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f20832k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ Function1<Boolean, Unit> f20833l;

            /* JADX INFO: renamed from: m */
            public final /* synthetic */ ColorStrategy f20834m;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, int i11, String[] strArr, boolean z9, Function1<? super Boolean, Unit> function1, ColorStrategy colorStrategy) {
                super(3);
                this.f20829e = i10;
                this.f20830i = i11;
                this.f20831j = strArr;
                this.f20832k = z9;
                this.f20833l = function1;
                this.f20834m = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m20752a(UniversalViewHolder.a aVar, ConstructITS view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f20829e);
                view.setMiddleSummaryLinkColorByAttr(C7986b.f27299t);
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                int i10 = this.f20830i;
                String[] strArr = this.f20831j;
                Object[] objArrCopyOf = Arrays.copyOf(strArr, strArr.length);
                view.setMiddleSummary(i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(objArrCopyOf, objArrCopyOf.length)), 63));
                MovementMethod linkMovementMethod = LinkMovementMethod.getInstance();
                Intrinsics3.m34266f(linkMovementMethod, "getInstance(...)");
                view.setMiddleSummaryMovementMethod(linkMovementMethod);
                view.m24350w(this.f20832k, this.f20833l);
                ViewColorStrategyExtensions.m13527h(view, this.f20834m);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITS constructITS, RecyclerAdapter.b bVar) {
                m20752a(aVar, constructITS, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5790e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20835e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20835e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5790e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20835e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$e$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$e;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5790e, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f20836e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20837i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f20836e = z9;
                this.f20837i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5790e it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20836e == it.getChecked() && this.f20837i == it.getColorStrategy());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5790e(@StringRes TrackingProtectionFragment trackingProtectionFragment, @StringRes int i10, int i11, String[] summaryParameters, boolean z9, ColorStrategy colorStrategy, Function1<? super Boolean, Unit> onCheckedChanged) {
            super(new a(i10, i11, summaryParameters, z9, onCheckedChanged, colorStrategy), null, new b(i10), new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(summaryParameters, "summaryParameters");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            Intrinsics3.m34267g(onCheckedChanged, "onCheckedChanged");
            this.f20828j = trackingProtectionFragment;
            this.title = i10;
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

        /* JADX INFO: renamed from: k, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\b\u0082\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B)\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;", "LN4/v;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "", "title", "summary", "", "Lp1/d;", "enabledFilters", "<init>", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;IILjava/util/List;)V", "g", "I", "j", "()I", "h", "Ljava/util/List;", IntegerTokenConverter.CONVERTER_KEY, "()Ljava/util/List;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public final class C5791f extends C1384v<C5791f> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final List<FilterWithMeta> enabledFilters;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionFragment f20840i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "b", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructITI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20841e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionFragment f20842i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ int f20843j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ List<FilterWithMeta> f20844k;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public a(int i10, TrackingProtectionFragment trackingProtectionFragment, int i11, List<? extends FilterWithMeta> list) {
                super(3);
                this.f20841e = i10;
                this.f20842i = trackingProtectionFragment;
                this.f20843j = i11;
                this.f20844k = list;
            }

            /* JADX INFO: renamed from: c */
            public static final void m20758c(TrackingProtectionFragment this$0, List enabledFilters, View view) {
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(enabledFilters, "$enabledFilters");
                int[] iArr = {C7990f.f27909f5};
                int i10 = C7990f.f27653I4;
                Bundle bundle = new Bundle();
                ArrayList arrayList = new ArrayList(Iterables2.m28635x(enabledFilters, 10));
                Iterator it = enabledFilters.iterator();
                while (it.hasNext()) {
                    arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                }
                bundle.putIntegerArrayList("filter_ids", new ArrayList<>(arrayList));
                BundleExtensions.m39803i(bundle, this$0.mo9433c());
                Unit unit = Unit.f31232a;
                this$0.m14047s(iArr, i10, bundle);
            }

            /* JADX INFO: renamed from: b */
            public final void m20759b(UniversalViewHolder.a aVar, ConstructITI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                view.setMiddleTitle(this.f20841e);
                view.setMiddleSummary(FragmentExtensions.m23996e(this.f20842i, this.f20843j, new Object[]{Integer.valueOf(this.f20844k.size())}, null, 4, null));
                EndImage.a.m37252a(view, C7989e.f27476j0, false, 2, null);
                final TrackingProtectionFragment trackingProtectionFragment = this.f20842i;
                final List<FilterWithMeta> list = this.f20844k;
                view.setOnClickListener(new View.OnClickListener() { // from class: d2.h
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view2) {
                        TrackingProtectionFragment.C5791f.a.m20758c(trackingProtectionFragment, list, view2);
                    }
                });
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructITI constructITI, RecyclerAdapter.b bVar) {
                m20759b(aVar, constructITI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5791f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20845e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(int i10) {
                super(1);
                this.f20845e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5791f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20845e == it.getTitle());
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$f$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$f;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5791f, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ List<FilterWithMeta> f20846e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            public c(List<? extends FilterWithMeta> list) {
                super(1);
                this.f20846e = list;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5791f it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20846e.size() == it.m20755i().size());
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C5791f(@StringRes TrackingProtectionFragment trackingProtectionFragment, @StringRes int i10, int i11, List<? extends FilterWithMeta> enabledFilters) {
            super(new a(i10, trackingProtectionFragment, i11, enabledFilters), null, new b(i10), new c(enabledFilters), false, 18, null);
            Intrinsics3.m34267g(enabledFilters, "enabledFilters");
            this.f20840i = trackingProtectionFragment;
            this.title = i10;
            this.enabledFilters = enabledFilters;
        }

        /* JADX INFO: renamed from: i */
        public final List<FilterWithMeta> m20755i() {
            return this.enabledFilters;
        }

        /* JADX INFO: renamed from: j, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0092\u0004\u0018\u00002\f\u0012\b\u0012\u00060\u0000R\u00020\u00020\u0001B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;", "LN4/y;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "protectionLevel", "", "selected", "LX4/a;", "colorStrategy", "<init>", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;Lcom/adguard/android/management/filtering/StealthModeLevel;ZLX4/a;)V", "g", "Lcom/adguard/android/management/filtering/StealthModeLevel;", "h", "Z", IntegerTokenConverter.CONVERTER_KEY, "LX4/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public class C5792g extends C1387y<C5792g> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final StealthModeLevel protectionLevel;

        /* JADX INFO: renamed from: h, reason: from kotlin metadata */
        public final boolean selected;

        /* JADX INFO: renamed from: i, reason: from kotlin metadata */
        public final ColorStrategy colorStrategy;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ TrackingProtectionFragment f20850j;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructRTI;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, ConstructRTI, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ TrackingProtectionFragment f20851e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ StealthModeLevel f20852i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f20853j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ ColorStrategy f20854k;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11328a extends Lambda implements Function1<Boolean, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ TrackingProtectionFragment f20855e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ StealthModeLevel f20856i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11328a(TrackingProtectionFragment trackingProtectionFragment, StealthModeLevel stealthModeLevel) {
                    super(1);
                    this.f20855e = trackingProtectionFragment;
                    this.f20856i = stealthModeLevel;
                }

                /* JADX INFO: renamed from: a */
                public final void m20766a(boolean z9) {
                    this.f20855e.m20679d0().m5484B(this.f20856i);
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                    m20766a(bool.booleanValue());
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(TrackingProtectionFragment trackingProtectionFragment, StealthModeLevel stealthModeLevel, boolean z9, ColorStrategy colorStrategy) {
                super(3);
                this.f20851e = trackingProtectionFragment;
                this.f20852i = stealthModeLevel;
                this.f20853j = z9;
                this.f20854k = colorStrategy;
            }

            /* JADX INFO: renamed from: a */
            public final void m20765a(UniversalViewHolder.a aVar, ConstructRTI view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TrackingProtectionFragment trackingProtectionFragment = this.f20851e;
                StealthModeLevel stealthModeLevel = this.f20852i;
                Context context = view.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                String strM20678c0 = trackingProtectionFragment.m20678c0(stealthModeLevel, context);
                view.setMiddleTitle(strM20678c0);
                TrackingProtectionFragment trackingProtectionFragment2 = this.f20851e;
                StealthModeLevel stealthModeLevel2 = this.f20852i;
                Context context2 = view.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                view.setMiddleSummary(trackingProtectionFragment2.m20677b0(stealthModeLevel2, context2));
                view.m24380v(this.f20853j, new C11328a(this.f20851e, this.f20852i));
                view.setCompoundButtonTalkback(strM20678c0);
                ViewColorStrategyExtensions.m13524e(view, this.f20854k);
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, ConstructRTI constructRTI, RecyclerAdapter.b bVar) {
                m20765a(aVar, constructRTI, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5792g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ StealthModeLevel f20857e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(StealthModeLevel stealthModeLevel) {
                super(1);
                this.f20857e = stealthModeLevel;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5792g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20857e == it.protectionLevel);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$g$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000R\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;", "Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$g;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5792g, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f20858e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ColorStrategy f20859i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(boolean z9, ColorStrategy colorStrategy) {
                super(1);
                this.f20858e = z9;
                this.f20859i = colorStrategy;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5792g it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20858e == it.selected && this.f20859i == it.colorStrategy);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5792g(TrackingProtectionFragment trackingProtectionFragment, StealthModeLevel protectionLevel, boolean z9, ColorStrategy colorStrategy) {
            super(new a(trackingProtectionFragment, protectionLevel, z9, colorStrategy), null, new b(protectionLevel), new c(z9, colorStrategy), false, 18, null);
            Intrinsics3.m34267g(protectionLevel, "protectionLevel");
            Intrinsics3.m34267g(colorStrategy, "colorStrategy");
            this.f20850j = trackingProtectionFragment;
            this.protectionLevel = protectionLevel;
            this.selected = z9;
            this.colorStrategy = colorStrategy;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;", "LN4/S;", "", "title", "<init>", "(I)V", "g", "I", IntegerTokenConverter.CONVERTER_KEY, "()I", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C5793h extends AbstractC1350S<C5793h> {

        /* JADX INFO: renamed from: g, reason: from kotlin metadata */
        public final int title;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\b\u001a\u00020\u0007*\u00060\u0000R\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00022\n\u0010\u0006\u001a\u00060\u0004R\u00020\u0005H\n¢\u0006\u0004\b\b\u0010\t"}, m34209d2 = {"LN4/e0$a;", "LN4/e0;", "Landroid/view/View;", "view", "LN4/P$b;", "LN4/P;", "<anonymous parameter 1>", "Le7/E;", "a", "(LN4/e0$a;Landroid/view/View;LN4/P$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10191o<UniversalViewHolder.a, View, RecyclerAdapter.b, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20861e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10) {
                super(3);
                this.f20861e = i10;
            }

            /* JADX INFO: renamed from: a */
            public final void m20770a(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                Intrinsics3.m34267g(aVar, "$this$null");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(bVar, "<anonymous parameter 1>");
                TextView textView = view instanceof TextView ? (TextView) view : null;
                if (textView != null) {
                    textView.setText(this.f20861e);
                }
            }

            @Override // p488t7.InterfaceC10191o
            public /* bridge */ /* synthetic */ Unit invoke(UniversalViewHolder.a aVar, View view, RecyclerAdapter.b bVar) {
                m20770a(aVar, view, bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$b */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<C5793h, Boolean> {

            /* JADX INFO: renamed from: e */
            public static final b f20862e = new b();

            public b() {
                super(1);
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5793h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.TRUE;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$h$c */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;", "it", "", "a", "(Lcom/adguard/android/ui/fragment/protection/TrackingProtectionFragment$h;)Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<C5793h, Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20863e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(int i10) {
                super(1);
                this.f20863e = i10;
            }

            @Override // p568kotlin.jvm.functions.Function1
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Boolean invoke(C5793h it) {
                Intrinsics3.m34267g(it, "it");
                return Boolean.valueOf(this.f20863e == it.getTitle());
            }
        }

        public C5793h(@StringRes int i10) {
            super(C7991g.f28215M4, new a(i10), null, b.f20862e, new c(i10), false, 36, null);
            this.title = i10;
        }

        /* JADX INFO: renamed from: i, reason: from getter */
        public final int getTitle() {
            return this.title;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$i */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C5794i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f20864a;

        static {
            int[] iArr = new int[StealthModeLevel.values().length];
            try {
                iArr[StealthModeLevel.Standard.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[StealthModeLevel.High.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[StealthModeLevel.Ultimate.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[StealthModeLevel.Custom.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            f20864a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$j */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5795j extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f20866i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5795j(FilterWithMeta filterWithMeta) {
            super(1);
            this.f20866i = filterWithMeta;
        }

        /* JADX INFO: renamed from: a */
        public final void m20773a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5486D(this.f20866i, z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20773a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$k */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5796k extends Lambda implements Function1<Boolean, Unit> {
        public C5796k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20774a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5497o(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20774a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$l */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5797l extends Lambda implements Function1<Boolean, Unit> {
        public C5797l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20775a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5498p(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20775a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$m */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5798m extends Lambda implements Function1<Boolean, Unit> {
        public C5798m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20776a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5493k(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20776a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$n */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5799n extends Lambda implements Function1<Boolean, Unit> {
        public C5799n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20777a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5492j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20777a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$o */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5800o extends Lambda implements Function1<Boolean, Unit> {
        public C5800o() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20778a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5491i(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20778a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$p */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5801p extends Lambda implements Function1<Boolean, Unit> {
        public C5801p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20779a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5501s(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20779a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$q */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5802q extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionViewModel.a f20874i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5802q(TrackingProtectionViewModel.a aVar) {
            super(1);
            this.f20874i = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20780a(View it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionFragment.this.m20683k0(this.f20874i.getCustomReferer(), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20780a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$r */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5803r extends Lambda implements Function1<Boolean, Unit> {
        public C5803r() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20781a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5503u(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20781a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$s */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5804s extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FilterWithMeta f20877i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5804s(FilterWithMeta filterWithMeta) {
            super(1);
            this.f20877i = filterWithMeta;
        }

        /* JADX INFO: renamed from: a */
        public final void m20782a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5486D(this.f20877i, z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20782a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$t */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5805t extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionViewModel.a f20879i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5805t(TrackingProtectionViewModel.a aVar) {
            super(1);
            this.f20879i = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20783a(View it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionFragment.this.m20684l0(this.f20879i.getCustomUserAgent(), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20783a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$u */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5806u extends Lambda implements Function1<Boolean, Unit> {
        public C5806u() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20784a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5500r(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20784a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$v */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5807v extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionViewModel.a f20882i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5807v(TrackingProtectionViewModel.a aVar) {
            super(1);
            this.f20882i = aVar;
        }

        /* JADX INFO: renamed from: a */
        public final void m20785a(View it) {
            Intrinsics3.m34267g(it, "it");
            TrackingProtectionFragment.this.m20685m0(this.f20882i.getCustomIpAddress(), it);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m20785a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$w */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5808w extends Lambda implements Function1<Boolean, Unit> {
        public C5808w() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20786a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5505w(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20786a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$x */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5809x extends Lambda implements Function1<Boolean, Unit> {
        public C5809x() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20787a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5504v(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20787a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$y */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5810y extends Lambda implements Function1<Boolean, Unit> {
        public C5810y() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20788a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5502t(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20788a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$z */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5811z extends Lambda implements Function1<Boolean, Unit> {
        public C5811z() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20789a(boolean z9) {
            TrackingProtectionFragment.this.m20679d0().m5508z(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20789a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    public TrackingProtectionFragment() {
        DI di = DI.f41138a;
        this.links = LazyJVM.m27662b(new C5780O(null));
        C5781P c5781p = new C5781P(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5783R(new C5782Q(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(TrackingProtectionViewModel.class), new C5784S(lazy5M27661a), new C5785T(null, lazy5M27661a), c5781p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: a0 */
    public final Links m20670a0() {
        return (Links) this.links.getValue();
    }

    /* JADX INFO: renamed from: e0 */
    public static final void m20671e0(TrackingProtectionFragment this$0, View view) {
        Intrinsics3.m34267g(this$0, "this$0");
        FragmentExtensions.m23999h(this$0);
    }

    /* JADX INFO: renamed from: f0 */
    public static final void m20672f0(View view, TrackingProtectionFragment this$0, View view2) {
        Intrinsics3.m34267g(view, "$view");
        Intrinsics3.m34267g(this$0, "this$0");
        Navigation2 navigation2 = Navigation2.f32346a;
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        Navigation2.m29027F(navigation2, context, this$0.m20670a0().mo1628R("screen_tracking_protection"), view, false, 8, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: h0 */
    public final RecyclerAssistant m20673h0(RecyclerView recyclerView, OptionalHolder<TrackingProtectionViewModel.a> configurationHolder) {
        return LinearRecyclerPackager2.m8586d(recyclerView, null, new C5772G(configurationHolder, this), 2, null);
    }

    /* JADX INFO: renamed from: X */
    public final void m20674X(List<AbstractC1350S<?>> list, TrackingProtectionViewModel.a aVar) {
        ColorStrategy colorStrategyM13529j = ViewColorStrategyExtensions.m13529j(aVar.getTrackingProtectionEnabled());
        list.add(new C5793h(C7996l.f28720EC));
        FilterWithMeta adGuardTrackingFilterWithMeta = aVar.getAdGuardTrackingFilterWithMeta();
        if (adGuardTrackingFilterWithMeta != null) {
            list.add(new C5789d(this, C7996l.f28633CB, C7996l.f28590BB, adGuardTrackingFilterWithMeta.getMeta().getEnabled(), colorStrategyM13529j, new C5795j(adGuardTrackingFilterWithMeta)));
        }
        FilterWithMeta adGuardUrlTrackingFilterWithMeta = aVar.getAdGuardUrlTrackingFilterWithMeta();
        if (adGuardUrlTrackingFilterWithMeta != null) {
            list.add(new C5789d(this, C7996l.f30162mD, C7996l.f30119lD, adGuardUrlTrackingFilterWithMeta.getMeta().getEnabled(), colorStrategyM13529j, new C5804s(adGuardUrlTrackingFilterWithMeta)));
        }
        list.add(new C5789d(this, C7996l.f29017LC, C7996l.f28975KC, aVar.getHideSearchQuery(), colorStrategyM13529j, new C5810y()));
        list.add(new C5790e(this, C7996l.f30033jD, C7996l.f29991iD, new String[]{m20670a0().mo1663t("tracking_protection_screen"), m20670a0().mo1626P("tracking_protection_screen")}, aVar.getSendDoNotTrackSignals(), colorStrategyM13529j, new C5811z()));
        List list2 = (List) CollectionExtensions.m39815b(aVar.m5525q());
        if (list2 != null) {
            list.add(new C5791f(this, C7996l.f29479WC, C7996l.f29437VC, list2));
        }
        list.add(new C5793h(C7996l.f30076kD));
        list.add(new C5787b(this, C7996l.f29948hD, C7996l.f29905gD, Integer.valueOf(C7996l.f29862fD), new Object[]{Integer.valueOf(aVar.getThirdPartyCookieValue())}, aVar.getSelfDestructingThirdPartyCookie(), colorStrategyM13529j, new C5766A(), new C5767B(aVar)));
        list.add(new C5787b(this, C7996l.f29819eD, C7996l.f29776dD, Integer.valueOf(C7996l.f29733cD), new Object[]{Integer.valueOf(aVar.getFirstPartyCookieValue())}, aVar.getSelfDestructingFirstPartyCookie(), colorStrategyM13529j, new C5768C(), new C5769D(aVar)));
        list.add(new C5789d(this, C7996l.f28677DC, C7996l.f28634CC, aVar.getDisableCacheForThirdPartyRequests(), colorStrategyM13529j, new C5796k()));
        list.add(new C5789d(this, C7996l.f28591BC, C7996l.f28548AC, aVar.getDisableThirdPartyRequestsAuthorization(), colorStrategyM13529j, new C5797l()));
        list.add(new C5793h(C7996l.f28762FB));
        list.add(new C5789d(this, C7996l.f28719EB, C7996l.f28676DB, aVar.getBlockWebRtc(), colorStrategyM13529j, new C5798m()));
        list.add(new C5789d(this, C7996l.f28547AB, C7996l.f30719zB, aVar.getBlockPushApi(), colorStrategyM13529j, new C5799n()));
        list.add(new C5789d(this, C7996l.f30676yB, C7996l.f30633xB, aVar.getBlockLocation(), colorStrategyM13529j, new C5800o()));
        list.add(new C5793h(C7996l.f29395UC));
        int i10 = C7996l.f28933JC;
        int i11 = C7996l.f28891IC;
        Integer numValueOf = Integer.valueOf(C7996l.f28849HC);
        String customReferer = aVar.getCustomReferer();
        if (StringsJVM.m8997y(customReferer)) {
            customReferer = FragmentExtensions.m23996e(this, C7996l.f28763FC, new Object[0], null, 4, null);
        }
        list.add(new C5787b(this, i10, i11, numValueOf, new Object[]{customReferer}, aVar.getHideRefererFromThirdParties(), colorStrategyM13529j, new C5801p(), new C5802q(aVar)));
        int i12 = C7996l.f29185PC;
        int i13 = C7996l.f29143OC;
        Integer numValueOf2 = Integer.valueOf(C7996l.f29101NC);
        String customUserAgent = aVar.getCustomUserAgent();
        if (StringsJVM.m8997y(customUserAgent)) {
            customUserAgent = FragmentExtensions.m23996e(this, C7996l.f29059MC, new Object[0], null, 4, null);
        }
        list.add(new C5787b(this, i12, i13, numValueOf2, new Object[]{customUserAgent}, aVar.getHideUserAgent(), colorStrategyM13529j, new C5803r(), new C5805t(aVar)));
        list.add(new C5787b(this, C7996l.f29353TC, C7996l.f29311SC, Integer.valueOf(C7996l.f29269RC), new Object[]{aVar.getCustomIpAddress()}, aVar.getHideIpAddress(), colorStrategyM13529j, new C5806u(), new C5807v(aVar)));
        list.add(new C5789d(this, C7996l.f29691bD, C7996l.f29648aD, aVar.getRemoveXClientDataHeader(), colorStrategyM13529j, new C5808w()));
        list.add(new C5788c(this, C7996l.f29605ZC, C7996l.f29563YC, null, Arrays.copyOf(new Object[0], 0), aVar.getProtectFromDpi(), C7990f.f27583C0, colorStrategyM13529j, new C5809x()));
    }

    /* JADX INFO: renamed from: Y */
    public final void m20675Y(List<AbstractC1350S<?>> list, TrackingProtectionViewModel.a aVar) {
        list.add(new C5793h(C7996l.f29521XC));
        StealthModeLevel stealthModeLevel = StealthModeLevel.Standard;
        list.add(new C5792g(this, stealthModeLevel, aVar.getSelectedStealthModeLevel() == stealthModeLevel, aVar.getRadioButtonColorStrategy()));
        StealthModeLevel stealthModeLevel2 = StealthModeLevel.High;
        list.add(new C5792g(this, stealthModeLevel2, aVar.getSelectedStealthModeLevel() == stealthModeLevel2, aVar.getRadioButtonColorStrategy()));
        StealthModeLevel stealthModeLevel3 = StealthModeLevel.Ultimate;
        list.add(new C5792g(this, stealthModeLevel3, aVar.getSelectedStealthModeLevel() == stealthModeLevel3, aVar.getRadioButtonColorStrategy()));
        StealthModeLevel stealthModeLevel4 = StealthModeLevel.Custom;
        list.add(new C5792g(this, stealthModeLevel4, aVar.getSelectedStealthModeLevel() == stealthModeLevel4, aVar.getRadioButtonColorStrategy()));
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: Z, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.TrackingProtectionScreen;
    }

    /* JADX INFO: renamed from: b0 */
    public final CharSequence m20677b0(StealthModeLevel stealthModeLevel, Context context) {
        int i10 = C5794i.f20864a[stealthModeLevel.ordinal()];
        if (i10 == 1) {
            return context.getString(C7996l.f30461tB);
        }
        Spanned spannedFromHtml = null;
        if (i10 == 2) {
            String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
            int i11 = C7996l.f30375rB;
            Object[] objArr = {strM40367c};
            if (i11 != 0) {
                spannedFromHtml = HtmlCompat.fromHtml(context.getString(i11, Arrays.copyOf(objArr, 1)), 63);
            }
        } else {
            if (i10 != 3) {
                if (i10 == 4) {
                    return context.getString(C7996l.f30289pB);
                }
                throw new NoWhenBranchMatchedException();
            }
            String strM40367c2 = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27273G), false);
            int i12 = C7996l.f30547vB;
            Object[] objArr2 = {strM40367c2};
            if (i12 != 0) {
                spannedFromHtml = HtmlCompat.fromHtml(context.getString(i12, Arrays.copyOf(objArr2, 1)), 63);
            }
        }
        return spannedFromHtml;
    }

    /* JADX INFO: renamed from: c0 */
    public final String m20678c0(StealthModeLevel stealthModeLevel, Context context) {
        String string;
        int i10 = C5794i.f20864a[stealthModeLevel.ordinal()];
        if (i10 == 1) {
            string = context.getString(C7996l.f30504uB);
        } else if (i10 == 2) {
            string = context.getString(C7996l.f30418sB);
        } else if (i10 == 3) {
            string = context.getString(C7996l.f30590wB);
        } else {
            if (i10 != 4) {
                throw new NoWhenBranchMatchedException();
            }
            string = context.getString(C7996l.f30332qB);
        }
        Intrinsics3.m34264d(string);
        return string;
    }

    /* JADX INFO: renamed from: d0 */
    public final TrackingProtectionViewModel m20679d0() {
        return (TrackingProtectionViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: g0 */
    public final void m20680g0(ImageView trackingProtectionIcon, boolean enabled) {
        if (enabled) {
            trackingProtectionIcon.setImageResource(C7989e.f27453e2);
        } else {
            trackingProtectionIcon.setImageResource(C7989e.f27458f2);
        }
    }

    /* JADX INFO: renamed from: i0 */
    public final void m20681i0(Context context, OptionalHolder<TrackingProtectionViewModel.a> configurationHolder) {
        if (this.transitiveWarningHandler != null) {
            return;
        }
        C5773H c5773h = new C5773H(context, this);
        List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle(context.getText(C7996l.f28848HB), context.getText(C7996l.f28805GB), (InterfaceC10177a) c5773h, (InterfaceC10177a) c5773h, (InterfaceC10177a) new C5774I(configurationHolder), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null));
        View view = getView();
        this.transitiveWarningHandler = view != null ? new TransitiveWarningHandler(view, listM28616e) : null;
    }

    /* JADX INFO: renamed from: j0 */
    public final void m20682j0(int currentValue, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "First-party cookies TTL", null, sourceView, new C5775J(currentValue, this), 4, null);
    }

    /* JADX INFO: renamed from: k0 */
    public final void m20683k0(String currentValue, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Hide Referer", null, sourceView, new C5776K(currentValue, this), 4, null);
    }

    /* JADX INFO: renamed from: l0 */
    public final void m20684l0(String currentValue, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Hide User-Agent", null, sourceView, new C5777L(currentValue), 4, null);
    }

    /* JADX INFO: renamed from: m0 */
    public final void m20685m0(String currentValue, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Mask IP Address", null, sourceView, new C5778M(currentValue, this), 4, null);
    }

    /* JADX INFO: renamed from: n0 */
    public final void m20686n0(int currentValue, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        DefaultDialogPackager2.m1302b(activity, "Third-party cookies TTL", null, sourceView, new C5779N(currentValue, this), 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28360j2, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        this.assistant = null;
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

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m20679d0().m5489g();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(final View view, Bundle savedInstanceState) {
        NavBackStackEntry previousBackStackEntry;
        SavedStateHandle savedStateHandle;
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        NavController navControllerM23994c = FragmentExtensions.m23994c(this);
        Parcelable parcelable = (navControllerM23994c == null || (previousBackStackEntry = navControllerM23994c.getPreviousBackStackEntry()) == null || (savedStateHandle = previousBackStackEntry.getSavedStateHandle()) == null) ? null : (Parcelable) savedStateHandle.get("recent_list_state");
        AnimationView animationView = (AnimationView) view.findViewById(C7990f.f28109x7);
        this.recyclerView = (RecyclerView) view.findViewById(C7990f.f27788U7);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        View viewFindViewById = collapsingView.findViewById(C7990f.f27998n6);
        ImageView imageView = (ImageView) collapsingView.findViewById(C7990f.f27603D9);
        ConstructITS constructITS = (ConstructITS) collapsingView.findViewById(C7990f.f27567A6);
        View backButton = getBackButton();
        if (backButton != null) {
            backButton.setOnClickListener(new View.OnClickListener() { // from class: d2.d
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackingProtectionFragment.m20671e0(this.f26702e, view2);
                }
            });
        }
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: d2.e
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    TrackingProtectionFragment.m20672f0(view, this, view2);
                }
            });
        }
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, Collections4.m28627p(Integer.valueOf(C7990f.f28133z9), Integer.valueOf(C7990f.f27603D9), Integer.valueOf(C7990f.f27990m9), Integer.valueOf(C7990f.f27567A6)))));
        RealTimeLiveData<OptionalHolder<TrackingProtectionViewModel.a>> realTimeLiveDataM5488f = m20679d0().m5488f();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5488f.observe(viewLifecycleOwner, new C5771F(new C5770E(view, constructITS, imageView, animationView, collapsingView, parcelable)));
        m20679d0().m5489g();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m20679d0(), null, 1, null);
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
        return super.mo14048v();
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$J */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5775J extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f20749e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionFragment f20750i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5775J(int i10, TrackingProtectionFragment trackingProtectionFragment) {
            super(1);
            this.f20749e = i10;
            this.f20750i = trackingProtectionFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20697a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28210M, new a(this.f20749e, this.f20750i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20697a(defaultDialogPackager);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$J$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20751e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionFragment f20752i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, TrackingProtectionFragment trackingProtectionFragment) {
                super(1);
                this.f20751e = i10;
                this.f20752i = trackingProtectionFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m20700d(int i10, final TrackingProtectionFragment this$0, View view, final Dialog dialog) {
                ConstructEditText editTextView;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                final ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(String.valueOf(i10));
                } else {
                    constructLEIT = null;
                }
                if (constructLEIT != null && (editTextView = constructLEIT.getEditTextView()) != null) {
                    editTextView.addTextChangedListener(new C11324a(constructLEIT));
                }
                Button button = (Button) view.findViewById(C7990f.f27584C1);
                if (button != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: d2.j
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TrackingProtectionFragment.C5775J.a.m20701e(constructLEIT, this$0, dialog, view2);
                        }
                    });
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: e */
            public static final void m20701e(ConstructLEIT constructLEIT, TrackingProtectionFragment this$0, Dialog dialog, View view) {
                String trimmedText;
                Integer numM8974m;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(dialog, "$dialog");
                if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null || (numM8974m = StringNumberConversions.m8974m(trimmedText)) == null) {
                    return;
                }
                this$0.m20679d0().m5499q(numM8974m.intValue());
                dialog.dismiss();
                View view2 = this$0.getView();
                if (view2 == null) {
                    return;
                }
                ((Snack) ((Snack) new Snack(view2).m14362r(C7996l.f28890IB)).m14356k(-1)).m14369y();
            }

            /* JADX INFO: renamed from: c */
            public final void m20702c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final int i10 = this.f20751e;
                final TrackingProtectionFragment trackingProtectionFragment = this.f20752i;
                customView.m1806a(new ViewConfiguration() { // from class: d2.i
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        TrackingProtectionFragment.C5775J.a.m20700d(i10, trackingProtectionFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m20702c(viewConfiguration3);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$J$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/protection/TrackingProtectionFragment$J$a$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11324a implements TextWatcher {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f20753e;

                public C11324a(ConstructLEIT constructLEIT) {
                    this.f20753e = constructLEIT;
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s10, int start, int before, int count) {
                    String string = s10 != null ? s10.toString() : null;
                    if (string == null || string.length() == 0) {
                        this.f20753e.m24367y(C7996l.f29436VB, 1);
                    } else {
                        this.f20753e.m24364v();
                    }
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5779N extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f20768e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionFragment f20769i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5779N(int i10, TrackingProtectionFragment trackingProtectionFragment) {
            super(1);
            this.f20768e = i10;
            this.f20769i = trackingProtectionFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20721a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28240R, new a(this.f20768e, this.f20769i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20721a(defaultDialogPackager);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ int f20770e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionFragment f20771i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i10, TrackingProtectionFragment trackingProtectionFragment) {
                super(1);
                this.f20770e = i10;
                this.f20771i = trackingProtectionFragment;
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX INFO: renamed from: d */
            public static final void m20724d(int i10, final TrackingProtectionFragment this$0, View view, final Dialog dialog) {
                ConstructEditText editTextView;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                final ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(String.valueOf(i10));
                } else {
                    constructLEIT = null;
                }
                if (constructLEIT != null && (editTextView = constructLEIT.getEditTextView()) != null) {
                    editTextView.addTextChangedListener(new C11327a(constructLEIT));
                }
                Button button = (Button) view.findViewById(C7990f.f27584C1);
                if (button != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: d2.r
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TrackingProtectionFragment.C5779N.a.m20725e(constructLEIT, this$0, dialog, view2);
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: e */
            public static final void m20725e(ConstructLEIT constructLEIT, TrackingProtectionFragment this$0, Dialog dialog, View view) {
                String trimmedText;
                Integer numM8974m;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(dialog, "$dialog");
                if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null || (numM8974m = StringNumberConversions.m8974m(trimmedText)) == null) {
                    return;
                }
                this$0.m20679d0().m5485C(numM8974m.intValue());
                dialog.dismiss();
                View view2 = this$0.getView();
                if (view2 == null) {
                    return;
                }
                ((Snack) ((Snack) new Snack(view2).m14362r(C7996l.f28890IB)).m14356k(-1)).m14369y();
            }

            /* JADX INFO: renamed from: c */
            public final void m20726c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final int i10 = this.f20770e;
                final TrackingProtectionFragment trackingProtectionFragment = this.f20771i;
                customView.m1806a(new ViewConfiguration() { // from class: d2.q
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        TrackingProtectionFragment.C5779N.a.m20724d(i10, trackingProtectionFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m20726c(viewConfiguration3);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$N$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000'\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J1\u0010\t\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\nJ1\u0010\f\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\f\u0010\nJ\u0019\u0010\u000e\u001a\u00020\b2\b\u0010\u0003\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m34209d2 = {"com/adguard/android/ui/fragment/protection/TrackingProtectionFragment$N$a$a", "Landroid/text/TextWatcher;", "", "s", "", "start", "count", "after", "Le7/E;", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "Landroid/text/Editable;", "afterTextChanged", "(Landroid/text/Editable;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11327a implements TextWatcher {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f20772e;

                public C11327a(ConstructLEIT constructLEIT) {
                    this.f20772e = constructLEIT;
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence s10, int start, int before, int count) {
                    String string = s10 != null ? s10.toString() : null;
                    if (string == null || string.length() == 0) {
                        this.f20772e.m24367y(C7996l.f30677yC, 1);
                    } else {
                        this.f20772e.m24364v();
                    }
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence s10, int start, int count, int after) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$K */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5776K extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20754e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionFragment f20755i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5776K(String str, TrackingProtectionFragment trackingProtectionFragment) {
            super(1);
            this.f20754e = str;
            this.f20755i = trackingProtectionFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20703a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28216N, new a(this.f20754e, this.f20755i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20703a(defaultDialogPackager);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$K$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20756e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionFragment f20757i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, TrackingProtectionFragment trackingProtectionFragment) {
                super(1);
                this.f20756e = str;
                this.f20757i = trackingProtectionFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m20706d(String currentValue, final TrackingProtectionFragment this$0, View view, final Dialog dialog) {
                ConstructEditText editTextView;
                Intrinsics3.m34267g(currentValue, "$currentValue");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                final ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(currentValue);
                } else {
                    constructLEIT = null;
                }
                if (constructLEIT != null && (editTextView = constructLEIT.getEditTextView()) != null) {
                    editTextView.addTextChangedListener(new C11325a(constructLEIT));
                }
                Button button = (Button) view.findViewById(C7990f.f27584C1);
                if (button != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: d2.l
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TrackingProtectionFragment.C5776K.a.m20707e(constructLEIT, this$0, dialog, view2);
                        }
                    });
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: e */
            public static final void m20707e(ConstructLEIT constructLEIT, TrackingProtectionFragment this$0, Dialog dialog, View view) {
                String trimmedText;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(dialog, "$dialog");
                if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                    trimmedText = "";
                }
                if ((!StringsJVM.m8997y(trimmedText)) && !TrackingProtectionFragment.f20711s.matcher(trimmedText).matches()) {
                    if (constructLEIT != null) {
                        constructLEIT.m24367y(C7996l.f28806GC, 1);
                    }
                } else {
                    this$0.m20679d0().m5495m(trimmedText);
                    dialog.dismiss();
                    View view2 = this$0.getView();
                    if (view2 == null) {
                        return;
                    }
                    ((Snack) ((Snack) new Snack(view2).m14362r(C7996l.f28890IB)).m14356k(-1)).m14369y();
                }
            }

            /* JADX INFO: renamed from: c */
            public final void m20708c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final String str = this.f20756e;
                final TrackingProtectionFragment trackingProtectionFragment = this.f20757i;
                customView.m1806a(new ViewConfiguration() { // from class: d2.k
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        TrackingProtectionFragment.C5776K.a.m20706d(str, trackingProtectionFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m20708c(viewConfiguration3);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$K$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextView.kt */
            @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011¸\u0006\u0000"}, m34209d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11325a implements TextWatcher {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f20758e;

                public C11325a(ConstructLEIT constructLEIT) {
                    this.f20758e = constructLEIT;
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                    String trimmedText = this.f20758e.getTrimmedText();
                    if (trimmedText == null || StringsJVM.m8997y(trimmedText) || TrackingProtectionFragment.f20711s.matcher(trimmedText).matches()) {
                        this.f20758e.m24364v();
                    } else {
                        this.f20758e.m24367y(C7996l.f28806GC, 1);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M */
    /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC4/b;", "Le7/E;", "a", "(LC4/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5778M extends Lambda implements Function1<DefaultDialogPackager, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20763e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TrackingProtectionFragment f20764i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5778M(String str, TrackingProtectionFragment trackingProtectionFragment) {
            super(1);
            this.f20763e = str;
            this.f20764i = trackingProtectionFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m20715a(DefaultDialogPackager defaultDialog) {
            Intrinsics3.m34267g(defaultDialog, "$this$defaultDialog");
            defaultDialog.m1298C(C7991g.f28228P, new a(this.f20763e, this.f20764i));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(DefaultDialogPackager defaultDialogPackager) {
            m20715a(defaultDialogPackager);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a */
        /* JADX INFO: compiled from: TrackingProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LD4/s;", "Ly4/b;", "Le7/E;", "c", "(LD4/s;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<ViewConfiguration3<Dialog>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ String f20765e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ TrackingProtectionFragment f20766i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(String str, TrackingProtectionFragment trackingProtectionFragment) {
                super(1);
                this.f20765e = str;
                this.f20766i = trackingProtectionFragment;
            }

            /* JADX INFO: renamed from: d */
            public static final void m20718d(String currentValue, final TrackingProtectionFragment this$0, View view, final Dialog dialog) {
                ConstructEditText editTextView;
                Intrinsics3.m34267g(currentValue, "$currentValue");
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(view, "view");
                Intrinsics3.m34267g(dialog, "dialog");
                final ConstructLEIT constructLEIT = (ConstructLEIT) view.findViewById(C7990f.f27888d6);
                if (constructLEIT != null) {
                    constructLEIT.setText(currentValue);
                } else {
                    constructLEIT = null;
                }
                if (constructLEIT != null && (editTextView = constructLEIT.getEditTextView()) != null) {
                    editTextView.addTextChangedListener(new C11326a(constructLEIT));
                }
                Button button = (Button) view.findViewById(C7990f.f27584C1);
                if (button != null) {
                    button.setOnClickListener(new View.OnClickListener() { // from class: d2.p
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view2) {
                            TrackingProtectionFragment.C5778M.a.m20719e(constructLEIT, this$0, dialog, view2);
                        }
                    });
                }
            }

            /* JADX INFO: Access modifiers changed from: private */
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: e */
            public static final void m20719e(ConstructLEIT constructLEIT, TrackingProtectionFragment this$0, Dialog dialog, View view) {
                String trimmedText;
                Intrinsics3.m34267g(this$0, "this$0");
                Intrinsics3.m34267g(dialog, "$dialog");
                if (constructLEIT == null || (trimmedText = constructLEIT.getTrimmedText()) == null) {
                    trimmedText = "";
                }
                if ((!StringsJVM.m8997y(trimmedText)) && !NetworkerCommonPart.m3784d(C0661e.f2609n, trimmedText, false, 2, null)) {
                    if (constructLEIT != null) {
                        constructLEIT.m24367y(C7996l.f29227QC, 1);
                        return;
                    }
                    return;
                }
                TrackingProtectionViewModel trackingProtectionViewModelM20679d0 = this$0.m20679d0();
                if (!(!StringsJVM.m8997y(trimmedText))) {
                    trimmedText = null;
                }
                trackingProtectionViewModelM20679d0.m5494l(trimmedText);
                dialog.dismiss();
                View view2 = this$0.getView();
                if (view2 == null) {
                    return;
                }
                ((Snack) ((Snack) new Snack(view2).m14362r(C7996l.f28890IB)).m14356k(-1)).m14369y();
            }

            /* JADX INFO: renamed from: c */
            public final void m20720c(ViewConfiguration3<Dialog> customView) {
                Intrinsics3.m34267g(customView, "$this$customView");
                final String str = this.f20765e;
                final TrackingProtectionFragment trackingProtectionFragment = this.f20766i;
                customView.m1806a(new ViewConfiguration() { // from class: d2.o
                    @Override // p035D4.ViewConfiguration
                    /* JADX INFO: renamed from: a */
                    public final void mo1778a(View view, DialogInterface dialogInterface) {
                        TrackingProtectionFragment.C5778M.a.m20718d(str, trackingProtectionFragment, view, (Dialog) dialogInterface);
                    }
                });
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ViewConfiguration3<Dialog> viewConfiguration3) {
                m20720c(viewConfiguration3);
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.TrackingProtectionFragment$M$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: TextView.kt */
            @Metadata(m34208d1 = {"\u0000%\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0000\n\u0002\u0010\b\n\u0002\b\b*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J1\u0010\r\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u000e¨\u0006\u0011¸\u0006\u0000"}, m34209d2 = {"androidx/core/widget/TextViewKt$addTextChangedListener$textWatcher$1", "Landroid/text/TextWatcher;", "Landroid/text/Editable;", "s", "Le7/E;", "afterTextChanged", "(Landroid/text/Editable;)V", "", "text", "", "start", "count", "after", "beforeTextChanged", "(Ljava/lang/CharSequence;III)V", "before", "onTextChanged", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11326a implements TextWatcher {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ConstructLEIT f20767e;

                public C11326a(ConstructLEIT constructLEIT) {
                    this.f20767e = constructLEIT;
                }

                @Override // android.text.TextWatcher
                public void afterTextChanged(Editable s10) {
                    String trimmedText = this.f20767e.getTrimmedText();
                    if (trimmedText == null || StringsJVM.m8997y(trimmedText) || NetworkerCommonPart.m3784d(C0661e.f2609n, trimmedText, false, 2, null)) {
                        this.f20767e.m24364v();
                    } else {
                        this.f20767e.m24367y(C7996l.f29227QC, 1);
                    }
                }

                @Override // android.text.TextWatcher
                public void beforeTextChanged(CharSequence text, int start, int count, int after) {
                }

                @Override // android.text.TextWatcher
                public void onTextChanged(CharSequence text, int start, int before, int count) {
                }
            }
        }
    }
}
