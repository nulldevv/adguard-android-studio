package androidx.work.impl.constraints.controllers;

/** ContraintControllers.kt */
public final class ConstraintController$track$1$listener$1 implements androidx.work.impl.constraints.ConstraintListener {
    final Z7.r $$this$callbackFlow;
    final androidx.work.impl.constraints.controllers.ConstraintController this$0;

    public ConstraintController$track$1$listener$1(androidx.work.impl.constraints.controllers.ConstraintController constraintController, Z7.r item) {
        this.this$0 = constraintController;
        this.$$this$callbackFlow = item;
    }

    public void onConstraintChanged(Object object) {
        androidx.work.impl.constraints.controllers.ConstraintController constraintController = this.this$0;
        boolean flag = constraintController.isConstrained(object);
        if (!flag) {
            androidx.work.impl.constraints.ConstraintsState$ConstraintsMet constraintsMet = androidx.work.impl.constraints.ConstraintsState$ConstraintsMet.INSTANCE;
            Z7.r item = this.$$this$callbackFlow;
            Z7.u item2 = item.N();
            item2.l((Object) constraintsMet);
            return;
        }
        androidx.work.impl.constraints.controllers.ConstraintController constraintController2 = this.this$0;
        int value = constraintController2.getReason();
        androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet constraintsNotMet = new androidx.work.impl.constraints.ConstraintsState$ConstraintsNotMet(value);
        Z7.r item3 = this.$$this$callbackFlow;
        Z7.u item4 = item3.N();
        item4.l((Object) constraintsNotMet);
    }
}
