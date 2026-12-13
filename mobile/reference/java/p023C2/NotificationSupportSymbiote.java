package p023C2;

import android.content.Intent;
import android.os.Bundle;
import kotlin.AsyncLoggerDecorator;
import kotlin.LoggerFactory;
import p061G0.NotificationManager;
import p070H.FirewallManager;
import p195T4.Symbiote;
import p195T4.SymbioticActivity;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: C2.e, reason: use source file name */
/* JADX INFO: compiled from: NotificationSupportSymbiote.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00172\u00020\u0001:\u0001\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ!\u0010\u0012\u001a\u00020\u00112\u0006\u0010\t\u001a\u00020\b2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"LC2/e;", "LT4/a;", "LG0/c;", "notificationManager", "LH/x;", "firewallManager", "<init>", "(LG0/c;LH/x;)V", "LT4/d;", "activity", "Landroid/os/Bundle;", "savedInstanceState", "LT4/a$b;", "e", "(LT4/d;Landroid/os/Bundle;)LT4/a$b;", "Landroid/content/Intent;", "intent", "Le7/E;", "b", "(LT4/d;Landroid/content/Intent;)V", "a", "LG0/c;", "LH/x;", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class NotificationSupportSymbiote extends Symbiote {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f695d = new AsyncLoggerDecorator(LoggerFactory.f756a.m1215b(Reflection.m34216b(NotificationSupportSymbiote.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final NotificationManager notificationManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    public NotificationSupportSymbiote(NotificationManager notificationManager, FirewallManager firewallManager) {
        Intrinsics3.m34267g(notificationManager, "notificationManager");
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        this.notificationManager = notificationManager;
        this.firewallManager = firewallManager;
    }

    @Override // p195T4.Symbiote
    /* JADX INFO: renamed from: b */
    public void mo1110b(SymbioticActivity activity, Intent intent) {
        Intrinsics3.m34267g(activity, "activity");
        if (intent != null) {
            Integer numValueOf = Integer.valueOf(intent.getIntExtra("notification_cancelled_extra", -1));
            if (numValueOf.intValue() == -1) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                f695d.debug("Request 'on receive the notification canceled' received, the nofication ID: " + iIntValue);
                this.notificationManager.m10800v(iIntValue);
                this.firewallManager.mo4100Ta(iIntValue);
            }
        }
    }

    @Override // p195T4.Symbiote
    /* JADX INFO: renamed from: e */
    public Symbiote.b mo1111e(SymbioticActivity activity, Bundle savedInstanceState) {
        Intrinsics3.m34267g(activity, "activity");
        Integer numValueOf = Integer.valueOf(activity.getIntent().getIntExtra("notification_cancelled_extra", -1));
        if (numValueOf.intValue() == -1) {
            numValueOf = null;
        }
        if (numValueOf == null) {
            return Symbiote.b.C10986b.f9987a;
        }
        int iIntValue = numValueOf.intValue();
        f695d.debug("Request 'on receive the notification canceled' received, the nofication ID: " + iIntValue);
        this.notificationManager.m10800v(iIntValue);
        this.firewallManager.mo4100Ta(iIntValue);
        return Symbiote.b.C10986b.f9987a;
    }
}
