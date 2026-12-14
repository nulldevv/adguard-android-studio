package androidx.constraintlayout.motion.widget;

/** R8$$SyntheticClass */
public final class a implements Runnable {
    public final androidx.constraintlayout.motion.widget.ViewTransition e;
    public final android.view.View[] i;

    public a(androidx.constraintlayout.motion.widget.ViewTransition viewTransition, android.view.View[] array) {
        this.e = viewTransition;
        this.i = array;
    }

    public final void run() {
        androidx.constraintlayout.motion.widget.ViewTransition viewTransition = this.e;
        android.view.View[] array = this.i;
        androidx.constraintlayout.motion.widget.ViewTransition.a(viewTransition, array);
    }
}
