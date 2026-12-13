package p189S8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p179R8.BufferOverflow;
import p209U8.Symbol;
import p378j7.CoroutineContext4;
import p559T8.NullSurrogate;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: S8.y, reason: use source file name */
/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m34209d2 = {"T", "value", "LS8/o;", "a", "(Ljava/lang/Object;)LS8/o;", "LS8/w;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "LS8/e;", DateTokenConverter.CONVERTER_KEY, "(LS8/w;Lj7/g;ILR8/a;)LS8/e;", "LU8/F;", "LU8/F;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class StateFlow4 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f9621a = new Symbol("NONE");

    /* JADX INFO: renamed from: b */
    public static final Symbol f9622b = new Symbol("PENDING");

    /* JADX INFO: renamed from: a */
    public static final <T> StateFlow<T> m11112a(T t10) {
        if (t10 == null) {
            t10 = (T) NullSurrogate.f10200a;
        }
        return new StateFlow3(t10);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> Flow3<T> m11115d(StateFlow2<? extends T> stateFlow2, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow) {
        return (((i10 < 0 || i10 >= 2) && i10 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? SharedFlow4.m11102e(stateFlow2, coroutineContext4, i10, bufferOverflow) : stateFlow2;
    }
}
