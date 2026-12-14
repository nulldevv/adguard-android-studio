package androidx.room;

/** R8$$SyntheticClass */
public final class j implements Runnable {
    public final androidx.room.QueryInterceptorDatabase e;
    public final String i;
    public final Object[] j;

    public j(androidx.room.QueryInterceptorDatabase queryInterceptorDatabase, String text, Object[] array) {
        this.e = queryInterceptorDatabase;
        this.i = text;
        this.j = array;
    }

    public final void run() {
        androidx.room.QueryInterceptorDatabase queryInterceptorDatabase = this.e;
        String text = this.i;
        Object[] array = this.j;
        androidx.room.QueryInterceptorDatabase.K(queryInterceptorDatabase, text, array);
    }
}
