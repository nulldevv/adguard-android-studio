package androidx.work;

/** ListenableFuture.kt */
final class JobListenableFuture$1 extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    final androidx.work.JobListenableFuture this$0;

    public JobListenableFuture$1(androidx.work.JobListenableFuture jobListenableFuture) {
        super(1);
        this.this$0 = jobListenableFuture;
    }

    public Object invoke(Object object) {
        Throwable throwable = (Throwable) object;
        this.invoke(throwable);
        e7.E item = e7.E.a;
        return item;
    }

    public final void invoke(Throwable throwable) {
        if (throwable != null) {
            boolean flag = throwable instanceof java.util.concurrent.CancellationException;
            if (!flag) {
                androidx.work.JobListenableFuture jobListenableFuture = this.this$0;
                androidx.work.impl.utils.futures.SettableFuture settableFuture = androidx.work.JobListenableFuture.access$getUnderlying$p(jobListenableFuture);
                Throwable throwable2 = throwable.getCause();
                if (throwable2 != null) {
                    settableFuture.setException(throwable2);
                    return;
                }
                settableFuture.setException(throwable);
                return;
            }
            androidx.work.JobListenableFuture jobListenableFuture2 = this.this$0;
            androidx.work.impl.utils.futures.SettableFuture settableFuture2 = androidx.work.JobListenableFuture.access$getUnderlying$p(jobListenableFuture2);
            ((androidx.work.impl.utils.futures.AbstractFuture) settableFuture2).cancel(true);
            return;
        }
        androidx.work.JobListenableFuture jobListenableFuture3 = this.this$0;
        androidx.work.impl.utils.futures.SettableFuture settableFuture3 = androidx.work.JobListenableFuture.access$getUnderlying$p(jobListenableFuture3);
        boolean flag2 = ((androidx.work.impl.utils.futures.AbstractFuture) settableFuture3).isDone();
        if (!flag2) {
            String text = "Failed requirement.".toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text);
            throw illegalArgumentException;
        }
    }
}
