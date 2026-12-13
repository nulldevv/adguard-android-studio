package p493u1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import kotlin.Logger2;
import kotlin.LoggerFactory;
import p070H.FirewallManager;
import p323e7.Unit;
import p407m3.SerialWorkExecutor;
import p407m3.Threading;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;
import p568kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: u1.b, reason: use source file name */
/* JADX INFO: compiled from: FirewallNotificationReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m34209d2 = {"Lu1/b;", "Landroid/content/BroadcastReceiver;", "LH/x;", "firewallManager", "Lm3/N;", "threading", "<init>", "(LH/x;Lm3/N;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Le7/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "LH/x;", "Lm3/L;", "b", "Lm3/L;", "executor", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class FirewallNotificationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f40107d = LoggerFactory.f756a.m1215b(Reflection.m34216b(FirewallNotificationReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor executor;

    /* JADX INFO: renamed from: u1.b$b */
    /* JADX INFO: compiled from: FirewallNotificationReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f40110e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallNotificationReceiver f40111i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent, FirewallNotificationReceiver firewallNotificationReceiver) {
            super(0);
            this.f40110e = intent;
            this.f40111i = firewallNotificationReceiver;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer numValueOf = Integer.valueOf(this.f40110e.getIntExtra("uid", 0));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                String stringExtra = this.f40110e.getStringExtra("package name");
                if (stringExtra == null) {
                    return;
                }
                FirewallNotificationReceiver.f40107d.debug("Receive request 'add app " + stringExtra + " with uid " + iIntValue + " to the temporary allowed apps'");
                this.f40111i.firewallManager.mo4085D5(stringExtra, iIntValue);
            }
        }
    }

    /* JADX INFO: renamed from: u1.b$c */
    /* JADX INFO: compiled from: FirewallNotificationReceiver.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Le7/E;", "invoke", "()V", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC10177a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f40112e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallNotificationReceiver f40113i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Intent intent, FirewallNotificationReceiver firewallNotificationReceiver) {
            super(0);
            this.f40112e = intent;
            this.f40113i = firewallNotificationReceiver;
        }

        @Override // p488t7.InterfaceC10177a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f31232a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer numValueOf = Integer.valueOf(this.f40112e.getIntExtra("uid", 0));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                String stringExtra = this.f40112e.getStringExtra("package name");
                if (stringExtra == null) {
                    return;
                }
                FirewallNotificationReceiver.f40107d.debug("Receive request 'add app " + stringExtra + " with uid " + iIntValue + " to the mute app'");
                this.f40113i.firewallManager.mo4119n7(iIntValue, false);
                this.f40113i.firewallManager.mo4096P7(iIntValue);
            }
        }
    }

    public FirewallNotificationReceiver(FirewallManager firewallManager, Threading threading) {
        Intrinsics3.m34267g(firewallManager, "firewallManager");
        Intrinsics3.m34267g(threading, "threading");
        this.firewallManager = firewallManager;
        this.executor = threading.mo34954b("firewall-notification-receiver");
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        String action;
        if (context == null || intent == null || (action = intent.getAction()) == null) {
            return;
        }
        int iHashCode = action.hashCode();
        if (iHashCode == -581348773) {
            if (action.equals("Allow app temporary")) {
                this.executor.mo34931d(new b(intent, this));
            }
        } else if (iHashCode == 931465146 && action.equals("Mute app")) {
            this.executor.mo34931d(new c(intent, this));
        }
    }
}
