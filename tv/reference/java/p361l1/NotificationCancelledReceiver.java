package p361l1;

import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p010B0.NotificationManager;
import p037E0.PlusManager;
import p045F.FirewallManager;
import p329i.ApplicationUpdateManager;
import p402p2.Threading;
import p512P3.BaseNotificationCancelledReceiver;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: l1.c, reason: use source file name */
/* JADX INFO: compiled from: NotificationCancelledReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001aR\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, m19802d2 = {"Ll1/c;", "LP3/a;", "LB0/c;", "notificationManager", "LF/x;", "firewallManager", "LE0/a;", "plusManager", "Li/d;", "applicationUpdateManager", "Lp2/M;", "threading", "<init>", "(LB0/c;LF/x;LE0/a;Li/d;Lp2/M;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "", "notificationId", "Lm6/E;", "a", "(Landroid/content/Context;Landroid/content/Intent;I)V", "e", "LF/x;", "f", "LE0/a;", "g", "Li/d;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(plusManager, "plusManager");
        Intrinsics.m19859f(applicationUpdateManager, "applicationUpdateManager");
        Intrinsics.m19859f(threading, "threading");
        this.firewallManager = firewallManager;
        this.plusManager = plusManager;
        this.applicationUpdateManager = applicationUpdateManager;
    }

    @Override // p512P3.BaseNotificationCancelledReceiver
    /* JADX INFO: renamed from: a */
    public void mo5085a(Context context, Intent intent, int notificationId) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(intent, "intent");
        this.firewallManager.mo1384I1(notificationId);
        this.plusManager.mo1108H1(notificationId);
        this.applicationUpdateManager.m15555q2(notificationId);
    }
}
