package p243a8;

import p522kotlin.Metadata;

/* JADX INFO: renamed from: a8.m, reason: use source file name */
/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m19802d2 = {"T", "La8/n;", "La8/s;", "a", "(La8/n;)La8/s;", "La8/o;", "La8/w;", "b", "(La8/o;)La8/w;", "kotlinx-coroutines-core"}, m19803k = 5, m19804mv = {1, 8, 0}, m19807xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Share2 {
    /* JADX INFO: renamed from: a */
    public static final <T> SharedFlow2<T> m8926a(SharedFlow<T> sharedFlow) {
        return new Share3(sharedFlow, null);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> StateFlow2<T> m8927b(StateFlow<T> stateFlow) {
        return new Share4(stateFlow, null);
    }
}
