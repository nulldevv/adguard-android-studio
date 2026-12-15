package lowered.androidx.window.embedding;

/** EmbeddingAdapter.kt (androidx.window.embedding.EmbeddingAdapter) */
public final class EmbeddingAdapter {

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        ((api.java.lang.Object) self).$init();
        return;
    }

    /** a(Landroidx/window/embedding/EmbeddingAdapter;Ljava/util/Set;Landroid/util/Pair;)Z */
    public static int a(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.window.embedding.EmbeddingAdapter.translateActivityPairPredicates$lambda$u002d1(arg1, arg2, arg3);
        return iA0;
    }

    /** b(Ljava/util/Set;Landroid/app/Activity;)Z */
    public static int b(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.window.embedding.EmbeddingAdapter.translateActivityPredicates$lambda$u002d6(arg1, arg2);
        return iA0;
    }

    /** c(Ljava/util/Set;Landroid/content/Intent;)Z */
    public static int c(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.window.embedding.EmbeddingAdapter.translateIntentPredicates$lambda$u002d8(arg1, arg2);
        return iA0;
    }

    /** component1(Landroid/util/Pair;)Ljava/lang/Object; */
    public static Object component1(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.android.util.Pair) arg1).first;
        return arg1;
    }

    /** component2(Landroid/util/Pair;)Ljava/lang/Object; */
    public static Object component2(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = "<this>";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        arg1 = ((api.android.util.Pair) arg1).second;
        return arg1;
    }

    /** d(Landroidx/window/embedding/EmbeddingAdapter;Ljava/util/Set;Landroid/util/Pair;)Z */
    public static int d(Object arg1, Object arg2, Object arg3) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.window.embedding.EmbeddingAdapter.translateActivityIntentPredicates$lambda$u002d3(arg1, arg2, arg3);
        return iA0;
    }

    /** e(Landroidx/window/embedding/SplitRule;Landroid/view/WindowMetrics;)Z */
    public static int e(Object arg1, Object arg2) throws Throwable {
        int iA0 = 0;
        iA0 = api.androidx.window.embedding.EmbeddingAdapter.translateParentMetricsPredicate$lambda$u002d4(arg1, arg2);
        return iA0;
    }

    /** translate(Landroidx/window/extensions/embedding/SplitInfo;)Landroidx/window/embedding/SplitInfo; */
    public static Object translate(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0, iA1 = 0;
        Throwable caughtError = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.window.extensions.embedding.SplitInfo) arg1).getPrimaryActivityStack();
                    o1 = "splitInfo.primaryActivityStack";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o1);
                    i1 = 0;
                    o1 = null;
                case 1:
                    try {
                        i2 = ((api.androidx.window.extensions.embedding.ActivityStack) o0).isEmpty();
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 3; continue;
                    }
                case 2:
                    block = 4; continue;
                case 3:
                    i2 = i1;
                case 4:
                    o3 = api.androidx.window.embedding.ActivityStack.$allocate();
                    o0 = ((api.androidx.window.extensions.embedding.ActivityStack) o0).getActivities();
                    o4 = "primaryActivityStack.activities";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    ((api.androidx.window.embedding.ActivityStack) o3).$init(o0, i2);
                    o0 = ((api.androidx.window.extensions.embedding.SplitInfo) arg1).getSecondaryActivityStack();
                    o2 = "splitInfo.secondaryActivityStack";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o2);
                case 5:
                    try {
                        i1 = ((api.androidx.window.extensions.embedding.ActivityStack) o0).isEmpty();
                    } catch (caught.api.java.lang.NoSuchMethodError error) {
                        caughtError = error;
                        block = 6; continue;
                    }
                case 6:
                    o2 = api.androidx.window.embedding.ActivityStack.$allocate();
                    o0 = ((api.androidx.window.extensions.embedding.ActivityStack) o0).getActivities();
                    o4 = "secondaryActivityStack.activities";
                    api.kotlin.jvm.internal.Intrinsics.e(o0, o4);
                    ((api.androidx.window.embedding.ActivityStack) o2).$init(o0, i1);
                    o0 = api.androidx.window.embedding.SplitInfo.$allocate();
                    iA1 = Float.floatToRawIntBits(((api.androidx.window.extensions.embedding.SplitInfo) arg1).getSplitRatio());
                    ((api.androidx.window.embedding.SplitInfo) o0).$init(o3, o2, Float.intBitsToFloat(iA1));
                    return o0;
            }
        }
    }

    /** translateActivityIntentPredicates$lambda-3(Landroidx/window/embedding/EmbeddingAdapter;Ljava/util/Set;Landroid/util/Pair;)Z */
    public static int translateActivityIntentPredicates$lambda$u002d3(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$splitPairFilters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "(first, second)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, o0);
                    o0 = ((api.androidx.window.embedding.EmbeddingAdapter) arg1).component1(arg3);
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    arg1 = ((api.androidx.window.embedding.EmbeddingAdapter) arg1).component2(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.android.content.Intent.class);
                    iA2 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (iA2 == 0) { block = 3; continue; }
                case 1:
                    iA2 = ((api.java.util.Collection) arg2).isEmpty();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    iA2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA2 == 0) { block = 7; continue; }
                case 5:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.window.embedding.SplitPairFilter.class);
                    iA2 = ((api.androidx.window.embedding.SplitPairFilter) arg3).matchesActivityIntentPair(o0, arg1);
                    if (iA2 == 0) { block = 4; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** translateActivityPairPredicates$lambda-1(Landroidx/window/embedding/EmbeddingAdapter;Ljava/util/Set;Landroid/util/Pair;)Z */
    public static int translateActivityPairPredicates$lambda$u002d1(Object arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "this$0";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    o0 = "$splitPairFilters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg2, o0);
                    o0 = "(first, second)";
                    api.kotlin.jvm.internal.Intrinsics.e(arg3, o0);
                    o0 = ((api.androidx.window.embedding.EmbeddingAdapter) arg1).component1(arg3);
                    o0 = bridge.Runtime.cast(o0, api.android.app.Activity.class);
                    arg1 = ((api.androidx.window.embedding.EmbeddingAdapter) arg1).component2(arg3);
                    arg1 = bridge.Runtime.cast(arg1, api.android.app.Activity.class);
                    iA2 = (arg2 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (iA2 == 0) { block = 3; continue; }
                case 1:
                    iA2 = ((api.java.util.Collection) arg2).isEmpty();
                    if (iA2 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg2 = ((api.java.lang.Iterable) arg2).iterator();
                case 4:
                    iA2 = ((api.java.util.Iterator) arg2).hasNext();
                    if (iA2 == 0) { block = 7; continue; }
                case 5:
                    arg3 = ((api.java.util.Iterator) arg2).next();
                    arg3 = bridge.Runtime.cast(arg3, api.androidx.window.embedding.SplitPairFilter.class);
                    iA2 = ((api.androidx.window.embedding.SplitPairFilter) arg3).matchesActivityPair(o0, arg1);
                    if (iA2 == 0) { block = 4; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** translateActivityPredicates$lambda-6(Ljava/util/Set;Landroid/app/Activity;)Z */
    public static int translateActivityPredicates$lambda$u002d6(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$activityFilters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.embedding.ActivityFilter.class);
                    o2 = "activity";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o2);
                    i0 = ((api.androidx.window.embedding.ActivityFilter) o0).matchesActivity(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** translateIntentPredicates$lambda-8(Ljava/util/Set;Landroid/content/Intent;)Z */
    public static int translateIntentPredicates$lambda$u002d8(Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "$activityFilters";
                    api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
                    i0 = (arg1 instanceof api.java.util.Collection ? 1 : 0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.java.util.Collection) arg1).isEmpty();
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    block = 7; continue;
                case 3:
                    arg1 = ((api.java.lang.Iterable) arg1).iterator();
                case 4:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 7; continue; }
                case 5:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o0 = bridge.Runtime.cast(o0, api.androidx.window.embedding.ActivityFilter.class);
                    o2 = "intent";
                    api.kotlin.jvm.internal.Intrinsics.e(arg2, o2);
                    i0 = ((api.androidx.window.embedding.ActivityFilter) o0).matchesIntent(arg2);
                    if (i0 == 0) { block = 4; continue; }
                case 6:
                    i1 = 1;
                case 7:
                    return i1;
            }
        }
    }

    /** translateParentMetricsPredicate$lambda-4(Landroidx/window/embedding/SplitRule;Landroid/view/WindowMetrics;)Z */
    public static int translateParentMetricsPredicate$lambda$u002d4(Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int iA0 = 0;
        o0 = "$splitRule";
        api.kotlin.jvm.internal.Intrinsics.f(arg1, o0);
        o0 = "windowMetrics";
        api.kotlin.jvm.internal.Intrinsics.e(arg2, o0);
        iA0 = ((api.androidx.window.embedding.SplitRule) arg1).checkParentMetrics(arg2);
        return iA0;
    }

    /** translate(Ljava/util/List;)Ljava/util/List; */
    public static Object translate2(Object self, Object splitInfoList) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "splitInfoList";
                    api.kotlin.jvm.internal.Intrinsics.f(splitInfoList, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(splitInfoList, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    splitInfoList = ((api.java.lang.Iterable) splitInfoList).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) splitInfoList).hasNext();
                    if (i1 == 0) { block = 3; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) splitInfoList).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.extensions.embedding.SplitInfo.class);
                    o1 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translate(o1);
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 3:
                    return o0;
            }
        }
    }

    /** translate(Ljava/util/Set;)Ljava/util/Set; */
    public static Object translate3(Object self, Object rules) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = "rules";
                    api.kotlin.jvm.internal.Intrinsics.f(rules, o0);
                    o0 = api.java.util.ArrayList.$allocate();
                    i1 = 10;
                    i1 = api.n6.q.x(rules, i1);
                    ((api.java.util.ArrayList) o0).$init(i1);
                    rules = ((api.java.lang.Iterable) rules).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) rules).hasNext();
                    if (i1 == 0) { block = 10; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) rules).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.embedding.EmbeddingRule.class);
                    i2 = (o1 instanceof api.androidx.window.embedding.SplitPairRule ? 1 : 0);
                    if (i2 == 0) { block = 4; continue; }
                case 3:
                    o2 = api.androidx.window.extensions.embedding.SplitPairRule$Builder.$allocate();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.window.embedding.SplitPairRule.class);
                    o4 = ((api.androidx.window.embedding.SplitPairRule) o3).getFilters();
                    o4 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateActivityPairPredicates(o4);
                    o5 = ((api.androidx.window.embedding.SplitPairRule) o3).getFilters();
                    o5 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateActivityIntentPredicates(o5);
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.embedding.SplitRule.class);
                    o1 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateParentMetricsPredicate(o1);
                    ((api.androidx.window.extensions.embedding.SplitPairRule$Builder) o2).$init(o4, o5, o1);
                    i1 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) o3).getSplitRatio());
                    o1 = ((api.androidx.window.extensions.embedding.SplitPairRule$Builder) o2).setSplitRatio(Float.intBitsToFloat(i1));
                    i2 = ((api.androidx.window.embedding.SplitRule) o3).getLayoutDirection();
                    o1 = ((api.androidx.window.extensions.embedding.SplitPairRule$Builder) o1).setLayoutDirection(i2);
                    i2 = ((api.androidx.window.embedding.SplitPairRule) o3).getFinishPrimaryWithSecondary();
                    o1 = ((api.androidx.window.extensions.embedding.SplitPairRule$Builder) o1).setShouldFinishPrimaryWithSecondary(i2);
                    i2 = ((api.androidx.window.embedding.SplitPairRule) o3).getFinishSecondaryWithPrimary();
                    o1 = ((api.androidx.window.extensions.embedding.SplitPairRule$Builder) o1).setShouldFinishSecondaryWithPrimary(i2);
                    i2 = ((api.androidx.window.embedding.SplitPairRule) o3).getClearTop();
                    o1 = ((api.androidx.window.extensions.embedding.SplitPairRule$Builder) o1).setShouldClearTop(i2);
                    o1 = ((api.androidx.window.extensions.embedding.SplitPairRule$Builder) o1).build();
                    o2 = "SplitPairRuleBuilder(\n  \u2026                 .build()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.extensions.embedding.EmbeddingRule.class);
                    block = 8; continue;
                case 4:
                    i2 = (o1 instanceof api.androidx.window.embedding.SplitPlaceholderRule ? 1 : 0);
                    if (i2 == 0) { block = 6; continue; }
                case 5:
                    o2 = api.androidx.window.extensions.embedding.SplitPlaceholderRule$Builder.$allocate();
                    o3 = o1;
                    o3 = bridge.Runtime.cast(o3, api.androidx.window.embedding.SplitPlaceholderRule.class);
                    o4 = ((api.androidx.window.embedding.SplitPlaceholderRule) o3).getPlaceholderIntent();
                    o5 = ((api.androidx.window.embedding.SplitPlaceholderRule) o3).getFilters();
                    o5 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateActivityPredicates(o5);
                    o6 = ((api.androidx.window.embedding.SplitPlaceholderRule) o3).getFilters();
                    o6 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateIntentPredicates(o6);
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.embedding.SplitRule.class);
                    o1 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateParentMetricsPredicate(o1);
                    ((api.androidx.window.extensions.embedding.SplitPlaceholderRule$Builder) o2).$init(o4, o5, o6, o1);
                    i1 = Float.floatToRawIntBits(((api.androidx.window.embedding.SplitRule) o3).getSplitRatio());
                    o1 = ((api.androidx.window.extensions.embedding.SplitPlaceholderRule$Builder) o2).setSplitRatio(Float.intBitsToFloat(i1));
                    i2 = ((api.androidx.window.embedding.SplitRule) o3).getLayoutDirection();
                    o1 = ((api.androidx.window.extensions.embedding.SplitPlaceholderRule$Builder) o1).setLayoutDirection(i2);
                    o1 = ((api.androidx.window.extensions.embedding.SplitPlaceholderRule$Builder) o1).build();
                    o2 = "SplitPlaceholderRuleBuil\u2026                 .build()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.extensions.embedding.EmbeddingRule.class);
                    block = 8; continue;
                case 6:
                    i2 = (o1 instanceof api.androidx.window.embedding.ActivityRule ? 1 : 0);
                    if (i2 == 0) { block = 9; continue; }
                case 7:
                    o2 = api.androidx.window.extensions.embedding.ActivityRule$Builder.$allocate();
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.embedding.ActivityRule.class);
                    o3 = ((api.androidx.window.embedding.ActivityRule) o1).getFilters();
                    o3 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateActivityPredicates(o3);
                    o4 = ((api.androidx.window.embedding.ActivityRule) o1).getFilters();
                    o4 = ((api.androidx.window.embedding.EmbeddingAdapter) self).translateIntentPredicates(o4);
                    ((api.androidx.window.extensions.embedding.ActivityRule$Builder) o2).$init(o3, o4);
                    i1 = ((api.androidx.window.embedding.ActivityRule) o1).getAlwaysExpand();
                    o1 = ((api.androidx.window.extensions.embedding.ActivityRule$Builder) o2).setShouldAlwaysExpand(i1);
                    o1 = ((api.androidx.window.extensions.embedding.ActivityRule$Builder) o1).build();
                    o2 = "ActivityRuleBuilder(\n   \u2026                 .build()";
                    api.kotlin.jvm.internal.Intrinsics.e(o1, o2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.window.extensions.embedding.EmbeddingRule.class);
                case 8:
                    ((api.java.util.Collection) o0).add(o1);
                    block = 1; continue;
                case 9:
                    rules = api.java.lang.IllegalArgumentException.$allocate();
                    o0 = "Unsupported rule type";
                    ((api.java.lang.IllegalArgumentException) rules).$init(o0);
                    throw (Throwable) rules;
                case 10:
                    rules = api.n6.q.d1(o0);
                    return rules;
            }
        }
    }

    /** translateActivityIntentPredicates(Ljava/util/Set;)Ljava/util/function/Predicate; */
    public static Object translateActivityIntentPredicates(Object self, Object splitPairFilters) throws Throwable {
        Object o0 = null;
        o0 = "splitPairFilters";
        api.kotlin.jvm.internal.Intrinsics.f(splitPairFilters, o0);
        o0 = api.androidx.window.embedding.d.$allocate();
        ((api.androidx.window.embedding.d) o0).$init(self, splitPairFilters);
        return o0;
    }

    /** translateActivityPairPredicates(Ljava/util/Set;)Ljava/util/function/Predicate; */
    public static Object translateActivityPairPredicates(Object self, Object splitPairFilters) throws Throwable {
        Object o0 = null;
        o0 = "splitPairFilters";
        api.kotlin.jvm.internal.Intrinsics.f(splitPairFilters, o0);
        o0 = api.androidx.window.embedding.c.$allocate();
        ((api.androidx.window.embedding.c) o0).$init(self, splitPairFilters);
        return o0;
    }

    /** translateActivityPredicates(Ljava/util/Set;)Ljava/util/function/Predicate; */
    public static Object translateActivityPredicates(Object self, Object activityFilters) throws Throwable {
        Object o0 = null;
        o0 = "activityFilters";
        api.kotlin.jvm.internal.Intrinsics.f(activityFilters, o0);
        o0 = api.androidx.window.embedding.e.$allocate();
        ((api.androidx.window.embedding.e) o0).$init(activityFilters);
        return o0;
    }

    /** translateIntentPredicates(Ljava/util/Set;)Ljava/util/function/Predicate; */
    public static Object translateIntentPredicates(Object self, Object activityFilters) throws Throwable {
        Object o0 = null;
        o0 = "activityFilters";
        api.kotlin.jvm.internal.Intrinsics.f(activityFilters, o0);
        o0 = api.androidx.window.embedding.a.$allocate();
        ((api.androidx.window.embedding.a) o0).$init(activityFilters);
        return o0;
    }

    /** translateParentMetricsPredicate(Landroidx/window/embedding/SplitRule;)Ljava/util/function/Predicate; */
    public static Object translateParentMetricsPredicate(Object self, Object splitRule) throws Throwable {
        Object o0 = null;
        o0 = "splitRule";
        api.kotlin.jvm.internal.Intrinsics.f(splitRule, o0);
        o0 = api.androidx.window.embedding.b.$allocate();
        ((api.androidx.window.embedding.b) o0).$init(splitRule);
        return o0;
    }
}
