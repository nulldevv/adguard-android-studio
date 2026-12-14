package lowered.androidx.fragment.app;

/** androidx.fragment.app.Fragment$5 */
public final class Fragment$5 {
    /** Landroidx/fragment/app/Fragment; */
    public Object this$0;

    /** <init>(Landroidx/fragment/app/Fragment;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.fragment.app.Fragment$5) self).this$0 = arg1;
        ((api.androidx.fragment.app.FragmentContainer) self).$init();
        return;
    }

    /** onFindViewById(I)Landroid/view/View; */
    public static Object onFindViewById(Object self, int arg1) throws Throwable {
        Object o0 = null, o1 = null, oA1 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment$5) self).this$0;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    oA1 = ((api.android.view.View) o0).findViewById(arg1);
                    return oA1;
                case 2:
                    oA1 = api.java.lang.IllegalStateException.$allocate();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = "Fragment ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o1 = ((api.androidx.fragment.app.Fragment$5) self).this$0;
                    ((api.java.lang.StringBuilder) o0).append$2(o1);
                    o1 = " does not have a view";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    ((api.java.lang.IllegalStateException) oA1).$init(o0);
                    throw (Throwable) oA1;
            }
        }
    }

    /** onHasView()Z */
    public static int onHasView(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.fragment.app.Fragment$5) self).this$0;
                    o0 = ((api.androidx.fragment.app.Fragment) o0).mView;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }
}
