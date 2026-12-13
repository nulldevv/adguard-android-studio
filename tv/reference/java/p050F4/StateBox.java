package p050F4;

import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.util.Map;
import p376m6.Unit;
import p482x2.DataHashable;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: F4.a, reason: use source file name */
/* JADX INFO: compiled from: StateBox.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0007\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u0001*\b\b\u0001\u0010\u0004*\u00020\u00032\u00020\u0001B9\u0012\b\u0010\u0005\u001a\u0004\u0018\u00018\u0001\u0012\u0006\u0010\u0006\u001a\u00028\u0000\u0012\u001e\u0010\n\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u0015\u0010\u000e\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\u00020\t2\u0006\u0010\r\u001a\u00028\u0001¢\u0006\u0004\b\u0010\u0010\u000fR\u0014\u0010\u0006\u001a\u00028\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R,\u0010\n\u001a\u001a\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\t0\b0\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u0012R(\u0010\u0018\u001a\u0004\u0018\u00018\u00012\b\u0010\u0013\u001a\u0004\u0018\u00018\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R(\u0010\u001b\u001a\u0004\u0018\u00018\u00012\b\u0010\u0013\u001a\u0004\u0018\u00018\u00018\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017¨\u0006\u001c"}, m19802d2 = {"LF4/a;", "", "T", "Lx2/c;", "S", "initialState", "bundle", "", "Lkotlin/Function1;", "Lm6/E;", "statesWithActions", "<init>", "(Lx2/c;Ljava/lang/Object;Ljava/util/Map;)V", "state", "b", "(Lx2/c;)V", "a", "Ljava/lang/Object;", "Ljava/util/Map;", "<set-?>", "c", "Lx2/c;", "getPreviousState", "()Lx2/c;", "previousState", DateTokenConverter.CONVERTER_KEY, "getCurrentState", "currentState", "common_release"}, m19803k = 1, m19804mv = {1, 9, 0})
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
    public StateBox(S s9, T bundle, Map<S, ? extends Function1<? super T, Unit>> statesWithActions) {
        Intrinsics.m19859f(bundle, "bundle");
        Intrinsics.m19859f(statesWithActions, "statesWithActions");
        this.bundle = bundle;
        this.statesWithActions = statesWithActions;
        this.currentState = s9;
    }

    /* JADX INFO: renamed from: a */
    public final void m1634a(S state) {
        Intrinsics.m19859f(state, "state");
        if (Intrinsics.m19854a(this.currentState, state)) {
            return;
        }
        m1635b(state);
    }

    /* JADX INFO: renamed from: b */
    public final void m1635b(S state) {
        Intrinsics.m19859f(state, "state");
        this.previousState = this.currentState;
        this.currentState = state;
        Function1<T, Unit> function1 = this.statesWithActions.get(state);
        if (function1 != null) {
            function1.invoke(this.bundle);
        }
    }
}
