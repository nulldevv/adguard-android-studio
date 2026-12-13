package p559T8;

import ch.qos.logback.core.CoreConstants;
import p179R8.BufferOverflow;
import p189S8.Flow3;
import p378j7.CoroutineContext4;
import p378j7.CoroutineContextImpl4;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: T8.m, reason: use source file name */
/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\bg\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002J3\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m34209d2 = {"LT8/m;", "T", "LS8/e;", "Lj7/g;", CoreConstants.CONTEXT_SCOPE_VALUE, "", "capacity", "LR8/a;", "onBufferOverflow", "b", "(Lj7/g;ILR8/a;)LS8/e;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface ChannelFlow5<T> extends Flow3<T> {

    /* JADX INFO: renamed from: T8.m$a */
    /* JADX INFO: compiled from: ChannelFlow.kt */
    @Metadata(m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class a {
        /* JADX INFO: renamed from: a */
        public static /* synthetic */ Flow3 m11690a(ChannelFlow5 channelFlow5, CoroutineContext4 coroutineContext4, int i10, BufferOverflow bufferOverflow, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fuse");
            }
            if ((i11 & 1) != 0) {
                coroutineContext4 = CoroutineContextImpl4.f36107e;
            }
            if ((i11 & 2) != 0) {
                i10 = -3;
            }
            if ((i11 & 4) != 0) {
                bufferOverflow = BufferOverflow.SUSPEND;
            }
            return channelFlow5.mo11058b(coroutineContext4, i10, bufferOverflow);
        }
    }

    /* JADX INFO: renamed from: b */
    Flow3<T> mo11058b(CoroutineContext4 context, int capacity, BufferOverflow onBufferOverflow);
}
