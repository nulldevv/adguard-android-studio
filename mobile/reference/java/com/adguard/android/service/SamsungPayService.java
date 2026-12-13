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
import kotlin.AsyncLoggerDecorator;
import p161Q0.ProcessManager;
import p191T0.ProtectionManager;
import p191T0.ProtectionStarter;
import p191T0.StateInfo;
import p251Z0.SamsungPayManager;
import p309d4.AbstractServiceCompanion;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p407m3.Bus;
import p407m3.Threading;
import p425o.AndroidPermissionManager;
import p488t7.InterfaceC10177a;
import p493u1.CloseSystemDialogsReceiver;
import p506v3.DI;
import p528x3.PendingIntentExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.FunctionReferenceImpl;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: compiled from: SamsungPayService.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0002,-B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0013\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0017\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0014\u0010\u0012R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u001a\u0010 R\u001b\u0010&\u001a\u00020\"8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b#\u0010\u001f\u001a\u0004\b$\u0010%R\u001b\u0010)\u001a\u00020'8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u001f\u001a\u0004\b\u001e\u0010(R\u0014\u0010+\u001a\u00020\u00198BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010*¨\u0006."}, m34209d2 = {"Lcom/adguard/android/service/SamsungPayService;", "Landroid/app/Service;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Le7/E;", "l", "(Landroid/content/Context;)V", "m", "g", "", "e", "Ljava/lang/Object;", "sync", "", IntegerTokenConverter.CONVERTER_KEY, "Z", "started", "LT0/g;", "j", "Le7/g;", "()LT0/g;", "protectionManager", "LQ0/a;", "k", "h", "()LQ0/a;", "processManager", "Lm3/N;", "()Lm3/N;", "threading", "()Z", "isSamsungPayForeground", "a", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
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
    @Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u0011H\u0002¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0019¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/service/SamsungPayService$a;", "", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "LZ0/a;", "manager", "Lo/a;", "androidPermissionManager", "Lm3/e;", "bus", "<init>", "(Landroid/content/Context;LZ0/a;Lo/a;Lm3/e;)V", "LT0/i;", "info", "Le7/E;", DateTokenConverter.CONVERTER_KEY, "(LT0/i;)V", "Lu1/a$b;", NotificationCompat.CATEGORY_EVENT, "c", "(Lu1/a$b;)V", "a", "Landroid/content/Context;", "b", "LZ0/a;", "Lo/a;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class C4418a {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final Context context;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final SamsungPayManager manager;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final AndroidPermissionManager androidPermissionManager;

        /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$a$a */
        /* JADX INFO: compiled from: SamsungPayService.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function1<StateInfo, Unit> {
            public a(Object obj) {
                super(1, obj, C4418a.class, "onProtectionStateChanged", "onProtectionStateChanged(Lcom/adguard/android/management/protection/StateInfo;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m16879b(StateInfo p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((C4418a) this.receiver).m16878d(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(StateInfo stateInfo) {
                m16879b(stateInfo);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$a$b */
        /* JADX INFO: compiled from: SamsungPayService.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<CloseSystemDialogsReceiver.b, Unit> {
            public b(Object obj) {
                super(1, obj, C4418a.class, "onCloseSystemDialogsEvent", "onCloseSystemDialogsEvent(Lcom/adguard/android/receiver/CloseSystemDialogsReceiver$CloseSystemDialogsEvent;)V", 0);
            }

            /* JADX INFO: renamed from: b */
            public final void m16880b(CloseSystemDialogsReceiver.b p10) {
                Intrinsics3.m34267g(p10, "p0");
                ((C4418a) this.receiver).m16877c(p10);
            }

            @Override // p568kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(CloseSystemDialogsReceiver.b bVar) {
                m16880b(bVar);
                return Unit.f31232a;
            }
        }

        /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$a$c */
        /* JADX INFO: compiled from: SamsungPayService.kt */
        @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
        public /* synthetic */ class c {

            /* JADX INFO: renamed from: a */
            public static final /* synthetic */ int[] f15784a;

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
                f15784a = iArr;
            }
        }

        public C4418a(Context context, SamsungPayManager manager, AndroidPermissionManager androidPermissionManager, Bus bus) {
            Intrinsics3.m34267g(context, "context");
            Intrinsics3.m34267g(manager, "manager");
            Intrinsics3.m34267g(androidPermissionManager, "androidPermissionManager");
            Intrinsics3.m34267g(bus, "bus");
            this.context = context;
            this.manager = manager;
            this.androidPermissionManager = androidPermissionManager;
            bus.mo35002b(Reflection.m34216b(StateInfo.class), false, false, true, new a(this));
            bus.mo35002b(Reflection.m34216b(CloseSystemDialogsReceiver.b.class), false, false, true, new b(this));
        }

        /* JADX INFO: renamed from: c */
        public final void m16877c(CloseSystemDialogsReceiver.b event) {
            if (!this.manager.mo13949B0()) {
                SamsungPayService.INSTANCE.getLOG().debug("Samsung Pay autopause is disabled, do nothing");
            } else if (!this.androidPermissionManager.mo35461a()) {
                SamsungPayService.INSTANCE.getLOG().debug("Should not schedule exact alarms, do nothing");
            } else {
                Companion companion = SamsungPayService.INSTANCE;
                companion.m16887r(this.context, companion.getACTION_START(), 2000L);
            }
        }

        /* JADX INFO: renamed from: d */
        public final void m16878d(StateInfo info) {
            if (c.f15784a[info.getState().ordinal()] != 1) {
                return;
            }
            Companion companion = SamsungPayService.INSTANCE;
            companion.getLOG().info("Protection is started, cancelling Samsung Pay alarms and stopping the service");
            companion.m16885p(this.context);
            companion.mo16904k(this.context);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$b, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SamsungPayService.kt */
    @Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J'\u0010\f\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u0011*\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0002¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0016\u001a\u00020\u00078\u0000X\u0081T¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0018\u0010\u0004R\u0014\u0010\u0019\u001a\u00020\t8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0015¨\u0006\u001a"}, m34209d2 = {"Lcom/adguard/android/service/SamsungPayService$b;", "Ld4/a;", "Lcom/adguard/android/service/SamsungPayService;", "<init>", "()V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "action", "", "interval", "", "r", "(Landroid/content/Context;Ljava/lang/String;J)Z", "Le7/E;", "p", "(Landroid/content/Context;)V", "Landroid/app/PendingIntent;", "q", "(Landroid/content/Context;Ljava/lang/String;)Landroid/app/PendingIntent;", "CHECK_SAMSUNG_PAY_DELAY", "J", "CHECK_SAMSUNG_PAY_FOREGROUND_STATE", "Ljava/lang/String;", "getCHECK_SAMSUNG_PAY_FOREGROUND_STATE$base_mobileRelease$annotations", "START_SERVICE_DELAY", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion extends AbstractServiceCompanion<SamsungPayService> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: p */
        public final void m16885p(Context context) {
            AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(context, AlarmManager.class);
            if (alarmManager == null) {
                getLOG().warn("Cannot get AlarmManager");
            } else {
                alarmManager.cancel(m16886q(context, "Check Samsung Pay foreground state"));
                alarmManager.cancel(m16886q(context, getACTION_START()));
            }
        }

        /* JADX INFO: renamed from: q */
        public final PendingIntent m16886q(Context context, String str) {
            PendingIntent service = PendingIntent.getService(context, 0, new Intent(context, (Class<?>) SamsungPayService.class).setAction(str), PendingIntentExtensions.m39833a(0));
            Intrinsics3.m34266f(service, "getService(...)");
            return service;
        }

        /* JADX INFO: renamed from: r */
        public final boolean m16887r(Context context, String action, long interval) {
            getLOG().debug("Request 'set alarm about 'Samsung Pay is working' received, action=[" + action + "] interval=[" + interval + "]");
            AlarmManager alarmManager = (AlarmManager) ContextCompat.getSystemService(context, AlarmManager.class);
            if (alarmManager == null) {
                SamsungPayService.INSTANCE.getLOG().warn("Cannot get AlarmManager");
                return false;
            }
            alarmManager.setExactAndAllowWhileIdle(0, System.currentTimeMillis() + interval, m16886q(context, action));
            return true;
        }

        public Companion() {
            super(Reflection.m34216b(SamsungPayService.class));
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$c */
    /* JADX INFO: compiled from: SamsungPayService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4420c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15786i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4420c(Context context) {
            super(0);
            this.f15786i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = SamsungPayService.this.sync;
            SamsungPayService samsungPayService = SamsungPayService.this;
            Context context = this.f15786i;
            synchronized (obj) {
                Companion companion = SamsungPayService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    if (!samsungPayService.started) {
                        companion.getLOG().info("SamsungPayService is not started, do nothing");
                        samsungPayService.stopSelf();
                    } else if (samsungPayService.m16872k()) {
                        companion.m16887r(context, "Check Samsung Pay foreground state", 10000L);
                    } else {
                        ProtectionStarter.a.m11396a(samsungPayService.m16870i(), null, 1, null);
                        samsungPayService.m16874m(context);
                    }
                } catch (Throwable th) {
                    log.error("Error occurred while method running safe with sync", th);
                }
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$d */
    /* JADX INFO: compiled from: SamsungPayService.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4421d extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ Context f15788i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4421d(Context context) {
            super(0);
            this.f15788i = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Object obj = SamsungPayService.this.sync;
            SamsungPayService samsungPayService = SamsungPayService.this;
            Context context = this.f15788i;
            synchronized (obj) {
                Companion companion = SamsungPayService.INSTANCE;
                AsyncLoggerDecorator log = companion.getLOG();
                try {
                    if (samsungPayService.started) {
                        companion.getLOG().info("SamsungPayService is already started, do nothing");
                    } else if (samsungPayService.m16872k()) {
                        samsungPayService.m16870i().m11283I0(StateInfo.c.d.f9921a);
                        companion.getLOG().info("Starting SamsungPayService");
                        if (companion.m16887r(context, "Check Samsung Pay foreground state", 10000L)) {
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
                Unit unit = Unit.f31232a;
            }
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$e */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4422e extends Lambda implements InterfaceC10177a<ProtectionManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15789e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4422e(String str) {
            super(0);
            this.f15789e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [T0.g, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProtectionManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProtectionManager.class), this.f15789e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$f */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4423f extends Lambda implements InterfaceC10177a<ProcessManager> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15790e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4423f(String str) {
            super(0);
            this.f15790e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [Q0.a, java.lang.Object] */
        @Override // p488t7.InterfaceC10177a
        public final ProcessManager invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(ProcessManager.class), this.f15790e);
        }
    }

    /* JADX INFO: renamed from: com.adguard.android.service.SamsungPayService$g */
    /* JADX INFO: compiled from: DI.kt */
    @Metadata(m34208d1 = {"\u0000\u0004\n\u0002\b\u0004\u0010\u0003\u001a\u00028\u0000\"\u0006\b\u0000\u0010\u0000\u0018\u0001H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"T", "invoke", "()Ljava/lang/Object;", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class C4424g extends Lambda implements InterfaceC10177a<Threading> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ String f15791e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C4424g(String str) {
            super(0);
            this.f15791e = str;
        }

        /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, m3.N] */
        @Override // p488t7.InterfaceC10177a
        public final Threading invoke() {
            return DI.f41138a.m39276f(Reflection.m34216b(Threading.class), this.f15791e);
        }
    }

    public SamsungPayService() {
        DI di = DI.f41138a;
        this.protectionManager = LazyJVM.m27662b(new C4422e(null));
        this.processManager = LazyJVM.m27662b(new C4423f(null));
        this.threading = LazyJVM.m27662b(new C4424g(null));
    }

    /* JADX INFO: renamed from: g */
    public final void m16868g(Context context) {
        m16871j().getBackground().mo34931d(new C4420c(context));
    }

    /* JADX INFO: renamed from: h */
    public final ProcessManager m16869h() {
        return (ProcessManager) this.processManager.getValue();
    }

    /* JADX INFO: renamed from: i */
    public final ProtectionManager m16870i() {
        return (ProtectionManager) this.protectionManager.getValue();
    }

    /* JADX INFO: renamed from: j */
    public final Threading m16871j() {
        return (Threading) this.threading.getValue();
    }

    /* JADX INFO: renamed from: k */
    public final boolean m16872k() {
        Set<String> setM13952a = SamsungPayManager.INSTANCE.m13952a();
        if ((setM13952a instanceof Collection) && setM13952a.isEmpty()) {
            return false;
        }
        Iterator<T> it = setM13952a.iterator();
        while (it.hasNext()) {
            if (m16869h().mo10117a((String) it.next())) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: renamed from: l */
    public final void m16873l(Context context) {
        m16871j().getBackground().mo34931d(new C4421d(context));
    }

    /* JADX INFO: renamed from: m */
    public final void m16874m(Context context) {
        synchronized (this.sync) {
            Companion companion = INSTANCE;
            companion.getLOG().info("Stopping SamsungPayService");
            companion.m16885p(context);
            this.started = false;
            stopSelf();
            Unit unit = Unit.f31232a;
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
        if (Intrinsics3.m34262b(action, companion.getACTION_START())) {
            Context applicationContext = getApplicationContext();
            Intrinsics3.m34266f(applicationContext, "getApplicationContext(...)");
            m16873l(applicationContext);
            return 2;
        }
        if (Intrinsics3.m34262b(action, "Check Samsung Pay foreground state")) {
            Context applicationContext2 = getApplicationContext();
            Intrinsics3.m34266f(applicationContext2, "getApplicationContext(...)");
            m16868g(applicationContext2);
            return 2;
        }
        companion.getLOG().warn("Invalid action received: " + action);
        stopSelf();
        return 2;
    }
}
