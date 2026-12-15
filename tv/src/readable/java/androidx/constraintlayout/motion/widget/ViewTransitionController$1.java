package androidx.constraintlayout.motion.widget;

import android.view.View;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.SharedValues$SharedValuesListener;

/** ViewTransitionController.java */
class ViewTransitionController$1 implements SharedValues$SharedValuesListener {
    final ViewTransitionController this$0;
    final boolean val$isSet;
    final int val$listen_for_id;
    final int val$listen_for_value;
    final ViewTransition val$viewTransition;

    public ViewTransitionController$1(ViewTransitionController this$0, ViewTransition val$viewTransition, int val$listen_for_id, boolean val$isSet, int val$listen_for_value) {
        this.this$0 = this$0;
        this.val$viewTransition = val$viewTransition;
        this.val$listen_for_id = val$listen_for_id;
        this.val$isSet = val$isSet;
        this.val$listen_for_value = val$listen_for_value;
    }

    public void onNewValue(int number, int number2, int sharedValueCurrent) {
        sharedValueCurrent = this.val$viewTransition.getSharedValueCurrent();
        this.val$viewTransition.setSharedValueCurrent(number2);
        if (this.val$listen_for_id == number && sharedValueCurrent != number2) {
            boolean flag = this.val$isSet;
            number = 0;
            int number3 = 0;
            if (flag) {
                if (this.val$listen_for_value == number2) {
                    number2 = ViewTransitionController.access$000(this.this$0).getChildCount();

                    for (int index = number3; index < number2; index++) {
                        View view = ViewTransitionController.access$000(this.this$0).getChildAt(index);
                        if (this.val$viewTransition.matchesView(view)) {
                            number3 = ViewTransitionController.access$000(this.this$0).getCurrentState();
                            ConstraintSet constraintSet = ViewTransitionController.access$000(this.this$0).getConstraintSet(number3);
                            ViewTransition viewTransition = this.val$viewTransition;
                            ViewTransitionController viewTransitionController = this.this$0;
                            viewTransition.applyTransition(viewTransitionController, ViewTransitionController.access$000(viewTransitionController), number3, constraintSet, new View[]{view});
                        }
                    }
                }
            } else if (this.val$listen_for_value != number2) {
                for (int index2 = ViewTransitionController.access$000(this.this$0).getChildCount(); number < index2; number++) {
                    View view2 = ViewTransitionController.access$000(this.this$0).getChildAt(number);
                    if (this.val$viewTransition.matchesView(view2)) {
                        number3 = ViewTransitionController.access$000(this.this$0).getCurrentState();
                        ConstraintSet constraintSet2 = ViewTransitionController.access$000(this.this$0).getConstraintSet(number3);
                        ViewTransition viewTransition2 = this.val$viewTransition;
                        ViewTransitionController viewTransitionController2 = this.this$0;
                        viewTransition2.applyTransition(viewTransitionController2, ViewTransitionController.access$000(viewTransitionController2), number3, constraintSet2, new View[]{view2});
                    }
                }
            }
        }
    }
}
