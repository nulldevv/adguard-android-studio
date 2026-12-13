package p209U8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p159P8.ThreadContextElement2;
import p378j7.CoroutineContext4;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: U8.P, reason: use source file name */
/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0011\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J#\u0010\f\u001a\u00020\u000b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\b\u0010\n\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000e\u001a\u00020\u000b2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fR\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0010R\u001c\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R$\u0010\u0016\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u00010\u0001\u0018\u00010\b0\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001a"}, m34209d2 = {"LU8/P;", "", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "n", "<init>", "(Lj7/g;I)V", "LP8/G0;", "element", "value", "Le7/E;", "a", "(LP8/G0;Ljava/lang/Object;)V", "b", "(Lj7/g;)V", "Lj7/g;", "", "[Ljava/lang/Object;", "values", "c", "[LP8/G0;", "elements", DateTokenConverter.CONVERTER_KEY, "I", IntegerTokenConverter.CONVERTER_KEY, "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class ThreadContext4 {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final CoroutineContext4 context;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Object[] values;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public final ThreadContextElement2<Object>[] elements;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public int i;

    public ThreadContext4(CoroutineContext4 coroutineContext4, int i10) {
        this.context = coroutineContext4;
        this.values = new Object[i10];
        this.elements = new ThreadContextElement2[i10];
    }

    /* JADX INFO: renamed from: a */
    public final void m11932a(ThreadContextElement2<?> element, Object value) {
        Object[] objArr = this.values;
        int i10 = this.i;
        objArr[i10] = value;
        ThreadContextElement2<Object>[] threadContextElement2Arr = this.elements;
        this.i = i10 + 1;
        Intrinsics3.m34265e(element, "null cannot be cast to non-null type kotlinx.coroutines.ThreadContextElement<kotlin.Any?>");
        threadContextElement2Arr[i10] = element;
    }

    /* JADX INFO: renamed from: b */
    public final void m11933b(CoroutineContext4 context) {
        int length = this.elements.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i10 = length - 1;
            ThreadContextElement2<Object> threadContextElement2 = this.elements[length];
            Intrinsics3.m34264d(threadContextElement2);
            threadContextElement2.mo9842s0(context, this.values[length]);
            if (i10 < 0) {
                return;
            } else {
                length = i10;
            }
        }
    }
}
