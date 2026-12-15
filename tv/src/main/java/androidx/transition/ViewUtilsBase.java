package androidx.transition;

import android.graphics.Matrix;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import androidx.transition.R.id;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class ViewUtilsBase {
    private static final String TAG = "ViewUtilsBase";
    private static final int VISIBILITY_MASK = 12;
    private static boolean sSetFrameFetched;
    private static Method sSetFrameMethod;
    private static Field sViewFlagsField;
    private static boolean sViewFlagsFieldFetched;
    private float[] mMatrixValues;

    public ViewUtilsBase() {
    }

    private void fetchSetFrame() {
        if (!sSetFrameFetched) {
            try {
                Class type = int.class;
                Method declaredMethod = View.class.getDeclaredMethod("setFrame", type, type, type, type);
                sSetFrameMethod = declaredMethod;
                declaredMethod.setAccessible(true);
            } catch (NoSuchMethodException noSuchMethodException) {
                Log.i("ViewUtilsBase", "Failed to retrieve setFrame method", noSuchMethodException);
            }

            sSetFrameFetched = true;
        }
    }

    public void clearNonTransitionAlpha(View view) {
        if (view.getVisibility() == 0) {
            view.setTag(id.save_non_transition_alpha, null);
        }
    }

    public float getTransitionAlpha(View view) {
        Float value = (Float)view.getTag(id.save_non_transition_alpha);
        return value != null ? view.getAlpha() / value : view.getAlpha();
    }

    public void saveNonTransitionAlpha(View view) {
        if (view.getTag(id.save_non_transition_alpha) == null) {
            view.setTag(id.save_non_transition_alpha, view.getAlpha());
        }
    }

    public void setAnimationMatrix(View view, Matrix matrix) {
        if (matrix != null && !matrix.isIdentity()) {
            float[] mMatrixValues = this.mMatrixValues;
            float[] values = mMatrixValues;
            if (mMatrixValues == null) {
                values = new float[9];
                this.mMatrixValues = values;
            }

            matrix.getValues(values);
            float amount = values[3];
            float amount2 = (float)Math.sqrt(1.0F - amount * amount);
            byte octet;
            if (values[0] < 0.0F) {
                octet = -1;
            } else {
                octet = 1;
            }

            float amount3 = amount2 * octet;
            amount2 = (float)Math.toDegrees(Math.atan2(amount, amount3));
            amount = values[0] / amount3;
            amount3 = values[4] / amount3;
            float amount4 = values[2];
            float amount5 = values[5];
            view.setPivotX(0.0F);
            view.setPivotY(0.0F);
            view.setTranslationX(amount4);
            view.setTranslationY(amount5);
            view.setRotation(amount2);
            view.setScaleX(amount);
            view.setScaleY(amount3);
        } else {
            view.setPivotX(view.getWidth() / 2);
            view.setPivotY(view.getHeight() / 2);
            view.setTranslationX(0.0F);
            view.setTranslationY(0.0F);
            view.setScaleX(1.0F);
            view.setScaleY(1.0F);
            view.setRotation(0.0F);
        }
    }

    public void setLeftTopRightBottom(View view, int number, int number2, int number3, int number4) {
        this.fetchSetFrame();
        Method sSetFrameMethod2 = sSetFrameMethod;
        if (sSetFrameMethod2 != null) {
            try {
                sSetFrameMethod2.invoke(view, number, number2, number3, number4);
            } catch (IllegalAccessException illegalAccessException) {
            } catch (InvocationTargetException invocationTargetException) {
                throw new RuntimeException(invocationTargetException.getCause());
            }
        }
    }

    public void setTransitionAlpha(View view, float amount) {
        Float value = (Float)view.getTag(id.save_non_transition_alpha);
        if (value != null) {
            view.setAlpha(value * amount);
        } else {
            view.setAlpha(amount);
        }
    }

    public void setTransitionVisibility(View view, int number) {
        if (!sViewFlagsFieldFetched) {
            try {
                Field declaredField = View.class.getDeclaredField("mViewFlags");
                sViewFlagsField = declaredField;
                declaredField.setAccessible(true);
            } catch (NoSuchFieldException noSuchFieldException) {
                Log.i("ViewUtilsBase", "fetchViewFlagsField: ");
            }

            sViewFlagsFieldFetched = true;
        }

        Field sViewFlagsField2 = sViewFlagsField;
        if (sViewFlagsField2 != null) {
            try {
                int number2 = sViewFlagsField2.getInt(view);
                sViewFlagsField.setInt(view, number | number2 & -13);
            } catch (IllegalAccessException illegalAccessException) {
            }
        }
    }

    public void transformMatrixToGlobal(View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View)parent;
            this.transformMatrixToGlobal(view2, matrix);
            matrix.preTranslate(-view2.getScrollX(), -view2.getScrollY());
        }

        matrix.preTranslate(view.getLeft(), view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (!matrix2.isIdentity()) {
            matrix.preConcat(matrix2);
        }
    }

    public void transformMatrixToLocal(View view, Matrix matrix) {
        ViewParent parent = view.getParent();
        if (parent instanceof View) {
            View view2 = (View)parent;
            this.transformMatrixToLocal(view2, matrix);
            matrix.postTranslate(view2.getScrollX(), view2.getScrollY());
        }

        matrix.postTranslate(-view.getLeft(), -view.getTop());
        Matrix matrix2 = view.getMatrix();
        if (!matrix2.isIdentity()) {
            Matrix matrix3 = new Matrix();
            if (matrix2.invert(matrix3)) {
                matrix.postConcat(matrix3);
            }
        }
    }
}
