package K0;

import K0.a$e;
import N0.f;
import N0.k;
import c0.b;
import c0.c;

/** PlusManager.kt */
@kotlin.Metadata(
    d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bf\u0018\u00002\u00020\u00012\u00020\u0002:\u0004\u001f !\"J\u000f\u0010\u0004\u001a\u00020\u0003H&\u00a2\u0006\u0004\b\u0004\u0010\u0005J#\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bH&\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH&\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0003H&\u00a2\u0006\u0004\b\u0011\u0010\u0005J\u0017\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u0012H&\u00a2\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0017H&\u00a2\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001d\u001a\u00020\u00142\u0006\u0010\u001c\u001a\u00020\u001bH&\u00a2\u0006\u0004\b\u001d\u0010\u001e\u00a8\u0006#"},
    d2 = {"LK0/a;", "Lc0/c;", "Lc0/b;", "LN0/k;", "cb", "()LN0/k;", "LK0/a$a;", "cacheStrategy", "LK0/a$e;", "retryStrategy", "l7", "(LK0/a$a;LK0/a$e;)LN0/k;", "", "key", "LN0/f;", "Y1", "(Ljava/lang/String;)LN0/f;", "V4", "LK0/c;", "plusSettings", "Le7/E;", "z6", "(LK0/c;)V", "", "id", "Ha", "(I)V", "LK0/a$d;", "listener", "x9", "(LK0/a$d;)V", "a", "c", "d", "e", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public interface a extends c, b {
    void Ha(int id);

    k V4();

    f Y1(String key);

    k cb();

    k l7(K0.a$a cacheStrategy, a$e retryStrategy);

    void x9(a$d listener);

    void z6(K0.c plusSettings);
}
