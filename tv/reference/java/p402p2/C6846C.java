package p402p2;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.C */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0004¢\u0006\u0004\b\u001e\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u001f\u001a\u0004\b \u0010!R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0016\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m19802d2 = {"Lp2/C;", "Lp2/O;", "", Action.NAME_ATTRIBUTE, "", "threads", "", "keepAliveMillis", "Lkotlin/Function2;", "", "Lm6/E;", "onUncaughtError", "Lkotlin/Function0;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "<init>", "(Ljava/lang/String;IJLkotlin/jvm/functions/Function2;LB6/a;)V", "block", "a", "(LB6/a;)V", "delayMillis", "Lp2/G;", DateTokenConverter.CONVERTER_KEY, "(JLB6/a;)Lp2/G;", "j", "()V", "Ljava/lang/Runnable;", "task", "f", "(Ljava/lang/Runnable;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function2;", "c", "LB6/a;", "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "h", "()Ljava/util/concurrent/ThreadPoolExecutor;", "pool", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class C6846C implements WorkExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<Throwable, String, Unit> onUncaughtError;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC0107a<ScheduledThreadPoolExecutor> timer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ThreadPoolExecutor pool;

    /* JADX WARN: Multi-variable type inference failed */
    public C6846C(String name, int i9, long j9, Function2<? super Throwable, ? super String, Unit> onUncaughtError, InterfaceC0107a<? extends ScheduledThreadPoolExecutor> timer) {
        ThreadPoolExecutor threadPoolExecutor;
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(onUncaughtError, "onUncaughtError");
        Intrinsics.m19859f(timer, "timer");
        this.name = name;
        this.onUncaughtError = onUncaughtError;
        this.timer = timer;
        if (i9 == 1) {
            threadPoolExecutor = new ThreadPoolExecutor(0, 1, j9, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC6885z(name, false, 2, null));
        } else {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(i9, i9, j9, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC6885z(name, false, 2, null));
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
            threadPoolExecutor = threadPoolExecutor2;
        }
        this.pool = threadPoolExecutor;
    }

    /* JADX INFO: renamed from: g */
    public static final void m22948g(C6846C this$0, InterfaceC0107a block) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(block, "$block");
        this$0.m22953i(block);
    }

    @Override // p402p2.WorkExecutor
    /* JADX INFO: renamed from: a */
    public void mo22949a(final InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(block, "block");
        this.pool.execute(new Runnable() { // from class: p2.B
            @Override // java.lang.Runnable
            public final void run() {
                C6846C.m22948g(this.f19305e, block);
            }
        });
    }

    @Override // p402p2.WorkExecutor
    /* JADX INFO: renamed from: d */
    public ScheduledWork mo22950d(long delayMillis, InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(block, "block");
        return C6875p.m23060d(this.timer.invoke(), this, delayMillis, block);
    }

    /* JADX INFO: renamed from: f */
    public final void m22951f(Runnable task) {
        Intrinsics.m19859f(task, "task");
        this.pool.execute(task);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ThreadPoolExecutor getPool() {
        return this.pool;
    }

    /* JADX INFO: renamed from: i */
    public final void m22953i(InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(block, "block");
        String str = this.name;
        Function2<Throwable, String, Unit> function2 = this.onUncaughtError;
        try {
            block.invoke();
        } catch (Throwable th) {
            DefaultThreading.m23056a(th, str, function2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m22954j() {
        this.pool.shutdown();
    }
}
