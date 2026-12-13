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
import androidx.p562lifecycle.Observer;
import androidx.p562lifecycle.ViewModelProvider;
import androidx.p562lifecycle.ViewModelStore;
import androidx.p562lifecycle.ViewModelStoreOwner;
import androidx.p562lifecycle.viewmodel.CreationExtras;
import com.adguard.mobile.multikit.common.p300ui.view.AnimationView;
import com.adguard.mobile.multikit.common.p300ui.view.construct.ConstructITS;
import com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant;
import java.util.Arrays;
import java.util.List;
import p003A2.TransitiveWarningBundle;
import p003A2.TransitiveWarningHandler;
import p008A7.KFunction;
import p013B2.RelatedToUsageAccess;
import p013B2.RelatedToUsageAccessExtensions;
import p026C5.OptionalHolder;
import p152P1.BackButtonTelemetryTrackingFragment;
import p235X4.ViewColorStrategyExtensions;
import p315e.C7989e;
import p315e.C7990f;
import p315e.C7991g;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p354h5.Animation;
import p362i2.FirewallIconsState;
import p442p5.StartImage;
import p488t7.InterfaceC10177a;
import p506v3.ViewModelFactory;
import p528x3.BundleExtensions;
import p544z.EventRefererPage;
import p554I2.FirewallGlobalRuleViewModel;
import p568kotlin.Function;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionAdapter;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;
import p568kotlin.jvm.internal.SpreadBuilder;

/* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000f\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0019\u0010\u0017J\u0017\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001a\u0010\u0017J\u0017\u0010\u001b\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u001b\u0010\u0017J-\u0010\"\u001a\u0004\u0018\u00010\r2\u0006\u0010\u001d\u001a\u00020\u001c2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\b2\u0006\u0010$\u001a\u00020\r2\b\u0010!\u001a\u0004\u0018\u00010 H\u0016¢\u0006\u0004\b%\u0010&J\u000f\u0010(\u001a\u00020'H\u0016¢\u0006\u0004\b(\u0010)J\u000f\u0010*\u001a\u00020\bH\u0016¢\u0006\u0004\b*\u0010\u0004J\u000f\u0010+\u001a\u00020\bH\u0016¢\u0006\u0004\b+\u0010\u0004J?\u00103\u001a\u00020\b2\u0006\u0010,\u001a\u00020\u00062\u0006\u0010.\u001a\u00020-2\u0006\u0010/\u001a\u00020-2\u0006\u00100\u001a\u00020-2\u0006\u00101\u001a\u00020-2\u0006\u00102\u001a\u00020-H\u0002¢\u0006\u0004\b3\u00104J\u0017\u00107\u001a\u00020\b2\u0006\u00106\u001a\u000205H\u0002¢\u0006\u0004\b7\u00108R\u0018\u0010;\u001a\u0004\u0018\u00010-8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b9\u0010:R\u0018\u0010?\u001a\u0004\u0018\u00010<8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u001b\u0010E\u001a\u00020@8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010B\u001a\u0004\bC\u0010DR\u0018\u0010I\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bG\u0010H¨\u0006J"}, m34209d2 = {"Lcom/adguard/android/ui/fragment/protection/firewall/FirewallGlobalRulesFragment;", "LP1/j;", "LB2/a;", "<init>", "()V", "LC5/b;", "LI2/C$b;", "configurationHolder", "Le7/E;", "Q", "(LC5/b;)V", "", "privacyUrl", "Landroid/view/View;", "sourceView", "S", "(Ljava/lang/String;Landroid/view/View;)V", "T", "(Landroid/view/View;)V", "Li2/j;", "firewallIconsState", "", "L", "(Li2/j;)I", "I", "M", "J", "K", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/os/Bundle;", "savedInstanceState", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Lz/e;", "N", "()Lz/e;", "onPause", "onResume", "configuration", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "wifiAccessView", "wifiAccessWhenDevicesScreenTurnedOffView", "cellularAccessView", "cellularAccessWhenDevicesScreenTurnedOffView", "roamingStateView", "R", "(LI2/C$b;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;)V", "", "state", "P", "(Z)V", "m", "Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructITS;", "globalRuleSwitch", "Landroid/widget/ImageView;", "n", "Landroid/widget/ImageView;", "titleIconImageView", "LI2/C;", "o", "Le7/g;", "O", "()LI2/C;", "vm", "LA2/b;", "p", "LA2/b;", "transitiveWarningHandler", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallGlobalRulesFragment extends BackButtonTelemetryTrackingFragment implements RelatedToUsageAccess {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public ConstructITS globalRuleSwitch;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public ImageView titleIconImageView;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final Lazy5 vm;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public TransitiveWarningHandler transitiveWarningHandler;

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$a */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6149a {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f22319a;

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
            f22319a = iArr;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$b */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u001a\u0010\u0003\u001a\u0016\u0012\u0004\u0012\u00020\u0001 \u0002*\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00000\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"LC5/b;", "LI2/C$b;", "kotlin.jvm.PlatformType", "configurationHolder", "Le7/E;", "a", "(LC5/b;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6150b extends Lambda implements Function1<OptionalHolder<FirewallGlobalRuleViewModel.b>, Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ ConstructITS f22321i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ ConstructITS f22322j;

        /* JADX INFO: renamed from: k */
        public final /* synthetic */ ConstructITS f22323k;

        /* JADX INFO: renamed from: l */
        public final /* synthetic */ ConstructITS f22324l;

        /* JADX INFO: renamed from: m */
        public final /* synthetic */ ConstructITS f22325m;

        /* JADX INFO: renamed from: n */
        public final /* synthetic */ AnimationView f22326n;

        /* JADX INFO: renamed from: o */
        public final /* synthetic */ View[] f22327o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6150b(ConstructITS constructITS, ConstructITS constructITS2, ConstructITS constructITS3, ConstructITS constructITS4, ConstructITS constructITS5, AnimationView animationView, View[] viewArr) {
            super(1);
            this.f22321i = constructITS;
            this.f22322j = constructITS2;
            this.f22323k = constructITS3;
            this.f22324l = constructITS4;
            this.f22325m = constructITS5;
            this.f22326n = animationView;
            this.f22327o = viewArr;
        }

        /* JADX INFO: renamed from: a */
        public final void m21779a(OptionalHolder<FirewallGlobalRuleViewModel.b> optionalHolder) {
            FirewallGlobalRuleViewModel.b bVarM1363a = optionalHolder.m1363a();
            if (bVarM1363a == null) {
                return;
            }
            FirewallGlobalRulesFragment firewallGlobalRulesFragment = FirewallGlobalRulesFragment.this;
            Intrinsics3.m34264d(optionalHolder);
            firewallGlobalRulesFragment.m21772Q(optionalHolder);
            FirewallGlobalRulesFragment.this.m21778R(bVarM1363a, this.f22321i, this.f22322j, this.f22323k, this.f22324l, this.f22325m);
            Animation animation = Animation.f32811a;
            View[] viewArr = {this.f22326n};
            SpreadBuilder spreadBuilder = new SpreadBuilder(7);
            spreadBuilder.m34225a(FirewallGlobalRulesFragment.this.globalRuleSwitch);
            spreadBuilder.m34225a(this.f22321i);
            spreadBuilder.m34225a(this.f22322j);
            spreadBuilder.m34225a(this.f22323k);
            spreadBuilder.m34225a(this.f22324l);
            spreadBuilder.m34225a(this.f22325m);
            spreadBuilder.m34226b(this.f22327o);
            Animation.m29565r(animation, viewArr, true, (View[]) spreadBuilder.m34228d(new View[spreadBuilder.m34227c()]), true, null, 16, null);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(OptionalHolder<FirewallGlobalRuleViewModel.b> optionalHolder) {
            m21779a(optionalHolder);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$c */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6151c implements Observer, FunctionAdapter {

        /* JADX INFO: renamed from: a */
        public final /* synthetic */ Function1 f22328a;

        public C6151c(Function1 function) {
            Intrinsics3.m34267g(function, "function");
            this.f22328a = function;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof Observer) && (obj instanceof FunctionAdapter)) {
                return Intrinsics3.m34262b(getFunctionDelegate(), ((FunctionAdapter) obj).getFunctionDelegate());
            }
            return false;
        }

        @Override // p568kotlin.jvm.internal.FunctionAdapter
        public final Function<?> getFunctionDelegate() {
            return this.f22328a;
        }

        public final int hashCode() {
            return getFunctionDelegate().hashCode();
        }

        @Override // androidx.p562lifecycle.Observer
        public final /* synthetic */ void onChanged(Object obj) {
            this.f22328a.invoke(obj);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$d */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class C6152d extends FunctionReferenceImpl implements InterfaceC10177a<FirewallGlobalRuleViewModel.b> {
        public C6152d(Object obj) {
            super(0, obj, OptionalHolder.class, "get", "get()Ljava/lang/Object;", 0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public final FirewallGlobalRuleViewModel.b invoke() {
            return (FirewallGlobalRuleViewModel.b) ((OptionalHolder) this.receiver).m1363a();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$e */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6153e extends Lambda implements Function1<View, Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<FirewallGlobalRuleViewModel.b> f22329e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallGlobalRulesFragment f22330i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6153e(KFunction<FirewallGlobalRuleViewModel.b> kFunction, FirewallGlobalRulesFragment firewallGlobalRulesFragment) {
            super(1);
            this.f22329e = kFunction;
            this.f22330i = firewallGlobalRulesFragment;
        }

        /* JADX INFO: renamed from: a */
        public final void m21781a(View it) {
            Intrinsics3.m34267g(it, "it");
            FirewallGlobalRuleViewModel.b bVar = (FirewallGlobalRuleViewModel.b) ((InterfaceC10177a) this.f22329e).invoke();
            if (bVar != null && !bVar.getUsageStatsAccess()) {
                this.f22330i.m21773S(bVar.getPrivacyUrl(), it);
            } else {
                if (bVar == null || bVar.getFirewallProtectionEnabled()) {
                    return;
                }
                this.f22330i.m21776O().m4711k();
            }
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21781a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$f */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Landroid/view/View;", "it", "Le7/E;", "a", "(Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6154f extends Lambda implements Function1<View, Unit> {
        public C6154f() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21782a(View it) {
            Intrinsics3.m34267g(it, "it");
            FirewallGlobalRulesFragment.this.m14045o(C7990f.f27686L4, BundleExtensions.m39803i(new Bundle(), FirewallGlobalRulesFragment.this.mo9433c()));
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(View view) {
            m21782a(view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$g */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class C6155g extends Lambda implements InterfaceC10177a<Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ KFunction<FirewallGlobalRuleViewModel.b> f22332e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6155g(KFunction<FirewallGlobalRuleViewModel.b> kFunction) {
            super(0);
            this.f22332e = kFunction;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            FirewallGlobalRuleViewModel.b bVar = (FirewallGlobalRuleViewModel.b) ((InterfaceC10177a) this.f22332e).invoke();
            return Boolean.valueOf(((bVar == null || bVar.getUsageStatsAccess()) && (bVar == null || bVar.getFirewallProtectionEnabled())) ? false : true);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$h */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6156h extends Lambda implements Function1<Boolean, Unit> {
        public C6156h() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21783a(boolean z9) {
            FirewallGlobalRulesFragment.this.m21776O().m4712l(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21783a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$i */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6157i extends Lambda implements Function1<Boolean, Unit> {
        public C6157i() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21784a(boolean z9) {
            FirewallGlobalRulesFragment.this.m21776O().m4714n(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21784a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$j */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6158j extends Lambda implements Function1<Boolean, Unit> {
        public C6158j() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21785a(boolean z9) {
            FirewallGlobalRulesFragment.this.m21776O().m4715o(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21785a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$k */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6159k extends Lambda implements Function1<Boolean, Unit> {
        public C6159k() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21786a(boolean z9) {
            FirewallGlobalRulesFragment.this.m21776O().m4709i(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21786a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$l */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6160l extends Lambda implements Function1<Boolean, Unit> {
        public C6160l() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21787a(boolean z9) {
            FirewallGlobalRulesFragment.this.m21776O().m4710j(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21787a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$m */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6161m extends Lambda implements Function1<Boolean, Unit> {
        public C6161m() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m21788a(boolean z9) {
            FirewallGlobalRulesFragment.this.m21776O().m4713m(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m21788a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$n */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6162n extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f22340i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6162n(View view) {
            super(0);
            this.f22340i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRulesFragment.this.m21774T(this.f22340i);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$o */
    /* JADX INFO: compiled from: FirewallGlobalRulesFragment.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6163o extends Lambda implements InterfaceC10177a<Unit> {
        public C6163o() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            FirewallGlobalRulesFragment.this.m21776O().m7881b(EventRefererPage.AllowAppUsageStatsAccessDialog, FirewallGlobalRulesFragment.this.mo9433c());
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$p */
    /* JADX INFO: compiled from: FragmentExtensions.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "T", "Landroidx/lifecycle/ViewModelProvider$Factory;", "invoke", "()Landroidx/lifecycle/ViewModelProvider$Factory;", "v3/r", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6164p extends Lambda implements InterfaceC10177a<ViewModelProvider.Factory> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f22342e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6164p(String str) {
            super(0);
            this.f22342e = str;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelProvider.Factory invoke() {
            return new ViewModelFactory(this.f22342e, false);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$q */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/fragment/app/Fragment;", "invoke", "()Landroidx/fragment/app/Fragment;", "v3/n", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6165q extends Lambda implements InterfaceC10177a<Fragment> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Fragment f22343e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6165q(Fragment fragment) {
            super(0);
            this.f22343e = fragment;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Fragment invoke() {
            return this.f22343e;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$r */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStoreOwner;", "invoke", "()Landroidx/lifecycle/ViewModelStoreOwner;", "v3/o", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6166r extends Lambda implements InterfaceC10177a<ViewModelStoreOwner> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22344e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6166r(InterfaceC10177a interfaceC10177a) {
            super(0);
            this.f22344e = interfaceC10177a;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStoreOwner invoke() {
            return (ViewModelStoreOwner) this.f22344e.invoke();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$s */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/ViewModelStore;", "invoke", "()Landroidx/lifecycle/ViewModelStore;", "v3/p", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6167s extends Lambda implements InterfaceC10177a<ViewModelStore> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Lazy5 f22345e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6167s(Lazy5 lazy5) {
            super(0);
            this.f22345e = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final ViewModelStore invoke() {
            return FragmentViewModelLazy.m40906viewModels$lambda1(this.f22345e).getViewModelStore();
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.ui.fragment.protection.firewall.FirewallGlobalRulesFragment$t */
    /* JADX INFO: compiled from: FragmentViewModelLazy.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0010\u0006\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m34209d2 = {"Landroidx/lifecycle/ViewModel;", "VM", "Landroidx/lifecycle/viewmodel/CreationExtras;", "invoke", "()Landroidx/lifecycle/viewmodel/CreationExtras;", "v3/q", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C6168t extends Lambda implements InterfaceC10177a<CreationExtras> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ InterfaceC10177a f22346e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Lazy5 f22347i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C6168t(InterfaceC10177a interfaceC10177a, Lazy5 lazy5) {
            super(0);
            this.f22346e = interfaceC10177a;
            this.f22347i = lazy5;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final CreationExtras invoke() {
            CreationExtras creationExtras;
            InterfaceC10177a interfaceC10177a = this.f22346e;
            if (interfaceC10177a != null && (creationExtras = (CreationExtras) interfaceC10177a.invoke()) != null) {
                return creationExtras;
            }
            ViewModelStoreOwner viewModelStoreOwnerM40906viewModels$lambda1 = FragmentViewModelLazy.m40906viewModels$lambda1(this.f22347i);
            HasDefaultViewModelProviderFactory hasDefaultViewModelProviderFactory = viewModelStoreOwnerM40906viewModels$lambda1 instanceof HasDefaultViewModelProviderFactory ? (HasDefaultViewModelProviderFactory) viewModelStoreOwnerM40906viewModels$lambda1 : null;
            return hasDefaultViewModelProviderFactory != null ? hasDefaultViewModelProviderFactory.getDefaultViewModelCreationExtras() : CreationExtras.Empty.INSTANCE;
        }
    }

    public FirewallGlobalRulesFragment() {
        C6164p c6164p = new C6164p(null);
        Lazy5 lazy5M27661a = LazyJVM.m27661a(Lazy7.NONE, new C6166r(new C6165q(this)));
        this.vm = FragmentViewModelLazy.createViewModelLazy(this, Reflection.m34216b(FirewallGlobalRuleViewModel.class), new C6167s(lazy5M27661a), new C6168t(null, lazy5M27661a), c6164p);
    }

    @DrawableRes
    /* JADX INFO: renamed from: I */
    private final int m21767I(FirewallIconsState firewallIconsState) {
        int i10 = C6149a.f22319a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: J */
    private final int m21768J(FirewallIconsState firewallIconsState) {
        int i10 = C6149a.f22319a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: K */
    private final int m21769K(FirewallIconsState firewallIconsState) {
        int i10 = C6149a.f22319a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: L */
    private final int m21770L(FirewallIconsState firewallIconsState) {
        int i10 = C6149a.f22319a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: M */
    private final int m21771M(FirewallIconsState firewallIconsState) {
        int i10 = C6149a.f22319a[firewallIconsState.ordinal()];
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
    /* JADX INFO: renamed from: Q */
    public final void m21772Q(OptionalHolder<FirewallGlobalRuleViewModel.b> configurationHolder) {
        Context context;
        View view;
        if (this.transitiveWarningHandler == null && (context = getContext()) != null) {
            C6152d c6152d = new C6152d(configurationHolder);
            int i10 = C7996l.f29476W9;
            List listM28616e = CollectionsJVM.m28616e(new TransitiveWarningBundle((CharSequence) (i10 == 0 ? null : HtmlCompat.fromHtml(context.getString(i10, Arrays.copyOf(new Object[0], 0)), 63)), context.getText(C7996l.f29434V9), (Function1) new C6153e(c6152d, this), (Function1) new C6154f(), (InterfaceC10177a) new C6155g(c6152d), (InterfaceC10177a) null, (InterfaceC10177a) null, 0, true, 0, 736, (DefaultConstructorMarker) null));
            Fragment parentFragment = getParentFragment();
            this.transitiveWarningHandler = (parentFragment == null || (view = parentFragment.getView()) == null) ? null : new TransitiveWarningHandler(view, listM28616e);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: S */
    public final void m21773S(String privacyUrl, View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m680d(this, activity, sourceView, privacyUrl, new C6162n(sourceView), new C6163o(), null, 32, null);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: T */
    public final void m21774T(View sourceView) {
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        RelatedToUsageAccessExtensions.m678b(this, activity, sourceView, 0, 0, 0, null, 60, null);
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.mobile.multikit.common.telemetry.TelemetryTrackingAssistant
    /* JADX INFO: renamed from: N, reason: merged with bridge method [inline-methods] */
    public EventRefererPage mo9433c() {
        return EventRefererPage.GlobalFirewallRulesScreen;
    }

    /* JADX INFO: renamed from: O */
    public final FirewallGlobalRuleViewModel m21776O() {
        return (FirewallGlobalRuleViewModel) this.vm.getValue();
    }

    /* JADX INFO: renamed from: P */
    public final void m21777P(boolean state) {
        if (state) {
            ImageView imageView = this.titleIconImageView;
            if (imageView != null) {
                imageView.setImageResource(C7989e.f27512q1);
                return;
            }
            return;
        }
        ImageView imageView2 = this.titleIconImageView;
        if (imageView2 != null) {
            imageView2.setImageResource(C7989e.f27517r1);
        }
    }

    /* JADX INFO: renamed from: R */
    public final void m21778R(FirewallGlobalRuleViewModel.b configuration, ConstructITS wifiAccessView, ConstructITS wifiAccessWhenDevicesScreenTurnedOffView, ConstructITS cellularAccessView, ConstructITS cellularAccessWhenDevicesScreenTurnedOffView, ConstructITS roamingStateView) {
        ConstructITS constructITS = this.globalRuleSwitch;
        if (constructITS != null) {
            constructITS.m24350w(configuration.getGlobalFirewallRuleEnabled(), new C6156h());
            ViewColorStrategyExtensions.m13527h(constructITS, configuration.getColorStrategy());
            StartImage.a.m37260a(constructITS, C7989e.f27507p1, false, 2, null);
            constructITS.setStartIconTintByColorStrategy(configuration.getColorStrategy());
        }
        m21777P(configuration.getGlobalFirewallRuleEnabled() && configuration.getFirewallEnabled());
        ViewColorStrategyExtensions.m13527h(wifiAccessView, configuration.getColorStrategy());
        wifiAccessView.m24350w(configuration.getWifiInternetAccessAllowed(), new C6157i());
        StartImage.a.m37260a(wifiAccessView, m21770L(configuration.getIconForWifiInternetAccessState()), false, 2, null);
        ViewColorStrategyExtensions.m13527h(wifiAccessWhenDevicesScreenTurnedOffView, configuration.getColorStrategy());
        wifiAccessWhenDevicesScreenTurnedOffView.m24350w(configuration.getWifiInternetAccessAllowedWhenDeviceScreenTurnedOff(), new C6158j());
        StartImage.a.m37260a(wifiAccessWhenDevicesScreenTurnedOffView, m21771M(configuration.getIconForWifiInternetAccessWhenScreenTurnedOffState()), false, 2, null);
        ViewColorStrategyExtensions.m13527h(cellularAccessView, configuration.getColorStrategy());
        cellularAccessView.m24350w(configuration.getCellularInternetAccessAllowed(), new C6159k());
        StartImage.a.m37260a(cellularAccessView, m21767I(configuration.getIconForCellularInternetAccessState()), false, 2, null);
        ViewColorStrategyExtensions.m13527h(cellularAccessWhenDevicesScreenTurnedOffView, configuration.getColorStrategy());
        cellularAccessWhenDevicesScreenTurnedOffView.m24350w(configuration.getCellularInternetAccessAllowedWhenDeviceScreenTurnedOff(), new C6160l());
        StartImage.a.m37260a(cellularAccessWhenDevicesScreenTurnedOffView, m21768J(configuration.getIconForCellularInternetAccessWhenScreenTurnedOffState()), false, 2, null);
        ViewColorStrategyExtensions.m13527h(roamingStateView, configuration.getColorStrategy());
        roamingStateView.m24350w(configuration.getRoamingInternetState(), new C6161m());
        StartImage.a.m37260a(roamingStateView, m21769K(configuration.getIconForRoamingInternetState()), false, 2, null);
        TransitiveWarningHandler transitiveWarningHandler = this.transitiveWarningHandler;
        if (transitiveWarningHandler != null) {
            transitiveWarningHandler.m105c();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics3.m34267g(inflater, "inflater");
        return inflater.inflate(C7991g.f28235Q0, container, false);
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
        m21776O().m4708g();
    }

    @Override // p152P1.BackButtonTelemetryTrackingFragment, com.adguard.android.p298ui.fragment.BackButtonFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle savedInstanceState) {
        Intrinsics3.m34267g(view, "view");
        super.onViewCreated(view, savedInstanceState);
        this.titleIconImageView = (ImageView) view.findViewById(C7990f.f27797V5);
        ConstructITS constructITS = (ConstructITS) view.findViewById(C7990f.f27632G5);
        constructITS.setEnabled(false);
        this.globalRuleSwitch = constructITS;
        View viewFindViewById = view.findViewById(C7990f.f27812W9);
        ConstructITS constructITS2 = (ConstructITS) viewFindViewById;
        constructITS2.setEnabled(false);
        Intrinsics3.m34266f(viewFindViewById, "apply(...)");
        View viewFindViewById2 = view.findViewById(C7990f.f27834Y9);
        ConstructITS constructITS3 = (ConstructITS) viewFindViewById2;
        constructITS3.setEnabled(false);
        Intrinsics3.m34266f(viewFindViewById2, "apply(...)");
        View viewFindViewById3 = view.findViewById(C7990f.f27705N1);
        ConstructITS constructITS4 = (ConstructITS) viewFindViewById3;
        constructITS4.setEnabled(false);
        Intrinsics3.m34266f(viewFindViewById3, "apply(...)");
        View viewFindViewById4 = view.findViewById(C7990f.f27727P1);
        ConstructITS constructITS5 = (ConstructITS) viewFindViewById4;
        constructITS5.setEnabled(false);
        Intrinsics3.m34266f(viewFindViewById4, "apply(...)");
        View viewFindViewById5 = view.findViewById(C7990f.f28022p8);
        ConstructITS constructITS6 = (ConstructITS) viewFindViewById5;
        constructITS6.setEnabled(false);
        Intrinsics3.m34266f(viewFindViewById5, "apply(...)");
        View viewFindViewById6 = view.findViewById(C7990f.f27823X9);
        Intrinsics3.m34266f(viewFindViewById6, "findViewById(...)");
        View viewFindViewById7 = view.findViewById(C7990f.f27845Z9);
        Intrinsics3.m34266f(viewFindViewById7, "findViewById(...)");
        View viewFindViewById8 = view.findViewById(C7990f.f27716O1);
        Intrinsics3.m34266f(viewFindViewById8, "findViewById(...)");
        View viewFindViewById9 = view.findViewById(C7990f.f27738Q1);
        Intrinsics3.m34266f(viewFindViewById9, "findViewById(...)");
        View[] viewArr = {viewFindViewById6, viewFindViewById7, viewFindViewById8, viewFindViewById9};
        View viewFindViewById10 = view.findViewById(C7990f.f28109x7);
        Intrinsics3.m34266f(viewFindViewById10, "findViewById(...)");
        m21776O().m4707f().observe(getViewLifecycleOwner(), new C6151c(new C6150b(constructITS2, constructITS3, constructITS4, constructITS5, constructITS6, (AnimationView) viewFindViewById10, viewArr)));
        m21776O().m4708g();
        TelemetryTrackingAssistant.DefaultImpls.m23792c(this, m21776O(), null, 1, null);
    }
}
