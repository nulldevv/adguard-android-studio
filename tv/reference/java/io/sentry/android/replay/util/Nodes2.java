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
import p197V7.Strings2;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: io.sentry.android.replay.util.j, reason: use source file name */
/* JADX INFO: compiled from: Nodes.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0015\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000H\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0013\u0010\b\u001a\u00020\u0007*\u00020\u0000H\u0000¢\u0006\u0004\b\b\u0010\t\u001a\u001d\u0010\r\u001a\u00020\f*\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m19802d2 = {"Landroidx/compose/ui/node/LayoutNode;", "Landroidx/compose/ui/graphics/painter/Painter;", "b", "(Landroidx/compose/ui/node/LayoutNode;)Landroidx/compose/ui/graphics/painter/Painter;", "", DateTokenConverter.CONVERTER_KEY, "(Landroidx/compose/ui/graphics/painter/Painter;)Z", "Lio/sentry/android/replay/util/n;", "c", "(Landroidx/compose/ui/node/LayoutNode;)Lio/sentry/android/replay/util/n;", "Landroidx/compose/ui/layout/LayoutCoordinates;", "root", "Landroid/graphics/Rect;", "a", "(Landroidx/compose/ui/layout/LayoutCoordinates;Landroidx/compose/ui/layout/LayoutCoordinates;)Landroid/graphics/Rect;", "sentry-android-replay_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Nodes2 {
    /* JADX INFO: renamed from: a */
    public static final Rect m17249a(LayoutCoordinates layoutCoordinates, LayoutCoordinates layoutCoordinates2) {
        Intrinsics.m19859f(layoutCoordinates, "<this>");
        if (layoutCoordinates2 == null) {
            return new Rect();
        }
        float f9 = IntSize.getWidth-impl(layoutCoordinates2.getSize-YbymL2g());
        float f10 = IntSize.getHeight-impl(layoutCoordinates2.getSize-YbymL2g());
        androidx.compose.ui.geometry.Rect rectLocalBoundingBoxOf$default = LayoutCoordinates.localBoundingBoxOf$default(layoutCoordinates2, layoutCoordinates, false, 2, (Object) null);
        float left = rectLocalBoundingBoxOf$default.getLeft();
        if (left < 0.0f) {
            left = 0.0f;
        }
        if (left > f9) {
            left = f9;
        }
        float top = rectLocalBoundingBoxOf$default.getTop();
        if (top < 0.0f) {
            top = 0.0f;
        }
        if (top > f10) {
            top = f10;
        }
        float right = rectLocalBoundingBoxOf$default.getRight();
        if (right < 0.0f) {
            right = 0.0f;
        }
        if (right <= f9) {
            f9 = right;
        }
        float bottom = rectLocalBoundingBoxOf$default.getBottom();
        float f11 = bottom >= 0.0f ? bottom : 0.0f;
        if (f11 <= f10) {
            f10 = f11;
        }
        if (left == f9 || top == f10) {
            return new Rect();
        }
        long j9 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(left, top));
        long j10 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(f9, top));
        long j11 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(f9, f10));
        long j12 = layoutCoordinates2.localToWindow-MK-Hz9U(OffsetKt.Offset(left, f10));
        float f12 = Offset.getX-impl(j9);
        float f13 = Offset.getX-impl(j10);
        float f14 = Offset.getX-impl(j12);
        float f15 = Offset.getX-impl(j11);
        float fMin = Math.min(f12, Math.min(f13, Math.min(f14, f15)));
        float fMax = Math.max(f12, Math.max(f13, Math.max(f14, f15)));
        float f16 = Offset.getY-impl(j9);
        float f17 = Offset.getY-impl(j10);
        float f18 = Offset.getY-impl(j12);
        float f19 = Offset.getY-impl(j11);
        return new Rect((int) fMin, (int) Math.min(f16, Math.min(f17, Math.min(f18, f19))), (int) fMax, (int) Math.max(f16, Math.max(f17, Math.max(f18, f19))));
    }

    /* JADX INFO: renamed from: b */
    public static final Painter m17250b(LayoutNode layoutNode) {
        Intrinsics.m19859f(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        for (int i9 = 0; i9 < size; i9++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i9)).getModifier();
            String name = modifier.getClass().getName();
            Intrinsics.m19858e(name, "modifier::class.java.name");
            if (Strings2.m7164P(name, "Painter", false, 2, null)) {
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
    public static final TextAttributes m17251c(LayoutNode layoutNode) {
        Intrinsics.m19859f(layoutNode, "<this>");
        List modifierInfo = layoutNode.getModifierInfo();
        int size = modifierInfo.size();
        Color color = null;
        boolean z9 = false;
        for (int i9 = 0; i9 < size; i9++) {
            Modifier modifier = ((ModifierInfo) modifierInfo.get(i9)).getModifier();
            String modifierClassName = modifier.getClass().getName();
            Intrinsics.m19858e(modifierClassName, "modifierClassName");
            if (Strings2.m7164P(modifierClassName, "Text", false, 2, null)) {
                try {
                    Field declaredField = modifier.getClass().getDeclaredField(TypedValues.Custom.S_COLOR);
                    declaredField.setAccessible(true);
                    Object obj = declaredField.get(modifier);
                    ColorProducer colorProducer = obj instanceof ColorProducer ? (ColorProducer) obj : null;
                    color = colorProducer != null ? Color.box-impl(colorProducer.invoke-0d7_KjU()) : null;
                } catch (Throwable unused) {
                }
            } else if (Strings2.m7164P(modifierClassName, "Fill", false, 2, null)) {
                z9 = true;
            }
        }
        return new TextAttributes(color, z9, null);
    }

    /* JADX INFO: renamed from: d */
    public static final boolean m17252d(Painter painter) {
        Intrinsics.m19859f(painter, "<this>");
        String className = painter.getClass().getName();
        Intrinsics.m19858e(className, "className");
        return (Strings2.m7164P(className, "Vector", false, 2, null) || Strings2.m7164P(className, "Color", false, 2, null) || Strings2.m7164P(className, "Brush", false, 2, null)) ? false : true;
    }
}
