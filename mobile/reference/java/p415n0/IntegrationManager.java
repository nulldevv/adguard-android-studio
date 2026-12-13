package p415n0;

import p250Z.IntegrationSettingsImpexParamsApplier;
import p250Z.IntegrationSettingsImpexParamsProvider;
import p319e3.IntegrationInfo;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: n0.b, reason: use source file name */
/* JADX INFO: compiled from: IntegrationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0010\u0011\u0012J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H&¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0013"}, m34209d2 = {"Ln0/b;", "LZ/c;", "LZ/b;", "", "state", "Le7/E;", "p4", "(Z)V", "Ln0/d;", "u8", "()Ln0/d;", "Le3/d;", "d5", "()Le3/d;", "A8", "()Z", "a", "b", "c", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface IntegrationManager extends IntegrationSettingsImpexParamsProvider, IntegrationSettingsImpexParamsApplier {

    /* JADX INFO: renamed from: n0.b$a, reason: from toString */
    /* JADX INFO: compiled from: IntegrationManager.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m34209d2 = {"Ln0/b$a;", "", "", "isIntegrationEnabled", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class IntegrationEnabledStateSynchronizedEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isIntegrationEnabled;

        public IntegrationEnabledStateSynchronizedEvent(boolean z9) {
            this.isIntegrationEnabled = z9;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof IntegrationEnabledStateSynchronizedEvent) && this.isIntegrationEnabled == ((IntegrationEnabledStateSynchronizedEvent) other).isIntegrationEnabled;
        }

        public int hashCode() {
            return Boolean.hashCode(this.isIntegrationEnabled);
        }

        public String toString() {
            return "IntegrationEnabledStateSynchronizedEvent(isIntegrationEnabled=" + this.isIntegrationEnabled + ")";
        }
    }

    /* JADX INFO: renamed from: n0.b$b, reason: from toString */
    /* JADX INFO: compiled from: IntegrationManager.kt */
    @Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0004\u0010\u0012¨\u0006\u0014"}, m34209d2 = {"Ln0/b$b;", "", "", "isIntegrationEnabled", "isCollectiveWorkState", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class IntegrationWorkStateSynchronizedEvent {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final boolean isIntegrationEnabled;

        /* JADX INFO: renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean isCollectiveWorkState;

        public IntegrationWorkStateSynchronizedEvent(boolean z9, boolean z10) {
            this.isIntegrationEnabled = z9;
            this.isCollectiveWorkState = z10;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IntegrationWorkStateSynchronizedEvent)) {
                return false;
            }
            IntegrationWorkStateSynchronizedEvent integrationWorkStateSynchronizedEvent = (IntegrationWorkStateSynchronizedEvent) other;
            return this.isIntegrationEnabled == integrationWorkStateSynchronizedEvent.isIntegrationEnabled && this.isCollectiveWorkState == integrationWorkStateSynchronizedEvent.isCollectiveWorkState;
        }

        public int hashCode() {
            return (Boolean.hashCode(this.isIntegrationEnabled) * 31) + Boolean.hashCode(this.isCollectiveWorkState);
        }

        public String toString() {
            return "IntegrationWorkStateSynchronizedEvent(isIntegrationEnabled=" + this.isIntegrationEnabled + ", isCollectiveWorkState=" + this.isCollectiveWorkState + ")";
        }
    }

    /* JADX INFO: renamed from: n0.b$c */
    /* JADX INFO: compiled from: IntegrationManager.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m34209d2 = {"Ln0/b$c;", "", "<init>", "()V", "base_mobileRelease"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f37513a = new c();
    }

    /* JADX INFO: renamed from: A8 */
    boolean mo35322A8();

    /* JADX INFO: renamed from: d5 */
    IntegrationInfo m35323d5();

    /* JADX INFO: renamed from: p4 */
    void mo35324p4(boolean state);

    /* JADX INFO: renamed from: u8 */
    ProtectionFunctionalityState mo35325u8();
}
