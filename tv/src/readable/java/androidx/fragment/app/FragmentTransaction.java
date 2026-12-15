package androidx.fragment.app;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentTransaction$Op;
import androidx.fragment.app.strictmode.FragmentStrictMode;
import androidx.lifecycle.Lifecycle$State;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

public abstract class FragmentTransaction {
    static final int OP_ADD = 1;
    static final int OP_ATTACH = 7;
    static final int OP_DETACH = 6;
    static final int OP_HIDE = 4;
    static final int OP_NULL = 0;
    static final int OP_REMOVE = 3;
    static final int OP_REPLACE = 2;
    static final int OP_SET_MAX_LIFECYCLE = 10;
    static final int OP_SET_PRIMARY_NAV = 8;
    static final int OP_SHOW = 5;
    static final int OP_UNSET_PRIMARY_NAV = 9;
    public static final int TRANSIT_ENTER_MASK = 4096;
    public static final int TRANSIT_EXIT_MASK = 8192;
    public static final int TRANSIT_FRAGMENT_CLOSE = 8194;
    public static final int TRANSIT_FRAGMENT_FADE = 4099;
    public static final int TRANSIT_FRAGMENT_MATCH_ACTIVITY_CLOSE = 8197;
    public static final int TRANSIT_FRAGMENT_MATCH_ACTIVITY_OPEN = 4100;
    public static final int TRANSIT_FRAGMENT_OPEN = 4097;
    public static final int TRANSIT_NONE = 0;
    public static final int TRANSIT_UNSET = -1;
    boolean mAddToBackStack;
    boolean mAllowAddToBackStack;
    int mBreadCrumbShortTitleRes;
    CharSequence mBreadCrumbShortTitleText;
    int mBreadCrumbTitleRes;
    CharSequence mBreadCrumbTitleText;
    private final ClassLoader mClassLoader;
    ArrayList mCommitRunnables;
    int mEnterAnim;
    int mExitAnim;
    private final FragmentFactory mFragmentFactory;
    String mName;
    ArrayList mOps = new ArrayList();
    int mPopEnterAnim;
    int mPopExitAnim;
    boolean mReorderingAllowed;
    ArrayList mSharedElementSourceNames;
    ArrayList mSharedElementTargetNames;
    int mTransition;

    public FragmentTransaction() {
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = null;
        this.mClassLoader = null;
    }

    public FragmentTransaction(FragmentFactory mFragmentFactory, ClassLoader mClassLoader) {
        this.mAllowAddToBackStack = true;
        this.mReorderingAllowed = false;
        this.mFragmentFactory = mFragmentFactory;
        this.mClassLoader = mClassLoader;
    }

    public FragmentTransaction(FragmentFactory fragmentFactory, ClassLoader classLoader, FragmentTransaction fragmentTransaction) {
        this(fragmentFactory, classLoader);

        for (Object elementOfvar4 : fragmentTransaction.mOps) {
            FragmentTransaction$Op value = (FragmentTransaction$Op) elementOfvar4;
            this.mOps.add(new FragmentTransaction$Op(value));
        }

        this.mEnterAnim = fragmentTransaction.mEnterAnim;
        this.mExitAnim = fragmentTransaction.mExitAnim;
        this.mPopEnterAnim = fragmentTransaction.mPopEnterAnim;
        this.mPopExitAnim = fragmentTransaction.mPopExitAnim;
        this.mTransition = fragmentTransaction.mTransition;
        this.mAddToBackStack = fragmentTransaction.mAddToBackStack;
        this.mAllowAddToBackStack = fragmentTransaction.mAllowAddToBackStack;
        this.mName = fragmentTransaction.mName;
        this.mBreadCrumbShortTitleRes = fragmentTransaction.mBreadCrumbShortTitleRes;
        this.mBreadCrumbShortTitleText = fragmentTransaction.mBreadCrumbShortTitleText;
        this.mBreadCrumbTitleRes = fragmentTransaction.mBreadCrumbTitleRes;
        this.mBreadCrumbTitleText = fragmentTransaction.mBreadCrumbTitleText;
        if (fragmentTransaction.mSharedElementSourceNames != null) {
            ArrayList arrayList = new ArrayList();
            this.mSharedElementSourceNames = arrayList;
            arrayList.addAll(fragmentTransaction.mSharedElementSourceNames);
        }

        if (fragmentTransaction.mSharedElementTargetNames != null) {
            ArrayList arrayList2 = new ArrayList();
            this.mSharedElementTargetNames = arrayList2;
            arrayList2.addAll(fragmentTransaction.mSharedElementTargetNames);
        }

        this.mReorderingAllowed = fragmentTransaction.mReorderingAllowed;
    }

