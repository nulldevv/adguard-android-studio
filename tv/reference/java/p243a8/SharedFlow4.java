package p243a8;

import ch.qos.logback.core.CoreConstants;
import p233Z7.BufferOverflow;
import p267c8.Symbol;
import p426r6.CoroutineContext4;
import p520b8.ChannelFlow4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.u, reason: use source file name */
/* JADX INFO: compiled from: SharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000L\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0003\u001a\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\b\u001a%\u0010\r\u001a\u0004\u0018\u00010\n*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\f\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0011\u001a\u00020\u0010*\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\t2\u0006\u0010\f\u001a\u00020\u000b2\b\u0010\u000f\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b\u0011\u0010\u0012\u001a=\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0017\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u00132\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u00012\u0006\u0010\u0005\u001a\u00020\u0004H\u0000¢\u0006\u0004\b\u0018\u0010\u0019\"\u0014\u0010\u001c\u001a\u00020\u001a8\u0000X\u0081\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001b¨\u0006\u001d"}, m19802d2 = {"T", "", "replay", "extraBufferCapacity", "LZ7/a;", "onBufferOverflow", "La8/n;", "a", "(IILZ7/a;)La8/n;", "", "", "", "index", "f", "([Ljava/lang/Object;J)Ljava/lang/Object;", "item", "Lm6/E;", "g", "([Ljava/lang/Object;JLjava/lang/Object;)V", "La8/s;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "capacity", "La8/e;", "e", "(La8/s;Lr6/g;ILZ7/a;)La8/e;", "Lc8/F;", "Lc8/F;", "NO_VALUE", "kotlinx-coroutines-core"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class SharedFlow4 {

    /* JADX INFO: renamed from: a */
    public static final Symbol f7172a = new Symbol("NO_VALUE");

    /* JADX INFO: renamed from: a */
    public static final <T> SharedFlow<T> m8969a(int i9, int i10, BufferOverflow bufferOverflow) {
        if (i9 < 0) {
            throw new IllegalArgumentException(("replay cannot be negative, but was " + i9).toString());
        }
        if (i10 < 0) {
            throw new IllegalArgumentException(("extraBufferCapacity cannot be negative, but was " + i10).toString());
        }
        if (i9 > 0 || i10 > 0 || bufferOverflow == BufferOverflow.SUSPEND) {
            int i11 = i10 + i9;
            if (i11 < 0) {
                i11 = Integer.MAX_VALUE;
            }
            return new SharedFlow3(i9, i11, bufferOverflow);
        }
        throw new IllegalArgumentException(("replay or extraBufferCapacity must be positive with non-default onBufferOverflow strategy " + bufferOverflow).toString());
    }

    /* JADX INFO: renamed from: b */
    public static /* synthetic */ SharedFlow m8970b(int i9, int i10, BufferOverflow bufferOverflow, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i9 = 0;
        }
        if ((i11 & 2) != 0) {
            i10 = 0;
        }
        if ((i11 & 4) != 0) {
            bufferOverflow = BufferOverflow.SUSPEND;
        }
        return m8969a(i9, i10, bufferOverflow);
    }

    /* JADX INFO: renamed from: e */
    public static final <T> Flow3<T> m8973e(SharedFlow2<? extends T> sharedFlow2, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow) {
        return ((i9 == 0 || i9 == -3) && bufferOverflow == BufferOverflow.SUSPEND) ? sharedFlow2 : new ChannelFlow4(sharedFlow2, coroutineContext4, i9, bufferOverflow);
    }

    /* JADX INFO: renamed from: f */
    public static final Object m8974f(Object[] objArr, long j9) {
        return objArr[((int) j9) & (objArr.length - 1)];
    }

    /* JADX INFO: renamed from: g */
    public static final void m8975g(Object[] objArr, long j9, Object obj) {
        objArr[((int) j9) & (objArr.length - 1)] = obj;
    }
}
