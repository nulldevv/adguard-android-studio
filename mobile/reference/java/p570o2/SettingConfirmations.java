package p570o2;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.p298ui.activity.PromoActivity;
import p026C5.C0280c;
import p032D1.Links;
import p090J.HttpsFilteringManager;
import p094J3.EventRefPage;
import p161Q0.ProcessManager;
import p251Z0.SamsungPayManager;
import p266a5.Snack;
import p278b2.HttpsCertificateActivation;
import p278b2.RelatedToWatchdog;
import p278b2.RelatedToWatchdogExtension;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.CollectionsJVM;
import p343g5.Navigation2;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p437p0.LocalizationManager;
import p438p1.FilterWithMeta;
import p488t7.InterfaceC10177a;
import p494u2.RelatedToAnnoyanceFiltersConsent;
import p494u2.RelatedToAnnoyanceFiltersConsentExtensions4;
import p528x3.BundleExtensions;
import p534y.DnsFilteringManager;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.x0, reason: use source file name */
/* JADX INFO: compiled from: SettingConfirmations.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000f\u0018\u00002\u00020\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u0017\u0010 \u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b \u0010\u001fJ\u000f\u0010!\u001a\u00020\u001bH\u0002¢\u0006\u0004\b!\u0010\"J\u0017\u0010#\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b#\u0010\u001fJ\u0017\u0010$\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b$\u0010\u001fJ\u001f\u0010&\u001a\u00020\u001b2\u0006\u0010\u0018\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b&\u0010'J\u001f\u0010*\u001a\u00020\u001b2\u0006\u0010)\u001a\u00020(2\u0006\u0010\u001a\u001a\u00020\u0019H\u0002¢\u0006\u0004\b*\u0010+R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010-R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010/R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u00100R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u00101R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b*\u00102R\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u00103R\u0014\u0010\u0010\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u00104R\u0014\u0010\u0012\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b#\u00105R\u0014\u0010\u0014\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u00106¨\u00067"}, m34209d2 = {"Lo2/x0;", "Lb2/m0;", "Lu2/f;", "Ly/c;", "dnsFilteringManager", "LJ/i;", "httpsFilteringManager", "LQ0/a;", "processManager", "Lo/a;", "androidPermissionManager", "LZ0/a;", "samsungPayManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "LD1/h;", "links", "Lp0/a;", "localizationManager", "Lm3/N;", "threading", "<init>", "(Ly/c;LJ/i;LQ0/a;Lo/a;LZ0/a;Lcom/adguard/android/management/filtering/a;LD1/h;Lp0/a;Lm3/N;)V", "Lo2/w0;", "request", "Lo2/z0;", "host", "Le7/E;", "j", "(Lo2/w0;Lo2/z0;)V", "k", "(Lo2/z0;)V", "m", "n", "()V", "o", "p", "Lo2/w0$g;", "q", "(Lo2/w0$g;Lo2/z0;)V", "", "filterId", "l", "(ILo2/z0;)V", "e", "Ly/c;", IntegerTokenConverter.CONVERTER_KEY, "LJ/i;", "LQ0/a;", "Lo/a;", "LZ0/a;", "Lcom/adguard/android/management/filtering/a;", "LD1/h;", "Lp0/a;", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class SettingConfirmations implements RelatedToWatchdog, RelatedToAnnoyanceFiltersConsent {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final DnsFilteringManager dnsFilteringManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final HttpsFilteringManager httpsFilteringManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final ProcessManager processManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final SamsungPayManager samsungPayManager;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public final Links links;

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public final LocalizationManager localizationManager;

    /* JADX INFO: renamed from: p, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o2.x0$a */
    /* JADX INFO: compiled from: SettingConfirmations.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Activity f38647e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ View f38648i;

        /* JADX INFO: renamed from: o2.x0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SettingConfirmations.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class C11656a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ View f38649e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C11656a(View view) {
                super(0);
                this.f38649e = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((Snack) new Snack(this.f38649e).m14362r(C7996l.f28828Gs)).m14369y();
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(Activity activity, View view) {
            super(0);
            this.f38647e = activity;
            this.f38648i = view;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Navigation2.m29029i(Navigation2.f32346a, this.f38647e, new C11656a(this.f38648i), null, 4, null);
        }
    }

    /* JADX INFO: renamed from: o2.x0$b */
    /* JADX INFO: compiled from: SettingConfirmations.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ int f38651i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SettingHost f38652j;

        /* JADX INFO: renamed from: o2.x0$b$a */
        /* JADX INFO: compiled from: SettingConfirmations.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ FilterWithMeta f38653e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38654i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ SettingConfirmations f38655j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ String f38656k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ int f38657l;

            /* JADX INFO: renamed from: o2.x0$b$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SettingConfirmations.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11657a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11657a f38658e = new C11657a();

                public C11657a() {
                    super(0);
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }
            }

            /* JADX INFO: renamed from: o2.x0$b$a$b, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SettingConfirmations.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11658b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public static final C11658b f38659e = new C11658b();

                public C11658b() {
                    super(0);
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                }
            }

            /* JADX INFO: renamed from: o2.x0$b$a$c */
            /* JADX INFO: compiled from: SettingConfirmations.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class c extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingConfirmations f38660e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ int f38661i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ FilterWithMeta f38662j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ SettingHost f38663k;

                /* JADX INFO: renamed from: o2.x0$b$a$c$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SettingConfirmations.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11659a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ SettingConfirmations f38664e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ int f38665i;

                    /* JADX INFO: renamed from: j */
                    public final /* synthetic */ FilterWithMeta f38666j;

                    /* JADX INFO: renamed from: k */
                    public final /* synthetic */ SettingHost f38667k;

                    /* JADX INFO: renamed from: o2.x0$b$a$c$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: SettingConfirmations.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11660a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ int f38668e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ SettingHost f38669i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11660a(int i10, SettingHost settingHost) {
                            super(0);
                            this.f38668e = i10;
                            this.f38669i = settingHost;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C12032c0.m35904a(ToggleOutcome.a.f37822a, new SettingKey.Filter(this.f38668e), this.f38669i);
                        }
                    }

                    /* JADX INFO: renamed from: o2.x0$b$a$c$a$b, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: SettingConfirmations.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11661b extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ Throwable f38670e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ int f38671i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ SettingHost f38672j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11661b(Throwable th, int i10, SettingHost settingHost) {
                            super(0);
                            this.f38670e = th;
                            this.f38671i = i10;
                            this.f38672j = settingHost;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            C12032c0.m35904a(new ToggleOutcome.Failed(this.f38670e), new SettingKey.Filter(this.f38671i), this.f38672j);
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11659a(SettingConfirmations settingConfirmations, int i10, FilterWithMeta filterWithMeta, SettingHost settingHost) {
                        super(0);
                        this.f38664e = settingConfirmations;
                        this.f38665i = i10;
                        this.f38666j = filterWithMeta;
                        this.f38667k = settingHost;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        try {
                            this.f38664e.filteringManager.mo16490L9(CollectionsJVM.m28616e(Integer.valueOf(this.f38665i)));
                            this.f38664e.filteringManager.mo16513Y9(this.f38666j, true);
                            SerialWorkExecutor2.m34952a(this.f38664e.threading.mo34953a(), new C11660a(this.f38665i, this.f38667k));
                        } catch (Throwable th) {
                            SerialWorkExecutor2.m34952a(this.f38664e.threading.mo34953a(), new C11661b(th, this.f38665i, this.f38667k));
                        }
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public c(SettingConfirmations settingConfirmations, int i10, FilterWithMeta filterWithMeta, SettingHost settingHost) {
                    super(0);
                    this.f38660e = settingConfirmations;
                    this.f38661i = i10;
                    this.f38662j = filterWithMeta;
                    this.f38663k = settingHost;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11659a(this.f38660e, this.f38661i, this.f38662j, this.f38663k));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(FilterWithMeta filterWithMeta, SettingHost settingHost, SettingConfirmations settingConfirmations, String str, int i10) {
                super(0);
                this.f38653e = filterWithMeta;
                this.f38654i = settingHost;
                this.f38655j = settingConfirmations;
                this.f38656k = str;
                this.f38657l = i10;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                Activity activityMo36149k;
                View viewMo36147i;
                if (this.f38653e == null || (activityMo36149k = this.f38654i.mo36149k()) == null || (viewMo36147i = this.f38654i.mo36147i()) == null) {
                    return;
                }
                RelatedToAnnoyanceFiltersConsentExtensions4.m38293e(this.f38655j, new C0280c(activityMo36149k), CollectionsJVM.m28616e(this.f38653e), this.f38656k, this.f38655j.localizationManager, viewMo36147i, C11657a.f38658e, C11658b.f38659e, new c(this.f38655j, this.f38657l, this.f38653e, this.f38654i));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(int i10, SettingHost settingHost) {
            super(0);
            this.f38651i = i10;
            this.f38652j = settingHost;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SerialWorkExecutor2.m34952a(SettingConfirmations.this.threading.mo34953a(), new a(SettingConfirmations.this.filteringManager.mo16488L3(this.f38651i), this.f38652j, SettingConfirmations.this, SettingConfirmations.this.links.mo1652i(), this.f38651i));
        }
    }

    /* JADX INFO: renamed from: o2.x0$c */
    /* JADX INFO: compiled from: SettingConfirmations.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SettingConfirmations.this.dnsFilteringManager.mo40053L6(true);
        }
    }

    /* JADX INFO: renamed from: o2.x0$d */
    /* JADX INFO: compiled from: SettingConfirmations.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingHost f38675i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(SettingHost settingHost) {
            super(0);
            this.f38675i = settingHost;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SettingConfirmations.this.httpsFilteringManager.mo6563R7(true);
            C12032c0.m35905b(this.f38675i, new SettingKey.Static(StaticSettingId.HttpsFilteringEnabled), ToggleOutcome.a.f37822a);
        }
    }

    /* JADX INFO: renamed from: o2.x0$e */
    /* JADX INFO: compiled from: SettingConfirmations.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ SettingHost f38677i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ SettingConfirmationRequest.SamsungPayPermissions f38678j;

        /* JADX INFO: renamed from: o2.x0$e$a */
        /* JADX INFO: compiled from: SettingConfirmations.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ SettingHost f38679e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingConfirmationRequest.SamsungPayPermissions f38680i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ boolean f38681j;

            /* JADX INFO: renamed from: k */
            public final /* synthetic */ boolean f38682k;

            /* JADX INFO: renamed from: l */
            public final /* synthetic */ SettingConfirmations f38683l;

            /* JADX INFO: renamed from: o2.x0$e$a$a, reason: from Kotlin metadata */
            /* JADX INFO: compiled from: SettingConfirmations.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0018\u0010\u0003\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function2;", "", "Le7/E;", "onRead", "a", "(Lkotlin/jvm/functions/Function2;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class Function2 extends Lambda implements Function1<p568kotlin.jvm.functions.Function2<? super Boolean, ? super Boolean, ? extends Unit>, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingConfirmations f38684e;

                /* JADX INFO: renamed from: o2.x0$e$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SettingConfirmations.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11662a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ SettingConfirmations f38685e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ p568kotlin.jvm.functions.Function2<Boolean, Boolean, Unit> f38686i;

                    /* JADX INFO: renamed from: o2.x0$e$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: SettingConfirmations.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11663a extends Lambda implements InterfaceC10177a<Unit> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ p568kotlin.jvm.functions.Function2<Boolean, Boolean, Unit> f38687e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ boolean f38688i;

                        /* JADX INFO: renamed from: j */
                        public final /* synthetic */ boolean f38689j;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        /* JADX WARN: Multi-variable type inference failed */
                        public C11663a(p568kotlin.jvm.functions.Function2<? super Boolean, ? super Boolean, Unit> function2, boolean z9, boolean z10) {
                            super(0);
                            this.f38687e = function2;
                            this.f38688i = z9;
                            this.f38689j = z10;
                        }

                        @Override // p488t7.InterfaceC10177a
                        public /* bridge */ /* synthetic */ Unit invoke() {
                            invoke2();
                            return Unit.f31232a;
                        }

                        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                        public final void invoke2() {
                            this.f38687e.mo40893invoke(Boolean.valueOf(this.f38688i), Boolean.valueOf(this.f38689j));
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    public C11662a(SettingConfirmations settingConfirmations, p568kotlin.jvm.functions.Function2<? super Boolean, ? super Boolean, Unit> function2) {
                        super(0);
                        this.f38685e = settingConfirmations;
                        this.f38686i = function2;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        SerialWorkExecutor2.m34952a(this.f38685e.threading.mo34953a(), new C11663a(this.f38686i, this.f38685e.processManager.mo10118b(), this.f38685e.androidPermissionManager.mo35461a()));
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public Function2(SettingConfirmations settingConfirmations) {
                    super(1);
                    this.f38684e = settingConfirmations;
                }

                /* JADX INFO: renamed from: a */
                public final void m36221a(p568kotlin.jvm.functions.Function2<? super Boolean, ? super Boolean, Unit> onRead) {
                    Intrinsics3.m34267g(onRead, "onRead");
                    OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11662a(this.f38684e, onRead));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function2<? super Boolean, ? super Boolean, ? extends Unit> function2) {
                    m36221a(function2);
                    return Unit.f31232a;
                }
            }

            /* JADX INFO: renamed from: o2.x0$e$a$b */
            /* JADX INFO: compiled from: SettingConfirmations.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class b extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingConfirmations f38690e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ SettingHost f38691i;

                /* JADX INFO: renamed from: o2.x0$e$a$b$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: SettingConfirmations.kt */
                @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11664a extends Lambda implements InterfaceC10177a<Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ SettingConfirmations f38692e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ SettingHost f38693i;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11664a(SettingConfirmations settingConfirmations, SettingHost settingHost) {
                        super(0);
                        this.f38692e = settingConfirmations;
                        this.f38693i = settingHost;
                    }

                    @Override // p488t7.InterfaceC10177a
                    public /* bridge */ /* synthetic */ Unit invoke() {
                        invoke2();
                        return Unit.f31232a;
                    }

                    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2() {
                        this.f38692e.samsungPayManager.mo13948A9(true);
                        C12032c0.m35905b(this.f38693i, new SettingKey.Static(StaticSettingId.LowLevelMiscSamsungPayDetection), ToggleOutcome.a.f37822a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(SettingConfirmations settingConfirmations, SettingHost settingHost) {
                    super(0);
                    this.f38690e = settingConfirmations;
                    this.f38691i = settingHost;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    OutcomeDelivery2.f38448a.m36043b().mo34931d(new C11664a(this.f38690e, this.f38691i));
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(SettingHost settingHost, SettingConfirmationRequest.SamsungPayPermissions samsungPayPermissions, boolean z9, boolean z10, SettingConfirmations settingConfirmations) {
                super(0);
                this.f38679e = settingHost;
                this.f38680i = samsungPayPermissions;
                this.f38681j = z9;
                this.f38682k = z10;
                this.f38683l = settingConfirmations;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                LowLevelSettingActions.f37827a.m35625n(this.f38679e, this.f38680i.getPrivacyUrl(), this.f38681j, this.f38682k, new Function2(this.f38683l), new b(this.f38683l, this.f38679e), (64 & 64) != 0 ? null : null);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(SettingHost settingHost, SettingConfirmationRequest.SamsungPayPermissions samsungPayPermissions) {
            super(0);
            this.f38677i = settingHost;
            this.f38678j = samsungPayPermissions;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            SerialWorkExecutor2.m34952a(SettingConfirmations.this.threading.mo34953a(), new a(this.f38677i, this.f38678j, SettingConfirmations.this.processManager.mo10118b(), SettingConfirmations.this.androidPermissionManager.mo35461a(), SettingConfirmations.this));
        }
    }

    public SettingConfirmations(DnsFilteringManager dnsFilteringManager, HttpsFilteringManager httpsFilteringManager, ProcessManager processManager, AndroidPermissionManager androidPermissionManager, SamsungPayManager samsungPayManager, FilteringManager filteringManager, Links links, LocalizationManager localizationManager, Threading threading) {
        Intrinsics3.m34267g(dnsFilteringManager, "dnsFilteringManager");
        Intrinsics3.m34267g(httpsFilteringManager, "httpsFilteringManager");
        Intrinsics3.m34267g(processManager, "processManager");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(links, "links");
        Intrinsics3.m34267g(localizationManager, "localizationManager");
        Intrinsics3.m34267g(threading, "threading");
        this.dnsFilteringManager = dnsFilteringManager;
        this.httpsFilteringManager = httpsFilteringManager;
        this.processManager = processManager;
        this.androidPermissionManager = androidPermissionManager;
        this.samsungPayManager = samsungPayManager;
        this.filteringManager = filteringManager;
        this.links = links;
        this.localizationManager = localizationManager;
        this.threading = threading;
    }

    /* JADX INFO: renamed from: j */
    public final void m36213j(SettingConfirmationRequest request, SettingHost host) {
        Intrinsics3.m34267g(request, "request");
        Intrinsics3.m34267g(host, "host");
        if (request instanceof SettingConfirmationRequest.AnnoyanceFilterConsent) {
            m36215l(((SettingConfirmationRequest.AnnoyanceFilterConsent) request).getFilterId(), host);
            return;
        }
        if (request instanceof SettingConfirmationRequest.b) {
            m36217n();
            return;
        }
        if (request instanceof SettingConfirmationRequest.c) {
            m36214k(host);
            return;
        }
        if (request instanceof SettingConfirmationRequest.d) {
            m36216m(host);
            return;
        }
        if (request instanceof SettingConfirmationRequest.e) {
            m36218o(host);
        } else if (request instanceof SettingConfirmationRequest.f) {
            m36219p(host);
        } else if (request instanceof SettingConfirmationRequest.SamsungPayPermissions) {
            m36220q((SettingConfirmationRequest.SamsungPayPermissions) request, host);
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m36214k(SettingHost host) {
        View viewMo36147i;
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null || (viewMo36147i = host.mo36147i()) == null) {
            return;
        }
        RelatedToWatchdogExtension.m15305a(this, activityMo36149k, viewMo36147i, new a(activityMo36149k, viewMo36147i));
    }

    /* JADX INFO: renamed from: l */
    public final void m36215l(int filterId, SettingHost host) {
        OutcomeDelivery2.f38448a.m36043b().mo34931d(new b(filterId, host));
    }

    /* JADX INFO: renamed from: m */
    public final void m36216m(SettingHost host) {
        HttpsCertificateActivation.m15313a(host.mo36141c());
    }

    /* JADX INFO: renamed from: n */
    public final void m36217n() {
        OutcomeDelivery2.f38448a.m36043b().mo34931d(new c());
    }

    /* JADX INFO: renamed from: o */
    public final void m36218o(SettingHost host) {
        OutcomeDelivery2.f38448a.m36043b().mo34931d(new d(host));
    }

    /* JADX INFO: renamed from: p */
    public final void m36219p(SettingHost host) {
        Activity activityMo36149k = host.mo36149k();
        if (activityMo36149k == null) {
            return;
        }
        Bundle bundle = new Bundle();
        EventRefPage eventRefPageMo36140b = host.getPromoRefPage();
        if (eventRefPageMo36140b != null) {
            BundleExtensions.m39803i(bundle, eventRefPageMo36140b);
        }
        Navigation2.m29032x(Navigation2.f32346a, activityMo36149k, PromoActivity.class, bundle, null, null, 0, 56, null);
    }

    /* JADX INFO: renamed from: q */
    public final void m36220q(SettingConfirmationRequest.SamsungPayPermissions request, SettingHost host) {
        OutcomeDelivery2.f38448a.m36043b().mo34931d(new e(host, request));
    }
}
