package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class f implements Runnable {
    public final java.util.ArrayList e;

    public f(java.util.ArrayList arrayList) {
        this.e = arrayList;
    }

    public final void run() {
        java.util.ArrayList arrayList = this.e;
        androidx.fragment.app.DefaultSpecialEffectsController.g(arrayList);
    }
}
