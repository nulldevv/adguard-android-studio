package V4;

/** VpnNotPreparedException.kt */
public final class a extends Exception {
    public final V4.a$a e;

    public a(Exception exception) {
        super("VPN cannot be prepared", (Throwable) exception);
        if (exception != null) {
            boolean flag = exception instanceof NullPointerException;
            if (!flag) {
                boolean flag2 = exception instanceof android.content.ActivityNotFoundException;
                if (!flag2) {
                    V4.a$a item = V4.a$a.NoFirmwareSupport;
                    this.e = item;
                    return;
                }
                V4.a$a item2 = V4.a$a.SystemDialogDoesNotSupport;
                this.e = item2;
                return;
            }
            V4.a$a item3 = V4.a$a.NotReady;
            this.e = item3;
            return;
        }
        V4.a$a item4 = V4.a$a.Canceled;
        this.e = item4;
    }

    public final V4.a$a a() {
        return this.e;
    }

    public String toString() {
        V4.a$a item = this.e;
        String text = super.toString();
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append((Object) item);
        stringBuilder.append(": ");
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
