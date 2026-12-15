package lowered.androidx.emoji2.text;

/** EmojiProcessor.java (androidx.emoji2.text.EmojiProcessor) */
public final class EmojiProcessor {
    public static final int ACTION_ADVANCE_BOTH = 1;
    public static final int ACTION_ADVANCE_END = 2;
    public static final int ACTION_FLUSH = 3;
    public static final int MAX_LOOK_AROUND_CHARACTER = 16;
    /** [I */
    public int[] mEmojiAsDefaultStyleExceptions;
    /** Landroidx/emoji2/text/EmojiCompat$GlyphChecker; */
    public Object mGlyphChecker;
    /** Landroidx/emoji2/text/MetadataRepo; */
    public Object mMetadataRepo;
    /** Landroidx/emoji2/text/EmojiCompat$SpanFactory; */
    public Object mSpanFactory;
    public boolean mUseEmojiAsDefaultStyle;

    /** <init>(Landroidx/emoji2/text/MetadataRepo;Landroidx/emoji2/text/EmojiCompat$SpanFactory;Landroidx/emoji2/text/EmojiCompat$GlyphChecker;Z[ILjava/util/Set;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3, int arg4, Object arg5, Object arg6) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.emoji2.text.EmojiProcessor) self).mSpanFactory = arg2;
        ((api.androidx.emoji2.text.EmojiProcessor) self).mMetadataRepo = arg1;
        ((api.androidx.emoji2.text.EmojiProcessor) self).mGlyphChecker = arg3;
        ((api.androidx.emoji2.text.EmojiProcessor) self).mUseEmojiAsDefaultStyle = arg4;
        ((api.androidx.emoji2.text.EmojiProcessor) self).mEmojiAsDefaultStyleExceptions = arg5;
        ((api.androidx.emoji2.text.EmojiProcessor) self).initExclusions(arg6);
        return;
    }

    /** delete(Landroid/text/Editable;Landroid/view/KeyEvent;Z)Z */
    public static int delete(Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = api.androidx.emoji2.text.EmojiProcessor.hasModifiers(arg2);
                    i0 = 0;
                    o0 = null;
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    iA1 = api.android.text.Selection.getSelectionStart(arg1);
                    i1 = api.android.text.Selection.getSelectionEnd(arg1);
                    i2 = api.androidx.emoji2.text.EmojiProcessor.hasInvalidSelection(iA1, i1);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    return i0;
                case 4:
                    o2 = api.androidx.emoji2.text.EmojiSpan.class;
                    o1 = ((api.android.text.Spanned) arg1).getSpans(iA1, i1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.EmojiSpan[].class);
                    if (o1 == null) { block = 16; continue; }
                case 5:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    if (i2 <= 0) { block = 16; continue; }
                case 6:
                    i2 = java.lang.reflect.Array.getLength(o1);
                    i3 = i0;
                case 7:
                    if (i3 >= i2) { block = 16; continue; }
                case 8:
                    o4 = ((Object[]) o1)[i3];
                    i5 = ((api.android.text.Spanned) arg1).getSpanStart(o4);
                    i4 = ((api.android.text.Spanned) arg1).getSpanEnd(o4);
                    if (arg3 == 0) { block = 10; continue; }
                case 9:
                    if (i5 == iA1) { block = 14; continue; }
                case 10:
                    if (arg3 != 0) { block = 12; continue; }
                case 11:
                    if (i4 == iA1) { block = 14; continue; }
                case 12:
                    if (iA1 <= i5) { block = 15; continue; }
                case 13:
                    if (iA1 >= i4) { block = 15; continue; }
                case 14:
                    ((api.android.text.Editable) arg1).delete(i5, i4);
                    iA0 = 1;
                    return iA0;
                case 15:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 16:
                    return i0;
            }
        }
    }

    /** handleDeleteSurroundingText(Landroid/view/inputmethod/InputConnection;Landroid/text/Editable;IIZ)Z */
    public static int handleDeleteSurroundingText(Object arg1, Object arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o0 = null, o3 = null, oA4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg2 == null) { block = 19; continue; }
                case 1:
                    if (arg1 != null) { block = 3; continue; }
                case 2:
                    block = 19; continue;
                case 3:
                    if (arg3 < 0) { block = 19; continue; }
                case 4:
                    if (arg4 >= 0) { block = 6; continue; }
                case 5:
                    block = 19; continue;
                case 6:
                    i1 = api.android.text.Selection.getSelectionStart(arg2);
                    i2 = api.android.text.Selection.getSelectionEnd(arg2);
                    i3 = api.androidx.emoji2.text.EmojiProcessor.hasInvalidSelection(i1, i2);
                    if (i3 == 0) { block = 8; continue; }
                case 7:
                    return i0;
                case 8:
                    if (arg5 == 0) { block = 12; continue; }
                case 9:
                    arg3 = api.java.lang.Math.max(arg3, i0);
                    arg3 = api.androidx.emoji2.text.EmojiProcessor$CodepointIndexFinder.findIndexBackward(arg2, i1, arg3);
                    arg4 = api.java.lang.Math.max(arg4, i0);
                    arg4 = api.androidx.emoji2.text.EmojiProcessor$CodepointIndexFinder.findIndexForward(arg2, i2, arg4);
                    arg5 = -1;
                    if (arg3 == arg5) { block = 11; continue; }
                case 10:
                    if (arg4 != arg5) { block = 13; continue; }
                case 11:
                    return i0;
                case 12:
                    i1 = i1 - arg3;
                    arg3 = api.java.lang.Math.max(i1, i0);
                    i2 = i2 + arg4;
                    arg4 = ((api.java.lang.CharSequence) arg2).length();
                    arg4 = api.java.lang.Math.min(i2, arg4);
                case 13:
                    oA4 = api.androidx.emoji2.text.EmojiSpan.class;
                    oA4 = ((api.android.text.Spanned) arg2).getSpans(arg3, arg4, oA4);
                    oA4 = bridge.Runtime.cast(oA4, api.androidx.emoji2.text.EmojiSpan[].class);
                    if (oA4 == null) { block = 19; continue; }
                case 14:
                    i1 = java.lang.reflect.Array.getLength(oA4);
                    if (i1 <= 0) { block = 19; continue; }
                case 15:
                    i1 = java.lang.reflect.Array.getLength(oA4);
                    i2 = i0;
                case 16:
                    if (i2 >= i1) { block = 18; continue; }
                case 17:
                    o3 = ((Object[]) oA4)[i2];
                    i4 = ((api.android.text.Spanned) arg2).getSpanStart(o3);
                    i3 = ((api.android.text.Spanned) arg2).getSpanEnd(o3);
                    arg3 = api.java.lang.Math.min(i4, arg3);
                    arg4 = api.java.lang.Math.max(i3, arg4);
                    i2 = i2 + 1;
                    block = 16; continue;
                case 18:
                    arg3 = api.java.lang.Math.max(arg3, i0);
                    arg5 = ((api.java.lang.CharSequence) arg2).length();
                    arg4 = api.java.lang.Math.min(arg4, arg5);
                    ((api.android.view.inputmethod.InputConnection) arg1).beginBatchEdit();
                    ((api.android.text.Editable) arg2).delete(arg3, arg4);
                    ((api.android.view.inputmethod.InputConnection) arg1).endBatchEdit();
                    iA0 = 1;
                    return iA0;
                case 19:
                    return i0;
            }
        }
    }

    /** handleOnKeyDown(Landroid/text/Editable;ILandroid/view/KeyEvent;)Z */
    public static int handleOnKeyDown(Object arg1, int arg2, Object arg3) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 67;
                    i1 = 0;
                    o1 = null;
                    i2 = 1;
                    if (arg2 == i0) { block = 4; continue; }
                case 1:
                    i0 = 112;
                    if (arg2 == i0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg2 = api.androidx.emoji2.text.EmojiProcessor.delete(arg1, arg3, i2);
                    block = 5; continue;
                case 4:
                    arg2 = api.androidx.emoji2.text.EmojiProcessor.delete(arg1, arg3, i1);
                case 5:
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    api.android.text.method.MetaKeyKeyListener.adjustMetaAfterKeypress(arg1);
                    return i2;
                case 7:
                    return i1;
            }
        }
    }

    /** hasGlyph(Ljava/lang/CharSequence;IILandroidx/emoji2/text/TypefaceEmojiRasterizer;)Z */
    public static int hasGlyph(Object self, Object arg1, int arg2, int arg3, Object arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) arg4).getHasGlyph();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.EmojiProcessor) self).mGlyphChecker;
                    i1 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) arg4).getSdkAdded();
                    iA1 = ((api.androidx.emoji2.text.EmojiCompat$GlyphChecker) o0).hasGlyph(arg1, arg2, arg3, i1);
                    ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) arg4).setHasGlyph(iA1);
                case 2:
                    iA1 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) arg4).getHasGlyph();
                    arg2 = 2;
                    if (iA1 != arg2) { block = 4; continue; }
                case 3:
                    iA1 = 1;
                    block = 5; continue;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                case 5:
                    return iA1;
            }
        }
    }

    /** hasInvalidSelection(II)Z */
    public static int hasInvalidSelection(int arg1, int arg2) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = -1;
                    if (arg1 == i0) { block = 5; continue; }
                case 1:
                    if (arg2 == i0) { block = 5; continue; }
                case 2:
                    if (arg1 == arg2) { block = 4; continue; }
                case 3:
                    block = 5; continue;
                case 4:
                    arg1 = 0;
                    oA0 = null;
                    block = 6; continue;
                case 5:
                    arg1 = 1;
                case 6:
                    return arg1;
            }
        }
    }

    /** hasModifiers(Landroid/view/KeyEvent;)Z */
    public static int hasModifiers(Object arg1) throws Throwable {
        int iA0 = 0;
        iA0 = ((api.android.view.KeyEvent) arg1).getMetaState();
        iA0 = api.android.view.KeyEvent.metaStateHasNoModifiers(iA0);
        iA0 = iA0 ^ 1;
        return iA0;
    }

    /** initExclusions(Ljava/util/Set;)V */
    public static void initExclusions(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o7 = null;
        int i0 = 0, i1 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.Set) arg1).isEmpty();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 3:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, int[].class);
                    o2 = api.java.lang.String.$allocate();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i3 = 0;
                    o3 = null;
                    ((api.java.lang.String) o2).$init$2(o0, i3, i1);
                    o7 = api.androidx.emoji2.text.EmojiProcessor$MarkExclusionCallback.$allocate();
                    ((api.androidx.emoji2.text.EmojiProcessor$MarkExclusionCallback) o7).$init(o2);
                    i4 = ((api.java.lang.String) o2).length();
                    i5 = 1;
                    i6 = 1;
                    o1 = self;
                    ((api.androidx.emoji2.text.EmojiProcessor) o1).process(o2, i3, i4, i5, i6, o7);
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }

    /** process(Ljava/lang/CharSequence;IIIZLandroidx/emoji2/text/EmojiProcessor$EmojiProcessCallback;)Ljava/lang/Object; */
    public static Object process(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5, Object arg6) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null, o6 = null, oA3 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiProcessor$ProcessorSm.$allocate();
                    o1 = ((api.androidx.emoji2.text.EmojiProcessor) self).mMetadataRepo;
                    o1 = ((api.androidx.emoji2.text.MetadataRepo) o1).getRootNode();
                    i2 = ((api.androidx.emoji2.text.EmojiProcessor) self).mUseEmojiAsDefaultStyle;
                    o3 = ((api.androidx.emoji2.text.EmojiProcessor) self).mEmojiAsDefaultStyleExceptions;
                    ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).$init(o1, i2, o3);
                    i1 = api.java.lang.Character.codePointAt(arg1, arg2);
                    i2 = 0;
                    o2 = null;
                    i3 = 1;
                    i4 = i2;
                    i5 = i3;
                    i2 = i1;
                case 1:
                    i1 = arg2;
                case 2:
                    if (arg2 >= arg3) { block = 17; continue; }
                case 3:
                    if (i4 >= arg4) { block = 17; continue; }
                case 4:
                    if (i5 == 0) { block = 17; continue; }
                case 5:
                    i6 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).check(i2);
                    if (i6 == i3) { block = 14; continue; }
                case 6:
                    i7 = 2;
                    if (i6 == i7) { block = 12; continue; }
                case 7:
                    i7 = 3;
                    if (i6 == i7) { block = 9; continue; }
                case 8:
                    block = 2; continue;
                case 9:
                    if (arg5 != 0) { block = 11; continue; }
                case 10:
                    o6 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).getFlushMetadata();
                    i6 = ((api.androidx.emoji2.text.EmojiProcessor) self).hasGlyph(arg1, i1, arg2, o6);
                    if (i6 != 0) { block = 1; continue; }
                case 11:
                    o5 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).getFlushMetadata();
                    i5 = ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback) arg6).handleEmoji(arg1, i1, arg2, o5);
                    i4 = i4 + 1;
                    block = 1; continue;
                case 12:
                    i6 = api.java.lang.Character.charCount(i2);
                    arg2 = arg2 + i6;
                    if (arg2 >= arg3) { block = 2; continue; }
                case 13:
                    i2 = api.java.lang.Character.codePointAt(arg1, arg2);
                    block = 2; continue;
                case 14:
                    arg2 = api.java.lang.Character.codePointAt(arg1, i1);
                    arg2 = api.java.lang.Character.charCount(arg2);
                    i1 = i1 + arg2;
                    if (i1 >= arg3) { block = 16; continue; }
                case 15:
                    arg2 = api.java.lang.Character.codePointAt(arg1, i1);
                    i2 = arg2;
                case 16:
                    arg2 = i1;
                    block = 2; continue;
                case 17:
                    arg3 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).isInFlushableState();
                    if (arg3 == 0) { block = 23; continue; }
                case 18:
                    if (i4 >= arg4) { block = 23; continue; }
                case 19:
                    if (i5 == 0) { block = 23; continue; }
                case 20:
                    if (arg5 != 0) { block = 22; continue; }
                case 21:
                    oA3 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).getCurrentMetadata();
                    arg3 = ((api.androidx.emoji2.text.EmojiProcessor) self).hasGlyph(arg1, i1, arg2, oA3);
                    if (arg3 != 0) { block = 23; continue; }
                case 22:
                    oA3 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).getCurrentMetadata();
                    ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback) arg6).handleEmoji(arg1, i1, arg2, oA3);
                case 23:
                    arg1 = ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessCallback) arg6).getResult();
                    return arg1;
            }
        }
    }

    /** getEmojiEnd(Ljava/lang/CharSequence;I)I */
    public static int getEmojiEnd(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 < i0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = (arg1 instanceof api.android.text.Spanned ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.text.Spanned.class);
                    i2 = arg2 + 1;
                    o3 = api.androidx.emoji2.text.EmojiSpan.class;
                    o2 = ((api.android.text.Spanned) o0).getSpans(arg2, i2, o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.emoji2.text.EmojiSpan[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = ((Object[]) o2)[i1];
                    iA1 = ((api.android.text.Spanned) o0).getSpanEnd(arg1);
                    return iA1;
                case 6:
                    i0 = arg2 + -16;
                    i4 = api.java.lang.Math.max(i1, i0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = arg2 + 16;
                    i5 = api.java.lang.Math.min(i0, i1);
                    o8 = api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback.$allocate();
                    ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback) o8).$init(arg2);
                    i6 = 0x7fffffff;
                    i7 = 1;
                    o2 = self;
                    o3 = arg1;
                    arg1 = ((api.androidx.emoji2.text.EmojiProcessor) o2).process(o3, i4, i5, i6, i7, o8);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback.class);
                    iA1 = ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback) arg1).end;
                    return iA1;
                case 7:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** getEmojiMatch(Ljava/lang/CharSequence;)I */
    public static int getEmojiMatch(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        o0 = ((api.androidx.emoji2.text.EmojiProcessor) self).mMetadataRepo;
        i0 = ((api.androidx.emoji2.text.MetadataRepo) o0).getMetadataVersion();
        iA1 = ((api.androidx.emoji2.text.EmojiProcessor) self).getEmojiMatch(arg1, i0);
        return iA1;
    }

    /** getEmojiMatch(Ljava/lang/CharSequence;I)I */
    public static int getEmojiMatch$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o10 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.text.EmojiProcessor$ProcessorSm.$allocate();
                    o1 = ((api.androidx.emoji2.text.EmojiProcessor) self).mMetadataRepo;
                    o1 = ((api.androidx.emoji2.text.MetadataRepo) o1).getRootNode();
                    i2 = ((api.androidx.emoji2.text.EmojiProcessor) self).mUseEmojiAsDefaultStyle;
                    o3 = ((api.androidx.emoji2.text.EmojiProcessor) self).mEmojiAsDefaultStyleExceptions;
                    ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).$init(o1, i2, o3);
                    i1 = ((api.java.lang.CharSequence) arg1).length();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                    i4 = i3;
                    i5 = i4;
                case 1:
                    i6 = 2;
                    i7 = 1;
                    if (i3 >= i1) { block = 13; continue; }
                case 2:
                    i8 = api.java.lang.Character.codePointAt(arg1, i3);
                    i9 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).check(i8);
                    o10 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).getCurrentMetadata();
                    if (i9 == i7) { block = 9; continue; }
                case 3:
                    if (i9 == i6) { block = 8; continue; }
                case 4:
                    i6 = 3;
                    if (i9 == i6) { block = 6; continue; }
                case 5:
                    block = 10; continue;
                case 6:
                    o10 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).getFlushMetadata();
                    i6 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) o10).getCompatAdded();
                    if (i6 > arg2) { block = 10; continue; }
                case 7:
                    i4 = i4 + 1;
                    block = 10; continue;
                case 8:
                    i6 = api.java.lang.Character.charCount(i8);
                    i3 = i3 + i6;
                    block = 10; continue;
                case 9:
                    i5 = api.java.lang.Character.charCount(i8);
                    i3 = i3 + i5;
                    i5 = i2;
                case 10:
                    if (o10 == null) { block = 1; continue; }
                case 11:
                    i6 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) o10).getCompatAdded();
                    if (i6 > arg2) { block = 1; continue; }
                case 12:
                    i5 = i5 + 1;
                    block = 1; continue;
                case 13:
                    if (i4 == 0) { block = 15; continue; }
                case 14:
                    return i6;
                case 15:
                    iA1 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).isInFlushableState();
                    if (iA1 == 0) { block = 18; continue; }
                case 16:
                    arg1 = ((api.androidx.emoji2.text.EmojiProcessor$ProcessorSm) o0).getCurrentMetadata();
                    iA1 = ((api.androidx.emoji2.text.TypefaceEmojiRasterizer) arg1).getCompatAdded();
                    if (iA1 > arg2) { block = 18; continue; }
                case 17:
                    return i7;
                case 18:
                    if (i5 != 0) { block = 20; continue; }
                case 19:
                    return i2;
                case 20:
                    return i6;
            }
        }
    }

    /** getEmojiStart(Ljava/lang/CharSequence;I)I */
    public static int getEmojiStart(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg2 < 0) { block = 7; continue; }
                case 1:
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    if (arg2 < i0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    i0 = (arg1 instanceof api.android.text.Spanned ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 4:
                    o0 = arg1;
                    o0 = bridge.Runtime.cast(o0, api.android.text.Spanned.class);
                    i2 = arg2 + 1;
                    o3 = api.androidx.emoji2.text.EmojiSpan.class;
                    o2 = ((api.android.text.Spanned) o0).getSpans(arg2, i2, o3);
                    o2 = bridge.Runtime.cast(o2, api.androidx.emoji2.text.EmojiSpan[].class);
                    i3 = java.lang.reflect.Array.getLength(o2);
                    if (i3 <= 0) { block = 6; continue; }
                case 5:
                    arg1 = ((Object[]) o2)[i1];
                    iA1 = ((api.android.text.Spanned) o0).getSpanStart(arg1);
                    return iA1;
                case 6:
                    i0 = arg2 + -16;
                    i4 = api.java.lang.Math.max(i1, i0);
                    i0 = ((api.java.lang.CharSequence) arg1).length();
                    i1 = arg2 + 16;
                    i5 = api.java.lang.Math.min(i0, i1);
                    o8 = api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback.$allocate();
                    ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback) o8).$init(arg2);
                    i6 = 0x7fffffff;
                    i7 = 1;
                    o2 = self;
                    o3 = arg1;
                    arg1 = ((api.androidx.emoji2.text.EmojiProcessor) o2).process(o3, i4, i5, i6, i7, o8);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback.class);
                    iA1 = ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessLookupCallback) arg1).start;
                    return iA1;
                case 7:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** process(Ljava/lang/CharSequence;IIIZ)Ljava/lang/CharSequence; */
    public static Object process$2(Object self, Object arg1, int arg2, int arg3, int arg4, int arg5) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o4 = null, o7 = null, oA2 = null, oA3 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i8 = 0, i9 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.androidx.emoji2.text.SpannableBuilder ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.SpannableBuilder.class);
                    ((api.androidx.emoji2.text.SpannableBuilder) o1).beginBatchEdit();
                case 2:
                    o1 = api.androidx.emoji2.text.EmojiSpan.class;
                    if (i0 != 0) { block = 10; continue; }
                case 3:
                    try {
                        i2 = (arg1 instanceof api.android.text.Spannable ? 1 : 0);
                        if (i2 == 0) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 4:
                    try {
                        block = 10; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 5:
                    try {
                        i2 = (arg1 instanceof api.android.text.Spanned ? 1 : 0);
                        if (i2 == 0) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 6:
                    try {
                        o2 = arg1;
                        o2 = bridge.Runtime.cast(o2, api.android.text.Spanned.class);
                        i3 = arg2 + -1;
                        i4 = arg3 + 1;
                        i2 = ((api.android.text.Spanned) o2).nextSpanTransition(i3, i4, o1);
                        if (i2 > arg3) { block = 9; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 7:
                    try {
                        o2 = api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable.$allocate();
                        ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).$init(arg1);
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 8:
                    try {
                        oA2 = caughtError;
                        block = 36; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 9:
                    try {
                        i2 = 0;
                        o2 = null;
                        block = 11; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 10:
                    try {
                        o2 = api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable.$allocate();
                        o3 = arg1;
                        o3 = bridge.Runtime.cast(o3, api.android.text.Spannable.class);
                        ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).$init$2(o3);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 11:
                    try {
                        i3 = 0;
                        o3 = null;
                        if (o2 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 12:
                    try {
                        o4 = ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).getSpans(arg2, arg3, o1);
                        o4 = bridge.Runtime.cast(o4, api.androidx.emoji2.text.EmojiSpan[].class);
                        if (o4 == null) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 13:
                    try {
                        i5 = java.lang.reflect.Array.getLength(o4);
                        if (i5 <= 0) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 14:
                    try {
                        i5 = java.lang.reflect.Array.getLength(o4);
                        i6 = i3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 15:
                    try {
                        if (i6 >= i5) { block = 19; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 16:
                    try {
                        o7 = ((Object[]) o4)[i6];
                        i8 = ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).getSpanStart(o7);
                        i9 = ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).getSpanEnd(o7);
                        if (i8 == arg3) { block = 18; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 17:
                    try {
                        ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).removeSpan(o7);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 18:
                    try {
                        arg2 = api.java.lang.Math.min(i8, arg2);
                        arg3 = api.java.lang.Math.max(i9, arg3);
                        i6 = i6 + 1;
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 19:
                    try {
                        i4 = arg3;
                        if (arg2 == i4) { block = 33; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 20:
                    try {
                        arg3 = ((api.java.lang.CharSequence) arg1).length();
                        if (arg2 < arg3) { block = 22; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 21:
                    try {
                        block = 33; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 22:
                    try {
                        arg3 = 0x7fffffff;
                        if (arg4 == arg3) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 23:
                    try {
                        if (o2 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 24:
                    try {
                        arg3 = ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).length();
                        oA3 = ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) o2).getSpans(i3, arg3, o1);
                        oA3 = bridge.Runtime.cast(oA3, api.androidx.emoji2.text.EmojiSpan[].class);
                        arg3 = java.lang.reflect.Array.getLength(oA3);
                        arg4 = arg4 - arg3;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 25:
                    try {
                        i5 = arg4;
                        o7 = api.androidx.emoji2.text.EmojiProcessor$EmojiProcessAddSpanCallback.$allocate();
                        oA3 = ((api.androidx.emoji2.text.EmojiProcessor) self).mSpanFactory;
                        ((api.androidx.emoji2.text.EmojiProcessor$EmojiProcessAddSpanCallback) o7).$init(o2, oA3);
                        o1 = self;
                        o2 = arg1;
                        i3 = arg2;
                        i6 = arg5;
                        oA2 = ((api.androidx.emoji2.text.EmojiProcessor) o1).process(o2, i3, i4, i5, i6, o7);
                        oA2 = bridge.Runtime.cast(oA2, api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable.class);
                        if (oA2 == null) { block = 30; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 26:
                    try {
                        oA2 = ((api.androidx.emoji2.text.UnprecomputeTextOnModificationSpannable) oA2).getUnwrappedSpannable();
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 8; continue;
                    }
                case 27:
                    if (i0 == 0) { block = 29; continue; }
                case 28:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.text.SpannableBuilder.class);
                    ((api.androidx.emoji2.text.SpannableBuilder) arg1).endBatchEdit();
                case 29:
                    return oA2;
                case 30:
                    if (i0 == 0) { block = 32; continue; }
                case 31:
                    oA2 = arg1;
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.emoji2.text.SpannableBuilder.class);
                    ((api.androidx.emoji2.text.SpannableBuilder) oA2).endBatchEdit();
                case 32:
                    return arg1;
                case 33:
                    if (i0 == 0) { block = 35; continue; }
                case 34:
                    oA2 = arg1;
                    oA2 = bridge.Runtime.cast(oA2, api.androidx.emoji2.text.SpannableBuilder.class);
                    ((api.androidx.emoji2.text.SpannableBuilder) oA2).endBatchEdit();
                case 35:
                    return arg1;
                case 36:
                    if (i0 == 0) { block = 38; continue; }
                case 37:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.text.SpannableBuilder.class);
                    ((api.androidx.emoji2.text.SpannableBuilder) arg1).endBatchEdit();
                case 38:
                    throw (Throwable) oA2;
            }
        }
    }
}
