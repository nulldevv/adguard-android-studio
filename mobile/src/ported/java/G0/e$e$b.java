package G0;
import e.l;
import G0.e$e$b$a;
import G0.e$d;

/** SlowDownNotificationManager.kt */
public final class e$e$b extends kotlin.jvm.internal.r implements kotlin.jvm.functions.Function1 {
    public final android.content.Context e;

    public e$e$b(android.content.Context context) {
        super(1);
        this.e = context;
    }

    public final CharSequence a(e$d it) {
        kotlin.jvm.internal.p.g((Object) it, "it");
        int[] array = e$e$b$a.a;
        int value = ((Enum) it).ordinal();
        int value2 = array[value];
        if (value2 == 1) {
            android.content.Context context = this.e;
            int value3 = l.oA;
            String text = context.getString(value3);
            kotlin.jvm.internal.p.f((Object) text, "getString(...)");
            return text;
        }
        if (value2 == 2) {
            android.content.Context context2 = this.e;
            int value4 = l.pA;
            String text2 = context2.getString(value4);
            kotlin.jvm.internal.p.f((Object) text2, "getString(...)");
            return text2;
        }
        if (value2 != 3) {
            e7.l item = new e7.l();
            throw item;
        }
        android.content.Context context3 = this.e;
        int value5 = l.qA;
        String text3 = context3.getString(value5);
        kotlin.jvm.internal.p.f((Object) text3, "getString(...)");
        return text3;
    }

    public Object invoke(Object object) {
        e$d item = (e$d) object;
        CharSequence charSequence = this.a(item);
        return charSequence;
    }
}
