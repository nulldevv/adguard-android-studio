package p039E2;

import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import java.util.ArrayList;
import java.util.Iterator;
import p039E2.LifecycleState;
import p386n6._Collections;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: E2.b, reason: use source file name */
/* JADX INFO: compiled from: LifecycleOwner.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0016\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tR$\u0010\u0006\u001a\u0004\u0018\u00018\u00008\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\tR0\u0010\u0014\u001a\u001e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000fj\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0010`\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0015"}, m19802d2 = {"LE2/b;", "LE2/c;", "S", "", "<init>", "()V", "state", "Lm6/E;", "a", "(LE2/c;)V", "e", "LE2/c;", "getState", "()LE2/c;", "setState", "Ljava/util/ArrayList;", "LE2/a;", "Lkotlin/collections/ArrayList;", IntegerTokenConverter.CONVERTER_KEY, "Ljava/util/ArrayList;", "observers", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
public class LifecycleOwner2<S extends LifecycleState> {

    /* JADX INFO: renamed from: e, reason: from kotlin metadata */
    public S state;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public final ArrayList<LifecycleObserver2<S>> observers = new ArrayList<>();

    /* JADX INFO: renamed from: a */
    public final void m1137a(S state) {
        Intrinsics.m19859f(state, "state");
        if (Intrinsics.m19854a(this.state, state)) {
            return;
        }
        this.state = state;
        Iterator it = _Collections.m21902Z0(this.observers).iterator();
        while (it.hasNext()) {
            ((LifecycleObserver2) it.next()).m1136a(this, state);
        }
    }
}
