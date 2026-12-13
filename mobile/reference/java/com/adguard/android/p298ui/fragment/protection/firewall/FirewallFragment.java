package com.adguard.android.p298ui.fragment.protection.firewall;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentViewModelLazy;
import androidx.p562lifecycle.HasDefaultViewModelProviderFactory;
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.mobile.multikit.common.p300ui.extension.FragmentExtensions;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDS;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITDSIIIII;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITI;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p008A7.KFunction;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ViewColorStrategyExtensions;
import p255Z4.NavigationFragment;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p354h5.Animation;
import p362i2.FirewallIconsState;
import p442p5.FifthBottomImage;
import p442p5.FirstBottomImage;
import p442p5.FourthBottomImage;
import p442p5.SecondBottomImage;
import p442p5.StartImage;
import p442p5.ThirdBottomImage;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p538y3.StringExtensions4;
import p544z.EventName2;
import p544z.EventRefererPage;
import p554I2.FirewallViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.AdaptedFunctionReference;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: FirewallFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000¦\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002:\u0001UB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0017\u0010\u0011\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0011\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0012\u0010\u000fJ\u0017\u0010\u0013\u001a\u00020\r2\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\u0013\u0010\u000fJ\u001f\u0010\u0018\u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010\"\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\u00162\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0004JO\u0010:\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u0002012\u0006\u00104\u001a\u0002032\u0006\u00106\u001a\u0002052\u0006\u00107\u001a\u0002032\u0006\u00109\u001a\u000208H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020\b2\u0006\u00109\u001a\u0002082\u0006\u0010=\u001a\u00020<H\u0002¢\u0006\u0004\b>\u0010?J\u001b\u0010@\u001a\u00020\b*\u0002052\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b@\u0010AJ\u001b\u0010B\u001a\u00020\b*\u0002012\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\bB\u0010CJ\u001b\u0010D\u001a\u00020\b*\u0002032\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\bD\u0010EJ\u001b\u0010F\u001a\u00020\b*\u0002032\u0006\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\bF\u0010EJ\u0019\u0010I\u001a\u00020\u0014*\b\u0012\u0004\u0012\u00020H0GH\u0002¢\u0006\u0004\bI\u0010JR\u001b\u0010P\u001a\u00020K8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010M\u001a\u0004\bN\u0010OR\u0018\u0010T\u001a\u0004\u0018\u00010Q8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010S¨\u0006V"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment;", "LP1/j;", "LB2/a;", "<init>", "()V", "LC5/b;", "LI2/F$b;", "configurationHolder", "Le7/E;", "T", "(LC5/b;)V", "Li2/j;", "firewallIconsState", "", "K", "(Li2/j;)I", "H", "L", "I", "J", "", "privacyUrl", "Landroid/view/View;", "sourceView", "V", "(Ljava/lang/String;Landroid/view/View;)V", "W", "(Landroid/view/View;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "M", "()Lz/e;", "onResume", "onDestroyView", "configuration", "Landroid/widget/TextView;", "summary", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "mainFirewallSwitch", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;", "globalRulesView", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;", "customFirewallRulesView", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;", "quickActionsView", "notificationView", "Landroid/widget/ImageView;", "firewallIcon", "U", "(LI2/F$b;Landroid/widget/TextView;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;Landroid/widget/ImageView;)V", "", "enabled", "O", "(Landroid/widget/ImageView;Z)V", "S", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITI;LI2/F$b;)V", "Q", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDSIIIII;LI2/F$b;)V", "P", "(Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITDS;LI2/F$b;)V", "R", "", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a;", "X", "(Ljava/util/List;)Ljava/lang/String;", "LI2/F;", "m", "Le7/g;", "N", "()LI2/F;", "vm", "LA2/b;", "n", "LA2/b;", "transitiveWarningHandler", "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallFragment extends BackButtonTelemetryTrackingFragment implements RelatedToUsageAccess {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$A */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6114A extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6114A(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21736a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21736a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$B */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6115B extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6115B(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21737a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21737a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$C */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6116C extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6116C(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21738a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21738a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$D */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6117D extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6117D(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21739a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21739a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$E */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6118E extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6118E(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21740a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21740a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$F */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6119F extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6119F(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21741a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21741a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$G */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6120G extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6120G(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21742a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21742a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$H */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6121H extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6121H(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21743a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21743a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$I */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6122I extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6122I(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21744a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21744a(num.intValue());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0005\t\f\r\u000e\u000fB\u0013\b\u0004\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J!\u0010\t\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u000b\u0082\u0001\u0005\u0010\u0011\u0012\u0013\u0014¨\u0006\u0015"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a;", "", "", "descriptionStringRes", "<init>", "(I)V", "Lkotlin/Function1;", "", "stringInflater", "a", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/String;", "I", "b", "c", DateTokenConverter.CONVERTER_KEY, "e", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$e;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static abstract class AbstractC6123a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final int descriptionStringRes;

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$a */
        /* JADX INFO: compiled from: FirewallFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$a;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class a extends AbstractC6123a {

            /* JADX INFO: renamed from: b */
            public static final a f22272b = new a();

            public a() {
                super(C7996l.f29014L9, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof a);
            }

            public int hashCode() {
                return -880349168;
            }

            public String toString() {
                return "Cellular";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$b */
        /* JADX INFO: compiled from: FirewallFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$b;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class b extends AbstractC6123a {

            /* JADX INFO: renamed from: b */
            public static final b f22273b = new b();

            public b() {
                super(C7996l.f29056M9, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof b);
            }

            public int hashCode() {
                return 333272333;
            }

            public String toString() {
                return "CellularWithScreenOff";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$c */
        /* JADX INFO: compiled from: FirewallFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$c;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class c extends AbstractC6123a {

            /* JADX INFO: renamed from: b */
            public static final c f22274b = new c();

            public c() {
                super(C7996l.f29098N9, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof c);
            }

            public int hashCode() {
                return -1541351245;
            }

            public String toString() {
                return "Roaming";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$d */
        /* JADX INFO: compiled from: FirewallFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$d;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class d extends AbstractC6123a {

            /* JADX INFO: renamed from: b */
            public static final d f22275b = new d();

            public d() {
                super(C7996l.f29518X9, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof d);
            }

            public int hashCode() {
                return -1877867301;
            }

            public String toString() {
                return "WiFi";
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$a$e */
        /* JADX INFO: compiled from: FirewallFragment.kt */
        @Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bÆ\n\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0005\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nHÖ\u0003¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a$e;", "Lcom/adguard/android/ui/fragment/protection/firewall/FirewallFragment$a;", "<init>", "()V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static final /* data */ class e extends AbstractC6123a {

            /* JADX INFO: renamed from: b */
            public static final e f22276b = new e();

            public e() {
                super(C7996l.f29560Y9, null);
            }

            public boolean equals(Object other) {
                return this == other || (other instanceof e);
            }

            public int hashCode() {
                return -1210998238;
            }

            public String toString() {
                return "WiFiWithScreenOff";
            }
        }

        public /* synthetic */ AbstractC6123a(int i10, DefaultConstructorMarker defaultConstructorMarker) {
            this(i10);
        }

        /* JADX INFO: renamed from: a */
        public final String m21745a(Function1<? super Integer, String> stringInflater) {
            Intrinsics3.m34267g(stringInflater, "stringInflater");
            return stringInflater.invoke(Integer.valueOf(this.descriptionStringRes));
        }

        public AbstractC6123a(@StringRes int i10) {
            this.descriptionStringRes = i10;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$b */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6124b {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22277a;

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
            f22277a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$c */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "LI2/F$b;", "kotlin.jvm.PlatformType", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6125c extends Lambda implements Function1<OptionalHolder<FirewallViewModel.Configuration>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ TextView f22279i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstructITS f22280j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstructITDSIIIII f22281k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConstructITDS f22282l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ConstructITI f22283m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ ConstructITDS f22284n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ ImageView f22285o;

        /* JADX INFO: renamed from: p */
        public final /* synthetic */ AnimationView f22286p;

        /* JADX INFO: renamed from: q */
        public final /* synthetic */ List<View> f22287q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public C6125c(TextView textView, ConstructITS constructITS, ConstructITDSIIIII constructITDSIIIII, ConstructITDS constructITDS, ConstructITI constructITI, ConstructITDS constructITDS2, ImageView imageView, AnimationView animationView, List<? extends View> list) {
            super(1);
            this.f22279i = textView;
            this.f22280j = constructITS;
            this.f22281k = constructITDSIIIII;
            this.f22282l = constructITDS;
            this.f22283m = constructITI;
            this.f22284n = constructITDS2;
            this.f22285o = imageView;
            this.f22286p = animationView;
            this.f22287q = list;
        }

        /* JADX INFO: renamed from: a */
        public final void m21746a(OptionalHolder<FirewallViewModel.Configuration> optionalHolder) {
            FirewallViewModel.Configuration configurationM1363a = optionalHolder.m1363a();
            if (configurationM1363a == null) {
                return;
            }
            FirewallFragment firewallFragment = FirewallFragment.this;
            Intrinsics3.m34264d(optionalHolder);
            firewallFragment.m21724T(optionalHolder);
            FirewallFragment firewallFragment2 = FirewallFragment.this;
            TextView summary = this.f22279i;
            Intrinsics3.m34266f(summary, "$summary");
            ConstructITS mainFirewallSwitch = this.f22280j;
            Intrinsics3.m34266f(mainFirewallSwitch, "$mainFirewallSwitch");
            ConstructITDSIIIII constructITDSIIIII = this.f22281k;
            ConstructITDS constructITDS = this.f22282l;
            ConstructITI constructITI = this.f22283m;
            ConstructITDS constructITDS2 = this.f22284n;
            ImageView firewallIcon = this.f22285o;
            Intrinsics3.m34266f(firewallIcon, "$firewallIcon");
            firewallFragment2.m21734U(configurationM1363a, summary, mainFirewallSwitch, constructITDSIIIII, constructITDS, constructITI, constructITDS2, firewallIcon);
            Animation animation = Animation.f32811a;
            View[] viewArr = {this.f22286p};
            SpreadBuilder spreadBuilder = new SpreadBuilder(7);
            spreadBuilder.m34225a(this.f22279i);
            spreadBuilder.m34225a(this.f22280j);
            spreadBuilder.m34225a(this.f22281k);
            spreadBuilder.m34225a(this.f22282l);
            spreadBuilder.m34225a(this.f22283m);
            spreadBuilder.m34225a(this.f22284n);
            spreadBuilder.m34226b(this.f22287q.toArray(new View[0]));
            Animation.m29565r(animation, viewArr, true, (View[]) spreadBuilder.m34228d(new View[spreadBuilder.m34227c()]), false, null, 24, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<FirewallViewModel.Configuration> optionalHolder) {
            m21746a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$d */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6126d extends Lambda implements Function1<Bundle, Unit> {
        public C6126d() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21747a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, FirewallFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m21747a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$e */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6127e extends Lambda implements Function1<Bundle, Unit> {
        public C6127e() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21748a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, FirewallFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m21748a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$f */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6128f extends Lambda implements Function1<Bundle, Unit> {
        public C6128f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21749a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, FirewallFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m21749a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$g */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"Landroid/os/Bundle;", "Le7/E;", "a", "(Landroid/os/Bundle;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6129g extends Lambda implements Function1<Bundle, Unit> {
        public C6129g() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21750a(Bundle initNavDestination) {
            Intrinsics3.m34267g(initNavDestination, "$this$initNavDestination");
            BundleExtensions.m39803i(initNavDestination, FirewallFragment.this.mo9433c());
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Bundle bundle) {
            m21750a(bundle);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$h */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6130h implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22292a;

        public C6130h(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22292a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22292a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22292a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$i */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6131i extends Lambda implements Function1<Boolean, Unit> {
        public C6131i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21751a(boolean z9) {
            FirewallFragment.this.m21728N().m4825i(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21751a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$j */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6132j extends Lambda implements Function1<Boolean, Unit> {
        public C6132j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21752a(boolean z9) {
            FirewallFragment.this.m21728N().m4827k(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21752a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$k */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6133k extends Lambda implements Function1<Boolean, Unit> {
        public C6133k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21753a(boolean z9) {
            FirewallFragment.this.m21728N().m4828l(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21753a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$l */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6134l extends FunctionReferenceImpl implements InterfaceC10177a<FirewallViewModel.Configuration> {
        public C6134l(Object obj) {
            super(0, obj, OptionalHolder.class, "get", "get()Ljava/lang/Object;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FirewallViewModel.Configuration invoke() {
            return (FirewallViewModel.Configuration) ((OptionalHolder) this.receiver).m1363a();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$m */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "view", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6135m extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ KFunction<FirewallViewModel.Configuration> f22297i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6135m(KFunction<FirewallViewModel.Configuration> kFunction) {
            super(1);
            this.f22297i = kFunction;
        }

        /* JADX INFO: renamed from: a */
        public final void m21755a(View view) {
            String privacyUrl;
            Intrinsics3.m34267g(view, "view");
            FirewallFragment.this.m21728N().m7880a(EventName2.MoreInfoClick, EventRefererPage.RequiredUsageStatsAccessToastNotification);
            FirewallViewModel.Configuration configuration = (FirewallViewModel.Configuration) ((InterfaceC10177a) this.f22297i).invoke();
            if (configuration == null || (privacyUrl = configuration.getPrivacyUrl()) == null) {
                return;
            }
            FirewallFragment.this.m21725V(privacyUrl, view);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21755a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$n */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6136n extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C6136n f22298e = new C6136n();

        public C6136n() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21756a(View it) {
            Intrinsics3.m34267g(it, "it");
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21756a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$o */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6137o extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<FirewallViewModel.Configuration> f22299e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6137o(KFunction<FirewallViewModel.Configuration> kFunction) {
            super(0);
            this.f22299e = kFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            FirewallViewModel.Configuration configuration = (FirewallViewModel.Configuration) ((InterfaceC10177a) this.f22299e).invoke();
            boolean z9 = false;
            if (configuration != null && configuration.getUsageStatsAccess()) {
                z9 = true;
            }
            return Boolean.valueOf(!z9);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$p */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6138p extends Lambda implements InterfaceC10177a<Unit> {
        public C6138p() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallFragment.this.m21728N().m7881b(EventRefererPage.RequiredUsageStatsAccessToastNotification, FirewallFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$q */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6139q extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ ConstructITS f22301e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallFragment f22302i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ FirewallViewModel.Configuration f22303j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6139q(ConstructITS constructITS, FirewallFragment firewallFragment, FirewallViewModel.Configuration configuration) {
            super(1);
            this.f22301e = constructITS;
            this.f22302i = firewallFragment;
            this.f22303j = configuration;
        }

        /* JADX INFO: renamed from: a */
        public final void m21757a(boolean z9) {
            this.f22301e.setCheckedQuietly(false);
            this.f22302i.m21725V(this.f22303j.getPrivacyUrl(), this.f22301e);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21757a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$r */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6140r extends Lambda implements Function1<Boolean, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ImageView f22305i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6140r(ImageView imageView) {
            super(1);
            this.f22305i = imageView;
        }

        /* JADX INFO: renamed from: a */
        public final void m21758a(boolean z9) {
            FirewallFragment.this.m21728N().m4826j(z9);
            FirewallFragment.this.m21729O(this.f22305i, z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21758a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$s */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6141s extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22307i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6141s(View view) {
            super(0);
            this.f22307i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallFragment.this.m21726W(this.f22307i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$t */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6142t extends Lambda implements InterfaceC10177a<Unit> {
        public C6142t() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallFragment.this.m21728N().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, FirewallFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$u */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6143u extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22309e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6143u(String str) {
            super(0);
            this.f22309e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22309e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$v */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6144v extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22310e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6144v(Fragment fragment) {
            super(0);
            this.f22310e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22310e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$w */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6145w extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22311e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6145w(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22311e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22311e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$x */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6146x extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22312e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6146x(Lazy5 lazy5) {
            super(0);
            this.f22312e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22312e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$y */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6147y extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22313e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22314i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6147y(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22313e = interfaceC10177a;
            this.f22314i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22313e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22314i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallFragment$z */
    /* JADX INFO: compiled from: FirewallFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6148z extends AdaptedFunctionReference implements Function1<Integer, String> {
        public C6148z(Object obj) {
            super(1, obj, FragmentExtensions.class, "getStringOrDefault", "getStringOrDefault(Landroidx/fragment/app/Fragment;I[Ljava/lang/Object;Ljava/lang/String;)Ljava/lang/String;", 1);
        }

        /* JADX INFO: renamed from: a */
        public final String m21759a(int i10) {
            return FragmentExtensions.m23996e((FirewallFragment) this.f36714e, i10, new Object[0], null, 4, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ String invoke(Integer num) {
            return m21759a(num.intValue());
        }
    }

    public FirewallFragment() {
        C6143u c6143u = new C6143u(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6145w(new C6144v(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FirewallViewModel.class), new C6146x(lazy5M27661a), new C6147y(null, lazy5M27661a), c6143u);
    }

    @DrawableRes
    /* JADX INFO: renamed from: H */
    private final int m21719H(FirewallIconsState firewallIconsState) {
        int i10 = C6124b.f22277a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: I */
    private final int m21720I(FirewallIconsState firewallIconsState) {
        int i10 = C6124b.f22277a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: J */
    private final int m21721J(FirewallIconsState firewallIconsState) {
        int i10 = C6124b.f22277a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: K */
    private final int m21722K(FirewallIconsState firewallIconsState) {
        int i10 = C6124b.f22277a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: L */
    private final int m21723L(FirewallIconsState firewallIconsState) {
        int i10 = C6124b.f22277a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: T */
    public final void m21724T(OptionalHolder<FirewallViewModel.Configuration> configurationHolder) {
        Context context;
        if (this.transitiveWarningHandler == null && (context = getContext()) != null) {
            C6134l c6134l = new C6134l(configurationHolder);
            List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle(context.getText(C7996l.f29020La), context.getText(C7996l.f28978Ka), (Function1) new C6135m(c6134l), (Function1) C6136n.f22298e, (InterfaceC10177a) new C6137o(c6134l), (InterfaceC10177a) null, (InterfaceC10177a) new C6138p(), 0, true, 0, 672, (DefaultConstructorMarker) null));
            View view = getView();
            this.transitiveWarningHandler = view != null ? new TransitiveWarningHandler(view, listM28616e) : null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: V */
    public final void m21725V(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C6141s(sourceView), new C6142t(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: W */
    public final void m21726W(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, C7996l.f30143lv, C7996l.f30100kv, C7996l.f30057jv, null, 32, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: M, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.FirewallScreen;
    }

    /* JADX INFO: renamed from: N */
    public final FirewallViewModel m21728N() {
        return (FirewallViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: O */
    public final void m21729O(ImageView firewallIcon, boolean enabled) {
        if (enabled) {
            firewallIcon.setImageResource(C7989e.f27497n1);
        } else {
            firewallIcon.setImageResource(C7989e.f27502o1);
        }
    }

    /* JADX INFO: renamed from: P */
    public final void m21730P(ConstructITDS constructITDS, FirewallViewModel.Configuration configuration) {
        constructITDS.m24276u(configuration.getCustomFirewallRuleEnabled(), new C6131i());
        StartImage.a.m37260a(constructITDS, C7989e.f27441c0, false, 2, null);
        constructITDS.setStartIconTintByColorStrategy(configuration.getCustomRulesColorStrategy());
        ViewColorStrategyExtensions.m13527h(constructITDS, configuration.getCustomRulesColorStrategy());
    }

    /* JADX INFO: renamed from: Q */
    public final void m21731Q(ConstructITDSIIIII constructITDSIIIII, FirewallViewModel.Configuration configuration) {
        String strM23996e;
        constructITDSIIIII.m24287s(configuration.getGlobalFirewallRuleEnabled(), new C6132j());
        FirstBottomImage.a.m37256a(constructITDSIIIII, m21722K(configuration.getIconForWifiInternetAccessState()), false, 2, null);
        SecondBottomImage.a.m37259a(constructITDSIIIII, m21723L(configuration.getIconForWifiInternetAccessWhenScreenTurnedOffState()), false, 2, null);
        ThirdBottomImage.a.m37262a(constructITDSIIIII, m21719H(configuration.getIconForCellularInternetAccessState()), false, 2, null);
        FourthBottomImage.a.m37257a(constructITDSIIIII, m21720I(configuration.getIconForCellularInternetAccessWhenScreenTurnedOffState()), false, 2, null);
        FifthBottomImage.a.m37255a(constructITDSIIIII, m21721J(configuration.getIconForRoamingInternetState()), false, 2, null);
        if (!configuration.getFirewallEnabled()) {
            strM23996e = FragmentExtensions.m23996e(this, C7996l.f29308S9, new Object[0], null, 4, null);
        } else if (configuration.getGlobalFirewallRuleEnabled()) {
            AbstractC6123a.d dVar = AbstractC6123a.d.f22275b;
            if (!(!configuration.getWifiInternetAccessAllowed())) {
                dVar = null;
            }
            AbstractC6123a.e eVar = AbstractC6123a.e.f22276b;
            if (!(!configuration.getWifiInternetAccessAllowedWhenDeviceScreenTurnedOff())) {
                eVar = null;
            }
            AbstractC6123a.a aVar = AbstractC6123a.a.f22272b;
            if (!(!configuration.getCellularInternetAccessAllowed())) {
                aVar = null;
            }
            AbstractC6123a.b bVar = AbstractC6123a.b.f22273b;
            if (!(!configuration.getCellularInternetAccessAllowedWhenDeviceScreenTurnedOff())) {
                bVar = null;
            }
            AbstractC6123a.c cVar = AbstractC6123a.c.f22274b;
            if (!(!configuration.getRoamingInternetState())) {
                cVar = null;
            }
            strM23996e = m21735X(Collections4.m28629r(dVar, eVar, aVar, bVar, cVar));
        } else {
            strM23996e = FragmentExtensions.m23996e(this, C7996l.f29392U9, new Object[0], null, 4, null);
        }
        constructITDSIIIII.setMiddleSummary(strM23996e);
        StartImage.a.m37260a(constructITDSIIIII, C7989e.f27507p1, false, 2, null);
        constructITDSIIIII.setStartIconTintByColorStrategy(configuration.getGlobalRulesColorStrategy());
        ViewColorStrategyExtensions.m13527h(constructITDSIIIII, configuration.getGlobalRulesColorStrategy());
    }

    /* JADX INFO: renamed from: R */
    public final void m21732R(ConstructITDS constructITDS, FirewallViewModel.Configuration configuration) {
        constructITDS.m24276u(configuration.getNotificationEnabled(), new C6133k());
        StartImage.a.m37260a(constructITDS, C7989e.f27501o0, false, 2, null);
        constructITDS.setStartIconTintByColorStrategy(configuration.getNotificationsColorStrategy());
        ViewColorStrategyExtensions.m13527h(constructITDS, configuration.getNotificationsColorStrategy());
    }

    /* JADX INFO: renamed from: S */
    public final void m21733S(ConstructITI constructITI, FirewallViewModel.Configuration configuration) {
        StartImage.a.m37260a(constructITI, C7989e.f27383O0, false, 2, null);
        constructITI.setStartIconTintByColorStrategy(configuration.getQuickActionColorStrategy());
    }

    /* JADX INFO: renamed from: U */
    public final void m21734U(FirewallViewModel.Configuration configuration, TextView summary, ConstructITS mainFirewallSwitch, ConstructITDSIIIII globalRulesView, ConstructITDS customFirewallRulesView, ConstructITI quickActionsView, ConstructITDS notificationView, ImageView firewallIcon) {
        Context context = summary.getContext();
        Intrinsics3.m34266f(context, "getContext(...)");
        summary.setText(StringExtensions4.m40387a(context, C7996l.f28936Ja, new Object[0]));
        if (configuration.getUsageStatsAccess()) {
            TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
            if (transitiveWarningHandler != null) {
                transitiveWarningHandler.m104b();
            }
            mainFirewallSwitch.m24350w(configuration.getFirewallEnabled(), new C6140r(firewallIcon));
            m21729O(firewallIcon, configuration.getFirewallEnabled());
        } else {
            TransitiveWarningHandler transitiveWarningHandler2 = this.transitiveWarningHandler;
            if (transitiveWarningHandler2 != null) {
                transitiveWarningHandler2.m105c();
            }
            mainFirewallSwitch.m24350w(false, new C6139q(mainFirewallSwitch, this, configuration));
            m21729O(firewallIcon, false);
        }
        m21730P(customFirewallRulesView, configuration);
        m21731Q(globalRulesView, configuration);
        m21733S(quickActionsView, configuration);
        m21732R(notificationView, configuration);
    }

    /* JADX INFO: renamed from: X */
    public final String m21735X(List<? extends AbstractC6123a> list) {
        int size = list.size();
        if (size == 0) {
            return FragmentExtensions.m23996e(this, C7996l.f29308S9, new Object[0], null, 4, null);
        }
        if (size == 1) {
            return FragmentExtensions.m23996e(this, C7996l.f29140O9, new Object[]{list.get(0).m21745a(new C6114A(this))}, null, 4, null);
        }
        if (size == 2) {
            return FragmentExtensions.m23996e(this, C7996l.f29182P9, new Object[]{list.get(0).m21745a(new C6115B(this)), list.get(1).m21745a(new C6116C(this))}, null, 4, null);
        }
        if (size != 3) {
            return size != 4 ? FragmentExtensions.m23996e(this, C7996l.f29350T9, new Object[0], null, 4, null) : FragmentExtensions.m23996e(this, C7996l.f29266R9, new Object[]{list.get(0).m21745a(new C6120G(this)), list.get(1).m21745a(new C6121H(this)), list.get(2).m21745a(new C6122I(this)), list.get(3).m21745a(new C6148z(this))}, null, 4, null);
        }
        return FragmentExtensions.m23996e(this, C7996l.f29224Q9, new Object[]{list.get(0).m21745a(new C6117D(this)), list.get(1).m21745a(new C6118E(this)), list.get(2).m21745a(new C6119F(this))}, null, 4, null);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28223O0, container, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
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
        m21728N().m4824g();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        TextView textView = (TextView) view.findViewById(C7990f.f27990m9);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27762S3);
        ImageView imageView = (ImageView) view.findViewById(C7990f.f27751R3);
        ConstructITDSIIIII constructITDSIIIII = (ConstructITDSIIIII) NavigationFragment.m14038m(this, view, C7990f.f27610E5, C7990f.f28090w, null, new C6127e(), 4, null);
        ConstructITDS constructITDS = (ConstructITDS) NavigationFragment.m14038m(this, view, C7990f.f27949j1, C7990f.f28079v, null, new C6126d(), 4, null);
        ConstructITDS constructITDS2 = (ConstructITDS) NavigationFragment.m14038m(this, view, C7990f.f27773T3, C7990f.f28101x, null, new C6128f(), 4, null);
        ConstructITI constructITI = (ConstructITI) NavigationFragment.m14038m(this, view, C7990f.f27744Q7, C7990f.f28112y, null, new C6129g(), 4, null);
        View viewFindViewById = view.findViewById(C7990f.f27621F5);
        Intrinsics3.m34266f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = view.findViewById(C7990f.f27971l1);
        Intrinsics3.m34266f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = view.findViewById(C7990f.f27755R7);
        Intrinsics3.m34266f(viewFindViewById3, "findViewById(...)");
        List listM28627p = Collections4.m28627p(viewFindViewById, viewFindViewById2, viewFindViewById3);
        m21728N().m4823f().observe(getViewLifecycleOwner(), new C6130h(new C6125c(textView, constructITS, constructITDSIIIII, constructITDS, constructITI, constructITDS2, imageView, (AnimationView) view.findViewById(C7990f.f28109x7), listM28627p)));
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21728N(), null, 1, null);
    }
}
