package lowered.N4;

/** N4.P$e */
public final class P$e {
    /** LN4/P; */
    public Object a;

    /** <init>(LN4/P;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.N4.P$e) self).a = arg1;
        ((api.android.widget.Filter) self).$init();
        return;
    }

    /** performFiltering(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults; */
    public static Object performFiltering(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.N4.P$e) self).a;
        arg1 = api.N4.P.d(arg1);
        arg1 = ((api.O4.c) arg1).h();
        o0 = api.android.widget.Filter$FilterResults.$allocate();
        ((api.android.widget.Filter$FilterResults) o0).$init();
        ((api.android.widget.Filter$FilterResults) o0).values = arg1;
        iA1 = ((api.java.util.List) arg1).size();
        ((api.android.widget.Filter$FilterResults) o0).count = iA1;
        return o0;
    }

    /** publishResults(Ljava/lang/CharSequence;Landroid/widget/Filter$FilterResults;)V */
    public static void publishResults(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    iA1 = 0;
                    arg1 = null;
                    if (arg2 == null) { block = 2; continue; }
                case 1:
                    arg2 = ((api.android.widget.Filter$FilterResults) arg2).values;
                    block = 3; continue;
                case 2:
                    arg2 = arg1;
                case 3:
                    i0 = (arg2 instanceof api.java.util.List ? 1 : 0);
                    if (i0 == 0) { block = 5; continue; }
                case 4:
                    arg1 = arg2;
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.List.class);
                case 5:
                    if (arg1 == null) { block = 7; continue; }
                case 6:
                    arg2 = ((api.N4.P$e) self).a;
                    ((api.N4.P) arg2).q(arg1);
                case 7:
                    return;
            }
        }
    }
}
