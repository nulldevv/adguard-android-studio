package p189S8;

import p568kotlin.Metadata;

/* JADX INFO: renamed from: S8.m, reason: use source file name */
/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0001¢\u0006\u0004\b\u0003\u0010\u0004\u001a#\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006\"\u0004\b\u0000\u0010\u0000*\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m34209d2 = {"T", "LS8/n;", "LS8/s;", "a", "(LS8/n;)LS8/s;", "LS8/o;", "LS8/w;", "b", "(LS8/o;)LS8/w;", "kotlinx-coroutines-core"}, m34210k = 5, m34211mv = {1, 8, 0}, m34214xs = "kotlinx/coroutines/flow/FlowKt")
public final /* synthetic */ class Share2 {
    /* JADX INFO: renamed from: a */
    public static final <T> SharedFlow2<T> m11055a(SharedFlow<T> sharedFlow) {
        return new Share3(sharedFlow, null);
    }

    /* JADX INFO: renamed from: b */
    public static final <T> StateFlow2<T> m11056b(StateFlow<T> stateFlow) {
        return new Share4(stateFlow, null);
    }
}
