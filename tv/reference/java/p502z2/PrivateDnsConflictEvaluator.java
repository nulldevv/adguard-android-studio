package p502z2;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: z2.d, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflictEvaluator.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0006¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m19802d2 = {"Lz2/d;", "", "<init>", "()V", "Lz2/j;", "state", "", "dnsProtectionRunning", "routingThroughLocalVpn", "ignoreAppState", "Lz2/c;", "a", "(Lz2/j;ZZZ)Lz2/c;", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class PrivateDnsConflictEvaluator {

    /* JADX INFO: renamed from: a */
    public static final PrivateDnsConflictEvaluator f21923a = new PrivateDnsConflictEvaluator();

    /* JADX INFO: renamed from: a */
    public final PrivateDnsConflict m26320a(PrivateDnsState state, boolean dnsProtectionRunning, boolean routingThroughLocalVpn, boolean ignoreAppState) {
        Intrinsics.m19859f(state, "state");
        if (!routingThroughLocalVpn) {
            return new PrivateDnsConflict.None("Routing mode is not 'Local VPN'");
        }
        if (dnsProtectionRunning || ignoreAppState) {
            return state instanceof PrivateDnsState.a ? new PrivateDnsConflict.None("Private DNS is disabled") : new PrivateDnsConflict.Detected(state);
        }
        return new PrivateDnsConflict.None("DNS protection is not running");
    }
}
