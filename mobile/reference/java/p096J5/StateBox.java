package p096J5;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Map;
import p323e7.Unit;
import p495u3.DataHashable;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: J5.a, reason: use source file name */
/* JADX INFO: compiled from: StateBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0001B9\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0001¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R,\u0010\n\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R(\u0010\u0018\u001a\u0004\u0018\u00018\u00012\b\u0010\u0014\u001a\u0004\u0018\u00018\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u000e\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u001a\u001a\u0004\u0018\u00018\u00012\b\u0010\u0014\u001a\u0004\u0018\u00018\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u001b"}, m34209d2 = {"LJ5/a;", "", "T", "Lu3/c;", "S", "initialState", "bundle", "", "Lkotlin/Function1;", "Le7/E;", "statesWithActions", "<init>", "(Lu3/c;Ljava/lang/Object;Ljava/util/Map;)V", "state", "c", "(Lu3/c;)V", "a", "Ljava/lang/Object;", "b", "Ljava/util/Map;", "<set-?>", "Lu3/c;", "getPreviousState", "()Lu3/c;", "previousState", DateTokenConverter.CONVERTER_KEY, "currentState", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class StateBox<T, S extends DataHashable> {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final T bundle;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<S, Function1<T, Unit>> statesWithActions;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public S previousState;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public S currentState;

    /* JADX WARN: Multi-variable type inference failed */
    public StateBox(S s10, T bundle, Map<S, ? extends Function1<? super T, Unit>> statesWithActions) {
        Intrinsics3.m34267g(bundle, "bundle");
        Intrinsics3.m34267g(statesWithActions, "statesWithActions");
        this.bundle = bundle;
        this.statesWithActions = statesWithActions;
        this.currentState = s10;
    }

    /* JADX INFO: renamed from: a */
    public final void m6853a(S state) {
        Intrinsics3.m34267g(state, "state");
        if (Intrinsics3.m34262b(this.currentState, state)) {
            return;
        }
        m6855c(state);
    }

    /* JADX INFO: renamed from: b */
    public final S m6854b() {
        return this.currentState;
    }

    /* JADX INFO: renamed from: c */
    public final void m6855c(S state) {
        Intrinsics3.m34267g(state, "state");
        this.previousState = this.currentState;
        this.currentState = state;
        Function1<T, Unit> function1 = this.statesWithActions.get(state);
        if (function1 != null) {
            function1.invoke(this.bundle);
        }
    }
}
