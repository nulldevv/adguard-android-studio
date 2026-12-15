package I5;

import I5.d$c;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.p;

/** ShellResult.kt */
@kotlin.Metadata(
    d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0001B\u0011\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u0003H\u0016\u00a2\u0006\u0004\b\n\u0010\u000b\u00a8\u0006\f"},
    d2 = {"LI5/d$b;", "LI5/d;", "", "", "LI5/d$c;", "listener", "<init>", "(LI5/d$c;)V", "result", "Le7/E;", "a", "(Ljava/lang/String;)V", "common_release"},
    k = 1,
    mv = {1, 9, 0}
)
public final class d$b extends d {
    public d$b(d$c listener) {
        super(new ArrayList(), listener);
    }

    public void a(String result) {
        p.g(result, "result");
        ((List)this.b()).add(result);
        super.a(result);
    }
}