    private Fragment createFragment(Class type, Bundle bundle) {
        FragmentFactory mFragmentFactory = this.mFragmentFactory;
        if (mFragmentFactory != null) {
            ClassLoader mClassLoader = this.mClassLoader;
            if (mClassLoader != null) {
                Fragment fragment = mFragmentFactory.instantiate(mClassLoader, type.getName());
                if (bundle != null) {
                    fragment.setArguments(bundle);
                }

                return fragment;
            } else {
                throw new IllegalStateException("The FragmentManager must be attached to itshost to create a Fragment");
            }
        } else {
            throw new IllegalStateException("Creating a Fragment requires that this FragmentTransaction was built with FragmentManager.beginTransaction()");
        }
    }

    public FragmentTransaction add(int number, Fragment fragment) {
        this.doAddOp(number, fragment, null, 1);
        return this;
    }

    public FragmentTransaction add(int number, Fragment fragment, String text) {
        this.doAddOp(number, fragment, text, 1);
        return this;
    }

    public final FragmentTransaction add(int number, Class type, Bundle bundle) {
        return this.add(number, this.createFragment(type, bundle));
    }

    public final FragmentTransaction add(int number, Class type, Bundle bundle, String text) {
        return this.add(number, this.createFragment(type, bundle), text);
    }

    public FragmentTransaction add(ViewGroup viewGroup, Fragment fragment, String text) {
        fragment.mContainer = viewGroup;
        return this.add(viewGroup.getId(), fragment, text);
    }

    public FragmentTransaction add(Fragment fragment, String text) {
        this.doAddOp(0, fragment, text, 1);
        return this;
    }

    public final FragmentTransaction add(Class type, Bundle bundle, String text) {
        return this.add(this.createFragment(type, bundle), text);
    }

    public void addOp(FragmentTransaction$Op value) {
        this.mOps.add(value);
        value.mEnterAnim = this.mEnterAnim;
        value.mExitAnim = this.mExitAnim;
        value.mPopEnterAnim = this.mPopEnterAnim;
        value.mPopExitAnim = this.mPopExitAnim;
    }

    public FragmentTransaction addSharedElement(View view, String text) {
        if (FragmentTransition.supportsTransition()) {
            String transitionName = ViewCompat.getTransitionName(view);
            if (transitionName == null) {
                throw new IllegalArgumentException("Unique transitionNames are required for all sharedElements");
            }

            if (this.mSharedElementSourceNames == null) {
                this.mSharedElementSourceNames = new ArrayList();
                this.mSharedElementTargetNames = new ArrayList();
            } else {
                if (this.mSharedElementTargetNames.contains(text)) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("A shared element with the target name '");
                    builder.append(text);
                    builder.append("' has already been added to the transaction.");
                    throw new IllegalArgumentException(builder.toString());
                }

                if (this.mSharedElementSourceNames.contains(transitionName)) {
                    StringBuilder builder2 = new StringBuilder();
                    builder2.append("A shared element with the source name '");
                    builder2.append(transitionName);
                    builder2.append("' has already been added to the transaction.");
                    throw new IllegalArgumentException(builder2.toString());
                }
            }

            this.mSharedElementSourceNames.add(transitionName);
            this.mSharedElementTargetNames.add(text);
        }

