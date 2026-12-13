package com.adguard.android.service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.Logger2;
import p063G2.ContextExtensions;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p191T0.StateInfo;
import p224W3.Respawner;
import p241Y0.ProtectionSettingsManager;
import p262a1.SettingsManager;
import p309d4.AbstractServiceCompanion;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.Future;
import p407m3.Threading;
import p411m7.EnumEntries;
import p411m7.EnumEntries2;
import p425o.AndroidPermissionManager;
import p488t7.InterfaceC10177a;
import p506v3.DI;
import p528x3.PendingIntentExtensions;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: WatchdogService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000 .2\u00020\u0001:\u0003>?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010/R\u001b\u00104\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010#\u001a\u0004\b2\u00103R\u001b\u00108\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010:R\u0016\u0010=\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010<¨\u0006A"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "s", "(Landroid/content/Context;)V", "t", "v", "w", "k", "", "interval", "", "u", "(Landroid/content/Context;J)Z", "m", "()J", "Landroid/app/PendingIntent;", "p", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "LT0/g;", "e", "Le7/g;", "n", "()LT0/g;", "protectionManager", "La1/a;", IntegerTokenConverter.CONVERTER_KEY, "q", "()La1/a;", "settingsManager", "LY0/c;", "j", "o", "()LY0/c;", "protectionSettingsManager", "Lo/a;", "l", "()Lo/a;", "androidPermissionManager", "Lm3/N;", "r", "()Lm3/N;", "threading", "", "Ljava/lang/Object;", "sync", "Z", "started", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class WatchdogService extends Service {

    /* JADX INFO: renamed from: o, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Lazy5 protectionManager;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final Lazy5 settingsManager;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 protectionSettingsManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 androidPermissionManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public final Object sync;

    /* JADX INFO: renamed from: n, reason: from kotlin metadata */
    public boolean started;

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m34208d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LT0/g;", "protectionManager", "La1/a;", "settingsManager", "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;LT0/g;La1/a;Lm3/e;)V", "LT0/i;", "state", "Le7/E;", "c", "(LT0/i;)V", "Le4/b;", NotificationCompat.CATEGORY_EVENT, DateTokenConverter.CONVERTER_KEY, "(Le4/b;)V", "Lcom/adguard/android/service/WatchdogService$a$c;", "action", "e", "(Lcom/adguard/android/service/WatchdogService$a$c;)V", "a", "Landroid/content/Context;", "b", "LT0/g;", "La1/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4434a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ProtectionManager protectionManager;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final SettingsManager settingsManager;

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$a */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
            public a(Object obj) {
                super(1, obj, C4434a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m16935b(StateInfo p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((C4434a) this.receiver).m16932c(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
                m16935b(stateInfo);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$b */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
            public b(Object obj) {
                super(1, obj, C4434a.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m16936b(StorageChanged p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((C4434a) this.receiver).m16933d(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
                m16936b(storageChanged);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0006\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$a$c;", "", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", "Lcom/adguard/android/service/WatchdogService$a$c$a;", "Lcom/adguard/android/service/WatchdogService$a$c$b;", "Lcom/adguard/android/service/WatchdogService$a$c$c;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
        public static abstract class c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String message;

            /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c$a */
            /* JADX INFO: compiled from: WatchdogService.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$a$c$a;", "Lcom/adguard/android/service/WatchdogService$a$c;", "", "message", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class a extends c {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(String message) {
                    super("Ignore: " + message, null);
                    Intrinsics3.m34267g(message, "message");
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c$b */
            /* JADX INFO: compiled from: WatchdogService.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$a$c$b;", "Lcom/adguard/android/service/WatchdogService$a$c;", "", "message", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class b extends c {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(String message) {
                    super("Start watchdog: " + message, null);
                    Intrinsics3.m34267g(message, "message");
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WatchdogService.kt */
            @Metadata(m34208d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$a$c$c;", "Lcom/adguard/android/service/WatchdogService$a$c;", "", "message", "<init>", "(Ljava/lang/String;)V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
            public static final class C11095c extends c {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C11095c(String message) {
                    super("Stop watchdog: " + message, null);
                    Intrinsics3.m34267g(message, "message");
                }
            }

            public /* synthetic */ c(String str, DefaultConstructorMarker defaultConstructorMarker) {
                this(str);
            }

            /* JADX INFO: renamed from: a, reason: from getter */
            public final String getMessage() {
                return this.message;
            }

            public c(String str) {
                this.message = str;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$d */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15817a;

            static {
                int[] iArr = new int[StorageKey2.values().length];
                try {
                    iArr[StorageKey2.WatchdogEnabled.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StorageKey2.WatchdogPeriod.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                f15817a = iArr;
            }
        }

        public C4434a(Context context, ProtectionManager protectionManager, SettingsManager settingsManager, Bus bus) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(protectionManager, "protectionManager");
            Intrinsics3.m34267g(settingsManager, "settingsManager");
            Intrinsics3.m34267g(bus, "bus");
            this.context = context;
            this.protectionManager = protectionManager;
            this.settingsManager = settingsManager;
            bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new a(this));
            bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new b(this));
            WatchdogService.INSTANCE.getLOG().info("WatchdogService.BusListener has been initialized");
        }

        /* JADX INFO: renamed from: c */
        public final void m16932c(StateInfo state) {
            c aVar;
            synchronized (this) {
                try {
                    if (!this.settingsManager.mo14257P2()) {
                        aVar = new c.a("Watchdog state is disabled");
                    } else if (state.getState() == StateInfo.d.Paused) {
                        aVar = new c.C11095c("Watchdog has been disabled because Protection paused");
                    } else if (state.getState() == StateInfo.d.Stopped) {
                        aVar = new c.C11095c("Watchdog has been disabled because Protection stopped");
                    } else if (state.getState() == StateInfo.d.Started) {
                        aVar = new c.b("Watchdog has been started and Protection is running");
                    } else {
                        aVar = new c.a("Protection's state " + state.getState() + " doesn't influence Watchdog");
                    }
                    m16934e(aVar);
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m16933d(StorageChanged event) {
            c bVar;
            synchronized (this) {
                try {
                    StorageKey storageKey = event.getStorageKey();
                    StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
                    if (storageKey2 == null) {
                        WatchdogService.INSTANCE.getLOG().debug("Unknown storage key: " + event.getStorageKey());
                        return;
                    }
                    int i10 = d.f15817a[storageKey2.ordinal()];
                    if (i10 != 1) {
                        if (i10 != 2) {
                            bVar = new c.a("Setting " + storageKey2 + " doesn't influence Watchdog");
                        } else if (this.settingsManager.mo14257P2()) {
                            bVar = !this.protectionManager.m11337z0() ? new c.b("Watchdog has been started and Protection is running") : new c.a("");
                        } else {
                            bVar = new c.a("Watchdog is disabled");
                        }
                    } else if (this.settingsManager.mo14257P2()) {
                        bVar = !this.protectionManager.m11337z0() ? new c.b("Watchdog has been enabled and Protection is running") : new c.a("");
                    } else {
                        bVar = new c.C11095c("Watchdog has been disabled");
                    }
                    m16934e(bVar);
                    Unit unit = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m16934e(c action) {
            Companion companion = WatchdogService.INSTANCE;
            companion.getLOG().debug("Action on Bus event is '" + action.getMessage() + "'");
            if (action instanceof c.b) {
                companion.m26383e(this.context);
            } else if (action instanceof c.C11095c) {
                companion.mo16904k(this.context);
            } else {
                boolean z9 = action instanceof c.a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0081T¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0015\u0010\u0004¨\u0006\u0016"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$b;", "Ld4/a;", "Lcom/adguard/android/service/WatchdogService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "k", "(Landroid/content/Context;)V", "", "isProcessRestarted", "watchdogEnabled", "isProtectionStoppedOrPaused", "wasProtectionEnabled", "Lcom/adguard/android/service/WatchdogService$c;", "o", "(ZZZZ)Lcom/adguard/android/service/WatchdogService$c;", "", "ACTION_CHECK_ALIVE", "Ljava/lang/String;", "getACTION_CHECK_ALIVE$base_mobileRelease$annotations", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<WatchdogService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p309d4.AbstractServiceCompanion
        /* JADX INFO: renamed from: k */
        public void mo16904k(Context context) {
            Intrinsics3.m34267g(context, "context");
            m26385g(context, getACTION_STOP());
        }

        @VisibleForTesting(otherwise = 2)
        /* JADX INFO: renamed from: o */
        public final EnumC4436c m16941o(boolean isProcessRestarted, boolean watchdogEnabled, boolean isProtectionStoppedOrPaused, boolean wasProtectionEnabled) {
            if (!isProcessRestarted && watchdogEnabled && !isProtectionStoppedOrPaused) {
                return EnumC4436c.ResetAlarm;
            }
            if (isProcessRestarted) {
                return (watchdogEnabled && wasProtectionEnabled) ? EnumC4436c.RestoreProtection : EnumC4436c.DoNotRestore;
            }
            return EnumC4436c.StopWatch;
        }

        public Companion() {
            super(Reflection.m34216b(WatchdogService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m34209d2 = {"Lcom/adguard/android/service/WatchdogService$c;", "", "Lkotlin/Function1;", "LC3/n;", "Le7/E;", "loggerAction", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "getLoggerAction", "()Lkotlin/jvm/functions/Function1;", "ResetAlarm", "StopWatch", "RestoreProtection", "DoNotRestore", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    @VisibleForTesting(otherwise = 2)
    public enum EnumC4436c {
        ResetAlarm(a.f15818e),
        StopWatch(b.f15819e),
        RestoreProtection(c.f15820e),
        DoNotRestore(d.f15821e);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m35125a(values());
        private final Function1<Logger2, Unit> loggerAction;

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$a */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC3/n;", "Le7/E;", "a", "(LC3/n;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f15818e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m16942a(Logger2 logger2) {
                Intrinsics3.m34267g(logger2, "$this$null");
                logger2.debug("App is alive, do nothing");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m16942a(logger2);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$b */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC3/n;", "Le7/E;", "a", "(LC3/n;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f15819e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m16943a(Logger2 logger2) {
                Intrinsics3.m34267g(logger2, "$this$null");
                logger2.info("App is alive, but watchdog is not needed, stop it");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m16943a(logger2);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$c */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC3/n;", "Le7/E;", "a", "(LC3/n;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f15820e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m16944a(Logger2 logger2) {
                Intrinsics3.m34267g(logger2, "$this$null");
                logger2.info("App is dead, restore protection");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m16944a(logger2);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$d */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LC3/n;", "Le7/E;", "a", "(LC3/n;)V"}, m34210k = 3, m34211mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f15821e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m16945a(Logger2 logger2) {
                Intrinsics3.m34267g(logger2, "$this$null");
                logger2.info("App is alive, but should not be restored");
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m16945a(logger2);
                return Unit.f31232a;
            }
        }

        EnumC4436c(Function1 function1) {
            this.loggerAction = function1;
        }

        public static EnumEntries<EnumC4436c> getEntries() {
            return $ENTRIES;
        }

        public final Function1<Logger2, Unit> getLoggerAction() {
            return this.loggerAction;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$d */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4437d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15823i;

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$d$a */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15824a;

            static {
                int[] iArr = new int[EnumC4436c.values().length];
                try {
                    iArr[EnumC4436c.ResetAlarm.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC4436c.StopWatch.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC4436c.RestoreProtection.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC4436c.DoNotRestore.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f15824a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4437d(Context context) {
            super(0);
            this.f15823i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = WatchdogService.this.sync;
            WatchdogService watchdogService = WatchdogService.this;
            Context context = this.f15823i;
            synchronized (obj) {
                Companion companion = WatchdogService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    companion.getLOG().debug("Checking if application is alive and working");
                    Future<Unit> futureM12970g = Respawner.f11701a.m12970g(ContextExtensions.m3748a(watchdogService));
                    boolean z9 = futureM12970g != null;
                    if (futureM12970g != null) {
                        futureM12970g.m35048c();
                    }
                    boolean zMo14257P2 = watchdogService.m16923q().mo14257P2();
                    boolean zM11337z0 = watchdogService.m16920n().m11337z0();
                    boolean zMo13707d0 = watchdogService.m16921o().mo13707d0();
                    companion.getLOG().debug("Process restarted: " + z9 + ", watchdog enabled: " + zMo14257P2 + ", protection stopped or paused: " + zM11337z0 + ", last time protection enabled: " + zMo13707d0);
                    EnumC4436c enumC4436cM16941o = companion.m16941o(z9, zMo14257P2, zM11337z0, zMo13707d0);
                    enumC4436cM16941o.getLoggerAction().invoke(companion.getLOG());
                    int i10 = a.f15824a[enumC4436cM16941o.ordinal()];
                    if (i10 != 1) {
                        if (i10 == 2) {
                            watchdogService.m16917k(context);
                        } else if (i10 == 3) {
                            watchdogService.m16926t();
                        } else if (i10 == 4) {
                            watchdogService.stopSelf();
                        }
                    } else if (!watchdogService.m16927u(context, watchdogService.m16919m())) {
                        watchdogService.m16917k(context);
                    }
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4438e extends Lambda implements InterfaceC10177a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15825e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4438e(String str) {
            super(0);
            this.f15825e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T0.g, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), this.f15825e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4439f extends Lambda implements InterfaceC10177a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15826e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4439f(String str) {
            super(0);
            this.f15826e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [a1.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final SettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(SettingsManager.class), this.f15826e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4440g extends Lambda implements InterfaceC10177a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15827e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4440g(String str) {
            super(0);
            this.f15827e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Y0.c, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionSettingsManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionSettingsManager.class), this.f15827e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4441h extends Lambda implements InterfaceC10177a<AndroidPermissionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15828e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4441h(String str) {
            super(0);
            this.f15828e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, o.a] */
        @Override // p488t7.InterfaceC10177a
        public final AndroidPermissionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(AndroidPermissionManager.class), this.f15828e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4442i extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15829e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4442i(String str) {
            super(0);
            this.f15829e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15829e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$j */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4443j extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15831i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4443j(Context context) {
            super(0);
            this.f15831i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = WatchdogService.this.sync;
            WatchdogService watchdogService = WatchdogService.this;
            Context context = this.f15831i;
            synchronized (obj) {
                Companion companion = WatchdogService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    if (watchdogService.started) {
                        companion.getLOG().info("Watchdog is already started, do nothing");
                    } else {
                        companion.getLOG().info("Starting watchdog");
                        if (watchdogService.m16927u(context, watchdogService.m16919m())) {
                            watchdogService.started = true;
                            companion.getLOG().info("Watchdog has been started");
                        } else {
                            companion.getLOG().info("Watchdog has not been started");
                        }
                    }
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$k */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4444k extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15833i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4444k(Context context) {
            super(0);
            this.f15833i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = WatchdogService.this.sync;
            WatchdogService watchdogService = WatchdogService.this;
            Context context = this.f15833i;
            synchronized (obj) {
                AsyncLoggerDecorator log = WatchdogService.INSTANCE.getLOG();
                try {
                    watchdogService.m16917k(context);
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f31232a;
            }
        }
    }

    public WatchdogService() {
        DI di = DI.f41138a;
        this.protectionManager = LazyJVM.m27662b(new C4438e(null));
        this.settingsManager = LazyJVM.m27662b(new C4439f(null));
        this.protectionSettingsManager = LazyJVM.m27662b(new C4440g(null));
        this.androidPermissionManager = LazyJVM.m27662b(new C4441h(null));
        this.threading = LazyJVM.m27662b(new C4442i(null));
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: k */
    public final void m16917k(Context context) {
        Unit unit;
        Companion companion = INSTANCE;
        companion.getLOG().info("Stopping watchdog, started by this instance: " + this.started);
        AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(context, AlarmManager.class);
        if (alarmManager != null) {
            alarmManager.cancel(m16922p(context));
            unit = Unit.f31232a;
        } else {
            unit = null;
        }
        if (unit == null) {
            companion.getLOG().warn("Cannot get AlarmManager");
        }
        this.started = false;
        stopSelf();
    }

    /* JADX INFO: renamed from: l */
    public final AndroidPermissionManager m16918l() {
        return (AndroidPermissionManager) this.androidPermissionManager.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final long m16919m() {
        return ((long) m16923q().mo14247I1()) * 1000;
    }

    /* JADX INFO: renamed from: n */
    public final ProtectionManager m16920n() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final ProtectionSettingsManager m16921o() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action == null || Intrinsics3.m34262b(action, "com.adguard.android.watchdog.CHECK_ALIVE")) {
            Context applicationContext = getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            m16925s(applicationContext);
            return 1;
        }
        Companion companion = INSTANCE;
        if (Intrinsics3.m34262b(action, companion.getACTION_START())) {
            m16928v(this);
            return 1;
        }
        if (Intrinsics3.m34262b(action, companion.getACTION_STOP())) {
            m16929w(this);
            return 1;
        }
        companion.getLOG().warn("Invalid action received: " + action);
        stopSelf();
        return 1;
    }

    /* JADX INFO: renamed from: p */
    public final PendingIntent m16922p(Context context) {
        PendingIntent service = PendingIntent.getService(context, 0, new Intent(context.getApplicationContext(), (Class<?>) WatchdogService.class).setAction("com.adguard.android.watchdog.CHECK_ALIVE"), PendingIntentExtensions.m39833a(0));
        Intrinsics3.m34266f(service, "getService(...)");
        return service;
    }

    /* JADX INFO: renamed from: q */
    public final SettingsManager m16923q() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final Threading m16924r() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final void m16925s(Context context) {
        m16924r().getBackground().mo34931d(new C4437d(context));
    }

    /* JADX INFO: renamed from: t */
    public final void m16926t() {
        ProtectionStarter.a.m11396a(m16920n(), null, 1, null);
        INSTANCE.getLOG().debug("ProtectionManager has processed the restoration of protection, do nothing");
    }

    /* JADX INFO: renamed from: u */
    public final boolean m16927u(Context context, long interval) {
        if (!m16918l().mo35461a()) {
            INSTANCE.getLOG().debug("Cannot schedule exact alarm");
            return false;
        }
        Companion companion = INSTANCE;
        companion.getLOG().debug("Settings alarm with interval " + interval);
        AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(context, AlarmManager.class);
        if (alarmManager == null) {
            companion.getLOG().warn("Cannot get AlarmManager");
            return false;
        }
        alarmManager.setExactAndAllowWhileIdle(0, System.currentTimeMillis() + interval, m16922p(context));
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m16928v(Context context) {
        m16924r().getBackground().mo34931d(new C4443j(context));
    }

    /* JADX INFO: renamed from: w */
    public final void m16929w(Context context) {
        m16924r().getBackground().mo34931d(new C4444k(context));
    }
}
