package lowered.N4;

/** RecyclerAdapter.kt (N4.P$e) */
public final class RecyclerAdapter$e {
    /** LN4/P; */
    public Object a;

    /** <init>(LN4/P;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.RecyclerAdapter$e) self).a = arg1;
        ((api.android.widget.Filter) self).$init();
        return;
    }

    /** performFiltering(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults; */
    public static Object performFiltering(Object self, Object constraint) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        constraint = ((api.N4.RecyclerAdapter$e) self).a;
        constraint = api.N4.RecyclerAdapter.d(constraint);
        constraint = ((api.O4.RecyclerDataManager) constraint).h();
        o0 = api.android.widget.Filter$FilterResults.$allocate();
        ((api.android.widget.Filter$FilterResults) o0).$init();
        ((api.android.widget.Filter$FilterResults) o0).values = constraint;
        iA1 = ((api.java.util.List) constraint).size();
        ((api.android.widget.Filter$FilterResults) o0).count = iA1;
        return o0;
    }

    /** publishResults(Ljava/lang/CharSequence;Landroid/widget/Filter$FilterResults;)V */
    public static void publishResults(Object self, Object constraint, Object results) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    constraint = null;
                    if (results == null) { block = 2; continue; }
                case 1:
                    results = ((api.android.widget.Filter$FilterResults) results).values;
                    block = 3; continue;
                case 2:
                    results = constraint;
                case 3:
                    i0 = (results instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    constraint = results;
                    constraint = bridge.Runtime.cast(constraint, api.java.util.List.class);
                case 5:
                    if (constraint == null) { block = 7; continue; }
                case 6:
                    results = ((api.N4.RecyclerAdapter$e) self).a;
                    ((api.N4.RecyclerAdapter) results).q(constraint);
                case 7:
                    return;
            }
        }
    }
}
