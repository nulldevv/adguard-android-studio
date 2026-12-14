package lowered.androidx.preference;

/** androidx.preference.SwitchPreference */
public final class SwitchPreference {
    /** Landroidx/preference/SwitchPreference$Listener; */
    public Object mListener;
    /** Ljava/lang/CharSequence; */
    public Object mSwitchOff;
    /** Ljava/lang/CharSequence; */
    public Object mSwitchOn;

    /** <init>(Landroid/content/Context;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.SwitchPreference) self).$init(arg1, o0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        i0 = api.androidx.preference.R$attr.switchPreferenceStyle;
        i1 = 0x101036d;
        i0 = api.androidx.core.content.res.TypedArrayUtils.getAttr(arg1, i0, i1);
        ((api.androidx.preference.SwitchPreference) self).$init(arg1, arg2, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.preference.SwitchPreference) self).$init(arg1, arg2, arg3, i0);
        return;
    }

    /** <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V */
    public static void initialize$4(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, oA4 = null;
        int iA2 = 0;
        ((api.androidx.preference.TwoStatePreference) self).$init(arg1, arg2, arg3, arg4);
        o0 = api.androidx.preference.SwitchPreference$Listener.$allocate();
        ((api.androidx.preference.SwitchPreference$Listener) o0).$init(self);
        ((api.androidx.preference.SwitchPreference) self).mListener = o0;
        o0 = api.androidx.preference.R$styleable.SwitchPreference;
        arg1 = ((api.android.content.Context) arg1).obtainStyledAttributes(arg2, o0, arg3, arg4);
        iA2 = api.androidx.preference.R$styleable.SwitchPreference_summaryOn;
        arg3 = api.androidx.preference.R$styleable.SwitchPreference_android_summaryOn;
        arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
        ((api.androidx.preference.TwoStatePreference) self).setSummaryOn(arg2);
        iA2 = api.androidx.preference.R$styleable.SwitchPreference_summaryOff;
        arg3 = api.androidx.preference.R$styleable.SwitchPreference_android_summaryOff;
        arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
        ((api.androidx.preference.TwoStatePreference) self).setSummaryOff(arg2);
        iA2 = api.androidx.preference.R$styleable.SwitchPreference_switchTextOn;
        arg3 = api.androidx.preference.R$styleable.SwitchPreference_android_switchTextOn;
        arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
        ((api.androidx.preference.SwitchPreference) self).setSwitchTextOn(arg2);
        iA2 = api.androidx.preference.R$styleable.SwitchPreference_switchTextOff;
        arg3 = api.androidx.preference.R$styleable.SwitchPreference_android_switchTextOff;
        arg2 = api.androidx.core.content.res.TypedArrayUtils.getString(arg1, iA2, arg3);
        ((api.androidx.preference.SwitchPreference) self).setSwitchTextOff(arg2);
        iA2 = api.androidx.preference.R$styleable.SwitchPreference_disableDependentsState;
        arg3 = api.androidx.preference.R$styleable.SwitchPreference_android_disableDependentsState;
        arg4 = 0;
        oA4 = null;
        iA2 = api.androidx.core.content.res.TypedArrayUtils.getBoolean(arg1, iA2, arg3, arg4);
        ((api.androidx.preference.TwoStatePreference) self).setDisableDependentsState(iA2);
        ((api.android.content.res.TypedArray) arg1).recycle();
        return;
    }

