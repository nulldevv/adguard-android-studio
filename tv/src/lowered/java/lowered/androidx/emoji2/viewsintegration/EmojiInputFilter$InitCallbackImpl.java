package lowered.androidx.emoji2.viewsintegration;

/** androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl */
public final class EmojiInputFilter$InitCallbackImpl {
    /** Ljava/lang/ref/Reference; */
    public Object mEmojiInputFilterReference;
    /** Ljava/lang/ref/Reference; */
    public Object mViewRef;

    /** <init>(Landroid/widget/TextView;Landroidx/emoji2/viewsintegration/EmojiInputFilter;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        ((api.androidx.emoji2.text.EmojiCompat$InitCallback) self).$init();
        o0 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) o0).$init(arg1);
        ((api.androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl) self).mViewRef = o0;
        arg1 = api.java.lang.ref.WeakReference.$allocate();
        ((api.java.lang.ref.WeakReference) arg1).$init(arg2);
        ((api.androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl) self).mEmojiInputFilterReference = arg1;
        return;
    }

    /** isInputFilterCurrentlyRegisteredOnTextView(Landroid/widget/TextView;Landroid/text/InputFilter;)Z */
    public static int isInputFilterCurrentlyRegisteredOnTextView(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 10; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 10; continue;
                case 3:
                    arg1 = ((api.android.widget.TextView) arg1).getFilters();
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    return i0;
                case 5:
                    i1 = i0;
                case 6:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 10; continue; }
                case 7:
                    o2 = ((Object[]) arg1)[i1];
                    if (o2 != arg2) { block = 9; continue; }
                case 8:
                    iA1 = 1;
                    return iA1;
                case 9:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 10:
                    return i0;
            }
        }
    }

    /** onInitialized()V */
    public static void onInitialized(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.emoji2.text.EmojiCompat$InitCallback) self).$parent$onInitialized();
                    o0 = ((api.androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl) self).mViewRef;
                    o0 = ((api.java.lang.ref.Reference) o0).get();
                    o0 = bridge.Runtime.cast(o0, api.android.widget.TextView.class);
                    o1 = ((api.androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl) self).mEmojiInputFilterReference;
                    o1 = ((api.java.lang.ref.Reference) o1).get();
                    o1 = bridge.Runtime.cast(o1, api.android.text.InputFilter.class);
                    i1 = ((api.androidx.emoji2.viewsintegration.EmojiInputFilter$InitCallbackImpl) self).isInputFilterCurrentlyRegisteredOnTextView(o0, o1);
                    if (i1 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i1 = ((api.android.view.View) o0).isAttachedToWindow();
                    if (i1 == 0) { block = 7; continue; }
                case 3:
                    o1 = ((api.android.widget.TextView) o0).getText();
                    o2 = api.androidx.emoji2.text.EmojiCompat.get();
                    o2 = ((api.androidx.emoji2.text.EmojiCompat) o2).process(o1);
                    if (o1 != o2) { block = 5; continue; }
                case 4:
                    return;
                case 5:
                    i1 = api.android.text.Selection.getSelectionStart(o2);
                    i3 = api.android.text.Selection.getSelectionEnd(o2);
                    ((api.android.widget.TextView) o0).setText(o2);
                    i0 = (o2 instanceof api.android.text.Spannable ? 1 : 0);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    o2 = bridge.Runtime.cast(o2, api.android.text.Spannable.class);
                    api.androidx.emoji2.viewsintegration.EmojiInputFilter.updateSelection(o2, i1, i3);
                case 7:
                    return;
            }
        }
    }
}
