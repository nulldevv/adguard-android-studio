package lowered.androidx.emoji2.text;

/** EmojiCompat.java (androidx.emoji2.text.EmojiCompat$CompatInternal19) */
public final class EmojiCompat$CompatInternal19 {
    /** Landroidx/emoji2/text/MetadataRepo; */
    public volatile Object mMetadataRepo;
    /** Landroidx/emoji2/text/EmojiProcessor; */
    public volatile Object mProcessor;

    /** <init>(Landroidx/emoji2/text/EmojiCompat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).$init(arg1);
        return;
    }

    /** getAssetSignature()Ljava/lang/String; */
    public static Object getAssetSignature(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mMetadataRepo;
                    o0 = ((api.androidx.emoji2.text.MetadataRepo) o0).getMetadataList();
                    o0 = ((api.androidx.emoji2.text.flatbuffer.MetadataList) o0).sourceSha();
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = "";
                case 2:
                    return o0;
            }
        }
    }

    /** getEmojiEnd(Ljava/lang/CharSequence;I)I */
    public static int getEmojiEnd(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mProcessor;
        iA1 = ((api.androidx.emoji2.text.EmojiProcessor) o0).getEmojiEnd(arg1, arg2);
        return iA1;
    }

    /** getEmojiMatch(Ljava/lang/CharSequence;I)I */
    public static int getEmojiMatch(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mProcessor;
        iA1 = ((api.androidx.emoji2.text.EmojiProcessor) o0).getEmojiMatch(arg1, arg2);
        return iA1;
    }

    /** getEmojiStart(Ljava/lang/CharSequence;I)I */
    public static int getEmojiStart(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mProcessor;
        iA1 = ((api.androidx.emoji2.text.EmojiProcessor) o0).getEmojiStart(arg1, arg2);
        return iA1;
    }

    /** hasEmojiGlyph(Ljava/lang/CharSequence;)Z */
    public static int hasEmojiGlyph(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mProcessor;
                    iA1 = ((api.androidx.emoji2.text.EmojiProcessor) o0).getEmojiMatch(arg1);
                    i0 = 1;
                    if (iA1 != i0) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** hasEmojiGlyph(Ljava/lang/CharSequence;I)Z */
    public static int hasEmojiGlyph$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, oA2 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mProcessor;
                    iA1 = ((api.androidx.emoji2.text.EmojiProcessor) o0).getEmojiMatch(arg1, arg2);
                    arg2 = 1;
                    if (iA1 != arg2) { block = 2; continue; }
                case 1:
                    block = 3; continue;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                case 3:
                    return arg2;
            }
        }
    }

    /** loadMetadata()V */
    public static void loadMetadata(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    try {
                        o0 = api.androidx.emoji2.text.EmojiCompat$CompatInternal19$1.$allocate();
                        ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19$1) o0).$init(self);
                        o1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
                        o1 = ((api.androidx.emoji2.text.EmojiCompat) o1).mMetadataLoader;
                        ((api.androidx.emoji2.text.EmojiCompat$MetadataRepoLoader) o1).load(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 1:
                    block = 3; continue;
                case 2:
                    o0 = caughtError;
                    o1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
                    ((api.androidx.emoji2.text.EmojiCompat) o1).onMetadataLoadFailed(o0);
                case 3:
                    return;
            }
        }
    }

    /** onMetadataLoadSuccess(Landroidx/emoji2/text/MetadataRepo;)V */
    public static void onMetadataLoadSuccess(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o7 = null, o8 = null;
        int i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
                    o0 = api.java.lang.IllegalArgumentException.$allocate();
                    o1 = "metadataRepo cannot be null";
                    ((api.java.lang.IllegalArgumentException) o0).$init(o1);
                    ((api.androidx.emoji2.text.EmojiCompat) arg1).onMetadataLoadFailed(o0);
                    return;
                case 2:
                    ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mMetadataRepo = arg1;
                    arg1 = api.androidx.emoji2.text.EmojiProcessor.$allocate();
                    o3 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mMetadataRepo;
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
                    o4 = api.androidx.emoji2.text.EmojiCompat.access$000(o0);
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
                    o5 = api.androidx.emoji2.text.EmojiCompat.access$100(o0);
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
                    i6 = ((api.androidx.emoji2.text.EmojiCompat) o0).mUseEmojiAsDefaultStyle;
                    o7 = ((api.androidx.emoji2.text.EmojiCompat) o0).mEmojiAsDefaultStyleExceptions;
                    o8 = api.androidx.emoji2.text.EmojiExclusions.getEmojiExclusions();
                    o2 = arg1;
                    ((api.androidx.emoji2.text.EmojiProcessor) o2).$init(o3, o4, o5, i6, o7, o8);
                    ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mProcessor = arg1;
                    arg1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
                    ((api.androidx.emoji2.text.EmojiCompat) arg1).onMetadataLoadSuccess();
                    return;
            }
        }
    }

    /** process(Ljava/lang/CharSequence;IIIZ)Ljava/lang/CharSequence; */
    public static Object process(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mProcessor;
        o1 = arg1;
        i2 = arg2;
        i3 = arg3;
        i4 = arg4;
        i5 = arg5;
        arg1 = ((api.androidx.emoji2.text.EmojiProcessor) o0).process(o1, i2, i3, i4, i5);
        return arg1;
    }

    /** updateEditorInfoAttrs(Landroid/view/inputmethod/EditorInfo;)V */
    public static void updateEditorInfoAttrs(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        o0 = ((api.android.view.inputmethod.EditorInfo) arg1).extras;
        o1 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal19) self).mMetadataRepo;
        i1 = ((api.androidx.emoji2.text.MetadataRepo) o1).getMetadataVersion();
        o2 = "android.support.text.emoji.emojiCompat_metadataVersion";
        ((api.android.os.BaseBundle) o0).putInt(o2, i1);
        arg1 = ((api.android.view.inputmethod.EditorInfo) arg1).extras;
        o0 = ((api.androidx.emoji2.text.EmojiCompat$CompatInternal) self).mEmojiCompat;
        i0 = ((api.androidx.emoji2.text.EmojiCompat) o0).mReplaceAll;
        o1 = "android.support.text.emoji.emojiCompat_replaceAll";
        ((api.android.os.BaseBundle) arg1).putBoolean(o1, i0);
        return;
    }
}
