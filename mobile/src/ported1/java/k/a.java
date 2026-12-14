package k;

/** RawData.kt */
public abstract class a implements X3.b {
    public static final k.a$a i;
    public final int e;

    static {
        k.a$a item = new k.a$a((kotlin.jvm.internal.h) null);
        i = item;
    }

    public a(int value) {
        this.e = value;
    }

    public a(int value, kotlin.jvm.internal.h item) {
        this(value);
    }

    public void serialize(c4.b view) {
        kotlin.jvm.internal.p.g((Object) view, "view");
        int value = this.e;
        Integer integer = Integer.valueOf(value);
        view.j("version", integer);
    }
}
