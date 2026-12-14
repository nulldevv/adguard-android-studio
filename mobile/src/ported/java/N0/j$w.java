package N0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class j$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function2 e;

    public j$w(kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = function2;
    }

    public final void a(J4.a item, android.content.Context context) {
        kotlin.jvm.internal.p.g((Object) item, "$this$showNotification");
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.functions.Function2 function2 = this.e;
        function2.invoke((Object) item, (Object) context);
    }

    public Object invoke(Object object, Object object2) {
        J4.a item = (J4.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        e7.E item2 = e7.E.a;
        return item2;
    }
}
