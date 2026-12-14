package S4;

/** BaseNotificationManager.kt */
public final class b$n extends kotlin.jvm.internal.r implements t7.a {
    public final kotlin.jvm.functions.Function1 e;
    public final S4.b i;

    public b$n(kotlin.jvm.functions.Function1 function1, S4.b item) {
        super(0);
        this.e = function1;
        this.i = item;
    }

    public final androidx.core.app.NotificationCompat$Builder a() {
        kotlin.jvm.functions.Function1 function1 = this.e;
        S4.b item = this.i;
        android.content.Context context = item.p();
        Object object = function1.invoke((Object) context);
        return (androidx.core.app.NotificationCompat$Builder) object;
    }

    public Object invoke() {
        androidx.core.app.NotificationCompat$Builder builder = this.a();
        return builder;
    }
}
