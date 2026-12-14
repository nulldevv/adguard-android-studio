package lowered.androidx.emoji2.viewsintegration;

/** androidx.emoji2.viewsintegration.EmojiInputConnection */
public final class EmojiInputConnection {
    /** Landroidx/emoji2/viewsintegration/EmojiInputConnection$EmojiCompatDeleteHelper; */
    public Object mEmojiCompatDeleteHelper;
    /** Landroid/widget/TextView; */
    public Object mTextView;

    /** <init>(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.viewsintegration.EmojiInputConnection$EmojiCompatDeleteHelper.$allocate();
        ((api.androidx.emoji2.viewsintegration.EmojiInputConnection$EmojiCompatDeleteHelper) o0).$init();
        ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).$init(arg1, arg2, arg3, o0);
        return;
    }

    /** <init>(Landroid/widget/TextView;Landroid/view/inputmethod/InputConnection;Landroid/view/inputmethod/EditorInfo;Landroidx/emoji2/viewsintegration/EmojiInputConnection$EmojiCompatDeleteHelper;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.android.view.inputmethod.InputConnectionWrapper) self).$init(arg2, i0);
        ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).mTextView = arg1;
        ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).mEmojiCompatDeleteHelper = arg4;
        ((api.androidx.emoji2.viewsintegration.EmojiInputConnection$EmojiCompatDeleteHelper) arg4).updateEditorInfoAttrs(arg3);
        return;
    }

    /** getEditable()Landroid/text/Editable; */
    public static Object getEditable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).mTextView;
        o0 = ((api.android.widget.TextView) o0).getEditableText();
        return o0;
    }

    /** deleteSurroundingText(II)Z */
    public static int deleteSurroundingText(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o5 = null, oA1 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).mEmojiCompatDeleteHelper;
                    o2 = ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).getEditable();
                    i5 = 0;
                    o5 = null;
                    o1 = self;
                    i3 = arg1;
                    i4 = arg2;
                    i0 = ((api.androidx.emoji2.viewsintegration.EmojiInputConnection$EmojiCompatDeleteHelper) o0).handleDeleteSurroundingText(o1, o2, i3, i4, i5);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.android.view.inputmethod.InputConnectionWrapper) self).$parent$deleteSurroundingText(arg1, arg2);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }

    /** deleteSurroundingTextInCodePoints(II)Z */
    public static int deleteSurroundingTextInCodePoints(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, oA1 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).mEmojiCompatDeleteHelper;
                    o2 = ((api.androidx.emoji2.viewsintegration.EmojiInputConnection) self).getEditable();
                    i5 = 1;
                    o1 = self;
                    i3 = arg1;
                    i4 = arg2;
                    i0 = ((api.androidx.emoji2.viewsintegration.EmojiInputConnection$EmojiCompatDeleteHelper) o0).handleDeleteSurroundingText(o1, o2, i3, i4, i5);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    arg1 = ((api.android.view.inputmethod.InputConnectionWrapper) self).$parent$deleteSurroundingTextInCodePoints(arg1, arg2);
                    if (arg1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = 0;
                    oA1 = null;
                    block = 5; continue;
                case 4:
                    arg1 = 1;
                case 5:
                    return arg1;
            }
        }
    }
}
