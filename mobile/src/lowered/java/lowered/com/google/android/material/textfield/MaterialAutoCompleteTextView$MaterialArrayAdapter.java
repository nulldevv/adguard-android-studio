package lowered.com.google.android.material.textfield;

/** MaterialAutoCompleteTextView.java (com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) */
public final class MaterialAutoCompleteTextView$MaterialArrayAdapter {
    /** Landroid/content/res/ColorStateList; */
    public Object pressedRippleColor;
    /** Landroid/content/res/ColorStateList; */
    public Object selectedItemRippleOverlaidColor;
    /** Lcom/google/android/material/textfield/MaterialAutoCompleteTextView; */
    public Object this$0;

    /** <init>(Lcom/google/android/material/textfield/MaterialAutoCompleteTextView;Landroid/content/Context;I[Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0 = arg1;
        ((api.android.widget.ArrayAdapter) self).$init(arg2, arg3, arg4);
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).updateSelectedItemColorStateList();
        return;
    }

    /** createItemSelectedColorStateList()Landroid/content/res/ColorStateList; */
    public static Object createItemSelectedColorStateList(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).hasSelectedColor();
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).hasSelectedRippleColor();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    i0 = 0x1010367;
                    i1 = -16842919;
                    o0 = new int[] {i0, i1};
                    i2 = 0x10100a1;
                    o1 = new int[] {i2, i1};
                    o2 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    o2 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$300(o2);
                    i3 = 0;
                    o3 = null;
                    i2 = ((api.android.content.res.ColorStateList) o2).getColorForState(o1, i3);
                    o4 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    o4 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$300(o4);
                    i4 = ((api.android.content.res.ColorStateList) o4).getColorForState(o0, i3);
                    o5 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    i5 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$200(o5);
                    i2 = api.com.google.android.material.color.MaterialColors.layer(i5, i2);
                    o5 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    i5 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$200(o5);
                    i4 = api.com.google.android.material.color.MaterialColors.layer(i5, i4);
                    o5 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    i5 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$200(o5);
                    o2 = new int[] {i2, i4, i5};
                    o3 = new int[i3];
                    o0 = new int[][] {(int[]) o1, (int[]) o0, (int[]) o3};
                    o1 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) o1).$init(o0, o2);
                    return o1;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getSelectedItemDrawable()Landroid/graphics/drawable/Drawable; */
    public static Object getSelectedItemDrawable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).hasSelectedColor();
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = api.android.graphics.drawable.ColorDrawable.$allocate();
                    o2 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    i2 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$200(o2);
                    ((api.android.graphics.drawable.ColorDrawable) o0).$init(i2);
                    o2 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).pressedRippleColor;
                    if (o2 == null) { block = 3; continue; }
                case 2:
                    o2 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).selectedItemRippleOverlaidColor;
                    api.androidx.core.graphics.drawable.DrawableCompat.setTintList(o0, o2);
                    o2 = api.android.graphics.drawable.RippleDrawable.$allocate();
                    o3 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).pressedRippleColor;
                    ((api.android.graphics.drawable.RippleDrawable) o2).$init(o3, o0, o1);
                    return o2;
                case 3:
                    return o0;
                case 4:
                    return o1;
            }
        }
    }

    /** hasSelectedColor()Z */
    public static int hasSelectedColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    i0 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$200(o0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasSelectedRippleColor()Z */
    public static int hasSelectedRippleColor(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    o0 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$300(o0);
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** sanitizeDropdownItemSelectedRippleColor()Landroid/content/res/ColorStateList; */
    public static Object sanitizeDropdownItemSelectedRippleColor(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).hasSelectedRippleColor();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return o0;
                case 2:
                    i0 = 0x10100a7;
                    o0 = new int[] {i0};
                    o1 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    o1 = api.com.google.android.material.textfield.MaterialAutoCompleteTextView.access$300(o1);
                    i2 = 0;
                    o2 = null;
                    i1 = ((api.android.content.res.ColorStateList) o1).getColorForState(o0, i2);
                    o1 = new int[] {i1, i2};
                    o2 = new int[i2];
                    o0 = new int[][] {(int[]) o0, (int[]) o2};
                    o2 = api.android.content.res.ColorStateList.$allocate();
                    ((api.android.content.res.ColorStateList) o2).$init(o0, o1);
                    return o2;
            }
        }
    }

    /** getView(ILandroid/view/View;Landroid/view/ViewGroup;)Landroid/view/View; */
    public static Object getView(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null;
        int iA2 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA1 = ((api.android.widget.ArrayAdapter) self).$parent$getView(arg1, arg2, arg3);
                    iA2 = (oA1 instanceof api.android.widget.TextView ? 1 : 0);
                    if (iA2 == 0) { block = 5; continue; }
                case 1:
                    arg2 = oA1;
                    arg2 = bridge.Runtime.cast(arg2, api.android.widget.TextView.class);
                    arg3 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).this$0;
                    arg3 = ((api.android.widget.EditText) arg3).getText();
                    arg3 = ((api.java.lang.Object) arg3).$toString();
                    o0 = ((api.android.widget.TextView) arg2).getText();
                    iA3 = ((api.java.lang.String) arg3).contentEquals(o0);
                    if (iA3 == 0) { block = 3; continue; }
                case 2:
                    arg3 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).getSelectedItemDrawable();
                    block = 4; continue;
                case 3:
                    iA3 = 0;
                    arg3 = null;
                case 4:
                    api.androidx.core.view.ViewCompat.setBackground(arg2, arg3);
                case 5:
                    return oA1;
            }
        }
    }

    /** updateSelectedItemColorStateList()V */
    public static void updateSelectedItemColorStateList(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).sanitizeDropdownItemSelectedRippleColor();
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).pressedRippleColor = o0;
        o0 = ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).createItemSelectedColorStateList();
        ((api.com.google.android.material.textfield.MaterialAutoCompleteTextView$MaterialArrayAdapter) self).selectedItemRippleOverlaidColor = o0;
        return;
    }
}
