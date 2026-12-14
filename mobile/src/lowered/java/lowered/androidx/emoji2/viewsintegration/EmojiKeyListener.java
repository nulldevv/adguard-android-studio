package lowered.androidx.emoji2.viewsintegration;

/** androidx.emoji2.viewsintegration.EmojiKeyListener */
public final class EmojiKeyListener {
    /** Landroidx/emoji2/viewsintegration/EmojiKeyListener$EmojiCompatHandleKeyDownHelper; */
    public Object mEmojiCompatHandleKeyDownHelper;
    /** Landroid/text/method/KeyListener; */
    public Object mKeyListener;

    /** <init>(Landroid/text/method/KeyListener;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.viewsintegration.EmojiKeyListener$EmojiCompatHandleKeyDownHelper.$allocate();
        ((api.androidx.emoji2.viewsintegration.EmojiKeyListener$EmojiCompatHandleKeyDownHelper) o0).$init();
        ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/text/method/KeyListener;Landroidx/emoji2/viewsintegration/EmojiKeyListener$EmojiCompatHandleKeyDownHelper;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mKeyListener = arg1;
        ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mEmojiCompatHandleKeyDownHelper = arg2;
        return;
    }

    /** clearMetaKeyState(Landroid/view/View;Landroid/text/Editable;I)V */
    public static void clearMetaKeyState(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mKeyListener;
        ((api.android.text.method.KeyListener) o0).clearMetaKeyState(arg1, arg2, arg3);
        return;
    }

    /** getInputType()I */
    public static int getInputType(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mKeyListener;
        i0 = ((api.android.text.method.KeyListener) o0).getInputType();
        return i0;
    }

    /** onKeyDown(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z */
    public static int onKeyDown(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mEmojiCompatHandleKeyDownHelper;
                    i0 = ((api.androidx.emoji2.viewsintegration.EmojiKeyListener$EmojiCompatHandleKeyDownHelper) o0).handleKeyDown(arg2, arg3, arg4);
                    if (i0 != 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mKeyListener;
                    iA1 = ((api.android.text.method.KeyListener) o0).onKeyDown(arg1, arg2, arg3, arg4);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                    block = 5; continue;
                case 4:
                    iA1 = 1;
                case 5:
                    return iA1;
            }
        }
    }

    /** onKeyOther(Landroid/view/View;Landroid/text/Editable;Landroid/view/KeyEvent;)Z */
    public static int onKeyOther(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mKeyListener;
        iA1 = ((api.android.text.method.KeyListener) o0).onKeyOther(arg1, arg2, arg3);
        return iA1;
    }

    /** onKeyUp(Landroid/view/View;Landroid/text/Editable;ILandroid/view/KeyEvent;)Z */
    public static int onKeyUp(Object self, Object arg1, Object arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.viewsintegration.EmojiKeyListener) self).mKeyListener;
        iA1 = ((api.android.text.method.KeyListener) o0).onKeyUp(arg1, arg2, arg3, arg4);
        return iA1;
    }
}
