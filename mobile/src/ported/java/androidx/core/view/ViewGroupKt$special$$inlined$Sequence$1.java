package androidx.core.view;

/** Sequences.kt */
public final class ViewGroupKt$special$$inlined$Sequence$1 implements M8.h {
    final android.view.ViewGroup $this_descendants$inlined;

    public ViewGroupKt$special$$inlined$Sequence$1(android.view.ViewGroup viewGroup) {
        this.$this_descendants$inlined = viewGroup;
    }

    public java.util.Iterator iterator() {
        android.view.ViewGroup viewGroup = this.$this_descendants$inlined;
        M8.h item = androidx.core.view.ViewGroupKt.getChildren(viewGroup);
        java.util.Iterator iterator = item.iterator();
        androidx.core.view.ViewGroupKt$descendants$1$1 item2 = androidx.core.view.ViewGroupKt$descendants$1$1.INSTANCE;
        androidx.core.view.TreeIterator treeIterator = new androidx.core.view.TreeIterator(iterator, (kotlin.jvm.functions.Function1) item2);
        return treeIterator;
    }
}
