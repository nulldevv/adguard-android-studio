package lowered.b2;

/** RelatedToImportExportSettingsExtensions.kt (b2.o$a) */
public final class RelatedToImportExportSettingsExtensions$a$o$a {
    /** LO2/a; */
    public Object e;
    /** Lt7/a; */
    public Object i;
    public int j;
    /** Lt7/a; */
    public Object k;
    /** Lt7/a; */
    public Object l;
    /** Lkotlin/jvm/functions/Function1; */
    public Object m;

    /** <init>(LO2/a;Lt7/a;ILt7/a;Lt7/a;Lkotlin/jvm/functions/Function1;)V */
    public static void initialize(Object self, Object arg1, Object arg2, int arg3, Object arg4, Object arg5, Object arg6) throws Throwable {
        int iA1 = 0;
        ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e = arg1;
        ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).i = arg2;
        ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).j = arg3;
        ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).k = arg4;
        ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).l = arg5;
        ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).m = arg6;
        iA1 = 3;
        ((api.kotlin.jvm.internal.Lambda) self).$init(iA1);
        return;
    }

    /** a(LN4/e0$a;Lcom/adguard/mobile/multikit/common/ui/view/construct/ConstructCTI;LN4/P$b;)V */
    public static void a(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$this$null";
                    api.kotlin.jvm.internal.Intrinsics.g(arg1, o0);
                    arg1 = "view";
                    api.kotlin.jvm.internal.Intrinsics.g(arg2, arg1);
                    arg1 = "<anonymous parameter 1>";
                    api.kotlin.jvm.internal.Intrinsics.g(arg3, arg1);
                    arg1 = ((api.android.view.View) arg2).getContext();
                    arg3 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    arg3 = ((api.O2.CategoryItem) arg3).getCategory();
                    api.kotlin.jvm.internal.Intrinsics.d(arg1);
                    arg3 = api.g.CategoryExtensions.a(arg3, arg1);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setMiddleTitle(arg3);
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    o0 = ((api.O2.CategoryItem) o0).getExtensionsCount();
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = api.e.j.h;
                    o2 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    o2 = ((api.O2.CategoryItem) o2).getExtensionsCount();
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o3 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    o3 = ((api.O2.CategoryItem) o3).getExtensionsCount();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o0 = api.y3.StringExtensions.c(arg1, i0, i2, i1, o3);
                    block = 5; continue;
                case 2:
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    o0 = ((api.O2.CategoryItem) o0).getFirewallRulesCount();
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i0 = api.e.j.g;
                    o2 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    o2 = ((api.O2.CategoryItem) o2).getFirewallRulesCount();
                    i2 = ((api.java.lang.Integer) o2).intValue();
                    o3 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    o3 = ((api.O2.CategoryItem) o3).getFirewallRulesCount();
                    o3 = new api.java.lang.Object[] {(api.java.lang.Object) o3};
                    o0 = api.y3.StringExtensions.c(arg1, i0, i2, i1, o3);
                    block = 5; continue;
                case 4:
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    o0 = ((api.O2.CategoryItem) o0).getCategory();
                    o0 = api.g.CategoryExtensions.b(o0, arg1);
                case 5:
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setMiddleSummary(o0);
                    o0 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).i;
                    o0 = ((api.t7.Functions$a) o0).invoke();
                    o0 = bridge.Runtime.cast(o0, api.java.lang.Boolean.class);
                    i0 = ((api.java.lang.Boolean) o0).booleanValue();
                    o1 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).e;
                    i1 = ((api.O2.CategoryItem) o1).getDependsOnFiltersCategory();
                    if (i1 == 0) { block = 8; continue; }
                case 6:
                    if (i0 != 0) { block = 8; continue; }
                case 7:
                    i0 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).j;
                    arg1 = ((api.android.content.Context) arg1).getString(i0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setMiddleNote(arg1);
                    block = 9; continue;
                case 8:
                    iA1 = 0;
                    arg1 = null;
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setMiddleNote(arg1);
                case 9:
                    arg1 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).k;
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    o0 = api.b2.RelatedToImportExportSettingsExtensions$a$a.$allocate();
                    o1 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).l;
                    o2 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).m;
                    ((api.b2.RelatedToImportExportSettingsExtensions$a$a) o0).$init(o1, o2);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).t(iA1, o0);
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setCompoundButtonTalkback(arg3);
                    arg1 = ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).l;
                    arg1 = ((api.t7.Functions$a) arg1).invoke();
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Boolean.class);
                    iA1 = ((api.java.lang.Boolean) arg1).booleanValue();
                    ((api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI) arg2).setEnabled(iA1);
                    api.W4.ViewGroupExtensions.a(arg2, iA1);
                    return;
            }
        }
    }

    /** invoke(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; */
    public static Object invoke(Object self, Object arg1, Object arg2, Object arg3) throws Throwable {
        arg1 = bridge.Runtime.cast(arg1, api.N4.UniversalViewHolder$a.class);
        arg2 = bridge.Runtime.cast(arg2, api.com.adguard.mobile.multikit.common.ui.view.construct.ConstructCTI.class);
        arg3 = bridge.Runtime.cast(arg3, api.N4.RecyclerAdapter$b.class);
        ((api.b2.RelatedToImportExportSettingsExtensions$a$o$a) self).a(arg1, arg2, arg3);
        arg1 = api.e7.Unit.a;
        return arg1;
    }
}
