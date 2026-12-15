package lowered.androidx.constraintlayout.core.state;

/** State.java (androidx.constraintlayout.core.state.State) */
public final class State {
    public static final int CONSTRAINT_RATIO = 2;
    public static final int CONSTRAINT_SPREAD = 0;
    public static final int CONSTRAINT_WRAP = 1;
    /** Ljava/lang/Integer; */
    public static Object PARENT;
    public static final int UNKNOWN = -1;
    /** Ljava/util/HashMap; */
    public Object mHelperReferences;
    /** Landroidx/constraintlayout/core/state/ConstraintReference; */
    public Object mParent;
    /** Ljava/util/HashMap; */
    public Object mReferences;
    /** Ljava/util/HashMap; */
    public Object mTags;
    public int numHelpers;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o0 = api.java.lang.Integer.valueOf(i0);
        api.androidx.constraintlayout.core.state.State.PARENT = o0;
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0;
        ((api.java.lang.Object) self).$init();
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.state.State) self).mReferences = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences = o0;
        o0 = api.java.util.HashMap.$allocate();
        ((api.java.util.HashMap) o0).$init();
        ((api.androidx.constraintlayout.core.state.State) self).mTags = o0;
        o0 = api.androidx.constraintlayout.core.state.ConstraintReference.$allocate();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).$init(self);
        ((api.androidx.constraintlayout.core.state.State) self).mParent = o0;
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.state.State) self).numHelpers = i1;
        o1 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
        o2 = api.androidx.constraintlayout.core.state.State.PARENT;
        ((api.java.util.HashMap) o1).put(o2, o0);
        return;
    }

    /** createHelperKey()Ljava/lang/String; */
    public static Object createHelperKey(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0, i2 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "__HELPER_KEY_";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.constraintlayout.core.state.State) self).numHelpers;
        i2 = i1 + 1;
        ((api.androidx.constraintlayout.core.state.State) self).numHelpers = i2;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "__";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }

    /** apply(Landroidx/constraintlayout/core/widgets/ConstraintWidgetContainer;)V */
    public static void apply(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).removeAllChildren();
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).getWidth();
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.state.Dimension) o0).apply(self, arg1, i1);
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).getHeight();
                    i1 = 1;
                    ((api.androidx.constraintlayout.core.state.Dimension) o0).apply(self, arg1, i1);
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 6; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences;
                    o2 = ((api.java.util.HashMap) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.state.HelperReference.class);
                    o2 = ((api.androidx.constraintlayout.core.state.HelperReference) o2).getHelperWidget();
                    if (o2 == null) { block = 1; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o3 = ((api.java.util.HashMap) o3).get(o1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.state.Reference.class);
                    if (o3 != null) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.state.State) self).constraints(o1);
                case 5:
                    ((api.androidx.constraintlayout.core.state.Reference) o3).setConstraintWidget(o2);
                    block = 1; continue;
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 7:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 14; continue; }
                case 8:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o2 = ((api.java.util.HashMap) o2).get(o1);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.state.Reference.class);
                    o3 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
                    if (o2 == o3) { block = 7; continue; }
                case 9:
                    o3 = ((api.androidx.constraintlayout.core.state.Reference) o2).getFacade();
                    i3 = (o3 instanceof api.androidx.constraintlayout.core.state.HelperReference ? 1 : 0);
                    if (i3 == 0) { block = 7; continue; }
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.state.Reference) o2).getFacade();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.state.HelperReference.class);
                    o2 = ((api.androidx.constraintlayout.core.state.HelperReference) o2).getHelperWidget();
                    if (o2 == null) { block = 7; continue; }
                case 11:
                    o3 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o3 = ((api.java.util.HashMap) o3).get(o1);
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.state.Reference.class);
                    if (o3 != null) { block = 13; continue; }
                case 12:
                    o3 = ((api.androidx.constraintlayout.core.state.State) self).constraints(o1);
                case 13:
                    ((api.androidx.constraintlayout.core.state.Reference) o3).setConstraintWidget(o2);
                    block = 7; continue;
                case 14:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 15:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 21; continue; }
                case 16:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o1 = ((api.java.util.HashMap) o2).get(o1);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.state.Reference.class);
                    o2 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
                    if (o1 == o2) { block = 20; continue; }
                case 17:
                    o2 = ((api.androidx.constraintlayout.core.state.Reference) o1).getConstraintWidget();
                    o3 = ((api.androidx.constraintlayout.core.state.Reference) o1).getKey();
                    o3 = ((api.java.lang.Object) o3).$toString();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).setDebugName(o3);
                    i3 = 0;
                    o3 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).setParent(o3);
                    o3 = ((api.androidx.constraintlayout.core.state.Reference) o1).getFacade();
                    i3 = (o3 instanceof api.androidx.constraintlayout.core.state.helpers.GuidelineReference ? 1 : 0);
                    if (i3 == 0) { block = 19; continue; }
                case 18:
                    ((api.androidx.constraintlayout.core.state.Reference) o1).apply();
                case 19:
                    ((api.androidx.constraintlayout.core.widgets.WidgetContainer) arg1).add(o2);
                    block = 15; continue;
                case 20:
                    ((api.androidx.constraintlayout.core.state.Reference) o1).setConstraintWidget(arg1);
                    block = 15; continue;
                case 21:
                    arg1 = ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences;
                    arg1 = ((api.java.util.HashMap) arg1).keySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 22:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 29; continue; }
                case 23:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences;
                    o0 = ((api.java.util.HashMap) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.HelperReference.class);
                    o1 = ((api.androidx.constraintlayout.core.state.HelperReference) o0).getHelperWidget();
                    if (o1 == null) { block = 28; continue; }
                case 24:
                    o1 = ((api.androidx.constraintlayout.core.state.HelperReference) o0).mReferences;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 25:
                    i2 = ((api.java.util.Iterator) o1).hasNext();
                    if (i2 == 0) { block = 27; continue; }
                case 26:
                    o2 = ((api.java.util.Iterator) o1).next();
                    o3 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o2 = ((api.java.util.HashMap) o3).get(o2);
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.state.Reference.class);
                    o3 = ((api.androidx.constraintlayout.core.state.HelperReference) o0).getHelperWidget();
                    o2 = ((api.androidx.constraintlayout.core.state.Reference) o2).getConstraintWidget();
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) o3).add(o2);
                    block = 25; continue;
                case 27:
                    ((api.androidx.constraintlayout.core.state.HelperReference) o0).apply();
                    block = 22; continue;
                case 28:
                    ((api.androidx.constraintlayout.core.state.HelperReference) o0).apply();
                    block = 22; continue;
                case 29:
                    arg1 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    arg1 = ((api.java.util.HashMap) arg1).keySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 30:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 42; continue; }
                case 31:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o0 = ((api.java.util.HashMap) o1).get(o0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.Reference.class);
                    o1 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
                    if (o0 == o1) { block = 30; continue; }
                case 32:
                    o1 = ((api.androidx.constraintlayout.core.state.Reference) o0).getFacade();
                    i1 = (o1 instanceof api.androidx.constraintlayout.core.state.HelperReference ? 1 : 0);
                    if (i1 == 0) { block = 30; continue; }
                case 33:
                    o1 = ((api.androidx.constraintlayout.core.state.Reference) o0).getFacade();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.state.HelperReference.class);
                    o2 = ((api.androidx.constraintlayout.core.state.HelperReference) o1).getHelperWidget();
                    if (o2 == null) { block = 30; continue; }
                case 34:
                    o1 = ((api.androidx.constraintlayout.core.state.HelperReference) o1).mReferences;
                    o1 = ((api.java.util.ArrayList) o1).iterator();
                case 35:
                    i3 = ((api.java.util.Iterator) o1).hasNext();
                    if (i3 == 0) { block = 41; continue; }
                case 36:
                    o3 = ((api.java.util.Iterator) o1).next();
                    o4 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o4 = ((api.java.util.HashMap) o4).get(o3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.state.Reference.class);
                    if (o4 == null) { block = 38; continue; }
                case 37:
                    o3 = ((api.androidx.constraintlayout.core.state.Reference) o4).getConstraintWidget();
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) o2).add(o3);
                    block = 35; continue;
                case 38:
                    i4 = (o3 instanceof api.androidx.constraintlayout.core.state.Reference ? 1 : 0);
                    if (i4 == 0) { block = 40; continue; }
                case 39:
                    o3 = bridge.Runtime.cast(o3, api.androidx.constraintlayout.core.state.Reference.class);
                    o3 = ((api.androidx.constraintlayout.core.state.Reference) o3).getConstraintWidget();
                    ((api.androidx.constraintlayout.core.widgets.HelperWidget) o2).add(o3);
                    block = 35; continue;
                case 40:
                    o4 = api.java.lang.System.out;
                    o5 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o5).$init();
                    o6 = "couldn\'t find reference for ";
                    ((api.java.lang.StringBuilder) o5).append(o6);
                    ((api.java.lang.StringBuilder) o5).append$2(o3);
                    o3 = ((api.java.lang.StringBuilder) o5).$toString();
                    ((api.java.io.PrintStream) o4).println(o3);
                    block = 35; continue;
                case 41:
                    ((api.androidx.constraintlayout.core.state.Reference) o0).apply();
                    block = 30; continue;
                case 42:
                    arg1 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    arg1 = ((api.java.util.HashMap) arg1).keySet();
                    arg1 = ((api.java.util.Set) arg1).iterator();
                case 43:
                    i0 = ((api.java.util.Iterator) arg1).hasNext();
                    if (i0 == 0) { block = 47; continue; }
                case 44:
                    o0 = ((api.java.util.Iterator) arg1).next();
                    o1 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o1 = ((api.java.util.HashMap) o1).get(o0);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.state.Reference.class);
                    ((api.androidx.constraintlayout.core.state.Reference) o1).apply();
                    o1 = ((api.androidx.constraintlayout.core.state.Reference) o1).getConstraintWidget();
                    if (o1 == null) { block = 43; continue; }
                case 45:
                    i2 = (o0 instanceof api.java.lang.String ? 1 : 0);
                    if (i2 == 0) { block = 43; continue; }
                case 46:
                    o0 = bridge.Runtime.cast(o0, api.java.lang.String.class);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).stringId = o0;
                    block = 43; continue;
                case 47:
                    return;
            }
        }
    }

    /** barrier(Ljava/lang/Object;Landroidx/constraintlayout/core/state/State$Direction;)Landroidx/constraintlayout/core/state/helpers/BarrierReference; */
    public static Object barrier(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.state.State) self).constraints(arg1);
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) arg1).getFacade();
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) arg1).getFacade();
                    i0 = (o0 instanceof api.androidx.constraintlayout.core.state.helpers.BarrierReference ? 1 : 0);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.constraintlayout.core.state.helpers.BarrierReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) o0).$init(self);
                    ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) o0).setBarrierDirection(arg2);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) arg1).setFacade(o0);
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) arg1).getFacade();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.helpers.BarrierReference.class);
                    return arg1;
            }
        }
    }

    /** centerHorizontally([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/AlignHorizontallyReference; */
    public static Object centerHorizontally(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.androidx.constraintlayout.core.state.State$Helper.ALIGN_HORIZONTALLY;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).helper(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.helpers.AlignHorizontallyReference.class);
        ((api.androidx.constraintlayout.core.state.HelperReference) o0).add(arg1);
        return o0;
    }

    /** centerVertically([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/AlignVerticallyReference; */
    public static Object centerVertically(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.androidx.constraintlayout.core.state.State$Helper.ALIGN_VERTICALLY;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).helper(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.helpers.AlignVerticallyReference.class);
        ((api.androidx.constraintlayout.core.state.HelperReference) o0).add(arg1);
        return o0;
    }

    /** constraints(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object constraints(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.Reference.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).createConstraintReference(arg1);
                    o1 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    ((api.java.util.HashMap) o1).put(arg1, o0);
                    ((api.androidx.constraintlayout.core.state.Reference) o0).setKey(arg1);
                case 2:
                    iA1 = (o0 instanceof api.androidx.constraintlayout.core.state.ConstraintReference ? 1 : 0);
                    if (iA1 == 0) { block = 4; continue; }
                case 3:
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.ConstraintReference.class);
                    return o0;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** convertDimension(Ljava/lang/Object;)I */
    public static int convertDimension(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = (arg1 instanceof api.java.lang.Float ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Float.class);
                    iA1 = ((api.java.lang.Float) arg1).intValue();
                    return iA1;
                case 2:
                    i0 = (arg1 instanceof api.java.lang.Integer ? 1 : 0);
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    arg1 = bridge.Runtime.cast(arg1, api.java.lang.Integer.class);
                    iA1 = ((api.java.lang.Integer) arg1).intValue();
                    return iA1;
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** createConstraintReference(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/ConstraintReference; */
    public static Object createConstraintReference(Object self, Object arg1) throws Throwable {
        arg1 = api.androidx.constraintlayout.core.state.ConstraintReference.$allocate();
        ((api.androidx.constraintlayout.core.state.ConstraintReference) arg1).$init(self);
        return arg1;
    }

    /** directMapping()V */
    public static void directMapping(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i1 = 0, i3 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
                    o0 = ((api.java.util.HashMap) o0).keySet();
                    o0 = ((api.java.util.Set) o0).iterator();
                case 1:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 5; continue; }
                case 2:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o2 = ((api.androidx.constraintlayout.core.state.State) self).constraints(o1);
                    i3 = (o2 instanceof api.androidx.constraintlayout.core.state.ConstraintReference ? 1 : 0);
                    if (i3 != 0) { block = 4; continue; }
                case 3:
                    block = 1; continue;
                case 4:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o2).setView(o1);
                    block = 1; continue;
                case 5:
                    return;
            }
        }
    }

    /** getIdsForTag(Ljava/lang/String;)Ljava/util/ArrayList; */
    public static Object getIdsForTag(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mTags;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg1);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mTags;
                    arg1 = ((api.java.util.HashMap) o0).get(arg1);
                    arg1 = bridge.Runtime.cast(arg1, api.java.util.ArrayList.class);
                    return arg1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
            }
        }
    }

    /** guideline(Ljava/lang/Object;I)Landroidx/constraintlayout/core/state/helpers/GuidelineReference; */
    public static Object guideline(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).constraints(arg1);
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).getFacade();
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    o1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).getFacade();
                    i1 = (o1 instanceof api.androidx.constraintlayout.core.state.helpers.GuidelineReference ? 1 : 0);
                    if (i1 != 0) { block = 3; continue; }
                case 2:
                    o1 = api.androidx.constraintlayout.core.state.helpers.GuidelineReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.helpers.GuidelineReference) o1).$init(self);
                    ((api.androidx.constraintlayout.core.state.helpers.GuidelineReference) o1).setOrientation(arg2);
                    ((api.androidx.constraintlayout.core.state.helpers.GuidelineReference) o1).setKey(arg1);
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).setFacade(o1);
                case 3:
                    arg1 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).getFacade();
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.helpers.GuidelineReference.class);
                    return arg1;
            }
        }
    }

    /** height(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/State; */
    public static Object height(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.state.State) self).setHeight(arg1);
        return arg1;
    }

    /** helper(Ljava/lang/Object;Landroidx/constraintlayout/core/state/State$Helper;)Landroidx/constraintlayout/core/state/HelperReference; */
    public static Object helper(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.state.State) self).createHelperKey();
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.HelperReference.class);
                    if (o0 != null) { block = 16; continue; }
                case 3:
                    o0 = api.androidx.constraintlayout.core.state.State$1.$SwitchMap$androidx$constraintlayout$core$state$State$Helper;
                    i1 = ((api.java.lang.Enum) arg2).ordinal();
                    i0 = ((int[]) o0)[i1];
                    i1 = 1;
                    if (i0 == i1) { block = 14; continue; }
                case 4:
                    i1 = 2;
                    if (i0 == i1) { block = 13; continue; }
                case 5:
                    i1 = 3;
                    if (i0 == i1) { block = 12; continue; }
                case 6:
                    i1 = 4;
                    if (i0 == i1) { block = 11; continue; }
                case 7:
                    i1 = 5;
                    if (i0 == i1) { block = 9; continue; }
                case 8:
                    o0 = api.androidx.constraintlayout.core.state.HelperReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.HelperReference) o0).$init(self, arg2);
                    block = 15; continue;
                case 9:
                    arg2 = api.androidx.constraintlayout.core.state.helpers.BarrierReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.helpers.BarrierReference) arg2).$init(self);
                case 10:
                    o0 = arg2;
                    block = 15; continue;
                case 11:
                    arg2 = api.androidx.constraintlayout.core.state.helpers.AlignVerticallyReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.helpers.AlignVerticallyReference) arg2).$init(self);
                    block = 10; continue;
                case 12:
                    arg2 = api.androidx.constraintlayout.core.state.helpers.AlignHorizontallyReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.helpers.AlignHorizontallyReference) arg2).$init(self);
                    block = 10; continue;
                case 13:
                    arg2 = api.androidx.constraintlayout.core.state.helpers.VerticalChainReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.helpers.VerticalChainReference) arg2).$init(self);
                    block = 10; continue;
                case 14:
                    arg2 = api.androidx.constraintlayout.core.state.helpers.HorizontalChainReference.$allocate();
                    ((api.androidx.constraintlayout.core.state.helpers.HorizontalChainReference) arg2).$init(self);
                    block = 10; continue;
                case 15:
                    arg2 = ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences;
                    ((api.java.util.HashMap) arg2).put(arg1, o0);
                case 16:
                    return o0;
            }
        }
    }

    /** horizontalChain()Landroidx/constraintlayout/core/state/helpers/HorizontalChainReference; */
    public static Object horizontalChain(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.androidx.constraintlayout.core.state.State$Helper.HORIZONTAL_CHAIN;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).helper(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.helpers.HorizontalChainReference.class);
        return o0;
    }

    /** horizontalChain([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/HorizontalChainReference; */
    public static Object horizontalChain$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.androidx.constraintlayout.core.state.State$Helper.HORIZONTAL_CHAIN;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).helper(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.helpers.HorizontalChainReference.class);
        ((api.androidx.constraintlayout.core.state.HelperReference) o0).add(arg1);
        return o0;
    }

    /** horizontalGuideline(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/GuidelineReference; */
    public static Object horizontalGuideline(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        arg1 = ((api.androidx.constraintlayout.core.state.State) self).guideline(arg1, i0);
        return arg1;
    }

    /** map(Ljava/lang/Object;Ljava/lang/Object;)V */
    public static void map(Object self, Object arg1, Object arg2) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.state.State) self).constraints(arg1);
                    i0 = (arg1 instanceof api.androidx.constraintlayout.core.state.ConstraintReference ? 1 : 0);
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) arg1).setView(arg2);
                case 2:
                    return;
            }
        }
    }

    /** reference(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/Reference; */
    public static Object reference(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).mReferences;
        arg1 = ((api.java.util.HashMap) o0).get(arg1);
        arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.state.Reference.class);
        return arg1;
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).mHelperReferences;
        ((api.java.util.HashMap) o0).clear();
        o0 = ((api.androidx.constraintlayout.core.state.State) self).mTags;
        ((api.java.util.HashMap) o0).clear();
        return;
    }

    /** sameFixedHeight(I)Z */
    public static int sameFixedHeight(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).getHeight();
        arg1 = ((api.androidx.constraintlayout.core.state.Dimension) o0).equalsFixedValue(arg1);
        return arg1;
    }

    /** sameFixedWidth(I)Z */
    public static int sameFixedWidth(Object self, int arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
        o0 = ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).getWidth();
        arg1 = ((api.androidx.constraintlayout.core.state.Dimension) o0).equalsFixedValue(arg1);
        return arg1;
    }

    /** setHeight(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/State; */
    public static Object setHeight(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).setHeight(arg1);
        return self;
    }

    /** setTag(Ljava/lang/String;Ljava/lang/String;)V */
    public static void setTag(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).constraints(arg1);
                    i1 = (o0 instanceof api.androidx.constraintlayout.core.state.ConstraintReference ? 1 : 0);
                    if (i1 == 0) { block = 5; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).setTag(arg2);
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mTags;
                    i0 = ((api.java.util.HashMap) o0).containsKey(arg2);
                    if (i0 != 0) { block = 3; continue; }
                case 2:
                    o0 = api.java.util.ArrayList.$allocate();
                    ((api.java.util.ArrayList) o0).$init();
                    o1 = ((api.androidx.constraintlayout.core.state.State) self).mTags;
                    ((api.java.util.HashMap) o1).put(arg2, o0);
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.state.State) self).mTags;
                    arg2 = ((api.java.util.HashMap) o0).get(arg2);
                    o0 = arg2;
                    o0 = bridge.Runtime.cast(o0, api.java.util.ArrayList.class);
                case 4:
                    ((api.java.util.ArrayList) o0).add(arg1);
                case 5:
                    return;
            }
        }
    }

    /** setWidth(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/State; */
    public static Object setWidth(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).mParent;
        ((api.androidx.constraintlayout.core.state.ConstraintReference) o0).setWidth(arg1);
        return self;
    }

    /** verticalChain()Landroidx/constraintlayout/core/state/helpers/VerticalChainReference; */
    public static Object verticalChain(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.androidx.constraintlayout.core.state.State$Helper.VERTICAL_CHAIN;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).helper(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.helpers.VerticalChainReference.class);
        return o0;
    }

    /** verticalChain([Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/VerticalChainReference; */
    public static Object verticalChain$2(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        o1 = api.androidx.constraintlayout.core.state.State$Helper.VERTICAL_CHAIN;
        o0 = ((api.androidx.constraintlayout.core.state.State) self).helper(o0, o1);
        o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.state.helpers.VerticalChainReference.class);
        ((api.androidx.constraintlayout.core.state.HelperReference) o0).add(arg1);
        return o0;
    }

    /** verticalGuideline(Ljava/lang/Object;)Landroidx/constraintlayout/core/state/helpers/GuidelineReference; */
    public static Object verticalGuideline(Object self, Object arg1) throws Throwable {
        int i0 = 0;
        i0 = 1;
        arg1 = ((api.androidx.constraintlayout.core.state.State) self).guideline(arg1, i0);
        return arg1;
    }

    /** width(Landroidx/constraintlayout/core/state/Dimension;)Landroidx/constraintlayout/core/state/State; */
    public static Object width(Object self, Object arg1) throws Throwable {
        arg1 = ((api.androidx.constraintlayout.core.state.State) self).setWidth(arg1);
        return arg1;
    }
}
