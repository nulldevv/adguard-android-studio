package g3;

import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import t7.a;

/** BaseYoutubeActivity.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0004\u0018\u00002\u00020\u0001B+\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0004\b\t\u0010\nR\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0011R\u0017\u0010\b\u001a\u00020\u00078\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u0012\u001a\u0004\b\u000b\u0010\u0013\u00a8\u0006\u0014"},
    d2 = {"Lg3/d$d;", "", "", "homeAsUpIndicator", "Lkotlin/Function0;", "", "getLocale", "", "errorButtonAvailable", "<init>", "(ILt7/a;Z)V", "a", "I", "c", "()I", "b", "Lt7/a;", "()Lt7/a;", "Z", "()Z", "adguard_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$d {
    public final int a;
    public final a b;
    public final boolean c;

    public d$d() {
        this(0, null, false, 7, null);
    }

    public d$d(int homeAsUpIndicator, a getLocale, boolean errorButtonAvailable) {
        p.g(getLocale, "getLocale");
        this.a = homeAsUpIndicator;
        this.b = getLocale;
        this.c = errorButtonAvailable;
    }

    public d$d(int number, a value, boolean flag, int number2, h value2) {
        this(((number2 & 1) != 0 ? 0 : number), (a)((number2 & 2) != 0 ? g3.d$d$a.e : value), ((number2 & 4) != 0 ? true : flag));
    }

    public final boolean a() {
        return this.c;
    }

    public final a b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }
}
