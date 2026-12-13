package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.z0, reason: use source file name */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0006\u0010\u0004J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0012\u001a\u0004\u0018\u00010\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0013"}, m34209d2 = {"LP8/z0;", "LP8/U;", "LP8/r;", "<init>", "()V", "Le7/E;", "dispose", "", "cause", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)Z", "", "toString", "()Ljava/lang/String;", "LP8/n0;", "getParent", "()LP8/n0;", "parent", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Job7 implements Job2, Job4 {

    /* JADX INFO: renamed from: e */
    public static final Job7 f8559e = new Job7();

    @Override // p159P8.Job4
    /* JADX INFO: renamed from: d */
    public boolean mo10014d(Throwable cause) {
        return false;
    }

    @Override // p159P8.Job4
    public Job3 getParent() {
        return null;
    }

    public String toString() {
        return "NonDisposableHandle";
    }

    @Override // p159P8.Job2
    public void dispose() {
    }
}
