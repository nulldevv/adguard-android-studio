package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;
import p323e7.Tuples;
import p568kotlin.Metadata;
import p568kotlin.jvm.internal.Intrinsics3;

/* JADX INFO: renamed from: androidx.core.os.BundleKt, reason: use source file name */
/* JADX INFO: compiled from: Bundle.kt */
/* JADX INFO: loaded from: classes.dex */
@Metadata(m34208d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001¢\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\b¨\u0006\t"}, m34209d2 = {"", "Le7/n;", "", "", "pairs", "Landroid/os/Bundle;", "bundleOf", "([Le7/n;)Landroid/os/Bundle;", "()Landroid/os/Bundle;", "core-ktx_release"}, m34210k = 2, m34211mv = {1, 8, 0})
public final class Bundle2 {
    public static final Bundle bundleOf(Tuples<String, ? extends Object>... tuplesArr) {
        Bundle bundle = new Bundle(tuplesArr.length);
        for (Tuples<String, ? extends Object> tuples : tuplesArr) {
            String strM27664a = tuples.m27664a();
            Object objM27665b = tuples.m27665b();
            if (objM27665b == null) {
                bundle.putString(strM27664a, null);
            } else if (objM27665b instanceof Boolean) {
                bundle.putBoolean(strM27664a, ((Boolean) objM27665b).booleanValue());
            } else if (objM27665b instanceof Byte) {
                bundle.putByte(strM27664a, ((Number) objM27665b).byteValue());
            } else if (objM27665b instanceof Character) {
                bundle.putChar(strM27664a, ((Character) objM27665b).charValue());
            } else if (objM27665b instanceof Double) {
                bundle.putDouble(strM27664a, ((Number) objM27665b).doubleValue());
            } else if (objM27665b instanceof Float) {
                bundle.putFloat(strM27664a, ((Number) objM27665b).floatValue());
            } else if (objM27665b instanceof Integer) {
                bundle.putInt(strM27664a, ((Number) objM27665b).intValue());
            } else if (objM27665b instanceof Long) {
                bundle.putLong(strM27664a, ((Number) objM27665b).longValue());
            } else if (objM27665b instanceof Short) {
                bundle.putShort(strM27664a, ((Number) objM27665b).shortValue());
            } else if (objM27665b instanceof Bundle) {
                bundle.putBundle(strM27664a, (Bundle) objM27665b);
            } else if (objM27665b instanceof CharSequence) {
                bundle.putCharSequence(strM27664a, (CharSequence) objM27665b);
            } else if (objM27665b instanceof Parcelable) {
                bundle.putParcelable(strM27664a, (Parcelable) objM27665b);
            } else if (objM27665b instanceof boolean[]) {
                bundle.putBooleanArray(strM27664a, (boolean[]) objM27665b);
            } else if (objM27665b instanceof byte[]) {
                bundle.putByteArray(strM27664a, (byte[]) objM27665b);
            } else if (objM27665b instanceof char[]) {
                bundle.putCharArray(strM27664a, (char[]) objM27665b);
            } else if (objM27665b instanceof double[]) {
                bundle.putDoubleArray(strM27664a, (double[]) objM27665b);
            } else if (objM27665b instanceof float[]) {
                bundle.putFloatArray(strM27664a, (float[]) objM27665b);
            } else if (objM27665b instanceof int[]) {
                bundle.putIntArray(strM27664a, (int[]) objM27665b);
            } else if (objM27665b instanceof long[]) {
                bundle.putLongArray(strM27664a, (long[]) objM27665b);
            } else if (objM27665b instanceof short[]) {
                bundle.putShortArray(strM27664a, (short[]) objM27665b);
            } else if (objM27665b instanceof Object[]) {
                Class<?> componentType = objM27665b.getClass().getComponentType();
                Intrinsics3.m34264d(componentType);
                if (Parcelable.class.isAssignableFrom(componentType)) {
                    Intrinsics3.m34265e(objM27665b, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(strM27664a, (Parcelable[]) objM27665b);
                } else if (String.class.isAssignableFrom(componentType)) {
                    Intrinsics3.m34265e(objM27665b, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(strM27664a, (String[]) objM27665b);
                } else if (CharSequence.class.isAssignableFrom(componentType)) {
                    Intrinsics3.m34265e(objM27665b, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(strM27664a, (CharSequence[]) objM27665b);
                } else {
                    if (!Serializable.class.isAssignableFrom(componentType)) {
                        throw new IllegalArgumentException("Illegal value array type " + componentType.getCanonicalName() + " for key \"" + strM27664a + '\"');
                    }
                    bundle.putSerializable(strM27664a, (Serializable) objM27665b);
                }
            } else if (objM27665b instanceof Serializable) {
                bundle.putSerializable(strM27664a, (Serializable) objM27665b);
            } else if (objM27665b instanceof IBinder) {
                bundle.putBinder(strM27664a, (IBinder) objM27665b);
            } else if (objM27665b instanceof Size) {
                Bundle.putSize(bundle, strM27664a, (Size) objM27665b);
            } else {
                if (!(objM27665b instanceof SizeF)) {
                    throw new IllegalArgumentException("Illegal value type " + objM27665b.getClass().getCanonicalName() + " for key \"" + strM27664a + '\"');
                }
                Bundle.putSizeF(bundle, strM27664a, (SizeF) objM27665b);
            }
        }
        return bundle;
    }

    public static final Bundle bundleOf() {
        return new Bundle(0);
    }
}
