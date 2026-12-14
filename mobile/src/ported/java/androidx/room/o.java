package androidx.room;

/** R8$$SyntheticClass */
public final class o implements Runnable {
    public final androidx.room.QueryInterceptorDatabase e;
    public final String i;
    public final java.util.List j;

    public o(androidx.room.QueryInterceptorDatabase queryInterceptorDatabase, String text, java.util.List list) {
        this.e = queryInterceptorDatabase;
        this.i = text;
        this.j = list;
    }

    public final void run() {
        androidx.room.QueryInterceptorDatabase queryInterceptorDatabase = this.e;
        String text = this.i;
        java.util.List list = this.j;
        androidx.room.QueryInterceptorDatabase.f(queryInterceptorDatabase, text, list);
    }
}
