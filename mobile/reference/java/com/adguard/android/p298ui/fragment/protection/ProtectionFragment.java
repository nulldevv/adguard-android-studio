package com.adguard.android.p298ui.fragment.protection;

import android.content.Context;
import android.os.Bundle;
import android.text.Spanned;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.AttrRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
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
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.p298ui.activity.PrivateBrowserActivity;
import com.adguard.android.p298ui.activity.PromoActivity;
import com.adguard.android.p298ui.fragment.protection.ProtectionFragment;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.collapsing.CollapsingView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITIDI;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p026C5.C0280c;
import p096J5.StateBox;
import p096J5.StateBoxBuilder;
import p225W4.ShadowExtensions2;
import p225W4.VisibilityExtensions;
import p255Z4.NavigationFragment;
import p255Z4.NavigationTelemetryTrackingFragment;
import p278b2.AdGuardVPNIntegrationSupport;
import p315e.C7986b;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p319e3.IntegrationInfo;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p334f7.Iterables2;
import p334f7.MapsJVM;
import p343g5.Navigation2;
import p343g5.RealTimeLiveData;
import p354h5.Animation;
import p376j5.CustomizableLinkMovementMethod;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p442p5.EndImage;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p495u3.DataHashable;
import p506v3.DI;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p538y3.ColorExtensions;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.ProtectionViewModel;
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

