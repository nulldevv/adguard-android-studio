package p039E2;

import p039E2.LifecycleState;
import p522kotlin.Metadata;

/* JADX INFO: renamed from: E2.a, reason: use source file name */
/* JADX INFO: compiled from: LifecycleObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J%\u0010\b\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m19802d2 = {"LE2/a;", "LE2/c;", "S", "", "LE2/b;", "owner", "state", "Lm6/E;", "a", "(LE2/b;LE2/c;)V", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public interface LifecycleObserver2<S extends LifecycleState> {
    /* JADX INFO: renamed from: a */
    void m1136a(LifecycleOwner2<S> owner, S state);
}
