package p318g8;

import p376m6.Unit;
import p426r6.Continuation;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: g8.a, reason: use source file name */
/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m19801d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H¦@ø\u0001\u0000¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0006\u001a\u00020\u00032\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0001H&¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\b"}, m19802d2 = {"Lg8/a;", "", "owner", "Lm6/E;", "b", "(Ljava/lang/Object;Lr6/d;)Ljava/lang/Object;", "a", "(Ljava/lang/Object;)V", "kotlinx-coroutines-core"}, m19803k = 1, m19804mv = {1, 8, 0})
public interface Mutex3 {
    /* JADX INFO: renamed from: a */
    void mo15213a(Object owner);

    /* JADX INFO: renamed from: b */
    Object mo15214b(Object obj, Continuation<? super Unit> continuation);
}
