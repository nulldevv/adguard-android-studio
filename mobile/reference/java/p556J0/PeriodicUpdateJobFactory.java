package p556J0;

import android.content.Context;
import android.content.Intent;
import androidx.work.PeriodicWorkRequest;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.spi.ComponentTracker;
import com.adguard.android.management.filtering.FilteringManager;
import com.adguard.android.management.periodic_update.PeriodicUpdateWorker;
import com.adguard.mobile.multikit.common.management.periodic_job.PeriodicJob;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import kotlinx.datetime.internal.dateCalculations;
import p061G0.ChannelInfo;
import p061G0.NotificationManager;
import p095J4.NotificationBuilderPackager;
import p105K4.PendingIntentPackager;
import p105K4.PendingIntentReceiver;
import p114L3.PeriodicJobFactory;
import p124M3.UpdateState;
import p262a1.SettingsManager;
import p315e.C7989e;
import p315e.C7996l;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p348h.CRLiteManager;
import p359i.ApplicationUpdateManager;
import p365i5.TextHolder;
import p383k1.Finished;
import p383k1.InProgress;
import p383k1.UpdateManager2;
import p488t7.InterfaceC10177a;
import p537y2.NotificationIntentFactory;
import p537y2.NotificationRoute;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: J0.a, reason: use source file name */
/* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 #2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b\u0019\u0018\u0016\u0013\u001f#$%B7\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0018\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0006\u001a\u00020\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001cR\u0014\u0010\n\u001a\u00020\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u001dR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0014\u0010\"\u001a\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0017¨\u0006&"}, m34209d2 = {"LJ0/a;", "LL3/b;", "LJ0/b;", "La1/a;", "settingsManager", "Lcom/adguard/android/management/filtering/a;", "filteringManager", "Lh/e;", "crLiteManager", "Lk1/d;", "updateManager", "LG0/c;", "notificationManager", "Ly2/j;", "notificationIntentFactory", "<init>", "(La1/a;Lcom/adguard/android/management/filtering/a;Lh/e;Lk1/d;LG0/c;Ly2/j;)V", "id", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", DateTokenConverter.CONVERTER_KEY, "(LJ0/b;)Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "", "c", "()J", "b", "a", "La1/a;", "Lcom/adguard/android/management/filtering/a;", "Lh/e;", "Lk1/d;", "LJ0/a$a;", "e", "LJ0/a$a;", "appUpdateAssistant", "periodicInterval", "f", "g", "h", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PeriodicUpdateJobFactory implements PeriodicJobFactory<PeriodicUpdateJobId> {

    /* JADX INFO: renamed from: g */
    public static final Logger2 f5667g = LoggerFactory.f756a.m1215b(Reflection.m34216b(PeriodicUpdateJobFactory.class));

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

    /* JADX INFO: renamed from: J0.a$a */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0002\u0018\u0000 \u00152\u00020\u0001:\u0001\u0017B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\u0014\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\f0\u000f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J!\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00112\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"LJ0/a$a;", "", "La1/a;", "settingsManager", "LG0/c;", "notificationManager", "Ly2/j;", "notificationIntentFactory", "<init>", "(La1/a;LG0/c;Ly2/j;)V", "", "version", "Le7/E;", "f", "(Ljava/lang/String;)V", "Lkotlin/Function2;", "LJ4/a;", "Landroid/content/Context;", "e", "(Ljava/lang/String;)Lkotlin/jvm/functions/Function2;", CoreConstants.CONTEXT_SCOPE_VALUE, DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/String;", "a", "La1/a;", "b", "LG0/c;", "c", "Ly2/j;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final SettingsManager settingsManager;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final NotificationManager notificationManager;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final NotificationIntentFactory notificationIntentFactory;

        /* JADX INFO: renamed from: J0.a$a$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ String f5678i;

            /* JADX INFO: renamed from: J0.a$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LK4/b;", "Landroid/content/Context;", "it", "Le7/E;", "a", "(LK4/b;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class C10934a extends Lambda implements Function2<PendingIntentPackager, Context, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ Intent f5679e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C10934a(Intent intent) {
                    super(2);
                    this.f5679e = intent;
                }

                /* JADX INFO: renamed from: a */
                public final void m6703a(PendingIntentPackager onClick, Context it) {
                    Intrinsics3.m34267g(onClick, "$this$onClick");
                    Intrinsics3.m34267g(it, "it");
                    onClick.m7191h(this.f5679e);
                    onClick.m7190g(134217728);
                }

                @Override // p568kotlin.jvm.functions.Function2
                /* JADX INFO: renamed from: invoke */
                public /* bridge */ /* synthetic */ Unit mo40893invoke(PendingIntentPackager pendingIntentPackager, Context context) {
                    m6703a(pendingIntentPackager, context);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(String str) {
                super(2);
                this.f5678i = str;
            }

            /* JADX INFO: renamed from: a */
            public final void m6702a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
                Intrinsics3.m34267g(context, "context");
                TextHolder title = notificationBuilderPackager.getTitle();
                String string = context.getString(C7996l.f30257og);
                Intrinsics3.m34266f(string, "getString(...)");
                title.m29802h(string);
                notificationBuilderPackager.getMessage().m29802h(a.this.m6699d(context, this.f5678i));
                notificationBuilderPackager.m6850w(C7989e.f27555z);
                if (a.this.settingsManager.mo14251K2() < 5) {
                    notificationBuilderPackager.m6847t(true);
                    SettingsManager settingsManager = a.this.settingsManager;
                    settingsManager.mo14297v6(settingsManager.mo14251K2() + 1);
                } else {
                    notificationBuilderPackager.m6849v(true);
                    notificationBuilderPackager.m6847t(false);
                }
                Intent intentMo40361b = a.this.notificationIntentFactory.mo40361b(context, NotificationRoute.Updates);
                if (intentMo40361b != null) {
                    notificationBuilderPackager.m6844q(PendingIntentReceiver.Activity, new C10934a(intentMo40361b));
                }
            }

            @Override // p568kotlin.jvm.functions.Function2
            /* JADX INFO: renamed from: invoke */
            public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
                m6702a(notificationBuilderPackager, context);
                return Unit.f31232a;
            }
        }

        public a(SettingsManager settingsManager, NotificationManager notificationManager, NotificationIntentFactory notificationIntentFactory) {
            Intrinsics3.m34267g(settingsManager, "settingsManager");
            Intrinsics3.m34267g(notificationManager, "notificationManager");
            Intrinsics3.m34267g(notificationIntentFactory, "notificationIntentFactory");
            this.settingsManager = settingsManager;
            this.notificationManager = notificationManager;
            this.notificationIntentFactory = notificationIntentFactory;
        }

        /* JADX INFO: renamed from: d */
        public final String m6699d(Context context, String version) {
            if (version == null) {
                String string = context.getString(C7996l.f30171mg);
                Intrinsics3.m34266f(string, "getString(...)");
                return string;
            }
            String string2 = context.getString(C7996l.f30214ng, version);
            Intrinsics3.m34266f(string2, "getString(...)");
            return string2;
        }

        /* JADX INFO: renamed from: e */
        public final Function2<NotificationBuilderPackager, Context, Unit> m6700e(String version) {
            return new b(version);
        }

        /* JADX INFO: renamed from: f */
        public final void m6701f(String version) {
            Intrinsics3.m34267g(version, "version");
            if (!Intrinsics3.m34262b(this.settingsManager.mo14245I(), version)) {
                this.settingsManager.mo14297v6(0);
                this.settingsManager.mo14289p(version);
            }
            this.settingsManager.mo14263Y4(true);
            NotificationManager2.a.m10819c(this.notificationManager, ChannelInfo.ApplicationUpdate, NotificationManager.e.f2475b, m6700e(version), null, 8, null);
        }
    }

    /* JADX INFO: renamed from: J0.a$b */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LJ0/a$b;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Lk1/d;", "updateManager", "LJ0/a$a;", "appUpdateAssistant", "", "periodicInterval", "<init>", "(Lk1/d;LJ0/a$a;J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b extends PeriodicJob {

        /* JADX INFO: renamed from: J0.a$b$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5680e;

            /* JADX INFO: renamed from: i */
            public final /* synthetic */ a f5681i;

            /* JADX INFO: renamed from: J0.a$b$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p568kotlin.jvm.functions.Function1<Boolean, Unit> f5682e;

                /* JADX INFO: renamed from: i */
                public final /* synthetic */ a f5683i;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> function1, a aVar) {
                    super(1);
                    this.f5682e = function1;
                    this.f5683i = aVar;
                }

                /* JADX INFO: renamed from: a */
                public final void m6705a(UpdateState it) {
                    Intrinsics3.m34267g(it, "it");
                    ApplicationUpdateManager.b bVar = it instanceof ApplicationUpdateManager.b ? (ApplicationUpdateManager.b) it : null;
                    boolean z9 = false;
                    if (bVar != null) {
                        if (Intrinsics3.m34262b(bVar, ApplicationUpdateManager.b.C11593b.f32895a)) {
                            return;
                        }
                        if (!(bVar instanceof ApplicationUpdateManager.b.Finished)) {
                            throw new NoWhenBranchMatchedException();
                        }
                        ApplicationUpdateManager.d updateInfo = ((ApplicationUpdateManager.b.Finished) bVar).getUpdateInfo();
                        if (!Intrinsics3.m34262b(updateInfo, ApplicationUpdateManager.d.a.f32896a)) {
                            if (!Intrinsics3.m34262b(updateInfo, ApplicationUpdateManager.d.b.f32897a)) {
                                if (!(updateInfo instanceof ApplicationUpdateManager.d.UpdateAvailable)) {
                                    throw new NoWhenBranchMatchedException();
                                }
                                a aVar = this.f5683i;
                                String versionTitle = ((ApplicationUpdateManager.d.UpdateAvailable) updateInfo).getAppBackendUpdateInfo().getVersionTitle();
                                if (versionTitle != null) {
                                    aVar.m6701f(versionTitle);
                                }
                            }
                            z9 = true;
                        }
                    }
                    this.f5682e.invoke(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m6705a(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2, a aVar) {
                super(1);
                this.f5680e = updateManager2;
                this.f5681i = aVar;
            }

            /* JADX INFO: renamed from: a */
            public final void m6704a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics3.m34267g(onComplete, "onComplete");
                this.f5680e.m7850c("application", new a(onComplete, this.f5681i));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m6704a(function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: J0.a$b$b, reason: collision with other inner class name */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class C10935b extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5684e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C10935b(UpdateManager2 updateManager2) {
                super(0);
                this.f5684e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f5684e.m7848a("application"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(UpdateManager2 updateManager, a appUpdateAssistant, long j10) {
            super(PeriodicUpdateJobId.ApplicationUpdate, PeriodicUpdateWorker.class, j10, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager, appUpdateAssistant), null, new C10935b(updateManager), 368, null);
            Intrinsics3.m34267g(updateManager, "updateManager");
            Intrinsics3.m34267g(appUpdateAssistant, "appUpdateAssistant");
        }
    }

    /* JADX INFO: renamed from: J0.a$d */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LJ0/a$d;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Lk1/d;", "updateManager", "", "periodicInterval", "<init>", "(Lk1/d;J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class d extends PeriodicJob {

        /* JADX INFO: renamed from: J0.a$d$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5685e;

            /* JADX INFO: renamed from: J0.a$d$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p568kotlin.jvm.functions.Function1<Boolean, Unit> f5686e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f5686e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m6707a(UpdateState it) {
                    Intrinsics3.m34267g(it, "it");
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
                    this.f5686e.invoke(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m6707a(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f5685e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m6706a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics3.m34267g(onComplete, "onComplete");
                this.f5685e.m7850c("crlite", new a(onComplete));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m6706a(function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: J0.a$d$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5687e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f5687e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f5687e.m7848a("crlite"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(UpdateManager2 updateManager, long j10) {
            super(PeriodicUpdateJobId.CrLiteDbUpdate, PeriodicUpdateWorker.class, j10, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics3.m34267g(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: J0.a$e */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LJ0/a$e;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Lk1/d;", "updateManager", "", "periodicInterval", "<init>", "(Lk1/d;J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class e extends PeriodicJob {

        /* JADX INFO: renamed from: J0.a$e$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5688e;

            /* JADX INFO: renamed from: J0.a$e$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p568kotlin.jvm.functions.Function1<Boolean, Unit> f5689e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f5689e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m6709a(UpdateState it) {
                    Intrinsics3.m34267g(it, "it");
                    if (it instanceof InProgress) {
                        return;
                    }
                    boolean z9 = false;
                    if (it instanceof Finished) {
                        Finished finished = (Finished) it;
                        if (!finished.getFailure() && finished.m33736b().values().contains(Boolean.TRUE)) {
                            z9 = true;
                        }
                    }
                    this.f5689e.invoke(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m6709a(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f5688e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m6708a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics3.m34267g(onComplete, "onComplete");
                this.f5688e.m7850c("dns-filters", new a(onComplete));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m6708a(function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: J0.a$e$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5690e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f5690e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f5690e.m7848a("dns-filters"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(UpdateManager2 updateManager, long j10) {
            super(PeriodicUpdateJobId.DnsFilters, PeriodicUpdateWorker.class, j10, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics3.m34267g(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: J0.a$f */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LJ0/a$f;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Lk1/d;", "updateManager", "", "periodicInterval", "<init>", "(Lk1/d;J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class f extends PeriodicJob {

        /* JADX INFO: renamed from: J0.a$f$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5691e;

            /* JADX INFO: renamed from: J0.a$f$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p568kotlin.jvm.functions.Function1<Boolean, Unit> f5692e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f5692e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m6711a(UpdateState it) {
                    Intrinsics3.m34267g(it, "it");
                    if (it instanceof p020C.InProgress) {
                        return;
                    }
                    this.f5692e.invoke(Boolean.valueOf(!(it instanceof p020C.Finished) ? false : ((p020C.Finished) it).m1050a().values().contains(Boolean.TRUE)));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m6711a(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f5691e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m6710a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics3.m34267g(onComplete, "onComplete");
                this.f5691e.m7850c("userscripts", new a(onComplete));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m6710a(function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: J0.a$f$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5693e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f5693e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f5693e.m7848a("userscripts"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(UpdateManager2 updateManager, long j10) {
            super(PeriodicUpdateJobId.Extension, PeriodicUpdateWorker.class, j10, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics3.m34267g(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: J0.a$g */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LJ0/a$g;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Lk1/d;", "updateManager", "", "periodicInterval", "<init>", "(Lk1/d;J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class g extends PeriodicJob {

        /* JADX INFO: renamed from: J0.a$g$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5694e;

            /* JADX INFO: renamed from: J0.a$g$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p568kotlin.jvm.functions.Function1<Boolean, Unit> f5695e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f5695e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m6713a(UpdateState it) {
                    Intrinsics3.m34267g(it, "it");
                    if (it instanceof InProgress) {
                        return;
                    }
                    boolean z9 = false;
                    if (it instanceof Finished) {
                        Finished finished = (Finished) it;
                        if (!finished.getFailure() && finished.m33736b().values().contains(Boolean.TRUE)) {
                            z9 = true;
                        }
                    }
                    this.f5695e.invoke(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m6713a(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f5694e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m6712a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics3.m34267g(onComplete, "onComplete");
                this.f5694e.m7850c("filters", new a(onComplete));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m6712a(function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: J0.a$g$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5696e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f5696e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f5696e.m7848a("filters"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(UpdateManager2 updateManager, long j10) {
            super(PeriodicUpdateJobId.Filters, PeriodicUpdateWorker.class, j10, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics3.m34267g(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: J0.a$h */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34208d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m34209d2 = {"LJ0/a$h;", "Lcom/adguard/mobile/multikit/common/management/periodic_job/b;", "Lk1/d;", "updateManager", "", "periodicInterval", "<init>", "(Lk1/d;J)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class h extends PeriodicJob {

        /* JADX INFO: renamed from: J0.a$h$a, reason: from Kotlin metadata */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u00022\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u00020\u0000H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"Lkotlin/Function1;", "", "Le7/E;", "onComplete", "a", "(Lkotlin/jvm/functions/Function1;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class Function1 extends Lambda implements p568kotlin.jvm.functions.Function1<p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit>, Unit> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5697e;

            /* JADX INFO: renamed from: J0.a$h$a$a */
            /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
            @Metadata(m34208d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m34209d2 = {"LM3/d;", "it", "Le7/E;", "a", "(LM3/d;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
            public static final class a extends Lambda implements p568kotlin.jvm.functions.Function1<UpdateState, Unit> {

                /* JADX INFO: renamed from: e */
                public final /* synthetic */ p568kotlin.jvm.functions.Function1<Boolean, Unit> f5698e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                public a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> function1) {
                    super(1);
                    this.f5698e = function1;
                }

                /* JADX INFO: renamed from: a */
                public final void m6715a(UpdateState it) {
                    boolean z9;
                    Intrinsics3.m34267g(it, "it");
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
                    this.f5698e.invoke(Boolean.valueOf(z9));
                }

                @Override // p568kotlin.jvm.functions.Function1
                public /* bridge */ /* synthetic */ Unit invoke(UpdateState updateState) {
                    m6715a(updateState);
                    return Unit.f31232a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public Function1(UpdateManager2 updateManager2) {
                super(1);
                this.f5697e = updateManager2;
            }

            /* JADX INFO: renamed from: a */
            public final void m6714a(p568kotlin.jvm.functions.Function1<? super Boolean, Unit> onComplete) {
                Intrinsics3.m34267g(onComplete, "onComplete");
                this.f5697e.m7850c("safebrowsing", new a(onComplete));
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(p568kotlin.jvm.functions.Function1<? super Boolean, ? extends Unit> function1) {
                m6714a(function1);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: J0.a$h$b */
        /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
        @Metadata(m34208d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Boolean;"}, m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public static final class b extends Lambda implements InterfaceC10177a<Boolean> {

            /* JADX INFO: renamed from: e */
            public final /* synthetic */ UpdateManager2 f5699e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(UpdateManager2 updateManager2) {
                super(0);
                this.f5699e = updateManager2;
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // p488t7.InterfaceC10177a
            public final Boolean invoke() {
                return Boolean.valueOf(this.f5699e.m7848a("safebrowsing"));
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(UpdateManager2 updateManager, long j10) {
            super(PeriodicUpdateJobId.Safebrowsing, PeriodicUpdateWorker.class, j10, ComponentTracker.DEFAULT_TIMEOUT, null, null, null, new Function1(updateManager), null, new b(updateManager), 368, null);
            Intrinsics3.m34267g(updateManager, "updateManager");
        }
    }

    /* JADX INFO: renamed from: J0.a$i */
    /* JADX INFO: compiled from: PeriodicUpdateJobFactory.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public /* synthetic */ class i {

        /* JADX INFO: renamed from: a */
        public static final /* synthetic */ int[] f5700a;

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
            f5700a = iArr;
        }
    }

    public PeriodicUpdateJobFactory(SettingsManager settingsManager, FilteringManager filteringManager, CRLiteManager crLiteManager, UpdateManager2 updateManager, NotificationManager notificationManager, NotificationIntentFactory notificationIntentFactory) {
        Intrinsics3.m34267g(settingsManager, "settingsManager");
        Intrinsics3.m34267g(filteringManager, "filteringManager");
        Intrinsics3.m34267g(crLiteManager, "crLiteManager");
        Intrinsics3.m34267g(updateManager, "updateManager");
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(notificationIntentFactory, "notificationIntentFactory");
        this.settingsManager = settingsManager;
        this.filteringManager = filteringManager;
        this.crLiteManager = crLiteManager;
        this.updateManager = updateManager;
        this.appUpdateAssistant = new a(settingsManager, notificationManager, notificationIntentFactory);
    }

    /* JADX INFO: renamed from: b */
    public final long m6692b() {
        long jM29407N6 = this.crLiteManager.m29407N6() - System.currentTimeMillis();
        f5667g.debug("Recommended periodic interval for CRLite DB update is " + jM29407N6);
        return jM29407N6;
    }

    /* JADX INFO: renamed from: c */
    public final long m6693c() {
        long jMax = Math.max(PeriodicWorkRequest.MIN_PERIODIC_INTERVAL_MILLIS, this.filteringManager.mo16514Z2() - System.currentTimeMillis());
        if (jMax < ComponentTracker.DEFAULT_TIMEOUT) {
            jMax = 1860000;
        }
        f5667g.debug("Recommended periodic interval for Safebrowsing update is " + jMax);
        return jMax;
    }

    @Override // p114L3.PeriodicJobFactory
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public PeriodicJob mo6691a(PeriodicUpdateJobId id) {
        Intrinsics3.m34267g(id, "id");
        switch (i.f5700a[id.ordinal()]) {
            case 1:
                return new b(this.updateManager, this.appUpdateAssistant, m6695e());
            case 2:
                return new g(this.updateManager, m6695e());
            case 3:
                return new e(this.updateManager, m6695e());
            case 4:
                return new f(this.updateManager, m6695e());
            case 5:
                return new h(this.updateManager, m6693c());
            case 6:
                return new d(this.updateManager, m6692b());
            case 7:
                return null;
            default:
                throw new NoWhenBranchMatchedException();
        }
    }

    /* JADX INFO: renamed from: e */
    public final long m6695e() {
        return ((long) (this.settingsManager.mo14291q2().getHours() * dateCalculations.SECONDS_PER_HOUR)) * 1000;
    }
}
