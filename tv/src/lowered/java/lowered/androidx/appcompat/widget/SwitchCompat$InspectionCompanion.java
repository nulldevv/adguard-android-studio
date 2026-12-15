package lowered.androidx.appcompat.widget;

/** SwitchCompat$InspectionCompanion.java (androidx.appcompat.widget.SwitchCompat$InspectionCompanion) */
public final class SwitchCompat$InspectionCompanion {
    public boolean mPropertiesMapped;
    public int mShowTextId;
    public int mSplitTrackId;
    public int mSwitchMinWidthId;
    public int mSwitchPaddingId;
    public int mTextOffId;
    public int mTextOnId;
    public int mThumbId;
    public int mThumbTextPaddingId;
    public int mThumbTintId;
    public int mThumbTintModeId;
    public int mTrackId;
    public int mTrackTintId;
    public int mTrackTintModeId;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mPropertiesMapped = i0;
        return;
    }

    /** mapProperties(Landroid/view/inspector/PropertyMapper;)V */
    public static void mapProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "textOff";
        i1 = 0x1010125;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTextOffId = i0;
        o0 = "textOn";
        i1 = 0x1010124;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTextOnId = i0;
        o0 = "thumb";
        i1 = 0x1010142;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbId = i0;
        o0 = "showText";
        i1 = api.androidx.appcompat.R$attr.showText;
        i0 = api.androidx.appcompat.widget.n.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mShowTextId = i0;
        o0 = "splitTrack";
        i1 = api.androidx.appcompat.R$attr.splitTrack;
        i0 = api.androidx.appcompat.widget.n.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mSplitTrackId = i0;
        o0 = "switchMinWidth";
        i1 = api.androidx.appcompat.R$attr.switchMinWidth;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mSwitchMinWidthId = i0;
        o0 = "switchPadding";
        i1 = api.androidx.appcompat.R$attr.switchPadding;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mSwitchPaddingId = i0;
        o0 = "thumbTextPadding";
        i1 = api.androidx.appcompat.R$attr.thumbTextPadding;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbTextPaddingId = i0;
        o0 = "thumbTint";
        i1 = api.androidx.appcompat.R$attr.thumbTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbTintId = i0;
        o0 = "thumbTintMode";
        i1 = api.androidx.appcompat.R$attr.thumbTintMode;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbTintModeId = i0;
        o0 = "track";
        i1 = api.androidx.appcompat.R$attr.track;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTrackId = i0;
        o0 = "trackTint";
        i1 = api.androidx.appcompat.R$attr.trackTint;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTrackTintId = i0;
        o0 = "trackTintMode";
        i1 = api.androidx.appcompat.R$attr.trackTintMode;
        iA1 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTrackTintModeId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mPropertiesMapped = iA1;
        return;
    }

    /** readProperties(Landroidx/appcompat/widget/SwitchCompat;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mPropertiesMapped;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTextOffId;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getTextOff();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTextOnId;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getTextOn();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbId;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getThumbDrawable();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mShowTextId;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getShowText();
                    api.androidx.appcompat.widget.r.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mSplitTrackId;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getSplitTrack();
                    api.androidx.appcompat.widget.r.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mSwitchMinWidthId;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getSwitchMinWidth();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mSwitchPaddingId;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getSwitchPadding();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbTextPaddingId;
                    i1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getThumbTextPadding();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbTintId;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getThumbTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mThumbTintModeId;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getThumbTintMode();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTrackId;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getTrackDrawable();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTrackTintId;
                    o1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getTrackTintList();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).mTrackTintModeId;
                    arg1 = ((api.androidx.appcompat.widget.SwitchCompat) arg1).getTrackTintMode();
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
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.SwitchCompat.class);
        ((api.androidx.appcompat.widget.SwitchCompat$InspectionCompanion) self).readProperties(arg1, arg2);
        return;
    }
}
