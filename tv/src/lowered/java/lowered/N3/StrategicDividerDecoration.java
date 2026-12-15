package lowered.N3;

/** StrategicDividerDecoration.kt (N3.b) */
public final class StrategicDividerDecoration {

    /** <init>(Landroid/content/Context;Lkotlin/jvm/functions/Function1;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/jvm/functions/Function2;)V */
    public static void initialize(Object self, Object context, Object getEntityForView, Object hideUnderEntityTypesList, Object hideOnEntityTypesList, Object hideBetweenEntityTypesList, Object hideIfLambda) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        o0 = "context";
        api.kotlin.jvm.internal.Intrinsics.f(context, o0);
        o0 = "getEntityForView";
        api.kotlin.jvm.internal.Intrinsics.f(getEntityForView, o0);
        o0 = api.N3.StrategicDividerDecoration$a.$allocate();
        o1 = o0;
        o2 = hideUnderEntityTypesList;
        o3 = getEntityForView;
        o4 = hideIfLambda;
        o5 = hideOnEntityTypesList;
        o6 = hideBetweenEntityTypesList;
        ((api.N3.StrategicDividerDecoration$a) o1).$init(o2, o3, o4, o5, o6);
        ((api.N3.DividerDecoration) self).$init(context, getEntityForView, o0);
        return;
    }
}
