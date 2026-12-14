package lowered.androidx.emoji2.text;

/** androidx.emoji2.text.SpannableBuilder */
public final class SpannableBuilder {
    /** Ljava/lang/Class; */
    public Object mWatcherClass;
    /** Ljava/util/List; */
    public Object mWatchers;

    /** <init>(Ljava/lang/Class;)V */
    public static void initialize(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        ((api.android.text.SpannableStringBuilder) self).$init();
        o0 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) o0).$init();
        ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers = o0;
        o0 = "watcherClass cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, o0);
        ((api.androidx.emoji2.text.SpannableBuilder) self).mWatcherClass = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/CharSequence;)V */
    public static void initialize$2(Object self, Object arg1, Object arg2) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$init(arg2);
        arg2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg2).$init();
        ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers = arg2;
        arg2 = "watcherClass cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, arg2);
        ((api.androidx.emoji2.text.SpannableBuilder) self).mWatcherClass = arg1;
        return;
    }

    /** <init>(Ljava/lang/Class;Ljava/lang/CharSequence;II)V */
    public static void initialize$3(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$init(arg2, arg3, arg4);
        arg2 = api.java.util.ArrayList.$allocate();
        ((api.java.util.ArrayList) arg2).$init();
        ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers = arg2;
        arg2 = "watcherClass cannot be null";
        api.androidx.core.util.Preconditions.checkNotNull(arg1, arg2);
        ((api.androidx.emoji2.text.SpannableBuilder) self).mWatcherClass = arg1;
        return;
    }

    /** blockWatchers()V */
    public static void blockWatchers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper.class);
                    ((api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper) o1).blockCalls();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** create(Ljava/lang/Class;Ljava/lang/CharSequence;)Landroidx/emoji2/text/SpannableBuilder; */
    public static Object create(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        o0 = api.androidx.emoji2.text.SpannableBuilder.$allocate();
        ((api.androidx.emoji2.text.SpannableBuilder) o0).$init(arg1, arg2);
        return o0;
    }

    /** fireWatchers()V */
    public static void fireWatchers(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    i2 = ((api.java.util.List) o2).size();
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    o2 = ((api.java.util.List) o2).get(i1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper.class);
                    i3 = ((api.android.text.SpannableStringBuilder) self).length();
                    i4 = ((api.android.text.SpannableStringBuilder) self).length();
                    ((api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper) o2).onTextChanged(self, i0, i3, i4);
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** getWatcherFor(Ljava/lang/Object;)Landroidx/emoji2/text/SpannableBuilder$WatcherWrapper; */
    public static Object getWatcherFor(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 5; continue; }
                case 2:
                    o1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper.class);
                    o2 = ((api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper) o1).mObject;
                    if (o2 != arg1) { block = 4; continue; }
                case 3:
                    return o1;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** isWatcher(Ljava/lang/Class;)Z */
    public static int isWatcher(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatcherClass;
                    if (o0 != arg1) { block = 2; continue; }
                case 1:
                    iA1 = 1;
                    block = 3; continue;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                case 3:
                    return iA1;
            }
        }
    }

    /** isWatcher(Ljava/lang/Object;)Z */
    public static int isWatcher$2(Object self, Object arg1) throws Throwable {
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 == null) { block = 3; continue; }
                case 1:
                    arg1 = ((api.java.lang.Object) arg1).$getClass();
                    iA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher(arg1);
                    if (iA1 == 0) { block = 3; continue; }
                case 2:
                    iA1 = 1;
                    block = 4; continue;
                case 3:
                    iA1 = 0;
                    arg1 = null;
                case 4:
                    return iA1;
            }
        }
    }

    /** unblockwatchers()V */
    public static void unblockwatchers(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    o1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    i1 = ((api.java.util.List) o1).size();
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    o1 = ((api.java.util.List) o1).get(i0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper.class);
                    ((api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper) o1).unblockCalls();
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** append(C)Landroid/text/Editable; */
    public static Object append(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).append(arg1);
        return oA1;
    }

    /** append(Ljava/lang/CharSequence;)Landroid/text/Editable; */
    public static Object append$2(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.SpannableBuilder) self).append(arg1);
        return arg1;
    }

    /** append(Ljava/lang/CharSequence;II)Landroid/text/Editable; */
    public static Object append$3(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.SpannableBuilder) self).append(arg1, arg2, arg3);
        return arg1;
    }

    /** append(C)Landroid/text/SpannableStringBuilder; */
    public static Object append$4(Object self, int arg1) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$parent$append(arg1);
        return self;
    }

    /** append(Ljava/lang/CharSequence;)Landroid/text/SpannableStringBuilder; */
    public static Object append$5(Object self, Object arg1) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$parent$append(arg1);
        return self;
    }

    /** append(Ljava/lang/CharSequence;II)Landroid/text/SpannableStringBuilder; */
    public static Object append$6(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$parent$append(arg1, arg2, arg3);
        return self;
    }

    /** append(Ljava/lang/CharSequence;Ljava/lang/Object;I)Landroid/text/SpannableStringBuilder; */
    public static Object append$7(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$parent$append(arg1, arg2, arg3);
        return self;
    }

    /** append(C)Ljava/lang/Appendable; */
    public static Object append$8(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).append(arg1);
        return oA1;
    }

    /** append(Ljava/lang/CharSequence;)Ljava/lang/Appendable; */
    public static Object append$9(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.SpannableBuilder) self).append(arg1);
        return arg1;
    }

    /** append(Ljava/lang/CharSequence;II)Ljava/lang/Appendable; */
    public static Object append$10(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        arg1 = ((api.androidx.emoji2.text.SpannableBuilder) self).append(arg1, arg2, arg3);
        return arg1;
    }

    /** beginBatchEdit()V */
    public static void beginBatchEdit(Object self) throws Throwable {
        ((api.androidx.emoji2.text.SpannableBuilder) self).blockWatchers();
        return;
    }

    /** delete(II)Landroid/text/Editable; */
    public static Object delete(Object self, int arg1, int arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).delete(arg1, arg2);
        return oA1;
    }

    /** delete(II)Landroid/text/SpannableStringBuilder; */
    public static Object delete$2(Object self, int arg1, int arg2) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$parent$delete(arg1, arg2);
        return self;
    }

    /** endBatchEdit()V */
    public static void endBatchEdit(Object self) throws Throwable {
        ((api.androidx.emoji2.text.SpannableBuilder) self).unblockwatchers();
        ((api.androidx.emoji2.text.SpannableBuilder) self).fireWatchers();
        return;
    }

    /** getSpanEnd(Ljava/lang/Object;)I */
    public static int getSpanEnd(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher$2(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.SpannableBuilder) self).getWatcherFor(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                case 3:
                    iA1 = ((api.android.text.SpannableStringBuilder) self).$parent$getSpanEnd(arg1);
                    return iA1;
            }
        }
    }

    /** getSpanFlags(Ljava/lang/Object;)I */
    public static int getSpanFlags(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher$2(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.SpannableBuilder) self).getWatcherFor(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                case 3:
                    iA1 = ((api.android.text.SpannableStringBuilder) self).$parent$getSpanFlags(arg1);
                    return iA1;
            }
        }
    }

    /** getSpanStart(Ljava/lang/Object;)I */
    public static int getSpanStart(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher$2(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.SpannableBuilder) self).getWatcherFor(arg1);
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    arg1 = o0;
                case 3:
                    iA1 = ((api.android.text.SpannableStringBuilder) self).$parent$getSpanStart(arg1);
                    return iA1;
            }
        }
    }

    /** getSpans(IILjava/lang/Class;)[Ljava/lang/Object; */
    public static Object getSpans(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object o0 = null, oA1 = null, oA2 = null;
        int i0 = 0, iA3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher(arg3);
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    o0 = api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper.class;
                    oA1 = ((api.android.text.SpannableStringBuilder) self).$parent$getSpans(arg1, arg2, o0);
                    oA1 = bridge.Runtime.cast(oA1, api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper[].class);
                    arg2 = java.lang.reflect.Array.getLength(oA1);
                    oA2 = api.java.lang.reflect.Array.newInstance(arg3, arg2);
                    oA2 = bridge.Runtime.cast(oA2, api.java.lang.Object[].class);
                    iA3 = 0;
                    arg3 = null;
                case 2:
                    i0 = java.lang.reflect.Array.getLength(oA1);
                    if (iA3 >= i0) { block = 4; continue; }
                case 3:
                    o0 = ((Object[]) oA1)[iA3];
                    o0 = ((api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper) o0).mObject;
                    ((Object[]) oA2)[iA3] = o0;
                    iA3 = iA3 + 1;
                    block = 2; continue;
                case 4:
                    return oA2;
                case 5:
                    oA1 = ((api.android.text.SpannableStringBuilder) self).$parent$getSpans(arg1, arg2, arg3);
                    return oA1;
            }
        }
    }

    /** insert(ILjava/lang/CharSequence;)Landroid/text/Editable; */
    public static Object insert(Object self, int arg1, Object arg2) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).insert(arg1, arg2);
        return oA1;
    }

    /** insert(ILjava/lang/CharSequence;II)Landroid/text/Editable; */
    public static Object insert$2(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).insert(arg1, arg2, arg3, arg4);
        return oA1;
    }

    /** insert(ILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder; */
    public static Object insert$3(Object self, int arg1, Object arg2) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$parent$insert(arg1, arg2);
        return self;
    }

    /** insert(ILjava/lang/CharSequence;II)Landroid/text/SpannableStringBuilder; */
    public static Object insert$4(Object self, int arg1, Object arg2, int arg3, int arg4) throws Throwable {
        ((api.android.text.SpannableStringBuilder) self).$parent$insert(arg1, arg2, arg3, arg4);
        return self;
    }

    /** nextSpanTransition(IILjava/lang/Class;)I */
    public static int nextSpanTransition(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg3 == null) { block = 2; continue; }
                case 1:
                    i0 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher(arg3);
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    arg3 = api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper.class;
                case 3:
                    arg1 = ((api.android.text.SpannableStringBuilder) self).$parent$nextSpanTransition(arg1, arg2, arg3);
                    return arg1;
            }
        }
    }

    /** removeSpan(Ljava/lang/Object;)V */
    public static void removeSpan(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher$2(arg1);
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.emoji2.text.SpannableBuilder) self).getWatcherFor(arg1);
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    arg1 = o0;
                    block = 4; continue;
                case 3:
                    i0 = 0;
                    o0 = null;
                case 4:
                    ((api.android.text.SpannableStringBuilder) self).$parent$removeSpan(arg1);
                    if (o0 == null) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    ((api.java.util.List) arg1).remove(o0);
                case 6:
                    return;
            }
        }
    }

    /** replace(IILjava/lang/CharSequence;)Landroid/text/Editable; */
    public static Object replace(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).replace(arg1, arg2, arg3);
        return oA1;
    }

    /** replace(IILjava/lang/CharSequence;II)Landroid/text/Editable; */
    public static Object replace$2(Object self, int arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        Object oA1 = null;
        oA1 = ((api.androidx.emoji2.text.SpannableBuilder) self).replace(arg1, arg2, arg3, arg4, arg5);
        return oA1;
    }

    /** replace(IILjava/lang/CharSequence;)Landroid/text/SpannableStringBuilder; */
    public static Object replace$3(Object self, int arg1, int arg2, Object arg3) throws Throwable {
        ((api.androidx.emoji2.text.SpannableBuilder) self).blockWatchers();
        ((api.android.text.SpannableStringBuilder) self).$parent$replace(arg1, arg2, arg3);
        ((api.androidx.emoji2.text.SpannableBuilder) self).unblockwatchers();
        return self;
    }

    /** replace(IILjava/lang/CharSequence;II)Landroid/text/SpannableStringBuilder; */
    public static Object replace$4(Object self, int arg1, int arg2, Object arg3, int arg4, int arg5) throws Throwable {
        ((api.androidx.emoji2.text.SpannableBuilder) self).blockWatchers();
        ((api.android.text.SpannableStringBuilder) self).$parent$replace(arg1, arg2, arg3, arg4, arg5);
        ((api.androidx.emoji2.text.SpannableBuilder) self).unblockwatchers();
        return self;
    }

    /** setSpan(Ljava/lang/Object;III)V */
    public static void setSpan(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.emoji2.text.SpannableBuilder) self).isWatcher$2(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper.$allocate();
                    ((api.androidx.emoji2.text.SpannableBuilder$WatcherWrapper) o0).$init(arg1);
                    arg1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatchers;
                    ((api.java.util.List) arg1).add(o0);
                    arg1 = o0;
                case 2:
                    ((api.android.text.SpannableStringBuilder) self).$parent$setSpan(arg1, arg2, arg3, arg4);
                    return;
            }
        }
    }

    /** subSequence(II)Ljava/lang/CharSequence; */
    public static Object subSequence(Object self, int arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.androidx.emoji2.text.SpannableBuilder.$allocate();
        o1 = ((api.androidx.emoji2.text.SpannableBuilder) self).mWatcherClass;
        ((api.androidx.emoji2.text.SpannableBuilder) o0).$init(o1, self, arg1, arg2);
        return o0;
    }
}
