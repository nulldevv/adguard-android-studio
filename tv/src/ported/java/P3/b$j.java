package P3;

/** BaseNotificationManager.kt */
public final class b$j extends kotlin.jvm.internal.r implements B6.a {
    public final kotlin.jvm.functions.Function1 e;
    public final P3.b i;

    public b$j(kotlin.jvm.functions.Function1 function1, P3.b item) {
        super(0);
        this.e = function1;
        this.i = item;
    }

    public final androidx.core.app.NotificationCompat$Builder a() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        P3.b item = this.i;
        android.content.Context context = item.p();
        Object object = function1.invoke((Object) context);
        return (androidx.core.app.NotificationCompat$Builder) object;
    }

    public Object invoke() {
        androidx.core.app.NotificationCompat$Builder builder = this.a();
        return builder;
    }
}
