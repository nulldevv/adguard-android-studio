package androidx.transition;

/** GhostView.java */
interface GhostView {
    void reserveEndViewTransition(android.view.ViewGroup viewGroup, android.view.View view);

    void setVisibility(int value);
}
