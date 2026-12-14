package B0;

/** NotificationManager.kt */
public final class c$g$b extends kotlin.jvm.internal.r implements B6.a {
    public final int e;
    public final boolean i;
    public final android.content.Context j;

    public c$g$b(int value, boolean flag, android.content.Context context) {
        super(0);
        this.e = value;
        this.i = flag;
        this.j = context;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.a item = B0.c.C();
        int value = this.e;
        boolean flag = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'show a toast\' received, the string ID: ");
        stringBuilder.append(value);
        stringBuilder.append(", long length: ");
        stringBuilder.append(flag);
        String text = stringBuilder.toString();
        item.info(text);
        int value2 = this.e;
        if (value2 == 0) {
            F2.a item2 = B0.c.C();
            item2.warn("Can\'t show a toast, the string ID equals to unknown");
            return;
        }
        android.content.Context context = this.j;
        boolean flag2 = this.i;
        android.widget.Toast toast = android.widget.Toast.makeText(context, value2, (flag2 ? 1 : 0));
        toast.show();
    }
}
