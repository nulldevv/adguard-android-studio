package P3;

import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;

/** Group.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0004\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\b\u0010\tR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\u0011\u0010\u000e\u001a\u0004\b\r\u0010\u0010R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013\u00a8\u0006\u0014"},
    d2 = {"LP3/d;", "", "", "group", "", "groupTitle", "groupMessage", "groupSubText", "<init>", "(Ljava/lang/String;IILjava/lang/Integer;)V", "a", "Ljava/lang/String;", "()Ljava/lang/String;", "b", "I", "d", "()I", "c", "Ljava/lang/Integer;", "()Ljava/lang/Integer;", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d {
    public final String a;
    public final int b;
    public final int c;
    public final Integer d;

    public d(String group, int groupTitle, int groupMessage, Integer groupSubText) {
        p.f(group, "group");
        this.a = group;
        this.b = groupTitle;
        this.c = groupMessage;
        this.d = groupSubText;
    }

    public d(String text, int number, int number2, Integer integer, int number3, h value) {
        this(text, number, ((number3 & 4) != 0 ? number : number2), ((number3 & 8) != 0 ? null : integer));
    }

    public final String a() {
        return this.a;
    }

    public final int b() {
        return this.c;
    }

    public final Integer c() {
        return this.d;
    }

    public final int d() {
        return this.b;
    }
}
