package io.sentry.android.replay.util;

import android.graphics.Rect;
import androidx.compose.ui.Modifier;
import androidx.compose.ui.geometry.Offset;
import androidx.compose.ui.geometry.OffsetKt;
import androidx.compose.ui.graphics.Color;
import androidx.compose.ui.graphics.ColorProducer;
import androidx.compose.ui.graphics.painter.Painter;
import androidx.compose.ui.layout.LayoutCoordinates;
import androidx.compose.ui.layout.ModifierInfo;
import androidx.compose.ui.node.LayoutNode;
import androidx.compose.ui.unit.IntSize;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import java.lang.reflect.Field;
import java.util.List;
import p139N8.Strings2;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: io.sentry.android.replay.util.j, reason: use source file name */
/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(m34208d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u00020\f*\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m34209d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/graphics/painter/Painter;", "b", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/graphics/painter/Painter;", "", DateTokenConverter.CONVERTER_KEY, "(Landroidx/compose/ui/graphics/painter/Painter;)Z", "Lio/sentry/android/replay/util/n;", "c", "(Landroidx/compose/ui/node/LayoutNode;)Lio/sentry/android/replay/util/n;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "root", "Landroid/graphics/Rect;", "a", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroid/graphics/Rect;", "sentry-android-replay_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Nodes2 {
    /* JADX INFO: renamed from: a */
    public static final Rect m31429a(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        Intrinsics3.m34267g(layoutCoordinates, "<this>");
        if (layoutCoordinates2 == null) {
            return new Rect();
        }
        float f10 = IntSize.getWidth-impl(layoutCoordinates2.getSize-YbymL2g());
        float f11 = IntSize.getHeight-impl(layoutCoordinates2.getSize-YbymL2g());
        androidx.compose.ui.geometry.Rect rectLocalBoundingBoxOf$default = LayoutCoordinates.localBoundingBoxOf$default(layoutCoordinates2, layoutCoordinates, false, 2, (Object) null);
        float left = rectLocalBoundingBoxOf$default.getLeft();
        if (left < 0.0f) {
            left = 0.0f;
        }
        if (left > f10) {
            left = f10;
        }
        float top = rectLocalBoundingBoxOf$default.getTop();
        if (top < 0.0f) {
            top = 0.0f;
        }
        if (top > f11) {
            top = f11;
        }
        float right = rectLocalBoundingBoxOf$default.getRight();
        if (right < 0.0f) {
            right = 0.0f;
        }
        if (right <= f10) {
            f10 = right;
        }
        float bottom = rectLocalBoundingBoxOf$default.getBottom();
        float f12 = bottom >= 0.0f ? bottom : 0.0f;
        if (f12 <= f11) {
            f11 = f12;
        }
        if (left == f10 || top == f11) {
            return new Rect();
        }
        long j10 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(left, top));
        long j11 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(f10, top));
        long j12 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(f10, f11));
        long j13 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(left, f11));
        float f13 = Offset.getX-impl(j10);
        float f14 = Offset.getX-impl(j11);
        float f15 = Offset.getX-impl(j13);
        float f16 = Offset.getX-impl(j12);
        float fMin = Math.min(f13, Math.min(f14, Math.min(f15, f16)));
        float fMax = Math.max(f13, Math.max(f14, Math.max(f15, f16)));
        float f17 = Offset.getY-impl(j10);
        float f18 = Offset.getY-impl(j11);
        float f19 = Offset.getY-impl(j13);
        float f20 = Offset.getY-impl(j12);
        return new Rect((int) fMin, (int) Math.min(f17, Math.min(f18, Math.min(f19, f20))), (int) fMax, (int) Math.max(f17, Math.max(f18, Math.max(f19, f20))));
    }

    /* JADX INFO: renamed from: b */
    public static final Painter m31430b(LayoutNode layoutNode) {
        Intrinsics3.m34267g(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        for (int i10 = 0; i10 < size; i10++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i10)).getModifier();
            String name = modifier.getClass().getName();
            Intrinsics3.m34266f(name, "modifier::class.java.name");
            if (Strings2.m9018P(name, "Painter", false, 2, null)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField("painter");
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    if (obj instanceof Painter) {
                        return (Painter) obj;
                    }
                    return null;
                } catch (Throwable unused) {
                    return null;
                }
            }
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public static final TextAttributes m31431c(LayoutNode layoutNode) {
        Intrinsics3.m34267g(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        Color color = null;
        boolean z9 = false;
        for (int i10 = 0; i10 < size; i10++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i10)).getModifier();
            String modifierClassName = modifier.getClass().getName();
            Intrinsics3.m34266f(modifierClassName, "modifierClassName");
            if (Strings2.m9018P(modifierClassName, "Text", false, 2, null)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField(TypedValues.Custom.S_COLOR);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    ColorProducer colorProducer = obj instanceof ColorProducer ? (ColorProducer) obj : null;
                    color = colorProducer != null ? Color.box-impl(colorProducer.invoke-0d7_KjU()) : null;
                } catch (Throwable unused) {
                }
            } else if (Strings2.m9018P(modifierClassName, "Fill", false, 2, null)) {
                z9 = true;
            }
        }
        return new TextAttributes(color, z9, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m31432d(Painter painter) {
        Intrinsics3.m34267g(painter, "<this>");
        String className = painter.getClass().getName();
        Intrinsics3.m34266f(className, "className");
        return (Strings2.m9018P(className, "Vector", false, 2, null) || Strings2.m9018P(className, "Color", false, 2, null) || Strings2.m9018P(className, "Brush", false, 2, null)) ? false : true;
    }
}
