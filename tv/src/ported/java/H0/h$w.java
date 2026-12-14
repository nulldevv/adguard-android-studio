package H0;

/** PlusManagerNotificationAssistantImpl.kt */
public final class h$w extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final kotlin.jvm.functions.Function2 e;

    public h$w(kotlin.jvm.functions.Function2 function2) {
        super(2);
        this.e = function2;
    }

    public final void a(J3.a item, android.content.Context context) {
        kotlin.jvm.internal.p.f((Object) item, "$this$showNotification");
        kotlin.jvm.internal.p.f((Object) context, "context");
        kotlin.jvm.functions.Function2 function2 = this.e;
        function2.invoke((Object) item, (Object) context);
    }

    public Object invoke(Object object, Object object2) {
        J3.a item = (J3.a) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
