package p215X7;

import ch.qos.logback.core.joran.action.ActionConst;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p267c8.Symbol;
import p267c8.ThreadLocal;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: X7.I0 */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0011"}, m19802d2 = {"LX7/I0;", "", "<init>", "()V", "LX7/X;", "a", "()LX7/X;", "Lm6/E;", "c", "eventLoop", DateTokenConverter.CONVERTER_KEY, "(LX7/X;)V", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/CommonThreadLocal;", "b", "Ljava/lang/ThreadLocal;", ActionConst.REF_ATTRIBUTE, "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class C1788I0 {

    /* JADX INFO: renamed from: a */
    public static final C1788I0 f6416a = new C1788I0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ThreadLocal<AbstractC1808X> ref = ThreadLocal.m10340a(new Symbol("ThreadLocalEventLoop"));

    /* JADX INFO: renamed from: a */
    public final AbstractC1808X m7837a() {
        return ref.get();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1808X m7838b() {
        ThreadLocal<AbstractC1808X> threadLocal = ref;
        AbstractC1808X abstractC1808X = threadLocal.get();
        if (abstractC1808X != null) {
            return abstractC1808X;
        }
        AbstractC1808X abstractC1808XM7921a = EventLoop2.m7921a();
        threadLocal.set(abstractC1808XM7921a);
        return abstractC1808XM7921a;
    }

    /* JADX INFO: renamed from: c */
    public final void m7839c() {
        ref.set(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m7840d(AbstractC1808X eventLoop) {
        ref.set(eventLoop);
    }
}
