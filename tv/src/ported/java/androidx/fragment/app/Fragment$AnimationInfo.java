package androidx.fragment.app;

/** Fragment.java */
class Fragment$AnimationInfo {
    Boolean mAllowEnterTransitionOverlap;
    Boolean mAllowReturnTransitionOverlap;
    android.view.View mAnimatingAway;
    int mEnterAnim;
    Object mEnterTransition;
    androidx.core.app.SharedElementCallback mEnterTransitionCallback;
    boolean mEnterTransitionPostponed;
    int mExitAnim;
    Object mExitTransition;
    androidx.core.app.SharedElementCallback mExitTransitionCallback;
    android.view.View mFocusedView;
    boolean mIsPop;
    int mNextTransition;
    int mPopEnterAnim;
    int mPopExitAnim;
    float mPostOnViewCreatedAlpha;
    Object mReenterTransition;
    Object mReturnTransition;
    Object mSharedElementEnterTransition;
    Object mSharedElementReturnTransition;
    java.util.ArrayList mSharedElementSourceNames;
    java.util.ArrayList mSharedElementTargetNames;

    public Fragment$AnimationInfo() {
        this.mEnterTransition = null;
        Object object = androidx.fragment.app.Fragment.USE_DEFAULT_TRANSITION;
        this.mReturnTransition = object;
        this.mExitTransition = null;
        this.mReenterTransition = object;
        this.mSharedElementEnterTransition = null;
        this.mSharedElementReturnTransition = object;
        this.mEnterTransitionCallback = null;
        this.mExitTransitionCallback = null;
        this.mPostOnViewCreatedAlpha = 1.0f;
        this.mFocusedView = null;
    }
}
