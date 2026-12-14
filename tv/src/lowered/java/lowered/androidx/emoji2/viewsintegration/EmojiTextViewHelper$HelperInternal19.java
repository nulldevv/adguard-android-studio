package lowered.androidx.emoji2.viewsintegration;

/** androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19 */
public final class EmojiTextViewHelper$HelperInternal19 {
    /** Landroidx/emoji2/viewsintegration/EmojiInputFilter; */
    public Object mEmojiInputFilter;
    public boolean mEnabled;
    /** Landroid/widget/TextView; */
    public Object mTextView;

    /** <init>(Landroid/widget/TextView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal) self).$init();
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mTextView = arg1;
        i0 = 1;
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEnabled = i0;
        o0 = api.androidx.emoji2.viewsintegration.EmojiInputFilter.$allocate();
        ((api.androidx.emoji2.viewsintegration.EmojiInputFilter) o0).$init(arg1);
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEmojiInputFilter = o0;
        return;
    }

    /** addEmojiInputFilterIfMissing([Landroid/text/InputFilter;)[Landroid/text/InputFilter; */
    public static Object addEmojiInputFilterIfMissing(Object self, Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = 0;
                    o1 = null;
                    i2 = i1;
                case 1:
                    if (i2 >= i0) { block = 5; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o4 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEmojiInputFilter;
                    if (o3 != o4) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i2 = i2 + 1;
                    o2 = new api.android.text.InputFilter[i2];
                    api.java.lang.System.arraycopy(arg1, i1, o2, i1, i0);
                    arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEmojiInputFilter;
                    ((Object[]) o2)[i0] = arg1;
                    return o2;
            }
        }
    }

    /** getEmojiInputFilterPositionArray([Landroid/text/InputFilter;)Landroid/util/SparseArray; */
    public static Object getEmojiInputFilterPositionArray(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.util.SparseArray.$allocate();
                    i1 = 1;
                    ((api.android.util.SparseArray) o0).$init(i1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) arg1)[i1];
                    i3 = (o2 instanceof api.androidx.emoji2.viewsintegration.EmojiInputFilter ? 1 : 0);
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    ((api.android.util.SparseArray) o0).put(i1, o2);
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    return o0;
            }
        }
    }

    /** removeEmojiInputFilterIfPresent([Landroid/text/InputFilter;)[Landroid/text/InputFilter; */
    public static Object removeEmojiInputFilterIfPresent(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).getEmojiInputFilterPositionArray(arg1);
                    i1 = ((api.android.util.SparseArray) o0).size();
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i3 = ((api.android.util.SparseArray) o0).size();
                    i2 = i2 - i3;
                    o2 = new api.android.text.InputFilter[i2];
                    i3 = 0;
                    o3 = null;
                    i4 = i3;
                case 3:
                    if (i3 >= i1) { block = 7; continue; }
                case 4:
                    i5 = ((api.android.util.SparseArray) o0).indexOfKey(i3);
                    if (i5 >= 0) { block = 6; continue; }
                case 5:
                    o5 = ((Object[]) arg1)[i3];
                    ((Object[]) o2)[i4] = o5;
                    i4 = i4 + 1;
                case 6:
                    i3 = i3 + 1;
                    block = 3; continue;
                case 7:
                    return o2;
            }
        }
    }

    /** unwrapForDisabled(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod; */
    public static Object unwrapForDisabled(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.emoji2.viewsintegration.EmojiTransformationMethod ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.viewsintegration.EmojiTransformationMethod.class);
                    arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTransformationMethod) arg1).getOriginalTransformationMethod();
                case 2:
                    return arg1;
            }
        }
    }

    /** updateFilters()V */
    public static void updateFilters(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mTextView;
        o0 = ((api.android.widget.TextView) o0).getFilters();
        o1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mTextView;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).getFilters(o0);
        ((api.android.widget.TextView) o1).setFilters(o0);
        return;
    }

    /** wrapForEnabled(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod; */
    public static Object wrapForEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.emoji2.viewsintegration.EmojiTransformationMethod ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return arg1;
                case 2:
                    i0 = (arg1 instanceof api.android.text.method.PasswordTransformationMethod ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    return arg1;
                case 4:
                    o0 = api.androidx.emoji2.viewsintegration.EmojiTransformationMethod.$allocate();
                    ((api.androidx.emoji2.viewsintegration.EmojiTransformationMethod) o0).$init(arg1);
                    return o0;
            }
        }
    }

    /** getFilters([Landroid/text/InputFilter;)[Landroid/text/InputFilter; */
    public static Object getFilters(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEnabled;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).removeEmojiInputFilterIfPresent(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).addEmojiInputFilterIfMissing(arg1);
                    return arg1;
            }
        }
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEnabled;
        return i0;
    }

    /** setAllCaps(Z)V */
    public static void setAllCaps(Object self, int arg1) throws Throwable {
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).updateTransformationMethod();
                case 2:
                    return;
            }
        }
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEnabled = arg1;
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).updateTransformationMethod();
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).updateFilters();
        return;
    }

    /** setEnabledUnsafe(Z)V */
    public static void setEnabledUnsafe(Object self, int arg1) throws Throwable {
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEnabled = arg1;
        return;
    }

    /** updateTransformationMethod()V */
    public static void updateTransformationMethod(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mTextView;
        o0 = ((api.android.widget.TextView) o0).getTransformationMethod();
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).wrapTransformationMethod(o0);
        o1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mTextView;
        ((api.android.widget.TextView) o1).setTransformationMethod(o0);
        return;
    }

    /** wrapTransformationMethod(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod; */
    public static Object wrapTransformationMethod(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).mEnabled;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).wrapForEnabled(arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper$HelperInternal19) self).unwrapForDisabled(arg1);
                    return arg1;
            }
        }
    }
}
