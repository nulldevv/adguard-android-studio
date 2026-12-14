package lowered.androidx.recyclerview.widget;

/** androidx.recyclerview.widget.AsyncListUtil$ViewCallback */
public abstract class AsyncListUtil$ViewCallback {
    public static final int HINT_SCROLL_ASC = 2;
    public static final int HINT_SCROLL_DESC = 1;
    public static int HINT_SCROLL_NONE;

    /** getItemRangeInto([I)V */
    public abstract void getItemRangeInto(int[] arg1);

    /** onDataRefresh()V */
    public abstract void onDataRefresh();

    /** onItemLoaded(I)V */
    public abstract void onItemLoaded(int arg1);

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** extendRangeInto([I[II)V */
    public static void extendRangeInto(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    i1 = ((int[]) arg1)[i0];
                    i2 = 0;
                    o2 = null;
                    iA1 = ((int[]) arg1)[i2];
                    i3 = i1 - iA1;
                    i3 = i3 + i0;
                    i4 = i3 / 2;
                    if (arg3 != i0) { block = 2; continue; }
                case 1:
                    i5 = i3;
                    block = 3; continue;
                case 2:
                    i5 = i4;
                case 3:
                    iA1 = iA1 - i5;
                    ((int[]) arg2)[i2] = iA1;
                    iA1 = 2;
                    if (arg3 != iA1) { block = 5; continue; }
                case 4:
                    block = 6; continue;
                case 5:
                    i3 = i4;
                case 6:
                    i1 = i1 + i3;
                    ((int[]) arg2)[i0] = i1;
                    return;
            }
        }
    }
}
