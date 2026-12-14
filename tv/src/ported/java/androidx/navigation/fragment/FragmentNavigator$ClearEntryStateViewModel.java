package androidx.navigation.fragment;

/** FragmentNavigator.kt */
public final class FragmentNavigator$ClearEntryStateViewModel extends androidx.lifecycle.ViewModel {
    public java.lang.ref.WeakReference completeTransition;

    public FragmentNavigator$ClearEntryStateViewModel() {
        super();
    }

    public final java.lang.ref.WeakReference getCompleteTransition() {
        java.lang.ref.WeakReference weakReference = this.completeTransition;
        if (weakReference == null) {
            kotlin.jvm.internal.p.w("completeTransition");
            return null;
        }
        return weakReference;
    }

    public void onCleared() {
        super.onCleared();
        java.lang.ref.WeakReference weakReference = this.getCompleteTransition();
        Object object = ((java.lang.ref.Reference) weakReference).get();
        B6.a item = (B6.a) object;
        if (item == null) {
            return;
        }
        item.invoke();
    }

    public final void setCompleteTransition(java.lang.ref.WeakReference weakReference) {
        kotlin.jvm.internal.p.f((Object) weakReference, "<set-?>");
        this.completeTransition = weakReference;
    }
}
