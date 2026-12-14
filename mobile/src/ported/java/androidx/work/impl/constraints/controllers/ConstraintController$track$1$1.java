package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
final class ConstraintController$track$1$1 extends kotlin.jvm.internal.r implements t7.a {
    final androidx.work.impl.constraints.controllers.ConstraintController$track$1$listener$1 $listener;
    final androidx.work.impl.constraints.controllers.ConstraintController this$0;

    public ConstraintController$track$1$1(androidx.work.impl.constraints.controllers.ConstraintController constraintController, androidx.work.impl.constraints.controllers.ConstraintController$track$1$listener$1 item) {
        super(0);
        this.this$0 = constraintController;
        this.$listener = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        androidx.work.impl.constraints.controllers.ConstraintController constraintController = this.this$0;
        androidx.work.impl.constraints.trackers.ConstraintTracker constraintTracker = androidx.work.impl.constraints.controllers.ConstraintController.access$getTracker$p(constraintController);
        androidx.work.impl.constraints.controllers.ConstraintController$track$1$listener$1 item = this.$listener;
        constraintTracker.removeListener((androidx.work.impl.constraints.ConstraintListener) item);
    }
}
