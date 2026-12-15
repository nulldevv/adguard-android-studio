package lowered.androidx.appcompat.widget;

/** AppCompatEmojiEditTextHelper.java (androidx.appcompat.widget.AppCompatEmojiEditTextHelper) */
public final class AppCompatEmojiEditTextHelper {
    /** Landroidx/emoji2/viewsintegration/EmojiEditTextHelper; */
    public Object mEmojiEditTextHelper;
    /** Landroid/widget/EditText; */
    public Object mView;

    /** <init>(Landroid/widget/EditText;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).mView = arg1;
        o0 = api.androidx.emoji2.viewsintegration.EmojiEditTextHelper.$allocate();
        i1 = 0;
        o1 = null;
        ((api.androidx.emoji2.viewsintegration.EmojiEditTextHelper) o0).$init(arg1, i1);
        ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).mEmojiEditTextHelper = o0;
        return;
    }

    /** getKeyListener(Landroid/text/method/KeyListener;)Landroid/text/method/KeyListener; */
    public static Object getKeyListener(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).isEmojiCapableKeyListener(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).mEmojiEditTextHelper;
                    arg1 = ((api.androidx.emoji2.viewsintegration.EmojiEditTextHelper) o0).getKeyListener(arg1);
                case 2:
                    return arg1;
            }
        }
    }

    /** isEmojiCapableKeyListener(Landroid/text/method/KeyListener;)Z */
    public static int isEmojiCapableKeyListener(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        iA1 = (arg1 instanceof api.android.text.method.NumberKeyListener ? 1 : 0);
        iA1 = iA1 ^ 1;
        return iA1;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).mEmojiEditTextHelper;
        i0 = ((api.androidx.emoji2.viewsintegration.EmojiEditTextHelper) o0).isEnabled();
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
                    o0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).mView;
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
                    ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).setEnabled(i0);
                    return;
                case 6:
                    ((api.android.content.res.TypedArray) arg1).recycle();
                    throw (Throwable) oA2;
            }
        }
    }

    /** onCreateInputConnection(Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)Landroid/view/inputmethod/InputConnection; */
    public static Object onCreateInputConnection(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).mEmojiEditTextHelper;
        arg1 = ((api.androidx.emoji2.viewsintegration.EmojiEditTextHelper) o0).onCreateInputConnection(arg1, arg2);
        return arg1;
    }

    /** setEnabled(Z)V */
    public static void setEnabled(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.appcompat.widget.AppCompatEmojiEditTextHelper) self).mEmojiEditTextHelper;
        ((api.androidx.emoji2.viewsintegration.EmojiEditTextHelper) o0).setEnabled(arg1);
        return;
    }
}
