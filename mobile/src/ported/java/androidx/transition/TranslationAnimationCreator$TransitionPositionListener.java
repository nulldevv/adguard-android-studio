package androidx.transition;

/** TranslationAnimationCreator.java */
class TranslationAnimationCreator$TransitionPositionListener extends android.animation.AnimatorListenerAdapter implements androidx.transition.Transition$TransitionListener {
    private final android.view.View mMovingView;
    private float mPausedX;
    private float mPausedY;
    private final int mStartX;
    private final int mStartY;
    private final float mTerminalX;
    private final float mTerminalY;
    private int[] mTransitionPosition;
    private final android.view.View mViewInHierarchy;

    public TranslationAnimationCreator$TransitionPositionListener(android.view.View view, android.view.View view2, int value, int value2, float value3, float value4) {
        super();
        this.mMovingView = view;
        this.mViewInHierarchy = view2;
        float value5 = view.getTranslationX();
        int value6 = Math.round(value5);
        int value7 = (value - value6);
        this.mStartX = value7;
        float value8 = view.getTranslationY();
        int value9 = Math.round(value8);
        int value10 = (value2 - value9);
        this.mStartY = value10;
        this.mTerminalX = value3;
        this.mTerminalY = value4;
        int value11 = androidx.transition.R.id.transition_position;
        Object object = view2.getTag(value11);
        int[] array = (int[]) object;
        this.mTransitionPosition = array;
        if (array == null) {
            return;
        }
        int value12 = androidx.transition.R.id.transition_position;
        view2.setTag(value12, (Object) null);
    }

    public void onAnimationCancel(android.animation.Animator animator) {
        int[] array = this.mTransitionPosition;
        if (array != null) {
            int[] array2 = this.mTransitionPosition;
            int value = this.mStartX;
            float value2 = (float) value;
            android.view.View view = this.mMovingView;
            float value3 = view.getTranslationX();
            float value4 = (value2 + value3);
            int value5 = Math.round(value4);
            array2[0] = value5;
            int[] array3 = this.mTransitionPosition;
            int value6 = this.mStartY;
            float value7 = (float) value6;
            android.view.View view2 = this.mMovingView;
            float value8 = view2.getTranslationY();
            float value9 = (value7 + value8);
            int value10 = Math.round(value9);
            array3[1] = value10;
            android.view.View view3 = this.mViewInHierarchy;
            int value11 = androidx.transition.R.id.transition_position;
            int[] array4 = this.mTransitionPosition;
            view3.setTag(value11, (Object) array4);
            return;
        }
        int[] array5 = new int[2];
        this.mTransitionPosition = array5;
        int[] array6 = this.mTransitionPosition;
        int value12 = this.mStartX;
        float value13 = (float) value12;
        android.view.View view4 = this.mMovingView;
        float value14 = view4.getTranslationX();
        float value15 = (value13 + value14);
        int value16 = Math.round(value15);
        array6[0] = value16;
        int[] array7 = this.mTransitionPosition;
        int value17 = this.mStartY;
        float value18 = (float) value17;
        android.view.View view5 = this.mMovingView;
        float value19 = view5.getTranslationY();
        float value20 = (value18 + value19);
        int value21 = Math.round(value20);
        array7[1] = value21;
        android.view.View view6 = this.mViewInHierarchy;
        int value22 = androidx.transition.R.id.transition_position;
        int[] array8 = this.mTransitionPosition;
        view6.setTag(value22, (Object) array8);
    }

    public void onAnimationPause(android.animation.Animator animator) {
        android.view.View view = this.mMovingView;
        float value = view.getTranslationX();
        this.mPausedX = value;
        android.view.View view2 = this.mMovingView;
        float value2 = view2.getTranslationY();
        this.mPausedY = value2;
        android.view.View view3 = this.mMovingView;
        float value3 = this.mTerminalX;
        view3.setTranslationX(value3);
        android.view.View view4 = this.mMovingView;
        float value4 = this.mTerminalY;
        view4.setTranslationY(value4);
    }

    public void onAnimationResume(android.animation.Animator animator) {
        android.view.View view = this.mMovingView;
        float value = this.mPausedX;
        view.setTranslationX(value);
        android.view.View view2 = this.mMovingView;
        float value2 = this.mPausedY;
        view2.setTranslationY(value2);
    }

    public void onTransitionCancel(androidx.transition.Transition transition) {

    }

    public void onTransitionEnd(androidx.transition.Transition transition) {
        android.view.View view = this.mMovingView;
        float value = this.mTerminalX;
        view.setTranslationX(value);
        android.view.View view2 = this.mMovingView;
        float value2 = this.mTerminalY;
        view2.setTranslationY(value2);
        transition.removeListener((androidx.transition.Transition$TransitionListener) this);
    }

    public void onTransitionPause(androidx.transition.Transition transition) {

    }

    public void onTransitionResume(androidx.transition.Transition transition) {

    }

    public void onTransitionStart(androidx.transition.Transition transition) {

    }
}
