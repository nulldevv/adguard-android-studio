package lowered.q5;

/** q5.a */
public final class a {
    /** Landroid/graphics/drawable/Drawable; */
    public Object e;
    /** Landroid/widget/ImageView; */
    public Object i;
    public int j;
    /** Landroid/widget/EditText; */
    public Object k;

    /** <init>(Landroid/graphics/drawable/Drawable;Landroid/widget/ImageView;ILandroid/widget/EditText;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        o0 = "endIconView";
        api.kotlin.jvm.internal.p.g(arg2, o0);
        o0 = "editTextView";
        api.kotlin.jvm.internal.p.g(arg4, o0);
        ((api.java.lang.Object) self).$init();
        ((api.q5.a) self).e = arg1;
        ((api.q5.a) self).i = arg2;
        ((api.q5.a) self).j = arg3;
        ((api.q5.a) self).k = arg4;
        return;
    }

    /** a(Ljava/lang/CharSequence;)I */
    public static int a(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 5; continue; }
                case 1:
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA1 != 0) { block = 3; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    arg1 = ((api.q5.a) self).k;
                    iA1 = ((api.android.view.View) arg1).hasFocus();
                    if (iA1 == 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    block = 6; continue;
                case 5:
                    iA1 = 8;
                case 6:
                    return iA1;
            }
        }
    }

    /** afterTextChanged(Landroid/text/Editable;)V */
    public static void afterTextChanged(Object self, Object arg1) throws Throwable {
        return;
    }

    /** beforeTextChanged(Ljava/lang/CharSequence;III)V */
    public static void beforeTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        return;
    }

    /** onFocusChange(Landroid/view/View;Z)V */
    public static void onFocusChange(Object self, Object arg1, int arg2) throws Throwable {
        Object oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.q5.a) self).e;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    iA1 = ((api.q5.a) self).j;
                    arg2 = 2;
                    if (iA1 != arg2) { block = 4; continue; }
                case 3:
                    arg1 = ((api.q5.a) self).i;
                    oA2 = ((api.q5.a) self).k;
                    oA2 = ((api.android.widget.EditText) oA2).getText();
                    arg2 = ((api.q5.a) self).a(oA2);
                    ((api.android.widget.ImageView) arg1).setVisibility(arg2);
                case 4:
                    return;
            }
        }
    }

    /** onTextChanged(Ljava/lang/CharSequence;III)V */
    public static void onTextChanged(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = ((api.q5.a) self).e;
                    if (oA2 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    oA2 = ((api.q5.a) self).i;
                    arg3 = ((api.q5.a) self).j;
                    arg4 = -1;
                    i0 = 0;
                    o0 = null;
                    if (arg3 == arg4) { block = 11; continue; }
                case 3:
                    arg4 = 8;
                    if (arg3 == 0) { block = 6; continue; }
                case 4:
                    i1 = 1;
                    if (arg3 == i1) { block = 8; continue; }
                case 5:
                    i0 = 2;
                    if (arg3 == i0) { block = 7; continue; }
                case 6:
                    i0 = arg4;
                    block = 11; continue;
                case 7:
                    i0 = ((api.q5.a) self).a(arg1);
                    block = 11; continue;
                case 8:
                    if (arg1 == null) { block = 6; continue; }
                case 9:
                    iA1 = ((api.java.lang.CharSequence) arg1).length();
                    if (iA1 != 0) { block = 11; continue; }
                case 10:
                    block = 6; continue;
                case 11:
                    ((api.android.widget.ImageView) oA2).setVisibility(i0);
                    return;
            }
        }
    }
}
