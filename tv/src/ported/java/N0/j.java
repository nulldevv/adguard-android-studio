package N0;

/** VpnPrepareState.kt */
public enum j {
    Success,
    Canceled,
    NoFirmwareSupport,
    SystemDialogDoesNotSupport,
    NotReady,
    Fail;

    private static final u6.a $ENTRIES = u6.b.a(values());
    public static final N0.j$a Companion = new N0.j$a(null);
    private S3.a$a errorType;

    public static u6.a getEntries() {
        return N0.j.$ENTRIES;
    }

    public final S3.a$a getErrorType() {
        return this.errorType;
    }

    public final void setErrorType(S3.a$a item) {
        this.errorType = item;
    }

    public String toString() {
        String text = this.name();
        S3.a$a item = this.errorType;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("[state=");
        stringBuilder.append(text);
        stringBuilder.append(" errorType=");
        stringBuilder.append((Object) item);
        stringBuilder.append("]");
        return stringBuilder.toString();
    }

    public final N0.j with(S3.a$a errorType) {
        kotlin.jvm.internal.p.f((Object) errorType, "errorType");
        this.errorType = errorType;
        return this;
    }
}
