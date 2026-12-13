package p361l1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p010B0.LogLevelNotificationTapEvent;
import p010B0.SlowDownNotificationManager;
import p402p2.Bus;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l1.e, reason: use source file name */
/* JADX INFO: compiled from: SlowDownNotificationReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Ll1/e;", "Landroid/content/BroadcastReceiver;", "LB0/e;", "slowDownNotificationManager", "Lp2/e;", "bus", "<init>", "(LB0/e;Lp2/e;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "LB0/e;", "b", "Lp2/e;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SlowDownNotificationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f16907d = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(SlowDownNotificationReceiver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final SlowDownNotificationManager slowDownNotificationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    public SlowDownNotificationReceiver(SlowDownNotificationManager slowDownNotificationManager, Bus bus) {
        Intrinsics.m19859f(slowDownNotificationManager, "slowDownNotificationManager");
        Intrinsics.m19859f(bus, "bus");
        this.slowDownNotificationManager = slowDownNotificationManager;
        this.bus = bus;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (intent == null || intent.getAction() == null) {
            return;
        }
        AsyncLoggerDecorator asyncLoggerDecorator = f16907d;
        asyncLoggerDecorator.debug("SlowDownNotificationReceiver received intent " + intent);
        this.slowDownNotificationManager.m254d();
        this.bus.mo23020b(Reflection.m19809b(LogLevelNotificationTapEvent.class), new LogLevelNotificationTapEvent());
        asyncLoggerDecorator.debug("SlowDownNotificationReceiver handled received intent");
    }
}
