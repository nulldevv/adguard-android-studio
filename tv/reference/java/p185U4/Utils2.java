package p185U4;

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
import p095K4.TrimPathContent;
import p104L4.FloatKeyframeAnimation;

/* JADX INFO: renamed from: U4.h, reason: use source file name */
/* JADX INFO: compiled from: Utils.java */
/* JADX INFO: loaded from: classes2.dex */
public final class Utils2 {

    /* JADX INFO: renamed from: a */
    public static final ThreadLocal<PathMeasure> f5616a = new a();

    /* JADX INFO: renamed from: b */
    public static final ThreadLocal<Path> f5617b = new b();

    /* JADX INFO: renamed from: c */
    public static final ThreadLocal<Path> f5618c = new c();

    /* JADX INFO: renamed from: d */
    public static final ThreadLocal<float[]> f5619d = new d();

    /* JADX INFO: renamed from: e */
    public static final float f5620e = (float) (Math.sqrt(2.0d) / 2.0d);

    /* JADX INFO: renamed from: U4.h$a */
    /* JADX INFO: compiled from: Utils.java */
    public class a extends ThreadLocal<PathMeasure> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public PathMeasure initialValue() {
            return new PathMeasure();
        }
    }

    /* JADX INFO: renamed from: U4.h$b */
    /* JADX INFO: compiled from: Utils.java */
    public class b extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: U4.h$c */
    /* JADX INFO: compiled from: Utils.java */
    public class c extends ThreadLocal<Path> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Path initialValue() {
            return new Path();
        }
    }

    /* JADX INFO: renamed from: U4.h$d */
    /* JADX INFO: compiled from: Utils.java */
    public class d extends ThreadLocal<float[]> {
        @Override // java.lang.ThreadLocal
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public float[] initialValue() {
            return new float[4];
        }
    }

    /* JADX INFO: renamed from: a */
    public static void m6570a(Path path, float f9, float f10, float f11) {
        L2.m12636a("applyTrimPathIfNeeded");
        PathMeasure pathMeasure = f5616a.get();
        Path path2 = f5617b.get();
        Path path3 = f5618c.get();
        pathMeasure.setPath(path, false);
        float length = pathMeasure.getLength();
        if (f9 == 1.0f && f10 == 0.0f) {
            L2.m12637b("applyTrimPathIfNeeded");
            return;
        }
        if (length < 1.0f || Math.abs((f10 - f9) - 1.0f) < 0.01d) {
            L2.m12637b("applyTrimPathIfNeeded");
            return;
        }
        float f12 = f9 * length;
        float f13 = f10 * length;
        float f14 = f11 * length;
        float fMin = Math.min(f12, f13) + f14;
        float fMax = Math.max(f12, f13) + f14;
        if (fMin >= length && fMax >= length) {
            fMin = MiscUtils.m6564f(fMin, length);
            fMax = MiscUtils.m6564f(fMax, length);
        }
        if (fMin < 0.0f) {
            fMin = MiscUtils.m6564f(fMin, length);
        }
        if (fMax < 0.0f) {
            fMax = MiscUtils.m6564f(fMax, length);
        }
        if (fMin == fMax) {
            path.reset();
            L2.m12637b("applyTrimPathIfNeeded");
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
        L2.m12637b("applyTrimPathIfNeeded");
    }

    /* JADX INFO: renamed from: b */
    public static void m6571b(Path path, @Nullable TrimPathContent trimPathContent) {
        if (trimPathContent == null || trimPathContent.m3368k()) {
            return;
        }
        m6570a(path, ((FloatKeyframeAnimation) trimPathContent.m3366i()).m3631p() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.m3364f()).m3631p() / 100.0f, ((FloatKeyframeAnimation) trimPathContent.m3365g()).m3631p() / 360.0f);
    }

    /* JADX INFO: renamed from: c */
    public static void m6572c(Closeable closeable) {
        if (closeable != null) {
            try {
                closeable.close();
            } catch (RuntimeException e9) {
                throw e9;
            } catch (Exception unused) {
            }
        }
    }

    /* JADX INFO: renamed from: d */
    public static Path m6573d(PointF pointF, PointF pointF2, PointF pointF3, PointF pointF4) {
        Path path = new Path();
        path.moveTo(pointF.x, pointF.y);
        if (pointF3 == null || pointF4 == null || (pointF3.length() == 0.0f && pointF4.length() == 0.0f)) {
            path.lineTo(pointF2.x, pointF2.y);
        } else {
            float f9 = pointF3.x + pointF.x;
            float f10 = pointF.y + pointF3.y;
            float f11 = pointF2.x;
            float f12 = f11 + pointF4.x;
            float f13 = pointF2.y;
            path.cubicTo(f9, f10, f12, f13 + pointF4.y, f11, f13);
        }
        return path;
    }

    /* JADX INFO: renamed from: e */
    public static float m6574e() {
        return Resources.getSystem().getDisplayMetrics().density;
    }

    /* JADX INFO: renamed from: f */
    public static float m6575f(Context context) {
        return Settings.Global.getFloat(context.getContentResolver(), "animator_duration_scale", 1.0f);
    }

    /* JADX INFO: renamed from: g */
    public static float m6576g(Matrix matrix) {
        float[] fArr = f5619d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        float f9 = f5620e;
        fArr[2] = f9;
        fArr[3] = f9;
        matrix.mapPoints(fArr);
        return (float) Math.hypot(fArr[2] - fArr[0], fArr[3] - fArr[1]);
    }

    /* JADX INFO: renamed from: h */
    public static boolean m6577h(Matrix matrix) {
        float[] fArr = f5619d.get();
        fArr[0] = 0.0f;
        fArr[1] = 0.0f;
        fArr[2] = 37394.73f;
        fArr[3] = 39575.234f;
        matrix.mapPoints(fArr);
        return fArr[0] == fArr[2] || fArr[1] == fArr[3];
    }

    /* JADX INFO: renamed from: i */
    public static int m6578i(float f9, float f10, float f11, float f12) {
        int i9 = f9 != 0.0f ? (int) (527 * f9) : 17;
        if (f10 != 0.0f) {
            i9 = (int) (i9 * 31 * f10);
        }
        if (f11 != 0.0f) {
            i9 = (int) (i9 * 31 * f11);
        }
        return f12 != 0.0f ? (int) (i9 * 31 * f12) : i9;
    }

    /* JADX INFO: renamed from: j */
    public static boolean m6579j(int i9, int i10, int i11, int i12, int i13, int i14) {
        if (i9 < i12) {
            return false;
        }
        if (i9 > i12) {
            return true;
        }
        if (i10 < i13) {
            return false;
        }
        return i10 > i13 || i11 >= i14;
    }

    /* JADX INFO: renamed from: k */
    public static boolean m6580k(Throwable th) {
        return (th instanceof SocketException) || (th instanceof ClosedChannelException) || (th instanceof InterruptedIOException) || (th instanceof ProtocolException) || (th instanceof SSLException) || (th instanceof UnknownHostException) || (th instanceof UnknownServiceException);
    }

    /* JADX INFO: renamed from: l */
    public static Bitmap m6581l(Bitmap bitmap, int i9, int i10) {
        if (bitmap.getWidth() == i9 && bitmap.getHeight() == i10) {
            return bitmap;
        }
        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmap, i9, i10, true);
        bitmap.recycle();
        return bitmapCreateScaledBitmap;
    }

    /* JADX INFO: renamed from: m */
    public static void m6582m(Canvas canvas, RectF rectF, Paint paint) {
        m6583n(canvas, rectF, paint, 31);
    }

    /* JADX INFO: renamed from: n */
    public static void m6583n(Canvas canvas, RectF rectF, Paint paint, int i9) {
        L2.m12636a("Utils#saveLayer");
        canvas.saveLayer(rectF, paint);
        L2.m12637b("Utils#saveLayer");
    }
}
