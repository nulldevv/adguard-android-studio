package lowered.androidx.core.provider;

/** FontProvider.java (androidx.core.provider.FontProvider) */
public final class FontProvider {
    /** Ljava/util/Comparator; */
    public static Object sByteArrayComparator;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.core.provider.a.$allocate();
        ((api.androidx.core.provider.a) o0).$init();
        api.androidx.core.provider.FontProvider.sByteArrayComparator = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a([B[B)I */
    public static int a(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.core.provider.FontProvider.lambda$static$0(arg1, arg2);
        return iA0;
    }

    /** convertToByteArrayList([Landroid/content/pm/Signature;)Ljava/util/List; */
    public static Object convertToByteArrayList(Object arg1) throws Throwable {
        Object o0 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    i1 = java.lang.reflect.Array.getLength(arg1);
                    i2 = 0;
                    o2 = null;
                case 1:
                    if (i2 >= i1) { block = 3; continue; }
                case 2:
                    o3 = ((Object[]) arg1)[i2];
                    o3 = ((api.android.content.pm.Signature) o3).toByteArray();
                    ((api.java.util.List) o0).add(o3);
                    i2 = i2 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** equalsByteArrayList(Ljava/util/List;Ljava/util/List;)Z */
    public static int equalsByteArrayList(Object arg1, Object arg2) throws Throwable {
        Object o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.List) arg1).size();
                    i1 = ((api.java.util.List) arg2).size();
                    i2 = 0;
                    o2 = null;
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    return i2;
                case 2:
                    i0 = i2;
                case 3:
                    i1 = ((api.java.util.List) arg1).size();
                    if (i0 >= i1) { block = 7; continue; }
                case 4:
                    o1 = ((api.java.util.List) arg1).get(i0);
                    o1 = bridge.Runtime.cast(o1, byte[].class);
                    o3 = ((api.java.util.List) arg2).get(i0);
                    o3 = bridge.Runtime.cast(o3, byte[].class);
                    i1 = api.java.util.Arrays.$equals$4(o1, o3);
                    if (i1 != 0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 7:
                    iA0 = 1;
                    return iA0;
            }
        }
    }

