package kotlin;

import android.content.Context;
import android.content.Intent;
import androidx.work.PeriodicWorkRequest;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.spi.ComponentTracker;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.periodic_update.PeriodicUpdateWorker;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob;
import kotlinx.datetime.internal.dateCalculations;
import p010B0.ChannelInfo;
import p010B0.NotificationManager;
import p016B6.InterfaceC0107a;
import p085J3.NotificationBuilderPackager;
import p094K3.PendingIntentPackager;
import p094K3.PendingIntentReceiver;
import p129O2.PeriodicJobFactory;
import p138P2.UpdateState;
import p146Q1.NotificationIntentFactory;
import p146Q1.NotificationRoute;
import p181U0.SettingsManager;
import p289e.C5309d;
import p289e.C5315j;
import p291e1.Finished;
import p291e1.InProgress;
import p291e1.UpdateManager2;
import p294e4.TextHolder;
import p319h.CRLiteManager;
import p329i.ApplicationUpdateManager;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p512P3.NotificationManager2;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: D0.a, reason: use source file name */
/* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@p522kotlin.Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b\u0019\u0018\u0016\u0013\u001f#$%B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017¨\u0006&"}, m19802d2 = {"LD0/a;", "LO2/b;", "LD0/b;", "LU0/a;", "settingsManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lh/e;", "crLiteManager", "Le1/d;", "updateManager", "LB0/c;", "notificationManager", "LQ1/h;", "notificationIntentFactory", "<init>", "(LU0/a;Lcom/adguard/android/management/filtering/a;Lh/e;Le1/d;LB0/c;LQ1/h;)V", "id", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", DateTokenConverter.CONVERTER_KEY, "(LD0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "", "c", "()J", "b", "a", "LU0/a;", "Lcom/adguard/android/management/filtering/a;", "Lh/e;", "Le1/d;", "LD0/a$a;", "e", "LD0/a$a;", "appUpdateAssistant", "periodicInterval", "f", "g", "h", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PeriodicUpdateJobFactory implements PeriodicJobFactory<PeriodicUpdateJobId> {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f556g = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PeriodicUpdateJobFactory.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SettingsManager settingsManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FilteringManager filteringManager;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final CRLiteManager crLiteManager;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final UpdateManager2 updateManager;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final a appUpdateAssistant;

    /* JADX INFO: renamed from: D0.a$a */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m19802d2 = {"LD0/a$a;", "", "LU0/a;", "settingsManager", "LB0/c;", "notificationManager", "LQ1/h;", "notificationIntentFactory", "<init>", "(LU0/a;LB0/c;LQ1/h;)V", "", "version", "Lm6/E;", "f", "(Ljava/lang/String;)V", "Lkotlin/Function2;", "LJ3/a;", "Landroid/content/Context;", "e", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", CoreConstants.CONTEXT_SCOPE_VALUE, DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "a", "LU0/a;", "b", "LB0/c;", "c", "LQ1/h;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final SettingsManager settingsManager;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final NotificationManager notificationManager;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final NotificationIntentFactory notificationIntentFactory;

        /* JADX INFO: renamed from: D0.a$a$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f567i;

            /* JADX INFO: renamed from: D0.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @p522kotlin.Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LK3/b;", "Landroid/content/Context;", "it", "Lm6/E;", "a", "(LK3/b;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class C7659a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Intent f568e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7659a(Intent intent) {
                    super(2);
                    this.f568e = intent;
                }

                /* JADX INFO: renamed from: a */
                public final void m727a(PendingIntentPackager onClick, Context it) {
                    Intrinsics.m19859f(onClick, "$this$onClick");
                    Intrinsics.m19859f(it, "it");
                    onClick.m3319h(this.f568e);
                    onClick.m3318g(134217728);
                }

                @Override // p522kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo26418invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                    m727a(pendingIntentPackager, context);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(2);
                this.f567i = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m726a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
                Intrinsics.m19859f(context, "context");
                TextHolder title = notificationBuilderPackager.getTitle();
                String string = context.getString(C5315j.f12741n1);
                Intrinsics.m19858e(string, "getString(...)");
                title.m14502g(string);
                notificationBuilderPackager.getMessage().m14502g(a.this.m723d(context, this.f567i));
                notificationBuilderPackager.m2941w(C5309d.f12208b);
                if (a.this.settingsManager.mo6446c0() < 5) {
                    notificationBuilderPackager.m2938t(true);
                    SettingsManager settingsManager = a.this.settingsManager;
                    settingsManager.mo6439S0(settingsManager.mo6446c0() + 1);
                } else {
                    notificationBuilderPackager.m2940v(true);
                    notificationBuilderPackager.m2938t(false);
                }
                Intent intentMo5369b = a.this.notificationIntentFactory.mo5369b(context, NotificationRoute.Updates);
                if (intentMo5369b != null) {
                    notificationBuilderPackager.m2935q(PendingIntentReceiver.Activity, new C7659a(intentMo5369b));
                }
            }

            @Override // p522kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m726a(notificationBuilderPackager, context);
                return Unit.f18551a;
            }
        }

        public a(SettingsManager settingsManager, NotificationManager notificationManager, NotificationIntentFactory notificationIntentFactory) {
            Intrinsics.m19859f(settingsManager, "settingsManager");
            Intrinsics.m19859f(notificationManager, "notificationManager");
            Intrinsics.m19859f(notificationIntentFactory, "notificationIntentFactory");
            this.settingsManager = settingsManager;
            this.notificationManager = notificationManager;
            this.notificationIntentFactory = notificationIntentFactory;
        }

        /* JADX INFO: renamed from: d */
        public final String m723d(Context context, String version) {
            if (version == null) {
                String string = context.getString(C5315j.f12729l1);
                Intrinsics.m19858e(string, "getString(...)");
                return string;
            }
            String string2 = context.getString(C5315j.f12735m1, version);
            Intrinsics.m19858e(string2, "getString(...)");
            return string2;
        }

        /* JADX INFO: renamed from: e */
        public final Function2<NotificationBuilderPackager, Context, Unit> m724e(String version) {
            return new b(version);
        }

        /* JADX INFO: renamed from: f */
        public final void m725f(String version) {
            Intrinsics.m19859f(version, "version");
            if (!Intrinsics.m19854a(this.settingsManager.mo6454k(), version)) {
                this.settingsManager.mo6439S0(0);
                this.settingsManager.mo6452h(version);
            }
            this.settingsManager.mo6429C0(true);
            NotificationManager2.a.m5123c(this.notificationManager, ChannelInfo.ApplicationUpdate, NotificationManager.e.f176b, m724e(version), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: D0.a$b */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LD0/a$b;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Le1/d;", "updateManager", "LD0/a$a;", "appUpdateAssistant", "", "periodicInterval", "<init>", "(Le1/d;LD0/a$a;J)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b extends PeriodicJob {

        /* JADX INFO: renamed from: D0.a$b$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "", "Lm6/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p522kotlin.jvm.functions.Function1<p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f569e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f570i;

            /* JADX INFO: renamed from: D0.a$b$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @p522kotlin.Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements p522kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p522kotlin.jvm.functions.Function1<Boolean, Unit> f571e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ a f572i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> function1, a aVar) {
                    super(1);
                    this.f571e = function1;
                    this.f572i = aVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m729a(UpdateState it) {
                    Intrinsics.m19859f(it, "it");
                    ApplicationUpdateManager.b bVar = it instanceof ApplicationUpdateManager.b ? (ApplicationUpdateManager.b) it : null;
                    boolean z9 = false;
                    if (bVar != null) {
                        if (Intrinsics.m19854a(bVar, ApplicationUpdateManager.b.C7805b.f13852a)) {
                            return;
                        }
                        if (!(bVar instanceof ApplicationUpdateManager.b.Finished)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ApplicationUpdateManager.d updateInfo = ((ApplicationUpdateManager.b.Finished) bVar).getUpdateInfo();
                        if (!Intrinsics.m19854a(updateInfo, ApplicationUpdateManager.d.a.f13853a)) {
                            if (!Intrinsics.m19854a(updateInfo, ApplicationUpdateManager.d.b.f13854a)) {
                                if (!(updateInfo instanceof ApplicationUpdateManager.d.UpdateAvailable)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                a aVar = this.f572i;
                                String versionTitle = ((ApplicationUpdateManager.d.UpdateAvailable) updateInfo).getAppBackendUpdateInfo().getVersionTitle();
                                if (versionTitle != null) {
                                    aVar.m725f(versionTitle);
                                }
                            }
                            z9 = true;
                        }
                    }
                    this.f571e.invoke(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m729a(updateState);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2, a aVar) {
                super(1);
                this.f569e = updateManager2;
                this.f570i = aVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m728a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics.m19859f(onComplete, "onComplete");
                this.f569e.m5076c("application", new a(onComplete, this.f570i));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m728a(function1);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D0.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class C7660b extends Lambda implements InterfaceC0107a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f573e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C7660b(UpdateManager2 updateManager2) {
                super(0);
                this.f573e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p016B6.InterfaceC0107a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f573e.m5074a("application"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(UpdateManager2 updateManager, a appUpdateAssistant, long j9) {
            super(PeriodicUpdateJobId.ApplicationUpdate, PeriodicUpdateWorker.class, j9, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager, appUpdateAssistant), null, new C7660b(updateManager), 368, null);
            Intrinsics.m19859f(updateManager, "updateManager");
            Intrinsics.m19859f(appUpdateAssistant, "appUpdateAssistant");
        }
    }

    /* JADX INFO: renamed from: D0.a$d */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LD0/a$d;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Le1/d;", "updateManager", "", "periodicInterval", "<init>", "(Le1/d;J)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class d extends PeriodicJob {

        /* JADX INFO: renamed from: D0.a$d$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "", "Lm6/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p522kotlin.jvm.functions.Function1<p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f574e;

            /* JADX INFO: renamed from: D0.a$d$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @p522kotlin.Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements p522kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p522kotlin.jvm.functions.Function1<Boolean, Unit> f575e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f575e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m731a(UpdateState it) {
                    Intrinsics.m19859f(it, "it");
                    CRLiteManager.c cVar = it instanceof CRLiteManager.c ? (CRLiteManager.c) it : null;
                    if (cVar instanceof CRLiteManager.c.b) {
                        return;
                    }
                    boolean z9 = false;
                    if (cVar instanceof CRLiteManager.c.Finished) {
                        if (!(((CRLiteManager.c.Finished) cVar).getCrLiteDBUpdate() instanceof CRLiteManager.b.a)) {
                            z9 = true;
                        }
                    } else if (cVar != null) {
                        throw new NoWhenBranchMatchedException();
                    }
                    this.f575e.invoke(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m731a(updateState);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f574e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m730a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics.m19859f(onComplete, "onComplete");
                this.f574e.m5076c("crlite", new a(onComplete));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m730a(function1);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D0.a$d$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f576e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f576e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p016B6.InterfaceC0107a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f576e.m5074a("crlite"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(UpdateManager2 updateManager, long j9) {
            super(PeriodicUpdateJobId.CrLiteDbUpdate, PeriodicUpdateWorker.class, j9, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics.m19859f(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: D0.a$e */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LD0/a$e;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Le1/d;", "updateManager", "", "periodicInterval", "<init>", "(Le1/d;J)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class e extends PeriodicJob {

        /* JADX INFO: renamed from: D0.a$e$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "", "Lm6/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p522kotlin.jvm.functions.Function1<p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f577e;

            /* JADX INFO: renamed from: D0.a$e$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @p522kotlin.Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements p522kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p522kotlin.jvm.functions.Function1<Boolean, Unit> f578e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f578e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m733a(UpdateState it) {
                    Intrinsics.m19859f(it, "it");
                    if (it instanceof InProgress) {
                        return;
                    }
                    boolean z9 = false;
                    if (it instanceof Finished) {
                        Finished finished = (Finished) it;
                        if (!finished.getFailure() && finished.m14474b().values().contains(Boolean.TRUE)) {
                            z9 = true;
                        }
                    }
                    this.f578e.invoke(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m733a(updateState);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f577e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m732a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics.m19859f(onComplete, "onComplete");
                this.f577e.m5076c("dns-filters", new a(onComplete));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m732a(function1);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D0.a$e$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f579e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f579e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p016B6.InterfaceC0107a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f579e.m5074a("dns-filters"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(UpdateManager2 updateManager, long j9) {
            super(PeriodicUpdateJobId.DnsFilters, PeriodicUpdateWorker.class, j9, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics.m19859f(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: D0.a$f */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LD0/a$f;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Le1/d;", "updateManager", "", "periodicInterval", "<init>", "(Le1/d;J)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class f extends PeriodicJob {

        /* JADX INFO: renamed from: D0.a$f$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "", "Lm6/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p522kotlin.jvm.functions.Function1<p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f580e;

            /* JADX INFO: renamed from: D0.a$f$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @p522kotlin.Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements p522kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p522kotlin.jvm.functions.Function1<Boolean, Unit> f581e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f581e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m735a(UpdateState it) {
                    Intrinsics.m19859f(it, "it");
                    if (it instanceof p000A.InProgress) {
                        return;
                    }
                    this.f581e.invoke(Boolean.valueOf(!(it instanceof p000A.Finished) ? false : ((p000A.Finished) it).m33a().values().contains(Boolean.TRUE)));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m735a(updateState);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f580e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m734a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics.m19859f(onComplete, "onComplete");
                this.f580e.m5076c("userscripts", new a(onComplete));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m734a(function1);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D0.a$f$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f582e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f582e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p016B6.InterfaceC0107a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f582e.m5074a("userscripts"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(UpdateManager2 updateManager, long j9) {
            super(PeriodicUpdateJobId.Extension, PeriodicUpdateWorker.class, j9, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics.m19859f(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: D0.a$g */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LD0/a$g;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Le1/d;", "updateManager", "", "periodicInterval", "<init>", "(Le1/d;J)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class g extends PeriodicJob {

        /* JADX INFO: renamed from: D0.a$g$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "", "Lm6/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p522kotlin.jvm.functions.Function1<p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f583e;

            /* JADX INFO: renamed from: D0.a$g$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @p522kotlin.Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements p522kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p522kotlin.jvm.functions.Function1<Boolean, Unit> f584e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f584e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m737a(UpdateState it) {
                    Intrinsics.m19859f(it, "it");
                    if (it instanceof InProgress) {
                        return;
                    }
                    boolean z9 = false;
                    if (it instanceof Finished) {
                        Finished finished = (Finished) it;
                        if (!finished.getFailure() && finished.m14474b().values().contains(Boolean.TRUE)) {
                            z9 = true;
                        }
                    }
                    this.f584e.invoke(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m737a(updateState);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f583e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m736a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics.m19859f(onComplete, "onComplete");
                this.f583e.m5076c("filters", new a(onComplete));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m736a(function1);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D0.a$g$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f585e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f585e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p016B6.InterfaceC0107a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f585e.m5074a("filters"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(UpdateManager2 updateManager, long j9) {
            super(PeriodicUpdateJobId.Filters, PeriodicUpdateWorker.class, j9, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics.m19859f(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: D0.a$h */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19801d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m19802d2 = {"LD0/a$h;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Le1/d;", "updateManager", "", "periodicInterval", "<init>", "(Le1/d;J)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class h extends PeriodicJob {

        /* JADX INFO: renamed from: D0.a$h$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"Lkotlin/Function1;", "", "Lm6/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p522kotlin.jvm.functions.Function1<p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f586e;

            /* JADX INFO: renamed from: D0.a$h$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @p522kotlin.Metadata(m19801d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m19802d2 = {"LP2/d;", "it", "Lm6/E;", "a", "(LP2/d;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
            public static final class a extends Lambda implements p522kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p522kotlin.jvm.functions.Function1<Boolean, Unit> f587e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f587e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m739a(UpdateState it) {
                    boolean z9;
                    Intrinsics.m19859f(it, "it");
                    FilteringManager.f fVar = it instanceof FilteringManager.f ? (FilteringManager.f) it : null;
                    if (fVar instanceof FilteringManager.f.b) {
                        return;
                    }
                    if (fVar instanceof FilteringManager.f.Finished) {
                        z9 = !(((FilteringManager.f.Finished) fVar).getSafebrowsingDBUpdate() instanceof FilteringManager.e.a);
                    } else {
                        if (fVar != null) {
                            throw new NoWhenBranchMatchedException();
                        }
                        z9 = false;
                    }
                    this.f587e.invoke(Boolean.valueOf(z9));
                }

                @Override // p522kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m739a(updateState);
                    return Unit.f18551a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f586e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m738a(p522kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics.m19859f(onComplete, "onComplete");
                this.f586e.m5076c("safebrowsing", new a(onComplete));
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p522kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m738a(function1);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: D0.a$h$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @p522kotlin.Metadata(m19801d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public static final class b extends Lambda implements InterfaceC0107a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f588e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f588e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p016B6.InterfaceC0107a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f588e.m5074a("safebrowsing"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(UpdateManager2 updateManager, long j9) {
            super(PeriodicUpdateJobId.Safebrowsing, PeriodicUpdateWorker.class, j9, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics.m19859f(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: D0.a$i */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @p522kotlin.Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
    public /* synthetic */ class i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f589a;

        static {
            int[] iArr = new int[PeriodicUpdateJobId.values().length];
            try {
                iArr[PeriodicUpdateJobId.ApplicationUpdate.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PeriodicUpdateJobId.Filters.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PeriodicUpdateJobId.DnsFilters.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PeriodicUpdateJobId.Extension.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PeriodicUpdateJobId.Safebrowsing.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[PeriodicUpdateJobId.CrLiteDbUpdate.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[PeriodicUpdateJobId.Unknown.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            f589a = iArr;
        }
    }

    public PeriodicUpdateJobFactory(SettingsManager settingsManager, FilteringManager filteringManager, CRLiteManager crLiteManager, UpdateManager2 updateManager, NotificationManager notificationManager, NotificationIntentFactory notificationIntentFactory) {
        Intrinsics.m19859f(settingsManager, "settingsManager");
        Intrinsics.m19859f(filteringManager, "filteringManager");
        Intrinsics.m19859f(crLiteManager, "crLiteManager");
        Intrinsics.m19859f(updateManager, "updateManager");
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(notificationIntentFactory, "notificationIntentFactory");
        this.settingsManager = settingsManager;
        this.filteringManager = filteringManager;
        this.crLiteManager = crLiteManager;
        this.updateManager = updateManager;
        this.appUpdateAssistant = new a(settingsManager, notificationManager, notificationIntentFactory);
    }

    /* JADX INFO: renamed from: b */
    public final long m716b() {
        long jM15302a2 = this.crLiteManager.m15302a2() - System.currentTimeMillis();
        f556g.debug("Recommended periodic interval for CRLite DB update is " + jM15302a2);
        return jM15302a2;
    }

    /* JADX INFO: renamed from: c */
    public final long m717c() {
        long jMax = Math.max(PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS, this.filteringManager.mo10490g0() - System.currentTimeMillis());
        if (jMax < ComponentTracker.DEFAULT_TIMEOUT) {
            jMax = 1860000;
        }
        f556g.debug("Recommended periodic interval for Safebrowsing update is " + jMax);
        return jMax;
    }

    @Override // p129O2.PeriodicJobFactory
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public PeriodicJob mo715a(PeriodicUpdateJobId id) {
        Intrinsics.m19859f(id, "id");
        switch (i.f589a[id.ordinal()]) {
            case 1:
                return new b(this.updateManager, this.appUpdateAssistant, m719e());
            case 2:
                return new g(this.updateManager, m719e());
            case 3:
                return new e(this.updateManager, m719e());
            case 4:
                return new f(this.updateManager, m719e());
            case 5:
                return new h(this.updateManager, m717c());
            case 6:
                return new d(this.updateManager, m716b());
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: e */
    public final long m719e() {
        return ((long) (this.settingsManager.mo6442W().getHours() * dateCalculations.SECONDS_PER_HOUR)) * 1000;
    }
}
