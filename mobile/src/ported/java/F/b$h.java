package F;

/** PermissionsProvider.kt */
public final class b$h extends kotlin.jvm.internal.r implements t7.a {
    public final F.b e;
    public final F.b$e[] i;

    public b$h(F.b item, F.b$e[] array) {
        super(0);
        this.e = item;
        this.i = array;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        F.b item = this.e;
        F.b$e[] array = this.i;
        int length = array.length;
        Object[] array2 = java.util.Arrays.copyOf((Object[]) array, length);
        F.b$e[] array3 = (F.b$e[]) array2;
        F.b.b(item, array3);
    }
}
