package androidx.appcompat.widget;

import android.os.Build.VERSION;
import android.widget.AutoCompleteTextView;
import java.lang.reflect.Method;

/** SearchView.java */
class SearchView$PreQAutoCompleteTextViewReflector {
    private Method mDoAfterTextChanged;
    private Method mDoBeforeTextChanged = null;
    private Method mEnsureImeVisible;

    public SearchView$PreQAutoCompleteTextViewReflector() {
        this.mDoAfterTextChanged = null;
        this.mEnsureImeVisible = null;
        preApi29Check();

        try {
            Method declaredMethod = AutoCompleteTextView.class.getDeclaredMethod("doBeforeTextChanged", null);
            this.mDoBeforeTextChanged = declaredMethod;
            declaredMethod.setAccessible(true);
        } catch (NoSuchMethodException noSuchMethodException) {
        }

        try {
            Method declaredMethod2 = AutoCompleteTextView.class.getDeclaredMethod("doAfterTextChanged", null);
            this.mDoAfterTextChanged = declaredMethod2;
            declaredMethod2.setAccessible(true);
        } catch (NoSuchMethodException noSuchMethodException2) {
        }

        try {
            Method method = AutoCompleteTextView.class.getMethod("ensureImeVisible", boolean.class);
            this.mEnsureImeVisible = method;
            method.setAccessible(true);
        } catch (NoSuchMethodException noSuchMethodException3) {
        }
    }

    private static void preApi29Check() {
        if (VERSION.SDK_INT >= 29) {
            throw new UnsupportedClassVersionError("This function can only be used for API Level < 29.");
        }
    }

    public void doAfterTextChanged(AutoCompleteTextView autoCompleteTextView) {
        preApi29Check();
        Method mDoAfterTextChanged = this.mDoAfterTextChanged;
        if (mDoAfterTextChanged != null) {
            try {
                mDoAfterTextChanged.invoke(autoCompleteTextView, null);
            } catch (Exception error) {
            }
        }
    }

    public void doBeforeTextChanged(AutoCompleteTextView autoCompleteTextView) {
        preApi29Check();
        Method mDoBeforeTextChanged = this.mDoBeforeTextChanged;
        if (mDoBeforeTextChanged != null) {
            try {
                mDoBeforeTextChanged.invoke(autoCompleteTextView, null);
            } catch (Exception error) {
            }
        }
    }

    public void ensureImeVisible(AutoCompleteTextView autoCompleteTextView) {
        preApi29Check();
        Method mEnsureImeVisible = this.mEnsureImeVisible;
        if (mEnsureImeVisible != null) {
            try {
                mEnsureImeVisible.invoke(autoCompleteTextView, Boolean.TRUE);
            } catch (Exception error) {
            }
        }
    }
}
