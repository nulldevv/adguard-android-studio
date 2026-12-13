package p229W8;

import p159P8.DebugStrings;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: W8.k, reason: use source file name */
/* JADX INFO: compiled from: Tasks.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B#\u0012\n\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000f\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0018\u0010\u0004\u001a\u00060\u0002j\u0002`\u00038\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m34209d2 = {"LW8/k;", "LW8/h;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "block", "", "submissionTime", "LW8/i;", "taskContext", "<init>", "(Ljava/lang/Runnable;JLW8/i;)V", "Le7/E;", "run", "()V", "", "toString", "()Ljava/lang/String;", "j", "Ljava/lang/Runnable;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Tasks7 extends Tasks4 {

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Runnable block;

    public Tasks7(Runnable runnable, long j10, Tasks5 tasks5) {
        super(j10, tasks5);
        this.block = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.block.run();
        } finally {
            this.taskContext.mo13366a();
        }
    }

    public String toString() {
        return "Task[" + DebugStrings.m9852a(this.block) + '@' + DebugStrings.m9853b(this.block) + ", " + this.submissionTime + ", " + this.taskContext + ']';
    }
}
