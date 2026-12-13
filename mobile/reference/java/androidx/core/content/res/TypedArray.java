package androidx.core.content.res;

import android.graphics.Typeface;
import androidx.annotation.DoNotInline;
import androidx.annotation.RequiresApi;
import androidx.annotation.StyleableRes;
import p477s7.JvmPlatformAnnotations;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.core.content.res.TypedArrayApi26ImplKt, reason: use source file name */
/* JADX INFO: compiled from: TypedArray.kt */
/* JADX INFO: loaded from: classes.dex */
@RequiresApi(26)
@Metadata(m34208d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\bÃ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\bH\u0007¨\u0006\t"}, m34209d2 = {"Landroidx/core/content/res/TypedArrayApi26ImplKt;", "", "()V", "getFont", "Landroid/graphics/Typeface;", "typedArray", "Landroid/content/res/TypedArray;", "index", "", "core-ktx_release"}, m34210k = 1, m34211mv = {1, 8, 0}, m34213xi = 48)
final class TypedArray {
    public static final TypedArray INSTANCE = new TypedArray();

    private TypedArray() {
    }

    @DoNotInline
    @JvmPlatformAnnotations
    public static final Typeface getFont(android.content.res.TypedArray typedArray, @StyleableRes int index) {
        Typeface font = typedArray.getFont(index);
        Intrinsics3.m34264d(font);
        return font;
    }
}
