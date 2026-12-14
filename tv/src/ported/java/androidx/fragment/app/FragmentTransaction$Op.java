package androidx.fragment.app;

/** FragmentTransaction.java */
final class FragmentTransaction$Op {
    int mCmd;
    androidx.lifecycle.Lifecycle$State mCurrentMaxState;
    int mEnterAnim;
    int mExitAnim;
    androidx.fragment.app.Fragment mFragment;
    boolean mFromExpandedOp;
    androidx.lifecycle.Lifecycle$State mOldMaxState;
    int mPopEnterAnim;
    int mPopExitAnim;

    public FragmentTransaction$Op() {}

    public FragmentTransaction$Op(int value, androidx.fragment.app.Fragment fragment) {
        this.mCmd = value;
        this.mFragment = fragment;
        this.mFromExpandedOp = false;
        androidx.lifecycle.Lifecycle$State state = androidx.lifecycle.Lifecycle$State.RESUMED;
        this.mOldMaxState = state;
        this.mCurrentMaxState = state;
    }

    public FragmentTransaction$Op(int value, androidx.fragment.app.Fragment fragment, androidx.lifecycle.Lifecycle$State state) {
        this.mCmd = value;
        this.mFragment = fragment;
        this.mFromExpandedOp = false;
        androidx.lifecycle.Lifecycle$State state2 = fragment.mMaxState;
        this.mOldMaxState = state2;
        this.mCurrentMaxState = state;
    }

    public FragmentTransaction$Op(int value, androidx.fragment.app.Fragment fragment, boolean flag) {
        this.mCmd = value;
        this.mFragment = fragment;
        this.mFromExpandedOp = flag;
        androidx.lifecycle.Lifecycle$State state = androidx.lifecycle.Lifecycle$State.RESUMED;
        this.mOldMaxState = state;
        this.mCurrentMaxState = state;
    }

    public FragmentTransaction$Op(androidx.fragment.app.FragmentTransaction$Op item) {
        int value = item.mCmd;
        this.mCmd = value;
        androidx.fragment.app.Fragment fragment = item.mFragment;
        this.mFragment = fragment;
        boolean flag = item.mFromExpandedOp;
        this.mFromExpandedOp = flag;
        int value2 = item.mEnterAnim;
        this.mEnterAnim = value2;
        int value3 = item.mExitAnim;
        this.mExitAnim = value3;
        int value4 = item.mPopEnterAnim;
        this.mPopEnterAnim = value4;
        int value5 = item.mPopExitAnim;
        this.mPopExitAnim = value5;
        androidx.lifecycle.Lifecycle$State state = item.mOldMaxState;
        this.mOldMaxState = state;
        androidx.lifecycle.Lifecycle$State state2 = item.mCurrentMaxState;
        this.mCurrentMaxState = state2;
    }
}
