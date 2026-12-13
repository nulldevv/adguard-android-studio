package io.sentry.android.replay;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p323e7.Lazy5;
import p323e7.Lazy7;
import p323e7.LazyJVM;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.u, reason: use source file name */
/* JADX INFO: compiled from: Windows.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\n\u001a\u00020\t22\u0010\b\u001a.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR!\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\r\u0010\u0016¨\u0006\u0018"}, m34209d2 = {"Lio/sentry/android/replay/u;", "", "<init>", "()V", "Lkotlin/Function1;", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "swap", "Le7/E;", "e", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Class;", "b", "Le7/g;", "c", "()Ljava/lang/Class;", "windowManagerClass", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Object;", "windowManagerInstance", "Ljava/lang/reflect/Field;", "()Ljava/lang/reflect/Field;", "mViewsField", "sentry-android-replay_release"}, m34210k = 1, m34211mv = {1, 8, 0})
public final class Windows3 {

    /* JADX INFO: renamed from: a */
    public static final Windows3 f35022a = new Windows3();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 windowManagerClass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 windowManagerInstance;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Lazy5 mViewsField;

    /* JADX INFO: renamed from: io.sentry.android.replay.u$a */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/lang/reflect/Field;", "a", "()Ljava/lang/reflect/Field;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC10177a<Field> {

        /* JADX INFO: renamed from: e */
        public static final a f35026e = new a();

        public a() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Field invoke() throws NoSuchFieldException {
            Class clsM31403c = Windows3.f35022a.m31403c();
            if (clsM31403c == null) {
                return null;
            }
            Field declaredField = clsM31403c.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            return declaredField;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.u$b */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m34209d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, m34210k = 3, m34211mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC10177a<Class<?>> {

        /* JADX INFO: renamed from: e */
        public static final b f35027e = new b();

        public b() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Class<?> invoke() {
            try {
                return Class.forName("android.view.WindowManagerGlobal");
            } catch (Throwable th) {
                Log.w("WindowManagerSpy", th);
                return null;
            }
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.u$c */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m34208d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m34209d2 = {"<anonymous>", "", "invoke"}, m34210k = 3, m34211mv = {1, 8, 0}, m34213xi = 48)
    public static final class c extends Lambda implements InterfaceC10177a<Object> {

        /* JADX INFO: renamed from: e */
        public static final c f35028e = new c();

        public c() {
            super(0);
        }

        @Override // p488t7.InterfaceC10177a
        public final Object invoke() {
            Method method;
            Class clsM31403c = Windows3.f35022a.m31403c();
            if (clsM31403c == null || (method = clsM31403c.getMethod("getInstance", null)) == null) {
                return null;
            }
            return method.invoke(null, null);
        }
    }

    static {
        Lazy7 lazy7 = Lazy7.NONE;
        windowManagerClass = LazyJVM.m27661a(lazy7, b.f35027e);
        windowManagerInstance = LazyJVM.m27661a(lazy7, c.f35028e);
        mViewsField = LazyJVM.m27661a(lazy7, a.f35026e);
    }

    /* JADX INFO: renamed from: b */
    public final Field m31402b() {
        return (Field) mViewsField.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Class<?> m31403c() {
        return (Class) windowManagerClass.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final Object m31404d() {
        return windowManagerInstance.getValue();
    }

    @SuppressLint({"PrivateApi", "ObsoleteSdkInt", "DiscouragedPrivateApi"})
    /* JADX INFO: renamed from: e */
    public final void m31405e(Function1<? super ArrayList<View>, ? extends ArrayList<View>> swap) {
        Field fieldM31402b;
        Intrinsics3.m34267g(swap, "swap");
        try {
            Object objM31404d = m31404d();
            if (objM31404d == null || (fieldM31402b = f35022a.m31402b()) == null) {
                return;
            }
            Object obj = fieldM31402b.get(objM31404d);
            Intrinsics3.m34265e(obj, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>{ kotlin.collections.TypeAliasesKt.ArrayList<android.view.View> }");
            fieldM31402b.set(objM31404d, swap.invoke((ArrayList) obj));
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
        }
    }
}
