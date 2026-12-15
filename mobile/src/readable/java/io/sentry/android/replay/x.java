package io.sentry.android.replay;

import android.view.View;
import android.view.Window;
import e7.g;
import e7.h;
import e7.k;
import java.lang.reflect.Field;
import kotlin.jvm.internal.p;

/** Windows.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u00c0\u0002\u0018\u00002\u00020\u0001B\t\b\u0002\u00a2\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004\u00a2\u0006\u0004\b\u0007\u0010\bR!\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u0012"},
    d2 = {"Lio/sentry/android/replay/x;", "", "<init>", "()V", "Landroid/view/View;", "maybeDecorView", "Landroid/view/Window;", "d", "(Landroid/view/View;)Landroid/view/Window;", "Ljava/lang/Class;", "b", "Le7/g;", "()Ljava/lang/Class;", "decorViewClass", "Ljava/lang/reflect/Field;", "c", "()Ljava/lang/reflect/Field;", "windowField", "sentry-android-replay_release"},
    k = 1,
    mv = {1, 8, 0}
)
public final class x {
    public static final x a = new x();
    public static final g b;
    public static final g c;

    static {
        k value = k.NONE;
        b = h.a(value, x$a.e);
        c = h.a(value, x$b.e);
    }

    public static final Class a(x value) {
        return value.b();
    }

    public final Class b() {
        return (Class)b.getValue();
    }

    public final Field c() {
        return (Field)c.getValue();
    }

    public final Window d(View maybeDecorView) {
        try {
            p.g(maybeDecorView, "maybeDecorView");
            Class type = this.b();
            Object value = null;
            Window window = (Window)value;
            if (type != null) {
                window = (Window)value;
                if (type.isInstance(maybeDecorView)) {
                    Field field = a.c();
                    window = (Window)value;
                    if (field != null) {
                        Object value2 = field.get(maybeDecorView);
                        p.e(value2, "null cannot be cast to non-null type android.view.Window");
                        window = (Window)value2;
                    }
                }
            }

            return window;
        } catch (java.lang.IllegalAccessException failure) {
            throw propagate(failure);
        }
    }

    // Match the Android signature while preserving the original exception object.
    @SuppressWarnings("unchecked")
    private static <T extends Throwable> RuntimeException propagate(Throwable failure) throws T {
        throw (T) failure;
    }
}
