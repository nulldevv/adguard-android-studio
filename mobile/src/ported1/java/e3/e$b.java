package e3;

/** IntegrationReceiver.kt */
public final class e$b extends kotlin.jvm.internal.r implements t7.a {
    public final android.content.Context e;
    public final android.content.Intent i;
    public final e3.e j;

    public e$b(android.content.Context context, android.content.Intent intent, e3.e item) {
        super(0);
        this.e = context;
        this.i = intent;
        this.j = item;
    }

    public Object invoke() {
        this.invokeTyped();
        e7.E item = e7.E.a;
        return item;
    }

    public final void invokeTyped() {
        C3.a item = e3.e.b();
        item.info("Starting to process...");
        android.content.Context context = this.e;
        if (context == null) {
            C3.a item2 = e3.e.b();
            item2.info("Intent is not suitable");
            return;
        }
        android.content.Intent intent = this.i;
        if (intent == null) {
            boolean flag = kotlin.jvm.internal.p.b((Object) null, (Object) "synchronize");
            if (flag) {
                android.content.Intent intent2 = this.i;
                String text = intent2.getAction();
                C3.a item3 = e3.e.b();
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Action \'");
                stringBuilder.append(text);
                stringBuilder.append("\' received, let\'s notify about the synchronization is needed");
                String text2 = stringBuilder.toString();
                item3.info(text2);
                e3.e item4 = this.j;
                m3.e item5 = e3.e.a(item4);
                e3.h item6 = new e3.h();
                Class type = e3.h.class;
                kotlin.reflect.KClass kClass = kotlin.jvm.internal.H.b(type);
                item5.a((Object) kClass, (Object) item6);
                C3.a item7 = e3.e.b();
                item7.info("Intent processing is finished");
                return;
            }
            C3.a item8 = e3.e.b();
            item8.info("Intent is not suitable");
            return;
        }
        String text3 = intent.getAction();
        boolean flag2 = kotlin.jvm.internal.p.b((Object) text3, (Object) "synchronize");
        if (flag2) {
            android.content.Intent intent3 = this.i;
            String text4 = intent3.getAction();
            C3.a item9 = e3.e.b();
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("Action \'");
            stringBuilder2.append(text4);
            stringBuilder2.append("\' received, let\'s notify about the synchronization is needed");
            String text5 = stringBuilder2.toString();
            item9.info(text5);
            e3.e item10 = this.j;
            m3.e item11 = e3.e.a(item10);
            e3.h item12 = new e3.h();
            Class type2 = e3.h.class;
            kotlin.reflect.KClass kClass2 = kotlin.jvm.internal.H.b(type2);
            item11.a((Object) kClass2, (Object) item12);
            C3.a item13 = e3.e.b();
            item13.info("Intent processing is finished");
            return;
        }
        C3.a item14 = e3.e.b();
        item14.info("Intent is not suitable");
    }
}
