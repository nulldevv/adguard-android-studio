package n4;

/** MigrationManagerImpl.kt */
public final class i$d$b extends kotlin.jvm.internal.r implements t7.a {
    public final n4.i e;
    public final int i;

    public i$d$b(n4.i item, int value) {
        super(0);
        this.e = item;
        this.i = value;
    }

    public Object invoke() {
        java.util.List list = this.invokeTyped();
        return list;
    }

    public final java.util.List invokeTyped() {
        n4.i item = this.e;
        n4.m item2 = n4.i.g(item);
        int value = this.i;
        n4.n item3 = item2.c(value);
        if (item3 == null) {
            String[] array = new String[] {"Description", "unknown to this build"};
            return f7.q.p((Object[]) array);
        }
        String text = item3.a();
        if (text != null) {
            String[] array2 = new String[] {"Description", text};
            return f7.q.p((Object[]) array2);
        }
        String[] array3 = new String[] {"Description", "unknown to this build"};
        return f7.q.p((Object[]) array3);
    }
}
