package androidx.lifecycle;

import android.app.Application;
import f7.i;
import f7.q;
import java.lang.reflect.Constructor;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.List;
import kotlin.jvm.internal.p;

/** SavedStateViewModelFactory.kt */
@kotlin.Metadata(
    d1 = {"\u0000*\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a6\u0010\u0004\u001a\n\u0012\u0004\u0012\u0002H\u0006\u0018\u00010\u0005\"\u0004\b\u0000\u0010\u00062\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00022\u0010\u0010\b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001H\u0000\u001aI\u0010\t\u001a\u0002H\u0006\"\n\b\u0000\u0010\u0006*\u0004\u0018\u00010\n2\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00022\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00060\u00052\u0012\u0010\f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u000e0\r\"\u00020\u000eH\u0000\u00a2\u0006\u0002\u0010\u000f\"\u0018\u0010\u0000\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\"\u0018\u0010\u0003\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"},
    d2 = {"ANDROID_VIEWMODEL_SIGNATURE", "", "Ljava/lang/Class;", "VIEWMODEL_SIGNATURE", "findMatchingConstructor", "Ljava/lang/reflect/Constructor;", "T", "modelClass", "signature", "newInstance", "Landroidx/lifecycle/ViewModel;", "constructor", "params", "", "", "(Ljava/lang/Class;Ljava/lang/reflect/Constructor;[Ljava/lang/Object;)Landroidx/lifecycle/ViewModel;", "lifecycle-viewmodel-savedstate_release"},
    k = 2,
    mv = {1, 8, 0},
    xi = 48
)
public final class SavedStateViewModelFactoryKt {
    private SavedStateViewModelFactoryKt() {}

    private static final List ANDROID_VIEWMODEL_SIGNATURE = q.p(new Class[]{Application.class, SavedStateHandle.class});
    private static final List VIEWMODEL_SIGNATURE = q.e(SavedStateHandle.class);

    public static final List access$getANDROID_VIEWMODEL_SIGNATURE$p() {
        return ANDROID_VIEWMODEL_SIGNATURE;
    }

    public static final List access$getVIEWMODEL_SIGNATURE$p() {
        return VIEWMODEL_SIGNATURE;
    }

    public static final Constructor findMatchingConstructor(Class modelClass, List signature) {
        p.g(modelClass, "modelClass");
        p.g(signature, "signature");
        Constructor[] constructors = modelClass.getConstructors();
        p.f(constructors, "modelClass.constructors");

        for (Object elementOfvar5 : constructors) {
            Constructor constructor = (Constructor) elementOfvar5;
            Class[] parameterTypes = constructor.getParameterTypes();
            p.f(parameterTypes, "constructor.parameterTypes");
            List list = i.y0(parameterTypes);
            if (p.b(signature, list)) {
                p.e(
                    constructor,
                    "null cannot be cast to non-null type java.lang.reflect.Constructor<T of androidx.lifecycle.SavedStateViewModelFactoryKt.findMatchingConstructor>"
                );
                return constructor;
            }

            if (signature.size() == list.size() && list.containsAll(signature)) {
                StringBuilder builder = new StringBuilder();
                builder.append("Class ");
                builder.append(modelClass.getSimpleName());
                builder.append(" must have parameters in the proper order: ");
                builder.append(signature);
                throw new UnsupportedOperationException(builder.toString());
            }
        }

        return null;
    }

    public static final ViewModel newInstance(Class modelClass, Constructor constructor, Object... params) {
        p.g(modelClass, "modelClass");
        p.g(constructor, "constructor");
        p.g(params, "params");

        try {
            return (ViewModel)constructor.newInstance(Arrays.copyOf(params, params.length));
        } catch (IllegalAccessException illegalAccessException) {
            StringBuilder builder = new StringBuilder();
            builder.append("Failed to access ");
            builder.append(modelClass);
            throw new RuntimeException(builder.toString(), illegalAccessException);
        } catch (InstantiationException instantiationException) {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("A ");
            builder2.append(modelClass);
            builder2.append(" cannot be instantiated.");
            throw new RuntimeException(builder2.toString(), instantiationException);
        } catch (InvocationTargetException invocationTargetException) {
            StringBuilder builder3 = new StringBuilder();
            builder3.append("An exception happened in constructor of ");
            builder3.append(modelClass);
            throw new RuntimeException(builder3.toString(), invocationTargetException.getCause());
        }
    }
}
