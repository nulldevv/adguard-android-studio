package lowered.androidx.preference;

/** androidx.preference.PreferenceCategory */
public final class PreferenceCategory {

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceCategory) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.preference.R$attr.preferenceCategoryStyle;
        i1 = 0x101008c;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.PreferenceCategory) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceCategory) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.preference.PreferenceGroup) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** isEnabled()Z */
    public static int isEnabled(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        return i0;
    }

    /** onBindViewHolder(Landroidx/preference/PreferenceViewHolder;)V */
    public static void onBindViewHolder(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        ((api.androidx.preference.Preference) self).$parent$onBindViewHolder(arg1);
        arg1 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        i0 = 1;
        ((api.android.view.View) arg1).setAccessibilityHeading(i0);
        return;
    }

    /** shouldDisableDependents()Z */
    public static int shouldDisableDependents(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.Preference) self).$parent$isEnabled();
        i0 = i0 ^ 1;
        return i0;
    }
}
