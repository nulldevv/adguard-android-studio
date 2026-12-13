package p036E;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E.m, reason: use source file name */
/* JADX INFO: compiled from: FilteringLogUpdatedEvent.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"LE/m;", "", "", "packageName", "<init>", "(Ljava/lang/String;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "base_tvRelease"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class FilteringLogUpdatedEvent {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String packageName;

    public FilteringLogUpdatedEvent(String packageName) {
        Intrinsics.m19859f(packageName, "packageName");
        this.packageName = packageName;
    }

    /* JADX INFO: renamed from: a, reason: from getter */
    public final String getPackageName() {
        return this.packageName;
    }
}
