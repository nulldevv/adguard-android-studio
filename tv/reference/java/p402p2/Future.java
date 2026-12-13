package p402p2;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p016B6.InterfaceC0107a;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: p2.r, reason: use source file name */
/* JADX INFO: compiled from: Future.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u0003\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\b\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0001B!\b\u0002\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bB\u0017\b\u0016\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003¢\u0006\u0004\b\u0007\u0010\tB\t\b\u0010¢\u0006\u0004\b\u0007\u0010\nJ\r\u0010\u000b\u001a\u00028\u0000¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000e\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0000¢\u0006\u0004\b\u000e\u0010\tJ#\u0010\u0012\u001a\u00020\u00052\b\u0010\u000f\u001a\u0004\u0018\u00018\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00028\u0000H\u0002¢\u0006\u0004\b\u0014\u0010\fR\u001c\u0010\u0004\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0015R\u0014\u0010\u0018\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017R\u0016\u0010\u001b\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001aR\u0018\u0010\u001d\u001a\u0004\u0018\u00018\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001cR\u0018\u0010 \u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006!"}, m19802d2 = {"Lp2/r;", "", "T", "Lkotlin/Function0;", "task", "Lm6/E;", "tag", "<init>", "(LB6/a;Lm6/E;)V", "(LB6/a;)V", "()V", "c", "()Ljava/lang/Object;", "block", "a", "result", "", "throwable", "b", "(Ljava/lang/Object;Ljava/lang/Throwable;)V", DateTokenConverter.CONVERTER_KEY, "LB6/a;", "Lp2/v;", "Lp2/v;", "lock", "", "Z", "completed", "Ljava/lang/Object;", "value", "e", "Ljava/lang/Throwable;", "failure", "concurrency_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public final class Future<T> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final InterfaceC0107a<T> task;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final C6881v lock;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public boolean completed;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public T value;

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public Throwable failure;

    /* JADX WARN: Multi-variable type inference failed */
    public Future(InterfaceC0107a<? extends T> interfaceC0107a, Unit unit) {
        this.task = interfaceC0107a;
        this.lock = new C6881v();
    }

    /* JADX INFO: renamed from: a */
    public final void m23063a(InterfaceC0107a<? extends T> block) {
        Intrinsics.m19859f(block, "block");
        try {
            m23064b(block.invoke(), null);
        } catch (Throwable th) {
            m23064b(null, th);
        }
    }

    /* JADX INFO: renamed from: b */
    public final void m23064b(T result, Throwable throwable) {
        this.lock.m23083b();
        try {
            if (!this.completed) {
                this.value = result;
                this.failure = throwable;
                this.completed = true;
                this.lock.m23084c();
            }
            Unit unit = Unit.f18551a;
        } finally {
            this.lock.m23085d();
        }
    }

    /* JADX INFO: renamed from: c */
    public final T m23065c() {
        InterfaceC0107a<T> interfaceC0107a = this.task;
        if (interfaceC0107a != null) {
            return interfaceC0107a.invoke();
        }
        this.lock.m23083b();
        while (!this.completed) {
            try {
                this.lock.m23082a();
            } catch (Throwable th) {
                this.lock.m23085d();
                throw th;
            }
        }
        T tM23066d = m23066d();
        this.lock.m23085d();
        return tM23066d;
    }

    /* JADX INFO: renamed from: d */
    public final T m23066d() throws Throwable {
        Throwable th = this.failure;
        if (th != null) {
            throw th;
        }
        T t9 = this.value;
        Intrinsics.m19857d(t9, "null cannot be cast to non-null type T of com.adguard.mobile.multikit.common.concurrent.Future");
        return t9;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Future(InterfaceC0107a<? extends T> task) {
        this(task, Unit.f18551a);
        Intrinsics.m19859f(task, "task");
    }

    public Future() {
        this(null, Unit.f18551a);
    }
}