/* JADX INFO: compiled from: ProtectionFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0002bcB\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001f\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\n*\u00020\rH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0013\u0010\u0014\u001a\u00020\n*\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J+\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J+\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015H\u0002¢\u0006\u0004\b\u001a\u0010\u0019J3\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u0015*\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00170\u00152\u0006\u0010\u001b\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\n*\u00020\rH\u0002¢\u0006\u0004\b\u001e\u0010\u0012J\u001b\u0010 \u001a\u00020\n*\u00020\r2\u0006\u0010\u001f\u001a\u00020\u0006H\u0002¢\u0006\u0004\b \u0010!J-\u0010(\u001a\u0004\u0018\u00010\r2\u0006\u0010#\u001a\u00020\"2\b\u0010%\u001a\u0004\u0018\u00010$2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b(\u0010)J!\u0010*\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\r2\b\u0010'\u001a\u0004\u0018\u00010&H\u0016¢\u0006\u0004\b*\u0010+J\u000f\u0010-\u001a\u00020,H\u0016¢\u0006\u0004\b-\u0010.J\u000f\u0010/\u001a\u00020\nH\u0016¢\u0006\u0004\b/\u0010\u0005R\u001b\u00105\u001a\u0002008BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u00104R\u001b\u0010:\u001a\u0002068BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b7\u00102\u001a\u0004\b8\u00109R$\u0010>\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u0017\u0018\u00010;8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b<\u0010=R\u0018\u0010B\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b@\u0010AR\u0018\u0010D\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010AR\u0018\u0010G\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bE\u0010FR\u0018\u0010I\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bH\u0010AR\u0018\u0010K\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bJ\u0010AR\u0018\u0010M\u001a\u0004\u0018\u00010?8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010AR\u0018\u0010O\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bN\u0010FR\u0018\u0010S\u001a\u0004\u0018\u00010P8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bQ\u0010RR\u0018\u0010W\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bU\u0010VR\u0018\u0010Y\u001a\u0004\u0018\u00010T8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010VR\u0018\u0010[\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010FR\u0018\u0010]\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\\\u0010FR\u0018\u0010a\u001a\u0004\u0018\u00010^8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b_\u0010`¨\u0006d"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment;", "LZ4/m;", "LB2/a;", "Lu2/f;", "<init>", "()V", "", "usageAccessGiven", "", "privacyUrl", "Le7/E;", "X", "(ZLjava/lang/String;)V", "Landroid/view/View;", "sourceView", "Y", "(Ljava/lang/String;Landroid/view/View;)V", "Z", "(Landroid/view/View;)V", "U", "V", "LJ5/b;", "", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;", "Q", "(LJ5/b;)LJ5/b;", "O", "view", "P", "(LJ5/b;Landroid/view/View;)LJ5/b;", "W", "show", "a0", "(Landroid/view/View;Z)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "R", "()Lz/e;", "onResume", "LI2/U;", "k", "Le7/g;", "T", "()LI2/U;", "vm", "Lp0/a;", "l", "S", "()Lp0/a;", "localizationManager", "LJ5/a;", "m", "LJ5/a;", "stateBox", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "n", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "adBlocking", "o", "browsingSecurity", "p", "Landroid/view/View;", "browsingSecurityDivider", "q", "dnsModule", "r", "firewallModule", "s", "stealthMode", "t", "settingsWrapper", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "u", "Lcom/adguard/mobile/multikit/common/ui/view/AnimationView;", "preloader", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "v", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "adguardVpnIntegrationView", "w", "aboutYoutubePlayer", "x", "adguardVpnIntegrationViewDivider", "y", "protectionLevelBadge", "Landroid/widget/TextView;", "z", "Landroid/widget/TextView;", "protectionLevelBadgeSubtitle", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class ProtectionFragment extends NavigationTelemetryTrackingFragment implements RelatedToUsageAccess, RelatedToAnnoyanceFiltersConsent {

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 localizationManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public StateBox<Object, EnumC5741b> stateBox;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ConstructITDS adBlocking;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public ConstructITDS browsingSecurity;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public View browsingSecurityDivider;

    /* JADX INFO: renamed from: q, reason: from kotlin metadata */
    public ConstructITDS dnsModule;

    /* JADX INFO: renamed from: r, reason: from kotlin metadata */
    public ConstructITDS firewallModule;

    /* JADX INFO: renamed from: s, reason: from kotlin metadata */
    public ConstructITDS stealthMode;

    /* JADX INFO: renamed from: t, reason: from kotlin metadata */
    public View settingsWrapper;

    /* JADX INFO: renamed from: u, reason: from kotlin metadata */
    public AnimationView preloader;

    /* JADX INFO: renamed from: v, reason: from kotlin metadata */
    public ConstructITI adguardVpnIntegrationView;

    /* JADX INFO: renamed from: w, reason: from kotlin metadata */
    public ConstructITI aboutYoutubePlayer;

    /* JADX INFO: renamed from: x, reason: from kotlin metadata */
    public View adguardVpnIntegrationViewDivider;

    /* JADX INFO: renamed from: y, reason: from kotlin metadata */
    public View protectionLevelBadge;

    /* JADX INFO: renamed from: z, reason: from kotlin metadata */
    public TextView protectionLevelBadgeSubtitle;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0005\f\u0010\u0011\u0012\u000eB?\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\r\u001a\u0004\b\u0010\u0010\u000fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0011\u0010\u000fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\f\u0010\u000fR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u000e\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014\u0082\u0001\u0005\u0015\u0016\u0017\u0018\u0019¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;", "", "", "startIcon", "noteColor", "noteMessage", "endIcon", "Lkotlin/Function0;", "Le7/E;", "onClickListener", "<init>", "(IIIILt7/a;)V", "a", "I", "e", "()I", "b", "c", DateTokenConverter.CONVERTER_KEY, "Lt7/a;", "()Lt7/a;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$b;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$d;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC5740a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int startIcon;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final int noteColor;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final int noteMessage;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final int endIcon;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public final InterfaceC10177a<Unit> onClickListener;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$a */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$a;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;", "Lkotlin/Function0;", "Le7/E;", "showPromoDialog", "<init>", "(Lt7/a;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class a extends AbstractC5740a {

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11323a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ InterfaceC10177a<Unit> f20643e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11323a(InterfaceC10177a<Unit> interfaceC10177a) {
                    super(0);
                    this.f20643e = interfaceC10177a;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20643e.invoke();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(InterfaceC10177a<Unit> showPromoDialog) {
                super(C7989e.f27377N, C7986b.f27271E, C7996l.f30401rv, C7989e.f27437b1, new C11323a(showPromoDialog), null);
                Intrinsics3.m34267g(showPromoDialog, "showPromoDialog");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$b */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$b;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;", "Lz/e;", "currentPage", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "Le7/E;", "navigate", "<init>", "(Lz/e;Lkotlin/jvm/functions/Function2;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class b extends AbstractC5740a {

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$b$a */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<Integer, Bundle, Unit> f20644e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EventRefererPage f20645i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function2<? super Integer, ? super Bundle, Unit> function2, EventRefererPage eventRefererPage) {
                    super(0);
                    this.f20644e = function2;
                    this.f20645i = eventRefererPage;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20644e.mo40893invoke(Integer.valueOf(C7990f.f27992n0), BundleExtensions.m39803i(new Bundle(), this.f20645i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(EventRefererPage currentPage, Function2<? super Integer, ? super Bundle, Unit> navigate) {
                super(C7989e.f27377N, C7986b.f27299t, C7996l.f30444sv, C7989e.f27476j0, new a(navigate, currentPage), null);
                Intrinsics3.m34267g(currentPage, "currentPage");
                Intrinsics3.m34267g(navigate, "navigate");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$c */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$c;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;", "Lz/e;", "currentPage", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "Le7/E;", "navigate", "<init>", "(Lz/e;Lkotlin/jvm/functions/Function2;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class c extends AbstractC5740a {

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$c$a */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<Integer, Bundle, Unit> f20646e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EventRefererPage f20647i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function2<? super Integer, ? super Bundle, Unit> function2, EventRefererPage eventRefererPage) {
                    super(0);
                    this.f20646e = function2;
                    this.f20647i = eventRefererPage;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20646e.mo40893invoke(Integer.valueOf(C7990f.f27992n0), BundleExtensions.m39803i(new Bundle(), this.f20647i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(EventRefererPage currentPage, Function2<? super Integer, ? super Bundle, Unit> navigate) {
                super(C7989e.f27382O, C7986b.f27299t, C7996l.f30487tv, C7989e.f27476j0, new a(navigate, currentPage), null);
                Intrinsics3.m34267g(currentPage, "currentPage");
                Intrinsics3.m34267g(navigate, "navigate");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$d */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$d;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;", "Lz/e;", "currentPage", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "Le7/E;", "navigate", "<init>", "(Lz/e;Lkotlin/jvm/functions/Function2;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class d extends AbstractC5740a {

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$d$a */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<Integer, Bundle, Unit> f20648e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EventRefererPage f20649i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function2<? super Integer, ? super Bundle, Unit> function2, EventRefererPage eventRefererPage) {
                    super(0);
                    this.f20648e = function2;
                    this.f20649i = eventRefererPage;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20648e.mo40893invoke(Integer.valueOf(C7990f.f27992n0), BundleExtensions.m39803i(new Bundle(), this.f20649i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(EventRefererPage currentPage, Function2<? super Integer, ? super Bundle, Unit> navigate) {
                super(C7989e.f27377N, C7986b.f27271E, C7996l.f30530uv, C7989e.f27476j0, new a(navigate, currentPage), null);
                Intrinsics3.m34267g(currentPage, "currentPage");
                Intrinsics3.m34267g(navigate, "navigate");
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u001a\u0010\b\u001a\u0016\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0004\u0012\u00020\u00070\u0004¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a$e;", "Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$a;", "Lz/e;", "currentPage", "Lkotlin/Function2;", "", "Landroid/os/Bundle;", "Le7/E;", "navigate", "<init>", "(Lz/e;Lkotlin/jvm/functions/Function2;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final class e extends AbstractC5740a {

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$a$e$a */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Function2<Integer, Bundle, Unit> f20650e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ EventRefererPage f20651i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(Function2<? super Integer, ? super Bundle, Unit> function2, EventRefererPage eventRefererPage) {
                    super(0);
                    this.f20650e = function2;
                    this.f20651i = eventRefererPage;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20650e.mo40893invoke(Integer.valueOf(C7990f.f27992n0), BundleExtensions.m39803i(new Bundle(), this.f20651i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(EventRefererPage currentPage, Function2<? super Integer, ? super Bundle, Unit> navigate) {
                super(C7989e.f27377N, C7986b.f27271E, C7996l.f30573vv, C7989e.f27476j0, new a(navigate, currentPage), null);
                Intrinsics3.m34267g(currentPage, "currentPage");
                Intrinsics3.m34267g(navigate, "navigate");
            }
        }

        public /* synthetic */ AbstractC5740a(int i10, int i11, int i12, int i13, InterfaceC10177a interfaceC10177a, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10, i11, i12, i13, interfaceC10177a);
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final int getEndIcon() {
            return this.endIcon;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final int getNoteColor() {
            return this.noteColor;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final int getNoteMessage() {
            return this.noteMessage;
        }

        /* JADX INFO: renamed from: d */
        public final InterfaceC10177a<Unit> m20619d() {
            return this.onClickListener;
        }

        /* JADX INFO: renamed from: e, reason: from getter */
        public final int getStartIcon() {
            return this.startIcon;
        }

        public AbstractC5740a(@DrawableRes int i10, @AttrRes int i11, @StringRes int i12, @DrawableRes int i13, InterfaceC10177a<Unit> interfaceC10177a) {
            this.startIcon = i10;
            this.noteColor = i11;
            this.noteMessage = i12;
            this.endIcon = i13;
            this.onClickListener = interfaceC10177a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$b */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0007\b\u0082\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004R\u0014\u0010\b\u001a\u00020\u00058VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/ProtectionFragment$b;", "", "Lu3/c;", "<init>", "(Ljava/lang/String;I)V", "", "getDataHash", "()J", "dataHash", "Waiting", "FullFunctionalityAvailable", "FullFunctionalityUnavailable", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC5741b implements DataHashable {
        Waiting,
        FullFunctionalityAvailable,
        FullFunctionalityUnavailable;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC5741b> getEntries() {
            return $ENTRIES;
        }

        public long getDataHash() {
            return ordinal();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$c */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5742c extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$c$a */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20653e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProtectionFragment protectionFragment) {
                super(1);
                this.f20653e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20621a(boolean z9) {
                this.f20653e.m20611T().m5235D(z9);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20621a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$c$b */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20654e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ProtectionFragment protectionFragment) {
                super(1);
                this.f20654e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20622a(boolean z9) {
                this.f20654e.m20611T().m5232A(z9);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20622a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$c$c */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20655e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ProtectionFragment protectionFragment) {
                super(0);
                this.f20655e = protectionFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f20655e.preloader;
                if (animationView != null) {
                    animationView.m24171e();
                }
                View view = this.f20655e.settingsWrapper;
                if (view != null) {
                    VisibilityExtensions.m13036c(view);
                }
            }
        }

        public C5742c() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            ConstructITDS constructITDS = ProtectionFragment.this.stealthMode;
            if (constructITDS != null) {
                constructITDS.setMiddleNote((String) null);
            }
            ConstructITDS constructITDS2 = ProtectionFragment.this.stealthMode;
            if (constructITDS2 != null) {
                constructITDS2.m24276u(ProtectionFragment.this.m20611T().m5243s(), new a(ProtectionFragment.this));
            }
            ConstructITDS constructITDS3 = ProtectionFragment.this.browsingSecurity;
            if (constructITDS3 != null) {
                constructITDS3.setMiddleNote((String) null);
            }
            ConstructITDS constructITDS4 = ProtectionFragment.this.browsingSecurity;
            if (constructITDS4 != null) {
                constructITDS4.m24276u(ProtectionFragment.this.m20611T().m5239o(), new b(ProtectionFragment.this));
            }
            Animation.f32811a.m29574o(new View[]{ProtectionFragment.this.preloader}, true, new View[]{ProtectionFragment.this.settingsWrapper}, true, new c(ProtectionFragment.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$d */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5743d extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f20656e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionFragment f20657i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$d$a */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructITDS f20658e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ProtectionFragment f20659i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ConstructITDS constructITDS, ProtectionFragment protectionFragment) {
                super(1);
                this.f20658e = constructITDS;
                this.f20659i = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20623a(boolean z9) {
                this.f20658e.setCheckedQuietly(false);
                Navigation2.m29032x(Navigation2.f32346a, this.f20658e.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f20659i.mo9433c()), null, null, 0, 56, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20623a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$d$b */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ConstructITDS f20660e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ProtectionFragment f20661i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ConstructITDS constructITDS, ProtectionFragment protectionFragment) {
                super(1);
                this.f20660e = constructITDS;
                this.f20661i = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20624a(boolean z9) {
                this.f20660e.setCheckedQuietly(false);
                Navigation2.m29032x(Navigation2.f32346a, this.f20660e.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f20661i.mo9433c()), null, null, 0, 56, null);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20624a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$d$c */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20662e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ProtectionFragment protectionFragment) {
                super(0);
                this.f20662e = protectionFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f20662e.preloader;
                if (animationView != null) {
                    animationView.m24171e();
                }
                View view = this.f20662e.settingsWrapper;
                if (view != null) {
                    VisibilityExtensions.m13036c(view);
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$d$d */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20663e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f20664i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ProtectionFragment protectionFragment, View view) {
                super(0);
                this.f20663e = protectionFragment;
                this.f20664i = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                this.f20663e.m20611T().m7880a(EventName2.PurchaseClick, this.f20663e.mo9433c());
                Navigation2.m29032x(Navigation2.f32346a, this.f20664i.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), this.f20663e.mo9433c()), null, null, 0, 56, null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5743d(View view, ProtectionFragment protectionFragment) {
            super(1);
            this.f20656e = view;
            this.f20657i = protectionFragment;
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Context context = this.f20656e.getContext();
            Intrinsics3.m34266f(context, "getContext(...)");
            String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
            d dVar = new d(this.f20657i, this.f20656e);
            CustomizableLinkMovementMethod customizableLinkMovementMethod = new CustomizableLinkMovementMethod(this.f20656e, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", dVar)});
            CustomizableLinkMovementMethod customizableLinkMovementMethod2 = new CustomizableLinkMovementMethod(this.f20656e, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", dVar)});
            Context context2 = this.f20656e.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            int i10 = C7996l.f29596Z3;
            Spanned spannedFromHtml = i10 == 0 ? null : HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[]{strM40367c, "showPromoActivity"}, 2)), 63);
            ConstructITDS constructITDS = this.f20657i.stealthMode;
            if (constructITDS != null) {
                ProtectionFragment protectionFragment = this.f20657i;
                constructITDS.setMiddleNote(spannedFromHtml);
                constructITDS.setMiddleNoteMovementMethod(customizableLinkMovementMethod);
                constructITDS.m24276u(false, new a(constructITDS, protectionFragment));
            }
            ConstructITDS constructITDS2 = this.f20657i.browsingSecurity;
            if (constructITDS2 != null) {
                ProtectionFragment protectionFragment2 = this.f20657i;
                constructITDS2.setMiddleNote(spannedFromHtml);
                constructITDS2.setMiddleNoteMovementMethod(customizableLinkMovementMethod2);
                constructITDS2.m24276u(false, new b(constructITDS2, protectionFragment2));
            }
            Animation.f32811a.m29574o(new View[]{this.f20657i.preloader}, true, new View[]{this.f20657i.settingsWrapper}, true, new c(this.f20657i));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$e */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "invoke", "(Ljava/lang/Object;)V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5744e extends Lambda implements Function1<Object, Unit> {

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$e$a */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20666e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProtectionFragment protectionFragment) {
                super(0);
                this.f20666e = protectionFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                AnimationView animationView = this.f20666e.preloader;
                if (animationView != null) {
                    animationView.m24170d();
                }
                View view = this.f20666e.settingsWrapper;
                if (view != null) {
                    VisibilityExtensions.m13034a(view, true);
                }
            }
        }

        public C5744e() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            invoke2(obj);
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(Object it) {
            Intrinsics3.m34267g(it, "it");
            Animation.f32811a.m29574o(new View[]{ProtectionFragment.this.settingsWrapper}, true, new View[]{ProtectionFragment.this.preloader}, true, new a(ProtectionFragment.this));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$f */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5745f extends Lambda implements Function1<Bundle, Unit> {
        public C5745f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20625a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, ProtectionFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m20625a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$g */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5746g extends Lambda implements Function1<Boolean, Unit> {
        public C5746g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20626a(boolean z9) {
            ProtectionFragment.this.m20611T().m5233B(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20626a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$h */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5747h extends Lambda implements Function1<Bundle, Unit> {
        public C5747h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20627a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, ProtectionFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m20627a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$i */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/U$c;", "effect", "Le7/E;", "a", "(LI2/U$c;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5748i extends Lambda implements Function1<ProtectionViewModel.c, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ View f20670e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5748i(View view) {
            super(1);
            this.f20670e = view;
        }

        /* JADX INFO: renamed from: a */
        public final void m20628a(ProtectionViewModel.c effect) {
            Intrinsics3.m34267g(effect, "effect");
            if (effect instanceof ProtectionViewModel.c.RedirectToMarket) {
                Navigation2 navigation2 = Navigation2.f32346a;
                Context context = this.f20670e.getContext();
                Intrinsics3.m34266f(context, "getContext(...)");
                ProtectionViewModel.c.RedirectToMarket redirectToMarket = (ProtectionViewModel.c.RedirectToMarket) effect;
                navigation2.m29034C(context, redirectToMarket.getPackageName(), redirectToMarket.getFallback());
                return;
            }
            if (effect instanceof ProtectionViewModel.c.RedirectToWebSite) {
                Navigation2 navigation3 = Navigation2.f32346a;
                Context context2 = this.f20670e.getContext();
                Intrinsics3.m34266f(context2, "getContext(...)");
                Navigation2.m29027F(navigation3, context2, ((ProtectionViewModel.c.RedirectToWebSite) effect).getUrl(), null, false, 12, null);
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProtectionViewModel.c cVar) {
            m20628a(cVar);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LI2/U$b;", "configuration", "Le7/E;", "c", "(LI2/U$b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5749j extends Lambda implements Function1<ProtectionViewModel.Configuration, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20672i;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$a */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20673e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(ProtectionFragment protectionFragment) {
                super(1);
                this.f20673e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20634a(Bundle initNavDestination) {
                Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
                BundleExtensions.m39803i(initNavDestination, this.f20673e.mo9433c());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                m20634a(bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$b */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "checked", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Boolean, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionViewModel.Configuration f20674e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ ProtectionFragment f20675i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ ConstructITDS f20676j;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$b$a */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ProtectionFragment f20677e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ ProtectionViewModel.Configuration f20678i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ProtectionFragment protectionFragment, ProtectionViewModel.Configuration configuration) {
                    super(0);
                    this.f20677e = protectionFragment;
                    this.f20678i = configuration;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ProtectionViewModel protectionViewModelM20611T = this.f20677e.m20611T();
                    List<FilterWithMeta> listM5252b = this.f20678i.m5252b();
                    ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM5252b, 10));
                    Iterator<T> it = listM5252b.iterator();
                    while (it.hasNext()) {
                        arrayList.add(Integer.valueOf(((FilterWithMeta) it.next()).m37226b()));
                    }
                    protectionViewModelM20611T.m5250z(arrayList);
                    this.f20677e.m20611T().m5249y(true);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(ProtectionViewModel.Configuration configuration, ProtectionFragment protectionFragment, ConstructITDS constructITDS) {
                super(1);
                this.f20674e = configuration;
                this.f20675i = protectionFragment;
                this.f20676j = constructITDS;
            }

            /* JADX INFO: renamed from: a */
            public final void m20635a(boolean z9) {
                if (!z9 || this.f20674e.m5252b().isEmpty()) {
                    this.f20675i.m20611T().m5249y(z9);
                } else {
                    ProtectionFragment protectionFragment = this.f20675i;
                    RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(protectionFragment, new C0280c(protectionFragment.getActivity()), this.f20674e.m5252b(), this.f20674e.getFilterPolicy(), this.f20675i.m20602S(), this.f20676j, (64 & 32) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.a.f40148e : null, (64 & 64) != 0 ? RelatedToAnnoyanceFiltersConsentExtensions4.b.f40149e : null, new a(this.f20675i, this.f20674e));
                }
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
                m20635a(bool.booleanValue());
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$c */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20679e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public c(ProtectionFragment protectionFragment) {
                super(1);
                this.f20679e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20636a(Bundle initNavDestination) {
                Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
                BundleExtensions.m39803i(initNavDestination, this.f20679e.mo9433c());
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
                m20636a(bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$d */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20680e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public d(ProtectionFragment protectionFragment) {
                super(0);
                this.f20680e = protectionFragment;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Navigation2.m29032x(Navigation2.f32346a, this.f20680e.getActivity(), PrivateBrowserActivity.class, BundleExtensions.m39803i(new Bundle(), this.f20680e.mo9433c()), null, null, 524288, 24, null);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$e */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "id", "Landroid/os/Bundle;", "bundle", "Le7/E;", "a", "(ILandroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class e extends Lambda implements Function2<Integer, Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20681e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public e(ProtectionFragment protectionFragment) {
                super(2);
                this.f20681e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20637a(int i10, Bundle bundle) {
                this.f20681e.m14045o(i10, bundle);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
                m20637a(num.intValue(), bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$f */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "id", "Landroid/os/Bundle;", "bundle", "Le7/E;", "a", "(ILandroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class f extends Lambda implements Function2<Integer, Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20682e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public f(ProtectionFragment protectionFragment) {
                super(2);
                this.f20682e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20638a(int i10, Bundle bundle) {
                this.f20682e.m14045o(i10, bundle);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
                m20638a(num.intValue(), bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class g extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20683e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ View f20684i;

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g$a */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ ProtectionFragment f20685e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(ProtectionFragment protectionFragment) {
                    super(0);
                    this.f20685e = protectionFragment;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    this.f20685e.m20611T().m7881b(EventRefererPage.DoubleUpProtectionVpnDialog, this.f20685e.mo9433c());
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$g$b */
            /* JADX INFO: compiled from: ProtectionFragment.kt */
            @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
            public /* synthetic */ class b extends FunctionReferenceImpl implements InterfaceC10177a<Unit> {
                public b(Object obj) {
                    super(0, obj, ProtectionViewModel.class, "onInstallAdGuardVpnConfirmed", "onInstallAdGuardVpnConfirmed()V", 0);
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    ((ProtectionViewModel) this.receiver).m5245u();
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public g(ProtectionFragment protectionFragment, View view) {
                super(0);
                this.f20683e = protectionFragment;
                this.f20684i = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                FragmentActivity activity = this.f20683e.getActivity();
                if (activity != null) {
                    AdGuardVPNIntegrationSupport.f13745a.m15247c(activity, this.f20684i, new a(this.f20683e), new b(this.f20683e.m20611T()));
                }
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$h */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "id", "Landroid/os/Bundle;", "bundle", "Le7/E;", "a", "(ILandroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class h extends Lambda implements Function2<Integer, Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20686e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public h(ProtectionFragment protectionFragment) {
                super(2);
                this.f20686e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20639a(int i10, Bundle bundle) {
                this.f20686e.m14045o(i10, bundle);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
                m20639a(num.intValue(), bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$i */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "id", "Landroid/os/Bundle;", "bundle", "Le7/E;", "a", "(ILandroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class i extends Lambda implements Function2<Integer, Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20687e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public i(ProtectionFragment protectionFragment) {
                super(2);
                this.f20687e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20640a(int i10, Bundle bundle) {
                this.f20687e.m14045o(i10, bundle);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
                m20640a(num.intValue(), bundle);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$j$j */
        /* JADX INFO: compiled from: ProtectionFragment.kt */
        @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "id", "Landroid/os/Bundle;", "bundle", "Le7/E;", "a", "(ILandroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class j extends Lambda implements Function2<Integer, Bundle, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ ProtectionFragment f20688e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public j(ProtectionFragment protectionFragment) {
                super(2);
                this.f20688e = protectionFragment;
            }

            /* JADX INFO: renamed from: a */
            public final void m20641a(int i10, Bundle bundle) {
                this.f20688e.m14045o(i10, bundle);
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(Integer num, Bundle bundle) {
                m20641a(num.intValue(), bundle);
                return Unit.f31232a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5749j(View view) {
            super(1);
            this.f20672i = view;
        }

        /* JADX INFO: renamed from: d */
        public static final void m20631d(AbstractC5740a integrationViewConfiguration, View view) {
            Intrinsics3.m34267g(integrationViewConfiguration, "$integrationViewConfiguration");
            integrationViewConfiguration.m20619d().invoke();
        }

        /* JADX INFO: renamed from: e */
        public static final void m20632e(ProtectionFragment this$0, View view) {
            Intrinsics3.m34267g(this$0, "this$0");
            this$0.m14045o(C7990f.f28047s0, BundleExtensions.m39803i(new Bundle(), this$0.mo9433c()));
        }

        /* JADX INFO: renamed from: c */
        public final void m20633c(ProtectionViewModel.Configuration configuration) {
            final AbstractC5740a dVar;
            Intrinsics3.m34267g(configuration, "configuration");
            IntegrationInfo integrationInfo = configuration.getIntegrationInfo();
            if ((integrationInfo instanceof IntegrationInfo.f) || (integrationInfo instanceof IntegrationInfo.g) || (integrationInfo instanceof IntegrationInfo.b)) {
                dVar = new AbstractC5740a.d(ProtectionFragment.this.mo9433c(), new e(ProtectionFragment.this));
            } else if ((integrationInfo instanceof IntegrationInfo.e) || (integrationInfo instanceof IntegrationInfo.h)) {
                dVar = new AbstractC5740a.e(ProtectionFragment.this.mo9433c(), new f(ProtectionFragment.this));
            } else if (integrationInfo instanceof IntegrationInfo.a) {
                dVar = new AbstractC5740a.a(new g(ProtectionFragment.this, this.f20672i));
            } else if (integrationInfo instanceof IntegrationInfo.c) {
                dVar = new AbstractC5740a.b(ProtectionFragment.this.mo9433c(), new h(ProtectionFragment.this));
            } else if (integrationInfo instanceof IntegrationInfo.d) {
                dVar = new AbstractC5740a.c(ProtectionFragment.this.mo9433c(), new i(ProtectionFragment.this));
            } else {
                if (!(integrationInfo instanceof IntegrationInfo.i)) {
                    throw new NoWhenBranchMatchedException();
                }
                dVar = new AbstractC5740a.e(ProtectionFragment.this.mo9433c(), new j(ProtectionFragment.this));
            }
            if (configuration.getSecurityRelatedFeaturesAllowed()) {
                ConstructITDS constructITDS = ProtectionFragment.this.browsingSecurity;
                if (constructITDS != null) {
                    VisibilityExtensions.m13036c(constructITDS);
                }
                View view = ProtectionFragment.this.browsingSecurityDivider;
                if (view != null) {
                    VisibilityExtensions.m13036c(view);
                }
            } else {
                ConstructITDS constructITDS2 = ProtectionFragment.this.browsingSecurity;
                if (constructITDS2 != null) {
                    VisibilityExtensions.m13035b(constructITDS2, false, 1, null);
                }
                View view2 = ProtectionFragment.this.browsingSecurityDivider;
                if (view2 != null) {
                    VisibilityExtensions.m13035b(view2, false, 1, null);
                }
            }
            if (configuration.getAdGuardVpnPromotionAllowed()) {
                ConstructITI constructITI = ProtectionFragment.this.adguardVpnIntegrationView;
                if (constructITI != null) {
                    StartImage.a.m37260a(constructITI, dVar.getStartIcon(), false, 2, null);
                    EndImage.a.m37252a(constructITI, dVar.getEndIcon(), false, 2, null);
                    constructITI.setMiddleNote(dVar.getNoteMessage());
                    constructITI.setMiddleNoteColorByAttr(dVar.getNoteColor());
                    constructITI.setOnClickListener(new View.OnClickListener() { // from class: d2.b
                        @Override // android.view.View.OnClickListener
                        public final void onClick(View view3) {
                            ProtectionFragment.C5749j.m20631d(dVar, view3);
                        }
                    });
                }
                View view3 = ProtectionFragment.this.adguardVpnIntegrationViewDivider;
                if (view3 != null) {
                    view3.setVisibility(0);
                }
            } else {
                ConstructITI constructITI2 = ProtectionFragment.this.adguardVpnIntegrationView;
                if (constructITI2 != null) {
                    constructITI2.setVisibility(8);
                }
                View view4 = ProtectionFragment.this.adguardVpnIntegrationViewDivider;
                if (view4 != null) {
                    view4.setVisibility(8);
                }
            }
            EnumC5741b enumC5741b = configuration.getFullFunctionalityAvailable() ? EnumC5741b.FullFunctionalityAvailable : EnumC5741b.FullFunctionalityUnavailable;
            StateBox stateBox = ProtectionFragment.this.stateBox;
            if (stateBox != null) {
                stateBox.m6853a(enumC5741b);
            }
            ProtectionFragment.this.m20615a0(this.f20672i, configuration.getShowProtectionLevelBadge());
            ProtectionFragment protectionFragment = ProtectionFragment.this;
            View viewM14038m = NavigationFragment.m14038m(protectionFragment, this.f20672i, C7990f.f27770T0, C7990f.f28003o0, null, new a(protectionFragment), 4, null);
            ProtectionFragment protectionFragment2 = ProtectionFragment.this;
            ConstructITDS constructITDS3 = (ConstructITDS) viewM14038m;
            constructITDS3.m24276u(protectionFragment2.m20611T().m5238n(), new b(configuration, protectionFragment2, constructITDS3));
            ProtectionFragment protectionFragment3 = ProtectionFragment.this;
            protectionFragment3.aboutYoutubePlayer = (ConstructITI) NavigationFragment.m14038m(protectionFragment3, this.f20672i, C7990f.f27846a, C7990f.f27970l0, null, new c(protectionFragment3), 4, null);
            ConstructITI constructITI3 = ProtectionFragment.this.aboutYoutubePlayer;
            if (constructITI3 != null) {
                constructITI3.setVisibility(configuration.getDisableYoutubePlayer() ? 8 : 0);
            }
            ConstructITIDI constructITIDI = (ConstructITIDI) this.f20672i.findViewById(C7990f.f28098w7);
            constructITIDI.setEndIconClickListener(new d(ProtectionFragment.this));
            final ProtectionFragment protectionFragment4 = ProtectionFragment.this;
            constructITIDI.setOnClickListener(new View.OnClickListener() { // from class: d2.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view5) {
                    ProtectionFragment.C5749j.m20632e(protectionFragment4, view5);
                }
            });
            ProtectionFragment.this.m20614X(configuration.getUsageAccessGiven(), configuration.getPrivacyUrl());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ProtectionViewModel.Configuration configuration) {
            m20633c(configuration);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$k */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5750k extends Lambda implements Function1<Bundle, Unit> {
        public C5750k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20642a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, ProtectionFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m20642a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$l */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5751l extends Lambda implements Function1<Boolean, Unit> {
        public C5751l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20643a(boolean z9) {
            ProtectionFragment.this.m20611T().m5248x(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20643a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$m */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5752m extends Lambda implements Function1<Bundle, Unit> {
        public C5752m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20644a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, ProtectionFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m20644a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$n */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5753n extends Lambda implements Function1<Bundle, Unit> {
        public C5753n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20645a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, ProtectionFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m20645a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$o */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C5754o implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f20693a;

        public C5754o(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f20693a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f20693a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f20693a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$p */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5755p extends Lambda implements Function1<Boolean, Unit> {
        public C5755p() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m20646a(boolean z9) {
            ProtectionFragment.this.m20611T().m5234C(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20646a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$q */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5756q extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITDS f20695e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ProtectionFragment f20696i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ String f20697j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5756q(ConstructITDS constructITDS, ProtectionFragment protectionFragment, String str) {
            super(1);
            this.f20695e = constructITDS;
            this.f20696i = protectionFragment;
            this.f20697j = str;
        }

        /* JADX INFO: renamed from: a */
        public final void m20647a(boolean z9) {
            this.f20695e.setCheckedQuietly(false);
            this.f20696i.m20604Y(this.f20697j, this.f20695e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m20647a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$r */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5757r extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20699i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5757r(View view) {
            super(0);
            this.f20699i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionFragment.this.m20605Z(this.f20699i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$s */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5758s extends Lambda implements InterfaceC10177a<Unit> {
        public C5758s() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionFragment.this.m20611T().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, ProtectionFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$t */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5759t extends Lambda implements InterfaceC10177a<LocalizationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20701e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5759t(String str) {
            super(0);
            this.f20701e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p0.a] */
        @Override // p488t7.InterfaceC10177a
        public final LocalizationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(LocalizationManager.class), this.f20701e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$u */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5760u extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f20702e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5760u(String str) {
            super(0);
            this.f20702e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f20702e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5761v extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f20703e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5761v(Fragment fragment) {
            super(0);
            this.f20703e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f20703e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5762w extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20704e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5762w(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f20704e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f20704e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5763x extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f20705e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5763x(Lazy5 lazy5) {
            super(0);
            this.f20705e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f20705e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5764y extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f20706e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f20707i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5764y(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f20706e = interfaceC10177a;
            this.f20707i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f20706e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f20707i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.ProtectionFragment$z */
    /* JADX INFO: compiled from: ProtectionFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C5765z extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f20709i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C5765z(View view) {
            super(0);
            this.f20709i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            ProtectionFragment.this.m20611T().m7880a(EventName2.AbFullVersionClick, EventRefererPage.ProtectionScreen);
            Navigation2.m29032x(Navigation2.f32346a, this.f20709i.getContext(), PromoActivity.class, BundleExtensions.m39803i(new Bundle(), ProtectionFragment.this.mo9433c()), null, null, 0, 56, null);
        }
    }

    public ProtectionFragment() {
        C5760u c5760u = new C5760u(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C5762w(new C5761v(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(ProtectionViewModel.class), new C5763x(lazy5M27661a), new C5764y(null, lazy5M27661a), c5760u);
        DI di = DI.f41138a;
        this.localizationManager = LazyJVM.m27662b(new C5759t(null));
    }

    /* JADX INFO: renamed from: O */
    private final StateBoxBuilder<Object, EnumC5741b> m20600O(StateBoxBuilder<Object, EnumC5741b> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC5741b.FullFunctionalityAvailable, new C5742c());
    }

    /* JADX INFO: renamed from: Q */
    private final StateBoxBuilder<Object, EnumC5741b> m20601Q(StateBoxBuilder<Object, EnumC5741b> stateBoxBuilder) {
        return stateBoxBuilder.m6856a(EnumC5741b.Waiting, new C5744e());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final LocalizationManager m20602S() {
        return (LocalizationManager) this.localizationManager.getValue();
    }

    /* JADX INFO: renamed from: W */
    private final void m20603W(View view) {
        RealTimeLiveData<ProtectionViewModel.c> realTimeLiveDataM5244t = m20611T().m5244t();
        LifecycleOwner viewLifecycleOwner = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5244t.observe(viewLifecycleOwner, new C5754o(new C5748i(view)));
        RealTimeLiveData<ProtectionViewModel.Configuration> realTimeLiveDataM5240p = m20611T().m5240p();
        LifecycleOwner viewLifecycleOwner2 = getViewLifecycleOwner();
        Intrinsics3.m34266f(viewLifecycleOwner2, "getViewLifecycleOwner(...)");
        realTimeLiveDataM5240p.observe(viewLifecycleOwner2, new C5754o(new C5749j(view)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Y */
    public final void m20604Y(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C5757r(sourceView), new C5758s(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: Z */
    public final void m20605Z(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, 0, 0, 0, null, 60, null);
    }

    /* JADX INFO: renamed from: P */
    public final StateBoxBuilder<Object, EnumC5741b> m20609P(StateBoxBuilder<Object, EnumC5741b> stateBoxBuilder, View view) {
        return stateBoxBuilder.m6856a(EnumC5741b.FullFunctionalityUnavailable, new C5743d(view, this));
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: R, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.ProtectionScreen;
    }

    /* JADX INFO: renamed from: T */
    public final ProtectionViewModel m20611T() {
        return (ProtectionViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: U */
    public final void m20612U(View view) {
        ConstructITDS constructITDS = (ConstructITDS) NavigationFragment.m14038m(this, view, C7990f.f27850a3, C7990f.f28036r0, null, new C5745f(), 4, null);
        constructITDS.m24276u(m20611T().m5241q(), new C5746g());
        this.dnsModule = constructITDS;
        this.firewallModule = (ConstructITDS) NavigationFragment.m14038m(this, view, C7990f.f27740Q3, C7990f.f28025q0, null, new C5747h(), 4, null);
        View viewFindViewById = view.findViewById(C7990f.f28121y8);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        ShadowExtensions2.m13025h(viewFindViewById, new View[0], null, 2, null);
    }

    /* JADX INFO: renamed from: V */
    public final void m20613V(View view) {
        this.stateBox = m20609P(m20600O(m20601Q(new StateBoxBuilder<>(new Object()))), view).m6858c(EnumC5741b.Waiting);
    }

    /* JADX INFO: renamed from: X */
    public final void m20614X(boolean usageAccessGiven, String privacyUrl) {
        if (usageAccessGiven) {
            ConstructITDS constructITDS = this.firewallModule;
            if (constructITDS != null) {
                constructITDS.setMiddleNote((String) null);
                constructITDS.m24276u(m20611T().m5242r(), new C5755p());
                return;
            }
            return;
        }
        ConstructITDS constructITDS2 = this.firewallModule;
        if (constructITDS2 != null) {
            constructITDS2.setMiddleNote(C7996l.f30358qv);
            constructITDS2.m24276u(false, new C5756q(constructITDS2, this, privacyUrl));
        }
    }

    /* JADX INFO: renamed from: a0 */
    public final void m20615a0(View view, boolean z9) {
        if (!z9) {
            View view2 = this.protectionLevelBadge;
            if (view2 != null) {
                VisibilityExtensions.m13035b(view2, false, 1, null);
                return;
            }
            return;
        }
        Context context = view.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        String strM40367c = ColorExtensions.m40367c(ColorExtensions.m40365a(context, C7986b.f27271E), false);
        CustomizableLinkMovementMethod customizableLinkMovementMethod = new CustomizableLinkMovementMethod(view, (Tuples<String, ? extends InterfaceC10177a<Unit>>[]) new Tuples[]{Tuples3.m27680a("showPromoActivity", new C5765z(view))});
        TextView textView = this.protectionLevelBadgeSubtitle;
        if (textView != null) {
            Context context2 = view.getContext();
            Intrinsics3.m34266f(context2, "getContext(...)");
            int i10 = C7996l.f30315pv;
            textView.setText(i10 != 0 ? HtmlCompat.fromHtml(context2.getString(i10, Arrays.copyOf(new Object[]{strM40367c, "showPromoActivity"}, 2)), 63) : null);
        }
        TextView textView2 = this.protectionLevelBadgeSubtitle;
        if (textView2 != null) {
            textView2.setMovementMethod(customizableLinkMovementMethod);
        }
        View view3 = this.protectionLevelBadge;
        if (view3 != null) {
            VisibilityExtensions.m13036c(view3);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28278X1, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        m20611T().m5246v(mo9433c());
        ConstructITDS constructITDS = this.dnsModule;
        if (constructITDS != null) {
            constructITDS.setCheckedQuietly(m20611T().m5241q());
        }
    }

    @Override // p255Z4.NavigationTelemetryTrackingFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        ConstructITDS constructITDS = (ConstructITDS) NavigationFragment.m14038m(this, view, C7990f.f27616F0, C7990f.f27981m0, null, new C5750k(), 4, null);
        constructITDS.m24276u(m20611T().m5237m(), new C5751l());
        this.adBlocking = constructITDS;
        this.browsingSecurity = (ConstructITDS) NavigationFragment.m14038m(this, view, C7990f.f28125z1, C7990f.f28014p0, null, new C5752m(), 4, null);
        this.browsingSecurityDivider = view.findViewById(C7990f.f27562A1);
        this.stealthMode = (ConstructITDS) NavigationFragment.m14038m(this, view, C7990f.f27592C9, C7990f.f28058t0, null, new C5753n(), 4, null);
        this.settingsWrapper = view.findViewById(C7990f.f27612E7);
        this.adguardVpnIntegrationView = (ConstructITI) view.findViewById(C7990f.f27693M0);
        this.adguardVpnIntegrationViewDivider = view.findViewById(C7990f.f27704N0);
        this.preloader = (AnimationView) view.findViewById(C7990f.f28076u7);
        this.protectionLevelBadge = view.findViewById(C7990f.f27590C7);
        this.protectionLevelBadgeSubtitle = (TextView) view.findViewById(C7990f.f27601D7);
        CollapsingView collapsingView = (CollapsingView) view.findViewById(C7990f.f27983m2);
        CollapsingView.FadeStrategy fadeStrategy = CollapsingView.FadeStrategy.FadeInFadeOut;
        collapsingView.m24223i(MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f27972l2)))), MapsJVM.m28275e(Tuples3.m27680a(fadeStrategy, CollectionsJVM.m28616e(Integer.valueOf(C7990f.f28133z9)))));
        m20612U(view);
        m20613V(view);
        m20603W(view);
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m20611T(), null, 1, null);
    }
}
