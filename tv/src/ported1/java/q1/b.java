package q1;

/** R8$$SyntheticClass */
public final class b implements com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction {
    public final q1.f a;
    public final java.util.Calendar b;

    public b(q1.f item, java.util.Calendar calendar) {
        this.a = item;
        this.b = calendar;
    }

    public final Object execute(Object[] array) {
        q1.f item = this.a;
        java.util.Calendar calendar = this.b;
        return q1.f.o(item, calendar, array);
    }
}
