package androidx.emoji2.text;

import androidx.collection.ArraySet;
import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat$GlyphChecker;
import androidx.emoji2.text.EmojiCompat$InitCallback;
import androidx.emoji2.text.EmojiCompat$MetadataRepoLoader;
import androidx.emoji2.text.EmojiCompat$SpanFactory;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/** EmojiCompat.java */
public abstract class EmojiCompat$Config {
    int[] mEmojiAsDefaultStyleExceptions;
    int mEmojiSpanIndicatorColor = -16711936;
    boolean mEmojiSpanIndicatorEnabled;
    EmojiCompat$GlyphChecker mGlyphChecker;
    Set mInitCallbacks;
    int mMetadataLoadStrategy = 0;
    final EmojiCompat$MetadataRepoLoader mMetadataLoader;
    boolean mReplaceAll;
    EmojiCompat$SpanFactory mSpanFactory;
    boolean mUseEmojiAsDefaultStyle;

    public EmojiCompat$Config(EmojiCompat$MetadataRepoLoader mMetadataLoader) {
        this.mGlyphChecker = new DefaultGlyphChecker();
        Preconditions.checkNotNull(mMetadataLoader, "metadataLoader cannot be null.");
        this.mMetadataLoader = mMetadataLoader;
    }

    public final EmojiCompat$MetadataRepoLoader getMetadataRepoLoader() {
        return this.mMetadataLoader;
    }

    public EmojiCompat$Config registerInitCallback(EmojiCompat$InitCallback initCallback) {
        Preconditions.checkNotNull(initCallback, "initCallback cannot be null");
        if (this.mInitCallbacks == null) {
            this.mInitCallbacks = new ArraySet();
        }

        this.mInitCallbacks.add(initCallback);
        return this;
    }

    public EmojiCompat$Config setEmojiSpanIndicatorColor(int mEmojiSpanIndicatorColor) {
        this.mEmojiSpanIndicatorColor = mEmojiSpanIndicatorColor;
        return this;
    }

    public EmojiCompat$Config setEmojiSpanIndicatorEnabled(boolean mEmojiSpanIndicatorEnabled) {
        this.mEmojiSpanIndicatorEnabled = mEmojiSpanIndicatorEnabled;
        return this;
    }

    public EmojiCompat$Config setGlyphChecker(EmojiCompat$GlyphChecker mGlyphChecker) {
        Preconditions.checkNotNull(mGlyphChecker, "GlyphChecker cannot be null");
        this.mGlyphChecker = mGlyphChecker;
        return this;
    }

    public EmojiCompat$Config setMetadataLoadStrategy(int mMetadataLoadStrategy) {
        this.mMetadataLoadStrategy = mMetadataLoadStrategy;
        return this;
    }

    public EmojiCompat$Config setReplaceAll(boolean mReplaceAll) {
        this.mReplaceAll = mReplaceAll;
        return this;
    }

    public EmojiCompat$Config setSpanFactory(EmojiCompat$SpanFactory mSpanFactory) {
        this.mSpanFactory = mSpanFactory;
        return this;
    }

    public EmojiCompat$Config setUseEmojiAsDefaultStyle(boolean flag) {
        return this.setUseEmojiAsDefaultStyle(flag, null);
    }

    public EmojiCompat$Config setUseEmojiAsDefaultStyle(boolean mUseEmojiAsDefaultStyle, List list) {
        this.mUseEmojiAsDefaultStyle = mUseEmojiAsDefaultStyle;
        if (mUseEmojiAsDefaultStyle && list != null) {
            this.mEmojiAsDefaultStyleExceptions = new int[list.size()];
            Iterator iterator = list.iterator();

            for (int index = 0; iterator.hasNext(); index++) {
                Integer integer = (Integer)iterator.next();
                this.mEmojiAsDefaultStyleExceptions[index] = integer;
            }

            Arrays.sort(this.mEmojiAsDefaultStyleExceptions);
        } else {
            this.mEmojiAsDefaultStyleExceptions = null;
        }

        return this;
    }

    public EmojiCompat$Config unregisterInitCallback(EmojiCompat$InitCallback initCallback) {
        Preconditions.checkNotNull(initCallback, "initCallback cannot be null");
        Set mInitCallbacks = this.mInitCallbacks;
        if (mInitCallbacks != null) {
            mInitCallbacks.remove(initCallback);
        }

        return this;
    }
}
