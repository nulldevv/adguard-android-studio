package p570o2;

import android.app.Activity;
import android.view.View;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.p298ui.preferences.catalog.flows.FileExportFlow;
import com.adguard.android.storage.LogLevel;
import java.util.List;
import p262a1.SettingsManager;
import p278b2.RelatedToLoggingLevel;
import p278b2.RelatedToLoggingLevelExtensions;
import p315e.C7996l;
import p323e7.Unit;
import p334f7.Collections4;
import p334f7.CollectionsJVM;
import p334f7.SetsJVM;
import p348h.LogLevelManager;
import p403m.AutomationManager;
import p407m3.SerialWorkExecutor2;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p439p2.SettingFlows;
import p488t7.InterfaceC10177a;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: o2.c, reason: use source file name */
/* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u00012\u00020\u0002B/\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lo2/c;", "Lo2/G0;", "Lb2/k0;", "Lm/b;", "automationManager", "La1/a;", "settingsManager", "Lo/a;", "androidPermissionManager", "Lh/g;", "logLevelManager", "Lm3/N;", "threading", "<init>", "(Lm/b;La1/a;Lo/a;Lh/g;Lm3/N;)V", "", "Lo2/y0;", "a", "()Ljava/util/List;", "e", "Lm/b;", IntegerTokenConverter.CONVERTER_KEY, "La1/a;", "j", "Lo/a;", "k", "Lh/g;", "l", "Lm3/N;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdvancedSettingsCatalog implements SettingsCatalog, RelatedToLoggingLevel {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final AutomationManager automationManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final AndroidPermissionManager androidPermissionManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final LogLevelManager logLevelManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Threading threading;

    /* JADX INFO: renamed from: o2.c$a */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a extends Lambda implements InterfaceC10177a<Boolean> {
        public a() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(AdvancedSettingsCatalog.this.automationManager.mo34838N2());
        }
    }

    /* JADX INFO: renamed from: o2.c$b */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"", "it", "Le7/E;", "a", "(Z)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<Boolean, Unit> {
        public b() {
            super(1);
        }

        /* JADX INFO: renamed from: a */
        public final void m35895a(boolean z9) {
            AdvancedSettingsCatalog.this.automationManager.mo34835G8(z9);
        }

        @Override // p568kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Boolean bool) {
            m35895a(bool.booleanValue());
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.c$c */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<SettingText> {
        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            if (AdvancedSettingsCatalog.this.androidPermissionManager.mo35461a()) {
                return null;
            }
            return new SettingText.Resource(C7996l.f30645xh, null, 2, null);
        }
    }

    /* JADX INFO: renamed from: o2.c$d */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class d extends Lambda implements InterfaceC10177a<Boolean> {
        public d() {
            super(0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // p488t7.InterfaceC10177a
        public final Boolean invoke() {
            return Boolean.valueOf(AdvancedSettingsCatalog.this.settingsManager.mo14257P2() && AdvancedSettingsCatalog.this.androidPermissionManager.mo35461a());
        }
    }

    /* JADX INFO: renamed from: o2.c$e */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"", "enabled", "Lo2/z0;", "<anonymous parameter 1>", "Lo2/N0;", "a", "(ZLo2/z0;)Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class e extends Lambda implements Function2<Boolean, SettingHost, ToggleOutcome> {

        /* JADX INFO: renamed from: o2.c$e$a */
        /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ boolean f38251e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ AdvancedSettingsCatalog f38252i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(boolean z9, AdvancedSettingsCatalog advancedSettingsCatalog) {
                super(0);
                this.f38251e = z9;
                this.f38252i = advancedSettingsCatalog;
            }

            @Override // p488t7.InterfaceC10177a
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final ToggleOutcome invoke() {
                if (this.f38251e && !this.f38252i.androidPermissionManager.mo35461a()) {
                    return new ToggleOutcome.ConfirmationRequired(SettingConfirmationRequest.c.f38627a);
                }
                this.f38252i.settingsManager.mo14254M9(this.f38251e);
                return ToggleOutcome.a.f37822a;
            }
        }

        public e() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final ToggleOutcome m35897a(boolean z9, SettingHost settingHost) {
            Intrinsics3.m34267g(settingHost, "<anonymous parameter 1>");
            return C12032c0.m35907d(new a(z9, AdvancedSettingsCatalog.this));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ ToggleOutcome mo40893invoke(Boolean bool, SettingHost settingHost) {
            return m35897a(bool.booleanValue(), settingHost);
        }
    }

    /* JADX INFO: renamed from: o2.c$f */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/F0;", "a", "()Lo2/F0;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class f extends Lambda implements InterfaceC10177a<SettingText> {
        public f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SettingText invoke() {
            return new SettingText.Resource(C7996l.f30301ph, CollectionsJVM.m28616e(new SettingText.Resource(RelatedToLoggingLevelExtensions.m15287a(AdvancedSettingsCatalog.this.settingsManager.mo14283l1()).m27666c().intValue(), null, 2, null)));
        }
    }

    /* JADX INFO: renamed from: o2.c$g */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "sourceView", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class g extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: o2.c$g$a */
        /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
        @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements InterfaceC10177a<Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ AdvancedSettingsCatalog f38255e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ SettingHost f38256i;

            /* JADX INFO: renamed from: j */
            public final /* synthetic */ View f38257j;

            /* JADX INFO: renamed from: o2.c$g$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
            @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C11635a extends Lambda implements InterfaceC10177a<Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ SettingHost f38258e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ AdvancedSettingsCatalog f38259i;

                /* JADX INFO: renamed from: j */
                public final /* synthetic */ LogLevel f38260j;

                /* JADX INFO: renamed from: k */
                public final /* synthetic */ View f38261k;

                /* JADX INFO: renamed from: o2.c$g$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
                @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"Lcom/adguard/android/storage/LogLevel;", "logLevel", "Le7/E;", "a", "(Lcom/adguard/android/storage/LogLevel;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
                public static final class C11636a extends Lambda implements Function1<LogLevel, Unit> {

                    /* JADX INFO: renamed from: e */
                    public final /* synthetic */ SettingHost f38262e;

                    /* JADX INFO: renamed from: i */
                    public final /* synthetic */ AdvancedSettingsCatalog f38263i;

                    /* JADX INFO: renamed from: o2.c$g$a$a$a$a, reason: collision with other inner class name */
                    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
                    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lo2/N0;", "a", "()Lo2/N0;"}, m34210k = 3, m34211mv = {1, 9, 0})
                    public static final class C11637a extends Lambda implements InterfaceC10177a<ToggleOutcome> {

                        /* JADX INFO: renamed from: e */
                        public final /* synthetic */ AdvancedSettingsCatalog f38264e;

                        /* JADX INFO: renamed from: i */
                        public final /* synthetic */ LogLevel f38265i;

                        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                        public C11637a(AdvancedSettingsCatalog advancedSettingsCatalog, LogLevel logLevel) {
                            super(0);
                            this.f38264e = advancedSettingsCatalog;
                            this.f38265i = logLevel;
                        }

                        @Override // p488t7.InterfaceC10177a
                        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                        public final ToggleOutcome invoke() {
                            this.f38264e.logLevelManager.mo29425a(this.f38265i);
                            return ToggleOutcome.a.f37822a;
                        }
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C11636a(SettingHost settingHost, AdvancedSettingsCatalog advancedSettingsCatalog) {
                        super(1);
                        this.f38262e = settingHost;
                        this.f38263i = advancedSettingsCatalog;
                    }

                    /* JADX INFO: renamed from: a */
                    public final void m35901a(LogLevel logLevel) {
                        Intrinsics3.m34267g(logLevel, "logLevel");
                        C12032c0.m35904a(C12032c0.m35907d(new C11637a(this.f38263i, logLevel)), new SettingKey.Static(StaticSettingId.AdvancedLoggingLevel), this.f38262e);
                    }

                    @Override // p568kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(LogLevel logLevel) {
                        m35901a(logLevel);
                        return Unit.f31232a;
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11635a(SettingHost settingHost, AdvancedSettingsCatalog advancedSettingsCatalog, LogLevel logLevel, View view) {
                    super(0);
                    this.f38258e = settingHost;
                    this.f38259i = advancedSettingsCatalog;
                    this.f38260j = logLevel;
                    this.f38261k = view;
                }

                @Override // p488t7.InterfaceC10177a
                public /* bridge */ /* synthetic */ Unit invoke() {
                    invoke2();
                    return Unit.f31232a;
                }

                /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
                public final void invoke2() {
                    Activity activityMo36149k = this.f38258e.mo36149k();
                    if (activityMo36149k == null) {
                        return;
                    }
                    AdvancedSettingsCatalog advancedSettingsCatalog = this.f38259i;
                    RelatedToLoggingLevelExtensions.m15288b(advancedSettingsCatalog, activityMo36149k, this.f38260j, new C11636a(this.f38258e, advancedSettingsCatalog), this.f38261k);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(AdvancedSettingsCatalog advancedSettingsCatalog, SettingHost settingHost, View view) {
                super(0);
                this.f38255e = advancedSettingsCatalog;
                this.f38256i = settingHost;
                this.f38257j = view;
            }

            @Override // p488t7.InterfaceC10177a
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f31232a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                SerialWorkExecutor2.m34952a(this.f38255e.threading.mo34953a(), new C11635a(this.f38256i, this.f38255e, this.f38255e.settingsManager.mo14283l1(), this.f38257j));
            }
        }

        public g() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m35900a(SettingHost host, View sourceView) {
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(sourceView, "sourceView");
            OutcomeDelivery2.f38448a.m36043b().mo34931d(new a(AdvancedSettingsCatalog.this, host, sourceView));
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35900a(settingHost, view);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: o2.c$h */
    /* JADX INFO: compiled from: AdvancedSettingsCatalog.kt */
    @Metadata(m34208d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"Lo2/z0;", "host", "Landroid/view/View;", "<anonymous parameter 1>", "Le7/E;", "a", "(Lo2/z0;Landroid/view/View;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class h extends Lambda implements Function2<SettingHost, View, Unit> {

        /* JADX INFO: renamed from: e */
        public static final h f38266e = new h();

        public h() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m35903a(SettingHost host, View view) {
            Unit unit;
            FileExportFlow fileExportFlowMo37245c;
            Intrinsics3.m34267g(host, "host");
            Intrinsics3.m34267g(view, "<anonymous parameter 1>");
            SettingFlows settingFlowsMo36139a = host.mo36139a();
            if (settingFlowsMo36139a == null || (fileExportFlowMo37245c = settingFlowsMo36139a.mo37245c()) == null) {
                unit = null;
            } else {
                fileExportFlowMo37245c.m23380u();
                unit = Unit.f31232a;
            }
            if (unit == null) {
                host.mo36144f(SettingRoutes.f37676a.m35483b());
            }
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(SettingHost settingHost, View view) {
            m35903a(settingHost, view);
            return Unit.f31232a;
        }
    }

    public AdvancedSettingsCatalog(AutomationManager automationManager, SettingsManager settingsManager, AndroidPermissionManager androidPermissionManager, LogLevelManager logLevelManager, Threading threading) {
        Intrinsics3.m34267g(automationManager, "automationManager");
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
        Intrinsics3.m34267g(logLevelManager, "logLevelManager");
        Intrinsics3.m34267g(threading, "threading");
        this.automationManager = automationManager;
        this.settingsManager = settingsManager;
        this.androidPermissionManager = androidPermissionManager;
        this.logLevelManager = logLevelManager;
        this.threading = threading;
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: a */
    public List<SettingDescriptor> mo35527a() {
        SettingKey.Static r10 = new SettingKey.Static(StaticSettingId.AdvancedAutomation);
        SettingCategories settingCategories = SettingCategories.f38571a;
        SettingCategory settingCategoryM36155b = settingCategories.m36155b();
        SettingText.Resource resource = new SettingText.Resource(C7996l.f29872fh, null, 2, null);
        SettingText.Resource resource2 = new SettingText.Resource(C7996l.f29829eh, null, 2, null);
        RowDynamic rowDynamic = new RowDynamic(null, null, null, null, null, SetsJVM.m28320c(new SettingKey.Static(StaticSettingId.AutomationEnabled)), SetsJVM.m28320c(StorageKey2.AutomationEnabled), null, 159, null);
        SettingRoutes settingRoutes = SettingRoutes.f37676a;
        return Collections4.m28627p(new SettingDescriptor(r10, settingCategoryM36155b, resource, resource2, null, null, null, Function0.m35598a(settingRoutes.m35484c(), new a(), new b()), rowDynamic, false, 624, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.AdvancedWatchdog), settingCategories.m36155b(), new SettingText.Resource(C7996l.f30731zh, null, 2, null), new SettingText.Resource(C7996l.f30688yh, null, 2, null), null, null, null, new SettingBehavior.NavigationWithToggle(settingRoutes.m35497p(), new SettingBehavior.Switch(new d(), new e())), new RowDynamic(null, new c(), null, null, null, null, SetsJVM.m28320c(StorageKey2.WatchdogEnabled), null, 189, null), false, 624, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.AdvancedLoggingLevel), settingCategories.m36155b(), new SettingText.Resource(C7996l.f30473th, null, 2, null), null, null, null, null, new SettingBehavior.Action(new SettingBehavior.BodyAction(new g())), new RowDynamic(new f(), null, null, null, null, null, SetsJVM.m28320c(StorageKey2.LogLevel), null, 190, null), false, 632, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.AdvancedExportLogs), settingCategories.m36155b(), new SettingText.Resource(C7996l.f30172mh, null, 2, null), null, null, null, null, new SettingBehavior.Action(new SettingBehavior.BodyAction(h.f38266e)), null, false, 888, null), new SettingDescriptor(new SettingKey.Static(StaticSettingId.AdvancedLowLevel), settingCategories.m36155b(), new SettingText.Resource(C7996l.f30559vh, null, 2, null), new SettingText.Resource(C7996l.f30516uh, null, 2, null), null, null, null, new SettingBehavior.Navigation(settingRoutes.m35492k()), null, false, 880, null));
    }

    @Override // p570o2.SettingsCatalog
    /* JADX INFO: renamed from: b */
    public List<CatalogRow> mo35528b(CatalogStore catalogStore) {
        return SettingsCatalog.a.m35529a(this, catalogStore);
    }
}
