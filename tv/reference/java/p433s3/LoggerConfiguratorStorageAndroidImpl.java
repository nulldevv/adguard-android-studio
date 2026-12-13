package p433s3;

import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: s3.b, reason: use source file name */
/* JADX INFO: compiled from: LoggerConfiguratorStorageAndroidImpl.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m19802d2 = {"Ls3/b;", "Ls3/c;", "Ls3/d;", "pfsAdapter", "<init>", "(Ls3/d;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class LoggerConfiguratorStorageAndroidImpl extends LoggerConfiguratorStorageCommonImpl {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LoggerConfiguratorStorageAndroidImpl(ProcessFileSystemAdapter pfsAdapter) {
        super(pfsAdapter);
        Intrinsics.m19859f(pfsAdapter, "pfsAdapter");
    }
}
