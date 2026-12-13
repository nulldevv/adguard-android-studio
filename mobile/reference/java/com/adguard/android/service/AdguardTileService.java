package com.adguard.android.service;

import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import android.service.quicksettings.TileService;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import com.adguard.android.service.AdguardTileService;
import kotlin.AsyncLoggerDecorator;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p063G2.ContextExtensions;
import p224W3.Respawner;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p526x1.AdguardTileCoordinator;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: AdguardTileService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00172\u00020\u0001:\u0001\u0018B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u0003J\u000f\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\u0003J\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u0003J\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u0003J\u000f\u0010\u000e\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000e\u0010\u0003J\u000f\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000f\u0010\u0003J\u000f\u0010\u0010\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0003R\u001b\u0010\u0016\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, m34209d2 = {"Lcom/adguard/android/service/AdguardTileService;", "Landroid/service/quicksettings/TileService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Le7/E;", "onCreate", "onDestroy", "onTileAdded", "onTileRemoved", "onStartListening", "onStopListening", "onClick", "Lx1/b;", "e", "Le7/g;", "b", "()Lx1/b;", "coordinator", IntegerTokenConverter.CONVERTER_KEY, "a", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class AdguardTileService extends TileService {

    /* JADX INFO: renamed from: j */
    public static final Logger2 f15772j = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(AdguardTileService.class)));

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 coordinator;

    /* JADX INFO: renamed from: com.adguard.android.service.AdguardTileService$b */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4417b extends Lambda implements InterfaceC10177a<AdguardTileCoordinator> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15774e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4417b(String str) {
            super(0);
            this.f15774e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, x1.b] */
        @Override // p488t7.InterfaceC10177a
        public final AdguardTileCoordinator invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(AdguardTileCoordinator.class), this.f15774e);
        }
    }

    public AdguardTileService() {
        DI di = DI.f41138a;
        this.coordinator = LazyJVM.m27662b(new C4417b(null));
    }

    /* JADX INFO: renamed from: c */
    public static final void m16860c(AdguardTileService this$0) {
        Intrinsics3.m34267g(this$0, "this$0");
        this$0.m16861b().m39774n();
    }

    /* JADX INFO: renamed from: b */
    public final AdguardTileCoordinator m16861b() {
        return (AdguardTileCoordinator) this.coordinator.getValue();
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public IBinder onBind(Intent intent) {
        try {
            return super.onBind(intent);
        } catch (Throwable unused) {
            return null;
        }
    }

    @Override // android.service.quicksettings.TileService
    public void onClick() {
        if (isLocked()) {
            unlockAndRun(new Runnable() { // from class: w1.a
                @Override // java.lang.Runnable
                public final void run() {
                    AdguardTileService.m16860c(this.f41353e);
                }
            });
        } else {
            m16861b().m39774n();
        }
    }

    @Override // android.app.Service
    public void onCreate() {
        f15772j.info("Adguard tile is creating...");
        super.onCreate();
        Respawner respawner = Respawner.f11701a;
        Context applicationContext = getApplicationContext();
        Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
        respawner.m12970g(ContextExtensions.m3748a(applicationContext));
        m16861b().m39777q(this);
    }

    @Override // android.service.quicksettings.TileService, android.app.Service
    public void onDestroy() {
        f15772j.info("Adguard tile is destroying...");
        m16861b().m39778r();
        super.onDestroy();
    }

    @Override // android.service.quicksettings.TileService
    public void onStartListening() {
        m16861b().m39779s();
    }

    @Override // android.service.quicksettings.TileService
    public void onStopListening() {
        m16861b().m39780t();
    }

    @Override // android.service.quicksettings.TileService
    public void onTileAdded() {
        m16861b().m39781u();
    }

    @Override // android.service.quicksettings.TileService
    public void onTileRemoved() {
        m16861b().m39782v();
    }
}