    /** getCertificates(Landroidx/core/provider/FontRequest;Landroid/content/res/Resources;)Ljava/util/List; */
    public static Object getCertificates(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.FontRequest) arg1).getCertificates();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.core.provider.FontRequest) arg1).getCertificates();
                    return arg1;
                case 2:
                    iA0 = ((api.androidx.core.provider.FontRequest) arg1).getCertificatesArrayResId();
                    arg1 = api.androidx.core.content.res.FontResourcesParserCompat.readCerts(arg2, iA0);
                    return arg1;
            }
        }
    }

    /** getFontFamilyResult(Landroid/content/Context;Landroidx/core/provider/FontRequest;Landroid/os/CancellationSignal;)Landroidx/core/provider/FontsContractCompat$FontFamilyResult; */
    public static Object getFontFamilyResult(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.android.content.Context) arg1).getPackageManager();
                    o1 = ((api.android.content.Context) arg1).getResources();
                    o0 = api.androidx.core.provider.FontProvider.getProvider(o0, arg2, o1);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    iA0 = 1;
                    iA1 = 0;
                    arg2 = null;
                    arg1 = api.androidx.core.provider.FontsContractCompat$FontFamilyResult.create(iA0, arg2);
                    return arg1;
                case 2:
                    o0 = ((api.android.content.pm.ProviderInfo) o0).authority;
                    arg1 = api.androidx.core.provider.FontProvider.query(arg1, arg2, o0, arg3);
                    iA1 = 0;
                    arg2 = null;
                    arg1 = api.androidx.core.provider.FontsContractCompat$FontFamilyResult.create(iA1, arg1);
                    return arg1;
            }
        }
    }

    /** getProvider(Landroid/content/pm/PackageManager;Landroidx/core/provider/FontRequest;Landroid/content/res/Resources;)Landroid/content/pm/ProviderInfo; */
    public static Object getProvider(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i3 = 0, iA0 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.provider.FontRequest) arg2).getProviderAuthority();
                    i1 = 0;
                    o1 = null;
                    o2 = ((api.android.content.pm.PackageManager) arg1).resolveContentProvider(o0, i1);
                    if (o2 == null) { block = 9; continue; }
                case 1:
                    o3 = ((api.android.content.pm.ProviderInfo) o2).packageName;
                    o4 = ((api.androidx.core.provider.FontRequest) arg2).getProviderPackage();
                    i3 = ((api.java.lang.String) o3).$equals(o4);
                    if (i3 == 0) { block = 8; continue; }
                case 2:
                    o0 = ((api.android.content.pm.ProviderInfo) o2).packageName;
                    i3 = 64;
                    arg1 = ((api.android.content.pm.PackageManager) arg1).getPackageInfo(o0, i3);
                    arg1 = ((api.android.content.pm.PackageInfo) arg1).signatures;
                    arg1 = api.androidx.core.provider.FontProvider.convertToByteArrayList(arg1);
                    o0 = api.androidx.core.provider.FontProvider.sByteArrayComparator;
                    api.java.util.Collections.sort(arg1, o0);
                    arg2 = api.androidx.core.provider.FontProvider.getCertificates(arg2, arg3);
                case 3:
                    iA2 = ((api.java.util.List) arg2).size();
                    if (i1 >= iA2) { block = 7; continue; }
                case 4:
                    arg3 = api.java.util.ArrayList.$allocate();
                    o0 = ((api.java.util.List) arg2).get(i1);
                    o0 = bridge.Runtime.cast(o0, api.java.util.Collection.class);
                    ((api.java.util.ArrayList) arg3).$init(o0);
                    o0 = api.androidx.core.provider.FontProvider.sByteArrayComparator;
                    api.java.util.Collections.sort(arg3, o0);
                    iA2 = api.androidx.core.provider.FontProvider.equalsByteArrayList(arg1, arg3);
                    if (iA2 == 0) { block = 6; continue; }
                case 5:
                    return o2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    iA0 = 0;
                    arg1 = null;
                    return arg1;
                case 8:
                    arg1 = api.android.content.pm.PackageManager$NameNotFoundException.$allocate();
                    arg3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg3).$init();
                    o1 = "Found content provider ";
                    ((api.java.lang.StringBuilder) arg3).append(o1);
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    o0 = ", but package was not ";
                    ((api.java.lang.StringBuilder) arg3).append(o0);
                    arg2 = ((api.androidx.core.provider.FontRequest) arg2).getProviderPackage();
                    ((api.java.lang.StringBuilder) arg3).append(arg2);
                    arg2 = ((api.java.lang.StringBuilder) arg3).$toString();
                    ((api.android.content.pm.PackageManager$NameNotFoundException) arg1).$init(arg2);
                    throw (Throwable) arg1;
                case 9:
                    arg1 = api.android.content.pm.PackageManager$NameNotFoundException.$allocate();
                    arg2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) arg2).$init();
                    arg3 = "No package found for authority: ";
                    ((api.java.lang.StringBuilder) arg2).append(arg3);
                    ((api.java.lang.StringBuilder) arg2).append(o0);
                    arg2 = ((api.java.lang.StringBuilder) arg2).$toString();
                    ((api.android.content.pm.PackageManager$NameNotFoundException) arg1).$init(arg2);
                    throw (Throwable) arg1;
            }
        }
    }

    /** lambda$static$0([B[B)I */
    public static int lambda$static$0(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, iA0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = java.lang.reflect.Array.getLength(arg1);
                    i1 = java.lang.reflect.Array.getLength(arg2);
                    if (i0 == i1) { block = 2; continue; }
                case 1:
                    iA0 = java.lang.reflect.Array.getLength(arg1);
                    iA1 = java.lang.reflect.Array.getLength(arg2);
                    iA0 = iA0 - iA1;
                    return iA0;
                case 2:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 3:
                    i2 = java.lang.reflect.Array.getLength(arg1);
                    if (i1 >= i2) { block = 7; continue; }
                case 4:
                    i2 = ((byte[]) arg1)[i1];
                    i3 = ((byte[]) arg2)[i1];
                    if (i2 == i3) { block = 6; continue; }
                case 5:
                    i2 = i2 - i3;
                    return i2;
                case 6:
                    i1 = i1 + 1;
                    block = 3; continue;
                case 7:
                    return i0;
            }
        }
    }

    /** query(Landroid/content/Context;Landroidx/core/provider/FontRequest;Ljava/lang/String;Landroid/os/CancellationSignal;)[Landroidx/core/provider/FontsContractCompat$FontInfo; */
    public static Object query(Object arg1, Object arg2, Object arg3, Object arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null, o14 = null, o15 = null;
        int i0 = 0, i1 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0;
        long l4 = 0L;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = arg3;
                    o1 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o1).$init();
                    o2 = api.android.net.Uri$Builder.$allocate();
                    ((api.android.net.Uri$Builder) o2).$init();
                    o3 = "content";
                    o2 = ((api.android.net.Uri$Builder) o2).scheme(o3);
                    o2 = ((api.android.net.Uri$Builder) o2).authority(o0);
                    o2 = ((api.android.net.Uri$Builder) o2).build();
                    o4 = api.android.net.Uri$Builder.$allocate();
                    ((api.android.net.Uri$Builder) o4).$init();
                    o3 = ((api.android.net.Uri$Builder) o4).scheme(o3);
                    o0 = ((api.android.net.Uri$Builder) o3).authority(o0);
                    o3 = "file";
                    o0 = ((api.android.net.Uri$Builder) o0).appendPath(o3);
                    o0 = ((api.android.net.Uri$Builder) o0).build();
                    o3 = arg1;
                    o3 = api.androidx.core.provider.FontProvider$ContentQueryWrapper.make(o3, o2);
                    i11 = 0;
                    o11 = null;
                case 1:
                    try {
                        o4 = "_id";
                        o5 = "file_id";
                        o6 = "font_ttc_index";
                        o7 = "font_variation_settings";
                        o8 = "font_weight";
                        o9 = "font_italic";
                        o10 = "result_code";
                        o6 = new api.java.lang.String[] {(api.java.lang.String) o4, (api.java.lang.String) o5, (api.java.lang.String) o6, (api.java.lang.String) o7, (api.java.lang.String) o8, (api.java.lang.String) o9, (api.java.lang.String) o10};
                        o7 = "query = ?";
                        o4 = ((api.androidx.core.provider.FontRequest) arg2).getQuery();
                        o8 = new api.java.lang.String[] {(api.java.lang.String) o4};
                        i9 = 0;
                        o9 = null;
                        o4 = o3;
                        o5 = o2;
                        o10 = arg4;
                        o11 = ((api.androidx.core.provider.FontProvider$ContentQueryWrapper) o4).query(o5, o6, o7, o8, o9, o10);
                        if (o11 == null) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 2:
                    try {
                        i5 = ((api.android.database.Cursor) o11).getCount();
                        if (i5 <= 0) { block = 25; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 3:
                    try {
                        o1 = "result_code";
                        i1 = ((api.android.database.Cursor) o11).getColumnIndex(o1);
                        o5 = api.java.util.ArrayList.$allocate();
                        ((api.java.util.ArrayList) o5).$init();
                        o6 = "_id";
                        i6 = ((api.android.database.Cursor) o11).getColumnIndex(o6);
                        o7 = "file_id";
                        i7 = ((api.android.database.Cursor) o11).getColumnIndex(o7);
                        o8 = "font_ttc_index";
                        i8 = ((api.android.database.Cursor) o11).getColumnIndex(o8);
                        o9 = "font_weight";
                        i9 = ((api.android.database.Cursor) o11).getColumnIndex(o9);
                        o10 = "font_italic";
                        i10 = ((api.android.database.Cursor) o11).getColumnIndex(o10);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 4:
                    try {
                        i12 = ((api.android.database.Cursor) o11).moveToNext();
                        if (i12 == 0) { block = 24; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 5:
                    try {
                        i12 = -1;
                        if (i1 == i12) { block = 8; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 6:
                    try {
                        i13 = ((api.android.database.Cursor) o11).getInt(i1);
                        block = 9; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 7:
                    try {
                        o0 = caughtError;
                        block = 28; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 8:
                    try {
                        i13 = 0;
                        o13 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 9:
                    try {
                        if (i8 == i12) { block = 11; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 10:
                    try {
                        i14 = ((api.android.database.Cursor) o11).getInt(i8);
                        block = 12; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 11:
                    try {
                        i14 = 0;
                        o14 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 12:
                    try {
                        if (i7 != i12) { block = 14; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 13:
                    try {
                        arg2 = o5;
                        l4 = ((api.android.database.Cursor) o11).getLong(i6);
                        o4 = api.android.content.ContentUris.withAppendedId(o2, l4);
                        block = 15; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 14:
                    try {
                        arg2 = o5;
                        l4 = ((api.android.database.Cursor) o11).getLong(i7);
                        o4 = api.android.content.ContentUris.withAppendedId(o0, l4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 15:
                    try {
                        if (i9 == i12) { block = 17; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 16:
                    try {
                        i5 = ((api.android.database.Cursor) o11).getInt(i9);
                        block = 18; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 17:
                    try {
                        i5 = 400;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 18:
                    try {
                        if (i10 == i12) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 19:
                    try {
                        i12 = ((api.android.database.Cursor) o11).getInt(i10);
                        i15 = 1;
                        if (i12 != i15) { block = 21; continue; }
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 20:
                    try {
                        block = 22; continue;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 21:
                    try {
                        i15 = 0;
                        o15 = null;
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 22:
                    try {
                        o4 = api.androidx.core.provider.FontsContractCompat$FontInfo.create(o4, i14, i5, i15, i13);
                        o5 = arg2;
                        ((api.java.util.ArrayList) o5).add(o4);
                    } catch (Throwable error) {
                        caughtError = error;
                        block = 7; continue;
                    }
                case 23:
                    block = 4; continue;
                case 24:
                    o1 = o5;
                case 25:
                    if (o11 == null) { block = 27; continue; }
                case 26:
                    ((api.android.database.Cursor) o11).close();
                case 27:
                    ((api.androidx.core.provider.FontProvider$ContentQueryWrapper) o3).close();
                    i0 = 0;
                    o0 = null;
                    o0 = new api.androidx.core.provider.FontsContractCompat$FontInfo[i0];
                    o0 = ((api.java.util.ArrayList) o1).toArray(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.core.provider.FontsContractCompat$FontInfo[].class);
                    return o0;
                case 28:
                    if (o11 == null) { block = 30; continue; }
                case 29:
                    ((api.android.database.Cursor) o11).close();
                case 30:
                    ((api.androidx.core.provider.FontProvider$ContentQueryWrapper) o3).close();
                    throw (Throwable) o0;
            }
        }
    }
}
