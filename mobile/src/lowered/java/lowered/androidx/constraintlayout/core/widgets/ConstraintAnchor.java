package lowered.androidx.constraintlayout.core.widgets;

/** ConstraintAnchor.java (androidx.constraintlayout.core.widgets.ConstraintAnchor) */
public final class ConstraintAnchor {
    public static final boolean ALLOW_BINARY = false;
    public static final int UNSET_GONE_MARGIN = -2147483648;
    /** Ljava/util/HashSet; */
    public Object mDependents;
    public int mFinalValue;
    public int mGoneMargin;
    public boolean mHasFinalValue;
    public int mMargin;
    /** Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public Object mOwner;
    /** Landroidx/constraintlayout/core/SolverVariable; */
    public Object mSolverVariable;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public Object mTarget;
    /** Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type; */
    public Object mType;

    /** <init>(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type;)V */
    public static void initialize(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        ((api.java.lang.Object) self).$init();
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mDependents = o0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mMargin = i0;
        i0 = -2147483648;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mGoneMargin = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner = arg1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType = arg2;
        return;
    }

    /** isConnectionToMe(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Ljava/util/HashSet;)Z */
    public static int isConnectionToMe(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.java.util.HashSet) arg2).contains(arg1);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    ((api.java.util.HashSet) arg2).add(arg1);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).getOwner();
                    i2 = 1;
                    if (arg1 != o0) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getAnchors();
                    i0 = ((api.java.util.ArrayList) arg1).size();
                    i3 = i1;
                case 5:
                    if (i3 >= i0) { block = 11; continue; }
                case 6:
                    o4 = ((api.java.util.ArrayList) arg1).get(i3);
                    o4 = bridge.Runtime.cast(o4, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).isSimilarDimensionConnection(self);
                    if (i5 == 0) { block = 10; continue; }
                case 7:
                    i5 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).isConnected();
                    if (i5 == 0) { block = 10; continue; }
                case 8:
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getTarget();
                    o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o4).getOwner();
                    i4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).isConnectionToMe(o4, arg2);
                    if (i4 == 0) { block = 10; continue; }
                case 9:
                    return i2;
                case 10:
                    i3 = i3 + 1;
                    block = 5; continue;
                case 11:
                    return i1;
            }
        }
    }

    /** connect(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;I)Z */
    public static int connect(Object self, Object arg1, int arg2) throws Throwable {
        Object o1 = null;
        int i0 = 0, i1 = 0, iA1 = 0;
        i0 = -2147483648;
        i1 = 0;
        o1 = null;
        iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).connect(arg1, arg2, i0, i1);
        return iA1;
    }

    /** connect(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;IIZ)Z */
    public static int connect$2(Object self, Object arg1, int arg2, int arg3, int arg4) throws Throwable {
        Object oA4 = null;
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).reset();
                    return i0;
                case 2:
                    if (arg4 != 0) { block = 5; continue; }
                case 3:
                    arg4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).isValidConnection(arg1);
                    if (arg4 != 0) { block = 5; continue; }
                case 4:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
                case 5:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget = arg1;
                    oA4 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mDependents;
                    if (oA4 != null) { block = 7; continue; }
                case 6:
                    oA4 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) oA4).$init();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mDependents = oA4;
                case 7:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mDependents;
                    if (arg1 == null) { block = 9; continue; }
                case 8:
                    ((api.java.util.HashSet) arg1).add(self);
                case 9:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mMargin = arg2;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mGoneMargin = arg3;
                    return i0;
            }
        }
    }

    /** copyFrom(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;Ljava/util/HashMap;)V */
    public static void copyFrom(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    if (o0 == null) { block = 3; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mDependents;
                    if (o0 == null) { block = 3; continue; }
                case 2:
                    ((api.java.util.HashSet) o0).remove(self);
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mTarget;
                    if (o0 == null) { block = 5; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).getType();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mTarget;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mOwner;
                    arg2 = ((api.java.util.HashMap) arg2).get(o1);
                    arg2 = bridge.Runtime.cast(arg2, api.androidx.constraintlayout.core.widgets.ConstraintWidget.class);
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg2).getAnchor(o0);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget = arg2;
                    block = 6; continue;
                case 5:
                    iA2 = 0;
                    arg2 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget = arg2;
                case 6:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    if (arg2 == null) { block = 10; continue; }
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).mDependents;
                    if (o0 != null) { block = 9; continue; }
                case 8:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).mDependents = o0;
                case 9:
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    arg2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg2).mDependents;
                    ((api.java.util.HashSet) arg2).add(self);
                case 10:
                    iA2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mMargin;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mMargin = iA2;
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).mGoneMargin;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mGoneMargin = iA1;
                    return;
            }
        }
    }

    /** findDependents(ILjava/util/ArrayList;Landroidx/constraintlayout/core/widgets/analyzer/WidgetGroup;)V */
    public static void findDependents(Object self, int arg1, Object arg2, Object arg3) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mDependents;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.java.util.HashSet) o0).iterator();
                case 2:
                    i1 = ((api.java.util.Iterator) o0).hasNext();
                    if (i1 == 0) { block = 4; continue; }
                case 3:
                    o1 = ((api.java.util.Iterator) o0).next();
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o1).mOwner;
                    api.androidx.constraintlayout.core.widgets.analyzer.Grouping.findDependents(o1, arg1, arg2, arg3);
                    block = 2; continue;
                case 4:
                    return;
            }
        }
    }

    /** getDependents()Ljava/util/HashSet; */
    public static Object getDependents(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mDependents;
        return o0;
    }

    /** getFinalValue()I */
    public static int getFinalValue(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mHasFinalValue;
                    if (i0 != 0) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mFinalValue;
                    return i0;
            }
        }
    }

    /** getMargin()I */
    public static int getMargin(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVisibility();
                    i1 = 8;
                    if (i0 != i1) { block = 2; continue; }
                case 1:
                    i0 = 0;
                    o0 = null;
                    return i0;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mGoneMargin;
                    i2 = -2147483648;
                    if (i0 == i2) { block = 6; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    if (o0 == null) { block = 6; continue; }
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mOwner;
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getVisibility();
                    if (i0 != i1) { block = 6; continue; }
                case 5:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mGoneMargin;
                    return i0;
                case 6:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mMargin;
                    return i0;
            }
        }
    }

    /** getOpposite()Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public static Object getOpposite(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 6; continue;
                        case 2: block = 5; continue;
                        case 3: block = 4; continue;
                        case 4: block = 3; continue;
                        case 5: block = 2; continue;
                        case 6: block = 6; continue;
                        case 7: block = 6; continue;
                        case 8: block = 6; continue;
                        case 9: block = 6; continue;
                    }
                case 1:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    o1 = ((api.java.lang.Enum) o1).name();
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mTop;
                    return o0;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mBottom;
                    return o0;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mLeft;
                    return o0;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).mRight;
                    return o0;
                case 6:
                    i0 = 0;
                    o0 = null;
                    return o0;
            }
        }
    }

    /** getOwner()Landroidx/constraintlayout/core/widgets/ConstraintWidget; */
    public static Object getOwner(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner;
        return o0;
    }

    /** getSolverVariable()Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getSolverVariable(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mSolverVariable;
        return o0;
    }

    /** getTarget()Landroidx/constraintlayout/core/widgets/ConstraintAnchor; */
    public static Object getTarget(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
        return o0;
    }

    /** getType()Landroidx/constraintlayout/core/widgets/ConstraintAnchor$Type; */
    public static Object getType(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
        return o0;
    }

    /** hasCenteredDependents()Z */
    public static int hasCenteredDependents(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mDependents;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.java.util.HashSet) o0).iterator();
                case 3:
                    i2 = ((api.java.util.Iterator) o0).hasNext();
                    if (i2 == 0) { block = 6; continue; }
                case 4:
                    o2 = ((api.java.util.Iterator) o0).next();
                    o2 = bridge.Runtime.cast(o2, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).getOpposite();
                    i2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o2).isConnected();
                    if (i2 == 0) { block = 3; continue; }
                case 5:
                    i0 = 1;
                    return i0;
                case 6:
                    return i1;
            }
        }
    }

    /** hasDependents()Z */
    public static int hasDependents(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mDependents;
                    i1 = 0;
                    o1 = null;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    i0 = ((api.java.util.HashSet) o0).size();
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    i1 = 1;
                case 4:
                    return i1;
            }
        }
    }

    /** hasFinalValue()Z */
    public static int hasFinalValue(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mHasFinalValue;
        return i0;
    }

    /** isConnected()Z */
    public static int isConnected(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    i0 = 1;
                    block = 3; continue;
                case 2:
                    i0 = 0;
                    o0 = null;
                case 3:
                    return i0;
            }
        }
    }

    /** isConnectionAllowed(Landroidx/constraintlayout/core/widgets/ConstraintWidget;)Z */
    public static int isConnectionAllowed(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.java.util.HashSet.$allocate();
                    ((api.java.util.HashSet) o0).$init();
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).isConnectionToMe(arg1, o0);
                    i1 = 0;
                    o1 = null;
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).getOwner();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o0).getParent();
                    i2 = 1;
                    if (o0 != arg1) { block = 4; continue; }
                case 3:
                    return i2;
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).getParent();
                    if (arg1 != o0) { block = 6; continue; }
                case 5:
                    return i2;
                case 6:
                    return i1;
            }
        }
    }

    /** isConnectionAllowed(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)Z */
    public static int isConnectionAllowed$2(Object self, Object arg1, Object arg2) throws Throwable {
        int iA1 = 0;
        iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).isConnectionAllowed(arg1);
        return iA1;
    }

    /** isSideAnchor()Z */
    public static int isSideAnchor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 3; continue;
                        case 2: block = 2; continue;
                        case 3: block = 2; continue;
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 3; continue;
                        case 7: block = 3; continue;
                        case 8: block = 3; continue;
                        case 9: block = 3; continue;
                    }
                case 1:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    o1 = ((api.java.lang.Enum) o1).name();
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
                case 2:
                    i0 = 1;
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** isSimilarDimensionConnection(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)Z */
    public static int isSimilarDimensionConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getType();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    i1 = 1;
                    if (arg1 != o0) { block = 2; continue; }
                case 1:
                    return i1;
                case 2:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    i0 = ((api.java.lang.Enum) o0).ordinal();
                    i0 = ((int[]) o2)[i0];
                    i2 = 0;
                    o2 = null;
                    switch (i0) {
                        case 1: block = 18; continue;
                        case 2: block = 12; continue;
                        case 3: block = 12; continue;
                        case 4: block = 5; continue;
                        case 5: block = 5; continue;
                        case 6: block = 5; continue;
                        case 7: block = 12; continue;
                        case 8: block = 5; continue;
                        case 9: block = 4; continue;
                    }
                case 3:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.java.lang.AssertionError) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 4:
                    return i2;
                case 5:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (arg1 == o0) { block = 11; continue; }
                case 6:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    if (arg1 == o0) { block = 11; continue; }
                case 7:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                    if (arg1 == o0) { block = 11; continue; }
                case 8:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    if (arg1 != o0) { block = 10; continue; }
                case 9:
                    block = 11; continue;
                case 10:
                    i1 = i2;
                case 11:
                    return i1;
                case 12:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (arg1 == o0) { block = 17; continue; }
                case 13:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    if (arg1 == o0) { block = 17; continue; }
                case 14:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                    if (arg1 != o0) { block = 16; continue; }
                case 15:
                    block = 17; continue;
                case 16:
                    i1 = i2;
                case 17:
                    return i1;
                case 18:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    if (arg1 == o0) { block = 20; continue; }
                case 19:
                    block = 21; continue;
                case 20:
                    i1 = i2;
                case 21:
                    return i1;
            }
        }
    }

    /** isValidConnection(Landroidx/constraintlayout/core/widgets/ConstraintAnchor;)Z */
    public static int isValidConnection(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null;
        int i0 = 0, i2 = 0, i3 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return i0;
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getType();
                    o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    i3 = 1;
                    if (o1 != o2) { block = 8; continue; }
                case 3:
                    o1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    if (o2 != o1) { block = 7; continue; }
                case 4:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getOwner();
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).hasBaseline();
                    if (iA1 == 0) { block = 6; continue; }
                case 5:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).getOwner();
                    iA1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) arg1).hasBaseline();
                    if (iA1 != 0) { block = 7; continue; }
                case 6:
                    return i0;
                case 7:
                    return i3;
                case 8:
                    o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    i2 = ((api.java.lang.Enum) o2).ordinal();
                    i2 = ((int[]) o4)[i2];
                    switch (i2) {
                        case 1: block = 38; continue;
                        case 2: block = 27; continue;
                        case 3: block = 27; continue;
                        case 4: block = 16; continue;
                        case 5: block = 16; continue;
                        case 6: block = 11; continue;
                        case 7: block = 10; continue;
                        case 8: block = 10; continue;
                        case 9: block = 10; continue;
                    }
                case 9:
                    arg1 = api.java.lang.AssertionError.$allocate();
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    o0 = ((api.java.lang.Enum) o0).name();
                    ((api.java.lang.AssertionError) arg1).$init(o0);
                    throw (Throwable) arg1;
                case 10:
                    return i0;
                case 11:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (o1 == arg1) { block = 15; continue; }
                case 12:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    if (o1 != arg1) { block = 14; continue; }
                case 13:
                    block = 15; continue;
                case 14:
                    return i3;
                case 15:
                    return i0;
                case 16:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
                    if (o1 == o2) { block = 20; continue; }
                case 17:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
                    if (o1 != o2) { block = 19; continue; }
                case 18:
                    block = 20; continue;
                case 19:
                    i2 = i0;
                    block = 21; continue;
                case 20:
                    i2 = i3;
                case 21:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getOwner();
                    iA1 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (iA1 == 0) { block = 26; continue; }
                case 22:
                    if (i2 != 0) { block = 24; continue; }
                case 23:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                    if (o1 != arg1) { block = 25; continue; }
                case 24:
                    i0 = i3;
                case 25:
                    i2 = i0;
                case 26:
                    return i2;
                case 27:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
                    if (o1 == o2) { block = 31; continue; }
                case 28:
                    o2 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
                    if (o1 != o2) { block = 30; continue; }
                case 29:
                    block = 31; continue;
                case 30:
                    i2 = i0;
                    block = 32; continue;
                case 31:
                    i2 = i3;
                case 32:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getOwner();
                    iA1 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.Guideline ? 1 : 0);
                    if (iA1 == 0) { block = 37; continue; }
                case 33:
                    if (i2 != 0) { block = 35; continue; }
                case 34:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                    if (o1 != arg1) { block = 36; continue; }
                case 35:
                    i0 = i3;
                case 36:
                    i2 = i0;
                case 37:
                    return i2;
                case 38:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BASELINE;
                    if (o1 == arg1) { block = 42; continue; }
                case 39:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_X;
                    if (o1 == arg1) { block = 42; continue; }
                case 40:
                    arg1 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.CENTER_Y;
                    if (o1 == arg1) { block = 42; continue; }
                case 41:
                    i0 = i3;
                case 42:
                    return i0;
            }
        }
    }

    /** isVerticalAnchor()Z */
    public static int isVerticalAnchor(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$1.$SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type;
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    i1 = ((api.java.lang.Enum) o1).ordinal();
                    i0 = ((int[]) o0)[i1];
                    switch (i0) {
                        case 1: block = 3; continue;
                        case 2: block = 3; continue;
                        case 3: block = 3; continue;
                        case 4: block = 2; continue;
                        case 5: block = 2; continue;
                        case 6: block = 2; continue;
                        case 7: block = 3; continue;
                        case 8: block = 2; continue;
                        case 9: block = 2; continue;
                    }
                case 1:
                    o0 = api.java.lang.AssertionError.$allocate();
                    o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
                    o1 = ((api.java.lang.Enum) o1).name();
                    ((api.java.lang.AssertionError) o0).$init(o1);
                    throw (Throwable) o0;
                case 2:
                    i0 = 1;
                    return i0;
                case 3:
                    i0 = 0;
                    o0 = null;
                    return i0;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    i1 = 0;
                    o1 = null;
                    if (o0 == null) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mDependents;
                    if (o0 == null) { block = 4; continue; }
                case 2:
                    ((api.java.util.HashSet) o0).remove(self);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mDependents;
                    i0 = ((api.java.util.HashSet) o0).size();
                    if (i0 != 0) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) o0).mDependents = o1;
                case 4:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mDependents = o1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mTarget = o1;
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mMargin = i0;
                    i1 = -2147483648;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mGoneMargin = i1;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mHasFinalValue = i0;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mFinalValue = i0;
                    return;
            }
        }
    }

    /** resetFinalResolution()V */
    public static void resetFinalResolution(Object self) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mHasFinalValue = i0;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mFinalValue = i0;
        return;
    }

    /** resetSolverVariable(Landroidx/constraintlayout/core/Cache;)V */
    public static void resetSolverVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mSolverVariable;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    arg1 = api.androidx.constraintlayout.core.SolverVariable.$allocate();
                    o0 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).$init(o0, o1);
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mSolverVariable = arg1;
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).reset();
                case 3:
                    return;
            }
        }
    }

    /** setFinalValue(I)V */
    public static void setFinalValue(Object self, int arg1) throws Throwable {
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mFinalValue = arg1;
        arg1 = 1;
        ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mHasFinalValue = arg1;
        return;
    }

    /** setGoneMargin(I)V */
    public static void setGoneMargin(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).isConnected();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mGoneMargin = arg1;
                case 2:
                    return;
            }
        }
    }

    /** setMargin(I)V */
    public static void setMargin(Object self, int arg1) throws Throwable {
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).isConnected();
                    if (i0 == 0) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mMargin = arg1;
                case 2:
                    return;
            }
        }
    }

    /** toString()Ljava/lang/String; */
    public static Object $toString(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mOwner;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getDebugName();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ":";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) self).mType;
        o1 = ((api.java.lang.Object) o1).$toString();
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        return o0;
    }
}
