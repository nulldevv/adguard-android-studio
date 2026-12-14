package androidx.emoji2.text;

/** EmojiProcessor.java */
final class EmojiProcessor$ProcessorSm {
    private static final int STATE_DEFAULT = 1;
    private static final int STATE_WALKING = 2;
    private int mCurrentDepth;
    private androidx.emoji2.text.MetadataRepo$Node mCurrentNode;
    private final int[] mEmojiAsDefaultStyleExceptions;
    private androidx.emoji2.text.MetadataRepo$Node mFlushNode;
    private int mLastCodepoint;
    private final androidx.emoji2.text.MetadataRepo$Node mRootNode;
    private int mState;
    private final boolean mUseEmojiAsDefaultStyle;

    public EmojiProcessor$ProcessorSm(androidx.emoji2.text.MetadataRepo$Node node, boolean flag, int[] array) {
        this.mState = 1;
        this.mRootNode = node;
        this.mCurrentNode = node;
        this.mUseEmojiAsDefaultStyle = flag;
        this.mEmojiAsDefaultStyleExceptions = array;
    }

    private static boolean isEmojiStyle(int value) {
        if (value != 65039) {
            return false;
        }
        return true;
    }

    private static boolean isTextStyle(int value) {
        if (value != 65038) {
            return false;
        }
        return true;
    }

    private int reset() {
        this.mState = 1;
        androidx.emoji2.text.MetadataRepo$Node node = this.mRootNode;
        this.mCurrentNode = node;
        this.mCurrentDepth = 0;
        return 1;
    }

    private boolean shouldUseEmojiPresentationStyleForSingleCodepoint() {
        androidx.emoji2.text.MetadataRepo$Node node = this.mCurrentNode;
        androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer = node.getData();
        boolean flag = typefaceEmojiRasterizer.isDefaultEmoji();
        if (!flag) {
            int value = this.mLastCodepoint;
            boolean flag2 = androidx.emoji2.text.EmojiProcessor$ProcessorSm.isEmojiStyle(value);
            if (!flag2) {
                boolean flag3 = this.mUseEmojiAsDefaultStyle;
                if (!flag3) {
                    return false;
                }
                int[] array = this.mEmojiAsDefaultStyleExceptions;
                if (array != null) {
                    androidx.emoji2.text.MetadataRepo$Node node2 = this.mCurrentNode;
                    androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer2 = node2.getData();
                    int value2 = typefaceEmojiRasterizer2.getCodepointAt(0);
                    int[] array2 = this.mEmojiAsDefaultStyleExceptions;
                    int value3 = java.util.Arrays.binarySearch(array2, value2);
                    if (value3 >= 0) {
                        return false;
                    }
                    return true;
                }
                return true;
            }
            return true;
        }
        return true;
    }

    public int check(int value) {
        androidx.emoji2.text.MetadataRepo$Node node = this.mCurrentNode;
        androidx.emoji2.text.MetadataRepo$Node node2 = node.get(value);
        int value2 = this.mState;
        if (value2 == 2) {
            if (node2 == null) {
                boolean flag = androidx.emoji2.text.EmojiProcessor$ProcessorSm.isTextStyle(value);
                if (!flag) {
                    boolean flag2 = androidx.emoji2.text.EmojiProcessor$ProcessorSm.isEmojiStyle(value);
                    if (!flag2) {
                        androidx.emoji2.text.MetadataRepo$Node node3 = this.mCurrentNode;
                        androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer = node3.getData();
                        if (typefaceEmojiRasterizer == null) {
                            int value3 = this.reset();
                            this.mLastCodepoint = value;
                            return value3;
                        }
                        int value4 = this.mCurrentDepth;
                        if (value4 != 1) {
                            androidx.emoji2.text.MetadataRepo$Node node4 = this.mCurrentNode;
                            this.mFlushNode = node4;
                            this.reset();
                            this.mLastCodepoint = value;
                            return 3;
                        }
                        boolean flag3 = this.shouldUseEmojiPresentationStyleForSingleCodepoint();
                        if (!flag3) {
                            int value5 = this.reset();
                            this.mLastCodepoint = value;
                            return value5;
                        }
                        androidx.emoji2.text.MetadataRepo$Node node5 = this.mCurrentNode;
                        this.mFlushNode = node5;
                        this.reset();
                        this.mLastCodepoint = value;
                        return 3;
                    }
                    this.mLastCodepoint = value;
                    return 2;
                }
                int value6 = this.reset();
                this.mLastCodepoint = value;
                return value6;
            }
            this.mCurrentNode = node2;
            int value7 = this.mCurrentDepth;
            int value8 = (value7 + 1);
            this.mCurrentDepth = value8;
            this.mLastCodepoint = value;
            return 2;
        }
        if (node2 != null) {
            this.mState = 2;
            this.mCurrentNode = node2;
            this.mCurrentDepth = 1;
            this.mLastCodepoint = value;
            return 2;
        }
        int value9 = this.reset();
        this.mLastCodepoint = value;
        return value9;
    }

    public androidx.emoji2.text.TypefaceEmojiRasterizer getCurrentMetadata() {
        androidx.emoji2.text.MetadataRepo$Node node = this.mCurrentNode;
        return node.getData();
    }

    public androidx.emoji2.text.TypefaceEmojiRasterizer getFlushMetadata() {
        androidx.emoji2.text.MetadataRepo$Node node = this.mFlushNode;
        return node.getData();
    }

    public boolean isInFlushableState() {
        int value = this.mState;
        if (value != 2) {
            return false;
        }
        androidx.emoji2.text.MetadataRepo$Node node = this.mCurrentNode;
        androidx.emoji2.text.TypefaceEmojiRasterizer typefaceEmojiRasterizer = node.getData();
        if (typefaceEmojiRasterizer == null) {
            return false;
        }
        int value2 = this.mCurrentDepth;
        if (value2 > 1) {
            return true;
        }
        boolean flag = this.shouldUseEmojiPresentationStyleForSingleCodepoint();
        if (!flag) {
            return false;
        }
        return true;
    }
}
