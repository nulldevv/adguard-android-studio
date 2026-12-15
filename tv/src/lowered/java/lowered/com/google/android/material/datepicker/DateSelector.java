package lowered.com.google.android.material.datepicker;

/** DateSelector.java (com.google.android.material.datepicker.DateSelector) */
public abstract class DateSelector {

    /** getDefaultThemeResId(Landroid/content/Context;)I */
    public abstract int getDefaultThemeResId(Object arg1);

    /** getDefaultTitleResId()I */
    public abstract int getDefaultTitleResId();

    /** getError()Ljava/lang/String; */
    public abstract String getError();

    /** getSelectedDays()Ljava/util/Collection; */
    public abstract Object getSelectedDays();

    /** getSelectedRanges()Ljava/util/Collection; */
    public abstract Object getSelectedRanges();

    /** getSelection()Ljava/lang/Object; */
    public abstract Object getSelection();

    /** getSelectionContentDescription(Landroid/content/Context;)Ljava/lang/String; */
    public abstract String getSelectionContentDescription(Object arg1);

    /** getSelectionDisplayString(Landroid/content/Context;)Ljava/lang/String; */
    public abstract String getSelectionDisplayString(Object arg1);

    /** isSelectionComplete()Z */
    public abstract boolean isSelectionComplete();

    /** onCreateTextInputView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;Lcom/google/android/material/datepicker/CalendarConstraints;Lcom/google/android/material/datepicker/OnSelectionChangedListener;)Landroid/view/View; */
    public abstract Object onCreateTextInputView(Object arg1, Object arg2, Object arg3, Object arg4, Object arg5);

    /** select(J)V */
    public abstract void select(long arg1);

    /** setSelection(Ljava/lang/Object;)V */
    public abstract void setSelection(Object arg1);

    /** setTextInputFormat(Ljava/text/SimpleDateFormat;)V */
    public abstract void setTextInputFormat(Object arg1);

    /** d([Landroid/widget/EditText;Landroid/view/View;Z)V */
    public static void d(Object arg1, Object arg2, int arg3) throws Throwable {
        api.com.google.android.material.datepicker.DateSelector.lambda$showKeyboardWithAutoHideBehavior$0(arg1, arg2, arg3);
        return;
    }

    /** lambda$showKeyboardWithAutoHideBehavior$0([Landroid/widget/EditText;Landroid/view/View;Z)V */
    public static void lambda$showKeyboardWithAutoHideBehavior$0(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg3 = java.lang.reflect.Array.getLength(arg1);
                    i0 = 0;
                    o0 = null;
                case 1:
                    if (i0 >= arg3) { block = 5; continue; }
                case 2:
                    o1 = ((Object[]) arg1)[i0];
                    i1 = ((api.android.view.View) o1).hasFocus();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    return;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    api.com.google.android.material.internal.ViewUtils.hideKeyboard(arg2);
                    return;
            }
        }
    }

    /** showKeyboardWithAutoHideBehavior([Landroid/widget/EditText;)V */
    public static void showKeyboardWithAutoHideBehavior(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.com.google.android.material.datepicker.c.$allocate();
                    ((api.com.google.android.material.datepicker.c) o0).$init(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 3:
                    if (i3 >= i1) { block = 5; continue; }
                case 4:
                    o4 = ((Object[]) arg1)[i3];
                    ((api.android.view.View) o4).setOnFocusChangeListener(o0);
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    arg1 = ((Object[]) arg1)[i2];
                    api.com.google.android.material.internal.ViewUtils.requestFocusAndShowKeyboard(arg1);
                    return;
            }
        }
    }
}
