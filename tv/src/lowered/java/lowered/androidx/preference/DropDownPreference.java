package lowered.androidx.preference;

/** DropDownPreference.java (androidx.preference.DropDownPreference) */
public final class DropDownPreference {
    /** Landroid/widget/ArrayAdapter; */
    public Object mAdapter;
    /** Landroid/content/Context; */
    public Object mContext;
    /** Landroid/widget/AdapterView$OnItemSelectedListener; */
    public Object mItemSelectedListener;
    /** Landroid/widget/Spinner; */
    public Object mSpinner;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.DropDownPreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.preference.R$attr.dropdownPreferenceStyle;
        ((api.androidx.preference.DropDownPreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.DropDownPreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.preference.ListPreference) self).$init(arg1, arg2, arg3, arg4);
        arg2 = api.androidx.preference.DropDownPreference$1.$allocate();
        ((api.androidx.preference.DropDownPreference$1) arg2).$init(self);
        ((api.androidx.preference.DropDownPreference) self).mItemSelectedListener = arg2;
        ((api.androidx.preference.DropDownPreference) self).mContext = arg1;
        arg1 = ((api.androidx.preference.DropDownPreference) self).createAdapter();
        ((api.androidx.preference.DropDownPreference) self).mAdapter = arg1;
        ((api.androidx.preference.DropDownPreference) self).updateEntries();
        return;
    }

    /** findSpinnerIndexOfValue(Ljava/lang/String;)I */
    public static int findSpinnerIndexOfValue(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.ListPreference) self).getEntryValues();
                    if (arg1 == null) { block = 7; continue; }
                case 1:
                    if (o0 == null) { block = 7; continue; }
                case 2:
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i1 = i1 + -1;
                case 3:
                    if (i1 < 0) { block = 7; continue; }
                case 4:
                    o2 = ((Object[]) o0)[i1];
                    o2 = ((api.java.lang.CharSequence) o2).$toString();
                    i2 = api.android.text.TextUtils.$equals(o2, arg1);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    return i1;
                case 6:
                    i1 = i1 + -1;
                    block = 3; continue;
                case 7:
                    iA1 = -1;
                    return iA1;
            }
        }
    }

    /** updateEntries()V */
    public static void updateEntries(Object self) throws Throwable {
        Object o0 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.DropDownPreference) self).mAdapter;
                    ((api.android.widget.ArrayAdapter) o0).clear();
                    o0 = ((api.androidx.preference.ListPreference) self).getEntries();
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.preference.ListPreference) self).getEntries();
                    i1 = java.lang.reflect.Array.getLength(o0);
                    i2 = 0;
                    o2 = null;
                case 2:
                    if (i2 >= i1) { block = 4; continue; }
                case 3:
                    o3 = ((Object[]) o0)[i2];
                    o4 = ((api.androidx.preference.DropDownPreference) self).mAdapter;
                    o3 = ((api.java.lang.CharSequence) o3).$toString();
                    ((api.android.widget.ArrayAdapter) o4).add(o3);
                    i2 = i2 + 1;
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** createAdapter()Landroid/widget/ArrayAdapter; */
    public static Object createAdapter(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i2 = 0;
        o0 = api.android.widget.ArrayAdapter.$allocate();
        o1 = ((api.androidx.preference.DropDownPreference) self).mContext;
        i2 = 0x1090009;
        ((api.android.widget.ArrayAdapter) o0).$init(o1, i2);
        return o0;
    }

    /** notifyChanged()V */
    public static void notifyChanged(Object self) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$notifyChanged();
                    o0 = ((api.androidx.preference.DropDownPreference) self).mAdapter;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    ((api.android.widget.ArrayAdapter) o0).notifyDataSetChanged();
                case 2:
                    return;
            }
        }
    }

    /** onBindViewHolder(Landroidx/preference/PreferenceViewHolder;)V */
    public static void onBindViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
        i1 = api.androidx.preference.R$id.spinner;
        o0 = ((api.android.view.View) o0).findViewById(i1);
        o0 = bridge.Runtime.cast(o0, api.android.widget.Spinner.class);
        ((api.androidx.preference.DropDownPreference) self).mSpinner = o0;
        o1 = ((api.androidx.preference.DropDownPreference) self).mAdapter;
        ((api.android.widget.Spinner) o0).setAdapter(o1);
        o0 = ((api.androidx.preference.DropDownPreference) self).mSpinner;
        o1 = ((api.androidx.preference.DropDownPreference) self).mItemSelectedListener;
        ((api.android.widget.AdapterView) o0).setOnItemSelectedListener(o1);
        o0 = ((api.androidx.preference.DropDownPreference) self).mSpinner;
        o1 = ((api.androidx.preference.ListPreference) self).getValue();
        i1 = ((api.androidx.preference.DropDownPreference) self).findSpinnerIndexOfValue(o1);
        ((api.android.widget.AdapterView) o0).setSelection(i1);
        ((api.androidx.preference.Preference) self).$parent$onBindViewHolder(arg1);
        return;
    }

    /** onClick()V */
    public static void onClick(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.DropDownPreference) self).mSpinner;
        ((api.android.widget.Spinner) o0).performClick();
        return;
    }

    /** setEntries([Ljava/lang/CharSequence;)V */
    public static void setEntries(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.ListPreference) self).$parent$setEntries(arg1);
        ((api.androidx.preference.DropDownPreference) self).updateEntries();
        return;
    }

    /** setValueIndex(I)V */
    public static void setValueIndex(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.ListPreference) self).getEntryValues();
        oA1 = ((Object[]) o0)[arg1];
        oA1 = ((api.java.lang.CharSequence) oA1).$toString();
        ((api.androidx.preference.ListPreference) self).setValue(oA1);
        return;
    }
}
