package lowered.androidx.appcompat.widget;

/** AppCompatEmojiTextHelper.java (androidx.appcompat.widget.AppCompatEmojiTextHelper) */
public final class AppCompatEmojiTextHelper {
    /** Landroidx/emoji2/viewsintegration/EmojiTextViewHelper; */
    public Object mEmojiTextViewHelper;
    /** Landroid/widget/TextView; */
    public Object mView;

    /** <init>(Landroid/widget/TextView;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mView = arg1;
        o0 = api.androidx.emoji2.viewsintegration.EmojiTextViewHelper.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper) o0).$init(arg1, i1);
        ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mEmojiTextViewHelper = o0;
        return;
    }

    /** getFilters([Landroid/text/InputFilter;)[Landroid/text/InputFilter; */
    public static Object getFilters(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mEmojiTextViewHelper;
        arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper) o0).getFilters(arg1);
        return arg1;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mEmojiTextViewHelper;
        i0 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper) o0).isEnabled();
        return i0;
    }

    /** loadFromAttributes(Landroid/util/AttributeSet;I)V */
    public static void loadFromAttributes(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA2 = null;
        int i0 = 0, i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mView;
                    o0 = ((api.android.view.View) o0).getContext();
                    o1 = api.androidx.appcompat.R$styleable.AppCompatTextView;
                    i2 = 0;
                    o2 = null;
                    arg1 = ((api.android.content.Context) o0).obtainStyledAttributes(arg1, o1, arg2, i2);
                case 1:
                    try {
                        arg2 = api.androidx.appcompat.R$styleable.AppCompatTextView_emojiCompatEnabled;
                        arg2 = ((api.android.content.res.TypedArray) arg1).hasValue(arg2);
                        i0 = 1;
                        if (arg2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 2:
                    try {
                        arg2 = api.androidx.appcompat.R$styleable.AppCompatTextView_emojiCompatEnabled;
                        i0 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    block = 5; continue;
                case 4:
                    oA2 = caughtError;
                    block = 6; continue;
                case 5:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).setEnabled(i0);
                    return;
                case 6:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    throw (Throwable) oA2;
            }
        }
    }

    /** setAllCaps(Z)V */
    public static void setAllCaps(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mEmojiTextViewHelper;
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper) o0).setAllCaps(arg1);
        return;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mEmojiTextViewHelper;
        ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper) o0).setEnabled(arg1);
        return;
    }

    /** wrapTransformationMethod(Landroid/text/method/TransformationMethod;)Landroid/text/method/TransformationMethod; */
    public static Object wrapTransformationMethod(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiTextHelper) self).mEmojiTextViewHelper;
        arg1 = ((api.androidx.emoji2.viewsintegration.EmojiTextViewHelper) o0).wrapTransformationMethod(arg1);
        return arg1;
    }
}
