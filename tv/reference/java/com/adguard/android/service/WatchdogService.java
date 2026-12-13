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
import p003A2.PendingIntentExtensions;
import p016B6.InterfaceC0107a;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p118N0.StateInfo;
import p163S0.ProtectionSettingsManager;
import p181U0.SettingsManager;
import p191V1.ContextExtensions;
import p228Z2.Respawner;
import p313g3.AbstractServiceCompanion;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p369m.AndroidPermissionManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p391o1.StorageKey2;
import p402p2.Bus;
import p402p2.Future;
import p402p2.Threading;
import p456u6.EnumEntries;
import p456u6.EnumEntries2;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p509F2.Logger2;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: WatchdogService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\b\u0018\u0000 .2\u00020\u0001:\u0003>?@B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\t\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0013\u0010\u0003J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0015\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0016\u0010\u0012J\u001f\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0013\u0010\u001f\u001a\u00020\u001e*\u00020\u000eH\u0002¢\u0006\u0004\b\u001f\u0010 R\u001b\u0010&\u001a\u00020!8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u001b\u0010+\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b(\u0010#\u001a\u0004\b)\u0010*R\u001b\u00100\u001a\u00020,8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010#\u001a\u0004\b.\u0010/R\u001b\u00104\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010#\u001a\u0004\b2\u00103R\u001b\u00108\u001a\u0002058BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b2\u0010#\u001a\u0004\b6\u00107R\u0014\u0010;\u001a\u0002098\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010:R\u0016\u0010=\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b$\u0010<¨\u0006A"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "s", "(Landroid/content/Context;)V", "t", "v", "w", "k", "", "interval", "", "u", "(Landroid/content/Context;J)Z", "m", "()J", "Landroid/app/PendingIntent;", "p", "(Landroid/content/Context;)Landroid/app/PendingIntent;", "LN0/g;", "e", "Lm6/g;", "n", "()LN0/g;", "protectionManager", "LU0/a;", IntegerTokenConverter.CONVERTER_KEY, "q", "()LU0/a;", "settingsManager", "LS0/a;", "j", "o", "()LS0/a;", "protectionSettingsManager", "Lm/a;", "l", "()Lm/a;", "androidPermissionManager", "Lp2/M;", "r", "()Lp2/M;", "threading", "", "Ljava/lang/Object;", "sync", "Z", "started", "a", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    @Metadata(m19801d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\u000fB'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0017\u001a\u00020\u000e2\u0006\u0010\u0016\u001a\u00020\u0015H\u0002¢\u0006\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u001d¨\u0006\u001e"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LN0/g;", "protectionManager", "LU0/a;", "settingsManager", "Lp2/e;", "bus", "<init>", "(Landroid/content/Context;LN0/g;LU0/a;Lp2/e;)V", "LN0/i;", "state", "Lm6/E;", "c", "(LN0/i;)V", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, DateTokenConverter.CONVERTER_KEY, "(Lh3/b;)V", "Lcom/adguard/android/service/WatchdogService$a$c;", "action", "e", "(Lcom/adguard/android/service/WatchdogService$a$c;)V", "a", "Landroid/content/Context;", "b", "LN0/g;", "LU0/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C3608a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final ProtectionManager protectionManager;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final SettingsManager settingsManager;

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$a */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
            public a(Object obj) {
                super(1, obj, C3608a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
                m10814t(stateInfo);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m10814t(StateInfo p9) {
                Intrinsics.m19859f(p9, "p0");
                ((C3608a) this.receiver).m10811c(p9);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$b */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
            public b(Object obj) {
                super(1, obj, C3608a.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
                m10815t(storageChanged);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m10815t(StorageChanged p9) {
                Intrinsics.m19859f(p9, "p0");
                ((C3608a) this.receiver).m10812d(p9);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b2\u0018\u00002\u00020\u0001:\u0003\u0006\t\nB\u0011\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b\u0082\u0001\u0003\u000b\f\r¨\u0006\u000e"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$a$c;", "", "", "message", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "c", "Lcom/adguard/android/service/WatchdogService$a$c$a;", "Lcom/adguard/android/service/WatchdogService$a$c$b;", "Lcom/adguard/android/service/WatchdogService$a$c$c;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
        public static abstract class c {

            /* JADX INFO: renamed from: a, reason: from kotlin metadata */
            public final String message;

            /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c$a */
            /* JADX INFO: compiled from: WatchdogService.kt */
            @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$a$c$a;", "Lcom/adguard/android/service/WatchdogService$a$c;", "", "message", "<init>", "(Ljava/lang/String;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class a extends c {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public a(String message) {
                    super("Ignore: " + message, null);
                    Intrinsics.m19859f(message, "message");
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c$b */
            /* JADX INFO: compiled from: WatchdogService.kt */
            @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$a$c$b;", "Lcom/adguard/android/service/WatchdogService$a$c;", "", "message", "<init>", "(Ljava/lang/String;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class b extends c {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public b(String message) {
                    super("Start watchdog: " + message, null);
                    Intrinsics.m19859f(message, "message");
                }
            }

            /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$a$c$c, reason: collision with other inner class name */
            /* JADX INFO: compiled from: WatchdogService.kt */
            @Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$a$c$c;", "Lcom/adguard/android/service/WatchdogService$a$c;", "", "message", "<init>", "(Ljava/lang/String;)V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
            public static final class C7775c extends c {
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public C7775c(String message) {
                    super("Stop watchdog: " + message, null);
                    Intrinsics.m19859f(message, "message");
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
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9434a;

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
                f9434a = iArr;
            }
        }

        public C3608a(Context context, ProtectionManager protectionManager, SettingsManager settingsManager, Bus bus) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(protectionManager, "protectionManager");
            Intrinsics.m19859f(settingsManager, "settingsManager");
            Intrinsics.m19859f(bus, "bus");
            this.context = context;
            this.protectionManager = protectionManager;
            this.settingsManager = settingsManager;
            bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new a(this));
            bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new b(this));
            WatchdogService.INSTANCE.getLOG().info("WatchdogService.BusListener has been initialized");
        }

        /* JADX INFO: renamed from: c */
        public final void m10811c(StateInfo state) {
            c aVar;
            synchronized (this) {
                try {
                    if (!this.settingsManager.mo6447d0()) {
                        aVar = new c.a("Watchdog state is disabled");
                    } else if (state.getState() == StateInfo.d.Paused) {
                        aVar = new c.C7775c("Watchdog has been disabled because Protection paused");
                    } else if (state.getState() == StateInfo.d.Stopped) {
                        aVar = new c.C7775c("Watchdog has been disabled because Protection stopped");
                    } else if (state.getState() == StateInfo.d.Started) {
                        aVar = new c.b("Watchdog has been started and Protection is running");
                    } else {
                        aVar = new c.a("Protection's state " + state.getState() + " doesn't influence Watchdog");
                    }
                    m10813e(aVar);
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m10812d(StorageChanged event) {
            c bVar;
            synchronized (this) {
                try {
                    StorageKey storageKey = event.getStorageKey();
                    StorageKey2 storageKey2 = storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null;
                    if (storageKey2 == null) {
                        WatchdogService.INSTANCE.getLOG().debug("Unknown storage key: " + event.getStorageKey());
                        return;
                    }
                    int i9 = d.f9434a[storageKey2.ordinal()];
                    if (i9 != 1) {
                        if (i9 != 2) {
                            bVar = new c.a("Setting " + storageKey2 + " doesn't influence Watchdog");
                        } else if (this.settingsManager.mo6447d0()) {
                            bVar = !this.protectionManager.m4433z0() ? new c.b("Watchdog has been started and Protection is running") : new c.a("");
                        } else {
                            bVar = new c.a("Watchdog is disabled");
                        }
                    } else if (this.settingsManager.mo6447d0()) {
                        bVar = !this.protectionManager.m4433z0() ? new c.b("Watchdog has been enabled and Protection is running") : new c.a("");
                    } else {
                        bVar = new c.C7775c("Watchdog has been disabled");
                    }
                    m10813e(bVar);
                    Unit unit = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m10813e(c action) {
            Companion companion = WatchdogService.INSTANCE;
            companion.getLOG().debug("Action on Bus event is '" + action.getMessage() + "'");
            if (action instanceof c.b) {
                companion.m15093e(this.context);
            } else if (action instanceof c.C7775c) {
                companion.mo10783k(this.context);
            } else {
                boolean z9 = action instanceof c.a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ/\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nH\u0001¢\u0006\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0013\u001a\u00020\u00128\u0000X\u0081T¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0015\u0010\u0004¨\u0006\u0016"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$b;", "Lg3/a;", "Lcom/adguard/android/service/WatchdogService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "k", "(Landroid/content/Context;)V", "", "isProcessRestarted", "watchdogEnabled", "isProtectionStoppedOrPaused", "wasProtectionEnabled", "Lcom/adguard/android/service/WatchdogService$c;", "o", "(ZZZZ)Lcom/adguard/android/service/WatchdogService$c;", "", "ACTION_CHECK_ALIVE", "Ljava/lang/String;", "getACTION_CHECK_ALIVE$base_tvRelease$annotations", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<WatchdogService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // p313g3.AbstractServiceCompanion
        /* JADX INFO: renamed from: k */
        public void mo10783k(Context context) {
            Intrinsics.m19859f(context, "context");
            m15095g(context, getACTION_STOP());
        }

        @VisibleForTesting(otherwise = 2)
        /* JADX INFO: renamed from: o */
        public final EnumC3610c m10820o(boolean isProcessRestarted, boolean watchdogEnabled, boolean isProtectionStoppedOrPaused, boolean wasProtectionEnabled) {
            if (!isProcessRestarted && watchdogEnabled && !isProtectionStoppedOrPaused) {
                return EnumC3610c.ResetAlarm;
            }
            if (isProcessRestarted) {
                return (watchdogEnabled && wasProtectionEnabled) ? EnumC3610c.RestoreProtection : EnumC3610c.DoNotRestore;
            }
            return EnumC3610c.StopWatch;
        }

        public Companion() {
            super(Reflection.m19809b(WatchdogService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0081\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001d\b\u0002\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u0002¢\u0006\u0004\b\u0006\u0010\u0007R#\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00040\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010\b\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000e¨\u0006\u000f"}, m19802d2 = {"Lcom/adguard/android/service/WatchdogService$c;", "", "Lkotlin/Function1;", "LF2/n;", "Lm6/E;", "loggerAction", "<init>", "(Ljava/lang/String;ILkotlin/jvm/functions/Function1;)V", "Lkotlin/jvm/functions/Function1;", "getLoggerAction", "()Lkotlin/jvm/functions/Function1;", "ResetAlarm", "StopWatch", "RestoreProtection", "DoNotRestore", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    @VisibleForTesting(otherwise = 2)
    public enum EnumC3610c {
        ResetAlarm(a.f9435e),
        StopWatch(b.f9436e),
        RestoreProtection(c.f9437e),
        DoNotRestore(d.f9438e);

        private static final /* synthetic */ EnumEntries $ENTRIES = EnumEntries2.m25252a(values());
        private final Function1<Logger2, Unit> loggerAction;

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$a */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LF2/n;", "Lm6/E;", "a", "(LF2/n;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class a extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final a f9435e = new a();

            public a() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10821a(Logger2 logger2) {
                Intrinsics.m19859f(logger2, "$this$null");
                logger2.debug("App is alive, do nothing");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m10821a(logger2);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$b */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LF2/n;", "Lm6/E;", "a", "(LF2/n;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class b extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final b f9436e = new b();

            public b() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10822a(Logger2 logger2) {
                Intrinsics.m19859f(logger2, "$this$null");
                logger2.info("App is alive, but watchdog is not needed, stop it");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m10822a(logger2);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$c */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LF2/n;", "Lm6/E;", "a", "(LF2/n;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class c extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final c f9437e = new c();

            public c() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10823a(Logger2 logger2) {
                Intrinsics.m19859f(logger2, "$this$null");
                logger2.info("App is dead, restore protection");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m10823a(logger2);
                return Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$c$d */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"LF2/n;", "Lm6/E;", "a", "(LF2/n;)V"}, m19803k = 3, m19804mv = {1, 9, 0})
        public static final class d extends Lambda implements Function1<Logger2, Unit> {

            /* JADX INFO: renamed from: e */
            public static final d f9438e = new d();

            public d() {
                super(1);
            }

            /* JADX INFO: renamed from: a */
            public final void m10824a(Logger2 logger2) {
                Intrinsics.m19859f(logger2, "$this$null");
                logger2.info("App is alive, but should not be restored");
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(Logger2 logger2) {
                m10824a(logger2);
                return Unit.f18551a;
            }
        }

        EnumC3610c(Function1 function1) {
            this.loggerAction = function1;
        }

        public static EnumEntries<EnumC3610c> getEntries() {
            return $ENTRIES;
        }

        public final Function1<Logger2, Unit> getLoggerAction() {
            return this.loggerAction;
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$d */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3611d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9440i;

        /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$d$a */
        /* JADX INFO: compiled from: WatchdogService.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9441a;

            static {
                int[] iArr = new int[EnumC3610c.values().length];
                try {
                    iArr[EnumC3610c.ResetAlarm.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC3610c.StopWatch.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC3610c.RestoreProtection.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[EnumC3610c.DoNotRestore.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f9441a = iArr;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3611d(Context context) {
            super(0);
            this.f9440i = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = WatchdogService.this.sync;
            WatchdogService watchdogService = WatchdogService.this;
            Context context = this.f9440i;
            synchronized (obj) {
                Companion companion = WatchdogService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    companion.getLOG().debug("Checking if application is alive and working");
                    Future<Unit> futureM8434g = Respawner.f6781a.m8434g(ContextExtensions.m6944a(watchdogService));
                    boolean z9 = futureM8434g != null;
                    if (futureM8434g != null) {
                        futureM8434g.m23065c();
                    }
                    boolean zMo6447d0 = watchdogService.m10802q().mo6447d0();
                    boolean zM4433z0 = watchdogService.m10799n().m4433z0();
                    boolean zMo5915r = watchdogService.m10800o().mo5915r();
                    companion.getLOG().debug("Process restarted: " + z9 + ", watchdog enabled: " + zMo6447d0 + ", protection stopped or paused: " + zM4433z0 + ", last time protection enabled: " + zMo5915r);
                    EnumC3610c enumC3610cM10820o = companion.m10820o(z9, zMo6447d0, zM4433z0, zMo5915r);
                    enumC3610cM10820o.getLoggerAction().invoke(companion.getLOG());
                    int i9 = a.f9441a[enumC3610cM10820o.ordinal()];
                    if (i9 != 1) {
                        if (i9 == 2) {
                            watchdogService.m10796k(context);
                        } else if (i9 == 3) {
                            watchdogService.m10805t();
                        } else if (i9 == 4) {
                            watchdogService.stopSelf();
                        }
                    } else if (!watchdogService.m10806u(context, watchdogService.m10798m())) {
                        watchdogService.m10796k(context);
                    }
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f18551a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3612e extends Lambda implements InterfaceC0107a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9442e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3612e(String str) {
            super(0);
            this.f9442e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [N0.g, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), this.f9442e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3613f extends Lambda implements InterfaceC0107a<SettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9443e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3613f(String str) {
            super(0);
            this.f9443e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [U0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final SettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(SettingsManager.class), this.f9443e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3614g extends Lambda implements InterfaceC0107a<ProtectionSettingsManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9444e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3614g(String str) {
            super(0);
            this.f9444e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [S0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionSettingsManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionSettingsManager.class), this.f9444e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$h */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3615h extends Lambda implements InterfaceC0107a<AndroidPermissionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9445e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3615h(String str) {
            super(0);
            this.f9445e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m.a] */
        @Override // p016B6.InterfaceC0107a
        public final AndroidPermissionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(AndroidPermissionManager.class), this.f9445e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$i */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3616i extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9446e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3616i(String str) {
            super(0);
            this.f9446e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9446e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$j */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3617j extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9448i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3617j(Context context) {
            super(0);
            this.f9448i = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = WatchdogService.this.sync;
            WatchdogService watchdogService = WatchdogService.this;
            Context context = this.f9448i;
            synchronized (obj) {
                Companion companion = WatchdogService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    if (watchdogService.started) {
                        companion.getLOG().info("Watchdog is already started, do nothing");
                    } else {
                        companion.getLOG().info("Starting watchdog");
                        if (watchdogService.m10806u(context, watchdogService.m10798m())) {
                            watchdogService.started = true;
                            companion.getLOG().info("Watchdog has been started");
                        } else {
                            companion.getLOG().info("Watchdog has not been started");
                        }
                    }
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f18551a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.WatchdogService$k */
    /* JADX INFO: compiled from: WatchdogService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3618k extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9450i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3618k(Context context) {
            super(0);
            this.f9450i = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = WatchdogService.this.sync;
            WatchdogService watchdogService = WatchdogService.this;
            Context context = this.f9450i;
            synchronized (obj) {
                AsyncLoggerDecorator log = WatchdogService.INSTANCE.getLOG();
                try {
                    watchdogService.m10796k(context);
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f18551a;
            }
        }
    }

    public WatchdogService() {
        DI di = DI.f21784a;
        this.protectionManager = LazyJVM.m21605a(new C3612e(null));
        this.settingsManager = LazyJVM.m21605a(new C3613f(null));
        this.protectionSettingsManager = LazyJVM.m21605a(new C3614g(null));
        this.androidPermissionManager = LazyJVM.m21605a(new C3615h(null));
        this.threading = LazyJVM.m21605a(new C3616i(null));
        this.sync = new Object();
    }

    /* JADX INFO: renamed from: k */
    public final void m10796k(Context context) {
        Unit unit;
        Companion companion = INSTANCE;
        companion.getLOG().info("Stopping watchdog, started by this instance: " + this.started);
        AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(context, AlarmManager.class);
        if (alarmManager != null) {
            alarmManager.cancel(m10801p(context));
            unit = Unit.f18551a;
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
    public final AndroidPermissionManager m10797l() {
        return (AndroidPermissionManager) this.androidPermissionManager.getValue();
    }

    /* JADX INFO: renamed from: m */
    public final long m10798m() {
        return ((long) m10802q().mo6431J()) * 1000;
    }

    /* JADX INFO: renamed from: n */
    public final ProtectionManager m10799n() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: o */
    public final ProtectionSettingsManager m10800o() {
        return (ProtectionSettingsManager) this.protectionSettingsManager.getValue();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        if (action == null || Intrinsics.m19854a(action, "com.adguard.android.watchdog.CHECK_ALIVE")) {
            Context applicationContext = getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            m10804s(applicationContext);
            return 1;
        }
        Companion companion = INSTANCE;
        if (Intrinsics.m19854a(action, companion.getACTION_START())) {
            m10807v(this);
            return 1;
        }
        if (Intrinsics.m19854a(action, companion.getACTION_STOP())) {
            m10808w(this);
            return 1;
        }
        companion.getLOG().warn("Invalid action received: " + action);
        stopSelf();
        return 1;
    }

    /* JADX INFO: renamed from: p */
    public final PendingIntent m10801p(Context context) {
        PendingIntent service = PendingIntent.getService(context, 0, new Intent(context.getApplicationContext(), (Class<?>) WatchdogService.class).setAction("com.adguard.android.watchdog.CHECK_ALIVE"), PendingIntentExtensions.m102a(0));
        Intrinsics.m19858e(service, "getService(...)");
        return service;
    }

    /* JADX INFO: renamed from: q */
    public final SettingsManager m10802q() {
        return (SettingsManager) this.settingsManager.getValue();
    }

    /* JADX INFO: renamed from: r */
    public final Threading m10803r() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: s */
    public final void m10804s(Context context) {
        m10803r().getBackground().mo22949a(new C3611d(context));
    }

    /* JADX INFO: renamed from: t */
    public final void m10805t() {
        ProtectionStarter.a.m4492a(m10799n(), null, 1, null);
        INSTANCE.getLOG().debug("ProtectionManager has processed the restoration of protection, do nothing");
    }

    /* JADX INFO: renamed from: u */
    public final boolean m10806u(Context context, long interval) {
        if (!m10797l().mo21161a()) {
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
        alarmManager.setExactAndAllowWhileIdle(0, System.currentTimeMillis() + interval, m10801p(context));
        return true;
    }

    /* JADX INFO: renamed from: v */
    public final void m10807v(Context context) {
        m10803r().getBackground().mo22949a(new C3617j(context));
    }

    /* JADX INFO: renamed from: w */
    public final void m10808w(Context context) {
        m10803r().getBackground().mo22949a(new C3618k(context));
    }
}
