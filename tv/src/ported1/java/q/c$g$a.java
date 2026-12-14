package q;

/** ConflictCaseManagerImpl.kt */
public final class c$g$a extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function2 {
    public final android.content.Context e;
    public final q.c i;
    public final q.d j;
    public final java.util.Set k;

    public c$g$a(android.content.Context context, q.c item, q.d item2, java.util.Set set) {
        super(2);
        this.e = context;
        this.i = item;
        this.j = item2;
        this.k = set;
    }

    public final void a(K3.b item, android.content.Context it) {
        kotlin.jvm.internal.p.f((Object) item, "$this$onClick");
        kotlin.jvm.internal.p.f((Object) it, "it");
        item.g(0x10000000);
        android.content.Context context = this.e;
        Class type = com.adguard.android.ui.activity.NotificationWebsiteRedirectionActivity.class;
        android.content.Intent intent = new android.content.Intent(context, type);
        q.c item2 = this.i;
        q.d item3 = this.j;
        String text = q.c.U1(item2, item3);
        android.content.Intent intent2 = intent.putExtra("url", text);
        java.util.Set set = this.k;
        boolean flag = ((java.util.Collection) set).isEmpty();
        boolean flag2 = (flag ^ true);
        if (!flag2) {
            item.h(intent2);
            return;
        }
        String[] array = new String[0];
        Object[] array2 = ((java.util.Collection) set).toArray((Object[]) array);
        String[] array3 = (String[]) array2;
        intent2.putExtra("extra_package_name", array3);
        item.h(intent2);
    }

    public Object invoke(Object object, Object object2) {
        K3.b item = (K3.b) object;
        android.content.Context context = (android.content.Context) object2;
        this.a(item, context);
        m6.E item2 = m6.E.a;
        return item2;
    }
}
