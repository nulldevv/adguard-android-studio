package p409m5;

import android.graphics.Paint;
import android.graphics.Rect;
import androidx.annotation.FloatRange;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import p334f7.Iterables2;
import p334f7._Collections;
import p367i7.Comparisons;
import p528x3.CharSequenceExtensions3;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: m5.l, reason: use source file name */
/* JADX INFO: compiled from: StringExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u001b\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001H\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a#\u0010\b\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0007\u001a\u00020\u0006H\u0001¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m34209d2 = {"", "Landroid/graphics/Paint;", "paint", "", "a", "(Ljava/lang/String;Landroid/graphics/Paint;)F", "Landroid/graphics/Rect;", "textBoundsRect", "b", "(Ljava/lang/String;Landroid/graphics/Paint;Landroid/graphics/Rect;)F", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class StringExtensions2 {

    /* JADX INFO: renamed from: m5.l$a */
    /* JADX INFO: compiled from: Comparisons.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u0010\u0007\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u00002\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00018\u00008\u00002\u000e\u0010\u0003\u001a\n \u0001*\u0004\u0018\u00018\u00008\u0000H\n¢\u0006\u0004\b\u0005\u0010\u0006"}, m34209d2 = {"T", "kotlin.jvm.PlatformType", "a", "b", "", "compare", "(Ljava/lang/Object;Ljava/lang/Object;)I", "<anonymous>"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a<T> implements Comparator {
        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.util.Comparator
        public final int compare(T t10, T t11) {
            return Comparisons.m29845d(Float.valueOf(((Number) t10).floatValue()), Float.valueOf(((Number) t11).floatValue()));
        }
    }

    @FloatRange(from = 0.0d)
    /* JADX INFO: renamed from: a */
    public static final float m35113a(String str, Paint paint) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(paint, "paint");
        Paint.FontMetrics fontMetrics = paint.getFontMetrics();
        return CharSequenceExtensions3.m39811e(str, "\n", false, 2, null).size() * ((float) Math.ceil(fontMetrics.bottom - fontMetrics.top));
    }

    @FloatRange(from = 0.0d)
    /* JADX INFO: renamed from: b */
    public static final float m35114b(String str, Paint paint, Rect textBoundsRect) {
        Intrinsics3.m34267g(str, "<this>");
        Intrinsics3.m34267g(paint, "paint");
        Intrinsics3.m34267g(textBoundsRect, "textBoundsRect");
        List<String> listM39811e = CharSequenceExtensions3.m39811e(str, "\n", false, 2, null);
        ArrayList arrayList = new ArrayList(Iterables2.m28635x(listM39811e, 10));
        for (String str2 : listM39811e) {
            paint.getTextBounds(str2, 0, str2.length(), textBoundsRect);
            arrayList.add(Float.valueOf((float) Math.ceil(textBoundsRect.width())));
        }
        return ((Number) _Collections.m28225w0(_Collections.m28185S0(arrayList, new a()))).floatValue();
    }
}
