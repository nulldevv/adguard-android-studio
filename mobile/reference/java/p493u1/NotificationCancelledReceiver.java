package p493u1;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p061G0.NotificationManager;
import p070H.FirewallManager;
import p101K0.PlusManager;
import p359i.ApplicationUpdateManager;
import p407m3.Threading;
import p558S4.BaseNotificationCancelledReceiver;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: u1.c, reason: use source file name */
/* JADX INFO: compiled from: NotificationCancelledReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m34209d2 = {"Lu1/c;", "LS4/a;", "LG0/c;", "notificationManager", "LH/x;", "firewallManager", "LK0/a;", "plusManager", "Li/d;", "applicationUpdateManager", "Lm3/N;", "threading", "<init>", "(LG0/c;LH/x;LK0/a;Li/d;Lm3/N;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "", "notificationId", "Le7/E;", "a", "(Landroid/content/Context;Landroid/content/Intent;I)V", "e", "LH/x;", "f", "LK0/a;", "g", "Li/d;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NotificationCancelledReceiver extends BaseNotificationCancelledReceiver {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: f, reason: from kotlin metadata */
    public final PlusManager plusManager;

    /* JADX INFO: renamed from: g, reason: from kotlin metadata */
    public final ApplicationUpdateManager applicationUpdateManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NotificationCancelledReceiver(NotificationManager notificationManager, FirewallManager firewallManager, PlusManager plusManager, ApplicationUpdateManager applicationUpdateManager, Threading threading) {
        super(notificationManager, threading);
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(plusManager, "plusManager");
        Intrinsics3.m34267g(applicationUpdateManager, "applicationUpdateManager");
        Intrinsics3.m34267g(threading, "threading");
        this.firewallManager = firewallManager;
        this.plusManager = plusManager;
        this.applicationUpdateManager = applicationUpdateManager;
    }

    @Override // p558S4.BaseNotificationCancelledReceiver
    /* JADX INFO: renamed from: a */
    public void mo10781a(Context context, Intent intent, int notificationId) {
        Intrinsics3.m34267g(context, "context");
        Intrinsics3.m34267g(intent, "intent");
        this.firewallManager.mo4100Ta(notificationId);
        this.plusManager.mo7012Ha(notificationId);
        this.applicationUpdateManager.m29687Jb(notificationId);
    }
}
