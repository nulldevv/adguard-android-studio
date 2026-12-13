package p012B2;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import p522kotlin.Metadata;
import p522kotlin.jvm.functions.Function1;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: B2.j, reason: use source file name */
/* JADX INFO: compiled from: ResourceExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m19801d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a\u001d\u0010\u0003\u001a\u00020\u0001*\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0001H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001aU\u0010\u000f\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u0005*\u00020\u00002\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0003\u0010\n\u001a\u00020\u00012\b\b\u0003\u0010\u000b\u001a\u00020\u00012\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00028\u00000\f¢\u0006\u0004\b\u000f\u0010\u0010\u001a+\u0010\u0014\u001a\u00020\u0001*\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00012\b\b\u0001\u0010\u0012\u001a\u00020\u00012\u0006\u0010\u0013\u001a\u00020\u0001¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m19802d2 = {"Landroid/content/Context;", "", "attribute", "a", "(Landroid/content/Context;I)I", "R", "Landroid/util/AttributeSet;", "set", "", "attrs", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/content/res/TypedArray;", "attributesPayload", "c", "(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "attr", "styleId", "defaultValue", "b", "(Landroid/content/Context;III)I", "common_release"}, m19803k = 2, m19804mv = {1, 9, 0})
public final class ResourceExtensions {
    @AnyRes
    /* JADX INFO: renamed from: a */
    public static final int m288a(Context context, @AttrRes int i9) {
        Intrinsics.m19859f(context, "<this>");
        if (i9 == 0) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i9, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }

    /* JADX INFO: renamed from: b */
    public static final int m289b(Context context, int i9, @StyleRes int i10, int i11) {
        Intrinsics.m19859f(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i10, new int[]{i9});
        Intrinsics.m19858e(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, i11);
        typedArrayObtainStyledAttributes.recycle();
        return resourceId;
    }

    /* JADX WARN: Code duplicated, block: B:20:0x0036  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v12 */
    /* JADX WARN: Type inference failed for: r1v0, types: [android.content.Context, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX INFO: renamed from: c */
    public static final <R> R m290c(Context context, AttributeSet attributeSet, @StyleableRes int[] attrs, @AttrRes int i9, @StyleRes int i10, Function1<? super TypedArray, ? extends R> attributesPayload) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        Object obj;
        TypedArray typedArray;
        TypedArray typedArray2;
        Intrinsics.m19859f(context, "<this>");
        Intrinsics.m19859f(attrs, "attrs");
        Intrinsics.m19859f(attributesPayload, "attributesPayload");
        TypedArray typedArray3 = (R) null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, attrs, i9, i10);
                try {
                    R rInvoke = attributesPayload.invoke(typedArrayObtainStyledAttributes);
                    typedArray2 = rInvoke;
                    typedArray = typedArrayObtainStyledAttributes;
                    obj = rInvoke;
                    context = typedArrayObtainStyledAttributes;
                    if (typedArrayObtainStyledAttributes != null) {
                        typedArray.recycle();
                        obj = typedArray2;
                        context = typedArray;
                    }
                } catch (Exception e9) {
                    e = e9;
                    Commons2.m279a().error("The error occurred while obtaining attributes", e);
                    typedArray2 = typedArray3;
                    typedArray = typedArrayObtainStyledAttributes;
                    obj = typedArray3;
                    context = typedArrayObtainStyledAttributes;
                    if (typedArrayObtainStyledAttributes != null) {
                    }
                    return (R) obj;
                }
            } catch (Throwable th) {
                th = th;
                typedArray3 = (R) context;
                if (typedArray3 != null) {
                    typedArray3.recycle();
                }
                throw th;
            }
        } catch (Exception e10) {
            e = e10;
            typedArrayObtainStyledAttributes = null;
        } catch (Throwable th2) {
            th = th2;
            if (typedArray3 != null) {
                typedArray3.recycle();
            }
            throw th;
        }
        return (R) obj;
    }
}
