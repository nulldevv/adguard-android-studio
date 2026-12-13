package p334i4;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import ch.qos.logback.core.CoreConstants;
import p012B2.ResourceExtensions;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;
import p522kotlin.jvm.internal.Lambda;

/* JADX INFO: renamed from: i4.e, reason: use source file name */
/* JADX INFO: compiled from: ConstructExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\u001aW\u0010\f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0001\u0010\u0006\u001a\u00020\u00052\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0001\u0010\n\u001a\u00020\u00072\b\b\u0001\u0010\u000b\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m19802d2 = {"Li4/a;", "Landroid/content/Context;", CoreConstants.CONTEXT_SCOPE_VALUE, "Landroid/util/AttributeSet;", "set", "", "styleable", "", "defStyleAttr", "defStyleRes", "compactAttrIndex", "compactStyleAttr", "a", "(Li4/a;Landroid/content/Context;Landroid/util/AttributeSet;[IIIII)I", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ConstructExtensions {

    /* JADX INFO: renamed from: i4.e$a */
    /* JADX INFO: compiled from: ConstructExtensions.kt */
    @Metadata(m19801d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m19802d2 = {"Landroid/content/res/TypedArray;", "", "a", "(Landroid/content/res/TypedArray;)Ljava/lang/Boolean;"}, m19803k = 3, m19804mv = {1, 9, 0})
    public static final class a extends Lambda implements Function1<TypedArray, Boolean> {

        /* JADX INFO: renamed from: e */
        public final /* synthetic */ int f13913e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i9) {
            super(1);
            this.f13913e = i9;
        }

        @Override // p522kotlin.jvm.functions.Function1
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(TypedArray useStyledAttributes) {
            Intrinsics.m19859f(useStyledAttributes, "$this$useStyledAttributes");
            return Boolean.valueOf(useStyledAttributes.getBoolean(this.f13913e, false));
        }
    }

    /* JADX INFO: renamed from: a */
    public static final int m15618a(CompactableView compactableView, Context context, AttributeSet attributeSet, @StyleableRes int[] styleable, @AttrRes int i9, @StyleRes int i10, @StyleableRes int i11, @AttrRes int i12) {
        Intrinsics.m19859f(compactableView, "<this>");
        Intrinsics.m19859f(context, "context");
        Intrinsics.m19859f(styleable, "styleable");
        Boolean bool = (Boolean) ResourceExtensions.m290c(context, attributeSet, styleable, i9, i10, new a(i11));
        return (bool == null || !bool.booleanValue()) ? i9 : i12;
    }
}
