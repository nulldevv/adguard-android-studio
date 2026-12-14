package androidx.room;

/** FtsOptions.kt */
public final class FtsOptions {
    public static final androidx.room.FtsOptions INSTANCE;
    public static final String TOKENIZER_ICU = "icu";
    public static final String TOKENIZER_PORTER = "porter";
    public static final String TOKENIZER_SIMPLE = "simple";
    public static final String TOKENIZER_UNICODE61 = "unicode61";

    static {
        androidx.room.FtsOptions ftsOptions = new androidx.room.FtsOptions();
        INSTANCE = ftsOptions;
    }

    private FtsOptions() {}
}
