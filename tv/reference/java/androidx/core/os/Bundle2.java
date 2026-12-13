package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;
import p376m6.Tuples;
import p522kotlin.Metadata;
import p522kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.core.os.BundleKt, reason: use source file name */
/* JADX INFO: compiled from: Bundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m19801d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\b¨\u0006\t"}, m19802d2 = {"", "Lm6/n;", "", "", "pairs", "Landroid/os/Bundle;", "bundleOf", "([Lm6/n;)Landroid/os/Bundle;", "()Landroid/os/Bundle;", "core-ktx_release"}, m19803k = 2, m19804mv = {1, 8, 0})
public final class Bundle2 {
    public static final Bundle bundleOf(Tuples<String, ? extends Object>... tuplesArr) {
        Bundle bundle = new Bundle(tuplesArr.length);
        for (Tuples<String, ? extends Object> tuples : tuplesArr) {
            String strM21608a = tuples.m21608a();
            Object objM21609b = tuples.m21609b();
            if (objM21609b == null) {
                bundle.putString(strM21608a, null);
            } else if (objM21609b instanceof Boolean) {
                bundle.putBoolean(strM21608a, ((Boolean) objM21609b).booleanValue());
            } else if (objM21609b instanceof Byte) {
                bundle.putByte(strM21608a, ((Number) objM21609b).byteValue());
            } else if (objM21609b instanceof Character) {
                bundle.putChar(strM21608a, ((Character) objM21609b).charValue());
            } else if (objM21609b instanceof Double) {
                bundle.putDouble(strM21608a, ((Number) objM21609b).doubleValue());
            } else if (objM21609b instanceof Float) {
                bundle.putFloat(strM21608a, ((Number) objM21609b).floatValue());
            } else if (objM21609b instanceof Integer) {
                bundle.putInt(strM21608a, ((Number) objM21609b).intValue());
            } else if (objM21609b instanceof Long) {
                bundle.putLong(strM21608a, ((Number) objM21609b).longValue());
            } else if (objM21609b instanceof Short) {
                bundle.putShort(strM21608a, ((Number) objM21609b).shortValue());
            } else if (objM21609b instanceof Bundle) {
                bundle.putBundle(strM21608a, (Bundle) objM21609b);
            } else if (objM21609b instanceof CharSequence) {
                bundle.putCharSequence(strM21608a, (CharSequence) objM21609b);
            } else if (objM21609b instanceof Parcelable) {
                bundle.putParcelable(strM21608a, (Parcelable) objM21609b);
            } else if (objM21609b instanceof boolean[]) {
                bundle.putBooleanArray(strM21608a, (boolean[]) objM21609b);
            } else if (objM21609b instanceof byte[]) {
                bundle.putByteArray(strM21608a, (byte[]) objM21609b);
            } else if (objM21609b instanceof char[]) {
                bundle.putCharArray(strM21608a, (char[]) objM21609b);
            } else if (objM21609b instanceof double[]) {
                bundle.putDoubleArray(strM21608a, (double[]) objM21609b);
            } else if (objM21609b instanceof float[]) {
                bundle.putFloatArray(strM21608a, (float[]) objM21609b);
            } else if (objM21609b instanceof int[]) {
                bundle.putIntArray(strM21608a, (int[]) objM21609b);
            } else if (objM21609b instanceof long[]) {
                bundle.putLongArray(strM21608a, (long[]) objM21609b);
            } else if (objM21609b instanceof short[]) {
                bundle.putShortArray(strM21608a, (short[]) objM21609b);
            } else if (objM21609b instanceof Object[]) {
                Class<?> componentType = objM21609b.getClass().getComponentType();
                Intrinsics.m19856c(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Intrinsics.m19857d(objM21609b, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(strM21608a, (Parcelable[]) objM21609b);
                } else if (String.class.isAssignableFrom(componentType)) {
                    Intrinsics.m19857d(objM21609b, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(strM21608a, (String[]) objM21609b);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    Intrinsics.m19857d(objM21609b, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(strM21608a, (CharSequence[]) objM21609b);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + strM21608a + '\"');
                    }
                    bundle.putSerializable(strM21608a, (Serializable) objM21609b);
                }
            } else if (objM21609b instanceof Serializable) {
                bundle.putSerializable(strM21608a, (Serializable) objM21609b);
            } else if (objM21609b instanceof IBinder) {
                bundle.putBinder(strM21608a, (IBinder) objM21609b);
            } else if (objM21609b instanceof Size) {
                Bundle.putSize(bundle, strM21608a, (Size) objM21609b);
            } else {
                if (!(objM21609b instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objM21609b.getClass().getCanonicalName() + " for key \"" + strM21608a + '\"');
                }
                Bundle.putSizeF(bundle, strM21608a, (SizeF) objM21609b);
            }
        }
        return bundle;
    }

    public static final Bundle bundleOf() {
        return new Bundle(0);
    }
}
