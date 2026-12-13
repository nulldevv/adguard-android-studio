package p361l1;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import ch.qos.logback.core.CoreConstants;
import p382n2.AndroidVersion;
import p402p2.Bus;
import p431s1.Configurations;
import p509F2.AsyncLoggerDecorator;
import p509F2.LoggerFactory;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Reflection;

/* JADX INFO: renamed from: l1.f, reason: use source file name */
/* JADX INFO: compiled from: SystemLocaleChangeReceiver.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00132\u00020\u0001:\u0002\u000f\u0011B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\r\u001a\u00020\f2\b\u0010\t\u001a\u0004\u0018\u00010\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Ll1/f;", "Landroid/content/BroadcastReceiver;", "Ls1/a;", "configurations", "Lp2/e;", "bus", "<init>", "(Ls1/a;Lp2/e;)V", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/content/Intent;", "intent", "Lm6/E;", "onReceive", "(Landroid/content/Context;Landroid/content/Intent;)V", "a", "Ls1/a;", "b", "Lp2/e;", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class SystemLocaleChangeReceiver extends BroadcastReceiver {

    /* JADX INFO: renamed from: d */
    public static final AsyncLoggerDecorator f16911d = new AsyncLoggerDecorator(LoggerFactory.f1319a.m1582b(Reflection.m19809b(SystemLocaleChangeReceiver.class)));

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Configurations configurations;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Bus bus;

    /* JADX INFO: renamed from: l1.f$b, reason: from toString */
    /* JADX INFO: compiled from: SystemLocaleChangeReceiver.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m19802d2 = {"Ll1/f$b;", "", "", "perAppLocaleChanged", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "getPerAppLocaleChanged", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final /* data */ class SystemLocaleChangedEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean perAppLocaleChanged;

        public SystemLocaleChangedEvent(boolean z9) {
            this.perAppLocaleChanged = z9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof SystemLocaleChangedEvent) && this.perAppLocaleChanged == ((SystemLocaleChangedEvent) other).perAppLocaleChanged;
        }

        public int hashCode() {
            return Boolean.hashCode(this.perAppLocaleChanged);
        }

        public String toString() {
            return "SystemLocaleChangedEvent(perAppLocaleChanged=" + this.perAppLocaleChanged + ")";
        }
    }

    public SystemLocaleChangeReceiver(Configurations configurations, Bus bus) {
        Intrinsics.m19859f(configurations, "configurations");
        Intrinsics.m19859f(bus, "bus");
        this.configurations = configurations;
        this.bus = bus;
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        if (Intrinsics.m19854a(intent != null ? intent.getAction() : null, "android.intent.action.LOCALE_CHANGED")) {
            if (!this.configurations.mo15048m().containsKey("system")) {
                f16911d.debug("System language is not supported");
                return;
            } else {
                f16911d.debug("Locale has been changed");
                this.bus.mo23020b(Reflection.m19809b(SystemLocaleChangedEvent.class), new SystemLocaleChangedEvent(AndroidVersion.f18740a.m21836i() && intent.hasExtra("android.intent.extra.LOCALE_LIST")));
                return;
            }
        }
        f16911d.debug("Received invalid action: '" + (intent != null ? intent.getAction() : null) + "'");
    }
}
