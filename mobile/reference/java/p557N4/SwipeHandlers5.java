package p557N4;

import android.content.Context;
import android.graphics.drawable.Drawable;
import androidx.core.content.ContextCompat;
import ch.qos.logback.core.CoreConstants;
import ch.qos.logback.core.rolling.helper.IntegerTokenConverter;
import p175R4.SwipeContent;
import p363i3.C8495b;
import p538y3.ColorExtensions;
import p538y3.ResourceExtensions;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;
import p568kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: N4.d0, reason: use source file name */
/* JADX INFO: compiled from: SwipeHandlers.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\u00020\u0001B\u0019\b\u0004\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R2\u0010\u0011\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\n0\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R2\u0010\u0016\u001a\u0012\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t\u0012\u0004\u0012\u00020\u00120\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\f\u001a\u0004\b\u0014\u0010\u000e\"\u0004\b\u0015\u0010\u0010R\u0016\u0010\u001a\u001a\u0004\u0018\u00010\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001d\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, m34209d2 = {"LN4/d0;", "LN4/a0;", "LN4/Z;", "direction", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "<init>", "(LN4/Z;Landroid/content/Context;)V", "Lkotlin/Function1;", "LN4/S;", "", "h", "Lkotlin/jvm/functions/Function1;", "m", "()Lkotlin/jvm/functions/Function1;", "setBackgroundColorProvider", "(Lkotlin/jvm/functions/Function1;)V", "backgroundColorProvider", "LR4/h;", IntegerTokenConverter.CONVERTER_KEY, "n", "setSwipeContentProvider", "swipeContentProvider", "Landroid/graphics/drawable/Drawable;", "j", "Landroid/graphics/drawable/Drawable;", "icon", "k", "I", "backgroundColor", "common_release"}, m34210k = 1, m34211mv = {1, 9, 0})
public class SwipeHandlers5 extends SwipeHandlers3 {

    /* JADX INFO: renamed from: h, reason: from kotlin metadata */
    public Function1<? super AbstractC1350S<?>, Integer> backgroundColorProvider;

    /* JADX INFO: renamed from: i, reason: from kotlin metadata */
    public Function1<? super AbstractC1350S<?>, ? extends SwipeContent> swipeContentProvider;

    /* JADX INFO: renamed from: j, reason: from kotlin metadata */
    public final Drawable icon;

    /* JADX INFO: renamed from: k, reason: from kotlin metadata */
    public final int backgroundColor;

    /* JADX INFO: renamed from: N4.d0$a */
    /* JADX INFO: compiled from: SwipeHandlers.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "", "a", "(LN4/S;)Ljava/lang/Integer;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<AbstractC1350S<?>, Integer> {
        public a() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Integer invoke(AbstractC1350S<?> abstractC1350S) {
            Intrinsics3.m34267g(abstractC1350S, "$this$null");
            return Integer.valueOf(SwipeHandlers5.this.backgroundColor);
        }
    }

    /* JADX INFO: renamed from: N4.d0$b */
    /* JADX INFO: compiled from: SwipeHandlers.kt */
    @Metadata(m34208d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m34209d2 = {"LN4/S;", "LR4/h$a;", "a", "(LN4/S;)LR4/h$a;"}, m34210k = 3, m34211mv = {1, 9, 0})
    public static final class b extends Lambda implements Function1<AbstractC1350S<?>, SwipeContent.Icon> {
        public b() {
            super(1);
        }

        @Override // p568kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final SwipeContent.Icon invoke(AbstractC1350S<?> abstractC1350S) {
            Intrinsics3.m34267g(abstractC1350S, "$this$null");
            return new SwipeContent.Icon(SwipeHandlers5.this.icon);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SwipeHandlers5(SwipeHandlers2 direction, Context context) {
        super(direction, context);
        Intrinsics3.m34267g(direction, "direction");
        Intrinsics3.m34267g(context, "context");
        this.backgroundColorProvider = new a();
        this.swipeContentProvider = new b();
        this.icon = ContextCompat.getDrawable(context, ResourceExtensions.m40382a(context, C8495b.f33115c0));
        this.backgroundColor = ColorExtensions.m40365a(context, C8495b.f33112b0);
    }

    /* JADX INFO: renamed from: m */
    public Function1<AbstractC1350S<?>, Integer> m8769m() {
        return this.backgroundColorProvider;
    }

    /* JADX INFO: renamed from: n */
    public Function1<AbstractC1350S<?>, SwipeContent> m8770n() {
        return this.swipeContentProvider;
    }
}
