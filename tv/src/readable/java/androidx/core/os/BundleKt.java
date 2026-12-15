package androidx.core.os;

import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.util.Size;
import android.util.SizeF;
import java.io.Serializable;
import kotlin.jvm.internal.p;
import m6.n;

/** Bundle.kt */
@kotlin.Metadata(
    d1 = {"\u0000\u001a\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a=\u0010\u0006\u001a\u00020\u00052.\u0010\u0004\u001a\u0018\u0012\u0014\b\u0001\u0012\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u00010\u0000\"\u0010\u0012\u0004\u0012\u00020\u0002\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u0001\u00a2\u0006\u0004\b\u0006\u0010\u0007\u001a\r\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0004\b\u0006\u0010\b\u00a8\u0006\t"},
    d2 = {"", "Lm6/n;", "", "", "pairs", "Landroid/os/Bundle;", "bundleOf", "([Lm6/n;)Landroid/os/Bundle;", "()Landroid/os/Bundle;", "core-ktx_release"},
    k = 2,
    mv = {1, 8, 0}
)
public final class BundleKt {
    private BundleKt() {}

    public static final Bundle bundleOf() {
        return new Bundle(0);
    }

    public static final Bundle bundleOf(n... pairs) {
        Bundle bundle = new Bundle(pairs.length);

        for (Object elementOfvar5 : pairs) {
            n value = (n) elementOfvar5;
            String text = (String)value.a();
            Object value2 = value.b();
            if (value2 == null) {
                bundle.putString(text, null);
            } else if (value2 instanceof Boolean) {
                bundle.putBoolean(text, (Boolean)value2);
            } else if (value2 instanceof Byte) {
                bundle.putByte(text, ((Number)value2).byteValue());
            } else if (value2 instanceof Character) {
                bundle.putChar(text, (Character)value2);
            } else if (value2 instanceof Double) {
                bundle.putDouble(text, ((Number)value2).doubleValue());
            } else if (value2 instanceof Float) {
                bundle.putFloat(text, ((Number)value2).floatValue());
            } else if (value2 instanceof Integer) {
                bundle.putInt(text, ((Number)value2).intValue());
            } else if (value2 instanceof Long) {
                bundle.putLong(text, ((Number)value2).longValue());
            } else if (value2 instanceof Short) {
                bundle.putShort(text, ((Number)value2).shortValue());
            } else if (value2 instanceof Bundle) {
                bundle.putBundle(text, (Bundle)value2);
            } else if (value2 instanceof CharSequence) {
                bundle.putCharSequence(text, (CharSequence)value2);
            } else if (value2 instanceof Parcelable) {
                bundle.putParcelable(text, (Parcelable)value2);
            } else if (value2 instanceof boolean[]) {
                bundle.putBooleanArray(text, (boolean[])value2);
            } else if (value2 instanceof byte[]) {
                bundle.putByteArray(text, (byte[])value2);
            } else if (value2 instanceof char[]) {
                bundle.putCharArray(text, (char[])value2);
            } else if (value2 instanceof double[]) {
                bundle.putDoubleArray(text, (double[])value2);
            } else if (value2 instanceof float[]) {
                bundle.putFloatArray(text, (float[])value2);
            } else if (value2 instanceof int[]) {
                bundle.putIntArray(text, (int[])value2);
            } else if (value2 instanceof long[]) {
                bundle.putLongArray(text, (long[])value2);
            } else if (value2 instanceof short[]) {
                bundle.putShortArray(text, (short[])value2);
            } else if (value2 instanceof Object[]) {
                Class type = value2.getClass().getComponentType();
                p.c(type);
                if (Parcelable.class.isAssignableFrom(type)) {
                    p.d(value2, "null cannot be cast to non-null type kotlin.Array<android.os.Parcelable>");
                    bundle.putParcelableArray(text, (Parcelable[])value2);
                } else if (String.class.isAssignableFrom(type)) {
                    p.d(value2, "null cannot be cast to non-null type kotlin.Array<kotlin.String>");
                    bundle.putStringArray(text, (String[])value2);
                } else if (CharSequence.class.isAssignableFrom(type)) {
                    p.d(value2, "null cannot be cast to non-null type kotlin.Array<kotlin.CharSequence>");
                    bundle.putCharSequenceArray(text, (CharSequence[])value2);
                } else {
                    if (!Serializable.class.isAssignableFrom(type)) {
                        String canonicalName = type.getCanonicalName();
                        StringBuilder builder = new StringBuilder();
                        builder.append("Illegal value array type ");
                        builder.append(canonicalName);
                        builder.append(" for key \"");
                        builder.append(text);
                        builder.append('"');
                        throw new IllegalArgumentException(builder.toString());
                    }

                    bundle.putSerializable(text, (Serializable)value2);
                }
            } else if (value2 instanceof Serializable) {
                bundle.putSerializable(text, (Serializable)value2);
            } else if (value2 instanceof IBinder) {
                bundle.putBinder(text, (IBinder)value2);
            } else if (value2 instanceof Size) {
                BundleApi21ImplKt.putSize(bundle, text, (Size)value2);
            } else {
                if (!(value2 instanceof SizeF)) {
                    String text2 = value2.getClass().getCanonicalName();
                    StringBuilder builder2 = new StringBuilder();
                    builder2.append("Illegal value type ");
                    builder2.append(text2);
                    builder2.append(" for key \"");
                    builder2.append(text);
                    builder2.append('"');
                    throw new IllegalArgumentException(builder2.toString());
                }

                BundleApi21ImplKt.putSizeF(bundle, text, (SizeF)value2);
            }
        }

        return bundle;
    }
}
