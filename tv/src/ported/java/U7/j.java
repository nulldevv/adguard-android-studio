package U7;

/** SequenceBuilder.kt */
public abstract class j {
    public j() {}

    public abstract Object a(Object object, r6.d item);

    public final Object d(U7.h item, r6.d item2) {
        java.util.Iterator iterator = item.iterator();
        Object object = this.e(iterator, item2);
        Object object2 = s6.b.d();
        if (object != object2) {
            m6.E item3 = m6.E.a;
            return item3;
        }
        return object;
    }

    public abstract Object e(java.util.Iterator iterator, r6.d item);
}
