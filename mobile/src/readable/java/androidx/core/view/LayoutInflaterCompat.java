package androidx.core.view;

import android.view.LayoutInflater;
import android.view.LayoutInflater.Factory;
import android.view.LayoutInflater.Factory2;
import androidx.core.view.LayoutInflaterCompat$Factory2Wrapper;
import io.sentry.android.core.w0;
import java.lang.reflect.Field;

public final class LayoutInflaterCompat {
    private static final String TAG = "LayoutInflaterCompatHC";
    private static boolean sCheckedField;
    private static Field sLayoutInflaterFactory2Field;

    private LayoutInflaterCompat() {
    }

    private static void forceSetFactory2(LayoutInflater layoutInflater, Factory2 factory2) {
        if (!sCheckedField) {
            try {
                Field declaredField = LayoutInflater.class.getDeclaredField("mFactory2");
                sLayoutInflaterFactory2Field = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException noSuchFieldException) {
                StringBuilder builder = new StringBuilder();
                builder.append("forceSetFactory2 Could not find field 'mFactory2' on class ");
                builder.append(LayoutInflater.class.getName());
                builder.append("; inflation may have unexpected results.");
                w0.e("LayoutInflaterCompatHC", builder.toString(), noSuchFieldException);
            }

            sCheckedField = true;
        }

        Field sLayoutInflaterFactory2Field2 = sLayoutInflaterFactory2Field;
        if (sLayoutInflaterFactory2Field2 != null) {
            try {
                sLayoutInflaterFactory2Field2.set(layoutInflater, factory2);
            } catch (IllegalAccessException illegalAccessException) {
                StringBuilder builder2 = new StringBuilder();
                builder2.append("forceSetFactory2 could not set the Factory2 on LayoutInflater ");
                builder2.append(layoutInflater);
                builder2.append("; inflation may have unexpected results.");
                w0.e("LayoutInflaterCompatHC", builder2.toString(), illegalAccessException);
            }
        }
    }

    public static LayoutInflaterFactory getFactory(LayoutInflater layoutInflater) {
        Factory factory = layoutInflater.getFactory();
        return factory instanceof LayoutInflaterCompat$Factory2Wrapper ? ((LayoutInflaterCompat$Factory2Wrapper)factory).mDelegateFactory : null;
    }

    public static void setFactory(LayoutInflater layoutInflater, LayoutInflaterFactory layoutInflaterFactory) {
        layoutInflater.setFactory2(new LayoutInflaterCompat$Factory2Wrapper(layoutInflaterFactory));
    }

    public static void setFactory2(LayoutInflater layoutInflater, Factory2 factory2) {
        layoutInflater.setFactory2(factory2);
    }
}
