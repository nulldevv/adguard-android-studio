package lowered.androidx.appcompat.widget;

/** AppCompatImageButton$InspectionCompanion.java (androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) */
public final class AppCompatImageButton$InspectionCompanion {
    public int mBackgroundTintId;
    public int mBackgroundTintModeId;
    public boolean mPropertiesMapped;
    public int mTintId;
    public int mTintModeId;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mPropertiesMapped = i0;
        return;
    }

    /** mapProperties(Landroid/view/inspector/PropertyMapper;)V */
    public static void mapProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "backgroundTint";
        i1 = api.androidx.appcompat.R$attr.backgroundTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mBackgroundTintId = i0;
        o0 = "backgroundTintMode";
        i1 = api.androidx.appcompat.R$attr.backgroundTintMode;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mBackgroundTintModeId = i0;
        o0 = "tint";
        i1 = api.androidx.appcompat.R$attr.tint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mTintId = i0;
        o0 = "tintMode";
        i1 = api.androidx.appcompat.R$attr.tintMode;
        iA1 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mTintModeId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mPropertiesMapped = iA1;
        return;
    }

    /** readProperties(Landroidx/appcompat/widget/AppCompatImageButton;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mPropertiesMapped;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mBackgroundTintId;
                    o1 = ((api.android.view.View) arg1).getBackgroundTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mBackgroundTintModeId;
                    o1 = ((api.android.view.View) arg1).getBackgroundTintMode();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mTintId;
                    o1 = ((api.android.widget.ImageView) arg1).getImageTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).mTintModeId;
                    arg1 = ((api.android.widget.ImageView) arg1).getImageTintMode();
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
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.AppCompatImageButton.class);
        ((api.androidx.appcompat.widget.AppCompatImageButton$InspectionCompanion) self).readProperties(arg1, arg2);
        return;
    }
}
