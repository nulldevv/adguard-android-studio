package p246Y5;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PathMeasure;
import android.graphics.PointF;
import android.graphics.RectF;
import android.provider.Settings;
import androidx.annotation.Nullable;
import com.airbnb.lottie.L2;
import java.io.Closeable;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.SocketException;
import java.net.UnknownHostException;
import java.net.UnknownServiceException;
import java.nio.channels.ClosedChannelException;
import javax.net.ssl.SSLException;
import p146O5.TrimPathContent;
import p156P5.FloatKeyframeAnimation;

/* JADX INFO: renamed from: Y5.h, reason: use source file name */
/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Utils2 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<PathMeasure> f12403a = new a();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<Path> f12404b = new b();

    /* JADX INFO: renamed from: c */
    public static final ThreadLocal<Path> f12405c = new c();

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<float[]> f12406d = new d();

    /* JADX INFO: renamed from: e */
    public static final float f12407e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: Y5.h$a */
    /* JADX INFO: compiled from: Utils.java */
    public class a extends ThreadLocal<PathMeasure> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: renamed from: Y5.h$b */
    /* JADX INFO: compiled from: Utils.java */
    public class b extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: Y5.h$c */
    /* JADX INFO: compiled from: Utils.java */
    public class c extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: Y5.h$d */
    /* JADX INFO: compiled from: Utils.java */
    public class d extends ThreadLocal<float[]> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m13861a(Path path, float f10, float f11, float f12) {
        L2.m24614a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f12403a.get();
        Path path2 = f12404b.get();
        Path path3 = f12405c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f10 == 1.0f && f11 == 0.0f) {
            L2.m24615b("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f11 - f10) - 1.0f) < 0.01d) {
            L2.m24615b("applyTrimPathIfNeeded");
            return;
        }
        float f13 = f10 * length;
        float f14 = f11 * length;
        float f15 = f12 * length;
        float fMin = Math.min(f13, f14) + f15;
        float fMax = Math.max(f13, f14) + f15;
        if (fMin >= length && fMax >= length) {
            fMin = MiscUtils.m13855f(fMin, length);
            fMax = MiscUtils.m13855f(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = MiscUtils.m13855f(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = MiscUtils.m13855f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            L2.m24615b("applyTrimPathIfNeeded");
            return;
        }
        if (fMin >= fMax) {
            fMin -= length;
        }
        path2.reset();
        pathMeasure.getSegment(fMin, fMax, path2, true);
        if (fMax > length) {
            path3.reset();
            pathMeasure.getSegment(0.0f, fMax % length, path3, true);
            path2.addPath(path3);
        } else if (fMin < 0.0f) {
            path3.reset();
            pathMeasure.getSegment(fMin + length, length, path3, true);
            path2.addPath(path3);
        }
        path.set(path2);
        L2.m24615b("applyTrimPathIfNeeded");
    }

    /* JADX INFO: renamed from: b */
    public static void m13862b(Path path, @Nullable TrimPathContent trimPathContent) {
        if (trimPathContent == null || trimPathContent.m9281k()) {
            return;
        }
        m13861a(path, ((FloatKeyframeAnimation) trimPathContent.m9279i()).m9644p() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.m9277f()).m9644p() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.m9278g()).m9644p() / 360.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m13863c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e10) {
                throw e10;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Path m13864d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f10 = pointF3.x + pointF.x;
            float f11 = pointF.y + pointF3.y;
            float f12 = pointF2.x;
            float f13 = f12 + pointF4.x;
            float f14 = pointF2.y;
            path.cubicTo(f10, f11, f13, f14 + pointF4.y, f12, f14);
        }
        return path;
    }

    /* JADX INFO: renamed from: e */
    public static float m13865e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: f */
    public static float m13866f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: renamed from: g */
    public static float m13867g(Matrix matrix) {
        float[] fArr = f12406d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f10 = f12407e;
        fArr[2] = f10;
        fArr[3] = f10;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m13868h(Matrix matrix) {
        float[] fArr = f12406d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: i */
    public static int m13869i(float f10, float f11, float f12, float f13) {
        int i10 = f10 != 0.0f ? (int) (527 * f10) : 17;
        if (f11 != 0.0f) {
            i10 = (int) (i10 * 31 * f11);
        }
        if (f12 != 0.0f) {
            i10 = (int) (i10 * 31 * f12);
        }
        return f13 != 0.0f ? (int) (i10 * 31 * f13) : i10;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m13870j(int i10, int i11, int i12, int i13, int i14, int i15) {
        if (i10 < i13) {
            return false;
        }
        if (i10 > i13) {
            return true;
        }
        if (i11 < i14) {
            return false;
        }
        return i11 > i14 || i12 >= i15;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m13871k(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* JADX INFO: renamed from: l */
    public static Bitmap m13872l(Bitmap bitmap, int i10, int i11) {
        if (bitmap.getWidth() == i10 && bitmap.getHeight() == i11) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i10, i11, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: m */
    public static void m13873m(Canvas canvas, RectF rectF, Paint paint) {
        m13874n(canvas, rectF, paint, 31);
    }

    /* JADX INFO: renamed from: n */
    public static void m13874n(Canvas canvas, RectF rectF, Paint paint, int i10) {
        L2.m24614a("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        L2.m24615b("Utils#saveLayer");
    }
}
