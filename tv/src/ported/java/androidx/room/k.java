package androidx.room;

/** R8$$SyntheticClass */
public final class k implements Runnable {
    public final androidx.room.QueryInterceptorDatabase e;
    public final String i;

    public k(androidx.room.QueryInterceptorDatabase queryInterceptorDatabase, String text) {
        this.e = queryInterceptorDatabase;
        this.i = text;
    }

    public final void run() {
        androidx.room.QueryInterceptorDatabase queryInterceptorDatabase = this.e;
        String text = this.i;
        androidx.room.QueryInterceptorDatabase.i(queryInterceptorDatabase, text);
    }
}
