package p330i0;

import p189V.IntegrationSettingsImpexParamsProvider;
import p342j2.IntegrationInfo;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: i0.c, reason: use source file name */
/* JADX INFO: compiled from: IntegrationManager.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\t\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0003\u0011\u0012\u0013J\u0017\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H&¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH&¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH&¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u0003H&¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\u0003H&¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0014"}, m19802d2 = {"Li0/c;", "LV/b;", "", "", "state", "Lm6/E;", "y0", "(Z)V", "Li0/e;", "t1", "()Li0/e;", "Lj2/d;", "D0", "()Lj2/d;", "x1", "()Z", "u1", "a", "b", "c", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface IntegrationManager extends IntegrationSettingsImpexParamsProvider {

    /* JADX INFO: renamed from: i0.c$a, reason: from toString */
    /* JADX INFO: compiled from: IntegrationManager.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\r\u001a\u00020\u00022\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0003\u0010\u0011¨\u0006\u0012"}, m19802d2 = {"Li0/c$a;", "", "", "isIntegrationEnabled", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: i0.c$b, reason: from toString */
    /* JADX INFO: compiled from: IntegrationManager.kt */
    @Metadata(m19801d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000e\u001a\u00020\u00022\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0003\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0011\u001a\u0004\b\u0004\u0010\u0012¨\u0006\u0014"}, m19802d2 = {"Li0/c$b;", "", "", "isIntegrationEnabled", "isCollectiveWorkState", "<init>", "(ZZ)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Z", "()Z", "b", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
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

    /* JADX INFO: renamed from: i0.c$c */
    /* JADX INFO: compiled from: IntegrationManager.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m19802d2 = {"Li0/c$c;", "", "<init>", "()V", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class c {

        /* JADX INFO: renamed from: a */
        public static final c f13885a = new c();
    }

    /* JADX INFO: renamed from: D0 */
    IntegrationInfo m15574D0();

    /* JADX INFO: renamed from: t1 */
    ProtectionFunctionalityState mo15575t1();

    /* JADX INFO: renamed from: u1 */
    boolean mo15576u1();

    /* JADX INFO: renamed from: x1 */
    boolean mo15577x1();

    /* JADX INFO: renamed from: y0 */
    void mo15578y0(boolean state);
}
