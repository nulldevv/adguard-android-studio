package I2;

import C5.a;
import java.util.List;
import kotlin.jvm.internal.p;

/** RegionalListsViewModel.kt */
@kotlin.Metadata(
    d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002H\u00d6\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eH\u00d6\u0001\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0012\u001a\u00020\b2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006\u00a2\u0006\f\n\u0004\b\u0016\u0010\u001a\u001a\u0004\b\u0014\u0010\u001b\u00a8\u0006\u001c"},
    d2 = {"LI2/X$b;", "", "", "title", "", "Lp1/d;", "filters", "LC5/a;", "", "enabled", "<init>", "(Ljava/lang/String;Ljava/util/List;LC5/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "a", "Ljava/lang/String;", "c", "b", "Ljava/util/List;", "()Ljava/util/List;", "LC5/a;", "()LC5/a;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class X$b {
    public final String a;
    public final List b;
    public final a c;

    public X$b(String string2, List list, a a4) {
        p.g(string2, "title");
        p.g(list, "filters");
        p.g(a4, "enabled");
        this.a = string2;
        this.b = list;
        this.c = a4;
    }

    public final a a() {
        return this.c;
    }

    public final List b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof X$b)) {
            return false;
        }
        object = (X$b)object;
        if (!p.b(this.a, ((X$b)object).a)) {
            return false;
        }
        if (!p.b(this.b, ((X$b)object).b)) {
            return false;
        }
        return p.b(this.c, ((X$b)object).c);
    }

    public int hashCode() {
        return (this.a.hashCode() * 31 + ((Object)this.b).hashCode()) * 31 + this.c.hashCode();
    }

    public String toString() {
        String string2 = this.a;
        List list = this.b;
        a a4 = this.c;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("LanguageSpecificGroupsToShow(title=");
        stringBuilder.append(string2);
        stringBuilder.append(", filters=");
        stringBuilder.append(list);
        stringBuilder.append(", enabled=");
        stringBuilder.append(a4);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
