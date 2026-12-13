package p229W8;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: W8.h, reason: use source file name */
/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\t\b\u0016¢\u0006\u0004\b\u0007\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m34209d2 = {"LW8/h;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "submissionTime", "LW8/i;", "taskContext", "<init>", "(JLW8/i;)V", "()V", "e", "J", IntegerTokenConverter.CONVERTER_KEY, "LW8/i;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public abstract class Tasks4 implements Runnable {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public long submissionTime;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Tasks5 taskContext;

    public Tasks4(long j10, Tasks5 tasks5) {
        this.submissionTime = j10;
        this.taskContext = tasks5;
    }

    public Tasks4() {
        this(0L, Tasks8.f12014g);
    }
}
