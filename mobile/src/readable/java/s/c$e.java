package s;

import S4.e;
import java.util.Set;
import kotlin.jvm.internal.p;

/** ConflictCaseManagerImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010#\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0082\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005H\u00d6\u0001\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bH\u00d6\u0001\u00a2\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006\u00a2\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006\u00a2\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017\u00a8\u0006\u0018"},
    d2 = {"Ls/c$e;", "", "LS4/e;", "notificationId", "", "", "packageNames", "<init>", "(LS4/e;Ljava/util/Set;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "a", "LS4/e;", "()LS4/e;", "b", "Ljava/util/Set;", "()Ljava/util/Set;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class c$e {
    public final e a;
    public final Set b;

    public c$e(e e2, Set set) {
        p.g(e2, "notificationId");
        p.g(set, "packageNames");
        this.a = e2;
        this.b = set;
    }

    public final e a() {
        return this.a;
    }

    public final Set b() {
        return this.b;
    }

    public boolean equals(Object object) {
        if (this == object) {
            return true;
        }
        if (!(object instanceof c$e)) {
            return false;
        }
        object = (c$e)object;
        if (!p.b(this.a, ((c$e)object).a)) {
            return false;
        }
        return p.b(this.b, ((c$e)object).b);
    }

    public int hashCode() {
        return this.a.hashCode() * 31 + ((Object)this.b).hashCode();
    }

    public String toString() {
        e e2 = this.a;
        Set set = this.b;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("NotificationInfo(notificationId=");
        stringBuilder.append(e2);
        stringBuilder.append(", packageNames=");
        stringBuilder.append(set);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
