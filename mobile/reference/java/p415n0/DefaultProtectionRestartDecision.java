package p415n0;

import com.adguard.kit.integration.WorkState;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n0.a, reason: use source file name */
/* JADX INFO: compiled from: DefaultProtectionRestartDecision.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u00020\u00072\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Ln0/a;", "Ln0/e;", "<init>", "()V", "Ln0/d;", "currentState", "newState", "", "a", "(Ln0/d;Ln0/d;)Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class DefaultProtectionRestartDecision implements ProtectionRestartDecision {
    @Override // p415n0.ProtectionRestartDecision
    /* JADX INFO: renamed from: a */
    public boolean mo35321a(ProtectionFunctionalityState currentState, ProtectionFunctionalityState newState) {
        Intrinsics3.m34267g(newState, "newState");
        if (currentState == null || currentState.getIntegrationEnabled() != newState.getIntegrationEnabled() || currentState.getWorkState() != newState.getWorkState()) {
            return true;
        }
        if (currentState.getIntegrationEnabled() && currentState.getWorkState() == WorkState.CollectiveWork) {
            return (currentState.getProxyPort() == newState.getProxyPort() && Intrinsics3.m34262b(currentState.getProxyUsername(), newState.getProxyUsername()) && Intrinsics3.m34262b(currentState.getProxyPassword(), newState.getProxyPassword())) ? false : true;
        }
        return false;
    }
}