        return this;
    }

    public FragmentTransaction addToBackStack(String mName) {
        if (this.mAllowAddToBackStack) {
            this.mAddToBackStack = true;
            this.mName = mName;
            return this;
        } else {
            throw new IllegalStateException("This FragmentTransaction is not allowed to be added to the back stack.");
        }
    }

    public FragmentTransaction attach(Fragment fragment) {
        this.addOp(new FragmentTransaction$Op(7, fragment));
        return this;
    }

    public abstract int commit();

    public abstract int commitAllowingStateLoss();

    public abstract void commitNow();

    public abstract void commitNowAllowingStateLoss();

    public FragmentTransaction detach(Fragment fragment) {
        this.addOp(new FragmentTransaction$Op(6, fragment));
        return this;
    }

    public FragmentTransaction disallowAddToBackStack() {
        if (!this.mAddToBackStack) {
            this.mAllowAddToBackStack = false;
            return this;
        } else {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
    }

    public void doAddOp(int number, Fragment fragment, String text, int number2) {
        String text2 = fragment.mPreviousWho;
        if (text2 != null) {
            FragmentStrictMode.onFragmentReuse(fragment, text2);
        }

        Class type = fragment.getClass();
        int modifiers = type.getModifiers();
        if (!type.isAnonymousClass() && Modifier.isPublic(modifiers) && (!type.isMemberClass() || Modifier.isStatic(modifiers))) {
            if (text != null) {
                text2 = fragment.mTag;
                if (text2 != null && !text.equals(text2)) {
                    StringBuilder builder = new StringBuilder();
                    builder.append("Can't change tag of fragment ");
                    builder.append(fragment);
                    builder.append(": was ");
                    builder.append(fragment.mTag);
                    builder.append(" now ");
                    builder.append(text);
                    throw new IllegalStateException(builder.toString());
                }

                fragment.mTag = text;
            }

            if (number != 0) {
                if (number == -1) {
                    StringBuilder builder2 = new StringBuilder();
                    builder2.append("Can't add fragment ");
                    builder2.append(fragment);
                    builder2.append(" with tag ");
                    builder2.append(text);
                    builder2.append(" to container view with no id");
                    throw new IllegalArgumentException(builder2.toString());
                }

                modifiers = fragment.mFragmentId;
                if (modifiers != 0 && modifiers != number) {
                    StringBuilder builder3 = new StringBuilder();
                    builder3.append("Can't change container ID of fragment ");
                    builder3.append(fragment);
                    builder3.append(": was ");
                    builder3.append(fragment.mFragmentId);
                    builder3.append(" now ");
                    builder3.append(number);
                    throw new IllegalStateException(builder3.toString());
                }

                fragment.mFragmentId = number;
                fragment.mContainerId = number;
            }

            this.addOp(new FragmentTransaction$Op(number2, fragment));
        } else {
            StringBuilder builder4 = new StringBuilder();
            builder4.append("Fragment ");
            builder4.append(type.getCanonicalName());
            builder4.append(" must be a public static class to be  properly recreated from instance state.");
            throw new IllegalStateException(builder4.toString());
        }
    }

    public FragmentTransaction hide(Fragment fragment) {
        this.addOp(new FragmentTransaction$Op(4, fragment));
        return this;
    }

    public boolean isAddToBackStackAllowed() {
        return this.mAllowAddToBackStack;
    }

    public boolean isEmpty() {
        return this.mOps.isEmpty();
    }

    public FragmentTransaction remove(Fragment fragment) {
        this.addOp(new FragmentTransaction$Op(3, fragment));
        return this;
    }

    public FragmentTransaction replace(int number, Fragment fragment) {
        return this.replace(number, fragment, null);
    }

    public FragmentTransaction replace(int number, Fragment fragment, String text) {
        if (number != 0) {
            this.doAddOp(number, fragment, text, 2);
            return this;
        } else {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
    }

    public final FragmentTransaction replace(int number, Class type, Bundle bundle) {
        return this.replace(number, type, bundle, null);
    }

    public final FragmentTransaction replace(int number, Class type, Bundle bundle, String text) {
        return this.replace(number, this.createFragment(type, bundle), text);
    }

    public FragmentTransaction runOnCommit(Runnable runnable) {
        this.disallowAddToBackStack();
        if (this.mCommitRunnables == null) {
            this.mCommitRunnables = new ArrayList();
        }

        this.mCommitRunnables.add(runnable);
        return this;
    }

    public FragmentTransaction setAllowOptimization(boolean flag) {
        return this.setReorderingAllowed(flag);
    }

    public FragmentTransaction setBreadCrumbShortTitle(int mBreadCrumbShortTitleRes) {
        this.mBreadCrumbShortTitleRes = mBreadCrumbShortTitleRes;
        this.mBreadCrumbShortTitleText = null;
        return this;
    }

    public FragmentTransaction setBreadCrumbShortTitle(CharSequence mBreadCrumbShortTitleText) {
        this.mBreadCrumbShortTitleRes = 0;
        this.mBreadCrumbShortTitleText = mBreadCrumbShortTitleText;
        return this;
    }

    public FragmentTransaction setBreadCrumbTitle(int mBreadCrumbTitleRes) {
        this.mBreadCrumbTitleRes = mBreadCrumbTitleRes;
        this.mBreadCrumbTitleText = null;
        return this;
    }

    public FragmentTransaction setBreadCrumbTitle(CharSequence mBreadCrumbTitleText) {
        this.mBreadCrumbTitleRes = 0;
        this.mBreadCrumbTitleText = mBreadCrumbTitleText;
        return this;
    }

    public FragmentTransaction setCustomAnimations(int number, int number2) {
        return this.setCustomAnimations(number, number2, 0, 0);
    }

    public FragmentTransaction setCustomAnimations(int mEnterAnim, int mExitAnim, int mPopEnterAnim, int mPopExitAnim) {
        this.mEnterAnim = mEnterAnim;
        this.mExitAnim = mExitAnim;
        this.mPopEnterAnim = mPopEnterAnim;
        this.mPopExitAnim = mPopExitAnim;
        return this;
    }

    public FragmentTransaction setMaxLifecycle(Fragment fragment, Lifecycle$State state) {
        this.addOp(new FragmentTransaction$Op(10, fragment, state));
        return this;
    }

    public FragmentTransaction setPrimaryNavigationFragment(Fragment fragment) {
        this.addOp(new FragmentTransaction$Op(8, fragment));
        return this;
    }

    public FragmentTransaction setReorderingAllowed(boolean mReorderingAllowed) {
        this.mReorderingAllowed = mReorderingAllowed;
        return this;
    }

    public FragmentTransaction setTransition(int mTransition) {
        this.mTransition = mTransition;
        return this;
    }

    public FragmentTransaction setTransitionStyle(int number) {
        return this;
    }

    public FragmentTransaction show(Fragment fragment) {
        this.addOp(new FragmentTransaction$Op(5, fragment));
        return this;
    }
}
