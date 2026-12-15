package lowered.androidx.preference;

/** TwoStatePreference.java (androidx.preference.TwoStatePreference) */
public final class TwoStatePreference {
    public boolean mChecked;
    public boolean mCheckedSet;
    public boolean mDisableDependentsState;
    /** Ljava/lang/CharSequence; */
    public Object mSummaryOff;
    /** Ljava/lang/CharSequence; */
    public Object mSummaryOn;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.TwoStatePreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.TwoStatePreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.TwoStatePreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.androidx.preference.Preference) self).$init(arg1, arg2, arg3, arg4);
        return;
    }

    /** getDisableDependentsState()Z */
    public static int getDisableDependentsState(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.TwoStatePreference) self).mDisableDependentsState;
        return i0;
    }

    /** getSummaryOff()Ljava/lang/CharSequence; */
    public static Object getSummaryOff(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.TwoStatePreference) self).mSummaryOff;
        return o0;
    }

    /** getSummaryOn()Ljava/lang/CharSequence; */
    public static Object getSummaryOn(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.TwoStatePreference) self).mSummaryOn;
        return o0;
    }

    /** isChecked()Z */
    public static int isChecked(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.TwoStatePreference) self).mChecked;
        return i0;
    }

    /** onClick()V */
    public static void onClick(Object self) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$onClick();
                    i0 = ((api.androidx.preference.TwoStatePreference) self).isChecked();
                    i0 = i0 ^ 1;
                    o1 = api.java.lang.Boolean.valueOf(i0);
                    i1 = ((api.androidx.preference.Preference) self).callChangeListener(o1);
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.TwoStatePreference) self).setChecked(i0);
                case 2:
                    return;
            }
        }
    }

    /** onGetDefaultValue(Landroid/content/res/TypedArray;I)Ljava/lang/Object; */
    public static Object onGetDefaultValue(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        i0 = 0;
        o0 = null;
        iA1 = ((api.android.content.res.TypedArray) arg1).getBoolean(arg2, i0);
        arg1 = api.java.lang.Boolean.valueOf(iA1);
        return arg1;
    }

    /** onRestoreInstanceState(Landroid/os/Parcelable;)V */
    public static void onRestoreInstanceState(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.lang.Object) arg1).$getClass();
                    o1 = api.androidx.preference.TwoStatePreference$SavedState.class;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.TwoStatePreference$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(o0);
                    iA1 = ((api.androidx.preference.TwoStatePreference$SavedState) arg1).mChecked;
                    ((api.androidx.preference.TwoStatePreference) self).setChecked(iA1);
                    return;
                case 4:
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(arg1);
                    return;
            }
        }
    }

    /** onSaveInstanceState()Landroid/os/Parcelable; */
    public static Object onSaveInstanceState(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).$parent$onSaveInstanceState();
                    i1 = ((api.androidx.preference.Preference) self).isPersistent();
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    o1 = api.androidx.preference.TwoStatePreference$SavedState.$allocate();
                    ((api.androidx.preference.TwoStatePreference$SavedState) o1).$init(o0);
                    i0 = ((api.androidx.preference.TwoStatePreference) self).isChecked();
                    ((api.androidx.preference.TwoStatePreference$SavedState) o1).mChecked = i0;
                    return o1;
            }
        }
    }

    /** onSetInitialValue(Ljava/lang/Object;)V */
    public static void onSetInitialValue(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.java.lang.Boolean.FALSE;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    iA1 = ((api.androidx.preference.Preference) self).getPersistedBoolean(iA1);
                    ((api.androidx.preference.TwoStatePreference) self).setChecked(iA1);
                    return;
            }
        }
    }

    /** setChecked(Z)V */
    public static void setChecked(Object self, int arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.TwoStatePreference) self).mChecked;
                    i1 = 1;
                    if (i0 == arg1) { block = 2; continue; }
                case 1:
                    i0 = i1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    i2 = ((api.androidx.preference.TwoStatePreference) self).mCheckedSet;
                    if (i2 != 0) { block = 7; continue; }
                case 5:
                    ((api.androidx.preference.TwoStatePreference) self).mChecked = arg1;
                    ((api.androidx.preference.TwoStatePreference) self).mCheckedSet = i1;
                    ((api.androidx.preference.Preference) self).persistBoolean(arg1);
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    arg1 = ((api.androidx.preference.TwoStatePreference) self).shouldDisableDependents();
                    ((api.androidx.preference.Preference) self).notifyDependencyChange(arg1);
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 7:
                    return;
            }
        }
    }

    /** setDisableDependentsState(Z)V */
    public static void setDisableDependentsState(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.TwoStatePreference) self).mDisableDependentsState = arg1;
        return;
    }

    /** setSummaryOff(I)V */
    public static void setSummaryOff(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.TwoStatePreference) self).setSummaryOff(oA1);
        return;
    }

    /** setSummaryOff(Ljava/lang/CharSequence;)V */
    public static void setSummaryOff$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.TwoStatePreference) self).mSummaryOff = arg1;
                    iA1 = ((api.androidx.preference.TwoStatePreference) self).isChecked();
                    if (iA1 != 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setSummaryOn(I)V */
    public static void setSummaryOn(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.TwoStatePreference) self).setSummaryOn(oA1);
        return;
    }

    /** setSummaryOn(Ljava/lang/CharSequence;)V */
    public static void setSummaryOn$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.TwoStatePreference) self).mSummaryOn = arg1;
                    iA1 = ((api.androidx.preference.TwoStatePreference) self).isChecked();
                    if (iA1 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** shouldDisableDependents()Z */
    public static int shouldDisableDependents(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.TwoStatePreference) self).mDisableDependentsState;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.preference.TwoStatePreference) self).mChecked;
                    if (i0 != 0) { block = 6; continue; }
                case 2:
                    block = 5; continue;
                case 3:
                    i0 = ((api.androidx.preference.TwoStatePreference) self).mChecked;
                    if (i0 != 0) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i0 = ((api.androidx.preference.Preference) self).$parent$shouldDisableDependents();
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    i0 = 1;
                    block = 8; continue;
                case 7:
                    i0 = 0;
                    o0 = null;
                case 8:
                    return i0;
            }
        }
    }

    /** syncSummaryView(Landroid/view/View;)V */
    public static void syncSummaryView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.widget.TextView ? 1 : 0);
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    i0 = ((api.androidx.preference.TwoStatePreference) self).mChecked;
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.preference.TwoStatePreference) self).mSummaryOn;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.preference.TwoStatePreference) self).mSummaryOn;
                    ((api.android.widget.TextView) arg1).setText(o0);
                case 5:
                    i0 = i1;
                    block = 10; continue;
                case 6:
                    i0 = ((api.androidx.preference.TwoStatePreference) self).mChecked;
                    if (i0 != 0) { block = 9; continue; }
                case 7:
                    o0 = ((api.androidx.preference.TwoStatePreference) self).mSummaryOff;
                    i0 = api.android.text.TextUtils.isEmpty(o0);
                    if (i0 != 0) { block = 9; continue; }
                case 8:
                    o0 = ((api.androidx.preference.TwoStatePreference) self).mSummaryOff;
                    ((api.android.widget.TextView) arg1).setText(o0);
                    block = 5; continue;
                case 9:
                    i0 = 1;
                case 10:
                    if (i0 == 0) { block = 13; continue; }
                case 11:
                    o2 = ((api.androidx.preference.Preference) self).getSummary();
                    i3 = api.android.text.TextUtils.isEmpty(o2);
                    if (i3 != 0) { block = 13; continue; }
                case 12:
                    ((api.android.widget.TextView) arg1).setText(o2);
                    i0 = i1;
                case 13:
                    if (i0 != 0) { block = 15; continue; }
                case 14:
                    block = 16; continue;
                case 15:
                    i1 = 8;
                case 16:
                    i0 = ((api.android.view.View) arg1).getVisibility();
                    if (i1 == i0) { block = 18; continue; }
                case 17:
                    ((api.android.view.View) arg1).setVisibility(i1);
                case 18:
                    return;
            }
        }
    }

    /** syncSummaryView(Landroidx/preference/PreferenceViewHolder;)V */
    public static void syncSummaryView$2(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 0x1020010;
        arg1 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i0);
        ((api.androidx.preference.TwoStatePreference) self).syncSummaryView(arg1);
        return;
    }
}
