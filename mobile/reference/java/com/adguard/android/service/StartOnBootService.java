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
import com.adguard.mobile.multikit.common.p300ui.extension.ServiceExtensions;
import p061G0.ChannelInfo;
import p061G0.NotificationManager;
import p063G2.ContextExtensions;
import p095J4.NotificationBuilderPackager;
import p224W3.Respawner;
import p309d4.AbstractServiceCompanion;
import p315e.C7989e;
import p315e.C7996l;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p365i5.TextHolder;
import p385k3.AndroidVersion;
import p407m3.Bus;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p558S4.NotificationManager2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: StartOnBootService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u0018\u0000 \u000f2\u00020\u0001:\u0002+,B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J!\u0010\u0014\u001a\u0014\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u000e0\u0011H\u0002¢\u0006\u0004\b\u0014\u0010\u0015R\u001b\u0010\u001b\u001a\u00020\u00168BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001b\u0010 \u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001d\u0010\u0018\u001a\u0004\b\u001e\u0010\u001fR\u001b\u0010$\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010\u0018\u001a\u0004\b\"\u0010#R\u001b\u0010'\u001a\u00020%8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0018\u001a\u0004\b\u001d\u0010&R\u0016\u0010*\u001a\u00020(8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010)¨\u0006-"}, m34209d2 = {"Lcom/adguard/android/service/StartOnBootService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Le7/E;", "m", "l", "Lkotlin/Function2;", "LJ4/a;", "Landroid/content/Context;", "k", "()Lkotlin/jvm/functions/Function2;", "LG0/c;", "e", "Le7/g;", "h", "()LG0/c;", "notificationManager", "Lm3/e;", IntegerTokenConverter.CONVERTER_KEY, "g", "()Lm3/e;", "bus", "Lm3/N;", "j", "()Lm3/N;", "threading", "Lm3/L;", "()Lm3/L;", "singleThread", "", "Z", "started", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lcom/adguard/android/service/StartOnBootService$a;", "Ld4/a;", "Lcom/adguard/android/service/StartOnBootService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "k", "(Landroid/content/Context;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<StartOnBootService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p309d4.AbstractServiceCompanion
        /* JADX INFO: renamed from: k */
        public void mo16904k(Context context) {
            Intrinsics3.m34267g(context, "context");
            m26385g(context, getACTION_STOP());
        }

        public Companion() {
            super(Reflection.m34216b(StartOnBootService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$b */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/service/StartOnBootService$b;", "", "<init>", "(Ljava/lang/String;I)V", "Started", "Stopped", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public enum EnumC4426b {
        Started,
        Stopped;

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());

        public static EnumEntries<EnumC4426b> getEntries() {
            return $ENTRIES;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$c */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m34209d2 = {"LJ4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "a", "(LJ4/a;Landroid/content/Context;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4427c extends Lambda implements Function2<NotificationBuilderPackager, Context, Unit> {

        /* JADX INFO: renamed from: e */
        public static final C4427c f15798e = new C4427c();

        public C4427c() {
            super(2);
        }

        /* JADX INFO: renamed from: a */
        public final void m16905a(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            Intrinsics3.m34267g(notificationBuilderPackager, "$this$null");
            Intrinsics3.m34267g(context, "context");
            TextHolder title = notificationBuilderPackager.getTitle();
            String string = context.getString(C7996l.f29608Za);
            Intrinsics3.m34266f(string, "getString(...)");
            title.m29802h(string);
            notificationBuilderPackager.m6850w(C7989e.f27555z);
        }

        @Override // p568kotlin.jvm.functions.Function2
        /* JADX INFO: renamed from: invoke */
        public /* bridge */ /* synthetic */ Unit mo40893invoke(NotificationBuilderPackager notificationBuilderPackager, Context context) {
            m16905a(notificationBuilderPackager, context);
            return Unit.f31232a;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$d */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4428d extends Lambda implements InterfaceC10177a<Unit> {
        public C4428d() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (StartOnBootService.this.started) {
                StartOnBootService.INSTANCE.getLOG().info("Service is already started, do nothing");
                return;
            }
            NotificationManager notificationManagerM16895h = StartOnBootService.this.m16895h();
            ChannelInfo channelInfo = ChannelInfo.Protection;
            NotificationManager.d dVar = NotificationManager.d.f2474b;
            NotificationCompat.Builder builderM10817a = NotificationManager2.a.m10817a(notificationManagerM16895h, channelInfo, dVar, StartOnBootService.this.m16898k(), null, 8, null);
            int i10 = AndroidVersion.f36465a.m33753j() ? BasicMeasure.EXACTLY : 1;
            StartOnBootService startOnBootService = StartOnBootService.this;
            int value = dVar.getValue();
            Notification notificationBuild = builderM10817a.build();
            Intrinsics3.m34266f(notificationBuild, "build(...)");
            ServiceExtensions.m24006a(startOnBootService, value, notificationBuild, i10);
            StartOnBootService.this.m16894g().mo35001a(Reflection.m34216b(EnumC4426b.class), EnumC4426b.Started);
            StartOnBootService.this.started = true;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$e */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4429e extends Lambda implements InterfaceC10177a<Unit> {
        public C4429e() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            if (!StartOnBootService.this.started) {
                StartOnBootService.INSTANCE.getLOG().info("Service has not been started, do nothing");
                return;
            }
            StartOnBootService.this.stopForeground(false);
            StartOnBootService.this.m16895h().m10791k(NotificationManager.d.f2474b);
            StartOnBootService.this.stopSelf();
            StartOnBootService.this.m16894g().mo35001a(Reflection.m34216b(EnumC4426b.class), EnumC4426b.Stopped);
            StartOnBootService.this.started = false;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$f */
    /* JADX INFO: compiled from: StartOnBootService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Lm3/L;", "a", "()Lm3/L;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4430f extends Lambda implements InterfaceC10177a<SerialWorkExecutor> {
        public C4430f() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SerialWorkExecutor invoke() {
            return StartOnBootService.this.m16897j().mo34954b("start_on_boot_service");
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4431g extends Lambda implements InterfaceC10177a<NotificationManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15802e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4431g(String str) {
            super(0);
            this.f15802e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [G0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final NotificationManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(NotificationManager.class), this.f15802e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4432h extends Lambda implements InterfaceC10177a<Bus> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15803e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4432h(String str) {
            super(0);
            this.f15803e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.e] */
        @Override // p488t7.InterfaceC10177a
        public final Bus invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Bus.class), this.f15803e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.StartOnBootService$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4433i extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15804e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4433i(String str) {
            super(0);
            this.f15804e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15804e);
        }
    }

    public StartOnBootService() {
        DI di = DI.f41138a;
        this.notificationManager = LazyJVM.m27662b(new C4431g(null));
        this.bus = LazyJVM.m27662b(new C4432h(null));
        this.threading = LazyJVM.m27662b(new C4433i(null));
        this.singleThread = LazyJVM.m27662b(new C4430f());
    }

    /* JADX INFO: renamed from: g */
    public final Bus m16894g() {
        return (Bus) this.bus.getValue();
    }

    /* JADX INFO: renamed from: h */
    public final NotificationManager m16895h() {
        return (NotificationManager) this.notificationManager.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final SerialWorkExecutor m16896i() {
        return (SerialWorkExecutor) this.singleThread.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final Threading m16897j() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final Function2<NotificationBuilderPackager, Context, Unit> m16898k() {
        return C4427c.f15798e;
    }

    /* JADX INFO: renamed from: l */
    public final void m16899l() {
        m16896i().mo34931d(new C4428d());
    }

    /* JADX INFO: renamed from: m */
    public final void m16900m() {
        m16896i().mo34931d(new C4429e());
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        Respawner.f11701a.m12970g(ContextExtensions.m3748a(this));
        Companion companion = INSTANCE;
        companion.getLOG().info("StartOnBootService got an action " + (intent != null ? intent.getAction() : null));
        String action = intent != null ? intent.getAction() : null;
        if (Intrinsics3.m34262b(action, companion.getACTION_START())) {
            m16899l();
            return 2;
        }
        if (Intrinsics3.m34262b(action, companion.getACTION_STOP())) {
            m16900m();
            return 2;
        }
        companion.getLOG().info("Received intent " + intent + " with unknown action: " + (intent != null ? intent.getAction() : null));
        m16900m();
        return 2;
    }
}
