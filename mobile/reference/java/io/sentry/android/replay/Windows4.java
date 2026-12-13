package io.sentry.android.replay;

import android.os.Build;
import android.util.Log;
import android.view.View;
import android.view.Window;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Field;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.x, reason: use source file name */
/* JADX INFO: compiled from: Windows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR!\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\n\u0010\fR\u001d\u0010\u0011\u001a\u0004\u0018\u00010\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000b\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0012"}, m34209d2 = {"Lio/sentry/android/replay/x;", "", "<init>", "()V", "Landroid/view/View;", "maybeDecorView", "Landroid/view/Window;", DateTokenConverter.CONVERTER_KEY, "(Landroid/view/View;)Landroid/view/Window;", "Ljava/lang/Class;", "b", "Le7/g;", "()Ljava/lang/Class;", "decorViewClass", "Ljava/lang/reflect/Field;", "c", "()Ljava/lang/reflect/Field;", "windowField", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Windows4 {

    /* JADX INFO: renamed from: a */
    public static final Windows4 f35108a = new Windows4();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 decorViewClass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 windowField;

    /* JADX INFO: renamed from: io.sentry.android.replay.x$a */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Class<?>> {

        /* JADX INFO: renamed from: e */
        public static final a f35111e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke() {
            int i10 = Build.VERSION.SDK_INT;
            try {
                return Class.forName("com.android.internal.policy.DecorView");
            } catch (Throwable th) {
                Log.d("WindowSpy", "Unexpected exception loading com.android.internal.policy.DecorView on API " + i10, th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.x$b */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/lang/reflect/Field;", "a", "()Ljava/lang/reflect/Field;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Field> {

        /* JADX INFO: renamed from: e */
        public static final b f35112e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Field invoke() {
            Class clsM31502b = Windows4.f35108a.m31502b();
            if (clsM31502b == null) {
                return null;
            }
            int i10 = Build.VERSION.SDK_INT;
            try {
                Field declaredField = clsM31502b.getDeclaredField("mWindow");
                declaredField.setAccessible(true);
                return declaredField;
            } catch (NoSuchFieldException e10) {
                Log.d("WindowSpy", "Unexpected exception retrieving " + clsM31502b + "#mWindow on API " + i10, e10);
                return null;
            }
        }
    }

    static {
        Lazy7 lazy7 = Lazy7.NONE;
        decorViewClass = LazyJVM.m27661a(lazy7, a.f35111e);
        windowField = LazyJVM.m27661a(lazy7, b.f35112e);
    }

    /* JADX INFO: renamed from: b */
    public final Class<?> m31502b() {
        return (Class) decorViewClass.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Field m31503c() {
        return (Field) windowField.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final Window m31504d(View maybeDecorView) throws IllegalAccessException {
        Field fieldM31503c;
        Intrinsics3.m34267g(maybeDecorView, "maybeDecorView");
        Class<?> clsM31502b = m31502b();
        if (clsM31502b == null || !clsM31502b.isInstance(maybeDecorView) || (fieldM31503c = f35108a.m31503c()) == null) {
            return null;
        }
        Object obj = fieldM31503c.get(maybeDecorView);
        Intrinsics3.m34265e(obj, "null cannot be cast to non-null type android.view.Window");
        return (Window) obj;
    }
}
