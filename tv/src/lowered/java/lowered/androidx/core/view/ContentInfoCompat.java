package lowered.androidx.core.view;

/** ContentInfoCompat.java (androidx.core.view.ContentInfoCompat) */
public final class ContentInfoCompat {
    public static final int FLAG_CONVERT_TO_PLAIN_TEXT = 1;
    public static final int SOURCE_APP = 0;
    public static final int SOURCE_AUTOFILL = 4;
    public static final int SOURCE_CLIPBOARD = 1;
    public static final int SOURCE_DRAG_AND_DROP = 3;
    public static final int SOURCE_INPUT_METHOD = 2;
    public static final int SOURCE_PROCESS_TEXT = 5;
    /** Landroidx/core/view/ContentInfoCompat$Compat; */
    public Object mCompat;

    /** <init>(Landroidx/core/view/ContentInfoCompat$Compat;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        ((api.java.lang.Object) self).$init();
        ((api.androidx.core.view.ContentInfoCompat) self).mCompat = arg1;
        return;
    }

    /** buildClipData(Landroid/content/ClipDescription;Ljava/util/List;)Landroid/content/ClipData; */
    public static Object buildClipData(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.android.content.ClipData.$allocate();
                    o1 = api.android.content.ClipDescription.$allocate();
                    ((api.android.content.ClipDescription) o1).$init(arg1);
                    iA0 = 0;
                    arg1 = null;
                    arg1 = ((api.java.util.List) arg2).get(iA0);
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ClipData$Item.class);
                    ((api.android.content.ClipData) o0).$init(o1, arg1);
                    iA0 = 1;
                case 1:
                    i1 = ((api.java.util.List) arg2).size();
                    if (iA0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.List) arg2).get(iA0);
                    o1 = bridge.Runtime.cast(o1, api.android.content.ClipData$Item.class);
                    ((api.android.content.ClipData) o0).addItem(o1);
                    iA0 = iA0 + 1;
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** flagsToString(I)Ljava/lang/String; */
    public static Object flagsToString(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = arg1 & 1;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    oA0 = "FLAG_CONVERT_TO_PLAIN_TEXT";
                    return oA0;
                case 2:
                    oA0 = api.java.lang.String.valueOf$2(arg1);
                    return oA0;
            }
        }
    }

    /** partition(Landroid/content/ClipData;Landroidx/core/util/Predicate;)Landroid/util/Pair; */
    public static Object partition(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = 0;
                    o1 = null;
                    o2 = o0;
                    o3 = o2;
                case 1:
                    i4 = ((api.android.content.ClipData) arg1).getItemCount();
                    if (i1 >= i4) { block = 10; continue; }
                case 2:
                    o4 = ((api.android.content.ClipData) arg1).getItemAt(i1);
                    i5 = ((api.androidx.core.util.Predicate) arg2).test(o4);
                    if (i5 == 0) { block = 6; continue; }
                case 3:
                    if (o2 != null) { block = 5; continue; }
                case 4:
                    o2 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o2).$init();
                case 5:
                    ((api.java.util.ArrayList) o2).add(o4);
                    block = 9; continue;
                case 6:
                    if (o3 != null) { block = 8; continue; }
                case 7:
                    o3 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o3).$init();
                case 8:
                    ((api.java.util.ArrayList) o3).add(o4);
                case 9:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 10:
                    if (o2 != null) { block = 12; continue; }
                case 11:
                    arg1 = api.android.util.Pair.create(o0, arg1);
                    return arg1;
                case 12:
                    if (o3 != null) { block = 14; continue; }
                case 13:
                    arg1 = api.android.util.Pair.create(arg1, o0);
                    return arg1;
                case 14:
                    arg2 = ((api.android.content.ClipData) arg1).getDescription();
                    arg2 = api.androidx.core.view.ContentInfoCompat.buildClipData(arg2, o2);
                    arg1 = ((api.android.content.ClipData) arg1).getDescription();
                    arg1 = api.androidx.core.view.ContentInfoCompat.buildClipData(arg1, o3);
                    arg1 = api.android.util.Pair.create(arg2, arg1);
                    return arg1;
            }
        }
    }

    /** partition(Landroid/view/ContentInfo;Ljava/util/function/Predicate;)Landroid/util/Pair; */
    public static Object partition$2(Object arg1, Object arg2) throws Throwable {
        arg1 = api.androidx.core.view.ContentInfoCompat$Api31Impl.partition(arg1, arg2);
        return arg1;
    }

    /** sourceToString(I)Ljava/lang/String; */
    public static Object sourceToString(int arg1) throws Throwable {
        Object oA0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == 0) { block = 12; continue; }
                case 1:
                    i0 = 1;
                    if (arg1 == i0) { block = 11; continue; }
                case 2:
                    i0 = 2;
                    if (arg1 == i0) { block = 10; continue; }
                case 3:
                    i0 = 3;
                    if (arg1 == i0) { block = 9; continue; }
                case 4:
                    i0 = 4;
                    if (arg1 == i0) { block = 8; continue; }
                case 5:
                    i0 = 5;
                    if (arg1 == i0) { block = 7; continue; }
                case 6:
                    oA0 = api.java.lang.String.valueOf$2(arg1);
                    return oA0;
                case 7:
                    oA0 = "SOURCE_PROCESS_TEXT";
                    return oA0;
                case 8:
                    oA0 = "SOURCE_AUTOFILL";
                    return oA0;
                case 9:
                    oA0 = "SOURCE_DRAG_AND_DROP";
                    return oA0;
                case 10:
                    oA0 = "SOURCE_INPUT_METHOD";
                    return oA0;
                case 11:
                    oA0 = "SOURCE_CLIPBOARD";
                    return oA0;
                case 12:
                    oA0 = "SOURCE_APP";
                    return oA0;
            }
        }
    }

    /** toContentInfoCompat(Landroid/view/ContentInfo;)Landroidx/core/view/ContentInfoCompat; */
    public static Object toContentInfoCompat(Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.core.view.ContentInfoCompat.$allocate();
        o1 = api.androidx.core.view.ContentInfoCompat$Compat31Impl.$allocate();
        ((api.androidx.core.view.ContentInfoCompat$Compat31Impl) o1).$init(arg1);
        ((api.androidx.core.view.ContentInfoCompat) o0).$init(o1);
        return o0;
    }

    /** getClip()Landroid/content/ClipData; */
    public static Object getClip(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
        o0 = ((api.androidx.core.view.ContentInfoCompat$Compat) o0).getClip();
        return o0;
    }

    /** getExtras()Landroid/os/Bundle; */
    public static Object getExtras(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
        o0 = ((api.androidx.core.view.ContentInfoCompat$Compat) o0).getExtras();
        return o0;
    }

    /** getFlags()I */
    public static int getFlags(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
        i0 = ((api.androidx.core.view.ContentInfoCompat$Compat) o0).getFlags();
        return i0;
    }

    /** getLinkUri()Landroid/net/Uri; */
    public static Object getLinkUri(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
        o0 = ((api.androidx.core.view.ContentInfoCompat$Compat) o0).getLinkUri();
        return o0;
    }

    /** getSource()I */
    public static int getSource(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
        i0 = ((api.androidx.core.view.ContentInfoCompat$Compat) o0).getSource();
        return i0;
    }

    /** partition(Landroidx/core/util/Predicate;)Landroid/util/Pair; */
    public static Object partition$3(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null;
        int i1 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
                    o0 = ((api.androidx.core.view.ContentInfoCompat$Compat) o0).getClip();
                    i1 = ((api.android.content.ClipData) o0).getItemCount();
                    i2 = 1;
                    i3 = 0;
                    o3 = null;
                    if (i1 != i2) { block = 8; continue; }
                case 1:
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.android.content.ClipData) o0).getItemAt(i1);
                    iA1 = ((api.androidx.core.util.Predicate) arg1).test(o0);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    o0 = self;
                    block = 4; continue;
                case 3:
                    o0 = o3;
                case 4:
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    block = 7; continue;
                case 6:
                    o3 = self;
                case 7:
                    arg1 = api.android.util.Pair.create(o0, o3);
                    return arg1;
                case 8:
                    arg1 = api.androidx.core.view.ContentInfoCompat.partition(o0, arg1);
                    o0 = ((api.android.util.Pair) arg1).first;
                    if (o0 != null) { block = 10; continue; }
                case 9:
                    arg1 = api.android.util.Pair.create(o3, self);
                    return arg1;
                case 10:
                    o0 = ((api.android.util.Pair) arg1).second;
                    if (o0 != null) { block = 12; continue; }
                case 11:
                    arg1 = api.android.util.Pair.create(self, o3);
                    return arg1;
                case 12:
                    o0 = api.androidx.core.view.ContentInfoCompat$Builder.$allocate();
                    ((api.androidx.core.view.ContentInfoCompat$Builder) o0).$init(self);
                    o1 = ((api.android.util.Pair) arg1).first;
                    o1 = bridge.Runtime.cast(o1, api.android.content.ClipData.class);
                    o0 = ((api.androidx.core.view.ContentInfoCompat$Builder) o0).setClip(o1);
                    o0 = ((api.androidx.core.view.ContentInfoCompat$Builder) o0).build();
                    o1 = api.androidx.core.view.ContentInfoCompat$Builder.$allocate();
                    ((api.androidx.core.view.ContentInfoCompat$Builder) o1).$init(self);
                    arg1 = ((api.android.util.Pair) arg1).second;
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.ClipData.class);
                    arg1 = ((api.androidx.core.view.ContentInfoCompat$Builder) o1).setClip(arg1);
                    arg1 = ((api.androidx.core.view.ContentInfoCompat$Builder) arg1).build();
                    arg1 = api.android.util.Pair.create(o0, arg1);
                    return arg1;
            }
        }
    }

    /** toContentInfo()Landroid/view/ContentInfo; */
    public static Object toContentInfo(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
        o0 = ((api.androidx.core.view.ContentInfoCompat$Compat) o0).getWrapped();
        api.java.util.Objects.requireNonNull(o0);
        o0 = api.androidx.core.view.a.a(o0);
        return o0;
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.core.view.ContentInfoCompat) self).mCompat;
        o0 = ((api.java.lang.Object) o0).$toString();
        return o0;
    }
}
