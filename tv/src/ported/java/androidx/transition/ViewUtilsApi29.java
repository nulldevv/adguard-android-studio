package androidx.transition;

/** ViewUtilsApi29.java */
class ViewUtilsApi29 extends androidx.transition.ViewUtilsApi23 {
    public ViewUtilsApi29() {
        super();
    }

    public float getTransitionAlpha(android.view.View view) {
        return androidx.transition.g.a(view);
    }

    public void setAnimationMatrix(android.view.View view, android.graphics.Matrix matrix) {
        androidx.transition.h.a(view, matrix);
    }

    public void setLeftTopRightBottom(android.view.View view, int value, int value2, int value3, int value4) {
        androidx.transition.k.a(view, value, value2, value3, value4);
    }

    public void setTransitionAlpha(android.view.View view, float value) {
        androidx.transition.f.a(view, value);
    }

    public void setTransitionVisibility(android.view.View view, int value) {
        androidx.transition.l.a(view, value);
    }

    public void transformMatrixToGlobal(android.view.View view, android.graphics.Matrix matrix) {
        androidx.transition.i.a(view, matrix);
    }

    public void transformMatrixToLocal(android.view.View view, android.graphics.Matrix matrix) {
        androidx.transition.j.a(view, matrix);
    }
}
