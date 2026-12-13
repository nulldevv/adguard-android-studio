package p014B3;

import p014B3.LifecycleState;
import p568kotlin.Metadata;

/* JADX INFO: renamed from: B3.a, reason: use source file name */
/* JADX INFO: compiled from: LifecycleObserver.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003J%\u0010\b\u001a\u00020\u00072\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0006\u001a\u00028\u0000H&¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"LB3/a;", "LB3/c;", "S", "", "LB3/b;", "owner", "state", "Le7/E;", "a", "(LB3/b;LB3/c;)V", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public interface LifecycleObserver2<S extends LifecycleState> {
    /* JADX INFO: renamed from: a */
    void mo701a(LifecycleOwner2<S> owner, S state);
}
