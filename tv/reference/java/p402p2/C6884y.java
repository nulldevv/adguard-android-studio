package p402p2;

import android.os.Handler;
import android.os.Looper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.LazyJVM;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: p2.y */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\rB/\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0018*\u00020\u00172\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u001bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m19802d2 = {"Lp2/y;", "Lp2/K;", "Lkotlin/Function2;", "", "", "Lm6/E;", "onUncaughtError", "Lkotlin/Function0;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "<init>", "(Lkotlin/jvm/functions/Function2;LB6/a;)V", "block", "a", "(LB6/a;)V", "", "delayMillis", "Lp2/G;", DateTokenConverter.CONVERTER_KEY, "(JLB6/a;)Lp2/G;", "", "c", "()Z", "", "T", "b", "(LB6/a;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function2;", "LB6/a;", "Landroid/os/Handler;", "Lm6/g;", IntegerTokenConverter.CONVERTER_KEY, "()Landroid/os/Handler;", "handler", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6884y implements SerialWorkExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<Throwable, String, Unit> onUncaughtError;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC0107a<ScheduledThreadPoolExecutor> timer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5 handler;

    /* JADX INFO: renamed from: p2.y$b */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Landroid/os/Handler;", "a", "()Landroid/os/Handler;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Handler> {

        /* JADX INFO: renamed from: e */
        public static final b f19424e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C6884y(Function2<? super Throwable, ? super String, Unit> onUncaughtError, InterfaceC0107a<? extends ScheduledThreadPoolExecutor> timer) {
        Intrinsics.m19859f(onUncaughtError, "onUncaughtError");
        Intrinsics.m19859f(timer, "timer");
        this.onUncaughtError = onUncaughtError;
        this.timer = timer;
        this.handler = LazyJVM.m21605a(b.f19424e);
    }

    /* JADX INFO: renamed from: g */
    public static final void m23088g(C6884y this$0, InterfaceC0107a block) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(block, "$block");
        Function2<Throwable, String, Unit> function2 = this$0.onUncaughtError;
        try {
            block.invoke();
        } catch (Throwable th) {
            DefaultThreading.m23056a(th, "main", function2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m23089h(Future future, InterfaceC0107a block) {
        Intrinsics.m19859f(future, "$future");
        Intrinsics.m19859f(block, "$block");
        future.m23063a(block);
    }

    @Override // p402p2.WorkExecutor
    /* JADX INFO: renamed from: a */
    public void mo22949a(final InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(block, "block");
        m23090i().post(new Runnable() { // from class: p2.x
            @Override // java.lang.Runnable
            public final void run() {
                C6884y.m23088g(this.f19418e, block);
            }
        });
    }

    @Override // p402p2.SerialWorkExecutor
    /* JADX INFO: renamed from: b */
    public <T> T mo22968b(final InterfaceC0107a<? extends T> block) {
        Intrinsics.m19859f(block, "block");
        if (mo22969c()) {
            return block.invoke();
        }
        final Future future = new Future();
        m23090i().post(new Runnable() { // from class: p2.w
            @Override // java.lang.Runnable
            public final void run() {
                C6884y.m23089h(future, block);
            }
        });
        return (T) future.m23065c();
    }

    @Override // p402p2.SerialWorkExecutor
    /* JADX INFO: renamed from: c */
    public boolean mo22969c() {
        return Intrinsics.m19854a(Looper.myLooper(), Looper.getMainLooper());
    }

    @Override // p402p2.WorkExecutor
    /* JADX INFO: renamed from: d */
    public ScheduledWork mo22950d(long delayMillis, InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(block, "block");
        return C6875p.m23060d(this.timer.invoke(), this, delayMillis, block);
    }

    /* JADX INFO: renamed from: i */
    public final Handler m23090i() {
        return (Handler) this.handler.getValue();
    }
}
