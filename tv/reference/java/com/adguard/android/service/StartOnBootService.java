package com.adguard.android.service;

import android.app.Notification;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.constraintlayout.core.widgets.analyzer.BasicMeasure;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.mobile.multikit.common.p274ui.extension.ServiceExtensions;
import p010B0.ChannelInfo;
import p010B0.NotificationManager;
import p016B6.InterfaceC0107a;
import p085J3.NotificationBuilderPackager;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p289e.C5309d;
import p289e.C5315j;
import p294e4.TextHolder;
import p313g3.AbstractServiceCompanion;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p382n2.AndroidVersion;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p492y2.DI;
import p512P3.NotificationManager2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: StartOnBootService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J!\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u001d\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010)¨\u0006-"}, m19802d2 = {"Lcom/adguard/android/service/StartOnBootService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Lm6/E;", "m", "l", "Lkotlin/Function2;", "LJ3/a;", "Landroid/content/Context;", "k", "()Lkotlin/jvm/functions/Function2;", "LB0/c;", "e", "Lm6/g;", "h", "()LB0/c;", "notificationManager", "Lp2/e;", IntegerTokenConverter.CONVERTER_KEY, "g", "()Lp2/e;", "bus", "Lp2/M;", "j", "()Lp2/M;", "threading", "Lp2/K;", "()Lp2/K;", "singleThread", "", "Z", "started", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class StartOnBootService extends Service {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 notificationManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 bus;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 singleThread;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public boolean started;

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Lcom/adguard/android/service/StartOnBootService$a;", "Lg3/a;", "Lcom/adguard/android/service/StartOnBootService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "k", "(Landroid/content/Context;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<StartOnBootService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313g3.AbstractServiceCompanion
        /* JADX INFO: renamed from: k */
        public void mo10783k(Context context) {
            Intrinsics.m19859f(context, "context");
            m15095g(context, getACTION_STOP());
        }

        public Companion() {
            super(Reflection.m19809b(StartOnBootService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$b */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/service/StartOnBootService$b;", "", "<init>", "(Ljava/lang/String;I)V", "Started", "Stopped", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public enum EnumC3600b {
        Started,
        Stopped;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());

        public static EnumEntries<EnumC3600b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$c */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m19802d2 = {"LJ3/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "a", "(LJ3/a;Landroid/content/Context;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3601c extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C3601c f9415e = new C3601c();

        public C3601c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m10784a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            Intrinsics.m19859f(notificationBuilderPackager, "$this$null");
            Intrinsics.m19859f(context, "context");
            TextHolder title = notificationBuilderPackager.getTitle();
            String string = context.getString(C5315j.f12776t0);
            Intrinsics.m19858e(string, "getString(...)");
            title.m14502g(string);
            notificationBuilderPackager.m2941w(C5309d.f12208b);
        }

        @Override // p522kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo26418invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m10784a(notificationBuilderPackager, context);
            return Unit.f18551a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$d */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3602d extends Lambda implements InterfaceC0107a<Unit> {
        public C3602d() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (StartOnBootService.this.started) {
                StartOnBootService.INSTANCE.getLOG().info("Service is already started, do nothing");
                return;
            }
            NotificationManager notificationManagerM10774h = StartOnBootService.this.m10774h();
            ChannelInfo channelInfo = ChannelInfo.Protection;
            NotificationManager.d dVar = NotificationManager.d.f175b;
            NotificationCompat.Builder builderM5121a = NotificationManager2.a.m5121a(notificationManagerM10774h, channelInfo, dVar, StartOnBootService.this.m10777k(), null, 8, null);
            int i9 = AndroidVersion.f18740a.m21837j() ? BasicMeasure.EXACTLY : 1;
            StartOnBootService startOnBootService = StartOnBootService.this;
            int value = dVar.getValue();
            Notification notificationBuild = builderM5121a.build();
            Intrinsics.m19858e(notificationBuild, "build(...)");
            ServiceExtensions.m12057a(startOnBootService, value, notificationBuild, i9);
            StartOnBootService.this.m10773g().mo23020b(Reflection.m19809b(EnumC3600b.class), EnumC3600b.Started);
            StartOnBootService.this.started = true;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$e */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3603e extends Lambda implements InterfaceC0107a<Unit> {
        public C3603e() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!StartOnBootService.this.started) {
                StartOnBootService.INSTANCE.getLOG().info("Service has not been started, do nothing");
                return;
            }
            StartOnBootService.this.stopForeground(false);
            StartOnBootService.this.m10774h().m5095k(NotificationManager.d.f175b);
            StartOnBootService.this.stopSelf();
            StartOnBootService.this.m10773g().mo23020b(Reflection.m19809b(EnumC3600b.class), EnumC3600b.Stopped);
            StartOnBootService.this.started = false;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$f */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lp2/K;", "a", "()Lp2/K;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3604f extends Lambda implements InterfaceC0107a<SerialWorkExecutor> {
        public C3604f() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return StartOnBootService.this.m10776j().mo22973b("start_on_boot_service");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3605g extends Lambda implements InterfaceC0107a<NotificationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9419e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3605g(String str) {
            super(0);
            this.f9419e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [B0.c, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final NotificationManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(NotificationManager.class), this.f9419e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3606h extends Lambda implements InterfaceC0107a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9420e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3606h(String str) {
            super(0);
            this.f9420e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.e] */
        @Override // p016B6.InterfaceC0107a
        public final Bus invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Bus.class), this.f9420e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3607i extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9421e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3607i(String str) {
            super(0);
            this.f9421e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9421e);
        }
    }

    public StartOnBootService() {
        DI di = DI.f21784a;
        this.notificationManager = LazyJVM.m21605a(new C3605g(null));
        this.bus = LazyJVM.m21605a(new C3606h(null));
        this.threading = LazyJVM.m21605a(new C3607i(null));
        this.singleThread = LazyJVM.m21605a(new C3604f());
    }

    /* JADX INFO: renamed from: g */
    public final Bus m10773g() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final NotificationManager m10774h() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final SerialWorkExecutor m10775i() {
        return (SerialWorkExecutor) this.singleThread.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final Threading m10776j() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final Function2<NotificationBuilderPackager, Context, Unit> m10777k() {
        return C3601c.f9415e;
    }

    /* JADX INFO: renamed from: l */
    public final void m10778l() {
        m10775i().mo22949a(new C3602d());
    }

    /* JADX INFO: renamed from: m */
    public final void m10779m() {
        m10775i().mo22949a(new C3603e());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Respawner.f6781a.m8434g(ContextExtensions.m6944a(this));
        Companion companion = INSTANCE;
        companion.getLOG().info("StartOnBootService got an action " + (intent != null ? intent.getAction() : null));
        String action = intent != null ? intent.getAction() : null;
        if (Intrinsics.m19854a(action, companion.getACTION_START())) {
            m10778l();
            return 2;
        }
        if (Intrinsics.m19854a(action, companion.getACTION_STOP())) {
            m10779m();
            return 2;
        }
        companion.getLOG().info("Received intent " + intent + " with unknown action: " + (intent != null ? intent.getAction() : null));
        m10779m();
        return 2;
    }
}
