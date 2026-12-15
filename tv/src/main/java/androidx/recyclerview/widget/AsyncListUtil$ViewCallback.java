package androidx.recyclerview.widget;

/** AsyncListUtil.java */
public abstract class AsyncListUtil$ViewCallback {
    public static final int HINT_SCROLL_ASC = 2;
    public static final int HINT_SCROLL_DESC = 1;
    public static final int HINT_SCROLL_NONE = 0;

    public void extendRangeInto(int[] indices, int[] indices2, int number) {
        int number2 = indices[1];
        int number3 = indices[0];
        int number4 = number2 - number3 + 1;
        int number5 = number4 / 2;
        int number6;
        if (number == 1) {
            number6 = number4;
        } else {
            number6 = number5;
        }

        indices2[0] = number3 - number6;
        if (number != 2) {
            number4 = number5;
        }

        indices2[1] = number2 + number4;
    }

    public abstract void getItemRangeInto(int[] indices);

    public abstract void onDataRefresh();

    public abstract void onItemLoaded(int number);
}
