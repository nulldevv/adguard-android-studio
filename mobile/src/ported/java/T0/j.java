package T0;

/** VpnPrepareState.kt */
public enum j {
    Success,
    Canceled,
    NoFirmwareSupport,
    SystemDialogDoesNotSupport,
    NotReady,
    Fail;

    private static final m7.a $ENTRIES = m7.b.a(values());
    public static final T0.j$a Companion = new T0.j$a(null);
    private V4.a$a errorType;

    public static m7.a getEntries() {
        return T0.j.$ENTRIES;
    }

    public final V4.a$a getErrorType() {
        return this.errorType;
    }

    public final void setErrorType(V4.a$a item) {
        this.errorType = item;
    }

    public String toString() {
        String text = this.name();
        V4.a$a item = this.errorType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[state=");
        stringBuilder.append(text);
        stringBuilder.append(" errorType=");
        stringBuilder.append((Object) item);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public final T0.j with(V4.a$a errorType) {
        kotlin.jvm.internal.p.g((Object) errorType, "errorType");
        this.errorType = errorType;
        return this;
    }
}
