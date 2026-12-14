package lowered.com.google.android.material.textfield;

/** com.google.android.material.textfield.EndCompoundLayout$1 */
public final class EndCompoundLayout$1 {
    /** Lcom/google/android/material/textfield/EndCompoundLayout; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/textfield/EndCompoundLayout;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.com.google.android.material.textfield.EndCompoundLayout$1) self).this$0 = arg1;
        ((api.com.google.android.material.internal.TextWatcherAdapter) self).$init();
        return;
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout$1) self).this$0;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconDelegate();
        ((api.com.google.android.material.textfield.EndIconDelegate) o0).afterEditTextChanged(arg1);
        return;
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout$1) self).this$0;
        o0 = ((api.com.google.android.material.textfield.EndCompoundLayout) o0).getEndIconDelegate();
        ((api.com.google.android.material.textfield.EndIconDelegate) o0).beforeEditTextChanged(arg1, arg2, arg3, arg4);
        return;
    }
}
