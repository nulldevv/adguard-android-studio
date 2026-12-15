package androidx.emoji2.text;

import androidx.core.util.Preconditions;
import androidx.emoji2.text.EmojiCompat$InitCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;

/** EmojiCompat.java */
class EmojiCompat$ListenerDispatcher implements Runnable {
    private final List mInitCallbacks;
    private final int mLoadState;
    private final Throwable mThrowable;

    public EmojiCompat$ListenerDispatcher(EmojiCompat$InitCallback initCallback, int number) {
        this(Arrays.asList((EmojiCompat$InitCallback)Preconditions.checkNotNull(initCallback, "initCallback cannot be null")), number, null);
    }

    public EmojiCompat$ListenerDispatcher(Collection collection, int number) {
        this(collection, number, null);
    }

    public EmojiCompat$ListenerDispatcher(Collection collection, int mLoadState, Throwable mThrowable) {
        Preconditions.checkNotNull(collection, "initCallbacks cannot be null");
        this.mInitCallbacks = new ArrayList(collection);
        this.mLoadState = mLoadState;
        this.mThrowable = mThrowable;
    }

    public void run() {
        int number = this.mInitCallbacks.size();
        int mLoadState = this.mLoadState;
        int number2 = 0;
        byte octet = 0;
        if (mLoadState != 1) {
            for (int index = octet; index < number; index++) {
                ((EmojiCompat$InitCallback)this.mInitCallbacks.get(index)).onFailed(this.mThrowable);
            }
        } else {
            while (number2 < number) {
                ((EmojiCompat$InitCallback)this.mInitCallbacks.get(number2)).onInitialized();
                number2++;
            }
        }
    }
}
