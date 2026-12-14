package j2;

/** IntegrationReceiver.kt */
public final class e$b extends kotlin.jvm.internal.r implements B6.a {
    public final android.content.Context e;
    public final android.content.Intent i;
    public final j2.e j;

    public e$b(android.content.Context context, android.content.Intent intent, j2.e item) {
        super(0);
        this.e = context;
        this.i = intent;
        this.j = item;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.a item = j2.e.b();
        item.info("Starting to process...");
        android.content.Context context = this.e;
        if (context == null) {
            F2.a item2 = j2.e.b();
            item2.info("Intent is not suitable");
            return;
        }
        android.content.Intent intent = this.i;
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.a((Object) null, (Object) "synchronize");
            if (flag) {
                android.content.Intent intent2 = this.i;
                String text = intent2.getAction();
                F2.a item3 = j2.e.b();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Action \'");
                stringBuilder.append(text);
                stringBuilder.append("\' received, let\'s notify about the synchronization is needed");
                String text2 = stringBuilder.toString();
                item3.info(text2);
                j2.e item4 = this.j;
                p2.e item5 = j2.e.a(item4);
                j2.h item6 = new j2.h();
                Class type = j2.h.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.G.b(type);
                item5.b((Object) kClass, (Object) item6);
                F2.a item7 = j2.e.b();
                item7.info("Intent processing is finished");
                return;
            }
            F2.a item8 = j2.e.b();
            item8.info("Intent is not suitable");
            return;
        }
        String text3 = intent.getAction();
        boolean flag2 = kotlin.jvm.internal.p.a((Object) text3, (Object) "synchronize");
        if (flag2) {
            android.content.Intent intent3 = this.i;
            String text4 = intent3.getAction();
            F2.a item9 = j2.e.b();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Action \'");
            stringBuilder2.append(text4);
            stringBuilder2.append("\' received, let\'s notify about the synchronization is needed");
            String text5 = stringBuilder2.toString();
            item9.info(text5);
            j2.e item10 = this.j;
            p2.e item11 = j2.e.a(item10);
            j2.h item12 = new j2.h();
            Class type2 = j2.h.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.G.b(type2);
            item11.b((Object) kClass2, (Object) item12);
            F2.a item13 = j2.e.b();
            item13.info("Intent processing is finished");
            return;
        }
        F2.a item14 = j2.e.b();
        item14.info("Intent is not suitable");
    }
}
