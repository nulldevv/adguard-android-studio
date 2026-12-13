package p407m3;

import android.os.Handler;
import android.os.Looper;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p323e7.Lazy5;
import p323e7.LazyJVM;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: m3.z */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000 \r2\u00020\u0001:\u0001\u0012B/\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0002\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\r\u001a\u00020\u00052\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J'\u0010\u0019\u001a\u00028\u0000\"\b\b\u0000\u0010\u0018*\u00020\u00172\f\u0010\f\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0016¢\u0006\u0004\b\u0019\u0010\u001aR&\u0010\u0006\u001a\u0014\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u001bR\u001a\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u001cR\u001b\u0010!\u001a\u00020\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u001e\u001a\u0004\b\u001f\u0010 ¨\u0006\""}, m34209d2 = {"Lm3/z;", "Lm3/L;", "Lkotlin/Function2;", "", "", "Le7/E;", "onUncaughtError", "Lkotlin/Function0;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "<init>", "(Lkotlin/jvm/functions/Function2;Lt7/a;)V", "block", DateTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "", "delayMillis", "Lm3/H;", "a", "(JLt7/a;)Lm3/H;", "", "c", "()Z", "", "T", "b", "(Lt7/a;)Ljava/lang/Object;", "Lkotlin/jvm/functions/Function2;", "Lt7/a;", "Landroid/os/Handler;", "Le7/g;", IntegerTokenConverter.CONVERTER_KEY, "()Landroid/os/Handler;", "handler", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9606z implements SerialWorkExecutor {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final Function2<Throwable, String, Unit> onUncaughtError;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final InterfaceC10177a<ScheduledThreadPoolExecutor> timer;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final Lazy5 handler;

    /* JADX INFO: renamed from: m3.z$b */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Landroid/os/Handler;", "a", "()Landroid/os/Handler;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Handler> {

        /* JADX INFO: renamed from: e */
        public static final b f37359e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Handler invoke() {
            return new Handler(Looper.getMainLooper());
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C9606z(Function2<? super Throwable, ? super String, Unit> onUncaughtError, InterfaceC10177a<? extends ScheduledThreadPoolExecutor> timer) {
        Intrinsics3.m34267g(onUncaughtError, "onUncaughtError");
        Intrinsics3.m34267g(timer, "timer");
        this.onUncaughtError = onUncaughtError;
        this.timer = timer;
        this.handler = LazyJVM.m27662b(b.f37359e);
    }

    /* JADX INFO: renamed from: g */
    public static final void m35071g(C9606z this$0, InterfaceC10177a block) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(block, "$block");
        Function2<Throwable, String, Unit> function2 = this$0.onUncaughtError;
        try {
            block.invoke();
        } catch (Throwable th) {
            DefaultThreading.m35039a(th, "main", function2);
        }
    }

    /* JADX INFO: renamed from: h */
    public static final void m35072h(Future future, InterfaceC10177a block) {
        Intrinsics3.m34267g(future, "$future");
        Intrinsics3.m34267g(block, "$block");
        future.m35046a(block);
    }

    @Override // p407m3.WorkExecutor
    /* JADX INFO: renamed from: a */
    public ScheduledWork mo34930a(long delayMillis, InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        return C9597q.m35043d(this.timer.invoke(), this, delayMillis, block);
    }

    @Override // p407m3.SerialWorkExecutor
    /* JADX INFO: renamed from: b */
    public <T> T mo34949b(final InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(block, "block");
        if (mo34950c()) {
            return block.invoke();
        }
        final Future future = new Future();
        m35073i().post(new Runnable() { // from class: m3.x
            @Override // java.lang.Runnable
            public final void run() {
                C9606z.m35072h(future, block);
            }
        });
        return (T) future.m35048c();
    }

    @Override // p407m3.SerialWorkExecutor
    /* JADX INFO: renamed from: c */
    public boolean mo34950c() {
        return Intrinsics3.m34262b(Looper.myLooper(), Looper.getMainLooper());
    }

    @Override // p407m3.WorkExecutor
    /* JADX INFO: renamed from: d */
    public void mo34931d(final InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        m35073i().post(new Runnable() { // from class: m3.y
            @Override // java.lang.Runnable
            public final void run() {
                C9606z.m35071g(this.f37353e, block);
            }
        });
    }

    /* JADX INFO: renamed from: i */
    public final Handler m35073i() {
        return (Handler) this.handler.getValue();
    }
}
