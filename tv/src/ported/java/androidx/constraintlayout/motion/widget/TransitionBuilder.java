package androidx.constraintlayout.motion.widget;

/** TransitionBuilder.java */
public class TransitionBuilder {
    private static final String TAG = "TransitionBuilder";

    public TransitionBuilder() {}

    public static androidx.constraintlayout.motion.widget.MotionScene$Transition buildTransition(androidx.constraintlayout.motion.widget.MotionScene motionScene, int value, int value2, androidx.constraintlayout.widget.ConstraintSet constraintSet, int value3, androidx.constraintlayout.widget.ConstraintSet constraintSet2) {
        androidx.constraintlayout.motion.widget.MotionScene$Transition transition = new androidx.constraintlayout.motion.widget.MotionScene$Transition(value, motionScene, value2, value3);
        androidx.constraintlayout.motion.widget.TransitionBuilder.updateConstraintSetInMotionScene(motionScene, transition, constraintSet, constraintSet2);
        return transition;
    }

    private static void updateConstraintSetInMotionScene(androidx.constraintlayout.motion.widget.MotionScene motionScene, androidx.constraintlayout.motion.widget.MotionScene$Transition transition, androidx.constraintlayout.widget.ConstraintSet constraintSet, androidx.constraintlayout.widget.ConstraintSet constraintSet2) {
        int value = transition.getStartConstraintSetId();
        int value2 = transition.getEndConstraintSetId();
        motionScene.setConstraintSet(value, constraintSet);
        motionScene.setConstraintSet(value2, constraintSet2);
    }

    public static void validate(androidx.constraintlayout.motion.widget.MotionLayout motionLayout) {
        androidx.constraintlayout.motion.widget.MotionScene motionScene = motionLayout.mScene;
        if (motionScene == null) {
            RuntimeException runtimeException = new RuntimeException("Invalid motion layout. Layout missing Motion Scene.");
            throw runtimeException;
        }
        boolean flag = motionScene.validateLayout(motionLayout);
        if (!flag) {
            RuntimeException runtimeException2 = new RuntimeException("MotionLayout doesn\'t have the right motion scene.");
            throw runtimeException2;
        }
        androidx.constraintlayout.motion.widget.MotionScene$Transition transition = motionScene.mCurrentTransition;
        if (transition == null) {
            RuntimeException runtimeException3 = new RuntimeException("Invalid motion layout. Motion Scene doesn\'t have any transition.");
            throw runtimeException3;
        }
        java.util.ArrayList arrayList = motionScene.getDefinedTransitions();
        boolean flag2 = arrayList.isEmpty();
        if (flag2) {
            RuntimeException runtimeException4 = new RuntimeException("Invalid motion layout. Motion Scene doesn\'t have any transition.");
            throw runtimeException4;
        }
    }
}
