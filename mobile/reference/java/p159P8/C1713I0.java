package p159P8;

import ch.qos.logback.core.joran.action.ActionConst;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p209U8.Symbol;
import p209U8.ThreadLocal;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: P8.I0 */
/* JADX INFO: compiled from: EventLoop.common.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0011\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0000¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\b\u0010\u0003J\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\n\u0010\u000bR(\u0010\u0010\u001a\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00040\fj\n\u0012\u0006\u0012\u0004\u0018\u00010\u0004`\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u0014\u0010\t\u001a\u00020\u00048@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u000e\u0010\u0006¨\u0006\u0011"}, m34209d2 = {"LP8/I0;", "", "<init>", "()V", "LP8/X;", "a", "()LP8/X;", "Le7/E;", "c", "eventLoop", DateTokenConverter.CONVERTER_KEY, "(LP8/X;)V", "Ljava/lang/ThreadLocal;", "Lkotlinx/coroutines/internal/CommonThreadLocal;", "b", "Ljava/lang/ThreadLocal;", ActionConst.REF_ATTRIBUTE, "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class C1713I0 {

    /* JADX INFO: renamed from: a */
    public static final C1713I0 f8469a = new C1713I0();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final ThreadLocal<AbstractC1733X> ref = ThreadLocal.m11918a(new Symbol("ThreadLocalEventLoop"));

    /* JADX INFO: renamed from: a */
    public final AbstractC1733X m9848a() {
        return ref.get();
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC1733X m9849b() {
        ThreadLocal<AbstractC1733X> threadLocal = ref;
        AbstractC1733X abstractC1733X = threadLocal.get();
        if (abstractC1733X != null) {
            return abstractC1733X;
        }
        AbstractC1733X abstractC1733XM9932a = EventLoop2.m9932a();
        threadLocal.set(abstractC1733XM9932a);
        return abstractC1733XM9932a;
    }

    /* JADX INFO: renamed from: c */
    public final void m9850c() {
        ref.set(null);
    }

    /* JADX INFO: renamed from: d */
    public final void m9851d(AbstractC1733X eventLoop) {
        ref.set(eventLoop);
    }
}
