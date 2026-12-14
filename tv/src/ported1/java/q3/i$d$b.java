package q3;

/** MigrationManagerImpl.kt */
public final class i$d$b extends kotlin.jvm.internal.r implements B6.a {
    public final q3.i e;
    public final int i;

    public i$d$b(q3.i item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        q3.i item = this.e;
        q3.m item2 = q3.i.g(item);
        int value = this.i;
        q3.n item3 = item2.c(value);
        if (item3 == null) {
            String[] array = new String[] {"Description", "unknown to this build"};
            return n6.q.p((Object[]) array);
        }
        String text = item3.a();
        if (text != null) {
            String[] array2 = new String[] {"Description", text};
            return n6.q.p((Object[]) array2);
        }
        String[] array3 = new String[] {"Description", "unknown to this build"};
        return n6.q.p((Object[]) array3);
    }
}
