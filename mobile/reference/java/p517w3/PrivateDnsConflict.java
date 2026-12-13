package p517w3;

import p323e7.NoWhenBranchMatchedException;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: w3.c, reason: use source file name */
/* JADX INFO: compiled from: PrivateDnsConflict.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bv\u0018\u00002\u00020\u0001:\u0002\n\u000bJ\u0017\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0002\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0004\u0010\u0005R\u0014\u0010\t\u001a\u00020\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\b\u0082\u0001\u0002\f\r¨\u0006\u000e"}, m34209d2 = {"Lw3/c;", "", "other", "", "a", "(Lw3/c;)Z", "", "getMessage", "()Ljava/lang/String;", "message", "b", "c", "Lw3/c$b;", "Lw3/c$c;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface PrivateDnsConflict {

    /* JADX INFO: renamed from: w3.c$a */
    /* JADX INFO: compiled from: PrivateDnsConflict.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 9, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static boolean m39499a(PrivateDnsConflict privateDnsConflict, PrivateDnsConflict other) {
            Intrinsics3.m34267g(other, "other");
            if ((privateDnsConflict instanceof None) && (other instanceof None)) {
                return true;
            }
            return Intrinsics3.m34262b(privateDnsConflict, other);
        }
    }

    /* JADX INFO: renamed from: w3.c$b, reason: from toString */
    /* JADX INFO: compiled from: PrivateDnsConflict.kt */
    @Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0016\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\b¨\u0006\u0017"}, m34209d2 = {"Lw3/c$b;", "Lw3/c;", "Lw3/j;", "state", "<init>", "(Lw3/j;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Lw3/j;", "b", "()Lw3/j;", "getMessage", "message", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class Detected implements PrivateDnsConflict {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final PrivateDnsState state;

        public Detected(PrivateDnsState state) {
            Intrinsics3.m34267g(state, "state");
            this.state = state;
        }

        @Override // p517w3.PrivateDnsConflict
        /* JADX INFO: renamed from: a */
        public boolean mo39498a(PrivateDnsConflict privateDnsConflict) {
            return a.m39499a(this, privateDnsConflict);
        }

        /* JADX INFO: renamed from: b, reason: from getter */
        public final PrivateDnsState getState() {
            return this.state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Detected) && Intrinsics3.m34262b(this.state, ((Detected) other).state);
        }

        @Override // p517w3.PrivateDnsConflict
        public String getMessage() {
            PrivateDnsState privateDnsState = this.state;
            if (!(privateDnsState instanceof PrivateDnsState.Strict)) {
                if (privateDnsState instanceof PrivateDnsState.b) {
                    return "Private DNS is in 'Automatic' mode";
                }
                if (privateDnsState instanceof PrivateDnsState.a) {
                    return "Private DNS is disabled";
                }
                throw new NoWhenBranchMatchedException();
            }
            return "Private DNS is in 'Custom' mode, selected DNS server is '" + ((PrivateDnsState.Strict) privateDnsState).getServerName() + "'";
        }

        public int hashCode() {
            return this.state.hashCode();
        }

        public String toString() {
            return "Detected(state=" + this.state + ")";
        }
    }

    /* JADX INFO: renamed from: w3.c$c, reason: from toString */
    /* JADX INFO: compiled from: PrivateDnsConflict.kt */
    @Metadata(m34208d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u000bHÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0007R\u0014\u0010\u0014\u001a\u00020\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0007¨\u0006\u0015"}, m34209d2 = {"Lw3/c$c;", "Lw3/c;", "", "reason", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "getReason", "getMessage", "message", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final /* data */ class None implements PrivateDnsConflict {

        /* JADX INFO: renamed from: a, reason: from kotlin metadata and from toString */
        public final String reason;

        public None(String reason) {
            Intrinsics3.m34267g(reason, "reason");
            this.reason = reason;
        }

        @Override // p517w3.PrivateDnsConflict
        /* JADX INFO: renamed from: a */
        public boolean mo39498a(PrivateDnsConflict privateDnsConflict) {
            return a.m39499a(this, privateDnsConflict);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof None) && Intrinsics3.m34262b(this.reason, ((None) other).reason);
        }

        @Override // p517w3.PrivateDnsConflict
        public String getMessage() {
            return "No conflict: " + this.reason;
        }

        public int hashCode() {
            return this.reason.hashCode();
        }

        public String toString() {
            return "None(reason=" + this.reason + ")";
        }
    }

    /* JADX INFO: renamed from: a */
    boolean mo39498a(PrivateDnsConflict other);

    String getMessage();
}
