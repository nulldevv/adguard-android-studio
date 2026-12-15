package lowered.androidx.preference;

/** ExpandButton.java (androidx.preference.ExpandButton) */
public final class ExpandButton {
    public long mId;

    /** <init>(Landroid/content/Context;Ljava/util/List;J)V */
    public static void initialize(Object self, Object arg1, Object arg2, long arg3) throws Throwable {
        long lA1 = 0L;
        ((api.androidx.preference.Preference) self).$init(arg1);
        ((api.androidx.preference.ExpandButton) self).initLayout();
        ((api.androidx.preference.ExpandButton) self).setSummary(arg2);
        lA1 = 1000000L;
        arg3 = arg3 + lA1;
        ((api.androidx.preference.ExpandButton) self).mId = arg3;
        return;
    }

    /** initLayout()V */
    public static void initLayout(Object self) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.preference.R$layout.expand_button;
        ((api.androidx.preference.Preference) self).setLayoutResource(i0);
        i0 = api.androidx.preference.R$drawable.ic_arrow_down_24dp;
        ((api.androidx.preference.Preference) self).setIcon(i0);
        i0 = api.androidx.preference.R$string.expand_button_title;
        ((api.androidx.preference.Preference) self).setTitle(i0);
        i0 = 999;
        ((api.androidx.preference.Preference) self).setOrder(i0);
        return;
    }

    /** setSummary(Ljava/util/List;)V */
    public static void setSummary(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i1 = 0, i2 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    arg1 = ((api.java.util.List) arg1).iterator();
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i2 == 0) { block = 12; continue; }
                case 2:
                    o2 = ((api.java.util.Iterator) arg1).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.preference.Preference.class);
                    o3 = ((api.androidx.preference.Preference) o2).getTitle();
                    i4 = (o2 instanceof api.androidx.preference.PreferenceGroup ? 1 : 0);
                    if (i4 == 0) { block = 5; continue; }
                case 3:
                    i5 = api.android.text.TextUtils.isEmpty(o3);
                    if (i5 != 0) { block = 5; continue; }
                case 4:
                    o5 = o2;
                    o5 = bridge.Runtime.cast(o5, api.androidx.preference.PreferenceGroup.class);
                    ((api.java.util.List) o0).add(o5);
                case 5:
                    o5 = ((api.androidx.preference.Preference) o2).getParent();
                    i5 = ((api.java.util.List) o0).contains(o5);
                    if (i5 == 0) { block = 8; continue; }
                case 6:
                    if (i4 == 0) { block = 1; continue; }
                case 7:
                    o2 = bridge.Runtime.cast(o2, api.androidx.preference.PreferenceGroup.class);
                    ((api.java.util.List) o0).add(o2);
                    block = 1; continue;
                case 8:
                    i2 = api.android.text.TextUtils.isEmpty(o3);
                    if (i2 != 0) { block = 1; continue; }
                case 9:
                    if (o1 != null) { block = 11; continue; }
                case 10:
                    o1 = o3;
                    block = 1; continue;
                case 11:
                    o2 = ((api.androidx.preference.Preference) self).getContext();
                    i4 = api.androidx.preference.R$string.summary_collapsed_preference_list;
                    o1 = new api.java.lang.Object[] {(api.java.lang.Object) o1, (api.java.lang.Object) o3};
                    o1 = ((api.android.content.Context) o2).getString(i4, o1);
                    block = 1; continue;
                case 12:
                    ((api.androidx.preference.Preference) self).setSummary(o1);
                    return;
            }
        }
    }

    /** getId()J */
    public static long getId(Object self) throws Throwable {
        long l0 = 0L;
        l0 = ((api.androidx.preference.ExpandButton) self).mId;
        return l0;
    }

    /** onBindViewHolder(Landroidx/preference/PreferenceViewHolder;)V */
    public static void onBindViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.preference.Preference) self).$parent$onBindViewHolder(arg1);
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.PreferenceViewHolder) arg1).setDividerAllowedAbove(i0);
        return;
    }
}
