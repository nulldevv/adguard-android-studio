package Q1;

import F1.a;
import Q1.c$i;
import Q1.c$k;
import Q1.c$l;
import android.content.Context;
import android.net.Uri;
import com.adguard.android.ui.activity.tv.TvMainActivity;
import kotlin.jvm.internal.G;
import kotlin.jvm.internal.h;
import kotlin.jvm.internal.p;
import p2.e;

/** TvDeepLinkHandler.kt */
@kotlin.Metadata(
    d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0006\u0010\u0007J1\u0010\u0011\u001a\u00020\u00102\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016\u00a2\u0006\u0004\b\u0011\u0010\u0012R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0011\u0010\u0013R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u00a8\u0006\u0016"},
    d2 = {"LQ1/j;", "LQ1/f;", "Lp2/e;", "bus", "LQ1/d;", "launcher", "<init>", "(Lp2/e;LQ1/d;)V", "Landroid/content/Context;", "context", "LQ1/c;", "action", "Landroid/net/Uri;", "sourceUri", "", "flags", "LQ1/g;", "a", "(Landroid/content/Context;LQ1/c;Landroid/net/Uri;I)LQ1/g;", "Lp2/e;", "b", "LQ1/d;", "base_tvRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class j implements f {
    public final e a;
    public final d b;

    public j(e bus, d launcher) {
        p.f(bus, "bus");
        p.f(launcher, "launcher");
        this.a = bus;
        this.b = launcher;
    }

    public j(e value, d value2, int number, h value3) {
        this(value, (d)((number & 2) != 0 ? Q1.b.a : value2));
    }

    public static final d b(j value) {
        return value.b;
    }

    public g a(Context context, c action, Uri sourceUri, int flags) {
        p.f(context, "context");
        p.f(action, "action");
        Object value;
        if (action instanceof Q1.c$c) {
            e value2 = this.a;
            Q1.c$c value3 = (Q1.c$c)action;
            a value4 = new a(value3.a(), value3.b());
            value2.b(G.b(a.class), value4);
            b(this).a(context, TvMainActivity.class, "navigate to tv dns servers", sourceUri, flags);
            value = Q1.g$a.a;
        } else if (action instanceof Q1.c$d) {
            e value5 = this.a;
            F1.b value6 = new F1.b(((Q1.c$d)action).a());
            value5.b(G.b(F1.b.class), value6);
            b(this).a(context, TvMainActivity.class, "navigate to tv dns servers", sourceUri, flags);
            value = Q1.g$a.a;
        } else if (p.a(action, c$l.a)) {
            b(this).a(context, TvMainActivity.class, "navigate to tv about license", sourceUri, flags);
            value = Q1.g$a.a;
        } else {
            if (!p.a(action, c$i.a)
                && !p.a(action, Q1.c$j.a)
                && !(action instanceof Q1.c$b)
                && !(action instanceof Q1.c$f)
                && !(action instanceof Q1.c$a)
                && !(action instanceof Q1.c$g)
                && !p.a(action, c$k.a)
                && !(action instanceof Q1.c$e)
                && !(action instanceof Q1.c$h)) {
                throw new m6.l();
            }

            value = Q1.g$b.a;
        }

        return (g)value;
    }
}
