package androidx.core.view;

/** ViewGroup.kt */
public final class ViewGroupKt$iterator$1 implements java.util.Iterator, u7.a {
    final android.view.ViewGroup $this_iterator;
    private int index;

    public ViewGroupKt$iterator$1(android.view.ViewGroup viewGroup) {
        this.$this_iterator = viewGroup;
    }

    public boolean hasNext() {
        int value = this.index;
        android.view.ViewGroup viewGroup = this.$this_iterator;
        int value2 = viewGroup.getChildCount();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public android.view.View nextTyped() {
        android.view.ViewGroup viewGroup = this.$this_iterator;
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        android.view.View view = viewGroup.getChildAt(value);
        if (view == null) {
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException();
            throw indexOutOfBoundsException;
        }
        return view;
    }

    public Object next() {
        android.view.View view = this.nextTyped();
        return view;
    }

    public void remove() {
        android.view.ViewGroup viewGroup = this.$this_iterator;
        int value = this.index;
        int value2 = (value + -1);
        this.index = value2;
        viewGroup.removeViewAt(value2);
    }
}
