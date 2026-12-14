package M8;

/** SequenceBuilder.kt */
public abstract class j {
    public j() {}

    public abstract Object a(Object object, j7.d item);

    public final Object b(M8.h item, j7.d item2) {
        java.util.Iterator iterator = item.iterator();
        Object object = this.c(iterator, item2);
        Object object2 = k7.b.d();
        if (object != object2) {
            e7.E item3 = e7.E.a;
            return item3;
        }
        return object;
    }

    public abstract Object c(java.util.Iterator iterator, j7.d item);
}
