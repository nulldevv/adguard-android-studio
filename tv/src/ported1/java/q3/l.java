package q3;

/** PreferencesHansel.kt */
public final class l implements q3.f {
    public static final q3.l$a d;
    public final q3.g a;
    public final r3.c b;
    public final String c;

    static {
        q3.l$a item = new q3.l$a((kotlin.jvm.internal.h) null);
        d = item;
    }

    public l(q3.g adapterFactory, r3.c prefsInfo, String crumbKey) {
        kotlin.jvm.internal.p.f((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.f((Object) prefsInfo, "prefsInfo");
        kotlin.jvm.internal.p.f((Object) crumbKey, "crumbKey");
        this.a = adapterFactory;
        this.b = prefsInfo;
        this.c = crumbKey;
    }

    public l(q3.g item, r3.c item2, String text, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, ((value & 4) != 0 ? "point_id" : text));
    }

    public Integer a() {
        q3.g item = this.a;
        r3.c item2 = this.b;
        r3.b item3 = item.a(item2);
        String text = this.c;
        h3.d item4 = new h3.d(text);
        return item3.p((h3.c) item4, (Integer) null);
    }

    public void b(int value) {
        q3.g item = this.a;
        r3.c item2 = this.b;
        r3.b item3 = item.a(item2);
        String text = this.c;
        h3.d item4 = new h3.d(text);
        Integer integer = Integer.valueOf(value);
        item3.n((h3.c) item4, integer);
    }
}
