package W8;

/** Tasks.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u00002\u00060\u0001j\u0002`\u0002B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0007\u0010\bB\t\b\u0016\u00a2\u0006\u0004\b\u0007\u0010\tR\u0016\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0006\n\u0004\b\f\u0010\r\u00a8\u0006\u000e"},
    d2 = {"LW8/h;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "submissionTime", "LW8/i;", "taskContext", "<init>", "(JLW8/i;)V", "()V", "e", "J", "i", "LW8/i;", "kotlinx-coroutines-core"},
    k = 1,
    mv = {1, 8, 0}
)
public abstract class h implements Runnable {
    public long e;
    public i i;

    public h() {
        this(0L, l.g);
    }

    public h(long submissionTime, i taskContext) {
        this.e = submissionTime;
        this.i = taskContext;
    }
}
