package lowered.androidx.appcompat.widget;

/** SearchView$InspectionCompanion.java (androidx.appcompat.widget.SearchView$InspectionCompanion) */
public final class SearchView$InspectionCompanion {
    public int mIconifiedByDefaultId;
    public int mImeOptionsId;
    public int mMaxWidthId;
    public boolean mPropertiesMapped;
    public int mQueryHintId;

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mPropertiesMapped = i0;
        return;
    }

    /** mapProperties(Landroid/view/inspector/PropertyMapper;)V */
    public static void mapProperties(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        o0 = "imeOptions";
        i1 = 0x1010264;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mImeOptionsId = i0;
        o0 = "maxWidth";
        i1 = 0x101011f;
        i0 = api.androidx.appcompat.widget.f.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mMaxWidthId = i0;
        o0 = "iconifiedByDefault";
        i1 = api.androidx.appcompat.R$attr.iconifiedByDefault;
        i0 = api.androidx.appcompat.widget.n.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mIconifiedByDefaultId = i0;
        o0 = "queryHint";
        i1 = api.androidx.appcompat.R$attr.queryHint;
        iA1 = api.androidx.appcompat.widget.b.a(arg1, o0, i1);
        ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mQueryHintId = iA1;
        iA1 = 1;
        ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mPropertiesMapped = iA1;
        return;
    }

    /** readProperties(Landroidx/appcompat/widget/SearchView;Landroid/view/inspector/PropertyReader;)V */
    public static void readProperties(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mPropertiesMapped;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mImeOptionsId;
                    i1 = ((api.androidx.appcompat.widget.SearchView) arg1).getImeOptions();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mMaxWidthId;
                    i1 = ((api.androidx.appcompat.widget.SearchView) arg1).getMaxWidth();
                    api.androidx.appcompat.widget.d.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mIconifiedByDefaultId;
                    i1 = ((api.androidx.appcompat.widget.SearchView) arg1).isIconfiedByDefault();
                    api.androidx.appcompat.widget.r.a(arg2, i0, i1);
                    i0 = ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).mQueryHintId;
                    arg1 = ((api.androidx.appcompat.widget.SearchView) arg1).getQueryHint();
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
        arg1 = bridge.Runtime.cast(arg1, api.androidx.appcompat.widget.SearchView.class);
        ((api.androidx.appcompat.widget.SearchView$InspectionCompanion) self).readProperties(arg1, arg2);
        return;
    }
}
