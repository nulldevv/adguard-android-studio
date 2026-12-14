package androidx.core.view;

/** Menu.kt */
public final class MenuKt$iterator$1 implements java.util.Iterator, u7.a {
    final android.view.Menu $this_iterator;
    private int index;

    public MenuKt$iterator$1(android.view.Menu menu) {
        this.$this_iterator = menu;
    }

    public boolean hasNext() {
        int value = this.index;
        android.view.Menu menu = this.$this_iterator;
        int value2 = menu.size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public android.view.MenuItem nextTyped() {
        android.view.Menu menu = this.$this_iterator;
        int value = this.index;
        int value2 = (value + 1);
        this.index = value2;
        android.view.MenuItem menuItem = menu.getItem(value);
        if (menuItem == null) {
            IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException();
            throw indexOutOfBoundsException;
        }
        return menuItem;
    }

    public Object next() {
        android.view.MenuItem menuItem = this.nextTyped();
        return menuItem;
    }

    public void remove() {
        android.view.Menu menu = this.$this_iterator;
        int value = this.index;
        int value2 = (value + -1);
        this.index = value2;
        android.view.MenuItem menuItem = menu.getItem(value2);
        if (menuItem == null) {
            if (0 == 0) {
                IndexOutOfBoundsException indexOutOfBoundsException = new IndexOutOfBoundsException();
                throw indexOutOfBoundsException;
            }
            return;
        }
        int value3 = menuItem.getItemId();
        menu.removeItem(value3);
        e7.E item = e7.E.a;
        if (item == null) {
            IndexOutOfBoundsException indexOutOfBoundsException2 = new IndexOutOfBoundsException();
            throw indexOutOfBoundsException2;
        }
    }
}
