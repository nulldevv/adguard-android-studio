package androidx.core.graphics;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.o;

/** Canvas.kt */
@kotlin.Metadata(
    d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0004\u0010\u0005\u001a<\u0010\t\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\t\u0010\n\u001aF\u0010\u000e\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u000e\u0010\u000f\u001aP\u0010\u0010\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0010\u0010\u0011\u001a<\u0010\u0012\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0012\u0010\n\u001a2\u0010\u0015\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0015\u0010\u0016\u001a0\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0019\u0010\u001a\u001a0\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u001b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0019\u0010\u001c\u001aH\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0019\u0010\"\u001aH\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0019\u0010\u0011\u001a0\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b\u00a2\u0006\u0004\b\u0019\u0010%\u00a8\u0006&"},
    d2 = {"Landroid/graphics/Canvas;", "Lkotlin/Function1;", "Le7/E;", "block", "withSave", "(Landroid/graphics/Canvas;Lkotlin/jvm/functions/Function1;)V", "", "x", "y", "withTranslation", "(Landroid/graphics/Canvas;FFLkotlin/jvm/functions/Function1;)V", "degrees", "pivotX", "pivotY", "withRotation", "(Landroid/graphics/Canvas;FFFLkotlin/jvm/functions/Function1;)V", "withScale", "(Landroid/graphics/Canvas;FFFFLkotlin/jvm/functions/Function1;)V", "withSkew", "Landroid/graphics/Matrix;", "matrix", "withMatrix", "(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Rect;", "clipRect", "withClip", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/RectF;", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Lkotlin/jvm/functions/Function1;)V", "", "left", "top", "right", "bottom", "(Landroid/graphics/Canvas;IIIILkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Path;", "clipPath", "(Landroid/graphics/Canvas;Landroid/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class CanvasKt {
    private CanvasKt() {}

    public static final void withClip(Canvas canvas, float amount, float amount2, float amount3, float amount4, Function1 action) {
        int number = canvas.save();
        canvas.clipRect(amount, amount2, amount3, amount4);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withClip(Canvas canvas, int number, int number2, int number3, int number4, Function1 action) {
        int number5 = canvas.save();
        canvas.clipRect(number, number2, number3, number4);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number5);
            o.a(1);
        }
    }

    public static final void withClip(Canvas canvas, Path path, Function1 action) {
        int number = canvas.save();
        canvas.clipPath(path);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withClip(Canvas canvas, Rect rect, Function1 action) {
        int number = canvas.save();
        canvas.clipRect(rect);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withClip(Canvas canvas, RectF rectF, Function1 action) {
        int number = canvas.save();
        canvas.clipRect(rectF);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withMatrix(Canvas canvas, Matrix matrix, Function1 action) {
        int number = canvas.save();
        canvas.concat(matrix);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static void withMatrix$default(Canvas canvas, Matrix matrix, Function1 action, int number, Object value) {
        if ((number & 1) != 0) {
            matrix = new Matrix();
        }

        number = canvas.save();
        canvas.concat(matrix);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withRotation(Canvas canvas, float amount, float amount2, float amount3, Function1 action) {
        int number = canvas.save();
        canvas.rotate(amount, amount2, amount3);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static void withRotation$default(Canvas canvas, float amount, float amount2, float amount3, Function1 action, int number, Object value) {
        if ((number & 1) != 0) {
            amount = 0.0F;
        }

        if ((number & 2) != 0) {
            amount2 = 0.0F;
        }

        if ((number & 4) != 0) {
            amount3 = 0.0F;
        }

        number = canvas.save();
        canvas.rotate(amount, amount2, amount3);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withSave(Canvas canvas, Function1 action) {
        int number = canvas.save();

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withScale(Canvas canvas, float amount, float amount2, float amount3, float amount4, Function1 action) {
        int number = canvas.save();
        canvas.scale(amount, amount2, amount3, amount4);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static void withScale$default(Canvas canvas, float amount, float amount2, float amount3, float amount4, Function1 action, int number, Object value) {
        if ((number & 1) != 0) {
            amount = 1.0F;
        }

        if ((number & 2) != 0) {
            amount2 = 1.0F;
        }

        if ((number & 4) != 0) {
            amount3 = 0.0F;
        }

        if ((number & 8) != 0) {
            amount4 = 0.0F;
        }

        number = canvas.save();
        canvas.scale(amount, amount2, amount3, amount4);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withSkew(Canvas canvas, float amount, float amount2, Function1 action) {
        int number = canvas.save();
        canvas.skew(amount, amount2);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static void withSkew$default(Canvas canvas, float amount, float amount2, Function1 action, int number, Object value) {
        if ((number & 1) != 0) {
            amount = 0.0F;
        }

        if ((number & 2) != 0) {
            amount2 = 0.0F;
        }

        number = canvas.save();
        canvas.skew(amount, amount2);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static final void withTranslation(Canvas canvas, float amount, float amount2, Function1 action) {
        int number = canvas.save();
        canvas.translate(amount, amount2);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }

    public static void withTranslation$default(Canvas canvas, float amount, float amount2, Function1 action, int number, Object value) {
        if ((number & 1) != 0) {
            amount = 0.0F;
        }

        if ((number & 2) != 0) {
            amount2 = 0.0F;
        }

        number = canvas.save();
        canvas.translate(amount, amount2);

        try {
            action.invoke(canvas);
        } finally {
            o.b(1);
            canvas.restoreToCount(number);
            o.a(1);
        }
    }
}
