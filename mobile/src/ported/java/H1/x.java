package H1;

/** SearchEngine_N86_7a5b5a0fa7.kt */
public enum x {
    DuckDuckGo(0),
    Google(1),
    Bing(2),
    Yahoo(3),
    Baidu(4),
    Yandex(5);

    private static final m7.a $ENTRIES = m7.b.a(values());
    private final int code;

    x(int code) {
        this.code = code;
    }

    public static m7.a getEntries() {
        return H1.x.$ENTRIES;
    }

    public final int getCode() {
        return this.code;
    }
}
