package lowered.androidx.browser.trusted.sharing;

/** ShareTarget.java (androidx.browser.trusted.sharing.ShareTarget$Params) */
public final class ShareTarget$Params {
    public static final String KEY_FILES = "androidx.browser.trusted.sharing.KEY_FILES";
    public static final String KEY_TEXT = "androidx.browser.trusted.sharing.KEY_TEXT";
    public static final String KEY_TITLE = "androidx.browser.trusted.sharing.KEY_TITLE";
    /** Ljava/util/List; */
    public Object files;
    public String text;
    public String title;

    /** <init>(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V */
    public static void initialize(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.browser.trusted.sharing.ShareTarget$Params) self).title = arg1;
        ((api.androidx.browser.trusted.sharing.ShareTarget$Params) self).text = arg2;
        ((api.androidx.browser.trusted.sharing.ShareTarget$Params) self).files = arg3;
        return;
    }

    /** fromBundle(Landroid/os/Bundle;)Landroidx/browser/trusted/sharing/ShareTarget$Params; */
    public static Object fromBundle(Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = "androidx.browser.trusted.sharing.KEY_FILES";
                    o1 = ((api.android.os.Bundle) arg1).getParcelableArrayList(o1);
                    if (o1 == null) { block = 6; continue; }
                case 3:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.java.util.List) o1).iterator();
                case 4:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o2 = bridge.Runtime.cast(o2, api.android.os.Bundle.class);
                    o2 = api.androidx.browser.trusted.sharing.ShareTarget$FileFormField.fromBundle(o2);
                    ((api.java.util.List) o0).add(o2);
                    block = 4; continue;
                case 6:
                    o1 = api.androidx.browser.trusted.sharing.ShareTarget$Params.$allocate();
                    o2 = "androidx.browser.trusted.sharing.KEY_TITLE";
                    o2 = ((api.android.os.BaseBundle) arg1).getString(o2);
                    o3 = "androidx.browser.trusted.sharing.KEY_TEXT";
                    arg1 = ((api.android.os.BaseBundle) arg1).getString(o3);
                    ((api.androidx.browser.trusted.sharing.ShareTarget$Params) o1).$init(o2, arg1, o0);
                    return o1;
            }
        }
    }

    /** toBundle()Landroid/os/Bundle; */
    public static Object toBundle(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.os.Bundle.$allocate();
                    ((api.android.os.Bundle) o0).$init();
                    o1 = "androidx.browser.trusted.sharing.KEY_TITLE";
                    o2 = ((api.androidx.browser.trusted.sharing.ShareTarget$Params) self).title;
                    ((api.android.os.BaseBundle) o0).putString(o1, o2);
                    o1 = "androidx.browser.trusted.sharing.KEY_TEXT";
                    o2 = ((api.androidx.browser.trusted.sharing.ShareTarget$Params) self).text;
                    ((api.android.os.BaseBundle) o0).putString(o1, o2);
                    o1 = ((api.androidx.browser.trusted.sharing.ShareTarget$Params) self).files;
                    if (o1 == null) { block = 5; continue; }
                case 1:
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = ((api.androidx.browser.trusted.sharing.ShareTarget$Params) self).files;
                    o2 = ((api.java.util.List) o2).iterator();
                case 2:
                    i3 = ((api.java.util.Iterator) o2).hasNext();
                    if (i3 == 0) { block = 4; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) o2).next();
                    o3 = bridge.Runtime.cast(o3, api.androidx.browser.trusted.sharing.ShareTarget$FileFormField.class);
                    o3 = ((api.androidx.browser.trusted.sharing.ShareTarget$FileFormField) o3).toBundle();
                    ((api.java.util.ArrayList) o1).add(o3);
                    block = 2; continue;
                case 4:
                    o2 = "androidx.browser.trusted.sharing.KEY_FILES";
                    ((api.android.os.Bundle) o0).putParcelableArrayList(o2, o1);
                case 5:
                    return o0;
            }
        }
    }
}
