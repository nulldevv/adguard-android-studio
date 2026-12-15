package lowered.androidx.recyclerview.widget;

/** AsyncListDiffer.java (androidx.recyclerview.widget.AsyncListDiffer$1$1) */
public final class AsyncListDiffer$1$1 {
    /** Landroidx/recyclerview/widget/AsyncListDiffer$1; */
    public Object this$1;

    /** <init>(Landroidx/recyclerview/widget/AsyncListDiffer$1;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1 = arg1;
        ((api.androidx.recyclerview.widget.DiffUtil$Callback) self).$init();
        return;
    }

    /** areContentsTheSame(II)Z */
    public static int areContentsTheSame(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$oldList;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$newList;
                    oA2 = ((api.java.util.List) o0).get(arg2);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    if (oA2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).this$0;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) o0).mConfig;
                    o0 = ((api.androidx.recyclerview.widget.AsyncDifferConfig) o0).getDiffCallback();
                    arg1 = ((api.androidx.recyclerview.widget.DiffUtil$ItemCallback) o0).areContentsTheSame(oA1, oA2);
                    return arg1;
                case 3:
                    if (oA1 != null) { block = 6; continue; }
                case 4:
                    if (oA2 != null) { block = 6; continue; }
                case 5:
                    arg1 = 1;
                    return arg1;
                case 6:
                    oA1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** areItemsTheSame(II)Z */
    public static int areItemsTheSame(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$oldList;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$newList;
                    oA2 = ((api.java.util.List) o0).get(arg2);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    if (oA2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).this$0;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) o0).mConfig;
                    o0 = ((api.androidx.recyclerview.widget.AsyncDifferConfig) o0).getDiffCallback();
                    arg1 = ((api.androidx.recyclerview.widget.DiffUtil$ItemCallback) o0).areItemsTheSame(oA1, oA2);
                    return arg1;
                case 3:
                    if (oA1 != null) { block = 6; continue; }
                case 4:
                    if (oA2 != null) { block = 6; continue; }
                case 5:
                    arg1 = 1;
                    block = 7; continue;
                case 6:
                    arg1 = 0;
                    oA1 = null;
                case 7:
                    return arg1;
            }
        }
    }

    /** getChangePayload(II)Ljava/lang/Object; */
    public static Object getChangePayload(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$oldList;
                    oA1 = ((api.java.util.List) o0).get(arg1);
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$newList;
                    oA2 = ((api.java.util.List) o0).get(arg2);
                    if (oA1 == null) { block = 3; continue; }
                case 1:
                    if (oA2 == null) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).this$0;
                    o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer) o0).mConfig;
                    o0 = ((api.androidx.recyclerview.widget.AsyncDifferConfig) o0).getDiffCallback();
                    oA1 = ((api.androidx.recyclerview.widget.DiffUtil$ItemCallback) o0).getChangePayload(oA1, oA2);
                    return oA1;
                case 3:
                    oA1 = api.java.lang.AssertionError.$allocate();
                    ((api.java.lang.AssertionError) oA1).$init();
                    throw (Throwable) oA1;
            }
        }
    }

    /** getNewListSize()I */
    public static int getNewListSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$newList;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }

    /** getOldListSize()I */
    public static int getOldListSize(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1$1) self).this$1;
        o0 = ((api.androidx.recyclerview.widget.AsyncListDiffer$1) o0).val$oldList;
        i0 = ((api.java.util.List) o0).size();
        return i0;
    }
}
