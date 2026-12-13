package p493u1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p191T0.StateInfo;
import p251Z0.SamsungPayManager;
import p320e4.StorageChanged;
import p320e4.StorageKey;
import p323e7.NoWhenBranchMatchedException;
import p323e7.Unit;
import p407m3.Bus;
import p538y3.ReceiverExtensions;
import p546z1.StorageKey2;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: u1.a, reason: use source file name */
/* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u000f2\u00020\u0001:\u0003\r\u000f\u0010B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m34209d2 = {"Lu1/a;", "Landroid/content/BroadcastReceiver;", "Lm3/e;", "bus", "<init>", "(Lm3/e;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Lm3/e;", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CloseSystemDialogsReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: c */
    public static final AsyncLoggerDecorator f40096c = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(CloseSystemDialogsReceiver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: u1.a$a */
    /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
    @Metadata(m34208d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0017J\u000f\u0010\u0019\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0019\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010!\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\"8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010#R\u0016\u0010'\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010&¨\u0006("}, m34209d2 = {"Lu1/a$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LZ0/a;", "samsungPayManager", "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;LZ0/a;Lm3/e;)V", "LT0/i;", "info", "Le7/E;", "e", "(LT0/i;)V", "Le4/b;", NotificationCompat.CATEGORY_EVENT, "f", "(Le4/b;)V", "Lu1/d$b;", DateTokenConverter.CONVERTER_KEY, "(Lu1/d$b;)V", "h", "()V", IntegerTokenConverter.CONVERTER_KEY, "g", "a", "Landroid/content/Context;", "b", "LZ0/a;", "c", "Lm3/e;", "Ljava/lang/Object;", "receiverSync", "Lu1/a;", "Lu1/a;", "closeSystemDialogsReceiver", "", "Z", "protectionStarted", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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

        /* JADX INFO: renamed from: u1.a$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class C11691a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
            public C11691a(Object obj) {
                super(1, obj, a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m38267b(StateInfo p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((a) this.receiver).m38262e(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
                m38267b(stateInfo);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: u1.a$a$b */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<StorageChanged, Unit> {
            public b(Object obj) {
                super(1, obj, a.class, "onStorageChanged", "onStorageChanged(Lcom/adguard/mobile/multikit/common/storage/StorageChanged;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m38268b(StorageChanged p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((a) this.receiver).m38263f(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StorageChanged storageChanged) {
                m38268b(storageChanged);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: u1.a$a$c */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c extends FunctionReferenceImpl implements Function1<PackageReceiver.b, Unit> {
            public c(Object obj) {
                super(1, obj, a.class, "onPackageEvent", "onPackageEvent(Lcom/adguard/android/receiver/PackageReceiver$PackageEvent;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m38269b(PackageReceiver.b p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((a) this.receiver).m38261d(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(PackageReceiver.b bVar) {
                m38269b(bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: u1.a$a$d */
        /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class d {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f40104a;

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
                f40104a = iArr;
            }
        }

        public a(Context context, SamsungPayManager samsungPayManager, Bus bus) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(samsungPayManager, "samsungPayManager");
            Intrinsics3.m34267g(bus, "bus");
            this.context = context;
            this.samsungPayManager = samsungPayManager;
            this.bus = bus;
            bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new C11691a(this));
            bus.mo35002b(Reflection.m34216b(StorageChanged.class), false, false, true, new b(this));
            bus.mo35002b(Reflection.m34216b(PackageReceiver.b.class), false, false, true, new c(this));
            this.receiverSync = new Object();
        }

        /* JADX INFO: renamed from: d */
        public final void m38261d(PackageReceiver.b event) {
            if ((Intrinsics3.m34262b(event.getAction(), "android.intent.action.PACKAGE_ADDED") || Intrinsics3.m34262b(event.getAction(), "android.intent.action.PACKAGE_FULLY_REMOVED")) && SamsungPayManager.INSTANCE.m13952a().contains(event.getPackageName())) {
                synchronized (this.receiverSync) {
                    m38265h();
                    Unit unit = Unit.f31232a;
                }
            }
        }

        /* JADX INFO: renamed from: e */
        public final void m38262e(StateInfo info) {
            synchronized (this.receiverSync) {
                try {
                    int i10 = d.f40104a[info.getState().ordinal()];
                    boolean z9 = true;
                    if (i10 != 1) {
                        if (i10 != 2) {
                            if (i10 != 3 && i10 != 4 && i10 != 5) {
                                throw new NoWhenBranchMatchedException();
                            }
                        }
                        Unit unit = Unit.f31232a;
                    } else {
                        z9 = false;
                    }
                    this.protectionStarted = z9;
                    m38265h();
                    Unit unit2 = Unit.f31232a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        /* JADX INFO: renamed from: f */
        public final void m38263f(StorageChanged event) {
            StorageKey storageKey = event.getStorageKey();
            if ((storageKey instanceof StorageKey2 ? (StorageKey2) storageKey : null) != StorageKey2.EnableSamsungPayDetection) {
                return;
            }
            synchronized (this.receiverSync) {
                m38265h();
                Unit unit = Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: g */
        public final void m38264g() {
            if (this.closeSystemDialogsReceiver != null) {
                CloseSystemDialogsReceiver.f40096c.debug("CloseSystemDialogsReceiver has been registered earlier");
                return;
            }
            Context context = this.context;
            CloseSystemDialogsReceiver closeSystemDialogsReceiver = new CloseSystemDialogsReceiver(this.bus);
            this.closeSystemDialogsReceiver = closeSystemDialogsReceiver;
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.CLOSE_SYSTEM_DIALOGS");
            Unit unit = Unit.f31232a;
            ReceiverExtensions.m40381a(context, closeSystemDialogsReceiver, intentFilter, true);
            CloseSystemDialogsReceiver.f40096c.debug("CloseSystemDialogsReceiver has been registered");
        }

        /* JADX INFO: renamed from: h */
        public final void m38265h() {
            if (this.protectionStarted && this.samsungPayManager.mo13949B0() && this.samsungPayManager.mo13951Y7()) {
                m38264g();
            } else {
                m38266i();
            }
        }

        /* JADX INFO: renamed from: i */
        public final void m38266i() {
            CloseSystemDialogsReceiver closeSystemDialogsReceiver = this.closeSystemDialogsReceiver;
            if (closeSystemDialogsReceiver == null) {
                CloseSystemDialogsReceiver.f40096c.debug("CloseSystemDialogsReceiver has been unregistered earlier");
                return;
            }
            this.context.unregisterReceiver(closeSystemDialogsReceiver);
            this.closeSystemDialogsReceiver = null;
            CloseSystemDialogsReceiver.f40096c.debug("CloseSystemDialogsReceiver has been unregistered");
        }
    }

    /* JADX INFO: renamed from: u1.a$b */
    /* JADX INFO: compiled from: CloseSystemDialogsReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Lu1/a$b;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class b {

        /* JADX INFO: renamed from: a */
        public static final b f40105a = new b();
    }

    public CloseSystemDialogsReceiver(Bus bus) {
        Intrinsics3.m34267g(bus, "bus");
        this.bus = bus;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Intrinsics3.m34262b(intent != null ? intent.getAction() : null, "android.intent.action.CLOSE_SYSTEM_DIALOGS")) {
            f40096c.info("Received android.intent.action.CLOSE_SYSTEM_DIALOGS action");
            this.bus.mo35001a(Reflection.m34216b(b.class), b.f40105a);
        }
    }
}
