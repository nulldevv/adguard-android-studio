package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.EmojiCompat$ListenerDispatcher */
public final class EmojiCompat$ListenerDispatcher {
    /** Ljava/util/List; */
    public Object mInitCallbacks;
    public int mLoadState;
    /** Ljava/lang/Throwable; */
    public Object mThrowable;

    /** <init>(Landroidx/emoji2/text/EmojiCompat$InitCallback;I)V */
    public static void initialize(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = "initCallback cannot be null";
        arg1 = api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.emoji2.text.EmojiCompat$InitCallback.class);
        arg1 = new api.androidx.emoji2.text.EmojiCompat$InitCallback[] {(api.androidx.emoji2.text.EmojiCompat$InitCallback) arg1};
        arg1 = api.java.util.Arrays.asList(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/util/Collection;I)V */
    public static void initialize$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).$init(arg1, arg2, o0);
        return;
    }

    /** <init>(Ljava/util/Collection;ILjava/lang/Throwable;)V */
    public static void initialize$3(Object self, Object arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null;
        ((api.java.lang.Object) self).$init();
        o0 = "initCallbacks cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init(arg1);
        ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mInitCallbacks = o0;
        ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mLoadState = arg2;
        ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mThrowable = arg3;
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mInitCallbacks;
                    i0 = ((api.java.util.List) o0).size();
                    i1 = ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mLoadState;
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 == i2) { block = 3; continue; }
                case 1:
                    if (i3 >= i0) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mInitCallbacks;
                    o1 = ((api.java.util.List) o1).get(i3);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.EmojiCompat$InitCallback.class);
                    o2 = ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mThrowable;
                    ((api.androidx.emoji2.text.EmojiCompat$InitCallback) o1).onFailed(o2);
                    i3 = i3 + 1;
                    block = 1; continue;
                case 3:
                    if (i3 >= i0) { block = 5; continue; }
                case 4:
                    o1 = ((api.androidx.emoji2.text.EmojiCompat$ListenerDispatcher) self).mInitCallbacks;
                    o1 = ((api.java.util.List) o1).get(i3);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.EmojiCompat$InitCallback.class);
                    ((api.androidx.emoji2.text.EmojiCompat$InitCallback) o1).onInitialized();
                    i3 = i3 + 1;
                    block = 3; continue;
                case 5:
                    return;
            }
        }
    }
}
