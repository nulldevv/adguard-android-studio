package p538y3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.TypedValue;
import androidx.annotation.AnyRes;
import androidx.annotation.AttrRes;
import androidx.annotation.StyleRes;
import androidx.annotation.StyleableRes;
import ch.qos.logback.core.rolling.helper.DateTokenConverter;
import p568kotlin.Metadata;
import p568kotlin.jvm.functions.Function1;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: y3.j, reason: use source file name */
/* JADX INFO: compiled from: ResourceExtensions.kt */
/* JADX INFO: loaded from: classes2.dex */
@Metadata(m34208d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\t\u001a-\u0010\u0006\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\b\u0001\u0010\u0005\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u001d\u0010\t\u001a\u00020\u0004*\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\u0004H\u0007¢\u0006\u0004\b\t\u0010\n\u001aU\u0010\u0015\u001a\u0004\u0018\u00018\u0000\"\u0004\b\u0000\u0010\u000b*\u00020\u00002\b\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0001\u0010\u000f\u001a\u00020\u000e2\b\b\u0003\u0010\u0010\u001a\u00020\u00042\b\b\u0003\u0010\u0011\u001a\u00020\u00042\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00028\u00000\u0012¢\u0006\u0004\b\u0015\u0010\u0016\u001a+\u0010\u001a\u001a\u00020\u0004*\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00042\b\b\u0001\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0004¢\u0006\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m34209d2 = {"Landroid/content/Context;", "", "resName", "resType", "", "defaultId", "b", "(Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;I)I", "attribute", "a", "(Landroid/content/Context;I)I", "R", "Landroid/util/AttributeSet;", "set", "", "attrs", "defStyleAttr", "defStyleRes", "Lkotlin/Function1;", "Landroid/content/res/TypedArray;", "attributesPayload", DateTokenConverter.CONVERTER_KEY, "(Landroid/content/Context;Landroid/util/AttributeSet;[IIILkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "attr", "styleId", "defaultValue", "c", "(Landroid/content/Context;III)I", "common_release"}, m34210k = 2, m34211mv = {1, 9, 0})
public final class ResourceExtensions {
    @AnyRes
    /* JADX INFO: renamed from: a */
    public static final int m40382a(Context context, @AttrRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        if (i10 == 0) {
            return 0;
        }
        TypedValue typedValue = new TypedValue();
        if (context.getTheme().resolveAttribute(i10, typedValue, true)) {
            return typedValue.resourceId;
        }
        return 0;
    }

    @AnyRes
    /* JADX INFO: renamed from: b */
    public static final int m40383b(Context context, String resName, String resType, @AnyRes int i10) {
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(resName, "resName");
        Intrinsics3.m34267g(resType, "resType");
        int identifier = context.getResources().getIdentifier(resName, resType, context.getPackageName());
        return identifier != 0 ? identifier : i10;
    }

    /* JADX INFO: renamed from: c */
    public static final int m40384c(Context context, int i10, @StyleRes int i11, int i12) {
        Intrinsics3.m34267g(context, "<this>");
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(i11, new int[]{i10});
        Intrinsics3.m34266f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, i12);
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
    /* JADX INFO: renamed from: d */
    public static final <R> R m40385d(Context context, AttributeSet attributeSet, @StyleableRes int[] attrs, @AttrRes int i10, @StyleRes int i11, Function1<? super TypedArray, ? extends R> attributesPayload) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes;
        Object obj;
        TypedArray typedArray;
        TypedArray typedArray2;
        Intrinsics3.m34267g(context, "<this>");
        Intrinsics3.m34267g(attrs, "attrs");
        Intrinsics3.m34267g(attributesPayload, "attributesPayload");
        TypedArray typedArray3 = (R) null;
        try {
            try {
                typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, attrs, i10, i11);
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
                } catch (Exception e10) {
                    e = e10;
                    Commons5.m40369a().error("The error occurred while obtaining attributes", e);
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
        } catch (Exception e11) {
            e = e11;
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
