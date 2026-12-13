package p179R8;

import ch.qos.logback.core.CoreConstants;
import p159P8.Waiter2;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: R8.v, reason: use source file name and from toString */
/* JADX INFO: compiled from: BufferedChannel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LR8/v;", "", "LP8/M0;", "waiter", "<init>", "(LP8/M0;)V", "", "toString", "()Ljava/lang/String;", "a", "LP8/M0;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class WaiterEB {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Waiter2 waiter;

    public WaiterEB(Waiter2 waiter2) {
        this.waiter = waiter2;
    }

    public String toString() {
        return "WaiterEB(" + this.waiter + CoreConstants.RIGHT_PARENTHESIS_CHAR;
    }
}
