package B1;

/** R8$$SyntheticClass */
public final class b implements com.adguard.mobile.multikit.common.storage.db.driver.SqliteFunction {
    public final B1.f a;
    public final java.util.Calendar b;

    public b(B1.f item, java.util.Calendar calendar) {
        this.a = item;
        this.b = calendar;
    }

    public final Object execute(Object[] array) {
        B1.f item = this.a;
        java.util.Calendar calendar = this.b;
        return B1.f.p(item, calendar, array);
    }
}
