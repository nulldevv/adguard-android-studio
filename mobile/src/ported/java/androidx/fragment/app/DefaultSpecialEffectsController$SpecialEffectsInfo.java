package androidx.fragment.app;

/** DefaultSpecialEffectsController.kt */
class DefaultSpecialEffectsController$SpecialEffectsInfo {
    private final androidx.fragment.app.SpecialEffectsController$Operation operation;
    private final androidx.core.os.CancellationSignal signal;

    public DefaultSpecialEffectsController$SpecialEffectsInfo(androidx.fragment.app.SpecialEffectsController$Operation operation, androidx.core.os.CancellationSignal signal) {
        kotlin.jvm.internal.p.g((Object) operation, "operation");
        kotlin.jvm.internal.p.g((Object) signal, "signal");
        this.operation = operation;
        this.signal = signal;
    }

    public final void completeSpecialEffect() {
        androidx.fragment.app.SpecialEffectsController$Operation operation2 = this.operation;
        androidx.core.os.CancellationSignal cancellationSignal = this.signal;
        operation2.completeSpecialEffect(cancellationSignal);
    }

    public final androidx.fragment.app.SpecialEffectsController$Operation getOperation() {
        return this.operation;
    }

    public final androidx.core.os.CancellationSignal getSignal() {
        return this.signal;
    }

    public final boolean isVisibilityUnchanged() {
        androidx.fragment.app.SpecialEffectsController$Operation$State$Companion companion = androidx.fragment.app.SpecialEffectsController$Operation$State.Companion;
        androidx.fragment.app.SpecialEffectsController$Operation operation2 = this.operation;
        androidx.fragment.app.Fragment fragment = operation2.getFragment();
        android.view.View view = fragment.mView;
        kotlin.jvm.internal.p.f((Object) view, "operation.fragment.mView");
        androidx.fragment.app.SpecialEffectsController$Operation$State state = companion.asOperationState(view);
        androidx.fragment.app.SpecialEffectsController$Operation operation3 = this.operation;
        androidx.fragment.app.SpecialEffectsController$Operation$State state2 = operation3.getFinalState();
        if (state == state2) {
            return true;
        }
        androidx.fragment.app.SpecialEffectsController$Operation$State state3 = androidx.fragment.app.SpecialEffectsController$Operation$State.VISIBLE;
        if (state == state3) {
            return false;
        }
        if (state2 == state3) {
            return false;
        }
        return true;
    }
}
