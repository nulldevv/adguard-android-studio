package p558S4;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p323e7.Unit;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: S4.a, reason: use source file name */
/* JADX INFO: compiled from: BaseNotificationCancelledReceiver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\b\b\u0016\u0018\u0000 \u00192\u00020\u0001:\u0001\u0014B\u0019\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u0006\u0010\nJ#\u0010\u0010\u001a\u00020\u000f2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J'\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"LS4/a;", "Landroid/content/BroadcastReceiver;", "LS4/b;", "notificationManager", "Lm3/L;", "executor", "<init>", "(LS4/b;Lm3/L;)V", "Lm3/N;", "threading", "(LS4/b;Lm3/N;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "", "notificationId", "a", "(Landroid/content/Context;Landroid/content/Intent;I)V", "LS4/b;", "b", "Lm3/L;", "c", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class BaseNotificationCancelledReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f9330d = LoggerFactory.f756a.m1215b(Reflection.m34216b(BaseNotificationCancelledReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final BaseNotificationManager notificationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor executor;

    /* JADX INFO: renamed from: S4.a$b */
    /* JADX INFO: compiled from: BaseNotificationCancelledReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f9333e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ BaseNotificationCancelledReceiver f9334i;

        /* JADX INFO: renamed from: j */
        public final /* synthetic */ Context f9335j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent, BaseNotificationCancelledReceiver baseNotificationCancelledReceiver, Context context) {
            super(0);
            this.f9333e = intent;
            this.f9334i = baseNotificationCancelledReceiver;
            this.f9335j = context;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            int intExtra = this.f9333e.getIntExtra(this.f9334i.notificationManager.mo3679r(), -1);
            BaseNotificationCancelledReceiver.f9330d.debug("Notification cancelled broadcast received, notification ID: " + intExtra);
            this.f9334i.notificationManager.m10800v(intExtra);
            this.f9334i.mo10781a(this.f9335j, this.f9333e, intExtra);
        }
    }

    public BaseNotificationCancelledReceiver(BaseNotificationManager baseNotificationManager, SerialWorkExecutor serialWorkExecutor) {
        this.notificationManager = baseNotificationManager;
        this.executor = serialWorkExecutor;
    }

    /* JADX INFO: renamed from: a */
    public void mo10781a(Context context, Intent intent, int notificationId) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(intent, "intent");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (context == null || intent == null) {
            return;
        }
        this.executor.mo34931d(new b(intent, this, context));
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BaseNotificationCancelledReceiver(BaseNotificationManager notificationManager, Threading threading) {
        this(notificationManager, threading.mo34954b("base-notification-cancelled-receiver"));
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(threading, "threading");
    }
}
