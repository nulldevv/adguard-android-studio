package androidx.fragment.app;

/** FragmentTransitionCompat21.java */
class FragmentTransitionCompat21$3 implements android.transition.Transition.TransitionListener {
    final androidx.fragment.app.FragmentTransitionCompat21 this$0;
    final Object val$enterTransition;
    final java.util.ArrayList val$enteringViews;
    final Object val$exitTransition;
    final java.util.ArrayList val$exitingViews;
    final Object val$sharedElementTransition;
    final java.util.ArrayList val$sharedElementsIn;

    public FragmentTransitionCompat21$3(androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat21, Object object, java.util.ArrayList arrayList, Object object2, java.util.ArrayList arrayList2, Object object3, java.util.ArrayList arrayList3) {
        this.this$0 = fragmentTransitionCompat21;
        this.val$enterTransition = object;
        this.val$enteringViews = arrayList;
        this.val$exitTransition = object2;
        this.val$exitingViews = arrayList2;
        this.val$sharedElementTransition = object3;
        this.val$sharedElementsIn = arrayList3;
    }

    public void onTransitionCancel(android.transition.Transition transition) {

    }

    public void onTransitionEnd(android.transition.Transition transition) {
        transition.removeListener((android.transition.Transition.TransitionListener) this);
    }

    public void onTransitionPause(android.transition.Transition transition) {

    }

    public void onTransitionResume(android.transition.Transition transition) {

    }

    public void onTransitionStart(android.transition.Transition transition) {
        Object object = this.val$enterTransition;
        if (object == null) {
            Object object2 = this.val$exitTransition;
            if (object2 == null) {
                Object object3 = this.val$sharedElementTransition;
                if (object3 == null) {
                    return;
                }
                androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat21 = this.this$0;
                java.util.ArrayList arrayList = this.val$sharedElementsIn;
                fragmentTransitionCompat21.replaceTargets(object3, arrayList, (java.util.ArrayList) null);
                return;
            }
            androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat212 = this.this$0;
            java.util.ArrayList arrayList2 = this.val$exitingViews;
            fragmentTransitionCompat212.replaceTargets(object2, arrayList2, (java.util.ArrayList) null);
            Object object4 = this.val$sharedElementTransition;
            if (object4 == null) {
                return;
            }
            androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat213 = this.this$0;
            java.util.ArrayList arrayList3 = this.val$sharedElementsIn;
            fragmentTransitionCompat213.replaceTargets(object4, arrayList3, (java.util.ArrayList) null);
            return;
        }
        androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat214 = this.this$0;
        java.util.ArrayList arrayList4 = this.val$enteringViews;
        fragmentTransitionCompat214.replaceTargets(object, arrayList4, (java.util.ArrayList) null);
        Object object5 = this.val$exitTransition;
        if (object5 == null) {
            Object object6 = this.val$sharedElementTransition;
            if (object6 == null) {
                return;
            }
            androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat215 = this.this$0;
            java.util.ArrayList arrayList5 = this.val$sharedElementsIn;
            fragmentTransitionCompat215.replaceTargets(object6, arrayList5, (java.util.ArrayList) null);
            return;
        }
        androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat216 = this.this$0;
        java.util.ArrayList arrayList6 = this.val$exitingViews;
        fragmentTransitionCompat216.replaceTargets(object5, arrayList6, (java.util.ArrayList) null);
        Object object7 = this.val$sharedElementTransition;
        if (object7 == null) {
            return;
        }
        androidx.fragment.app.FragmentTransitionCompat21 fragmentTransitionCompat217 = this.this$0;
        java.util.ArrayList arrayList7 = this.val$sharedElementsIn;
        fragmentTransitionCompat217.replaceTargets(object7, arrayList7, (java.util.ArrayList) null);
    }
}
