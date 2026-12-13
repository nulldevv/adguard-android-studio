package p179R8;

import p378j7.Continuation;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: R8.f, reason: use source file name */
/* JADX INFO: compiled from: Channel.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\u0013\u0010\u0004\u001a\u00020\u0003H¦Bø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0000H¦\u0002¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m34209d2 = {"LR8/f;", "E", "", "", "a", "(Lj7/d;)Ljava/lang/Object;", "next", "()Ljava/lang/Object;", "kotlinx-coroutines-core"}, m34210k = 1, m34211mv = {1, 8, 0})
public interface Channel2<E> {
    /* JADX INFO: renamed from: a */
    Object mo10462a(Continuation<? super Boolean> continuation);

    E next();
}
