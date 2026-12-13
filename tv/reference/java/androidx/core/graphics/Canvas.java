package androidx.core.graphics;

import android.graphics.Matrix;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import p376m6.Unit;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.InlineMarker;

/* JADX INFO: renamed from: androidx.core.graphics.CanvasKt, reason: use source file name */
/* JADX INFO: compiled from: Canvas.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a(\u0010\u0004\u001a\u00020\u0002*\u00020\u00002\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0004\u0010\u0005\u001a<\u0010\t\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\t\u0010\n\u001aF\u0010\u000e\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u000b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u000e\u0010\u000f\u001aP\u0010\u0010\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00062\b\b\u0002\u0010\r\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0010\u0010\u0011\u001a<\u0010\u0012\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0012\u0010\n\u001a2\u0010\u0015\u001a\u00020\u0002*\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00132\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0015\u0010\u0016\u001a0\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0019\u0010\u001a\u001a0\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u001b2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0019\u0010\u001c\u001aH\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001d2\u0006\u0010!\u001a\u00020\u001d2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0019\u0010\"\u001aH\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001f\u001a\u00020\u00062\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0019\u0010\u0011\u001a0\u0010\u0019\u001a\u00020\u0002*\u00020\u00002\u0006\u0010$\u001a\u00020#2\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0000\u0012\u0004\u0012\u00020\u00020\u0001H\u0086\b¢\u0006\u0004\b\u0019\u0010%¨\u0006&"}, m19802d2 = {"Landroid/graphics/Canvas;", "Lkotlin/Function1;", "Lm6/E;", "block", "withSave", "(Landroid/graphics/Canvas;Lkotlin/jvm/functions/Function1;)V", "", "x", "y", "withTranslation", "(Landroid/graphics/Canvas;FFLkotlin/jvm/functions/Function1;)V", "degrees", "pivotX", "pivotY", "withRotation", "(Landroid/graphics/Canvas;FFFLkotlin/jvm/functions/Function1;)V", "withScale", "(Landroid/graphics/Canvas;FFFFLkotlin/jvm/functions/Function1;)V", "withSkew", "Landroid/graphics/Matrix;", "matrix", "withMatrix", "(Landroid/graphics/Canvas;Landroid/graphics/Matrix;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Rect;", "clipRect", "withClip", "(Landroid/graphics/Canvas;Landroid/graphics/Rect;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/RectF;", "(Landroid/graphics/Canvas;Landroid/graphics/RectF;Lkotlin/jvm/functions/Function1;)V", "", "left", "top", "right", "bottom", "(Landroid/graphics/Canvas;IIIILkotlin/jvm/functions/Function1;)V", "Landroid/graphics/Path;", "clipPath", "(Landroid/graphics/Canvas;Landroid/graphics/Path;Lkotlin/jvm/functions/Function1;)V", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Canvas {
    public static final void withClip(android.graphics.Canvas canvas, Rect rect, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(rect);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withMatrix(android.graphics.Canvas canvas, Matrix matrix, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static /* synthetic */ void withMatrix$default(android.graphics.Canvas canvas, Matrix matrix, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            matrix = new Matrix();
        }
        int iSave = canvas.save();
        canvas.concat(matrix);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withRotation(android.graphics.Canvas canvas, float f9, float f10, float f11, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.rotate(f9, f10, f11);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static /* synthetic */ void withRotation$default(android.graphics.Canvas canvas, float f9, float f10, float f11, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            f9 = 0.0f;
        }
        if ((i9 & 2) != 0) {
            f10 = 0.0f;
        }
        if ((i9 & 4) != 0) {
            f11 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.rotate(f9, f10, f11);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withSave(android.graphics.Canvas canvas, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withScale(android.graphics.Canvas canvas, float f9, float f10, float f11, float f12, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.scale(f9, f10, f11, f12);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static /* synthetic */ void withScale$default(android.graphics.Canvas canvas, float f9, float f10, float f11, float f12, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            f9 = 1.0f;
        }
        if ((i9 & 2) != 0) {
            f10 = 1.0f;
        }
        if ((i9 & 4) != 0) {
            f11 = 0.0f;
        }
        if ((i9 & 8) != 0) {
            f12 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.scale(f9, f10, f11, f12);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withSkew(android.graphics.Canvas canvas, float f9, float f10, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.skew(f9, f10);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static /* synthetic */ void withSkew$default(android.graphics.Canvas canvas, float f9, float f10, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            f9 = 0.0f;
        }
        if ((i9 & 2) != 0) {
            f10 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.skew(f9, f10);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withTranslation(android.graphics.Canvas canvas, float f9, float f10, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.translate(f9, f10);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static /* synthetic */ void withTranslation$default(android.graphics.Canvas canvas, float f9, float f10, Function1 function1, int i9, Object obj) {
        if ((i9 & 1) != 0) {
            f9 = 0.0f;
        }
        if ((i9 & 2) != 0) {
            f10 = 0.0f;
        }
        int iSave = canvas.save();
        canvas.translate(f9, f10);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withClip(android.graphics.Canvas canvas, RectF rectF, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(rectF);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withClip(android.graphics.Canvas canvas, int i9, int i10, int i11, int i12, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(i9, i10, i11, i12);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withClip(android.graphics.Canvas canvas, float f9, float f10, float f11, float f12, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipRect(f9, f10, f11, f12);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }

    public static final void withClip(android.graphics.Canvas canvas, Path path, Function1<? super android.graphics.Canvas, Unit> function1) {
        int iSave = canvas.save();
        canvas.clipPath(path);
        try {
            function1.invoke(canvas);
        } finally {
            InlineMarker.m19852b(1);
            canvas.restoreToCount(iSave);
            InlineMarker.m19851a(1);
        }
    }
}
