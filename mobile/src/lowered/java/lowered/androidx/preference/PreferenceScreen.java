package lowered.androidx.preference;

/** androidx.preference.PreferenceScreen */
public final class PreferenceScreen {
    public boolean mShouldUseGeneratedIds;

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = api.androidx.preference.R$attr.preferenceScreenStyle;
        i1 = 0x101008b;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.PreferenceGroup) self).$init(arg1, arg2, i0);
        iA1 = 1;
        ((api.androidx.preference.PreferenceScreen) self).mShouldUseGeneratedIds = iA1;
        return;
    }

    /** isOnSameScreenAsChildren()Z */
    public static int isOnSameScreenAsChildren(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** onClick()V */
    public static void onClick(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).getIntent();
                    if (o0 != null) { block = 6; continue; }
                case 1:
                    o0 = ((api.androidx.preference.Preference) self).getFragment();
                    if (o0 != null) { block = 6; continue; }
                case 2:
                    i0 = ((api.androidx.preference.PreferenceGroup) self).getPreferenceCount();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    block = 6; continue;
                case 4:
                    o0 = ((api.androidx.preference.Preference) self).getPreferenceManager();
                    o0 = ((api.androidx.preference.PreferenceManager) o0).getOnNavigateToScreenListener();
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    ((api.androidx.preference.PreferenceManager$OnNavigateToScreenListener) o0).onNavigateToScreen(self);
                case 6:
                    return;
            }
        }
    }

    /** setShouldUseGeneratedIds(Z)V */
    public static void setShouldUseGeneratedIds(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.PreferenceGroup) self).isAttached();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.PreferenceScreen) self).mShouldUseGeneratedIds = arg1;
                    return;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = "Cannot change the usage of generated IDs while attached to the preference hierarchy";
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** shouldUseGeneratedIds()Z */
    public static int shouldUseGeneratedIds(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.PreferenceScreen) self).mShouldUseGeneratedIds;
        return i0;
    }
}
