package p407m3;

import ch.qos.logback.core.joran.action.Action;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p323e7.Unit;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function2;
import p568kotlin.jvm.internal.DefaultConstructorMarker;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m3.K */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0000\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u001bB?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0017*\u00020\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001c"}, m34209d2 = {"Lm3/K;", "Lm3/D;", "Lm3/L;", "", Action.NAME_ATTRIBUTE, "", "keepAliveMillis", "Lkotlin/Function2;", "", "Le7/E;", "onUncaughtError", "Lkotlin/Function0;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "<init>", "(Ljava/lang/String;JLkotlin/jvm/functions/Function2;Lt7/a;)V", "block", DateTokenConverter.CONVERTER_KEY, "(Lt7/a;)V", "", "c", "()Z", "", "T", "b", "(Lt7/a;)Ljava/lang/Object;", "e", "a", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class C9574K extends C9567D implements SerialWorkExecutor {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final ThreadLocal<C9574K> f37255f = new ThreadLocal<>();

    /* JADX INFO: renamed from: m3.K$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m34208d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"Lm3/K$a;", "", "<init>", "()V", "Ljava/lang/ThreadLocal;", "Lm3/K;", "current", "Ljava/lang/ThreadLocal;", "a", "()Ljava/lang/ThreadLocal;", "concurrency_release"}, m34210k = 1, m34211mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ThreadLocal<C9574K> m34951a() {
            return C9574K.f37255f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C9574K(String name, long j10, Function2<? super Throwable, ? super String, Unit> onUncaughtError, InterfaceC10177a<? extends ScheduledThreadPoolExecutor> timer) {
        super(name, 1, j10, onUncaughtError, timer);
        Intrinsics3.m34267g(name, "name");
        Intrinsics3.m34267g(onUncaughtError, "onUncaughtError");
        Intrinsics3.m34267g(timer, "timer");
    }

    /* JADX INFO: renamed from: n */
    public static final void m34947n(C9574K this$0, InterfaceC10177a block) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(block, "$block");
        Companion companion = INSTANCE;
        C9574K c9574k = companion.m34951a().get();
        companion.m34951a().set(this$0);
        try {
            this$0.m34934i(block);
        } finally {
            INSTANCE.m34951a().set(c9574k);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m34948o(C9574K this$0, Future future, InterfaceC10177a block) {
        Intrinsics3.m34267g(this$0, "this$0");
        Intrinsics3.m34267g(future, "$future");
        Intrinsics3.m34267g(block, "$block");
        Companion companion = INSTANCE;
        C9574K c9574k = companion.m34951a().get();
        companion.m34951a().set(this$0);
        try {
            future.m35046a(block);
        } finally {
            INSTANCE.m34951a().set(c9574k);
        }
    }

    @Override // p407m3.SerialWorkExecutor
    /* JADX INFO: renamed from: b */
    public <T> T mo34949b(final InterfaceC10177a<? extends T> block) {
        Intrinsics3.m34267g(block, "block");
        if (mo34950c()) {
            return block.invoke();
        }
        final Future future = new Future();
        m34932f(new Runnable() { // from class: m3.I
            @Override // java.lang.Runnable
            public final void run() {
                C9574K.m34948o(this.f37249e, future, block);
            }
        });
        return (T) future.m35048c();
    }

    @Override // p407m3.SerialWorkExecutor
    /* JADX INFO: renamed from: c */
    public boolean mo34950c() {
        return f37255f.get() == this;
    }

    @Override // p407m3.C9567D, p407m3.WorkExecutor
    /* JADX INFO: renamed from: d */
    public void mo34931d(final InterfaceC10177a<Unit> block) {
        Intrinsics3.m34267g(block, "block");
        m34932f(new Runnable() { // from class: m3.J
            @Override // java.lang.Runnable
            public final void run() {
                C9574K.m34947n(this.f37252e, block);
            }
        });
    }
}
