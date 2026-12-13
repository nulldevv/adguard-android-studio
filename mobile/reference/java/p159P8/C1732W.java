package p159P8;

import ch.qos.logback.core.CoreConstants;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.W */
/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0010\u001a\u0004\u0018\u00010\r8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, m34209d2 = {"LP8/W;", "LP8/i0;", "", "isActive", "<init>", "(Z)V", "", "toString", "()Ljava/lang/String;", "e", "Z", "f", "()Z", "LP8/y0;", "b", "()LP8/y0;", "list", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class C1732W implements InterfaceC1753i0 {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public final boolean isActive;

    public C1732W(boolean z9) {
        this.isActive = z9;
    }

    @Override // p159P8.InterfaceC1753i0
    /* JADX INFO: renamed from: b */
    public C1785y0 getList() {
        return null;
    }

    @Override // p159P8.InterfaceC1753i0
    /* JADX INFO: renamed from: f, reason: from getter */
    public boolean getIsActive() {
        return this.isActive;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Empty{");
        sb.append(getIsActive() ? "Active" : "New");
        sb.append(CoreConstants.CURLY_RIGHT);
        return sb.toString();
    }
}
