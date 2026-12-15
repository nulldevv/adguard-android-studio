package io.sentry.android.replay;

import android.util.Log;
import e7.g;
import e7.h;
import e7.k;
import io.sentry.android.replay.u$a;
import io.sentry.android.replay.u$b;
import io.sentry.android.replay.u$c;
import java.lang.reflect.Field;
import java.util.ArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.p;
import t7.a;

/** Windows.kt */
@kotlin.Metadata(
    d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003JC\u0010\n\u001a\u00020\t22\u0010\b\u001a.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004H\u0007\u00a2\u0006\u0004\b\n\u0010\u000bR!\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\r\u0010\u0016\u00a8\u0006\u0018"},
    d2 = {"Lio/sentry/android/replay/u;", "", "<init>", "()V", "Lkotlin/Function1;", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "swap", "Le7/E;", "e", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Class;", "b", "Le7/g;", "c", "()Ljava/lang/Class;", "windowManagerClass", "d", "()Ljava/lang/Object;", "windowManagerInstance", "Ljava/lang/reflect/Field;", "()Ljava/lang/reflect/Field;", "mViewsField", "sentry-android-replay_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class u {
    public static final u a = new u();
    public static final g b;
    public static final g c;
    public static final g d;

    static {
        k k3 = k.NONE;
        b = h.a((k)k3, (a)u$b.e);
        c = h.a((k)k3, (a)u$c.e);
        d = h.a((k)k3, (a)u$a.e);
    }

    public static final Class a(u u2) {
        return u2.c();
    }

    public final Field b() {
        return (Field)d.getValue();
    }

    public final Class c() {
        return (Class)b.getValue();
    }

    public final Object d() {
        return c.getValue();
    }

    public final void e(Function1 function1) {
        block4: {
            p.g(function1, "swap");
            Object object = this.d();
            if (object == null) break block4;
            Field field = a.b();
            if (field == null) break block4;
            try {
                Object object2 = field.get(object);
                p.e(object2, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>{ kotlin.collections.TypeAliasesKt.ArrayList<android.view.View> }");
                field.set(object, function1.invoke((ArrayList)object2));
            }
            catch (Throwable throwable) {
                Log.w((String)"WindowManagerSpy", (Throwable)throwable);
            }
        }
    }
}
