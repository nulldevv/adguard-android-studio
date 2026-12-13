package p517w3;

import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w3.d, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictEvaluator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m34209d2 = {"Lw3/d;", "", "<init>", "()V", "Lw3/j;", "state", "", "dnsProtectionRunning", "routingThroughLocalVpn", "ignoreAppState", "Lw3/c;", "a", "(Lw3/j;ZZZ)Lw3/c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class PrivateDnsConflictEvaluator {

    /* JADX INFO: renamed from: a */
    public static final PrivateDnsConflictEvaluator f41477a = new PrivateDnsConflictEvaluator();

    /* JADX INFO: renamed from: a */
    public final PrivateDnsConflict m39501a(PrivateDnsState state, boolean dnsProtectionRunning, boolean routingThroughLocalVpn, boolean ignoreAppState) {
        Intrinsics3.m34267g(state, "state");
        if (!routingThroughLocalVpn) {
            return new PrivateDnsConflict.None("Routing mode is not 'Local VPN'");
        }
        if (dnsProtectionRunning || ignoreAppState) {
            return state instanceof PrivateDnsState.a ? new PrivateDnsConflict.None("Private DNS is disabled") : new PrivateDnsConflict.Detected(state);
        }
        return new PrivateDnsConflict.None("DNS protection is not running");
    }
}
