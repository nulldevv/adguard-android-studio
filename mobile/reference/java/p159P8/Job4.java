package p159P8;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.r, reason: use source file name */
/* JADX INFO: compiled from: Job.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006R\u001c\u0010\f\u001a\u0004\u0018\u00010\u00078&X§\u0004¢\u0006\f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\b\u0010\t¨\u0006\r"}, m34209d2 = {"LP8/r;", "LP8/U;", "", "cause", "", DateTokenConverter.CONVERTER_KEY, "(Ljava/lang/Throwable;)Z", "LP8/n0;", "getParent", "()LP8/n0;", "getParent$annotations", "()V", "parent", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface Job4 extends Job2 {
    /* JADX INFO: renamed from: d */
    boolean mo10014d(Throwable cause);

    Job3 getParent();
}
