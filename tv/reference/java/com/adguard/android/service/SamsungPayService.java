package com.adguard.android.service;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;
import p003A2.PendingIntentExtensions;
import p016B6.InterfaceC0107a;
import p091K0.ProcessManager;
import p118N0.ProtectionManager;
import p118N0.ProtectionStarter;
import p118N0.StateInfo;
import p172T0.SamsungPayManager;
import p313g3.AbstractServiceCompanion;
import p361l1.CloseSystemDialogsReceiver;
import p369m.AndroidPermissionManager;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.Threading;
import p492y2.DI;
import p509F2.AsyncLoggerDecorator;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.FunctionReferenceImpl;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SamsungPayService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b\u001e\u0010(R\u0014\u0010+\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010*¨\u0006."}, m19802d2 = {"Lcom/adguard/android/service/SamsungPayService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Lm6/E;", "l", "(Landroid/content/Context;)V", "m", "g", "", "e", "Ljava/lang/Object;", "sync", "", IntegerTokenConverter.CONVERTER_KEY, "Z", "started", "LN0/g;", "j", "Lm6/g;", "()LN0/g;", "protectionManager", "LK0/a;", "k", "h", "()LK0/a;", "processManager", "Lp2/M;", "()Lp2/M;", "threading", "()Z", "isSamsungPayForeground", "a", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SamsungPayService extends Service {

    /* JADX INFO: renamed from: m, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final Object sync = new Object();

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public boolean started;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Lazy5 protectionManager;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final Lazy5 processManager;

    /* JADX INFO: renamed from: l, reason: from kotlin metadata */
    public final Lazy5 threading;

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$a */
    /* JADX INFO: compiled from: SamsungPayService.kt */
    @Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m19802d2 = {"Lcom/adguard/android/service/SamsungPayService$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LT0/a;", "manager", "Lm/a;", "androidPermissionManager", "Lp2/e;", "bus", "<init>", "(Landroid/content/Context;LT0/a;Lm/a;Lp2/e;)V", "LN0/i;", "info", "Lm6/E;", DateTokenConverter.CONVERTER_KEY, "(LN0/i;)V", "Ll1/a$b;", NotificationCompat.CATEGORY_EVENT, "c", "(Ll1/a$b;)V", "a", "Landroid/content/Context;", "b", "LT0/a;", "Lm/a;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class C3592a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final SamsungPayManager manager;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final AndroidPermissionManager androidPermissionManager;

        /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$a$a */
        /* JADX INFO: compiled from: SamsungPayService.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
            public a(Object obj) {
                super(1, obj, C3592a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
                m10758t(stateInfo);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m10758t(StateInfo p9) {
                Intrinsics.m19859f(p9, "p0");
                ((C3592a) this.receiver).m10757d(p9);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$a$b */
        /* JADX INFO: compiled from: SamsungPayService.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<CloseSystemDialogsReceiver.b, Unit> {
            public b(Object obj) {
                super(1, obj, C3592a.class, "onCloseSystemDialogsEvent", "onCloseSystemDialogsEvent(Lcom/adguard/android/receiver/CloseSystemDialogsReceiver$CloseSystemDialogsEvent;)V", 0);
            }

            @Override // p522kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CloseSystemDialogsReceiver.b bVar) {
                m10759t(bVar);
                return Unit.f18551a;
            }

            /* JADX INFO: renamed from: t */
            public final void m10759t(CloseSystemDialogsReceiver.b p9) {
                Intrinsics.m19859f(p9, "p0");
                ((C3592a) this.receiver).m10756c(p9);
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$a$c */
        /* JADX INFO: compiled from: SamsungPayService.kt */
        @Metadata(m19803k = 3, m19804mv = {1, 9, 0}, m19806xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f9401a;

            static {
                int[] iArr = new int[StateInfo.d.values().length];
                try {
                    iArr[StateInfo.d.Started.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[StateInfo.d.Restarting.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[StateInfo.d.Stopped.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[StateInfo.d.Paused.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                try {
                    iArr[StateInfo.d.Starting.ordinal()] = 5;
                } catch (NoSuchFieldError unused5) {
                }
                f9401a = iArr;
            }
        }

        public C3592a(Context context, SamsungPayManager manager, AndroidPermissionManager androidPermissionManager, Bus bus) {
            Intrinsics.m19859f(context, "context");
            Intrinsics.m19859f(manager, "manager");
            Intrinsics.m19859f(androidPermissionManager, "androidPermissionManager");
            Intrinsics.m19859f(bus, "bus");
            this.context = context;
            this.manager = manager;
            this.androidPermissionManager = androidPermissionManager;
            bus.mo23021c(Reflection.m19809b(StateInfo.class), false, false, true, new a(this));
            bus.mo23021c(Reflection.m19809b(CloseSystemDialogsReceiver.b.class), false, false, true, new b(this));
        }

        /* JADX INFO: renamed from: c */
        public final void m10756c(CloseSystemDialogsReceiver.b event) {
            if (!this.manager.mo6215w()) {
                SamsungPayService.INSTANCE.getLOG().debug("Samsung Pay autopause is disabled, do nothing");
            } else if (!this.androidPermissionManager.mo21161a()) {
                SamsungPayService.INSTANCE.getLOG().debug("Should not schedule exact alarms, do nothing");
            } else {
                Companion companion = SamsungPayService.INSTANCE;
                companion.m10766r(this.context, companion.getACTION_START(), 2000L);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m10757d(StateInfo info) {
            if (c.f9401a[info.getState().ordinal()] != 1) {
                return;
            }
            Companion companion = SamsungPayService.INSTANCE;
            companion.getLOG().info("Protection is started, cancelling Samsung Pay alarms and stopping the service");
            companion.m10764p(this.context);
            companion.mo10783k(this.context);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SamsungPayService.kt */
    @Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, m19802d2 = {"Lcom/adguard/android/service/SamsungPayService$b;", "Lg3/a;", "Lcom/adguard/android/service/SamsungPayService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "action", "", "interval", "", "r", "(Landroid/content/Context;Ljava/lang/String;J)Z", "Lm6/E;", "p", "(Landroid/content/Context;)V", "Landroid/app/PendingIntent;", "q", "(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent;", "CHECK_SAMSUNG_PAY_DELAY", "J", "CHECK_SAMSUNG_PAY_FOREGROUND_STATE", "Ljava/lang/String;", "getCHECK_SAMSUNG_PAY_FOREGROUND_STATE$base_tvRelease$annotations", "START_SERVICE_DELAY", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<SamsungPayService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: p */
        public final void m10764p(Context context) {
            AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(context, AlarmManager.class);
            if (alarmManager == null) {
                getLOG().warn("Cannot get AlarmManager");
            } else {
                alarmManager.cancel(m10765q(context, "Check Samsung Pay foreground state"));
                alarmManager.cancel(m10765q(context, getACTION_START()));
            }
        }

        /* JADX INFO: renamed from: q */
        public final PendingIntent m10765q(Context context, String str) {
            PendingIntent service = PendingIntent.getService(context, 0, new Intent(context, (Class<?>) SamsungPayService.class).setAction(str), PendingIntentExtensions.m102a(0));
            Intrinsics.m19858e(service, "getService(...)");
            return service;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m10766r(Context context, String action, long interval) {
            getLOG().debug("Request 'set alarm about 'Samsung Pay is working' received, action=[" + action + "] interval=[" + interval + "]");
            AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(context, AlarmManager.class);
            if (alarmManager == null) {
                SamsungPayService.INSTANCE.getLOG().warn("Cannot get AlarmManager");
                return false;
            }
            alarmManager.setExactAndAllowWhileIdle(0, System.currentTimeMillis() + interval, m10765q(context, action));
            return true;
        }

        public Companion() {
            super(Reflection.m19809b(SamsungPayService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$c */
    /* JADX INFO: compiled from: SamsungPayService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3594c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9403i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3594c(Context context) {
            super(0);
            this.f9403i = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = SamsungPayService.this.sync;
            SamsungPayService samsungPayService = SamsungPayService.this;
            Context context = this.f9403i;
            synchronized (obj) {
                Companion companion = SamsungPayService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    if (!samsungPayService.started) {
                        companion.getLOG().info("SamsungPayService is not started, do nothing");
                        samsungPayService.stopSelf();
                    } else if (samsungPayService.m10751k()) {
                        companion.m10766r(context, "Check Samsung Pay foreground state", 10000L);
                    } else {
                        ProtectionStarter.a.m4492a(samsungPayService.m10749i(), null, 1, null);
                        samsungPayService.m10753m(context);
                    }
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f18551a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$d */
    /* JADX INFO: compiled from: SamsungPayService.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3595d extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f9405i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3595d(Context context) {
            super(0);
            this.f9405i = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = SamsungPayService.this.sync;
            SamsungPayService samsungPayService = SamsungPayService.this;
            Context context = this.f9405i;
            synchronized (obj) {
                Companion companion = SamsungPayService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    if (samsungPayService.started) {
                        companion.getLOG().info("SamsungPayService is already started, do nothing");
                    } else if (samsungPayService.m10751k()) {
                        samsungPayService.m10749i().m4379I0(StateInfo.c.d.f3762a);
                        companion.getLOG().info("Starting SamsungPayService");
                        if (companion.m10766r(context, "Check Samsung Pay foreground state", 10000L)) {
                            samsungPayService.started = true;
                        } else {
                            samsungPayService.stopSelf();
                        }
                    } else {
                        companion.getLOG().info("Samsung Pay is not foreground, do nothing");
                        samsungPayService.stopSelf();
                    }
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f18551a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3596e extends Lambda implements InterfaceC0107a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9406e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3596e(String str) {
            super(0);
            this.f9406e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [N0.g, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProtectionManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProtectionManager.class), this.f9406e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3597f extends Lambda implements InterfaceC0107a<ProcessManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9407e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3597f(String str) {
            super(0);
            this.f9407e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [K0.a, java.lang.Object] */
        @Override // p016B6.InterfaceC0107a
        public final ProcessManager invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(ProcessManager.class), this.f9407e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m19801d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class C3598g extends Lambda implements InterfaceC0107a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f9408e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C3598g(String str) {
            super(0);
            this.f9408e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, p2.M] */
        @Override // p016B6.InterfaceC0107a
        public final Threading invoke() {
            return DI.f21784a.m26163f(Reflection.m19809b(Threading.class), this.f9408e);
        }
    }

    public SamsungPayService() {
        DI di = DI.f21784a;
        this.protectionManager = LazyJVM.m21605a(new C3596e(null));
        this.processManager = LazyJVM.m21605a(new C3597f(null));
        this.threading = LazyJVM.m21605a(new C3598g(null));
    }

    /* JADX INFO: renamed from: g */
    public final void m10747g(Context context) {
        m10750j().getBackground().mo22949a(new C3594c(context));
    }

    /* JADX INFO: renamed from: h */
    public final ProcessManager m10748h() {
        return (ProcessManager) this.processManager.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final ProtectionManager m10749i() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final Threading m10750j() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m10751k() {
        Set<String> setM6216a = SamsungPayManager.INSTANCE.m6216a();
        if ((setM6216a instanceof Collection) && setM6216a.isEmpty()) {
            return false;
        }
        Iterator<T> it = setM6216a.iterator();
        while (it.hasNext()) {
            if (m10748h().mo3217a((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final void m10752l(Context context) {
        m10750j().getBackground().mo22949a(new C3595d(context));
    }

    /* JADX INFO: renamed from: m */
    public final void m10753m(Context context) {
        synchronized (this.sync) {
            Companion companion = INSTANCE;
            companion.getLOG().info("Stopping SamsungPayService");
            companion.m10764p(context);
            this.started = false;
            stopSelf();
            Unit unit = Unit.f18551a;
        }
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int flags, int startId) {
        String action = intent != null ? intent.getAction() : null;
        Companion companion = INSTANCE;
        if (Intrinsics.m19854a(action, companion.getACTION_START())) {
            Context applicationContext = getApplicationContext();
            Intrinsics.m19858e(applicationContext, "getApplicationContext(...)");
            m10752l(applicationContext);
            return 2;
        }
        if (Intrinsics.m19854a(action, "Check Samsung Pay foreground state")) {
            Context applicationContext2 = getApplicationContext();
            Intrinsics.m19858e(applicationContext2, "getApplicationContext(...)");
            m10747g(applicationContext2);
            return 2;
        }
        companion.getLOG().warn("Invalid action received: " + action);
        stopSelf();
        return 2;
    }
}
