package n4;

/** PreferencesHansel.kt */
public final class l implements n4.f {
    public static final n4.l$a d;
    public final n4.g a;
    public final o4.c b;
    public final String c;

    static {
        n4.l$a item = new n4.l$a((kotlin.jvm.internal.h) null);
        d = item;
    }

    public l(n4.g adapterFactory, o4.c prefsInfo, String crumbKey) {
        kotlin.jvm.internal.p.g((Object) adapterFactory, "adapterFactory");
        kotlin.jvm.internal.p.g((Object) prefsInfo, "prefsInfo");
        kotlin.jvm.internal.p.g((Object) crumbKey, "crumbKey");
        this.a = adapterFactory;
        this.b = prefsInfo;
        this.c = crumbKey;
    }

    public l(n4.g item, o4.c item2, String text, int value, kotlin.jvm.internal.h item3) {
        this(item, item2, ((value & 4) != 0 ? "point_id" : text));
    }

    public Integer a() {
        n4.g item = this.a;
        o4.c item2 = this.b;
        o4.b item3 = item.e(item2);
        String text = this.c;
        e4.d item4 = new e4.d(text);
        return item3.h((e4.c) item4, (Integer) null);
    }

    public void b(int value) {
        n4.g item = this.a;
        o4.c item2 = this.b;
        o4.b item3 = item.e(item2);
        String text = this.c;
        e4.d item4 = new e4.d(text);
        Integer integer = Integer.valueOf(value);
        item3.t((e4.c) item4, integer);
    }
}
