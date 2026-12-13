package p415n0;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import com.adguard.kit.integration.WorkState;
import p139N8.StringsJVM;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: n0.d, reason: use source file name */
/* JADX INFO: compiled from: ProtectionFunctionalityState.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\u00022\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u0010R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u000eR\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001e\u001a\u0004\b\u0017\u0010\u000e¨\u0006\u001f"}, m34209d2 = {"Ln0/d;", "", "", "integrationEnabled", "Lcom/adguard/kit/integration/WorkState;", "workState", "", "proxyPort", "", "proxyUsername", "proxyPassword", "<init>", "(ZLcom/adguard/kit/integration/WorkState;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "Lcom/adguard/kit/integration/WorkState;", "e", "()Lcom/adguard/kit/integration/WorkState;", "c", "I", DateTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public final /* data */ class ProtectionFunctionalityState {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final boolean integrationEnabled;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final WorkState workState;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final int proxyPort;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final String proxyUsername;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final String proxyPassword;

    public ProtectionFunctionalityState(boolean z9, WorkState workState, int i10, String proxyUsername, String proxyPassword) {
        Intrinsics3.m34267g(workState, "workState");
        Intrinsics3.m34267g(proxyUsername, "proxyUsername");
        Intrinsics3.m34267g(proxyPassword, "proxyPassword");
        this.integrationEnabled = z9;
        this.workState = workState;
        this.proxyPort = i10;
        this.proxyUsername = proxyUsername;
        this.proxyPassword = proxyPassword;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final boolean getIntegrationEnabled() {
        return this.integrationEnabled;
    }

    /* JADX INFO: renamed from: b, reason: from getter */
    public final String getProxyPassword() {
        return this.proxyPassword;
    }

    /* JADX INFO: renamed from: c, reason: from getter */
    public final int getProxyPort() {
        return this.proxyPort;
    }

    /* JADX INFO: renamed from: d, reason: from getter */
    public final String getProxyUsername() {
        return this.proxyUsername;
    }

    /* JADX INFO: renamed from: e, reason: from getter */
    public final WorkState getWorkState() {
        return this.workState;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProtectionFunctionalityState)) {
            return false;
        }
        ProtectionFunctionalityState protectionFunctionalityState = (ProtectionFunctionalityState) other;
        return this.integrationEnabled == protectionFunctionalityState.integrationEnabled && this.workState == protectionFunctionalityState.workState && this.proxyPort == protectionFunctionalityState.proxyPort && Intrinsics3.m34262b(this.proxyUsername, protectionFunctionalityState.proxyUsername) && Intrinsics3.m34262b(this.proxyPassword, protectionFunctionalityState.proxyPassword);
    }

    public int hashCode() {
        return (((((((Boolean.hashCode(this.integrationEnabled) * 31) + this.workState.hashCode()) * 31) + Integer.hashCode(this.proxyPort)) * 31) + this.proxyUsername.hashCode()) * 31) + this.proxyPassword.hashCode();
    }

    public String toString() {
        return "[integrationEnabled=" + this.integrationEnabled + " workState=" + this.workState + " proxyPort=" + this.proxyPort + " proxyUsernameSet=" + (!StringsJVM.m8997y(this.proxyUsername)) + " proxyPasswordSet=" + (!StringsJVM.m8997y(this.proxyPassword)) + "]";
    }
}
