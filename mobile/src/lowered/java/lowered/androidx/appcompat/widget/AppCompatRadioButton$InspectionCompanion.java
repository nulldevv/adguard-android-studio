package lowered.androidx.appcompat.widget;

/** AppCompatRadioButton$InspectionCompanion.java (androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) */
public final class AppCompatRadioButton$InspectionCompanion {
    public int mBackgroundTintId;
    public int mBackgroundTintModeId;
    public int mButtonTintId;
    public int mButtonTintModeId;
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
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mPropertiesMapped = i0;
        return;
    }

    /** mapProperties(Landroid/view/inspector/PropertyMapper;)V */
    public static void mapProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "backgroundTint";
        i1 = api.androidx.appcompat.R$attr.backgroundTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mBackgroundTintId = i0;
        o0 = "backgroundTintMode";
        i1 = api.androidx.appcompat.R$attr.backgroundTintMode;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mBackgroundTintModeId = i0;
        o0 = "buttonTint";
        i1 = api.androidx.appcompat.R$attr.buttonTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mButtonTintId = i0;
        o0 = "buttonTintMode";
        i1 = api.androidx.appcompat.R$attr.buttonTintMode;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mButtonTintModeId = i0;
        o0 = "drawableTint";
        i1 = api.androidx.appcompat.R$attr.drawableTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mDrawableTintId = i0;
        o0 = "drawableTintMode";
        i1 = api.androidx.appcompat.R$attr.drawableTintMode;
        iA1 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mDrawableTintModeId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mPropertiesMapped = iA1;
        return;
    }

    /** readProperties(Landroidx/appcompat/widget/AppCompatRadioButton;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mPropertiesMapped;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mBackgroundTintId;
                    o1 = ((api.android.view.View) arg1).getBackgroundTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mBackgroundTintModeId;
                    o1 = ((api.android.view.View) arg1).getBackgroundTintMode();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mButtonTintId;
                    o1 = ((api.android.widget.CompoundButton) arg1).getButtonTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mButtonTintModeId;
                    o1 = ((api.android.widget.CompoundButton) arg1).getButtonTintMode();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mDrawableTintId;
                    o1 = ((api.android.widget.TextView) arg1).getCompoundDrawableTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).mDrawableTintModeId;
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
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.AppCompatRadioButton.class);
        ((api.androidx.appcompat.widget.AppCompatRadioButton$InspectionCompanion) self).readProperties(arg1, arg2);
        return;
    }
}
