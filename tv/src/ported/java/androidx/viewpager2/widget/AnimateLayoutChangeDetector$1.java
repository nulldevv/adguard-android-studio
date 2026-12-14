package androidx.viewpager2.widget;

/** AnimateLayoutChangeDetector.java */
class AnimateLayoutChangeDetector$1 implements java.util.Comparator {
    final androidx.viewpager2.widget.AnimateLayoutChangeDetector this$0;

    public AnimateLayoutChangeDetector$1(androidx.viewpager2.widget.AnimateLayoutChangeDetector animateLayoutChangeDetector) {
        this.this$0 = animateLayoutChangeDetector;
    }

    public int compare(Object object, Object object2) {
        int[] array = (int[]) object;
        int[] array2 = (int[]) object2;
        return this.compare(array, array2);
    }

    public int compare(int[] array, int[] array2) {
        int value = array[0];
        int value2 = array2[0];
        return (value - value2);
    }
}
