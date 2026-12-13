package p155R1;

import android.content.Intent;
import android.os.Bundle;
import p010B0.NotificationManager;
import p045F.FirewallManager;
import p148Q3.Symbiote;
import p148Q3.SymbioticActivity;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: R1.d, reason: use source file name */
/* JADX INFO: compiled from: NotificationSupportSymbiote.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, m19802d2 = {"LR1/d;", "LQ3/a;", "LB0/c;", "notificationManager", "LF/x;", "firewallManager", "<init>", "(LB0/c;LF/x;)V", "LQ3/d;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "LQ3/a$b;", "e", "(LQ3/d;Landroid/os/Bundle;)LQ3/a$b;", "Landroid/content/Intent;", "intent", "Lm6/E;", "b", "(LQ3/d;Landroid/content/Intent;)V", "a", "LB0/c;", "LF/x;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class NotificationSupportSymbiote extends Symbiote {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f5045d = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(NotificationSupportSymbiote.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    public NotificationSupportSymbiote(NotificationManager notificationManager, FirewallManager firewallManager) {
        Intrinsics.m19859f(notificationManager, "notificationManager");
        Intrinsics.m19859f(firewallManager, "firewallManager");
        this.notificationManager = notificationManager;
        this.firewallManager = firewallManager;
    }

    @Override // p148Q3.Symbiote
    /* JADX INFO: renamed from: b */
    public void mo5396b(SymbioticActivity activity, Intent intent) {
        Intrinsics.m19859f(activity, "activity");
        if (intent != null) {
            Integer numValueOf = Integer.valueOf(intent.getIntExtra("notification_cancelled_extra", -1));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                f5045d.debug("Request 'on receive the notification canceled' received, the nofication ID: " + iIntValue);
                this.notificationManager.m5104v(iIntValue);
                this.firewallManager.mo1384I1(iIntValue);
            }
        }
    }

    @Override // p148Q3.Symbiote
    /* JADX INFO: renamed from: e */
    public Symbiote.b mo5399e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics.m19859f(activity, "activity");
        Integer numValueOf = Integer.valueOf(activity.getIntent().getIntExtra("notification_cancelled_extra", -1));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return Symbiote.b.C7714b.f4714a;
        }
        int iIntValue = numValueOf.intValue();
        f5045d.debug("Request 'on receive the notification canceled' received, the nofication ID: " + iIntValue);
        this.notificationManager.m5104v(iIntValue);
        this.firewallManager.mo1384I1(iIntValue);
        return Symbiote.b.C7714b.f4714a;
    }
}
