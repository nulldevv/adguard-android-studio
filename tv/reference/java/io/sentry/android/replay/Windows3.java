package io.sentry.android.replay;

import android.annotation.SuppressLint;
import android.util.Log;
import android.view.View;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.ArrayList;
import p016B6.InterfaceC0107a;
import p376m6.Lazy5;
import p376m6.Lazy7;
import p376m6.LazyJVM;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: io.sentry.android.replay.u, reason: use source file name */
/* JADX INFO: compiled from: Windows.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003JC\u0010\n\u001a\u00020\t22\u0010\b\u001a.\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u0007\u0012\u0014\u0012\u0012\u0012\u0004\u0012\u00020\u00060\u0005j\b\u0012\u0004\u0012\u00020\u0006`\u00070\u0004H\u0007¢\u0006\u0004\b\n\u0010\u000bR!\u0010\u0011\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\u000e\u001a\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0017\u001a\u0004\u0018\u00010\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\u000e\u001a\u0004\b\r\u0010\u0016¨\u0006\u0018"}, m19802d2 = {"Lio/sentry/android/replay/u;", "", "<init>", "()V", "Lkotlin/Function1;", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "swap", "Lm6/E;", "e", "(Lkotlin/jvm/functions/Function1;)V", "Ljava/lang/Class;", "b", "Lm6/g;", "c", "()Ljava/lang/Class;", "windowManagerClass", DateTokenConverter.CONVERTER_KEY, "()Ljava/lang/Object;", "windowManagerInstance", "Ljava/lang/reflect/Field;", "()Ljava/lang/reflect/Field;", "mViewsField", "sentry-android-replay_release"}, m19803k = 1, m19804mv = {1, 8, 0})
public final class Windows3 {

    /* JADX INFO: renamed from: a */
    public static final Windows3 f15170a = new Windows3();

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public static final Lazy5 windowManagerClass;

    /* JADX INFO: renamed from: c, reason: from kotlin metadata */
    public static final Lazy5 windowManagerInstance;

    /* JADX INFO: renamed from: d, reason: from kotlin metadata */
    public static final Lazy5 mViewsField;

    /* JADX INFO: renamed from: io.sentry.android.replay.u$a */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/lang/reflect/Field;", "a", "()Ljava/lang/reflect/Field;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class a extends Lambda implements InterfaceC0107a<Field> {

        /* JADX INFO: renamed from: e */
        public static final a f15174e = new a();

        public a() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Field invoke() throws NoSuchFieldException {
            Class clsM17223c = Windows3.f15170a.m17223c();
            if (clsM17223c == null) {
                return null;
            }
            Field declaredField = clsM17223c.getDeclaredField("mViews");
            declaredField.setAccessible(true);
            return declaredField;
        }
    }

    /* JADX INFO: renamed from: io.sentry.android.replay.u$b */
    /* JADX INFO: compiled from: Windows.kt */
    @Metadata(m19801d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m19802d2 = {"Ljava/lang/Class;", "a", "()Ljava/lang/Class;"}, m19803k = 3, m19804mv = {1, 8, 0})
    public static final class b extends Lambda implements InterfaceC0107a<Class<?>> {

        /* JADX INFO: renamed from: e */
        public static final b f15175e = new b();

        public b() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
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
    @Metadata(m19801d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0000\n\u0000\u0010\u0000\u001a\u0004\u0018\u00010\u0001H\n¢\u0006\u0002\b\u0002"}, m19802d2 = {"<anonymous>", "", "invoke"}, m19803k = 3, m19804mv = {1, 8, 0}, m19806xi = 48)
    public static final class c extends Lambda implements InterfaceC0107a<Object> {

        /* JADX INFO: renamed from: e */
        public static final c f15176e = new c();

        public c() {
            super(0);
        }

        @Override // p016B6.InterfaceC0107a
        public final Object invoke() {
            Method method;
            Class clsM17223c = Windows3.f15170a.m17223c();
            if (clsM17223c == null || (method = clsM17223c.getMethod("getInstance", null)) == null) {
                return null;
            }
            return method.invoke(null, null);
        }
    }

    static {
        Lazy7 lazy7 = Lazy7.NONE;
        windowManagerClass = LazyJVM.m21606b(lazy7, b.f15175e);
        windowManagerInstance = LazyJVM.m21606b(lazy7, c.f15176e);
        mViewsField = LazyJVM.m21606b(lazy7, a.f15174e);
    }

    /* JADX INFO: renamed from: b */
    public final Field m17222b() {
        return (Field) mViewsField.getValue();
    }

    /* JADX INFO: renamed from: c */
    public final Class<?> m17223c() {
        return (Class) windowManagerClass.getValue();
    }

    /* JADX INFO: renamed from: d */
    public final Object m17224d() {
        return windowManagerInstance.getValue();
    }

    @SuppressLint({"PrivateApi", "ObsoleteSdkInt", "DiscouragedPrivateApi"})
    /* JADX INFO: renamed from: e */
    public final void m17225e(Function1<? super ArrayList<View>, ? extends ArrayList<View>> swap) {
        Field fieldM17222b;
        Intrinsics.m19859f(swap, "swap");
        try {
            Object objM17224d = m17224d();
            if (objM17224d == null || (fieldM17222b = f15170a.m17222b()) == null) {
                return;
            }
            Object obj = fieldM17222b.get(objM17224d);
            Intrinsics.m19857d(obj, "null cannot be cast to non-null type java.util.ArrayList<android.view.View>{ kotlin.collections.TypeAliasesKt.ArrayList<android.view.View> }");
            fieldM17222b.set(objM17224d, swap.invoke((ArrayList) obj));
        } catch (Throwable th) {
            Log.w("WindowManagerSpy", th);
        }
    }
}
