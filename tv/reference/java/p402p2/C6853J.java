package p402p2;

import ch.qos.logback.core.joran.action.Action;
import java.util.concurrent.ScheduledThreadPoolExecutor;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.DefaultConstructorMarker;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.J */
/* JADX INFO: compiled from: DefaultThreading.android.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0000\u0018\u0000 \u001a2\u00020\u00012\u00020\u0002:\u0001\u0011B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0018\u0010\n\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\t0\u0007\u0012\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0011\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\u000bH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J'\u0010\u0018\u001a\u00028\u0000\"\b\b\u0000\u0010\u0017*\u00020\u00162\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bH\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001b"}, m19802d2 = {"Lp2/J;", "Lp2/C;", "Lp2/K;", "", Action.NAME_ATTRIBUTE, "", "keepAliveMillis", "Lkotlin/Function2;", "", "Lm6/E;", "onUncaughtError", "Lkotlin/Function0;", "Ljava/util/concurrent/ScheduledThreadPoolExecutor;", "timer", "<init>", "(Ljava/lang/String;JLkotlin/jvm/functions/Function2;LB6/a;)V", "block", "a", "(LB6/a;)V", "", "c", "()Z", "", "T", "b", "(LB6/a;)Ljava/lang/Object;", "e", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class C6853J extends C6846C implements SerialWorkExecutor {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: f */
    public static final ThreadLocal<C6853J> f19320f = new ThreadLocal<>();

    /* JADX INFO: renamed from: p2.J$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: DefaultThreading.android.kt */
    @Metadata(m19801d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0082\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001f\u0010\u0006\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"Lp2/J$a;", "", "<init>", "()V", "Ljava/lang/ThreadLocal;", "Lp2/J;", "current", "Ljava/lang/ThreadLocal;", "a", "()Ljava/lang/ThreadLocal;", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
    public static final class Companion {
        public Companion() {
        }

        /* JADX INFO: renamed from: a */
        public final ThreadLocal<C6853J> m22970a() {
            return C6853J.f19320f;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C6853J(String name, long j9, Function2<? super Throwable, ? super String, Unit> onUncaughtError, InterfaceC0107a<? extends ScheduledThreadPoolExecutor> timer) {
        super(name, 1, j9, onUncaughtError, timer);
        Intrinsics.m19859f(name, "name");
        Intrinsics.m19859f(onUncaughtError, "onUncaughtError");
        Intrinsics.m19859f(timer, "timer");
    }

    /* JADX INFO: renamed from: n */
    public static final void m22966n(C6853J this$0, InterfaceC0107a block) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(block, "$block");
        Companion companion = INSTANCE;
        C6853J c6853j = companion.m22970a().get();
        companion.m22970a().set(this$0);
        try {
            this$0.m22953i(block);
        } finally {
            INSTANCE.m22970a().set(c6853j);
        }
    }

    /* JADX INFO: renamed from: o */
    public static final void m22967o(C6853J this$0, Future future, InterfaceC0107a block) {
        Intrinsics.m19859f(this$0, "this$0");
        Intrinsics.m19859f(future, "$future");
        Intrinsics.m19859f(block, "$block");
        Companion companion = INSTANCE;
        C6853J c6853j = companion.m22970a().get();
        companion.m22970a().set(this$0);
        try {
            future.m23063a(block);
        } finally {
            INSTANCE.m22970a().set(c6853j);
        }
    }

    @Override // p402p2.C6846C, p402p2.WorkExecutor
    /* JADX INFO: renamed from: a */
    public void mo22949a(final InterfaceC0107a<Unit> block) {
        Intrinsics.m19859f(block, "block");
        m22951f(new Runnable() { // from class: p2.I
            @Override // java.lang.Runnable
            public final void run() {
                C6853J.m22966n(this.f19317e, block);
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
        m22951f(new Runnable() { // from class: p2.H
            @Override // java.lang.Runnable
            public final void run() {
                C6853J.m22967o(this.f19314e, future, block);
            }
        });
        return (T) future.m23065c();
    }

    @Override // p402p2.SerialWorkExecutor
    /* JADX INFO: renamed from: c */
    public boolean mo22969c() {
        return f19320f.get() == this;
    }
}
