package p376j5;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.text.style.URLSpan;
import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.core.app.NotificationCompat;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;
import p323e7.Tuples;
import p323e7.Tuples3;
import p323e7.Unit;
import p334f7.Maps2;
import p488t7.InterfaceC10177a;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: j5.b, reason: use source file name */
/* JADX INFO: compiled from: CustomizableLinkMovementMethod.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0012\u0018\u00002\u00020\u0001B1\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u001a\b\u0002\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005¢\u0006\u0004\b\n\u0010\u000bBI\b\u0016\u0012\u0006\u0010\f\u001a\u00020\u0003\u00126\u0010\t\u001a\u001c\u0012\u0018\b\u0001\u0012\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000e0\r\"\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u000e¢\u0006\u0004\b\n\u0010\u000fJ'\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J-\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\r2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ7\u0010$\u001a\u00020\u00162\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020!H\u0002¢\u0006\u0004\b$\u0010%J'\u0010)\u001a\u00020\u00162\u0006\u0010&\u001a\u00020!2\u0006\u0010'\u001a\u00020!2\u0006\u0010(\u001a\u00020!H\u0002¢\u0006\u0004\b)\u0010*J'\u0010-\u001a\u00020\u00162\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010+\u001a\u00020\u001e2\u0006\u0010,\u001a\u00020\u001eH\u0002¢\u0006\u0004\b-\u0010.JG\u0010/\u001a\u0016\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0018\u00010\u000e*\b\u0012\u0004\u0012\u00020\u00190\r2\u0018\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0005H\u0002¢\u0006\u0004\b/\u00100R\u001a\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b/\u00101R&\u0010\t\u001a\u0014\u0012\u0004\u0012\u00020\u0006\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102¨\u00063"}, m34209d2 = {"Lj5/b;", "Landroid/text/method/LinkMovementMethod;", "Ljava/lang/ref/WeakReference;", "Landroid/view/View;", "viewToClickRef", "", "", "Lkotlin/Function0;", "Le7/E;", "linksWithActions", "<init>", "(Ljava/lang/ref/WeakReference;Ljava/util/Map;)V", "view", "", "Le7/n;", "(Landroid/view/View;[Le7/n;)V", "Landroid/widget/TextView;", "widget", "Landroid/text/Spannable;", "buffer", "Landroid/view/MotionEvent;", NotificationCompat.CATEGORY_EVENT, "", "onTouchEvent", "(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)Z", "Landroid/text/style/ClickableSpan;", "b", "(Landroid/widget/TextView;Landroid/text/Spannable;Landroid/view/MotionEvent;)[Landroid/text/style/ClickableSpan;", "Landroid/text/Layout;", "layout", "", "touchX", "touchY", "", "spanStart", "spanEnd", DateTokenConverter.CONVERTER_KEY, "(Landroid/text/Layout;FFII)Z", "touchedLine", "startLine", "endLine", "c", "(III)Z", "segmentStartX", "segmentEndX", "e", "(FFF)Z", "a", "([Landroid/text/style/ClickableSpan;Ljava/util/Map;)Le7/n;", "Ljava/lang/ref/WeakReference;", "Ljava/util/Map;", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public final class CustomizableLinkMovementMethod extends LinkMovementMethod {

    /* JADX INFO: renamed from: a, reason: from kotlin metadata */
    public final WeakReference<View> viewToClickRef;

    /* JADX INFO: renamed from: b, reason: from kotlin metadata */
    public final Map<String, InterfaceC10177a<Unit>> linksWithActions;

    /* JADX WARN: Multi-variable type inference failed */
    public CustomizableLinkMovementMethod(WeakReference<View> viewToClickRef, Map<String, ? extends InterfaceC10177a<Unit>> linksWithActions) {
        Intrinsics3.m34267g(viewToClickRef, "viewToClickRef");
        Intrinsics3.m34267g(linksWithActions, "linksWithActions");
        this.viewToClickRef = viewToClickRef;
        this.linksWithActions = linksWithActions;
    }

    /* JADX INFO: renamed from: a */
    public final Tuples<String, InterfaceC10177a<Unit>> m33064a(ClickableSpan[] clickableSpanArr, Map<String, ? extends InterfaceC10177a<Unit>> map) {
        int length = clickableSpanArr.length;
        int i10 = 0;
        while (true) {
            if (i10 >= length) {
                return null;
            }
            ClickableSpan clickableSpan = clickableSpanArr[i10];
            URLSpan uRLSpan = clickableSpan instanceof URLSpan ? (URLSpan) clickableSpan : null;
            String url = uRLSpan != null ? uRLSpan.getURL() : null;
            if (url != null) {
                Intrinsics3.m34264d(url);
                InterfaceC10177a<Unit> interfaceC10177a = map.get(url);
                if (interfaceC10177a != null) {
                    return Tuples3.m27680a(url, interfaceC10177a);
                }
            }
            i10++;
        }
    }

    /* JADX INFO: renamed from: b */
    public final ClickableSpan[] m33065b(TextView widget, Spannable buffer, MotionEvent event) {
        float x9 = event.getX();
        float y9 = event.getY();
        float totalPaddingLeft = x9 - widget.getTotalPaddingLeft();
        float totalPaddingTop = y9 - widget.getTotalPaddingTop();
        float scrollX = totalPaddingLeft + widget.getScrollX();
        float scrollY = totalPaddingTop + widget.getScrollY();
        Layout layout = widget.getLayout();
        int i10 = 0;
        if (layout == null) {
            return new ClickableSpan[0];
        }
        int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical((int) scrollY), scrollX);
        Object[] spans = buffer.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
        Intrinsics3.m34266f(spans, "getSpans(...)");
        ArrayList arrayList = new ArrayList();
        int length = spans.length;
        int i11 = 0;
        while (i11 < length) {
            Object obj = spans[i11];
            ClickableSpan clickableSpan = (ClickableSpan) obj;
            int spanStart = buffer.getSpanStart(clickableSpan);
            int spanEnd = buffer.getSpanEnd(clickableSpan);
            if (spanStart <= offsetForHorizontal && offsetForHorizontal < spanEnd && m33067d(layout, scrollX, scrollY, spanStart, spanEnd)) {
                arrayList.add(obj);
            }
            i11++;
            i10 = 0;
        }
        return (ClickableSpan[]) arrayList.toArray(new ClickableSpan[i10]);
    }

    /* JADX INFO: renamed from: c */
    public final boolean m33066c(int touchedLine, int startLine, int endLine) {
        return startLine <= touchedLine && touchedLine <= endLine;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m33067d(Layout layout, float touchX, float touchY, int spanStart, int spanEnd) {
        int iMax;
        int iMin;
        int lineForVertical = layout.getLineForVertical((int) touchY);
        if (m33066c(lineForVertical, layout.getLineForOffset(spanStart), layout.getLineForOffset(Math.max(spanStart, spanEnd - 1))) && (iMax = Math.max(spanStart, layout.getLineStart(lineForVertical))) < (iMin = Math.min(spanEnd, layout.getLineVisibleEnd(lineForVertical)))) {
            return m33068e(touchX, layout.getPrimaryHorizontal(iMax), layout.getPrimaryHorizontal(iMin));
        }
        return false;
    }

    /* JADX INFO: renamed from: e */
    public final boolean m33068e(float touchX, float segmentStartX, float segmentEndX) {
        return Math.min(segmentStartX, segmentEndX) <= touchX && touchX <= Math.max(segmentStartX, segmentEndX);
    }

    /* JADX WARN: Code duplicated, block: B:28:0x0066  */
    @Override // android.text.method.LinkMovementMethod, android.text.method.ScrollingMovementMethod, android.text.method.BaseMovementMethod, android.text.method.MovementMethod
    public boolean onTouchEvent(TextView widget, Spannable buffer, MotionEvent event) {
        View view;
        View view2;
        Intrinsics3.m34267g(widget, "widget");
        Intrinsics3.m34267g(buffer, "buffer");
        Intrinsics3.m34267g(event, "event");
        ClickableSpan[] clickableSpanArrM33065b = m33065b(widget, buffer, event);
        Tuples<String, InterfaceC10177a<Unit>> tuplesM33064a = m33064a(clickableSpanArrM33065b, this.linksWithActions);
        if ((!(clickableSpanArrM33065b.length == 0)) && tuplesM33064a == null) {
            return super.onTouchEvent(widget, buffer, event);
        }
        int action = event.getAction();
        if (action == 0) {
            if (tuplesM33064a == null && (view = this.viewToClickRef.get()) != null) {
                view.setPressed(true);
            }
        } else if (action != 1) {
            if (action != 2) {
                if (action == 3 && (view2 = this.viewToClickRef.get()) != null) {
                    view2.setPressed(false);
                }
            } else if (tuplesM33064a == null) {
                view.setPressed(true);
            }
        } else if (tuplesM33064a == null) {
            View view3 = this.viewToClickRef.get();
            if (view3 != null) {
                view3.setPressed(false);
                view3.performClick();
            }
        } else {
            tuplesM33064a.m27667d().invoke();
        }
        return true;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CustomizableLinkMovementMethod(View view, Tuples<String, ? extends InterfaceC10177a<Unit>>... linksWithActions) {
        this((WeakReference<View>) new WeakReference(view), (Map<String, ? extends InterfaceC10177a<Unit>>) Maps2.m28281k((Tuples[]) Arrays.copyOf(linksWithActions, linksWithActions.length)));
        Intrinsics3.m34267g(view, "view");
        Intrinsics3.m34267g(linksWithActions, "linksWithActions");
    }
}
