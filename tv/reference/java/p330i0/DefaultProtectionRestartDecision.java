package p330i0;

import com.adguard.kit.integration.WorkState;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: i0.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultProtectionRestartDecision.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Li0/a;", "Li0/f;", "<init>", "()V", "Li0/e;", "currentState", "newState", "", "a", "(Li0/e;Li0/e;)Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class DefaultProtectionRestartDecision implements ProtectionRestartDecision {
    @Override // p330i0.ProtectionRestartDecision
    /* JADX INFO: renamed from: a */
    public boolean mo15571a(ProtectionFunctionalityState currentState, ProtectionFunctionalityState newState) {
        Intrinsics.m19859f(newState, "newState");
        if (currentState == null || currentState.getIntegrationEnabled() != newState.getIntegrationEnabled() || currentState.getWorkState() != newState.getWorkState()) {
            return true;
        }
        if (currentState.getIntegrationEnabled() && currentState.getWorkState() == WorkState.CollectiveWork) {
            return (currentState.getProxyPort() == newState.getProxyPort() && Intrinsics.m19854a(currentState.getProxyUsername(), newState.getProxyUsername()) && Intrinsics.m19854a(currentState.getProxyPassword(), newState.getProxyPassword())) ? false : true;
        }
        return false;
    }
}
