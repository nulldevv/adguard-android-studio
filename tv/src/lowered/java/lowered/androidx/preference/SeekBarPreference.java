package lowered.androidx.preference;

/** SeekBarPreference.java (androidx.preference.SeekBarPreference) */
public final class SeekBarPreference {
    public static final String TAG = "SeekBarPreference";
    public boolean mAdjustable;
    public int mMax;
    public int mMin;
    /** Landroid/widget/SeekBar; */
    public Object mSeekBar;
    /** Landroid/widget/SeekBar$OnSeekBarChangeListener; */
    public Object mSeekBarChangeListener;
    public int mSeekBarIncrement;
    /** Landroid/view/View$OnKeyListener; */
    public Object mSeekBarKeyListener;
    public int mSeekBarValue;
    /** Landroid/widget/TextView; */
    public Object mSeekBarValueTextView;
    public boolean mShowSeekBarValue;
    public boolean mTrackingTouch;
    public boolean mUpdatesContinuously;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.SeekBarPreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        i0 = api.androidx.preference.R$attr.seekBarPreferenceStyle;
        ((api.androidx.preference.SeekBarPreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.SeekBarPreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA3 = null;
        int iA2 = 0;
        ((api.androidx.preference.Preference) self).$init(arg1, arg2, arg3, arg4);
        o0 = api.androidx.preference.SeekBarPreference$1.$allocate();
        ((api.androidx.preference.SeekBarPreference$1) o0).$init(self);
        ((api.androidx.preference.SeekBarPreference) self).mSeekBarChangeListener = o0;
        o0 = api.androidx.preference.SeekBarPreference$2.$allocate();
        ((api.androidx.preference.SeekBarPreference$2) o0).$init(self);
        ((api.androidx.preference.SeekBarPreference) self).mSeekBarKeyListener = o0;
        o0 = api.androidx.preference.R$styleable.SeekBarPreference;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
        iA2 = api.androidx.preference.R$styleable.SeekBarPreference_min;
        arg3 = 0;
        oA3 = null;
        iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg3);
        ((api.androidx.preference.SeekBarPreference) self).mMin = iA2;
        iA2 = api.androidx.preference.R$styleable.SeekBarPreference_android_max;
        arg4 = 100;
        iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg4);
        ((api.androidx.preference.SeekBarPreference) self).setMax(iA2);
        iA2 = api.androidx.preference.R$styleable.SeekBarPreference_seekBarIncrement;
        iA2 = ((api.android.content.res.TypedArray) arg1).getInt(iA2, arg3);
        ((api.androidx.preference.SeekBarPreference) self).setSeekBarIncrement(iA2);
        iA2 = api.androidx.preference.R$styleable.SeekBarPreference_adjustable;
        arg4 = 1;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, arg4);
        ((api.androidx.preference.SeekBarPreference) self).mAdjustable = iA2;
        iA2 = api.androidx.preference.R$styleable.SeekBarPreference_showSeekBarValue;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, arg3);
        ((api.androidx.preference.SeekBarPreference) self).mShowSeekBarValue = iA2;
        iA2 = api.androidx.preference.R$styleable.SeekBarPreference_updatesContinuously;
        iA2 = ((api.android.content.res.TypedArray) arg1).getBoolean(iA2, arg3);
        ((api.androidx.preference.SeekBarPreference) self).mUpdatesContinuously = iA2;
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** setValueInternal(IZ)V */
    public static void setValueInternal(Object self, int arg1, int arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMax;
                    if (arg1 <= i0) { block = 4; continue; }
                case 3:
                    arg1 = i0;
                case 4:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
                    if (arg1 == i0) { block = 7; continue; }
                case 5:
                    ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue = arg1;
                    ((api.androidx.preference.SeekBarPreference) self).updateLabelValue(arg1);
                    ((api.androidx.preference.Preference) self).persistInt(arg1);
                    if (arg2 == 0) { block = 7; continue; }
                case 6:
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 7:
                    return;
            }
        }
    }

    /** getMax()I */
    public static int getMax(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.SeekBarPreference) self).mMax;
        return i0;
    }

    /** getMin()I */
    public static int getMin(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.SeekBarPreference) self).mMin;
        return i0;
    }

    /** getSeekBarIncrement()I */
    public static int getSeekBarIncrement(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarIncrement;
        return i0;
    }

    /** getShowSeekBarValue()Z */
    public static int getShowSeekBarValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.SeekBarPreference) self).mShowSeekBarValue;
        return i0;
    }

    /** getUpdatesContinuously()Z */
    public static int getUpdatesContinuously(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.SeekBarPreference) self).mUpdatesContinuously;
        return i0;
    }

    /** getValue()I */
    public static int getValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
        return i0;
    }

    /** isAdjustable()Z */
    public static int isAdjustable(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.preference.SeekBarPreference) self).mAdjustable;
        return i0;
    }

    /** onBindViewHolder(Landroidx/preference/PreferenceViewHolder;)V */
    public static void onBindViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.preference.Preference) self).$parent$onBindViewHolder(arg1);
                    o0 = ((api.androidx.recyclerview.widget.RecyclerView$ViewHolder) arg1).itemView;
                    o1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarKeyListener;
                    ((api.android.view.View) o0).setOnKeyListener(o1);
                    i0 = api.androidx.preference.R$id.seekbar;
                    o0 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i0);
                    o0 = bridge.Runtime.cast(o0, api.android.widget.SeekBar.class);
                    ((api.androidx.preference.SeekBarPreference) self).mSeekBar = o0;
                    i0 = api.androidx.preference.R$id.seekbar_value;
                    arg1 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.TextView.class);
                    ((api.androidx.preference.SeekBarPreference) self).mSeekBarValueTextView = arg1;
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mShowSeekBarValue;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    block = 3; continue;
                case 2:
                    i0 = 8;
                    ((api.android.view.View) arg1).setVisibility(i0);
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.preference.SeekBarPreference) self).mSeekBarValueTextView = arg1;
                case 3:
                    arg1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBar;
                    if (arg1 != null) { block = 5; continue; }
                case 4:
                    arg1 = "SeekBarPreference";
                    o0 = "SeekBar view is null in onBindViewHolder.";
                    api.io.sentry.android.core.SentryLogcatAdapter.d(arg1, o0);
                    return;
                case 5:
                    o0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarChangeListener;
                    ((api.android.widget.SeekBar) arg1).setOnSeekBarChangeListener(o0);
                    arg1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBar;
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMax;
                    i1 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    i0 = i0 - i1;
                    ((api.android.widget.ProgressBar) arg1).setMax(i0);
                    iA1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarIncrement;
                    if (iA1 == 0) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBar;
                    ((api.android.widget.AbsSeekBar) o0).setKeyProgressIncrement(iA1);
                    block = 8; continue;
                case 7:
                    arg1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBar;
                    iA1 = ((api.android.widget.AbsSeekBar) arg1).getKeyProgressIncrement();
                    ((api.androidx.preference.SeekBarPreference) self).mSeekBarIncrement = iA1;
                case 8:
                    arg1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBar;
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
                    i1 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    i0 = i0 - i1;
                    ((api.android.widget.ProgressBar) arg1).setProgress(i0);
                    iA1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
                    ((api.androidx.preference.SeekBarPreference) self).updateLabelValue(iA1);
                    arg1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBar;
                    i0 = ((api.androidx.preference.Preference) self).isEnabled();
                    ((api.android.view.View) arg1).setEnabled(i0);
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
        iA1 = ((api.android.content.res.TypedArray) arg1).getInt(arg2, i0);
        arg1 = api.java.lang.Integer.valueOf(iA1);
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
                    o1 = api.androidx.preference.SeekBarPreference$SavedState.class;
                    i0 = ((api.java.lang.Object) o0).$equals(o1);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    block = 4; continue;
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.preference.SeekBarPreference$SavedState.class);
                    o0 = ((api.android.view.AbsSavedState) arg1).getSuperState();
                    ((api.androidx.preference.Preference) self).$parent$onRestoreInstanceState(o0);
                    i0 = ((api.androidx.preference.SeekBarPreference$SavedState) arg1).mSeekBarValue;
                    ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue = i0;
                    i0 = ((api.androidx.preference.SeekBarPreference$SavedState) arg1).mMin;
                    ((api.androidx.preference.SeekBarPreference) self).mMin = i0;
                    iA1 = ((api.androidx.preference.SeekBarPreference$SavedState) arg1).mMax;
                    ((api.androidx.preference.SeekBarPreference) self).mMax = iA1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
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
                    o1 = api.androidx.preference.SeekBarPreference$SavedState.$allocate();
                    ((api.androidx.preference.SeekBarPreference$SavedState) o1).$init(o0);
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
                    ((api.androidx.preference.SeekBarPreference$SavedState) o1).mSeekBarValue = i0;
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    ((api.androidx.preference.SeekBarPreference$SavedState) o1).mMin = i0;
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMax;
                    ((api.androidx.preference.SeekBarPreference$SavedState) o1).mMax = i0;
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
                    iA1 = 0;
                    arg1 = null;
                    arg1 = api.java.lang.Integer.valueOf(iA1);
                case 2:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    iA1 = ((api.androidx.preference.Preference) self).getPersistedInt(iA1);
                    ((api.androidx.preference.SeekBarPreference) self).setValue(iA1);
                    return;
            }
        }
    }

    /** setAdjustable(Z)V */
    public static void setAdjustable(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.SeekBarPreference) self).mAdjustable = arg1;
        return;
    }

    /** setMax(I)V */
    public static void setMax(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    if (arg1 >= i0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMax;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.preference.SeekBarPreference) self).mMax = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 4:
                    return;
            }
        }
    }

    /** setMin(I)V */
    public static void setMin(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMax;
                    if (arg1 <= i0) { block = 2; continue; }
                case 1:
                    arg1 = i0;
                case 2:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    if (arg1 == i0) { block = 4; continue; }
                case 3:
                    ((api.androidx.preference.SeekBarPreference) self).mMin = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 4:
                    return;
            }
        }
    }

    /** setSeekBarIncrement(I)V */
    public static void setSeekBarIncrement(Object self, int arg1) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarIncrement;
                    if (arg1 == i0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMax;
                    i1 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    i0 = i0 - i1;
                    arg1 = api.java.lang.Math.abs(arg1);
                    arg1 = api.java.lang.Math.min(i0, arg1);
                    ((api.androidx.preference.SeekBarPreference) self).mSeekBarIncrement = arg1;
                    ((api.androidx.preference.Preference) self).notifyChanged();
                case 2:
                    return;
            }
        }
    }

    /** setShowSeekBarValue(Z)V */
    public static void setShowSeekBarValue(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.SeekBarPreference) self).mShowSeekBarValue = arg1;
        ((api.androidx.preference.Preference) self).notifyChanged();
        return;
    }

    /** setUpdatesContinuously(Z)V */
    public static void setUpdatesContinuously(Object self, int arg1) throws Throwable {
        ((api.androidx.preference.SeekBarPreference) self).mUpdatesContinuously = arg1;
        return;
    }

    /** setValue(I)V */
    public static void setValue(Object self, int arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        ((api.androidx.preference.SeekBarPreference) self).setValueInternal(arg1, i0);
        return;
    }

    /** syncValueInternal(Landroid/widget/SeekBar;)V */
    public static void syncValueInternal(Object self, Object arg1) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    i1 = ((api.android.widget.ProgressBar) arg1).getProgress();
                    i0 = i0 + i1;
                    i1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
                    if (i0 == i1) { block = 4; continue; }
                case 1:
                    o1 = api.java.lang.Integer.valueOf(i0);
                    i1 = ((api.androidx.preference.Preference) self).callChangeListener(o1);
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    ((api.androidx.preference.SeekBarPreference) self).setValueInternal(i0, iA1);
                    block = 4; continue;
                case 3:
                    i0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
                    i1 = ((api.androidx.preference.SeekBarPreference) self).mMin;
                    i0 = i0 - i1;
                    ((api.android.widget.ProgressBar) arg1).setProgress(i0);
                    iA1 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValue;
                    ((api.androidx.preference.SeekBarPreference) self).updateLabelValue(iA1);
                case 4:
                    return;
            }
        }
    }

    /** updateLabelValue(I)V */
    public static void updateLabelValue(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.SeekBarPreference) self).mSeekBarValueTextView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.String.valueOf$2(arg1);
                    ((api.android.widget.TextView) o0).setText(oA1);
                case 2:
                    return;
            }
        }
    }
}
