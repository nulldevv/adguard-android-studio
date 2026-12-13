package p361l1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p016B6.InterfaceC0107a;
import p045F.FirewallManager;
import p376m6.Unit;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l1.b, reason: use source file name */
/* JADX INFO: compiled from: FirewallNotificationReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00152\u00020\u0001:\u0001\u000fB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m19802d2 = {"Ll1/b;", "Landroid/content/BroadcastReceiver;", "LF/x;", "firewallManager", "Lp2/M;", "threading", "<init>", "(LF/x;Lp2/M;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "LF/x;", "Lp2/K;", "b", "Lp2/K;", "executor", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FirewallNotificationReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f16887d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(FirewallNotificationReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final FirewallManager firewallManager;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor executor;

    /* JADX INFO: renamed from: l1.b$b */
    /* JADX INFO: compiled from: FirewallNotificationReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f16890e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallNotificationReceiver f16891i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(Intent intent, FirewallNotificationReceiver firewallNotificationReceiver) {
            super(0);
            this.f16890e = intent;
            this.f16891i = firewallNotificationReceiver;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer numValueOf = Integer.valueOf(this.f16890e.getIntExtra("uid", 0));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                String stringExtra = this.f16890e.getStringExtra("package name");
                if (stringExtra == null) {
                    return;
                }
                FirewallNotificationReceiver.f16887d.debug("Receive request 'add app " + stringExtra + " with uid " + iIntValue + " to the temporary allowed apps'");
                this.f16891i.firewallManager.mo1385J0(stringExtra, iIntValue);
            }
        }
    }

    /* JADX INFO: renamed from: l1.b$c */
    /* JADX INFO: compiled from: FirewallNotificationReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f16892e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ FirewallNotificationReceiver f16893i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Intent intent, FirewallNotificationReceiver firewallNotificationReceiver) {
            super(0);
            this.f16892e = intent;
            this.f16893i = firewallNotificationReceiver;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            Integer numValueOf = Integer.valueOf(this.f16892e.getIntExtra("uid", 0));
            if (numValueOf.intValue() == 0) {
                numValueOf = null;
            }
            if (numValueOf != null) {
                int iIntValue = numValueOf.intValue();
                String stringExtra = this.f16892e.getStringExtra("package name");
                if (stringExtra == null) {
                    return;
                }
                FirewallNotificationReceiver.f16887d.debug("Receive request 'add app " + stringExtra + " with uid " + iIntValue + " to the mute app'");
                this.f16893i.firewallManager.mo1388d1(iIntValue, false);
                this.f16893i.firewallManager.mo1389l1(iIntValue);
            }
        }
    }

    public FirewallNotificationReceiver(FirewallManager firewallManager, Threading threading) {
        Intrinsics.m19859f(firewallManager, "firewallManager");
        Intrinsics.m19859f(threading, "threading");
        this.firewallManager = firewallManager;
        this.executor = threading.mo22973b("firewall-notification-receiver");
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
                this.executor.mo22949a(new b(intent, this));
            }
        } else if (iHashCode == 931465146 && action.equals("Mute app")) {
            this.executor.mo22949a(new c(intent, this));
        }
    }
}
