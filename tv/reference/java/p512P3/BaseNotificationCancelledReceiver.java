package p512P3;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: P3.a, reason: use source file name */
/* JADX INFO: compiled from: BaseNotificationCancelledReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m19802d2 = {"LP3/a;", "Landroid/content/BroadcastReceiver;", "LP3/b;", "notificationManager", "Lp2/K;", "executor", "<init>", "(LP3/b;Lp2/K;)V", "Lp2/M;", "threading", "(LP3/b;Lp2/M;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "notificationId", "a", "(Landroid/content/Context;Landroid/content/Intent;I)V", "LP3/b;", "b", "Lp2/K;", "c", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class BaseNotificationCancelledReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f4299d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(BaseNotificationCancelledReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BaseNotificationManager notificationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor executor;

    /* JADX INFO: renamed from: P3.a$b */
    /* JADX INFO: compiled from: BaseNotificationCancelledReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f4302e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationCancelledReceiver f4303i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f4304j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent, BaseNotificationCancelledReceiver baseNotificationCancelledReceiver, Context context) {
            super(0);
            this.f4302e = intent;
            this.f4303i = baseNotificationCancelledReceiver;
            this.f4304j = context;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int intExtra = this.f4302e.getIntExtra(this.f4303i.notificationManager.mo242r(), -1);
            BaseNotificationCancelledReceiver.f4299d.debug("Notification cancelled broadcast received, notification ID: " + intExtra);
            this.f4303i.notificationManager.m5104v(intExtra);
            this.f4303i.mo5085a(this.f4304j, this.f4302e, intExtra);
        }
    }

    public BaseNotificationCancelledReceiver(BaseNotificationManager baseNotificationManager, SerialWorkExecutor serialWorkExecutor) {
        this.notificationManager = baseNotificationManager;
        this.executor = serialWorkExecutor;
    }

    /* JADX INFO: renamed from: a */
    public void mo5085a(Context context, Intent intent, int notificationId) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(intent, "intent");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        this.executor.mo22949a(new b(intent, this, context));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseNotificationCancelledReceiver(BaseNotificationManager notificationManager, Threading threading) {
        this(notificationManager, threading.mo22973b("base-notification-cancelled-receiver"));
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(threading, "threading");
    }
}
