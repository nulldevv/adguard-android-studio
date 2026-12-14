package B0;

/** NotificationManager.kt */
public final class c$h$b extends kotlin.jvm.internal.r implements B6.a {
    public final boolean e;
    public final CharSequence i;
    public final android.content.Context j;

    public c$h$b(boolean flag, CharSequence charSequence, android.content.Context context) {
        super(0);
        this.e = flag;
        this.i = charSequence;
        this.j = context;
    }

    public Object invoke() {
        this.invokeTyped();
        m6.E item = m6.E.a;
        return item;
    }

    public final void invokeTyped() {
        F2.a item = B0.c.C();
        boolean flag = this.e;
        CharSequence charSequence = this.i;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Request \'show a toast\' received, long length: ");
        stringBuilder.append(flag);
        stringBuilder.append(", text: [");
        stringBuilder.append((Object) charSequence);
        stringBuilder.append("]");
        String text = stringBuilder.toString();
        item.info(text);
        android.content.Context context = this.j;
        CharSequence charSequence2 = this.i;
        boolean flag2 = this.e;
        android.widget.Toast toast = android.widget.Toast.makeText(context, charSequence2, (flag2 ? 1 : 0));
        toast.show();
    }
}
