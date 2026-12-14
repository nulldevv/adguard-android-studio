package androidx.fragment.app;

/** R8$$SyntheticClass */
public final class d implements Runnable {
    public final androidx.fragment.app.SpecialEffectsController$Operation e;
    public final androidx.fragment.app.SpecialEffectsController$Operation i;
    public final boolean j;
    public final androidx.collection.ArrayMap k;

    public d(androidx.fragment.app.SpecialEffectsController$Operation operation, androidx.fragment.app.SpecialEffectsController$Operation operation2, boolean flag, androidx.collection.ArrayMap arrayMap) {
        this.e = operation;
        this.i = operation2;
        this.j = flag;
        this.k = arrayMap;
    }

    public final void run() {
        androidx.fragment.app.SpecialEffectsController$Operation operation = this.e;
        androidx.fragment.app.SpecialEffectsController$Operation operation2 = this.i;
        boolean flag = this.j;
        androidx.collection.ArrayMap arrayMap = this.k;
        androidx.fragment.app.DefaultSpecialEffectsController.d(operation, operation2, flag, arrayMap);
    }
}