    /** syncSwitchView(Landroid/view/View;)V */
    public static void syncSwitchView(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.android.widget.Switch ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Switch.class);
                    i2 = 0;
                    o2 = null;
                    ((api.android.widget.CompoundButton) o1).setOnCheckedChangeListener(o2);
                case 2:
                    i1 = (arg1 instanceof api.android.widget.Checkable ? 1 : 0);
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = arg1;
                    o1 = bridge.Runtime.cast(o1, api.android.widget.Checkable.class);
                    i2 = ((api.androidx.preference.TwoStatePreference) self).mChecked;
                    ((api.android.widget.Checkable) o1).setChecked(i2);
                case 4:
                    if (i0 == 0) { block = 6; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.android.widget.Switch.class);
                    o0 = ((api.androidx.preference.SwitchPreference) self).mSwitchOn;
                    ((api.android.widget.Switch) arg1).setTextOn(o0);
                    o0 = ((api.androidx.preference.SwitchPreference) self).mSwitchOff;
                    ((api.android.widget.Switch) arg1).setTextOff(o0);
                    o0 = ((api.androidx.preference.SwitchPreference) self).mListener;
                    ((api.android.widget.CompoundButton) arg1).setOnCheckedChangeListener(o0);
                case 6:
                    return;
            }
        }
    }

    /** syncViewIfAccessibilityEnabled(Landroid/view/View;)V */
    public static void syncViewIfAccessibilityEnabled(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.preference.Preference) self).getContext();
                    o1 = "accessibility";
                    o0 = ((api.android.content.Context) o0).getSystemService(o1);
                    o0 = bridge.Runtime.cast(o0, api.android.view.accessibility.AccessibilityManager.class);
                    i0 = ((api.android.view.accessibility.AccessibilityManager) o0).isEnabled();
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    i0 = 0x1020040;
                    o0 = ((api.android.view.View) arg1).findViewById(i0);
                    ((api.androidx.preference.SwitchPreference) self).syncSwitchView(o0);
                    i0 = 0x1020010;
                    arg1 = ((api.android.view.View) arg1).findViewById(i0);
                    ((api.androidx.preference.TwoStatePreference) self).syncSummaryView(arg1);
                    return;
            }
        }
    }

    /** getSwitchTextOff()Ljava/lang/CharSequence; */
    public static Object getSwitchTextOff(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.SwitchPreference) self).mSwitchOff;
        return o0;
    }

    /** getSwitchTextOn()Ljava/lang/CharSequence; */
    public static Object getSwitchTextOn(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.preference.SwitchPreference) self).mSwitchOn;
        return o0;
    }

    /** onBindViewHolder(Landroidx/preference/PreferenceViewHolder;)V */
    public static void onBindViewHolder(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.androidx.preference.Preference) self).$parent$onBindViewHolder(arg1);
        i0 = 0x1020040;
        o0 = ((api.androidx.preference.PreferenceViewHolder) arg1).findViewById(i0);
        ((api.androidx.preference.SwitchPreference) self).syncSwitchView(o0);
        ((api.androidx.preference.TwoStatePreference) self).syncSummaryView$2(arg1);
        return;
    }

    /** performClick(Landroid/view/View;)V */
    public static void performClick(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.Preference) self).$parent$performClick(arg1);
        ((api.androidx.preference.SwitchPreference) self).syncViewIfAccessibilityEnabled(arg1);
        return;
    }

    /** setSwitchTextOff(I)V */
    public static void setSwitchTextOff(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.SwitchPreference) self).setSwitchTextOff(oA1);
        return;
    }

    /** setSwitchTextOff(Ljava/lang/CharSequence;)V */
    public static void setSwitchTextOff$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.SwitchPreference) self).mSwitchOff = arg1;
        ((api.androidx.preference.Preference) self).notifyChanged();
        return;
    }

    /** setSwitchTextOn(I)V */
    public static void setSwitchTextOn(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.preference.Preference) self).getContext();
        oA1 = ((api.android.content.Context) o0).getString(arg1);
        ((api.androidx.preference.SwitchPreference) self).setSwitchTextOn(oA1);
        return;
    }

    /** setSwitchTextOn(Ljava/lang/CharSequence;)V */
    public static void setSwitchTextOn$2(Object self, Object arg1) throws Throwable {
        ((api.androidx.preference.SwitchPreference) self).mSwitchOn = arg1;
        ((api.androidx.preference.Preference) self).notifyChanged();
        return;
    }
}
