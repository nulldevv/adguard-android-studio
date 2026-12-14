package B2;

/** ReceiverExtensions.kt */
public final class i {
    private i() {}

    public static final void a(android.content.Context context, android.content.BroadcastReceiver receiver, android.content.IntentFilter intentFilter, boolean flag) {
        kotlin.jvm.internal.p.f((Object) context, "<this>");
        kotlin.jvm.internal.p.f((Object) receiver, "receiver");
        kotlin.jvm.internal.p.f((Object) intentFilter, "intentFilter");
        n2.a item = n2.a.a;
        boolean flag2 = item.i();
        if (!flag2) {
            context.registerReceiver(receiver, intentFilter);
            return;
        }
        if (!flag) {
            context.registerReceiver(receiver, intentFilter, 4);
            return;
        }
        context.registerReceiver(receiver, intentFilter, 2);
    }
}
