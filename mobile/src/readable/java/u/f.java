package u;

import android.content.Context;
import io.sentry.C;
import io.sentry.V;
import io.sentry.a2;
import io.sentry.r1;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.android.core.t0;
import java.util.Map;
import java.util.Map.Entry;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import t3.e;
import t7.a;

/** SentryApiImpl.kt */
@kotlin.Metadata(
    d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u00a2\u0006\u0004\b\u0004\u0010\u0005J1\u0010\r\u001a\u00020\b2\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u0016\u00a2\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\bH\u0016\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0011H\u0016\u00a2\u0006\u0004\b\u0012\u0010\u0013J7\u0010\u0018\u001a\u00020\b2\u0012\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u00142\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014H\u0016\u00a2\u0006\u0004\b\u0018\u0010\u0019R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0018\u0010\u001a\u00a8\u0006\u001b"},
    d2 = {"Lu/f;", "Lt3/e;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Lkotlin/Function1;", "Lt3/f;", "Le7/E;", "configure", "Lkotlin/Function0;", "Lt3/a;", "beforeSendCallback", "b", "(Lkotlin/jvm/functions/Function1;Lt7/a;)V", "close", "()V", "", "isEnabled", "()Z", "", "", "tags", "extras", "a", "(Ljava/util/Map;Ljava/util/Map;)V", "Landroid/content/Context;", "base_mobileRelease"},
    k = 1,
    mv = {1, 9, 0}
)
public final class f implements e {
    public final Context a;

    public f(Context context) {
        p.g(context, "context");
        this.a = context;
    }

    public static void c(Map map, Map map2, V value) {
        f(map, map2, value);
    }

    public static a2 d(a value, a2 value2, C value3) {
        return h(value, value2, value3);
    }

    public static void e(Function1 action, a value, SentryAndroidOptions sentryAndroidOptions) {
        g(action, value, sentryAndroidOptions);
    }

    public static final void f(Map map, Map map2, V scope) {
        p.g(map, "$tags");
        p.g(map2, "$extras");
        p.g(scope, "scope");

        for (Object elementOfvar3 : map.entrySet()) {
            Entry entry = (Entry) elementOfvar3;
            scope.b((String)entry.getKey(), (String)entry.getValue());
        }

        for (Object elementOfvar6 : map2.entrySet()) {
            Entry entry2 = (Entry) elementOfvar6;
            scope.a((String)entry2.getKey(), (String)entry2.getValue());
        }
    }

    public static final void g(Function1 action, a value, SentryAndroidOptions options) {
        p.g(action, "$configure");
        p.g(value, "$beforeSendCallback");
        p.g(options, "options");
        action.invoke(new h(options));
        options.setBeforeSend(new u.e(value));
    }

    public static final a2 h(a value, a2 event, C value2) {
        p.g(value, "$beforeSendCallback");
        p.g(event, "event");
        p.g(value2, "<anonymous parameter 1>");
        t3.a value3 = (t3.a)value.invoke();

        for (Object elementOfvar4 : value3.b().entrySet()) {
            Entry entry = (Entry) elementOfvar4;
            event.d0((String)entry.getKey(), (String)entry.getValue());
        }

        for (Object elementOfvar5 : value3.a().entrySet()) {
            Entry entry2 = (Entry) elementOfvar5;
            event.W((String)entry2.getKey(), (String)entry2.getValue());
        }

        return event;
    }

    public void a(Map tags, Map extras) {
        p.g(tags, "tags");
        p.g(extras, "extras");
        r1.l(new c(tags, extras));
    }

    public void b(Function1 configure, a beforeSendCallback) {
        p.g(configure, "configure");
        p.g(beforeSendCallback, "beforeSendCallback");
        t0.g(this.a, new d(configure, beforeSendCallback));
    }

    public void close() {
        r1.k();
    }

    public boolean isEnabled() {
        return r1.v();
    }
}
