package L1;

/** SearchEngine_N93_3707ec4543.kt */
public enum H {
    DuckDuckGo(0),
    Google(1),
    Bing(2),
    Yahoo(3),
    Baidu(4),
    Yandex(5);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    H(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return L1.H.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
