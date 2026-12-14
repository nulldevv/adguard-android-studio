package lowered.androidx.core.content.pm;

/** androidx.core.content.pm.ShortcutManagerCompat$Api25Impl */
public final class ShortcutManagerCompat$Api25Impl {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** getShortcutInfoWithLowestRank(Ljava/util/List;)Ljava/lang/String; */
    public static Object getShortcutInfoWithLowestRank(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i0 = -1;
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 4; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.content.pm.ShortcutInfo.class);
                    i3 = ((api.android.content.pm.ShortcutInfo) o2).getRank();
                    if (i3 <= i0) { block = 1; continue; }
                case 3:
                    o0 = ((api.android.content.pm.ShortcutInfo) o2).getId();
                    i1 = ((api.android.content.pm.ShortcutInfo) o2).getRank();
                    i4 = i1;
                    o1 = o0;
                    i0 = i4;
                    block = 1; continue;
                case 4:
                    return o1;
            }
        }
    }
}
