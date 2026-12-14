package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.DefaultItemAnimator$2 */
public final class DefaultItemAnimator$2 {
    /** Landroidx/recyclerview/widget/DefaultItemAnimator; */
    public Object this$0;
    /** Ljava/util/ArrayList; */
    public Object val$changes;

    /** <init>(Landroidx/recyclerview/widget/DefaultItemAnimator;Ljava/util/ArrayList;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) self).this$0 = arg1;
        ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) self).val$changes = arg2;
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** run()V */
    public static void run(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) self).val$changes;
                    o0 = ((api.java.util.ArrayList) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.recyclerview.widget.DefaultItemAnimator$ChangeInfo.class);
                    o2 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) self).this$0;
                    ((api.androidx.recyclerview.widget.DefaultItemAnimator) o2).animateChangeImpl(o1);
                    block = 1; continue;
                case 3:
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) self).val$changes;
                    ((api.java.util.ArrayList) o0).clear();
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) self).this$0;
                    o0 = ((api.androidx.recyclerview.widget.DefaultItemAnimator) o0).mChangesList;
                    o1 = ((api.androidx.recyclerview.widget.DefaultItemAnimator$2) self).val$changes;
                    ((api.java.util.ArrayList) o0).remove(o1);
                    return;
            }
        }
    }
}
