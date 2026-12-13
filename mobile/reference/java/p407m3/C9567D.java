package p407m3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.D */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u0001BG\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\b\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J%\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u00062\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\n¢\u0006\u0004\b\u0018\u0010\u0019J\u0017\u0010\u001c\u001a\u00020\n2\u0006\u0010\u001b\u001a\u00020\u001aH\u0004¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\u00020\n2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\fH\u0004¢\u0006\u0004\b\u001e\u0010\u0013R\u001a\u0010\u0003\u001a\u00020\u00028\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b \u0010!R&\u0010\u000b\u001a\u0014\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\n0\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u001a\u0010*\u001a\u00020&8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010'\u001a\u0004\b(\u0010)¨\u0006+"}, m34209d2 = {"Lm3/D;", "Lm3/P;", "", Action.NAME_ATTRIBUTE, "", "threads", "", "keepAliveMillis", "Lkotlin/Function2;", "", "Le7/E;", "onUncaughtError", "Lkotlin/Function0;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "<init>", "(Ljava/lang/String;IJLkotlin/jvm/functions/Function2;Lt7/a;)V", "block", DateTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "delayMillis", "Lm3/H;", "a", "(JLt7/a;)Lm3/H;", "j", "()V", "Ljava/lang/Runnable;", "task", "f", "(Ljava/lang/Runnable;)V", IntegerTokenConverter.CONVERTER_KEY, "Ljava/lang/String;", "getName", "()Ljava/lang/String;", "b", "Lkotlin/jvm/functions/Function2;", "c", "Lt7/a;", "Ljava/util/concurrent/ThreadPoolExecutor;", "Ljava/util/concurrent/ThreadPoolExecutor;", "h", "()Ljava/util/concurrent/ThreadPoolExecutor;", "pool", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class C9567D implements WorkExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final String name;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Function2<Throwable, String, Unit> onUncaughtError;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final InterfaceC10177a<ScheduledThreadPoolExecutor> timer;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public final ThreadPoolExecutor pool;

    /* JADX WARN: Multi-variable type inference failed */
    public C9567D(String name, int i10, long j10, Function2<? super Throwable, ? super String, Unit> onUncaughtError, InterfaceC10177a<? extends ScheduledThreadPoolExecutor> timer) {
        ThreadPoolExecutor threadPoolExecutor;
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(onUncaughtError, "onUncaughtError");
        Intrinsics3.m34267g(timer, "timer");
        this.name = name;
        this.onUncaughtError = onUncaughtError;
        this.timer = timer;
        if (i10 == 1) {
            threadPoolExecutor = new ThreadPoolExecutor(0, 1, j10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC9564A(name, false, 2, null));
        } else {
            ThreadPoolExecutor threadPoolExecutor2 = new ThreadPoolExecutor(i10, i10, j10, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new ThreadFactoryC9564A(name, false, 2, null));
            threadPoolExecutor2.allowCoreThreadTimeOut(true);
            threadPoolExecutor = threadPoolExecutor2;
        }
        this.pool = threadPoolExecutor;
    }

    /* JADX INFO: renamed from: g */
    public static final void m34929g(C9567D this$0, InterfaceC10177a block) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(block, "$block");
        this$0.m34934i(block);
    }

    @Override // p407m3.WorkExecutor
    /* JADX INFO: renamed from: a */
    public ScheduledWork mo34930a(long delayMillis, InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        return C9597q.m35043d(this.timer.invoke(), this, delayMillis, block);
    }

    @Override // p407m3.WorkExecutor
    /* JADX INFO: renamed from: d */
    public void mo34931d(final InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        this.pool.execute(new Runnable() { // from class: m3.C
            @Override // java.lang.Runnable
            public final void run() {
                C9567D.m34929g(this.f37240e, block);
            }
        });
    }

    /* JADX INFO: renamed from: f */
    public final void m34932f(Runnable task) {
        Intrinsics3.m34267g(task, "task");
        this.pool.execute(task);
    }

    /* JADX INFO: renamed from: h, reason: from getter */
    public final ThreadPoolExecutor getPool() {
        return this.pool;
    }

    /* JADX INFO: renamed from: i */
    public final void m34934i(InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        String str = this.name;
        Function2<Throwable, String, Unit> function2 = this.onUncaughtError;
        try {
            block.invoke();
        } catch (Throwable th) {
            DefaultThreading.m35039a(th, str, function2);
        }
    }

    /* JADX INFO: renamed from: j */
    public final void m34935j() {
        this.pool.shutdown();
    }
}
