package p520b8;

import ch.qos.logback.core.CoreConstants;
import p233Z7.BufferOverflow;
import p243a8.Flow3;
import p426r6.CoroutineContext4;
import p426r6.CoroutineContextImpl4;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: b8.m, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m19802d2 = {"Lb8/m;", "T", "La8/e;", "Lr6/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LZ7/a;", "onBufferOverflow", "b", "(Lr6/g;ILZ7/a;)La8/e;", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface ChannelFlow5<T> extends Flow3<T> {

    /* JADX INFO: renamed from: b8.m$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Flow3 m10089a(ChannelFlow5 channelFlow5, CoroutineContext4 coroutineContext4, int i9, BufferOverflow bufferOverflow, int i10, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i10 & 1) != 0) {
                coroutineContext4 = CoroutineContextImpl4.f20125e;
            }
            if ((i10 & 2) != 0) {
                i9 = -3;
            }
            if ((i10 & 4) != 0) {
                bufferOverflow = BufferOverflow.SUSPEND;
            }
            return channelFlow5.mo8929b(coroutineContext4, i9, bufferOverflow);
        }
    }

    /* JADX INFO: renamed from: b */
    Flow3<T> mo8929b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow);
}
