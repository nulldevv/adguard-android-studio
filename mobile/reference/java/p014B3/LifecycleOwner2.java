package p014B3;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import p014B3.LifecycleState;
import p334f7._Collections;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: B3.b, reason: use source file name */
/* JADX INFO: compiled from: LifecycleOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\t\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\t\u0010\nJ\u001b\u0010\u000b\u001a\u00020\b2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\u0006¢\u0006\u0004\b\u000b\u0010\nJ\u0015\u0010\r\u001a\u00020\b2\u0006\u0010\f\u001a\u00028\u0000¢\u0006\u0004\b\r\u0010\u000eR$\u0010\f\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u000eR0\u0010\u0018\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00060\u0014j\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0006`\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LB3/b;", "LB3/c;", "S", "", "<init>", "()V", "LB3/a;", "observer", "Le7/E;", "a", "(LB3/a;)V", DateTokenConverter.CONVERTER_KEY, "state", "c", "(LB3/c;)V", "e", "LB3/c;", "b", "()LB3/c;", "setState", "Ljava/util/ArrayList;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "observers", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class LifecycleOwner2<S extends LifecycleState> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public S state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<LifecycleObserver2<S>> observers = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m702a(LifecycleObserver2<S> observer) {
        Intrinsics3.m34267g(observer, "observer");
        this.observers.add(observer);
    }

    /* JADX INFO: renamed from: b */
    public final S m703b() {
        return this.state;
    }

    /* JADX INFO: renamed from: c */
    public final void m704c(S state) {
        Intrinsics3.m34267g(state, "state");
        if (Intrinsics3.m34262b(this.state, state)) {
            return;
        }
        this.state = state;
        Iterator it = _Collections.m28194Z0(this.observers).iterator();
        while (it.hasNext()) {
            ((LifecycleObserver2) it.next()).mo701a(this, state);
        }
    }

    /* JADX INFO: renamed from: d */
    public final void m705d(LifecycleObserver2<S> observer) {
        Intrinsics3.m34267g(observer, "observer");
        this.observers.remove(observer);
    }
}
