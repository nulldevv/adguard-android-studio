package p361l1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p012B2.ReceiverExtensions;
import p118N0.StateInfo;
import p172T0.SamsungPayManager;
import p323h3.StorageChanged;
import p323h3.StorageKey;
import p376m6.NoWhenBranchMatchedException;
import p376m6.Unit;
import p391o1.StorageKey2;
import p402p2.Bus;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l1.a, reason: use source file name */
/* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0003\r\u000f\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m19802d2 = {"Ll1/a;", "Landroid/content/BroadcastReceiver;", "Lp2/e;", "bus", "<init>", "(Lp2/e;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Lp2/e;", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class CloseSystemDialogsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator f16876c = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(CloseSystemDialogsReceiver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: l1.a$a */
    /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
    @Metadata(m19801d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&¨\u0006("}, m19802d2 = {"Ll1/a$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LT0/a;", "samsungPayManager", "Lp2/e;", "bus", "<init>", "(Landroid/content/Context;LT0/a;Lp2/e;)V", "LN0/i;", "info", "Lm6/E;", "e", "(LN0/i;)V", "Lh3/b;", NotificationCompat.CATEGORY_EVENT, "f", "(Lh3/b;)V", "Ll1/d$b;", DateTokenConverter.CONVERTER_KEY, "(Ll1/d$b;)V", "h", "()V", IntegerTokenConverter.CONVERTER_KEY, "g", "a", "Landroid/content/Context;", "b", "LT0/a;", "c", "Lp2/e;", "Ljava/lang/Object;", "receiverSync", "Ll1/a;", "Ll1/a;", "closeSystemDialogsReceiver", "", "Z", "protectionStarted", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final SamsungPayManager samsungPayManager;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final Bus bus;

        /* JADX INFO: renamed from: d, reason: from kotlin metadata */
        public final Object receiverSync;

        /* JADX INFO: renamed from: e, reason: from kotlin metadata */
        public CloseSystemDialogsReceiver closeSystemDialogsReceiver;

        /* JADX INFO: renamed from: f, reason: from kotlin metadata */
        public boolean protectionStarted;

        /* JADX INFO: renamed from: l1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class C7822a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
            public C7822a(Object obj) {
                super(1, obj, a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
                m19981t(stateInfo);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m19981t(StateInfo p9) {
                Intrinsics.m19859f(p9, "p0");
                ((a) this.receiver).m19976e(p9);
            }
        }

        /* JADX INFO: renamed from: l1.a$a$b */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
            public b(Object obj) {
                super(1, obj, a.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
                m19982t(storageChanged);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m19982t(StorageChanged p9) {
                Intrinsics.m19859f(p9, "p0");
                ((a) this.receiver).m19977f(p9);
            }
        }

        /* JADX INFO: renamed from: l1.a$a$c */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
            public c(Object obj) {
                super(1, obj, a.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
                m19983t(bVar);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m19983t(PackageReceiver.b p9) {
                Intrinsics.m19859f(p9, "p0");
                ((a) this.receiver).m19975d(p9);
            }
        }

        /* JADX INFO: renamed from: l1.a$a$d */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f16884a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Stopped.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateInfo.d.Started.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StateInfo.d.Paused.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StateInfo.d.Restarting.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StateInfo.d.Starting.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f16884a = iArr;
            }
        }

        public a(Context context, SamsungPayManager samsungPayManager, Bus bus) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(samsungPayManager, "samsungPayManager");
            Intrinsics.m19859f(bus, "bus");
            this.context = context;
            this.samsungPayManager = samsungPayManager;
            this.bus = bus;
            bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new C7822a(this));
            bus.mo23021c(Reflection.m19809b(StorageChanged.class), false, false, true, new b(this));
            bus.mo23021c(Reflection.m19809b(PackageReceiver.b.class), false, false, true, new c(this));
            this.receiverSync = new Object();
        }

        /* JADX INFO: renamed from: d */
        public final void m19975d(PackageReceiver.b event) {
            if ((Intrinsics.m19854a(event.getAction(), "android.intent.action.PACKAGE_ADDED") || Intrinsics.m19854a(event.getAction(), "android.intent.action.PACKAGE_FULLY_REMOVED")) && SamsungPayManager.INSTANCE.m6216a().contains(event.getPackageName())) {
                synchronized (this.receiverSync) {
                    m19979h();
                    Unit unit = Unit.f18551a;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m19976e(StateInfo info) {
            synchronized (this.receiverSync) {
                try {
                    int i9 = d.f16884a[info.getState().ordinal()];
                    boolean z9 = true;
                    if (i9 != 1) {
                        if (i9 != 2) {
                            if (i9 != 3 && i9 != 4 && i9 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        Unit unit = Unit.f18551a;
                    } else {
                        z9 = false;
                    }
                    this.protectionStarted = z9;
                    m19979h();
                    Unit unit2 = Unit.f18551a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m19977f(StorageChanged event) {
            StorageKey storageKey = event.getStorageKey();
            if ((storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null) != StorageKey2.EnableSamsungPayDetection) {
                return;
            }
            synchronized (this.receiverSync) {
                m19979h();
                Unit unit = Unit.f18551a;
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m19978g() {
            if (this.closeSystemDialogsReceiver != null) {
                CloseSystemDialogsReceiver.f16876c.debug("CloseSystemDialogsReceiver has been registered earlier");
                return;
            }
            Context context = this.context;
            CloseSystemDialogsReceiver closeSystemDialogsReceiver = new CloseSystemDialogsReceiver(this.bus);
            this.closeSystemDialogsReceiver = closeSystemDialogsReceiver;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            Unit unit = Unit.f18551a;
            ReceiverExtensions.m287a(context, closeSystemDialogsReceiver, intentFilter, true);
            CloseSystemDialogsReceiver.f16876c.debug("CloseSystemDialogsReceiver has been registered");
        }

        /* JADX INFO: renamed from: h */
        public final void m19979h() {
            if (this.protectionStarted && this.samsungPayManager.mo6215w() && this.samsungPayManager.mo6214n1()) {
                m19978g();
            } else {
                m19980i();
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m19980i() {
            CloseSystemDialogsReceiver closeSystemDialogsReceiver = this.closeSystemDialogsReceiver;
            if (closeSystemDialogsReceiver == null) {
                CloseSystemDialogsReceiver.f16876c.debug("CloseSystemDialogsReceiver has been unregistered earlier");
                return;
            }
            this.context.unregisterReceiver(closeSystemDialogsReceiver);
            this.closeSystemDialogsReceiver = null;
            CloseSystemDialogsReceiver.f16876c.debug("CloseSystemDialogsReceiver has been unregistered");
        }
    }

    /* JADX INFO: renamed from: l1.a$b */
    /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Ll1/a$b;", "", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f16885a = new b();
    }

    public CloseSystemDialogsReceiver(Bus bus) {
        Intrinsics.m19859f(bus, "bus");
        this.bus = bus;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Intrinsics.m19854a(intent != null ? intent.getAction() : null, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            f16876c.info("Received android.intent.action.CLOSE_SYSTEM_DIALOGS action");
            this.bus.mo23020b(Reflection.m19809b(b.class), b.f16885a);
        }
    }
}
