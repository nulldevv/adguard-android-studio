package O2;

import O2.o;
import android.net.Uri;
import j0.e;
import java.util.List;
import kotlin.jvm.internal.p;

/** ImportUiState.kt */
@kotlin.Metadata(
    d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\u0004\b\u000b\u0010\fJ>\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0001\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fH\u00d6\u0001\u00a2\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012H\u00d6\u0001\u00a2\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\r\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006\u00a2\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006\u00a2\u0006\f\n\u0004\b\u001e\u0010 \u001a\u0004\b!\u0010\"R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006\u00a2\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010%\u00a8\u0006&"},
    d2 = {"LO2/c;", "", "Landroid/net/Uri;", "uri", "Lj0/e;", "requisite", "LO2/o;", "themeSnapshot", "", "LL/a;", "selectedCategories", "<init>", "(Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;)V", "a", "(Landroid/net/Uri;Lj0/e;LO2/o;Ljava/util/List;)LO2/c;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Landroid/net/Uri;", "f", "()Landroid/net/Uri;", "b", "Lj0/e;", "c", "()Lj0/e;", "LO2/o;", "e", "()LO2/o;", "d", "Ljava/util/List;", "()Ljava/util/List;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c {
    public final Uri a;
    public final e b;
    public final o c;
    public final List d;

    public c(Uri uri, e e3, o o2, List list) {
        p.g(uri, "uri");
        p.g(e3, "requisite");
        p.g(o2, "themeSnapshot");
        p.g(list, "selectedCategories");
        this.a = uri;
        this.b = e3;
        this.c = o2;
        this.d = list;
    }

    public static c b(c c3, Uri uri, e e3, o o2, List list, int n2, Object object) {
        if ((n2 & 1) != 0) {
            uri = c3.a;
        }
        if ((n2 & 2) != 0) {
            e3 = c3.b;
        }
        if ((n2 & 4) != 0) {
            o2 = c3.c;
        }
        if ((n2 & 8) != 0) {
            list = c3.d;
        }
        return c3.a(uri, e3, o2, list);
    }

    public final c a(Uri uri, e e3, o o2, List list) {
        p.g(uri, "uri");
        p.g(e3, "requisite");
        p.g(o2, "themeSnapshot");
        p.g(list, "selectedCategories");
        return new c(uri, e3, o2, list);
    }

    public final e c() {
        return this.b;
    }

    public final List d() {
        return this.d;
    }

    public final o e() {
        return this.c;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof c)) {
            return false;
        }
        object = (c)object;
        if (!p.b(this.a, ((c)object).a)) {
            return false;
        }
        if (!p.b(this.b, ((c)object).b)) {
            return false;
        }
        if (!p.b(this.c, ((c)object).c)) {
            return false;
        }
        return p.b(this.d, ((c)object).d);
    }

    public final Uri f() {
        return this.a;
    }

    public int hashCode() {
        return ((this.a.hashCode() * 31 + this.b.hashCode()) * 31 + this.c.hashCode()) * 31 + ((Object)this.d).hashCode();
    }

    public String toString() {
        Uri uri = this.a;
        e e3 = this.b;
        o o2 = this.c;
        List list = this.d;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("DataForImport(uri=");
        stringBuilder.append(uri);
        stringBuilder.append(", requisite=");
        stringBuilder.append(e3);
        stringBuilder.append(", themeSnapshot=");
        stringBuilder.append(o2);
        stringBuilder.append(", selectedCategories=");
        stringBuilder.append(list);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
