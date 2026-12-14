package lowered.L3;

/** L3.n$e */
public final class n$e {
    /** LL3/n; */
    public Object a;

    /** <init>(LL3/n;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.L3.n$e) self).a = arg1;
        ((api.android.widget.Filter) self).$init();
        return;
    }

    /** performFiltering(Ljava/lang/CharSequence;)Landroid/widget/Filter$FilterResults; */
    public static Object performFiltering(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        arg1 = ((api.L3.n$e) self).a;
        arg1 = api.L3.n.d(arg1);
        arg1 = ((api.M3.c) arg1).e();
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
                    arg2 = ((api.L3.n$e) self).a;
                    ((api.L3.n) arg2).o(arg1);
                case 7:
                    return;
            }
        }
    }
}
