package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class GhostViewPlatform implements GhostView {
    private static final String TAG = "GhostViewApi21";
    private static Method sAddGhostMethod;
    private static boolean sAddGhostMethodFetched;
    private static Class sGhostViewClass;
    private static boolean sGhostViewClassFetched;
    private static Method sRemoveGhostMethod;
    private static boolean sRemoveGhostMethodFetched;
    private final View mGhostView;

    private GhostViewPlatform(View mGhostView) {
        this.mGhostView = mGhostView;
    }

    public static GhostView addGhost(View view, ViewGroup viewGroup, Matrix matrix) {
        fetchAddGhostMethod();
        Method sAddGhostMethod2 = sAddGhostMethod;
        if (sAddGhostMethod2 != null) {
            try {
                return new GhostViewPlatform((View)sAddGhostMethod2.invoke(null, view, viewGroup, matrix));
            } catch (IllegalAccessException illegalAccessException) {
            } catch (InvocationTargetException invocationTargetException) {
                throw new RuntimeException(invocationTargetException.getCause());
            }
        }

        return null;
    }

    private static void fetchAddGhostMethod() {
        if (!sAddGhostMethodFetched) {
            try {
                fetchGhostViewClass();
                Method declaredMethod = sGhostViewClass.getDeclaredMethod("addGhost", View.class, ViewGroup.class, Matrix.class);
                sAddGhostMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException noSuchMethodException) {
                Log.i("GhostViewApi21", "Failed to retrieve addGhost method", noSuchMethodException);
            }

            sAddGhostMethodFetched = true;
        }
    }

    private static void fetchGhostViewClass() {
        if (!sGhostViewClassFetched) {
            try {
                sGhostViewClass = Class.forName("android.view.GhostView");
            } catch (ClassNotFoundException classNotFoundException) {
                Log.i("GhostViewApi21", "Failed to retrieve GhostView class", classNotFoundException);
            }

            sGhostViewClassFetched = true;
        }
    }

    private static void fetchRemoveGhostMethod() {
        if (!sRemoveGhostMethodFetched) {
            try {
                fetchGhostViewClass();
                Method declaredMethod = sGhostViewClass.getDeclaredMethod("removeGhost", View.class);
                sRemoveGhostMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException noSuchMethodException) {
                Log.i("GhostViewApi21", "Failed to retrieve removeGhost method", noSuchMethodException);
            }

            sRemoveGhostMethodFetched = true;
        }
    }

    public static void removeGhost(View view) {
        fetchRemoveGhostMethod();
        Method sRemoveGhostMethod2 = sRemoveGhostMethod;
        if (sRemoveGhostMethod2 != null) {
            try {
                sRemoveGhostMethod2.invoke(null, view);
            } catch (IllegalAccessException illegalAccessException) {
            } catch (InvocationTargetException invocationTargetException) {
                throw new RuntimeException(invocationTargetException.getCause());
            }
        }
    }

    public void reserveEndViewTransition(ViewGroup viewGroup, View view) {
    }

    public void setVisibility(int number) {
        this.mGhostView.setVisibility(number);
    }
}
