package lowered.androidx.appcompat.widget;

/** LinearLayoutCompat$InspectionCompanion.java (androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) */
public final class LinearLayoutCompat$InspectionCompanion {
    public int mBaselineAlignedChildIndexId;
    public int mBaselineAlignedId;
    public int mDividerId;
    public int mDividerPaddingId;
    public int mGravityId;
    public int mMeasureWithLargestChildId;
    public int mOrientationId;
    public boolean mPropertiesMapped;
    public int mShowDividersId;
    public int mWeightSumId;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mPropertiesMapped = i0;
        return;
    }

    /** mapProperties(Landroid/view/inspector/PropertyMapper;)V */
    public static void mapProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        o0 = "baselineAligned";
        i1 = 0x1010126;
        i0 = api.androidx.appcompat.widget.n.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mBaselineAlignedId = i0;
        o0 = "baselineAlignedChildIndex";
        i1 = 0x1010127;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mBaselineAlignedChildIndexId = i0;
        o0 = "gravity";
        i1 = 0x10100af;
        i0 = api.androidx.appcompat.widget.o.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mGravityId = i0;
        o0 = api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion$1.$allocate();
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion$1) o0).$init(self);
        o1 = "orientation";
        i2 = 0x10100c4;
        i0 = api.androidx.appcompat.widget.g.a(arg1, o1, i2, o0);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mOrientationId = i0;
        o0 = "weightSum";
        i1 = 0x1010128;
        i0 = api.androidx.appcompat.widget.p.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mWeightSumId = i0;
        o0 = "divider";
        i1 = api.androidx.appcompat.R$attr.divider;
        i0 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mDividerId = i0;
        o0 = "dividerPadding";
        i1 = api.androidx.appcompat.R$attr.dividerPadding;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mDividerPaddingId = i0;
        o0 = "measureWithLargestChild";
        i1 = api.androidx.appcompat.R$attr.measureWithLargestChild;
        i0 = api.androidx.appcompat.widget.n.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mMeasureWithLargestChildId = i0;
        i0 = api.androidx.appcompat.R$attr.showDividers;
        o1 = api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion$2.$allocate();
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion$2) o1).$init(self);
        o2 = "showDividers";
        iA1 = api.androidx.appcompat.widget.q.a(arg1, o2, i0, o1);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mShowDividersId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mPropertiesMapped = iA1;
        return;
    }

    /** readProperties(Landroidx/appcompat/widget/LinearLayoutCompat;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties(Object self, Object arg1, Object arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mPropertiesMapped;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mBaselineAlignedId;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).isBaselineAligned();
                    api.androidx.appcompat.widget.r.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mBaselineAlignedChildIndexId;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).getBaselineAlignedChildIndex();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mGravityId;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).getGravity();
                    api.androidx.appcompat.widget.s.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mOrientationId;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).getOrientation();
                    api.androidx.appcompat.widget.e.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mWeightSumId;
                    i1 = Float.floatToRawIntBits(((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).getWeightSum());
                    api.androidx.appcompat.widget.t.a(arg2, i0, Float.intBitsToFloat(i1));
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mDividerId;
                    o1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).getDividerDrawable();
                    api.androidx.appcompat.widget.a.a(arg2, i0, o1);
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mDividerPaddingId;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).getDividerPadding();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mMeasureWithLargestChildId;
                    i1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).isMeasureWithLargestChildEnabled();
                    api.androidx.appcompat.widget.r.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).mShowDividersId;
                    iA1 = ((api.androidx.appcompat.widget.LinearLayoutCompat) arg1).getShowDividers();
                    api.androidx.appcompat.widget.u.a(arg2, i0, iA1);
                    return;
                case 2:
                    arg1 = api.androidx.appcompat.widget.c.a();
                    throw (Throwable) arg1;
            }
        }
    }

    /** readProperties(Ljava/lang/Object;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties$2(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.LinearLayoutCompat.class);
        ((api.androidx.appcompat.widget.LinearLayoutCompat$InspectionCompanion) self).readProperties(arg1, arg2);
        return;
    }
}
