package androidx.core.view;

import android.view.MenuItem;
import java.util.Iterator;
import p025C6.KMarkers;
import p188U7.Sequence2;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.functions.Function2;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.core.view.MenuKt, reason: use source file name */
/* JADX INFO: compiled from: Menu.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010)\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001c\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\n¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u001c\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0003H\u0086\u0002¢\u0006\u0004\b\b\u0010\t\u001a\u001c\u0010\u000b\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u0003H\u0086\n¢\u0006\u0004\b\u000b\u0010\f\u001a\u0014\u0010\r\u001a\u00020\u0007*\u00020\u0000H\u0086\b¢\u0006\u0004\b\r\u0010\u000e\u001a\u0014\u0010\u000f\u001a\u00020\u0007*\u00020\u0000H\u0086\b¢\u0006\u0004\b\u000f\u0010\u000e\u001a(\u0010\u0012\u001a\u00020\n*\u00020\u00002\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0010H\u0086\b¢\u0006\u0004\b\u0012\u0010\u0013\u001a.\u0010\u0015\u001a\u00020\n*\u00020\u00002\u0018\u0010\u0011\u001a\u0014\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\n0\u0014H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u001a\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00030\u0017*\u00020\u0000H\u0086\u0002¢\u0006\u0004\b\u0018\u0010\u0019\u001a\u001c\u0010\u001a\u001a\u00020\n*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0086\b¢\u0006\u0004\b\u001a\u0010\u001b\"\u0016\u0010\u001e\u001a\u00020\u0001*\u00020\u00008Æ\u0002¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001d\"\u001b\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00030\u001f*\u00020\u00008F¢\u0006\u0006\u001a\u0004\b \u0010!¨\u0006#"}, m19802d2 = {"Landroid/view/Menu;", "", "index", "Landroid/view/MenuItem;", "get", "(Landroid/view/Menu;I)Landroid/view/MenuItem;", "item", "", "contains", "(Landroid/view/Menu;Landroid/view/MenuItem;)Z", "Lm6/E;", "minusAssign", "(Landroid/view/Menu;Landroid/view/MenuItem;)V", "isEmpty", "(Landroid/view/Menu;)Z", "isNotEmpty", "Lkotlin/Function1;", "action", "forEach", "(Landroid/view/Menu;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function2;", "forEachIndexed", "(Landroid/view/Menu;Lkotlin/jvm/functions/Function2;)V", "", "iterator", "(Landroid/view/Menu;)Ljava/util/Iterator;", "removeItemAt", "(Landroid/view/Menu;I)V", "getSize", "(Landroid/view/Menu;)I", "size", "LU7/h;", "getChildren", "(Landroid/view/Menu;)LU7/h;", "children", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Menu {

    /* JADX INFO: renamed from: androidx.core.view.MenuKt$iterator$1 */
    /* JADX INFO: compiled from: Menu.kt */
    @Metadata(m19801d1 = {"\u0000%\n\u0000\n\u0002\u0010)\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0010\u0010\u0004\u001a\u00020\u0003H\u0096\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nR\u0016\u0010\f\u001a\u00020\u000b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"androidx/core/view/MenuKt$iterator$1", "", "Landroid/view/MenuItem;", "", "hasNext", "()Z", "next", "()Landroid/view/MenuItem;", "Lm6/E;", "remove", "()V", "", "index", "I", "core-ktx_release"}, m19803k = 1, m19804mv = {1, 8, 0})
    public static final class C25601 implements Iterator<MenuItem>, KMarkers {
        final /* synthetic */ android.view.Menu $this_iterator;
        private int index;

        public C25601(android.view.Menu menu) {
            this.$this_iterator = menu;
        }

        @Override // java.util.Iterator
        public boolean hasNext() {
            return this.index < this.$this_iterator.size();
        }

        @Override // java.util.Iterator
        public void remove() {
            Unit unit;
            android.view.Menu menu = this.$this_iterator;
            int i9 = this.index - 1;
            this.index = i9;
            MenuItem item = menu.getItem(i9);
            if (item != null) {
                menu.removeItem(item.getItemId());
                unit = Unit.f18551a;
            } else {
                unit = null;
            }
            if (unit == null) {
                throw new IndexOutOfBoundsException();
            }
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // java.util.Iterator
        public MenuItem next() {
            android.view.Menu menu = this.$this_iterator;
            int i9 = this.index;
            this.index = i9 + 1;
            MenuItem item = menu.getItem(i9);
            if (item != null) {
                return item;
            }
            throw new IndexOutOfBoundsException();
        }
    }

    public static final boolean contains(android.view.Menu menu, MenuItem menuItem) {
        int size = menu.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (Intrinsics.m19854a(menu.getItem(i9), menuItem)) {
                return true;
            }
        }
        return false;
    }

    public static final void forEach(android.view.Menu menu, Function1<? super MenuItem, Unit> function1) {
        int size = menu.size();
        for (int i9 = 0; i9 < size; i9++) {
            function1.invoke(menu.getItem(i9));
        }
    }

    public static final void forEachIndexed(android.view.Menu menu, Function2<? super Integer, ? super MenuItem, Unit> function2) {
        int size = menu.size();
        for (int i9 = 0; i9 < size; i9++) {
            function2.mo26418invoke(Integer.valueOf(i9), menu.getItem(i9));
        }
    }

    public static final MenuItem get(android.view.Menu menu, int i9) {
        return menu.getItem(i9);
    }

    public static final Sequence2<MenuItem> getChildren(final android.view.Menu menu) {
        return new Sequence2<MenuItem>() { // from class: androidx.core.view.MenuKt$children$1
            @Override // p188U7.Sequence2
            public Iterator<MenuItem> iterator() {
                return Menu.iterator(menu);
            }
        };
    }

    public static final int getSize(android.view.Menu menu) {
        return menu.size();
    }

    public static final boolean isEmpty(android.view.Menu menu) {
        return menu.size() == 0;
    }

    public static final boolean isNotEmpty(android.view.Menu menu) {
        return menu.size() != 0;
    }

    public static final Iterator<MenuItem> iterator(android.view.Menu menu) {
        return new C25601(menu);
    }

    public static final void minusAssign(android.view.Menu menu, MenuItem menuItem) {
        menu.removeItem(menuItem.getItemId());
    }

    public static final void removeItemAt(android.view.Menu menu, int i9) {
        Unit unit;
        MenuItem item = menu.getItem(i9);
        if (item != null) {
            menu.removeItem(item.getItemId());
            unit = Unit.f18551a;
        } else {
            unit = null;
        }
        if (unit == null) {
            throw new IndexOutOfBoundsException();
        }
    }
}
