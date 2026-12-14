package S4;

/** BaseNotificationManager.kt */
public final class b$g extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final S4.b e;
    public final S4.c i;
    public final int j;
    public final kotlin.jvm.functions.Function2 k;
    public final kotlin.jvm.functions.Function2 l;

    public b$g(S4.b item, S4.c item2, int value, kotlin.jvm.functions.Function2 function2, kotlin.jvm.functions.Function2 function22) {
        super(1);
        this.e = item;
        this.i = item2;
        this.j = value;
        this.k = function2;
        this.l = function22;
    }

    public final androidx.core.app.NotificationCompat$Builder a(android.content.Context localContext) {
        kotlin.jvm.internal.p.g((Object) localContext, "localContext");
        S4.b item = this.e;
        S4.c item2 = this.i;
        J4.a item3 = new J4.a(localContext, item2);
        S4.b item4 = this.e;
        S4.c item5 = this.i;
        kotlin.jvm.functions.Function2 function2 = this.k;
        item4.h(item3, item5);
        function2.invoke((Object) item3, (Object) localContext);
        S4.b item6 = this.e;
        String text = item6.r();
        int value = this.j;
        Integer integer = Integer.valueOf(value);
        e7.n item7 = e7.t.a((Object) text, (Object) integer);
        kotlin.jvm.functions.Function1 function1 = item3.r(item7);
        Object object = function1.invoke((Object) localContext);
        androidx.core.app.NotificationCompat$Builder builder = (androidx.core.app.NotificationCompat$Builder) object;
        S4.c item8 = this.i;
        S4.d item9 = item8.getGroup();
        if (item9 == null) {
            androidx.core.app.NotificationCompat$Builder builder2 = builder.setGroup((String) null);
            kotlin.jvm.functions.Function2 function22 = this.l;
            if (function22 == null) {
                kotlin.jvm.internal.p.f((Object) builder2, "also(...)");
                int value2 = this.j;
                return S4.b.g(item, builder2, localContext, value2);
            }
            kotlin.jvm.internal.p.d((Object) builder2);
            function22.invoke((Object) builder2, (Object) localContext);
            kotlin.jvm.internal.p.f((Object) builder2, "also(...)");
            int value3 = this.j;
            return S4.b.g(item, builder2, localContext, value3);
        }
        String text2 = item9.a();
        androidx.core.app.NotificationCompat$Builder builder3 = builder.setGroup(text2);
        kotlin.jvm.functions.Function2 function23 = this.l;
        if (function23 == null) {
            kotlin.jvm.internal.p.f((Object) builder3, "also(...)");
            int value4 = this.j;
            return S4.b.g(item, builder3, localContext, value4);
        }
        kotlin.jvm.internal.p.d((Object) builder3);
        function23.invoke((Object) builder3, (Object) localContext);
        kotlin.jvm.internal.p.f((Object) builder3, "also(...)");
        int value5 = this.j;
        return S4.b.g(item, builder3, localContext, value5);
    }

    public Object invoke(Object object) {
        android.content.Context context = (android.content.Context) object;
        androidx.core.app.NotificationCompat$Builder builder = this.a(context);
        return builder;
    }
}
