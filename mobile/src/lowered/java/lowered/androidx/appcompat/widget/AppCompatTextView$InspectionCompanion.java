package lowered.androidx.appcompat.widget;

/** AppCompatTextView$InspectionCompanion.java (androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) */
public final class AppCompatTextView$InspectionCompanion {
    public int mAutoSizeMaxTextSizeId;
    public int mAutoSizeMinTextSizeId;
    public int mAutoSizeStepGranularityId;
    public int mAutoSizeTextTypeId;
    public int mBackgroundTintId;
    public int mBackgroundTintModeId;
    public int mDrawableTintId;
    public int mDrawableTintModeId;
    public boolean mPropertiesMapped;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mPropertiesMapped = i0;
        return;
    }

    /** mapProperties(Landroid/view/inspector/PropertyMapper;)V */
    public static void mapProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "autoSizeMaxTextSize";
        i1 = api.androidx.appcompat.R$attr.autoSizeMaxTextSize;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeMaxTextSizeId = i0;
        o0 = "autoSizeMinTextSize";
        i1 = api.androidx.appcompat.R$attr.autoSizeMinTextSize;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeMinTextSizeId = i0;
        o0 = "autoSizeStepGranularity";
        i1 = api.androidx.appcompat.R$attr.autoSizeStepGranularity;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeStepGranularityId = i0;
        i0 = api.androidx.appcompat.R$attr.autoSizeTextType;
        o1 = api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion$1.$allocate();
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion$1) o1).$init(self);
        o2 = "autoSizeTextType";
        i0 = api.androidx.appcompat.widget.g.a(arg1, o2, i0, o1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeTextTypeId = i0;
        o0 = "backgroundTint";
        i1 = api.androidx.appcompat.R$attr.backgroundTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mBackgroundTintId = i0;
        o0 = "backgroundTintMode";
        i1 = api.androidx.appcompat.R$attr.backgroundTintMode;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mBackgroundTintModeId = i0;
        o0 = "drawableTint";
        i1 = api.androidx.appcompat.R$attr.drawableTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mDrawableTintId = i0;
        o0 = "drawableTintMode";
        i1 = api.androidx.appcompat.R$attr.drawableTintMode;
        iA1 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mDrawableTintModeId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mPropertiesMapped = iA1;
        return;
    }

    /** readProperties(Landroidx/appcompat/widget/AppCompatTextView;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mPropertiesMapped;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeMaxTextSizeId;
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextView) arg1).getAutoSizeMaxTextSize();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeMinTextSizeId;
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextView) arg1).getAutoSizeMinTextSize();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeStepGranularityId;
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextView) arg1).getAutoSizeStepGranularity();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mAutoSizeTextTypeId;
                    i1 = ((api.androidx.appcompat.widget.AppCompatTextView) arg1).getAutoSizeTextType();
                    api.androidx.appcompat.widget.e.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mBackgroundTintId;
                    o1 = ((api.android.view.View) arg1).getBackgroundTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mBackgroundTintModeId;
                    o1 = ((api.android.view.View) arg1).getBackgroundTintMode();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mDrawableTintId;
                    o1 = ((api.android.widget.TextView) arg1).getCompoundDrawableTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).mDrawableTintModeId;
                    arg1 = ((api.android.widget.TextView) arg1).getCompoundDrawableTintMode();
                    api.androidx.appcompat.widget.a.a(arg2, i0, arg1);
                    return;
                case 2:
                    arg1 = api.androidx.appcompat.widget.c.a();
                    throw (Throwable) arg1;
            }
        }
    }

    /** readProperties(Ljava/lang/Object;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.AppCompatTextView.class);
        ((api.androidx.appcompat.widget.AppCompatTextView$InspectionCompanion) self).readProperties(arg1, arg2);
        return;
    }
}
