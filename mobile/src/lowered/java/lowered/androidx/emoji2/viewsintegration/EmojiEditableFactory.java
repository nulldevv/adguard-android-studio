package lowered.androidx.emoji2.viewsintegration;

/** EmojiEditableFactory.java (androidx.emoji2.viewsintegration.EmojiEditableFactory) */
public final class EmojiEditableFactory {
    /** Ljava/lang/Object; */
    public static Object INSTANCE_LOCK;
    /** Landroid/text/Editable$Factory; */
    public static volatile Object sInstance;
    /** Ljava/lang/Class; */
    public static Object sWatcherClass;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.java.lang.Object.$allocate();
        ((api.java.lang.Object) o0).$init();
        api.androidx.emoji2.viewsintegration.EmojiEditableFactory.INSTANCE_LOCK = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.android.text.Editable$Factory) self).$init();
                case 1:
                    try {
                        o0 = "android.text.DynamicLayout$ChangeWatcher";
                        o1 = api.androidx.emoji2.viewsintegration.EmojiEditableFactory.class;
                        o1 = ((api.java.lang.Class) o1).getClassLoader();
                        i2 = 0;
                        o2 = null;
                        o0 = api.java.lang.Class.forName(o0, i2, o1);
                        api.androidx.emoji2.viewsintegration.EmojiEditableFactory.sWatcherClass = o0;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 2; continue;
                    }
                case 2:
                    return;
            }
        }
    }

    /** getInstance()Landroid/text/Editable$Factory; */
    public static Object getInstance() throws Throwable {
        Object o0 = null, o1 = null;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance;
                    if (o0 != null) { block = 8; continue; }
                case 1:
                    o0 = api.androidx.emoji2.viewsintegration.EmojiEditableFactory.INSTANCE_LOCK;
                    bridge.Runtime.lock(o0);
                case 2:
                    try {
                        o1 = api.androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance;
                        if (o1 != null) { block = 5; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 3:
                    try {
                        o1 = api.androidx.emoji2.viewsintegration.EmojiEditableFactory.$allocate();
                        ((api.androidx.emoji2.viewsintegration.EmojiEditableFactory) o1).$init();
                        api.androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance = o1;
                        block = 5; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 4:
                    try {
                        o1 = caughtError;
                        block = 6; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 5:
                    try {
                        bridge.Runtime.unlock(o0);
                        block = 8; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 6:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 4; continue;
                    }
                case 7:
                    throw (Throwable) o1;
                case 8:
                    o0 = api.androidx.emoji2.viewsintegration.EmojiEditableFactory.sInstance;
                    return o0;
            }
        }
    }

    /** newEditable(Ljava/lang/CharSequence;)Landroid/text/Editable; */
    public static Object newEditable(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.emoji2.viewsintegration.EmojiEditableFactory.sWatcherClass;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.emoji2.text.SpannableBuilder.create(o0, arg1);
                    return arg1;
                case 2:
                    arg1 = ((api.android.text.Editable$Factory) self).$parent$newEditable(arg1);
                    return arg1;
            }
        }
    }
}
