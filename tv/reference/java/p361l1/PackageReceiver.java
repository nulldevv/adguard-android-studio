package p361l1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import ch.qos.logback.core.CoreConstants;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p402p2.Bus;
import p402p2.SerialWorkExecutor;
import p402p2.Threading;
import p509F2.Logger2;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l1.d, reason: use source file name */
/* JADX INFO: compiled from: PackageReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u000f2\u00020\u0001:\u0002\u0011\u0014B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m19802d2 = {"Ll1/d;", "Landroid/content/BroadcastReceiver;", "Lp2/e;", "bus", "Lp2/M;", "threading", "<init>", "(Lp2/e;Lp2/M;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "c", "(Landroid/content/Intent;)V", "a", "Lp2/e;", "Lp2/K;", "b", "Lp2/K;", "executor", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PackageReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final Logger2 f16898d = LoggerFactory.f1319a.m1582b(Reflection.m19809b(PackageReceiver.class));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final SerialWorkExecutor executor;

    /* JADX INFO: renamed from: l1.d$b */
    /* JADX INFO: compiled from: PackageReceiver.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u000f\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0013\u0010\u0016¨\u0006\u0017"}, m19802d2 = {"Ll1/d$b;", "", "", "action", "packageName", "", "appReplaced", "<init>", "(Ljava/lang/String;Ljava/lang/String;Z)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "b", "c", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class b {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata */
        public final String action;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata */
        public final String packageName;

        /* JADX INFO: renamed from: c, reason: from kotlin metadata */
        public final boolean appReplaced;

        public b(String action, String packageName, boolean z9) {
            Intrinsics.m19859f(action, "action");
            Intrinsics.m19859f(packageName, "packageName");
            this.action = action;
            this.packageName = packageName;
            this.appReplaced = z9;
        }

        /* JADX INFO: renamed from: a, reason: from getter */
        public final String getAction() {
            return this.action;
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final boolean getAppReplaced() {
            return this.appReplaced;
        }

        /* JADX INFO: renamed from: c, reason: from getter */
        public final String getPackageName() {
            return this.packageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof b)) {
                return false;
            }
            b bVar = (b) other;
            return Intrinsics.m19854a(this.action, bVar.action) && Intrinsics.m19854a(this.packageName, bVar.packageName) && this.appReplaced == bVar.appReplaced;
        }

        public int hashCode() {
            return (((this.action.hashCode() * 31) + this.packageName.hashCode()) * 31) + Boolean.hashCode(this.appReplaced);
        }

        public String toString() {
            return "[action='" + this.action + "' appReplaced=" + this.appReplaced + " packageName=" + this.packageName + "]";
        }
    }

    /* JADX INFO: renamed from: l1.d$c */
    /* JADX INFO: compiled from: PackageReceiver.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Lm6/E;", "invoke", "()V", "<anonymous>"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class c extends Lambda implements InterfaceC0107a<Unit> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ Intent f16904e;

        /* JADX INFO: renamed from: i */
        public final /* synthetic */ PackageReceiver f16905i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(Intent intent, PackageReceiver packageReceiver) {
            super(0);
            this.f16904e = intent;
            this.f16905i = packageReceiver;
        }

        @Override // p016B6.InterfaceC0107a
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f18551a;
        }

        /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            PackageReceiver.f16898d.debug("Intent received, phase 'beginning' , intent: " + this.f16904e);
            this.f16905i.m19988c(this.f16904e);
            PackageReceiver.f16898d.debug("Intent received, phase 'intent has been handled'");
        }
    }

    public PackageReceiver(Bus bus, Threading threading) {
        Intrinsics.m19859f(bus, "bus");
        Intrinsics.m19859f(threading, "threading");
        this.bus = bus;
        this.executor = threading.mo22973b("package-receiver");
    }

    /* JADX INFO: renamed from: c */
    public final void m19988c(Intent intent) {
        String action = intent.getAction();
        if (action != null) {
            int iHashCode = action.hashCode();
            if (iHashCode != 525384130) {
                if (iHashCode != 1544582882) {
                    if (iHashCode != 1580442797 || !action.equals("android.intent.action.PACKAGE_FULLY_REMOVED")) {
                        return;
                    }
                } else if (!action.equals("android.intent.action.PACKAGE_ADDED")) {
                    return;
                }
            } else if (!action.equals("android.intent.action.PACKAGE_REMOVED")) {
                return;
            }
            Uri data = intent.getData();
            String schemeSpecificPart = data != null ? data.getSchemeSpecificPart() : null;
            if (schemeSpecificPart == null) {
                return;
            }
            b bVar = new b(action, schemeSpecificPart, intent.getBooleanExtra("android.intent.extra.REPLACING", false));
            f16898d.info("Intent received, phase 'action is suitable, post about it', event: " + bVar);
            this.bus.mo23020b(Reflection.m19809b(b.class), bVar);
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(intent, "intent");
        this.executor.mo22949a(new c(intent, this));
    }
}
