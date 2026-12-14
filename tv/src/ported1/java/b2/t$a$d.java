package b2;
import i.c;
import b2.t$a;

/** TvDialogUpdatesViewModel.kt */
public final class t$a$d extends t$a {
    public final c a;

    public t$a$d(c applicationUpdateResponse) {
        super((kotlin.jvm.internal.h) null);
        kotlin.jvm.internal.p.f((Object) applicationUpdateResponse, "applicationUpdateResponse");
        this.a = applicationUpdateResponse;
    }

    public final c a() {
        return this.a;
    }

    public boolean equals(Object object) {
        if (this != object) {
            boolean flag = object instanceof b2.t$a$d;
            if (flag) {
                b2.t$a$d item = (b2.t$a$d) object;
                c item2 = this.a;
                c item3 = item.a;
                boolean flag2 = kotlin.jvm.internal.p.a((Object) item2, (Object) item3);
                if (flag2) {
                    return true;
                }
                return false;
            }
            return false;
        }
        return true;
    }

    public int hashCode() {
        c item = this.a;
        return item.hashCode();
    }

    public String toString() {
        c item = this.a;
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("Success(applicationUpdateResponse=");
        stringBuilder.append((Object) item);
        stringBuilder.append(")");
        return stringBuilder.toString();
    }
}
