package lowered.androidx.core.provider;

/** FontRequestWorker.java (androidx.core.provider.FontRequestWorker$4) */
public final class FontRequestWorker$4 {
    public String val$id;

    /** <init>(Ljava/lang/String;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.core.provider.FontRequestWorker$4) self).val$id = arg1;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** accept(Landroidx/core/provider/FontRequestWorker$TypefaceResult;)V */
    public static void accept(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.core.provider.FontRequestWorker.LOCK;
                    bridge.Runtime.lock(o0);
                case 1:
                    try {
                        o1 = api.androidx.core.provider.FontRequestWorker.PENDING_REPLIES;
                        o2 = ((api.androidx.core.provider.FontRequestWorker$4) self).val$id;
                        o2 = ((api.androidx.collection.SimpleArrayMap) o1).get(o2);
                        o2 = bridge.Runtime.cast(o2, api.java.util.ArrayList.class);
                        if (o2 != null) { block = 4; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    try {
                        bridge.Runtime.unlock(o0);
                        return;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 3:
                    try {
                        arg1 = caughtError;
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 4:
                    try {
                        o3 = ((api.androidx.core.provider.FontRequestWorker$4) self).val$id;
                        ((api.androidx.collection.SimpleArrayMap) o1).remove(o3);
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 5:
                    i0 = 0;
                    o0 = null;
                case 6:
                    i1 = ((api.java.util.ArrayList) o2).size();
                    if (i0 >= i1) { block = 8; continue; }
                case 7:
                    o1 = ((api.java.util.ArrayList) o2).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.core.util.Consumer.class);
                    ((api.androidx.core.util.Consumer) o1).accept(arg1);
                    i0 = i0 + 1;
                    block = 6; continue;
                case 8:
                    return;
                case 9:
                    try {
                        bridge.Runtime.unlock(o0);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 10:
                    throw (Throwable) arg1;
            }
        }
    }

    /** accept(Ljava/lang/Object;)V */
    public static void accept$2(Object self, Object arg1) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.core.provider.FontRequestWorker$TypefaceResult.class);
        ((api.androidx.core.provider.FontRequestWorker$4) self).accept(arg1);
        return;
    }
}
