package lowered.com.google.android.material.color;

/** ColorResourcesTableCreator.java (com.google.android.material.color.ColorResourcesTableCreator) */
public final class ColorResourcesTableCreator {
    public static final byte ANDROID_PACKAGE_ID = 1;
    /** Lcom/google/android/material/color/ColorResourcesTableCreator$PackageInfo; */
    public static Object ANDROID_PACKAGE_INFO;
    public static final byte APPLICATION_PACKAGE_ID = 127;
    /** Ljava/util/Comparator; */
    public static Object COLOR_RESOURCE_COMPARATOR;
    public static final short HEADER_TYPE_PACKAGE = 512;
    public static final short HEADER_TYPE_RES_TABLE = 2;
    public static final short HEADER_TYPE_STRING_POOL = 1;
    public static final short HEADER_TYPE_TYPE = 513;
    public static final short HEADER_TYPE_TYPE_SPEC = 514;
    public static final String RESOURCE_TYPE_NAME_COLOR = "color";
    public static byte typeIdColor;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null, o2 = null;
        int i1 = 0;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator$PackageInfo.$allocate();
        i1 = 1;
        o2 = "android";
        ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageInfo) o0).$init(i1, o2);
        api.com.google.android.material.color.ColorResourcesTableCreator.ANDROID_PACKAGE_INFO = o0;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator$1.$allocate();
        ((api.com.google.android.material.color.ColorResourcesTableCreator$1) o0).$init();
        api.com.google.android.material.color.ColorResourcesTableCreator.COLOR_RESOURCE_COMPARATOR = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** access$1200(C)[B */
    public static Object access$1200(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.ColorResourcesTableCreator.charToByteArray(arg1);
        return oA0;
    }

    /** access$1300()B */
    public static int access$1300() throws Throwable {
        int i0 = 0;
        i0 = api.com.google.android.material.color.ColorResourcesTableCreator.typeIdColor;
        return i0;
    }

    /** access$400()Ljava/util/Comparator; */
    public static Object access$400() throws Throwable {
        Object o0 = null;
        o0 = api.com.google.android.material.color.ColorResourcesTableCreator.COLOR_RESOURCE_COMPARATOR;
        return o0;
    }

    /** access$500(I)[B */
    public static Object access$500(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.ColorResourcesTableCreator.intToByteArray(arg1);
        return oA0;
    }

    /** access$600(S)[B */
    public static Object access$600(int arg1) throws Throwable {
        Object oA0 = null;
        oA0 = api.com.google.android.material.color.ColorResourcesTableCreator.shortToByteArray(arg1);
        return oA0;
    }

    /** access$800(Ljava/lang/String;)[B */
    public static Object access$800(Object arg1) throws Throwable {
        arg1 = api.com.google.android.material.color.ColorResourcesTableCreator.stringToByteArrayUtf8(arg1);
        return arg1;
    }

    /** access$900(Ljava/lang/String;)[B */
    public static Object access$900(Object arg1) throws Throwable {
        arg1 = api.com.google.android.material.color.ColorResourcesTableCreator.stringToByteArray(arg1);
        return arg1;
    }

    /** charToByteArray(C)[B */
    public static Object charToByteArray(int arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = arg1 & 255;
        i0 = (byte) i0;
        arg1 = arg1 >> 8;
        arg1 = arg1 & 255;
        arg1 = (byte) arg1;
        i1 = 2;
        o1 = new byte[i1];
        i2 = 0;
        o2 = null;
        ((byte[]) o1)[i2] = (byte) i0;
        i0 = 1;
        ((byte[]) o1)[i0] = (byte) arg1;
        return o1;
    }

    /** create(Landroid/content/Context;Ljava/util/Map;)[B */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null;
        int i0 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i7 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.java.util.Map) arg2).entrySet();
                    i0 = ((api.java.util.Set) o0).isEmpty();
                    if (i0 != 0) { block = 16; continue; }
                case 1:
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator$PackageInfo.$allocate();
                    o1 = ((api.android.content.Context) arg1).getPackageName();
                    i2 = 127;
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$PackageInfo) o0).$init(i2, o1);
                    o1 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o1).$init();
                    arg2 = ((api.java.util.Map) arg2).entrySet();
                    arg2 = ((api.java.util.Set) arg2).iterator();
                    i3 = 0;
                    o3 = null;
                case 2:
                    i4 = ((api.java.util.Iterator) arg2).hasNext();
                    if (i4 == 0) { block = 13; continue; }
                case 3:
                    o3 = ((api.java.util.Iterator) arg2).next();
                    o3 = bridge.Runtime.cast(o3, api.java.util.Map$Entry.class);
                    o4 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.$allocate();
                    o5 = ((api.java.util.Map$Entry) o3).getKey();
                    o5 = bridge.Runtime.cast(o5, api.java.lang.Integer.class);
                    i5 = ((api.java.lang.Integer) o5).intValue();
                    o6 = ((api.android.content.Context) arg1).getResources();
                    o7 = ((api.java.util.Map$Entry) o3).getKey();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    i7 = ((api.java.lang.Integer) o7).intValue();
                    o6 = ((api.android.content.res.Resources) o6).getResourceName(i7);
                    o7 = ((api.java.util.Map$Entry) o3).getValue();
                    o7 = bridge.Runtime.cast(o7, api.java.lang.Integer.class);
                    i7 = ((api.java.lang.Integer) o7).intValue();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource) o4).$init(i5, o6, i7);
                    o5 = ((api.android.content.Context) arg1).getResources();
                    o3 = ((api.java.util.Map$Entry) o3).getKey();
                    o3 = bridge.Runtime.cast(o3, api.java.lang.Integer.class);
                    i3 = ((api.java.lang.Integer) o3).intValue();
                    o3 = ((api.android.content.res.Resources) o5).getResourceTypeName(i3);
                    o5 = "color";
                    i3 = ((api.java.lang.String) o3).$equals(o5);
                    if (i3 == 0) { block = 12; continue; }
                case 4:
                    i3 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$300(o4);
                    i5 = 1;
                    if (i3 != i5) { block = 6; continue; }
                case 5:
                    o3 = api.com.google.android.material.color.ColorResourcesTableCreator.ANDROID_PACKAGE_INFO;
                    block = 8; continue;
                case 6:
                    i3 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$300(o4);
                    if (i3 != i2) { block = 11; continue; }
                case 7:
                    o3 = o0;
                case 8:
                    i5 = ((api.java.util.Map) o1).containsKey(o3);
                    if (i5 != 0) { block = 10; continue; }
                case 9:
                    o5 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o5).$init();
                    ((api.java.util.Map) o1).put(o3, o5);
                case 10:
                    o3 = ((api.java.util.Map) o1).get(o3);
                    o3 = bridge.Runtime.cast(o3, api.java.util.List.class);
                    ((api.java.util.List) o3).add(o4);
                    o3 = o4;
                    block = 2; continue;
                case 11:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Not supported with unknown package id: ";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    i0 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$300(o4);
                    ((api.java.lang.StringBuilder) arg2).append(i0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 12:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    o0 = "Non color resource found: name=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$100(o4);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    o0 = ", typeId=";
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    i0 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$200(o4);
                    i0 = i0 & 255;
                    o0 = api.java.lang.Integer.toHexString(i0);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 13:
                    iA0 = api.com.google.android.material.color.ColorResourcesTableCreator$ColorResource.access$200(o3);
                    api.com.google.android.material.color.ColorResourcesTableCreator.typeIdColor = iA0;
                    if (iA0 == 0) { block = 15; continue; }
                case 14:
                    arg1 = api.java.io.ByteArrayOutputStream.$allocate();
                    ((api.java.io.ByteArrayOutputStream) arg1).$init();
                    arg2 = api.com.google.android.material.color.ColorResourcesTableCreator$ResTable.$allocate();
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) arg2).$init(o1);
                    ((api.com.google.android.material.color.ColorResourcesTableCreator$ResTable) arg2).writeTo(arg1);
                    arg1 = ((api.java.io.ByteArrayOutputStream) arg1).toByteArray();
                    return arg1;
                case 15:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "No color resources found for harmonization.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 16:
                    arg1 = api.java.lang.IllegalArgumentException.$allocate();
                    arg2 = "No color resources provided for harmonization.";
                    ((api.java.lang.IllegalArgumentException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** intToByteArray(I)[B */
    public static Object intToByteArray(int arg1) throws Throwable {
        Object o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        i0 = arg1 & 255;
        i0 = (byte) i0;
        i1 = arg1 >> 8;
        i1 = i1 & 255;
        i1 = (byte) i1;
        i2 = arg1 >> 16;
        i2 = i2 & 255;
        i2 = (byte) i2;
        arg1 = arg1 >> 24;
        arg1 = arg1 & 255;
        arg1 = (byte) arg1;
        i3 = 4;
        o3 = new byte[i3];
        i4 = 0;
        o4 = null;
        ((byte[]) o3)[i4] = (byte) i0;
        i0 = 1;
        ((byte[]) o3)[i0] = (byte) i1;
        i0 = 2;
        ((byte[]) o3)[i0] = (byte) i2;
        i0 = 3;
        ((byte[]) o3)[i0] = (byte) arg1;
        return o3;
    }

    /** shortToByteArray(S)[B */
    public static Object shortToByteArray(int arg1) throws Throwable {
        Object o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        i0 = arg1 & 255;
        i0 = (byte) i0;
        arg1 = arg1 >> 8;
        arg1 = arg1 & 255;
        arg1 = (byte) arg1;
        i1 = 2;
        o1 = new byte[i1];
        i2 = 0;
        o2 = null;
        ((byte[]) o1)[i2] = (byte) i0;
        i0 = 1;
        ((byte[]) o1)[i0] = (byte) arg1;
        return o1;
    }

    /** stringToByteArray(Ljava/lang/String;)[B */
    public static Object stringToByteArray(Object arg1) throws Throwable {
        Object o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.java.lang.String) arg1).toCharArray();
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i0 = i0 * 2;
                    i1 = i0 + 4;
                    o1 = new byte[i1];
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    i2 = (short) i2;
                    o2 = api.com.google.android.material.color.ColorResourcesTableCreator.shortToByteArray(i2);
                    i3 = 0;
                    o3 = null;
                    i4 = ((byte[]) o2)[i3];
                    ((byte[]) o1)[i3] = (byte) i4;
                    i4 = 1;
                    i2 = ((byte[]) o2)[i4];
                    ((byte[]) o1)[i4] = (byte) i2;
                    i2 = i3;
                case 1:
                    i5 = java.lang.reflect.Array.getLength(arg1);
                    if (i2 >= i5) { block = 3; continue; }
                case 2:
                    i5 = ((char[]) arg1)[i2];
                    o5 = api.com.google.android.material.color.ColorResourcesTableCreator.charToByteArray(i5);
                    i6 = i2 * 2;
                    i7 = i6 + 2;
                    i8 = ((byte[]) o5)[i3];
                    ((byte[]) o1)[i7] = (byte) i8;
                    i6 = i6 + 3;
                    i5 = ((byte[]) o5)[i4];
                    ((byte[]) o1)[i6] = (byte) i5;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    iA0 = i0 + 2;
                    ((byte[]) o1)[iA0] = (byte) i3;
                    i0 = i0 + 3;
                    ((byte[]) o1)[i0] = (byte) i3;
                    return o1;
            }
        }
    }

    /** stringToByteArrayUtf8(Ljava/lang/String;)[B */
    public static Object stringToByteArrayUtf8(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA0 = 0;
        o0 = "UTF-8";
        o0 = api.java.nio.charset.Charset.forName(o0);
        arg1 = ((api.java.lang.String) arg1).getBytes(o0);
        i0 = java.lang.reflect.Array.getLength(arg1);
        i0 = (byte) i0;
        i1 = java.lang.reflect.Array.getLength(arg1);
        i2 = i1 + 3;
        o2 = new byte[i2];
        i3 = 0;
        o3 = null;
        i4 = 2;
        api.java.lang.System.arraycopy(arg1, i3, o2, i4, i0);
        iA0 = 1;
        ((byte[]) o2)[iA0] = (byte) i0;
        ((byte[]) o2)[i3] = (byte) i0;
        i1 = i1 + i4;
        ((byte[]) o2)[i1] = (byte) i3;
        return o2;
    }
}
