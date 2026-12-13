package p371m1;

import android.content.Context;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import p014B4.Localization;
import p016B6.InterfaceC0107a;
import p029D1.StartupRedirector;
import p029D1.TvStartupRedirector;
import p036E.FilteringLogManager;
import p037E0.PlusManager;
import p093K2.DnsServersManager;
import p111M2.EventsManager;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p146Q1.DeepLinkHandler;
import p146Q1.NotificationIntentFactory;
import p146Q1.TvDeepLinkHandler;
import p146Q1.TvNotificationIntentFactory;
import p163S0.ProtectionSettingsManager;
import p164S1.AppThemeResolver;
import p164S1.TvThemeResolver;
import p181U0.SettingsManager;
import p199W0.StatisticsManager;
import p209X1.BrowsingSecurityViewModel;
import p209X1.TvLicenseOrTrialExpiredViewModel;
import p227Z1.StartupViewModel;
import p251b2.TvAboutLicenseViewModel;
import p251b2.TvAdBlockingViewModel;
import p251b2.TvAdGuardVpnViewModel;
import p251b2.TvAddUserRuleViewModel;
import p251b2.TvAppsManagementViewModel;
import p251b2.TvDialogAboutViewModel;
import p251b2.TvDialogAdGuardVpnQrViewModel;
import p251b2.TvDialogAddCustomServerViewModel;
import p251b2.TvDialogAdvancedViewModel;
import p251b2.TvDialogAllowlistAddItemViewModel;
import p251b2.TvDialogAllowlistRemoveItemViewModel;
import p251b2.TvDialogAllowlistViewModel;
import p251b2.TvDialogClearStatisticsViewModel;
import p251b2.TvDialogDisableIntegrationViewModel;
import p251b2.TvDialogDnsServersListViewModel;
import p251b2.TvDialogPurchaseViewModel;
import p251b2.TvDialogQrLogInViewModel;
import p251b2.TvDialogRemoveCustomServersViewModel;
import p251b2.TvDialogRenewViewModel;
import p251b2.TvDialogUpdatesViewModel;
import p251b2.TvDialogUpgradeLicenseViewModel;
import p251b2.TvDnsProtectionViewModel;
import p251b2.TvHomeViewModel;
import p251b2.TvLogInLicenseKeyViewModel;
import p251b2.TvLogInViewModel;
import p251b2.TvOnboardingBrowsingSecurityViewModel;
import p251b2.TvOnboardingEulaViewModel;
import p251b2.TvOnboardingPrivacyPolicyViewModel;
import p251b2.TvRemoveUserRuleViewModel;
import p251b2.TvResetLicenseViewModel;
import p251b2.TvSuccessLicenseOrTrialActivatedViewModel;
import p251b2.TvTrackingProtectionViewModel;
import p251b2.TvUserRulesViewModel;
import p281d1.UiSettingsManager;
import p282d2.AppStoreDetector;
import p291e1.UpdateManager2;
import p301f1.VpnSettingsManager;
import p319h.AppsProvider;
import p329i.ApplicationUpdateManager;
import p330i0.IntegrationManager;
import p370m0.MigrationOutcomeKeeper;
import p376m6.Unit;
import p379n.BatteryManager;
import p402p2.Bus;
import p402p2.Threading;
import p413q3.MigrationManager;
import p431s1.Links;
import p469w.DnsFilteringManager;
import p492y2.C7566g;
import p492y2.DI;
import p492y2.DIDependencyBundle;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.AdaptedFunctionReference;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: m1.e, reason: use source file name */
/* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0016\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lm1/e;", "Lm1/d;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lp2/M;", "threading", "", Action.NAME_ATTRIBUTE, "<init>", "(Landroid/content/Context;Lp2/M;Ljava/lang/String;)V", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public class PlatformRespawnConfigurator extends BaseRespawnConfigurator {

    /* JADX INFO: renamed from: m1.e$a */
    /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Ly2/e;", "Ly2/g;", "it", "Lm6/E;", "a", "(Ly2/e;Ly2/g;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function2<DIDependencyBundle, C7566g, Unit> {

        /* JADX INFO: renamed from: e */
        public static final a f18311e = new a();

        /* JADX INFO: renamed from: m1.e$a$A */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/A;", "a", "()Lb2/A;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class A extends Lambda implements InterfaceC0107a<TvOnboardingEulaViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18312e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18313i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public A(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18312e = c7566g;
                this.f18313i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvOnboardingEulaViewModel invoke() {
                return new TvOnboardingEulaViewModel(this.f18312e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Threading) this.f18313i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$B */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/B;", "a", "()Lb2/B;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class B extends Lambda implements InterfaceC0107a<TvOnboardingPrivacyPolicyViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18314e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18315i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public B(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18314e = c7566g;
                this.f18315i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvOnboardingPrivacyPolicyViewModel invoke() {
                return new TvOnboardingPrivacyPolicyViewModel(this.f18314e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Threading) this.f18315i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$C */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/C;", "a", "()Lb2/C;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C extends Lambda implements InterfaceC0107a<TvRemoveUserRuleViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18316e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18316e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvRemoveUserRuleViewModel invoke() {
                return new TvRemoveUserRuleViewModel((FilteringManager) this.f18316e.m26168b(Reflection.m19809b(FilteringManager.class), null), (DnsFilteringManager) this.f18316e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Threading) this.f18316e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$D */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/D;", "a", "()Lb2/D;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class D extends Lambda implements InterfaceC0107a<TvResetLicenseViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18317e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public D(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18317e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvResetLicenseViewModel invoke() {
                return new TvResetLicenseViewModel((PlusManager) this.f18317e.m26168b(Reflection.m19809b(PlusManager.class), null), (Threading) this.f18317e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$E */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/E;", "a", "()Lb2/E;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class E extends Lambda implements InterfaceC0107a<TvSuccessLicenseOrTrialActivatedViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18318e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public E(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18318e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvSuccessLicenseOrTrialActivatedViewModel invoke() {
                return new TvSuccessLicenseOrTrialActivatedViewModel((PlusManager) this.f18318e.m26168b(Reflection.m19809b(PlusManager.class), null), (Localization) this.f18318e.m26168b(Reflection.m19809b(Localization.class), null), (Threading) this.f18318e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$F */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/F;", "a", "()Lb2/F;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class F extends Lambda implements InterfaceC0107a<TvTrackingProtectionViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18319e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public F(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18319e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvTrackingProtectionViewModel invoke() {
                return new TvTrackingProtectionViewModel((FilteringManager) this.f18319e.m26168b(Reflection.m19809b(FilteringManager.class), null), (Threading) this.f18319e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$G */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LS1/a;", "a", "()LS1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class G extends Lambda implements InterfaceC0107a<AppThemeResolver> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18320e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public G(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18320e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final AppThemeResolver invoke() {
                return new TvThemeResolver((SettingsManager) this.f18320e.m26168b(Reflection.m19809b(SettingsManager.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$H */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/G;", "a", "()Lb2/G;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class H extends Lambda implements InterfaceC0107a<TvUserRulesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18321e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public H(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18321e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvUserRulesViewModel invoke() {
                return new TvUserRulesViewModel((FilteringManager) this.f18321e.m26168b(Reflection.m19809b(FilteringManager.class), null), (DnsFilteringManager) this.f18321e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Threading) this.f18321e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$I */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LD1/b;", "a", "()LD1/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class I extends Lambda implements InterfaceC0107a<StartupRedirector> {

            /* JADX INFO: renamed from: e */
            public static final I f18322e = new I();

            public I() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StartupRedirector invoke() {
                return new TvStartupRedirector();
            }
        }

        /* JADX INFO: renamed from: m1.e$a$J */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LZ1/b;", "a", "()LZ1/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class J extends Lambda implements InterfaceC0107a<StartupViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18323e;

            /* JADX INFO: renamed from: m1.e$a$J$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class C7831a extends AdaptedFunctionReference implements InterfaceC0107a<MigrationManager> {
                public C7831a(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final MigrationManager invoke() {
                    return (MigrationManager) ((DIDependencyBundle) this.f16752e).m26168b(Reflection.m19809b(MigrationManager.class), null);
                }
            }

            /* JADX INFO: renamed from: m1.e$a$J$b */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class b extends AdaptedFunctionReference implements InterfaceC0107a<MigrationOutcomeKeeper> {
                public b(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final MigrationOutcomeKeeper invoke() {
                    return (MigrationOutcomeKeeper) ((DIDependencyBundle) this.f16752e).m26168b(Reflection.m19809b(MigrationOutcomeKeeper.class), null);
                }
            }

            /* JADX INFO: renamed from: m1.e$a$J$c */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class c extends AdaptedFunctionReference implements InterfaceC0107a<SettingsManager> {
                public c(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final SettingsManager invoke() {
                    return (SettingsManager) ((DIDependencyBundle) this.f16752e).m26168b(Reflection.m19809b(SettingsManager.class), null);
                }
            }

            /* JADX INFO: renamed from: m1.e$a$J$d */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class d extends AdaptedFunctionReference implements InterfaceC0107a<PlusManager> {
                public d(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final PlusManager invoke() {
                    return (PlusManager) ((DIDependencyBundle) this.f16752e).m26168b(Reflection.m19809b(PlusManager.class), null);
                }
            }

            /* JADX INFO: renamed from: m1.e$a$J$e */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class e extends AdaptedFunctionReference implements InterfaceC0107a<ProtectionSettingsManager> {
                public e(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ProtectionSettingsManager invoke() {
                    return (ProtectionSettingsManager) ((DIDependencyBundle) this.f16752e).m26168b(Reflection.m19809b(ProtectionSettingsManager.class), null);
                }
            }

            /* JADX INFO: renamed from: m1.e$a$J$f */
            /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
            @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
            public /* synthetic */ class f extends AdaptedFunctionReference implements InterfaceC0107a<ProtectionStarter> {
                public f(Object obj) {
                    super(0, obj, DIDependencyBundle.class, "get", "get(Ljava/lang/String;)Ljava/lang/Object;", 0);
                }

                @Override // p016B6.InterfaceC0107a
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final ProtectionStarter invoke() {
                    return (ProtectionStarter) ((DIDependencyBundle) this.f16752e).m26168b(Reflection.m19809b(ProtectionStarter.class), null);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public J(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18323e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final StartupViewModel invoke() {
                return new StartupViewModel(new C7831a(this.f18323e), new b(this.f18323e), (ApplicationSpawnAwaiter) this.f18323e.m26168b(Reflection.m19809b(ApplicationSpawnAwaiter.class), null), new c(this.f18323e), new d(this.f18323e), new e(this.f18323e), new f(this.f18323e), true, (Threading) this.f18323e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$K */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LX1/a;", "a", "()LX1/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class K extends Lambda implements InterfaceC0107a<BrowsingSecurityViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18324e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public K(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18324e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final BrowsingSecurityViewModel invoke() {
                return new BrowsingSecurityViewModel((PlusManager) this.f18324e.m26168b(Reflection.m19809b(PlusManager.class), null), (FilteringManager) this.f18324e.m26168b(Reflection.m19809b(FilteringManager.class), null), (EventsManager) this.f18324e.m26168b(Reflection.m19809b(EventsManager.class), null), (Threading) this.f18324e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$L */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/a;", "a", "()Lb2/a;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class L extends Lambda implements InterfaceC0107a<TvAboutLicenseViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18325e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public L(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18325e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvAboutLicenseViewModel invoke() {
                return new TvAboutLicenseViewModel((Links) this.f18325e.m26168b(Reflection.m19809b(Links.class), null), (PlusManager) this.f18325e.m26168b(Reflection.m19809b(PlusManager.class), null), (Bus) this.f18325e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18325e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$M */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/b;", "a", "()Lb2/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class M extends Lambda implements InterfaceC0107a<TvAdBlockingViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18326e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public M(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18326e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvAdBlockingViewModel invoke() {
                return new TvAdBlockingViewModel((FilteringManager) this.f18326e.m26168b(Reflection.m19809b(FilteringManager.class), null), (Threading) this.f18326e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$N */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/c;", "a", "()Lb2/c;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class N extends Lambda implements InterfaceC0107a<TvAdGuardVpnViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18327e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public N(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18327e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvAdGuardVpnViewModel invoke() {
                return new TvAdGuardVpnViewModel((Links) this.f18327e.m26168b(Reflection.m19809b(Links.class), null), (SettingsManager) this.f18327e.m26168b(Reflection.m19809b(SettingsManager.class), null), (AppStoreDetector) this.f18327e.m26168b(Reflection.m19809b(AppStoreDetector.class), null), (IntegrationManager) this.f18327e.m26168b(Reflection.m19809b(IntegrationManager.class), null), (Bus) this.f18327e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18327e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/d;", "a", "()Lb2/d;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C7832a extends Lambda implements InterfaceC0107a<TvAddUserRuleViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18328e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7832a(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18328e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvAddUserRuleViewModel invoke() {
                return new TvAddUserRuleViewModel((FilteringManager) this.f18328e.m26168b(Reflection.m19809b(FilteringManager.class), null), (DnsFilteringManager) this.f18328e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Threading) this.f18328e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$b, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/e;", "a", "()Lb2/e;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8069b extends Lambda implements InterfaceC0107a<TvAppsManagementViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18329e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8069b(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18329e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvAppsManagementViewModel invoke() {
                return new TvAppsManagementViewModel((AppsProvider) this.f18329e.m26168b(Reflection.m19809b(AppsProvider.class), null), (FilteringManager) this.f18329e.m26168b(Reflection.m19809b(FilteringManager.class), null), (Bus) this.f18329e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18329e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$c, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/f;", "a", "()Lb2/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8070c extends Lambda implements InterfaceC0107a<TvDialogAboutViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ C7566g f18330e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ DIDependencyBundle f18331i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8070c(C7566g c7566g, DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18330e = c7566g;
                this.f18331i = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogAboutViewModel invoke() {
                return new TvDialogAboutViewModel(this.f18330e.getCh.qos.logback.core.CoreConstants.CONTEXT_SCOPE_VALUE java.lang.String(), (Threading) this.f18331i.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$d, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/g;", "a", "()Lb2/g;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8071d extends Lambda implements InterfaceC0107a<TvDialogAdGuardVpnQrViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18332e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8071d(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18332e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogAdGuardVpnQrViewModel invoke() {
                return new TvDialogAdGuardVpnQrViewModel((Links) this.f18332e.m26168b(Reflection.m19809b(Links.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$e, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/h;", "a", "()Lb2/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8072e extends Lambda implements InterfaceC0107a<TvDialogAddCustomServerViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18333e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8072e(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18333e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogAddCustomServerViewModel invoke() {
                return new TvDialogAddCustomServerViewModel((DnsFilteringManager) this.f18333e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Bus) this.f18333e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18333e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$f, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/i;", "a", "()Lb2/i;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8073f extends Lambda implements InterfaceC0107a<TvDialogAdvancedViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18334e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8073f(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18334e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogAdvancedViewModel invoke() {
                return new TvDialogAdvancedViewModel((VpnSettingsManager) this.f18334e.m26168b(Reflection.m19809b(VpnSettingsManager.class), null), (Threading) this.f18334e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$g, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/j;", "a", "()Lb2/j;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8074g extends Lambda implements InterfaceC0107a<TvDialogAllowlistAddItemViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18335e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8074g(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18335e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogAllowlistAddItemViewModel invoke() {
                return new TvDialogAllowlistAddItemViewModel((FilteringManager) this.f18335e.m26168b(Reflection.m19809b(FilteringManager.class), null), (Threading) this.f18335e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$h, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/k;", "a", "()Lb2/k;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8075h extends Lambda implements InterfaceC0107a<TvDialogAllowlistRemoveItemViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18336e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8075h(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18336e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogAllowlistRemoveItemViewModel invoke() {
                return new TvDialogAllowlistRemoveItemViewModel((FilteringManager) this.f18336e.m26168b(Reflection.m19809b(FilteringManager.class), null), (Threading) this.f18336e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$i, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/l;", "a", "()Lb2/l;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8076i extends Lambda implements InterfaceC0107a<TvDialogAllowlistViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18337e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8076i(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18337e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogAllowlistViewModel invoke() {
                return new TvDialogAllowlistViewModel((FilteringManager) this.f18337e.m26168b(Reflection.m19809b(FilteringManager.class), null), (Threading) this.f18337e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$j, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/m;", "a", "()Lb2/m;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8077j extends Lambda implements InterfaceC0107a<TvDialogClearStatisticsViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18338e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8077j(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18338e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogClearStatisticsViewModel invoke() {
                return new TvDialogClearStatisticsViewModel((BatteryManager) this.f18338e.m26168b(Reflection.m19809b(BatteryManager.class), null), (StatisticsManager) this.f18338e.m26168b(Reflection.m19809b(StatisticsManager.class), null), (FilteringLogManager) this.f18338e.m26168b(Reflection.m19809b(FilteringLogManager.class), null), (Threading) this.f18338e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$k, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LQ1/h;", "a", "()LQ1/h;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8078k extends Lambda implements InterfaceC0107a<NotificationIntentFactory> {

            /* JADX INFO: renamed from: e */
            public static final C8078k f18339e = new C8078k();

            public C8078k() {
                super(0);
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final NotificationIntentFactory invoke() {
                return new TvNotificationIntentFactory();
            }
        }

        /* JADX INFO: renamed from: m1.e$a$l, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/n;", "a", "()Lb2/n;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8079l extends Lambda implements InterfaceC0107a<TvDialogDisableIntegrationViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18340e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8079l(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18340e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogDisableIntegrationViewModel invoke() {
                return new TvDialogDisableIntegrationViewModel((IntegrationManager) this.f18340e.m26168b(Reflection.m19809b(IntegrationManager.class), null), (Threading) this.f18340e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$m, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/o;", "a", "()Lb2/o;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8080m extends Lambda implements InterfaceC0107a<TvDialogDnsServersListViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18341e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8080m(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18341e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogDnsServersListViewModel invoke() {
                return new TvDialogDnsServersListViewModel((DnsFilteringManager) this.f18341e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (DnsServersManager) this.f18341e.m26168b(Reflection.m19809b(DnsServersManager.class), null), (Bus) this.f18341e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18341e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$n, reason: case insensitive filesystem */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/p;", "a", "()Lb2/p;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class C8081n extends Lambda implements InterfaceC0107a<TvDialogPurchaseViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18342e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C8081n(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18342e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogPurchaseViewModel invoke() {
                return new TvDialogPurchaseViewModel((Links) this.f18342e.m26168b(Reflection.m19809b(Links.class), null), (PlusManager) this.f18342e.m26168b(Reflection.m19809b(PlusManager.class), null), (SettingsManager) this.f18342e.m26168b(Reflection.m19809b(SettingsManager.class), null), (Threading) this.f18342e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$o */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/q;", "a", "()Lb2/q;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class o extends Lambda implements InterfaceC0107a<TvDialogQrLogInViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18343e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public o(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18343e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogQrLogInViewModel invoke() {
                return new TvDialogQrLogInViewModel((PlusManager) this.f18343e.m26168b(Reflection.m19809b(PlusManager.class), null), (Links) this.f18343e.m26168b(Reflection.m19809b(Links.class), null), (SettingsManager) this.f18343e.m26168b(Reflection.m19809b(SettingsManager.class), null), (Threading) this.f18343e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$p */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/r;", "a", "()Lb2/r;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class p extends Lambda implements InterfaceC0107a<TvDialogRemoveCustomServersViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18344e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public p(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18344e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogRemoveCustomServersViewModel invoke() {
                return new TvDialogRemoveCustomServersViewModel((DnsFilteringManager) this.f18344e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Threading) this.f18344e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$q */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/s;", "a", "()Lb2/s;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class q extends Lambda implements InterfaceC0107a<TvDialogRenewViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18345e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public q(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18345e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogRenewViewModel invoke() {
                return new TvDialogRenewViewModel((Links) this.f18345e.m26168b(Reflection.m19809b(Links.class), null), (PlusManager) this.f18345e.m26168b(Reflection.m19809b(PlusManager.class), null), (Threading) this.f18345e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$r */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/t;", "a", "()Lb2/t;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class r extends Lambda implements InterfaceC0107a<TvDialogUpdatesViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18346e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public r(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18346e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogUpdatesViewModel invoke() {
                return new TvDialogUpdatesViewModel((UpdateManager2) this.f18346e.m26168b(Reflection.m19809b(UpdateManager2.class), null), (ApplicationUpdateManager) this.f18346e.m26168b(Reflection.m19809b(ApplicationUpdateManager.class), null), (FilteringManager) this.f18346e.m26168b(Reflection.m19809b(FilteringManager.class), null), (PlusManager) this.f18346e.m26168b(Reflection.m19809b(PlusManager.class), null), (DnsFilteringManager) this.f18346e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Threading) this.f18346e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$s */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/u;", "a", "()Lb2/u;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class s extends Lambda implements InterfaceC0107a<TvDialogUpgradeLicenseViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18347e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public s(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18347e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDialogUpgradeLicenseViewModel invoke() {
                return new TvDialogUpgradeLicenseViewModel((Links) this.f18347e.m26168b(Reflection.m19809b(Links.class), null), (SettingsManager) this.f18347e.m26168b(Reflection.m19809b(SettingsManager.class), null), (PlusManager) this.f18347e.m26168b(Reflection.m19809b(PlusManager.class), null), (Threading) this.f18347e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$t */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/v;", "a", "()Lb2/v;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class t extends Lambda implements InterfaceC0107a<TvDnsProtectionViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18348e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public t(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18348e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvDnsProtectionViewModel invoke() {
                return new TvDnsProtectionViewModel((DnsFilteringManager) this.f18348e.m26168b(Reflection.m19809b(DnsFilteringManager.class), null), (Threading) this.f18348e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$u */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/w;", "a", "()Lb2/w;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class u extends Lambda implements InterfaceC0107a<TvHomeViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18349e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public u(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18349e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvHomeViewModel invoke() {
                return new TvHomeViewModel((StatisticsManager) this.f18349e.m26168b(Reflection.m19809b(StatisticsManager.class), null), (PlusManager) this.f18349e.m26168b(Reflection.m19809b(PlusManager.class), null), (ProtectionManager) this.f18349e.m26168b(Reflection.m19809b(ProtectionManager.class), null), (Bus) this.f18349e.m26168b(Reflection.m19809b(Bus.class), null), (IntegrationManager) this.f18349e.m26168b(Reflection.m19809b(IntegrationManager.class), null), (UiSettingsManager) this.f18349e.m26168b(Reflection.m19809b(UiSettingsManager.class), null), (Threading) this.f18349e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$v */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LQ1/f;", "a", "()LQ1/f;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class v extends Lambda implements InterfaceC0107a<DeepLinkHandler> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18350e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public v(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18350e = dIDependencyBundle;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final DeepLinkHandler invoke() {
                return new TvDeepLinkHandler((Bus) this.f18350e.m26168b(Reflection.m19809b(Bus.class), null), null, 2, 0 == true ? 1 : 0);
            }
        }

        /* JADX INFO: renamed from: m1.e$a$w */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"LX1/b;", "a", "()LX1/b;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class w extends Lambda implements InterfaceC0107a<TvLicenseOrTrialExpiredViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18351e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public w(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18351e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvLicenseOrTrialExpiredViewModel invoke() {
                return new TvLicenseOrTrialExpiredViewModel((StatisticsManager) this.f18351e.m26168b(Reflection.m19809b(StatisticsManager.class), null), (UiSettingsManager) this.f18351e.m26168b(Reflection.m19809b(UiSettingsManager.class), null), (ProtectionManager) this.f18351e.m26168b(Reflection.m19809b(ProtectionManager.class), null), (PlusManager) this.f18351e.m26168b(Reflection.m19809b(PlusManager.class), null), (Bus) this.f18351e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18351e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$x */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/x;", "a", "()Lb2/x;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class x extends Lambda implements InterfaceC0107a<TvLogInLicenseKeyViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18352e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public x(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18352e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvLogInLicenseKeyViewModel invoke() {
                return new TvLogInLicenseKeyViewModel((PlusManager) this.f18352e.m26168b(Reflection.m19809b(PlusManager.class), null), (Threading) this.f18352e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$y */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/y;", "a", "()Lb2/y;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class y extends Lambda implements InterfaceC0107a<TvLogInViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18353e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public y(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18353e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvLogInViewModel invoke() {
                return new TvLogInViewModel((PlusManager) this.f18353e.m26168b(Reflection.m19809b(PlusManager.class), null), (Links) this.f18353e.m26168b(Reflection.m19809b(Links.class), null), (SettingsManager) this.f18353e.m26168b(Reflection.m19809b(SettingsManager.class), null), (Bus) this.f18353e.m26168b(Reflection.m19809b(Bus.class), null), (Threading) this.f18353e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        /* JADX INFO: renamed from: m1.e$a$z */
        /* JADX INFO: compiled from: PlatformRespawnConfigurator.kt */
        @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lb2/z;", "a", "()Lb2/z;"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class z extends Lambda implements InterfaceC0107a<TvOnboardingBrowsingSecurityViewModel> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ DIDependencyBundle f18354e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public z(DIDependencyBundle dIDependencyBundle) {
                super(0);
                this.f18354e = dIDependencyBundle;
            }

            @Override // p016B6.InterfaceC0107a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final TvOnboardingBrowsingSecurityViewModel invoke() {
                return new TvOnboardingBrowsingSecurityViewModel((SettingsManager) this.f18354e.m26168b(Reflection.m19809b(SettingsManager.class), null), (Threading) this.f18354e.m26168b(Reflection.m19809b(Threading.class), null));
            }
        }

        public a() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m21376a(DIDependencyBundle inflate, C7566g it) {
            Intrinsics.m19859f(inflate, "$this$inflate");
            Intrinsics.m19859f(it, "it");
            inflate.m26167a(Reflection.m19809b(NotificationIntentFactory.class), C8078k.f18339e);
            inflate.m26167a(Reflection.m19809b(DeepLinkHandler.class), new v(inflate));
            inflate.m26167a(Reflection.m19809b(AppThemeResolver.class), new G(inflate));
            inflate.m26167a(Reflection.m19809b(StartupRedirector.class), I.f18322e);
            inflate.m26167a(Reflection.m19809b(StartupViewModel.class), new J(inflate));
            inflate.m26167a(Reflection.m19809b(BrowsingSecurityViewModel.class), new K(inflate));
            inflate.m26167a(Reflection.m19809b(TvAboutLicenseViewModel.class), new L(inflate));
            inflate.m26167a(Reflection.m19809b(TvAdBlockingViewModel.class), new M(inflate));
            inflate.m26167a(Reflection.m19809b(TvAdGuardVpnViewModel.class), new N(inflate));
            inflate.m26167a(Reflection.m19809b(TvAddUserRuleViewModel.class), new C7832a(inflate));
            inflate.m26167a(Reflection.m19809b(TvAppsManagementViewModel.class), new C8069b(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogAboutViewModel.class), new C8070c(it, inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogAdGuardVpnQrViewModel.class), new C8071d(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogAddCustomServerViewModel.class), new C8072e(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogAdvancedViewModel.class), new C8073f(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogAllowlistAddItemViewModel.class), new C8074g(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogAllowlistRemoveItemViewModel.class), new C8075h(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogAllowlistViewModel.class), new C8076i(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogClearStatisticsViewModel.class), new C8077j(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogDisableIntegrationViewModel.class), new C8079l(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogDnsServersListViewModel.class), new C8080m(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogPurchaseViewModel.class), new C8081n(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogQrLogInViewModel.class), new o(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogRemoveCustomServersViewModel.class), new p(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogRenewViewModel.class), new q(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogUpdatesViewModel.class), new r(inflate));
            inflate.m26167a(Reflection.m19809b(TvDialogUpgradeLicenseViewModel.class), new s(inflate));
            inflate.m26167a(Reflection.m19809b(TvDnsProtectionViewModel.class), new t(inflate));
            inflate.m26167a(Reflection.m19809b(TvHomeViewModel.class), new u(inflate));
            inflate.m26167a(Reflection.m19809b(TvLicenseOrTrialExpiredViewModel.class), new w(inflate));
            inflate.m26167a(Reflection.m19809b(TvLogInLicenseKeyViewModel.class), new x(inflate));
            inflate.m26167a(Reflection.m19809b(TvLogInViewModel.class), new y(inflate));
            inflate.m26167a(Reflection.m19809b(TvOnboardingBrowsingSecurityViewModel.class), new z(inflate));
            inflate.m26167a(Reflection.m19809b(TvOnboardingEulaViewModel.class), new A(it, inflate));
            inflate.m26167a(Reflection.m19809b(TvOnboardingPrivacyPolicyViewModel.class), new B(it, inflate));
            inflate.m26167a(Reflection.m19809b(TvRemoveUserRuleViewModel.class), new C(inflate));
            inflate.m26167a(Reflection.m19809b(TvResetLicenseViewModel.class), new D(inflate));
            inflate.m26167a(Reflection.m19809b(TvSuccessLicenseOrTrialActivatedViewModel.class), new E(inflate));
            inflate.m26167a(Reflection.m19809b(TvTrackingProtectionViewModel.class), new F(inflate));
            inflate.m26167a(Reflection.m19809b(TvUserRulesViewModel.class), new H(inflate));
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(DIDependencyBundle dIDependencyBundle, C7566g c7566g) {
            m21376a(dIDependencyBundle, c7566g);
            return Unit.f18551a;
        }
    }

    public /* synthetic */ PlatformRespawnConfigurator(Context context, Threading threading, String str, int i9, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, threading, (i9 & 4) != 0 ? "base" : str);
    }

    @Override // p371m1.BaseRespawnConfigurator, p228Z2.AndroidRespawnConfigurator, p228Z2.CommonRespawnConfigurator, p228Z2.RespawnConfigurator
    /* JADX INFO: renamed from: d */
    public void mo8352d() {
        super.mo8352d();
        DI.m26158h(DI.f21784a, getRequisite(), null, true, a.f18311e, 2, null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PlatformRespawnConfigurator(Context context, Threading threading, String name) {
        super(context, threading, name);
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(threading, "threading");
        Intrinsics.m19859f(name, "name");
    }
}
