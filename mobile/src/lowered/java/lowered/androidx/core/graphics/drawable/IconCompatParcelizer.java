package lowered.androidx.core.graphics.drawable;

/** androidx.core.graphics.drawable.IconCompatParcelizer */
public final class IconCompatParcelizer {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** read(Landroidx/versionedparcelable/VersionedParcel;)Landroidx/core/graphics/drawable/IconCompat; */
    public static Object read(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.androidx.core.graphics.drawable.IconCompat.$allocate();
        ((api.androidx.core.graphics.drawable.IconCompat) o0).$init();
        i1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mType;
        i2 = 1;
        i1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readInt(i1, i2);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mType = i1;
        o1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mData;
        i2 = 2;
        o1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readByteArray(o1, i2);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mData = o1;
        o1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mParcelable;
        i2 = 3;
        o1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readParcelable(o1, i2);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mParcelable = o1;
        i1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mInt1;
        i2 = 4;
        i1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readInt(i1, i2);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mInt1 = i1;
        i1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mInt2;
        i2 = 5;
        i1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readInt(i1, i2);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mInt2 = i1;
        o1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mTintList;
        i2 = 6;
        o1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readParcelable(o1, i2);
        o1 = bridge.Runtime.cast(o1, api.android.content.res.ColorStateList.class);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mTintList = o1;
        o1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mTintModeStr;
        i2 = 7;
        o1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readString(o1, i2);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mTintModeStr = o1;
        o1 = ((api.androidx.core.graphics.drawable.IconCompat) o0).mString1;
        i2 = 8;
        arg1 = ((api.androidx.versionedparcelable.VersionedParcel) arg1).readString(o1, i2);
        ((api.androidx.core.graphics.drawable.IconCompat) o0).mString1 = arg1;
        ((api.androidx.core.graphics.drawable.IconCompat) o0).onPostParceling();
        return o0;
    }

    /** write(Landroidx/core/graphics/drawable/IconCompat;Landroidx/versionedparcelable/VersionedParcel;)V */
    public static void write(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).setSerializationFlags(i0, i0);
                    i1 = ((api.androidx.versionedparcelable.VersionedParcel) arg2).isStream();
                    ((api.androidx.core.graphics.drawable.IconCompat) arg1).onPreParceling(i1);
                    i1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mType;
                    i2 = -1;
                    if (i2 == i1) { block = 2; continue; }
                case 1:
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeInt(i1, i0);
                case 2:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mData;
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    i1 = 2;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeByteArray(o0, i1);
                case 4:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mParcelable;
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    i1 = 3;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeParcelable(o0, i1);
                case 6:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mInt1;
                    if (i0 == 0) { block = 8; continue; }
                case 7:
                    i1 = 4;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeInt(i0, i1);
                case 8:
                    i0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mInt2;
                    if (i0 == 0) { block = 10; continue; }
                case 9:
                    i1 = 5;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeInt(i0, i1);
                case 10:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mTintList;
                    if (o0 == null) { block = 12; continue; }
                case 11:
                    i1 = 6;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeParcelable(o0, i1);
                case 12:
                    o0 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mTintModeStr;
                    if (o0 == null) { block = 14; continue; }
                case 13:
                    i1 = 7;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeString(o0, i1);
                case 14:
                    arg1 = ((api.androidx.core.graphics.drawable.IconCompat) arg1).mString1;
                    if (arg1 == null) { block = 16; continue; }
                case 15:
                    i0 = 8;
                    ((api.androidx.versionedparcelable.VersionedParcel) arg2).writeString(arg1, i0);
                case 16:
                    return;
            }
        }
    }
}
