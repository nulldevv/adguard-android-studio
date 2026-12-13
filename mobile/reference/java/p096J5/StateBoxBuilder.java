package p096J5;

import java.util.HashMap;
import p323e7.Unit;
import p495u3.DataHashable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J5.b, reason: use source file name */
/* JADX INFO: compiled from: StateBoxBuilder.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0001B\u000f\u0012\u0006\u0010\u0005\u001a\u00028\u0000¢\u0006\u0004\b\u0006\u0010\u0007J5\u0010\f\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\b\u001a\u00028\u00012\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0004\b\f\u0010\rJ#\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u000f¢\u0006\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0005\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u0014RJ\u0010\u0018\u001a6\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t0\u0015j\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\t`\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0017¨\u0006\u0019"}, m34209d2 = {"LJ5/b;", "", "T", "Lu3/c;", "S", "bundle", "<init>", "(Ljava/lang/Object;)V", "state", "Lkotlin/Function1;", "Le7/E;", "action", "a", "(Lu3/c;Lkotlin/jvm/functions/Function1;)LJ5/b;", "initialState", "LJ5/a;", "c", "(Lu3/c;)LJ5/a;", "b", "()LJ5/a;", "Ljava/lang/Object;", "Ljava/util/HashMap;", "Lkotlin/collections/HashMap;", "Ljava/util/HashMap;", "statesWithActions", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StateBoxBuilder<T, S extends DataHashable> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final T bundle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public HashMap<S, Function1<T, Unit>> statesWithActions;

    public StateBoxBuilder(T bundle) {
        Intrinsics3.m34267g(bundle, "bundle");
        this.bundle = bundle;
        this.statesWithActions = new HashMap<>();
    }

    /* JADX INFO: renamed from: a */
    public final StateBoxBuilder<T, S> m6856a(S state, Function1<? super T, Unit> action) {
        Intrinsics3.m34267g(state, "state");
        Intrinsics3.m34267g(action, "action");
        this.statesWithActions.put(state, action);
        return this;
    }

    /* JADX INFO: renamed from: b */
    public final StateBox<T, S> m6857b() {
        return new StateBox<>(null, this.bundle, this.statesWithActions);
    }

    /* JADX INFO: renamed from: c */
    public final StateBox<T, S> m6858c(S initialState) {
        return new StateBox<>(initialState, this.bundle, this.statesWithActions);
    }
}
