package androidx.core.view;

/** ViewStructureCompat.java */
public class ViewStructureCompat {
    private final Object mWrappedObj;

    private ViewStructureCompat(android.view.ViewStructure viewStructure) {
        this.mWrappedObj = viewStructure;
    }

    public static androidx.core.view.ViewStructureCompat toViewStructureCompat(android.view.ViewStructure viewStructure) {
        return new androidx.core.view.ViewStructureCompat(viewStructure);
    }

    public void setClassName(String text) {
        Object object = this.mWrappedObj;
        android.view.ViewStructure viewStructure = (android.view.ViewStructure) object;
        androidx.core.view.ViewStructureCompat$Api23Impl.setClassName(viewStructure, text);
    }

    public void setContentDescription(CharSequence charSequence) {
        Object object = this.mWrappedObj;
        android.view.ViewStructure viewStructure = (android.view.ViewStructure) object;
        androidx.core.view.ViewStructureCompat$Api23Impl.setContentDescription(viewStructure, charSequence);
    }

    public void setDimens(int value, int value2, int value3, int value4, int value5, int value6) {
        Object object = this.mWrappedObj;
        android.view.ViewStructure viewStructure = (android.view.ViewStructure) object;
        androidx.core.view.ViewStructureCompat$Api23Impl.setDimens(viewStructure, value, value2, value3, value4, value5, value6);
    }

    public void setText(CharSequence charSequence) {
        Object object = this.mWrappedObj;
        android.view.ViewStructure viewStructure = (android.view.ViewStructure) object;
        androidx.core.view.ViewStructureCompat$Api23Impl.setText(viewStructure, charSequence);
    }

    public android.view.ViewStructure toViewStructure() {
        Object object = this.mWrappedObj;
        return (android.view.ViewStructure) object;
    }
}
