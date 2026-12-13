package p243a8;

import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p233Z7.BufferOverflow;
import p267c8.Symbol;
import p426r6.CoroutineContext4;
import p520b8.NullSurrogate;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.y, reason: use source file name */
/* JADX INFO: compiled from: StateFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u00002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a!\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a=\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00052\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0010\"\u0014\u0010\u0013\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0010¨\u0006\u0014"}, m19802d2 = {"T", "value", "La8/o;", "a", "(Ljava/lang/Object;)La8/o;", "La8/w;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "La8/e;", DateTokenConverter.CONVERTER_KEY, "(La8/w;Lr6/g;ILZ7/a;)La8/e;", "Lc8/F;", "Lc8/F;", "NONE", "b", "PENDING", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class StateFlow4 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f7185a = new Symbol("NONE");

    /* JADX INFO: renamed from: b */
    public static final Symbol f7186b = new Symbol("PENDING");

    /* JADX INFO: renamed from: a */
    public static final <T> StateFlow<T> m8983a(T t9) {
        if (t9 == null) {
            t9 = (T) NullSurrogate.f8389a;
        }
        return new StateFlow3(t9);
    }

    /* JADX INFO: renamed from: d */
    public static final <T> Flow3<T> m8986d(StateFlow2<? extends T> stateFlow2, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow) {
        return (((i9 < 0 || i9 >= 2) && i9 != -2) || bufferOverflow != BufferOverflow.DROP_OLDEST) ? SharedFlow4.m8973e(stateFlow2, coroutineContext4, i9, bufferOverflow) : stateFlow2;
    }
}
