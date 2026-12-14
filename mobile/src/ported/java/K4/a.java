package K4;

/** ActionButtonPackager.kt */
public final class a extends K4.b {
    public final i5.c g;
    public int h;

    public a(android.content.Context context, K4.c pendingIntentReceiver, int value) {
        super(pendingIntentReceiver, value);
        kotlin.jvm.internal.p.g((Object) context, "context");
        kotlin.jvm.internal.p.g((Object) pendingIntentReceiver, "pendingIntentReceiver");
        i5.c item = new i5.c(context);
        this.g = item;
    }

    public final int i() {
        return this.h;
    }

    public final i5.c j() {
        return this.g;
    }

    public final void k(int value) {
        this.h = value;
    }
}
