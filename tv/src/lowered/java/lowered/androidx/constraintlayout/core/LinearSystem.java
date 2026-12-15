package lowered.androidx.constraintlayout.core;

/** LinearSystem.java (androidx.constraintlayout.core.LinearSystem) */
public final class LinearSystem {
    public static long ARRAY_ROW_CREATION;
    public static final boolean DEBUG = false;
    public static final boolean DEBUG_CONSTRAINTS = false;
    public static final boolean FULL_DEBUG = false;
    public static final boolean MEASURE = false;
    public static long OPTIMIZED_ARRAY_ROW_CREATION;
    public static boolean OPTIMIZED_ENGINE;
    public static int POOL_SIZE;
    public static boolean SIMPLIFY_SYNONYMS;
    public static boolean SKIP_COLUMNS;
    public static boolean USE_BASIC_SYNONYMS;
    public static boolean USE_DEPENDENCY_ORDERING;
    public static boolean USE_SYNONYMS;
    /** Landroidx/constraintlayout/core/Metrics; */
    public static Object sMetrics;
    public int TABLE_SIZE;
    public boolean graphOptimizer;
    public boolean hasSimpleDefinition;
    /** [Z */
    public boolean[] mAlreadyTestedCandidates;
    /** Landroidx/constraintlayout/core/Cache; */
    public Object mCache;
    /** Landroidx/constraintlayout/core/LinearSystem$Row; */
    public Object mGoal;
    public int mMaxColumns;
    public int mMaxRows;
    public int mNumColumns;
    public int mNumRows;
    /** [Landroidx/constraintlayout/core/SolverVariable; */
    public Object[] mPoolVariables;
    public int mPoolVariablesCount;
    /** [Landroidx/constraintlayout/core/ArrayRow; */
    public Object[] mRows;
    /** Landroidx/constraintlayout/core/LinearSystem$Row; */
    public Object mTempGoal;
    /** Ljava/util/HashMap; */
    public Object mVariables;
    public int mVariablesID;
    public boolean newgraphOptimizer;

    /** <clinit>()V */
    public static void initializeClass() throws Throwable {
        return;
    }

    /** <init>()V */
    public static void initialize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.java.lang.Object) self).$init();
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).hasSimpleDefinition = i0;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID = i0;
                    i1 = 0;
                    o1 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables = o1;
                    i2 = 32;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE = i2;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns = i2;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mRows = o1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).graphOptimizer = i0;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).newgraphOptimizer = i0;
                    o1 = new boolean[i2];
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mAlreadyTestedCandidates = o1;
                    i1 = 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns = i1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows = i0;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxRows = i2;
                    i1 = api.androidx.constraintlayout.core.LinearSystem.POOL_SIZE;
                    o1 = new api.androidx.constraintlayout.core.SolverVariable[i1];
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariables = o1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariablesCount = i0;
                    o0 = new api.androidx.constraintlayout.core.ArrayRow[i2];
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mRows = o0;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).releaseRows();
                    o0 = api.androidx.constraintlayout.core.Cache.$allocate();
                    ((api.androidx.constraintlayout.core.Cache) o0).$init();
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mCache = o0;
                    o1 = api.androidx.constraintlayout.core.PriorityGoalRow.$allocate();
                    ((api.androidx.constraintlayout.core.PriorityGoalRow) o1).$init(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal = o1;
                    i1 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    if (i1 == 0) { block = 2; continue; }
                case 1:
                    o1 = api.androidx.constraintlayout.core.LinearSystem$ValuesRow.$allocate();
                    ((api.androidx.constraintlayout.core.LinearSystem$ValuesRow) o1).$init(self, o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mTempGoal = o1;
                    block = 3; continue;
                case 2:
                    o1 = api.androidx.constraintlayout.core.ArrayRow.$allocate();
                    ((api.androidx.constraintlayout.core.ArrayRow) o1).$init(o0);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mTempGoal = o1;
                case 3:
                    return;
            }
        }
    }

    /** acquireSolverVariable(Landroidx/constraintlayout/core/SolverVariable$Type;Ljava/lang/String;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object acquireSolverVariable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).solverVariablePool;
                    o0 = ((api.androidx.constraintlayout.core.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.SolverVariable.class);
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.androidx.constraintlayout.core.SolverVariable.$allocate();
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).$init(arg1, arg2);
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).setType(arg1, arg2);
                    block = 3; continue;
                case 2:
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).reset();
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).setType(arg1, arg2);
                case 3:
                    iA1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariablesCount;
                    iA2 = api.androidx.constraintlayout.core.LinearSystem.POOL_SIZE;
                    if (iA1 < iA2) { block = 5; continue; }
                case 4:
                    iA2 = iA2 * 2;
                    api.androidx.constraintlayout.core.LinearSystem.POOL_SIZE = iA2;
                    arg1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariables;
                    arg1 = api.java.util.Arrays.copyOf$2(arg1, iA2);
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.SolverVariable[].class);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariables = arg1;
                case 5:
                    arg1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariables;
                    iA2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariablesCount;
                    i1 = iA2 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariablesCount = i1;
                    ((Object[]) arg1)[iA2] = o0;
                    return o0;
            }
        }
    }

    /** addError(Landroidx/constraintlayout/core/ArrayRow;)V */
    public static void addError(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.ArrayRow) arg1).addError(self, i0);
        return;
    }

    /** addRow(Landroidx/constraintlayout/core/ArrayRow;)V */
    public static void addRow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS;
                    if (i0 == 0) { block = 3; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).isSimpleDefinition;
                    if (i0 == 0) { block = 3; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) arg1).constantValue);
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).setFinalValue(self, Float.intBitsToFloat(iA1));
                    block = 4; continue;
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    ((Object[]) o0)[i1] = arg1;
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).definitionId = i1;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).updateReferencesWithNewDefinition(self, arg1);
                case 4:
                    iA1 = api.androidx.constraintlayout.core.LinearSystem.SIMPLIFY_SYNONYMS;
                    if (iA1 == 0) { block = 25; continue; }
                case 5:
                    iA1 = ((api.androidx.constraintlayout.core.LinearSystem) self).hasSimpleDefinition;
                    if (iA1 == 0) { block = 25; continue; }
                case 6:
                    iA1 = 0;
                    arg1 = null;
                    i0 = iA1;
                case 7:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i0 >= i1) { block = 24; continue; }
                case 8:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o1 = ((Object[]) o1)[i0];
                    if (o1 != null) { block = 10; continue; }
                case 9:
                    o1 = api.java.lang.System.out;
                    o2 = "WTF";
                    ((api.java.io.PrintStream) o1).println(o2);
                case 10:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o1 = ((Object[]) o1)[i0];
                    if (o1 == null) { block = 23; continue; }
                case 11:
                    i2 = ((api.androidx.constraintlayout.core.ArrayRow) o1).isSimpleDefinition;
                    if (i2 == 0) { block = 23; continue; }
                case 12:
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) o1).variable;
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) o1).constantValue);
                    ((api.androidx.constraintlayout.core.SolverVariable) o2).setFinalValue(self, Float.intBitsToFloat(i3));
                    i2 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    if (i2 == 0) { block = 14; continue; }
                case 13:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).optimizedArrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o2).release(o1);
                    block = 15; continue;
                case 14:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).arrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o2).release(o1);
                case 15:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    i2 = 0;
                    o2 = null;
                    ((Object[]) o1)[i0] = o2;
                    i1 = i0 + 1;
                    i3 = i1;
                case 16:
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i1 >= i4) { block = 20; continue; }
                case 17:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    i4 = i1 + -1;
                    o5 = ((Object[]) o3)[i1];
                    ((Object[]) o3)[i4] = o5;
                    o3 = ((api.androidx.constraintlayout.core.ArrayRow) o5).variable;
                    i5 = ((api.androidx.constraintlayout.core.SolverVariable) o3).definitionId;
                    if (i5 != i1) { block = 19; continue; }
                case 18:
                    ((api.androidx.constraintlayout.core.SolverVariable) o3).definitionId = i4;
                case 19:
                    i3 = i1 + 1;
                    i6 = i3;
                    i3 = i1;
                    i1 = i6;
                    block = 16; continue;
                case 20:
                    if (i3 >= i4) { block = 22; continue; }
                case 21:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    ((Object[]) o1)[i3] = o2;
                case 22:
                    i4 = i4 + -1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows = i4;
                    i0 = i0 + -1;
                case 23:
                    i0 = i0 + 1;
                    block = 7; continue;
                case 24:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).hasSimpleDefinition = iA1;
                case 25:
                    return;
            }
        }
    }

    /** addSingleError(Landroidx/constraintlayout/core/ArrayRow;I)V */
    public static void addSingleError(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        ((api.androidx.constraintlayout.core.LinearSystem) self).addSingleError(arg1, arg2, i0);
        return;
    }

    /** computeValues()V */
    public static void computeValues(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i0 >= i1) { block = 3; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) o1).variable;
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) o1).constantValue);
                    ((api.androidx.constraintlayout.core.SolverVariable) o2).computedValue = Float.intBitsToFloat(i1);
                    i0 = i0 + 1;
                    block = 1; continue;
                case 3:
                    return;
            }
        }
    }

    /** createRowDimensionPercent(Landroidx/constraintlayout/core/LinearSystem;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;F)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRowDimensionPercent(Object arg1, Object arg2, Object arg3, float arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg4);
        arg1 = ((api.androidx.constraintlayout.core.LinearSystem) arg1).createRow();
        arg1 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).createRowDimensionPercent(arg2, arg3, Float.intBitsToFloat(bits3));
        return arg1;
    }

    /** createVariable(Ljava/lang/String;Landroidx/constraintlayout/core/SolverVariable$Type;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object createVariable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).variables;
                    l3 = 1L;
                    l1 = l1 + l3;
                    ((api.androidx.constraintlayout.core.Metrics) o0).variables = l1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i0 = i0 + 1;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).increaseTableSize();
                case 4:
                    i0 = 0;
                    o0 = null;
                    arg2 = ((api.androidx.constraintlayout.core.LinearSystem) self).acquireSolverVariable(arg2, o0);
                    ((api.androidx.constraintlayout.core.SolverVariable) arg2).setName(arg1);
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    i0 = i0 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID = i0;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg2).id = i0;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables;
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables = o0;
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables;
                    ((api.java.util.HashMap) o0).put(arg1, arg2);
                    arg1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    arg1 = ((api.androidx.constraintlayout.core.Cache) arg1).mIndexedVariables;
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    ((Object[]) arg1)[i0] = arg2;
                    return arg2;
            }
        }
    }

    /** displayRows()V */
    public static void displayRows(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).displaySolverVariables();
                    o0 = "";
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    o3 = "\n";
                    if (i1 >= i2) { block = 3; continue; }
                case 2:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o0 = ((Object[]) o0)[i1];
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    i1 = i1 + 1;
                    block = 1; continue;
                case 3:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.System.out;
                    ((api.java.io.PrintStream) o1).println(o0);
                    return;
            }
        }
    }

    /** displaySolverVariables()V */
    public static void displaySolverVariables(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i1 = 0;
        o0 = api.java.lang.StringBuilder.$allocate();
        ((api.java.lang.StringBuilder) o0).$init();
        o1 = "Display Rows (";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = "x";
        ((api.java.lang.StringBuilder) o0).append(o1);
        i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
        ((api.java.lang.StringBuilder) o0).append(i1);
        o1 = ")\n";
        ((api.java.lang.StringBuilder) o0).append(o1);
        o0 = ((api.java.lang.StringBuilder) o0).$toString();
        o1 = api.java.lang.System.out;
        ((api.java.io.PrintStream) o1).println(o0);
        return;
    }

    /** enforceBFS(Landroidx/constraintlayout/core/LinearSystem$Row;)I */
    public static int enforceBFS(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o12 = null, o13 = null, o14 = null, o15 = null;
        int i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0, i12 = 0, i13 = 0, i14 = 0, i15 = 0, i16 = 0, i17 = 0, i18 = 0;
        long l6 = 0L, l8 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i2 = 0;
                    o2 = null;
                case 1:
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mNumRows;
                    if (i2 >= i3) { block = 50; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mRows;
                    o3 = ((Object[]) o3)[i2];
                    o4 = ((api.androidx.constraintlayout.core.ArrayRow) o3).variable;
                    o4 = ((api.androidx.constraintlayout.core.SolverVariable) o4).mType;
                    o5 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    if (o4 != o5) { block = 4; continue; }
                case 3:
                    block = 49; continue;
                case 4:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) o3).constantValue);
                    i4 = 0;
                    o4 = null;
                    i3 = bridge.Runtime.cmpg(Float.intBitsToFloat(i3), Float.intBitsToFloat(i4));
                    if (i3 >= 0) { block = 49; continue; }
                case 5:
                    i2 = 0;
                    o2 = null;
                    i3 = 0;
                    o3 = null;
                case 6:
                    if (i2 != 0) { block = 48; continue; }
                case 7:
                    o5 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    l6 = 1L;
                    if (o5 == null) { block = 9; continue; }
                case 8:
                    l8 = ((api.androidx.constraintlayout.core.Metrics) o5).bfs;
                    l8 = l8 + l6;
                    ((api.androidx.constraintlayout.core.Metrics) o5).bfs = l8;
                case 9:
                    i3 = i3 + 1;
                    i8 = 0x7f7fffff;
                    i9 = 0;
                    o9 = null;
                    i10 = -1;
                    i11 = -1;
                    i12 = 0;
                    o12 = null;
                case 10:
                    i13 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mNumRows;
                    i14 = 1;
                    if (i9 >= i13) { block = 41; continue; }
                case 11:
                    o13 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mRows;
                    o13 = ((Object[]) o13)[i9];
                    o15 = ((api.androidx.constraintlayout.core.ArrayRow) o13).variable;
                    o15 = ((api.androidx.constraintlayout.core.SolverVariable) o15).mType;
                    o1 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    if (o15 != o1) { block = 13; continue; }
                case 12:
                    block = 40; continue;
                case 13:
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow) o13).isSimpleDefinition;
                    if (i1 == 0) { block = 15; continue; }
                case 14:
                    block = 40; continue;
                case 15:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) o13).constantValue);
                    i1 = bridge.Runtime.cmpg(Float.intBitsToFloat(i1), Float.intBitsToFloat(i4));
                    if (i1 >= 0) { block = 40; continue; }
                case 16:
                    i1 = api.androidx.constraintlayout.core.LinearSystem.SKIP_COLUMNS;
                    i15 = 9;
                    if (i1 == 0) { block = 29; continue; }
                case 17:
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) o13).variables;
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).getCurrentSize();
                    i14 = 0;
                    o14 = null;
                case 18:
                    if (i14 >= i1) { block = 40; continue; }
                case 19:
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow) o13).variables;
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o6).getVariable(i14);
                    o7 = ((api.androidx.constraintlayout.core.ArrayRow) o13).variables;
                    i7 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o7).get(o6));
                    i16 = bridge.Runtime.cmpg(Float.intBitsToFloat(i7), Float.intBitsToFloat(i4));
                    if (i16 > 0) { block = 21; continue; }
                case 20:
                    block = 28; continue;
                case 21:
                    i5 = 0;
                    o5 = null;
                case 22:
                    if (i5 >= i15) { block = 28; continue; }
                case 23:
                    o15 = ((api.androidx.constraintlayout.core.SolverVariable) o6).strengthVector;
                    i15 = Float.floatToRawIntBits(((float[]) o15)[i5]);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) / Float.intBitsToFloat(i7));
                    i18 = bridge.Runtime.cmpg(Float.intBitsToFloat(i15), Float.intBitsToFloat(i8));
                    if (i18 >= 0) { block = 25; continue; }
                case 24:
                    if (i5 == i12) { block = 26; continue; }
                case 25:
                    if (i5 <= i12) { block = 27; continue; }
                case 26:
                    i8 = ((api.androidx.constraintlayout.core.SolverVariable) o6).id;
                    i12 = i5;
                    i11 = i8;
                    i10 = i9;
                    i8 = i15;
                case 27:
                    i5 = i5 + 1;
                    i15 = 9;
                    block = 22; continue;
                case 28:
                    i14 = i14 + 1;
                    l6 = 1L;
                    i15 = 9;
                    block = 18; continue;
                case 29:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mNumColumns;
                    if (i14 >= i1) { block = 40; continue; }
                case 30:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mCache;
                    o1 = ((api.androidx.constraintlayout.core.Cache) o1).mIndexedVariables;
                    o1 = ((Object[]) o1)[i14];
                    o5 = ((api.androidx.constraintlayout.core.ArrayRow) o13).variables;
                    i5 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o5).get(o1));
                    i6 = bridge.Runtime.cmpg(Float.intBitsToFloat(i5), Float.intBitsToFloat(i4));
                    if (i6 > 0) { block = 32; continue; }
                case 31:
                    i6 = 9;
                    block = 39; continue;
                case 32:
                    i6 = 9;
                    i7 = 0;
                    o7 = null;
                case 33:
                    if (i7 >= i6) { block = 39; continue; }
                case 34:
                    o15 = ((api.androidx.constraintlayout.core.SolverVariable) o1).strengthVector;
                    i15 = Float.floatToRawIntBits(((float[]) o15)[i7]);
                    i15 = Float.floatToRawIntBits(Float.intBitsToFloat(i15) / Float.intBitsToFloat(i5));
                    i17 = bridge.Runtime.cmpg(Float.intBitsToFloat(i15), Float.intBitsToFloat(i8));
                    if (i17 >= 0) { block = 36; continue; }
                case 35:
                    if (i7 == i12) { block = 37; continue; }
                case 36:
                    if (i7 <= i12) { block = 38; continue; }
                case 37:
                    i12 = i7;
                    i10 = i9;
                    i11 = i14;
                    i8 = i15;
                case 38:
                    i7 = i7 + 1;
                    block = 33; continue;
                case 39:
                    i14 = i14 + 1;
                    block = 29; continue;
                case 40:
                    i9 = i9 + 1;
                    l6 = 1L;
                    block = 10; continue;
                case 41:
                    i1 = -1;
                    if (i10 == i1) { block = 45; continue; }
                case 42:
                    o5 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mRows;
                    o5 = ((Object[]) o5)[i10];
                    o6 = ((api.androidx.constraintlayout.core.ArrayRow) o5).variable;
                    ((api.androidx.constraintlayout.core.SolverVariable) o6).definitionId = i1;
                    o1 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o1 == null) { block = 44; continue; }
                case 43:
                    l6 = ((api.androidx.constraintlayout.core.Metrics) o1).pivots;
                    l8 = 1L;
                    l6 = l6 + l8;
                    ((api.androidx.constraintlayout.core.Metrics) o1).pivots = l6;
                case 44:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mCache;
                    o1 = ((api.androidx.constraintlayout.core.Cache) o1).mIndexedVariables;
                    o1 = ((Object[]) o1)[i11];
                    ((api.androidx.constraintlayout.core.ArrayRow) o5).pivot(o1);
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) o5).variable;
                    ((api.androidx.constraintlayout.core.SolverVariable) o1).definitionId = i10;
                    ((api.androidx.constraintlayout.core.SolverVariable) o1).updateReferencesWithNewDefinition(o0, o5);
                    block = 46; continue;
                case 45:
                    i2 = i14;
                case 46:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) o0).mNumColumns;
                    i1 = i1 / 2;
                    if (i3 <= i1) { block = 6; continue; }
                case 47:
                    i2 = i14;
                    block = 6; continue;
                case 48:
                    i1 = i3;
                    block = 51; continue;
                case 49:
                    i2 = i2 + 1;
                    block = 1; continue;
                case 50:
                    i1 = 0;
                    o1 = null;
                case 51:
                    return i1;
            }
        }
    }

    /** getDisplaySize(I)Ljava/lang/String; */
    public static Object getDisplaySize(Object self, int arg1) throws Throwable {
        Object o0 = null, o2 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = arg1 * 4;
                    i0 = arg1 / 1024;
                    i1 = i0 / 1024;
                    o2 = "";
                    if (i1 <= 0) { block = 2; continue; }
                case 1:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o2);
                    ((api.java.lang.StringBuilder) oA1).append(i1);
                    o0 = " Mb";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    return oA1;
                case 2:
                    if (i0 <= 0) { block = 4; continue; }
                case 3:
                    oA1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) oA1).$init();
                    ((api.java.lang.StringBuilder) oA1).append(o2);
                    ((api.java.lang.StringBuilder) oA1).append(i0);
                    o0 = " Kb";
                    ((api.java.lang.StringBuilder) oA1).append(o0);
                    oA1 = ((api.java.lang.StringBuilder) oA1).$toString();
                    return oA1;
                case 4:
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    ((api.java.lang.StringBuilder) o0).append(o2);
                    ((api.java.lang.StringBuilder) o0).append(arg1);
                    oA1 = " bytes";
                    ((api.java.lang.StringBuilder) o0).append(oA1);
                    oA1 = ((api.java.lang.StringBuilder) o0).$toString();
                    return oA1;
            }
        }
    }

    /** getDisplayStrength(I)Ljava/lang/String; */
    public static Object getDisplayStrength(Object self, int arg1) throws Throwable {
        Object oA1 = null;
        int i0 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 1;
                    if (arg1 != i0) { block = 2; continue; }
                case 1:
                    oA1 = "LOW";
                    return oA1;
                case 2:
                    i0 = 2;
                    if (arg1 != i0) { block = 4; continue; }
                case 3:
                    oA1 = "MEDIUM";
                    return oA1;
                case 4:
                    i0 = 3;
                    if (arg1 != i0) { block = 6; continue; }
                case 5:
                    oA1 = "HIGH";
                    return oA1;
                case 6:
                    i0 = 4;
                    if (arg1 != i0) { block = 8; continue; }
                case 7:
                    oA1 = "HIGHEST";
                    return oA1;
                case 8:
                    i0 = 5;
                    if (arg1 != i0) { block = 10; continue; }
                case 9:
                    oA1 = "EQUALITY";
                    return oA1;
                case 10:
                    i0 = 8;
                    if (arg1 != i0) { block = 12; continue; }
                case 11:
                    oA1 = "FIXED";
                    return oA1;
                case 12:
                    i0 = 6;
                    if (arg1 != i0) { block = 14; continue; }
                case 13:
                    oA1 = "BARRIER";
                    return oA1;
                case 14:
                    oA1 = "NONE";
                    return oA1;
            }
        }
    }

    /** getMetrics()Landroidx/constraintlayout/core/Metrics; */
    public static Object getMetrics() throws Throwable {
        Object o0 = null;
        o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
        return o0;
    }

    /** increaseTableSize()V */
    public static void increaseTableSize(Object self) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i2 = 0;
        long l1 = 0L, l2 = 0L, l4 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE;
                    i0 = i0 * 2;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE = i0;
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o0 = api.java.util.Arrays.copyOf$2(o1, i0);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.ArrayRow[].class);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mRows = o0;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o1 = ((api.androidx.constraintlayout.core.Cache) o0).mIndexedVariables;
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE;
                    o1 = api.java.util.Arrays.copyOf$2(o1, i2);
                    o1 = bridge.Runtime.cast(o1, api.androidx.constraintlayout.core.SolverVariable[].class);
                    ((api.androidx.constraintlayout.core.Cache) o0).mIndexedVariables = o1;
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE;
                    o1 = new boolean[i0];
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mAlreadyTestedCandidates = o1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns = i0;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxRows = i0;
                    o1 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o1 == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.androidx.constraintlayout.core.Metrics) o1).tableSizeIncrease;
                    l4 = 1L;
                    l2 = l2 + l4;
                    ((api.androidx.constraintlayout.core.Metrics) o1).tableSizeIncrease = l2;
                    l2 = ((api.androidx.constraintlayout.core.Metrics) o1).maxTableSize;
                    l4 = (long) i0;
                    l2 = api.java.lang.Math.max(l2, l4);
                    ((api.androidx.constraintlayout.core.Metrics) o1).maxTableSize = l2;
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).maxTableSize;
                    ((api.androidx.constraintlayout.core.Metrics) o0).lastTableSize = l1;
                case 2:
                    return;
            }
        }
    }

    /** optimize(Landroidx/constraintlayout/core/LinearSystem$Row;Z)I */
    public static int optimize(Object self, Object arg1, int arg2) throws Throwable {
        Object o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o9 = null, o10 = null, o11 = null, oA2 = null;
        int i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0, i7 = 0, i8 = 0, i9 = 0, i10 = 0, i11 = 0;
        long l0 = 0L, l2 = 0L, l5 = 0L, l9 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    oA2 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    l0 = 1L;
                    if (oA2 == null) { block = 2; continue; }
                case 1:
                    l2 = ((api.androidx.constraintlayout.core.Metrics) oA2).optimize;
                    l2 = l2 + l0;
                    ((api.androidx.constraintlayout.core.Metrics) oA2).optimize = l2;
                case 2:
                    arg2 = 0;
                    oA2 = null;
                    i2 = arg2;
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    if (i2 >= i3) { block = 5; continue; }
                case 4:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mAlreadyTestedCandidates;
                    ((byte[]) o3)[i2] = (byte) arg2;
                    i2 = i2 + 1;
                    block = 3; continue;
                case 5:
                    i2 = arg2;
                    i3 = i2;
                case 6:
                    if (i2 != 0) { block = 34; continue; }
                case 7:
                    o4 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    l5 = ((api.androidx.constraintlayout.core.Metrics) o4).iterations;
                    l5 = l5 + l0;
                    ((api.androidx.constraintlayout.core.Metrics) o4).iterations = l5;
                case 9:
                    i3 = i3 + 1;
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i4 = i4 * 2;
                    if (i3 < i4) { block = 11; continue; }
                case 10:
                    return i3;
                case 11:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem$Row) arg1).getKey();
                    i5 = 1;
                    if (o4 == null) { block = 13; continue; }
                case 12:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mAlreadyTestedCandidates;
                    o6 = ((api.androidx.constraintlayout.core.LinearSystem$Row) arg1).getKey();
                    i6 = ((api.androidx.constraintlayout.core.SolverVariable) o6).id;
                    ((byte[]) o4)[i6] = (byte) i5;
                case 13:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mAlreadyTestedCandidates;
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem$Row) arg1).getPivotCandidate(self, o4);
                    if (o4 == null) { block = 17; continue; }
                case 14:
                    o6 = ((api.androidx.constraintlayout.core.LinearSystem) self).mAlreadyTestedCandidates;
                    i7 = ((api.androidx.constraintlayout.core.SolverVariable) o4).id;
                    i8 = ((byte[]) o6)[i7];
                    if (i8 == 0) { block = 16; continue; }
                case 15:
                    return i3;
                case 16:
                    ((byte[]) o6)[i7] = (byte) i5;
                case 17:
                    if (o4 == null) { block = 33; continue; }
                case 18:
                    i5 = -1;
                    i6 = 0x7f7fffff;
                    i7 = arg2;
                    i8 = i5;
                case 19:
                    i9 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i7 >= i9) { block = 29; continue; }
                case 20:
                    o9 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o9 = ((Object[]) o9)[i7];
                    o10 = ((api.androidx.constraintlayout.core.ArrayRow) o9).variable;
                    o10 = ((api.androidx.constraintlayout.core.SolverVariable) o10).mType;
                    o11 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    if (o10 != o11) { block = 22; continue; }
                case 21:
                    block = 28; continue;
                case 22:
                    i10 = ((api.androidx.constraintlayout.core.ArrayRow) o9).isSimpleDefinition;
                    if (i10 == 0) { block = 24; continue; }
                case 23:
                    block = 28; continue;
                case 24:
                    i10 = ((api.androidx.constraintlayout.core.ArrayRow) o9).hasVariable(o4);
                    if (i10 == 0) { block = 28; continue; }
                case 25:
                    o10 = ((api.androidx.constraintlayout.core.ArrayRow) o9).variables;
                    i10 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o10).get(o4));
                    i11 = 0;
                    o11 = null;
                    i11 = bridge.Runtime.cmpg(Float.intBitsToFloat(i10), Float.intBitsToFloat(i11));
                    if (i11 >= 0) { block = 28; continue; }
                case 26:
                    i9 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) o9).constantValue);
                    i9 = Float.floatToRawIntBits(-Float.intBitsToFloat(i9));
                    i9 = Float.floatToRawIntBits(Float.intBitsToFloat(i9) / Float.intBitsToFloat(i10));
                    i10 = bridge.Runtime.cmpg(Float.intBitsToFloat(i9), Float.intBitsToFloat(i6));
                    if (i10 >= 0) { block = 28; continue; }
                case 27:
                    i8 = i7;
                    i6 = i9;
                case 28:
                    i7 = i7 + 1;
                    block = 19; continue;
                case 29:
                    if (i8 <= i5) { block = 6; continue; }
                case 30:
                    o6 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o6 = ((Object[]) o6)[i8];
                    o7 = ((api.androidx.constraintlayout.core.ArrayRow) o6).variable;
                    ((api.androidx.constraintlayout.core.SolverVariable) o7).definitionId = i5;
                    o5 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o5 == null) { block = 32; continue; }
                case 31:
                    l9 = ((api.androidx.constraintlayout.core.Metrics) o5).pivots;
                    l9 = l9 + l0;
                    ((api.androidx.constraintlayout.core.Metrics) o5).pivots = l9;
                case 32:
                    ((api.androidx.constraintlayout.core.ArrayRow) o6).pivot(o4);
                    o4 = ((api.androidx.constraintlayout.core.ArrayRow) o6).variable;
                    ((api.androidx.constraintlayout.core.SolverVariable) o4).definitionId = i8;
                    ((api.androidx.constraintlayout.core.SolverVariable) o4).updateReferencesWithNewDefinition(self, o6);
                    block = 6; continue;
                case 33:
                    i2 = i5;
                    block = 6; continue;
                case 34:
                    return i3;
            }
        }
    }

    /** releaseRows()V */
    public static void releaseRows(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    i1 = 0;
                    o1 = null;
                    i2 = 0;
                    o2 = null;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i2 >= i0) { block = 9; continue; }
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o0 = ((Object[]) o0)[i2];
                    if (o0 == null) { block = 4; continue; }
                case 3:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o3 = ((api.androidx.constraintlayout.core.Cache) o3).optimizedArrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o3).release(o0);
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    ((Object[]) o0)[i2] = o1;
                    i2 = i2 + 1;
                    block = 1; continue;
                case 5:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i2 >= i0) { block = 9; continue; }
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o0 = ((Object[]) o0)[i2];
                    if (o0 == null) { block = 8; continue; }
                case 7:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o3 = ((api.androidx.constraintlayout.core.Cache) o3).arrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o3).release(o0);
                case 8:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    ((Object[]) o0)[i2] = o1;
                    i2 = i2 + 1;
                    block = 5; continue;
                case 9:
                    return;
            }
        }
    }

    /** addCenterPoint(Landroidx/constraintlayout/core/widgets/ConstraintWidget;Landroidx/constraintlayout/core/widgets/ConstraintWidget;FI)V */
    public static void addCenterPoint(Object self, Object arg1, Object arg2, float arg3, int arg4) throws Throwable {
        int bits3 = Float.floatToRawIntBits(arg3);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null, o9 = null, o10 = null, o11 = null, o13 = null;
        int i4 = 0, i7 = 0, i10 = 0, i12 = 0;
        long l3 = 0L, l4 = 0L, l7 = 0L, l14 = 0L, lA2 = 0L;
        o0 = self;
        o1 = arg1;
        o2 = arg2;
        o3 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.LEFT;
        o4 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getAnchor(o3);
        o6 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o4);
        o4 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.TOP;
        o5 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getAnchor(o4);
        o8 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o5);
        o5 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.RIGHT;
        o7 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getAnchor(o5);
        o13 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o7);
        o7 = api.androidx.constraintlayout.core.widgets.ConstraintAnchor$Type.BOTTOM;
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o1).getAnchor(o7);
        o9 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o1);
        o1 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(o3);
        o1 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o1);
        o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(o4);
        o10 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o3);
        o3 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(o5);
        o3 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o3);
        o2 = ((api.androidx.constraintlayout.core.widgets.ConstraintWidget) o2).getAnchor(o7);
        o11 = ((api.androidx.constraintlayout.core.LinearSystem) o0).createObjectVariable(o2);
        o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
        i4 = bits3;
        l4 = Double.doubleToRawLongBits((double) Float.intBitsToFloat(i4));
        l14 = Double.doubleToRawLongBits(api.java.lang.Math.sin(Double.longBitsToDouble(l4)));
        i7 = arg4;
        arg1 = o3;
        lA2 = l4;
        l3 = Double.doubleToRawLongBits((double) i7);
        l14 = Double.doubleToRawLongBits(Double.longBitsToDouble(l14) * Double.longBitsToDouble(l3));
        i12 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l14));
        o7 = o2;
        ((api.androidx.constraintlayout.core.ArrayRow) o7).createRowWithAngle(o8, o9, o10, o11, Float.intBitsToFloat(i12));
        ((api.androidx.constraintlayout.core.LinearSystem) o0).addConstraint(o2);
        o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
        l7 = Double.doubleToRawLongBits(api.java.lang.Math.cos(Double.longBitsToDouble(lA2)));
        l7 = Double.doubleToRawLongBits(Double.longBitsToDouble(l7) * Double.longBitsToDouble(l3));
        i10 = Float.floatToRawIntBits((float) Double.longBitsToDouble(l7));
        o5 = o2;
        o7 = o13;
        o8 = o1;
        o9 = arg1;
        ((api.androidx.constraintlayout.core.ArrayRow) o5).createRowWithAngle(o6, o7, o8, o9, Float.intBitsToFloat(i10));
        ((api.androidx.constraintlayout.core.LinearSystem) o0).addConstraint(o2);
        return;
    }

    /** addCentering(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;IFLandroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;II)V */
    public static void addCentering(Object self, Object arg1, Object arg2, int arg3, float arg4, Object arg5, Object arg6, int arg7, int arg8) throws Throwable {
        int bits4 = Float.floatToRawIntBits(arg4);
        Object o0 = null, o2 = null, o3 = null, o4 = null, o7 = null, o8 = null, o10 = null;
        int i1 = 0, i2 = 0, i5 = 0, i6 = 0, i9 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = self;
                    i1 = arg8;
                    o10 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
                    o2 = o10;
                    o3 = arg1;
                    o4 = arg2;
                    i5 = arg3;
                    i6 = bits4;
                    o7 = arg5;
                    o8 = arg6;
                    i9 = arg7;
                    ((api.androidx.constraintlayout.core.ArrayRow) o2).createRowCentering(o3, o4, i5, Float.intBitsToFloat(i6), o7, o8, i9);
                    i2 = 8;
                    if (i1 == i2) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.ArrayRow) o10).addError(self, i1);
                case 2:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(o10);
                    return;
            }
        }
    }

    /** addConstraint(Landroidx/constraintlayout/core/ArrayRow;)V */
    public static void addConstraint(Object self, Object arg1) throws Throwable {
        Object o0 = null, o3 = null, o4 = null;
        int i0 = 0, i3 = 0, i4 = 0, i5 = 0;
        long l1 = 0L, l3 = 0L, l5 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return;
                case 2:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    l1 = 1L;
                    if (o0 == null) { block = 5; continue; }
                case 3:
                    l3 = ((api.androidx.constraintlayout.core.Metrics) o0).constraints;
                    l3 = l3 + l1;
                    ((api.androidx.constraintlayout.core.Metrics) o0).constraints = l3;
                    i3 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).isSimpleDefinition;
                    if (i3 == 0) { block = 5; continue; }
                case 4:
                    l3 = ((api.androidx.constraintlayout.core.Metrics) o0).simpleconstraints;
                    l3 = l3 + l1;
                    ((api.androidx.constraintlayout.core.Metrics) o0).simpleconstraints = l3;
                case 5:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    i3 = 1;
                    i0 = i0 + i3;
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxRows;
                    if (i0 >= i4) { block = 7; continue; }
                case 6:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i0 = i0 + i3;
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns;
                    if (i0 < i4) { block = 8; continue; }
                case 7:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).increaseTableSize();
                case 8:
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).isSimpleDefinition;
                    if (i0 != 0) { block = 29; continue; }
                case 9:
                    ((api.androidx.constraintlayout.core.ArrayRow) arg1).updateFromSystem(self);
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).isEmpty();
                    if (i0 == 0) { block = 11; continue; }
                case 10:
                    return;
                case 11:
                    ((api.androidx.constraintlayout.core.ArrayRow) arg1).ensurePositiveConstant();
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).chooseSubject(self);
                    if (i0 == 0) { block = 25; continue; }
                case 12:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createExtraVariable();
                    ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable = o0;
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addRow(arg1);
                    i5 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    i4 = i4 + i3;
                    if (i5 != i4) { block = 25; continue; }
                case 13:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mTempGoal;
                    ((api.androidx.constraintlayout.core.LinearSystem$Row) o4).initFromRow(arg1);
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mTempGoal;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).optimize(o4, i3);
                    i4 = ((api.androidx.constraintlayout.core.SolverVariable) o0).definitionId;
                    i5 = -1;
                    if (i4 != i5) { block = 26; continue; }
                case 14:
                    o4 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    if (o4 != o0) { block = 19; continue; }
                case 15:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).pickPivot(o0);
                    if (o0 == null) { block = 19; continue; }
                case 16:
                    o4 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o4 == null) { block = 18; continue; }
                case 17:
                    l5 = ((api.androidx.constraintlayout.core.Metrics) o4).pivots;
                    l5 = l5 + l1;
                    ((api.androidx.constraintlayout.core.Metrics) o4).pivots = l5;
                case 18:
                    ((api.androidx.constraintlayout.core.ArrayRow) arg1).pivot(o0);
                case 19:
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).isSimpleDefinition;
                    if (i0 != 0) { block = 21; continue; }
                case 20:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).updateReferencesWithNewDefinition(self, arg1);
                case 21:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    if (i0 == 0) { block = 23; continue; }
                case 22:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).optimizedArrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o0).release(arg1);
                    block = 24; continue;
                case 23:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).arrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o0).release(arg1);
                case 24:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    i0 = i0 - i3;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows = i0;
                    block = 26; continue;
                case 25:
                    i3 = 0;
                    o3 = null;
                case 26:
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).hasKeyVariable();
                    if (i0 != 0) { block = 28; continue; }
                case 27:
                    return;
                case 28:
                    if (i3 != 0) { block = 30; continue; }
                case 29:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addRow(arg1);
                case 30:
                    return;
            }
        }
    }

    /** addEquality(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;II)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object addEquality(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.USE_BASIC_SYNONYMS;
                    i1 = 8;
                    if (i0 == 0) { block = 5; continue; }
                case 1:
                    if (arg4 != i1) { block = 5; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).isFinalValue;
                    if (i0 == 0) { block = 5; continue; }
                case 3:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).definitionId;
                    i2 = -1;
                    if (i0 != i2) { block = 5; continue; }
                case 4:
                    iA2 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) arg2).computedValue);
                    arg3 = Float.floatToRawIntBits((float) arg3);
                    iA2 = Float.floatToRawIntBits(Float.intBitsToFloat(iA2) + Float.intBitsToFloat(arg3));
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).setFinalValue(self, Float.intBitsToFloat(iA2));
                    iA1 = 0;
                    arg1 = null;
                    return arg1;
                case 5:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).createRowEquals(arg1, arg2, arg3);
                    if (arg4 == i1) { block = 7; continue; }
                case 6:
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).addError(self, arg4);
                case 7:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(o0);
                    return o0;
            }
        }
    }

    /** addEquality(Landroidx/constraintlayout/core/SolverVariable;I)V */
    public static void addEquality$2(Object self, Object arg1, int arg2) throws Throwable {
        Object o0 = null, o1 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.USE_BASIC_SYNONYMS;
                    i1 = -1;
                    i2 = 1;
                    if (i0 == 0) { block = 10; continue; }
                case 1:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).definitionId;
                    if (i0 != i1) { block = 10; continue; }
                case 2:
                    arg2 = Float.floatToRawIntBits((float) arg2);
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).setFinalValue(self, Float.intBitsToFloat(arg2));
                    i0 = 0;
                    o0 = null;
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    i1 = i1 + i2;
                    if (i0 >= i1) { block = 9; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o1 = ((api.androidx.constraintlayout.core.Cache) o1).mIndexedVariables;
                    o1 = ((Object[]) o1)[i0];
                    if (o1 == null) { block = 8; continue; }
                case 5:
                    i3 = ((api.androidx.constraintlayout.core.SolverVariable) o1).isSynonym;
                    if (i3 == 0) { block = 8; continue; }
                case 6:
                    i3 = ((api.androidx.constraintlayout.core.SolverVariable) o1).synonym;
                    i4 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).id;
                    if (i3 != i4) { block = 8; continue; }
                case 7:
                    i3 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) o1).synonymDelta);
                    i3 = Float.floatToRawIntBits(Float.intBitsToFloat(i3) + Float.intBitsToFloat(arg2));
                    ((api.androidx.constraintlayout.core.SolverVariable) o1).setFinalValue(self, Float.intBitsToFloat(i3));
                case 8:
                    i0 = i0 + 1;
                    block = 3; continue;
                case 9:
                    return;
                case 10:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).definitionId;
                    if (i0 == i1) { block = 16; continue; }
                case 11:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o0 = ((Object[]) o1)[i0];
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow) o0).isSimpleDefinition;
                    if (i1 == 0) { block = 13; continue; }
                case 12:
                    iA1 = Float.floatToRawIntBits((float) arg2);
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).constantValue = Float.intBitsToFloat(iA1);
                    block = 17; continue;
                case 13:
                    o1 = ((api.androidx.constraintlayout.core.ArrayRow) o0).variables;
                    i1 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o1).getCurrentSize();
                    if (i1 != 0) { block = 15; continue; }
                case 14:
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).isSimpleDefinition = i2;
                    iA1 = Float.floatToRawIntBits((float) arg2);
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).constantValue = Float.intBitsToFloat(iA1);
                    block = 17; continue;
                case 15:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).createRowEquals(arg1, arg2);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(o0);
                    block = 17; continue;
                case 16:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).createRowDefinition(arg1, arg2);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(o0);
                case 17:
                    return;
            }
        }
    }

    /** addGreaterBarrier(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;IZ)V */
    public static void addGreaterBarrier(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i1 = 0;
        oA4 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
        o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createSlackVariable();
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) o0).strength = i1;
        ((api.androidx.constraintlayout.core.ArrayRow) oA4).createRowGreaterThan(arg1, arg2, o0, arg3);
        ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(oA4);
        return;
    }

    /** addGreaterThan(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;II)V */
    public static void addGreaterThan(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).createSlackVariable();
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) o1).strength = i2;
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).createRowGreaterThan(arg1, arg2, o1, arg3);
                    iA1 = 8;
                    if (arg4 == iA1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) o0).variables;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).get(o1));
                    iA2 = -1082130432;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addSingleError(o0, iA1, arg4);
                case 2:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(o0);
                    return;
            }
        }
    }

    /** addLowerBarrier(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;IZ)V */
    public static void addLowerBarrier(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, oA4 = null;
        int i1 = 0;
        oA4 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
        o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createSlackVariable();
        i1 = 0;
        o1 = null;
        ((api.androidx.constraintlayout.core.SolverVariable) o0).strength = i1;
        ((api.androidx.constraintlayout.core.ArrayRow) oA4).createRowLowerThan(arg1, arg2, o0, arg3);
        ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(oA4);
        return;
    }

    /** addLowerThan(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;II)V */
    public static void addLowerThan(Object self, Object arg1, Object arg2, int arg3, int arg4) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i2 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).createSlackVariable();
                    i2 = 0;
                    o2 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) o1).strength = i2;
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).createRowLowerThan(arg1, arg2, o1, arg3);
                    iA1 = 8;
                    if (arg4 == iA1) { block = 2; continue; }
                case 1:
                    arg1 = ((api.androidx.constraintlayout.core.ArrayRow) o0).variables;
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) arg1).get(o1));
                    iA2 = -1082130432;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) * Float.intBitsToFloat(iA2));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addSingleError(o0, iA1, arg4);
                case 2:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(o0);
                    return;
            }
        }
    }

    /** addRatio(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;FI)V */
    public static void addRatio(Object self, Object arg1, Object arg2, Object arg3, Object arg4, float arg5, int arg6) throws Throwable {
        int bits5 = Float.floatToRawIntBits(arg5);
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o6 = null;
        int i5 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o6 = ((api.androidx.constraintlayout.core.LinearSystem) self).createRow();
                    o0 = o6;
                    o1 = arg1;
                    o2 = arg2;
                    o3 = arg3;
                    o4 = arg4;
                    i5 = bits5;
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).createRowDimensionRatio(o1, o2, o3, o4, Float.intBitsToFloat(i5));
                    iA1 = 8;
                    if (arg6 == iA1) { block = 2; continue; }
                case 1:
                    ((api.androidx.constraintlayout.core.ArrayRow) o6).addError(self, arg6);
                case 2:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addConstraint(o6);
                    return;
            }
        }
    }

    /** addSingleError(Landroidx/constraintlayout/core/ArrayRow;II)V */
    public static void addSingleError$2(Object self, Object arg1, int arg2, int arg3) throws Throwable {
        Object o0 = null, oA3 = null;
        int i0 = 0;
        i0 = 0;
        o0 = null;
        oA3 = ((api.androidx.constraintlayout.core.LinearSystem) self).createErrorVariable(arg3, o0);
        ((api.androidx.constraintlayout.core.ArrayRow) arg1).addSingleError(oA3, arg2);
        return;
    }

    /** addSynonym(Landroidx/constraintlayout/core/SolverVariable;Landroidx/constraintlayout/core/SolverVariable;I)V */
    public static void addSynonym(Object self, Object arg1, Object arg2, int arg3) throws Throwable {
        Object oA3 = null;
        int i0 = 0, i1 = 0, iA1 = 0, iA2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).definitionId;
                    i1 = -1;
                    if (i0 != i1) { block = 7; continue; }
                case 1:
                    if (arg3 != 0) { block = 7; continue; }
                case 2:
                    arg3 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).isSynonym;
                    if (arg3 == 0) { block = 4; continue; }
                case 3:
                    oA3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    oA3 = ((api.androidx.constraintlayout.core.Cache) oA3).mIndexedVariables;
                    iA2 = ((api.androidx.constraintlayout.core.SolverVariable) arg2).synonym;
                    arg2 = ((Object[]) oA3)[iA2];
                case 4:
                    arg3 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).isSynonym;
                    if (arg3 == 0) { block = 6; continue; }
                case 5:
                    arg2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    arg2 = ((api.androidx.constraintlayout.core.Cache) arg2).mIndexedVariables;
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariable) arg1).synonym;
                    arg1 = ((Object[]) arg2)[iA1];
                    block = 8; continue;
                case 6:
                    arg3 = 0;
                    oA3 = null;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg1).setSynonym(self, arg2, Float.intBitsToFloat(arg3));
                    block = 8; continue;
                case 7:
                    i0 = 8;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).addEquality(arg1, arg2, arg3, i0);
                case 8:
                    return;
            }
        }
    }

    /** cleanupRows()V */
    public static void cleanupRows(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o4 = null, o6 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0, i6 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                case 1:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i0 >= i1) { block = 12; continue; }
                case 2:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o1 = ((Object[]) o1)[i0];
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) o1).variables;
                    i2 = ((api.androidx.constraintlayout.core.ArrayRow$ArrayRowVariables) o2).getCurrentSize();
                    i3 = 1;
                    if (i2 != 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.ArrayRow) o1).isSimpleDefinition = i3;
                case 4:
                    i2 = ((api.androidx.constraintlayout.core.ArrayRow) o1).isSimpleDefinition;
                    if (i2 == 0) { block = 11; continue; }
                case 5:
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) o1).variable;
                    i4 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) o1).constantValue);
                    ((api.androidx.constraintlayout.core.SolverVariable) o2).computedValue = Float.intBitsToFloat(i4);
                    ((api.androidx.constraintlayout.core.SolverVariable) o2).removeFromRow(o1);
                    i2 = i0;
                case 6:
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    i5 = i4 + -1;
                    if (i2 >= i5) { block = 8; continue; }
                case 7:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    i5 = i2 + 1;
                    o6 = ((Object[]) o4)[i5];
                    ((Object[]) o4)[i2] = o6;
                    i2 = i5;
                    block = 6; continue;
                case 8:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    i5 = i4 + -1;
                    i6 = 0;
                    o6 = null;
                    ((Object[]) o2)[i5] = o6;
                    i4 = i4 + -1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows = i4;
                    i0 = i0 + -1;
                    i2 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    if (i2 == 0) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).optimizedArrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o2).release(o1);
                    block = 11; continue;
                case 10:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).arrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o2).release(o1);
                case 11:
                    i0 = i0 + i3;
                    block = 1; continue;
                case 12:
                    return;
            }
        }
    }

    /** createErrorVariable(ILjava/lang/String;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object createErrorVariable(Object self, int arg1, Object arg2) throws Throwable {
        Object o0 = null, oA1 = null;
        int i0 = 0, i1 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).errors;
                    l3 = 1L;
                    l1 = l1 + l3;
                    ((api.androidx.constraintlayout.core.Metrics) o0).errors = l1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i0 = i0 + 1;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).increaseTableSize();
                case 4:
                    o0 = api.androidx.constraintlayout.core.SolverVariable$Type.ERROR;
                    arg2 = ((api.androidx.constraintlayout.core.LinearSystem) self).acquireSolverVariable(o0, arg2);
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    i0 = i0 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID = i0;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg2).id = i0;
                    ((api.androidx.constraintlayout.core.SolverVariable) arg2).strength = arg1;
                    oA1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    oA1 = ((api.androidx.constraintlayout.core.Cache) oA1).mIndexedVariables;
                    ((Object[]) oA1)[i0] = arg2;
                    oA1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    ((api.androidx.constraintlayout.core.LinearSystem$Row) oA1).addError(arg2);
                    return arg2;
            }
        }
    }

    /** createExtraVariable()Landroidx/constraintlayout/core/SolverVariable; */
    public static Object createExtraVariable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).extravariables;
                    l3 = 1L;
                    l1 = l1 + l3;
                    ((api.androidx.constraintlayout.core.Metrics) o0).extravariables = l1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i0 = i0 + 1;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).increaseTableSize();
                case 4:
                    o0 = api.androidx.constraintlayout.core.SolverVariable$Type.SLACK;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).acquireSolverVariable(o0, o1);
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID = i1;
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i2 = i2 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns = i2;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).id = i1;
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).mIndexedVariables;
                    ((Object[]) o2)[i1] = o0;
                    return o0;
            }
        }
    }

    /** createObjectVariable(Ljava/lang/Object;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object createObjectVariable(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    return o0;
                case 2:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i1 = i1 + 1;
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns;
                    if (i1 < i2) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).increaseTableSize();
                case 4:
                    i1 = (arg1 instanceof api.androidx.constraintlayout.core.widgets.ConstraintAnchor ? 1 : 0);
                    if (i1 == 0) { block = 13; continue; }
                case 5:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    o0 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getSolverVariable();
                    if (o0 != null) { block = 7; continue; }
                case 6:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).resetSolverVariable(o0);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getSolverVariable();
                    o0 = arg1;
                case 7:
                    iA1 = ((api.androidx.constraintlayout.core.SolverVariable) o0).id;
                    i1 = -1;
                    if (iA1 == i1) { block = 10; continue; }
                case 8:
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    if (iA1 > i2) { block = 10; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).mIndexedVariables;
                    o2 = ((Object[]) o2)[iA1];
                    if (o2 != null) { block = 13; continue; }
                case 10:
                    if (iA1 == i1) { block = 12; continue; }
                case 11:
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).reset();
                case 12:
                    iA1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    iA1 = iA1 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID = iA1;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns = i1;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).id = iA1;
                    o1 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).mType = o1;
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o1 = ((api.androidx.constraintlayout.core.Cache) o1).mIndexedVariables;
                    ((Object[]) o1)[iA1] = o0;
                case 13:
                    return o0;
            }
        }
    }

    /** createRow()Landroidx/constraintlayout/core/ArrayRow; */
    public static Object createRow(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    l1 = 1L;
                    if (i0 == 0) { block = 4; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).optimizedArrayRowPool;
                    o0 = ((api.androidx.constraintlayout.core.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.ArrayRow.class);
                    if (o0 != null) { block = 3; continue; }
                case 2:
                    o0 = api.androidx.constraintlayout.core.LinearSystem$ValuesRow.$allocate();
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    ((api.androidx.constraintlayout.core.LinearSystem$ValuesRow) o0).$init(self, o3);
                    l3 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ARRAY_ROW_CREATION;
                    l3 = l3 + l1;
                    api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ARRAY_ROW_CREATION = l3;
                    block = 7; continue;
                case 3:
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).reset();
                    block = 7; continue;
                case 4:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).arrayRowPool;
                    o0 = ((api.androidx.constraintlayout.core.Pools$Pool) o0).acquire();
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.ArrayRow.class);
                    if (o0 != null) { block = 6; continue; }
                case 5:
                    o0 = api.androidx.constraintlayout.core.ArrayRow.$allocate();
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).$init(o3);
                    l3 = api.androidx.constraintlayout.core.LinearSystem.ARRAY_ROW_CREATION;
                    l3 = l3 + l1;
                    api.androidx.constraintlayout.core.LinearSystem.ARRAY_ROW_CREATION = l3;
                    block = 7; continue;
                case 6:
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).reset();
                case 7:
                    api.androidx.constraintlayout.core.SolverVariable.increaseErrorId();
                    return o0;
            }
        }
    }

    /** createSlackVariable()Landroidx/constraintlayout/core/SolverVariable; */
    public static Object createSlackVariable(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).slackvariables;
                    l3 = 1L;
                    l1 = l1 + l3;
                    ((api.androidx.constraintlayout.core.Metrics) o0).slackvariables = l1;
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i0 = i0 + 1;
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns;
                    if (i0 < i1) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).increaseTableSize();
                case 4:
                    o0 = api.androidx.constraintlayout.core.SolverVariable$Type.SLACK;
                    i1 = 0;
                    o1 = null;
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).acquireSolverVariable(o0, o1);
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    i1 = i1 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID = i1;
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    i2 = i2 + 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns = i2;
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).id = i1;
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o2 = ((api.androidx.constraintlayout.core.Cache) o2).mIndexedVariables;
                    ((Object[]) o2)[i1] = o0;
                    return o0;
            }
        }
    }

    /** displayReadableRows()V */
    public static void displayReadableRows(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null, o6 = null, o7 = null, o8 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i7 = 0, i8 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).displaySolverVariables();
                    o0 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o0).$init();
                    o1 = " num vars ";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    ((api.java.lang.StringBuilder) o0).append(i1);
                    o1 = "\n";
                    ((api.java.lang.StringBuilder) o0).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o0).$toString();
                    i2 = 0;
                    o2 = null;
                    i3 = i2;
                case 1:
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    i4 = i4 + 1;
                    o5 = " = ";
                    o6 = "] => ";
                    if (i3 >= i4) { block = 6; continue; }
                case 2:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o4 = ((api.androidx.constraintlayout.core.Cache) o4).mIndexedVariables;
                    o4 = ((Object[]) o4)[i3];
                    if (o4 == null) { block = 5; continue; }
                case 3:
                    i7 = ((api.androidx.constraintlayout.core.SolverVariable) o4).isFinalValue;
                    if (i7 == 0) { block = 5; continue; }
                case 4:
                    o7 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o7).$init();
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    o0 = " $[";
                    ((api.java.lang.StringBuilder) o7).append(o0);
                    ((api.java.lang.StringBuilder) o7).append(i3);
                    ((api.java.lang.StringBuilder) o7).append(o6);
                    ((api.java.lang.StringBuilder) o7).append$2(o4);
                    ((api.java.lang.StringBuilder) o7).append(o5);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) o4).computedValue);
                    ((api.java.lang.StringBuilder) o7).append(Float.intBitsToFloat(i0));
                    ((api.java.lang.StringBuilder) o7).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o7).$toString();
                case 5:
                    i3 = i3 + 1;
                    block = 1; continue;
                case 6:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    ((api.java.lang.StringBuilder) o3).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    i3 = i2;
                case 7:
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
                    i4 = i4 + 1;
                    if (i3 >= i4) { block = 12; continue; }
                case 8:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o4 = ((api.androidx.constraintlayout.core.Cache) o4).mIndexedVariables;
                    o7 = ((Object[]) o4)[i3];
                    if (o7 == null) { block = 11; continue; }
                case 9:
                    i8 = ((api.androidx.constraintlayout.core.SolverVariable) o7).isSynonym;
                    if (i8 == 0) { block = 11; continue; }
                case 10:
                    i8 = ((api.androidx.constraintlayout.core.SolverVariable) o7).synonym;
                    o4 = ((Object[]) o4)[i8];
                    o8 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o8).$init();
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    o0 = " ~[";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    ((api.java.lang.StringBuilder) o8).append(i3);
                    ((api.java.lang.StringBuilder) o8).append(o6);
                    ((api.java.lang.StringBuilder) o8).append$2(o7);
                    ((api.java.lang.StringBuilder) o8).append(o5);
                    ((api.java.lang.StringBuilder) o8).append$2(o4);
                    o0 = " + ";
                    ((api.java.lang.StringBuilder) o8).append(o0);
                    i0 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) o7).synonymDelta);
                    ((api.java.lang.StringBuilder) o8).append(Float.intBitsToFloat(i0));
                    ((api.java.lang.StringBuilder) o8).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o8).$toString();
                case 11:
                    i3 = i3 + 1;
                    block = 7; continue;
                case 12:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\n\n #  ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                case 13:
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i2 >= i3) { block = 15; continue; }
                case 14:
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o0 = ((Object[]) o0)[i2];
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) o0).toReadableString();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    o3 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o3).$init();
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = "\n #  ";
                    ((api.java.lang.StringBuilder) o3).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o3).$toString();
                    i2 = i2 + 1;
                    block = 13; continue;
                case 15:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    if (o2 == null) { block = 17; continue; }
                case 16:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = "Goal: ";
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    ((api.java.lang.StringBuilder) o2).append$2(o0);
                    ((api.java.lang.StringBuilder) o2).append(o1);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 17:
                    o1 = api.java.lang.System.out;
                    ((api.java.io.PrintStream) o1).println(o0);
                    return;
            }
        }
    }

    /** displaySystemInformation()V */
    public static void displaySystemInformation(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null, o5 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                    i2 = i1;
                case 1:
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE;
                    if (i1 >= i3) { block = 5; continue; }
                case 2:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o3 = ((Object[]) o3)[i1];
                    if (o3 == null) { block = 4; continue; }
                case 3:
                    i3 = ((api.androidx.constraintlayout.core.ArrayRow) o3).sizeInBytes();
                    i2 = i2 + i3;
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    i1 = i0;
                    i3 = i1;
                case 6:
                    i4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i1 >= i4) { block = 10; continue; }
                case 7:
                    o4 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o4 = ((Object[]) o4)[i1];
                    if (o4 == null) { block = 9; continue; }
                case 8:
                    i4 = ((api.androidx.constraintlayout.core.ArrayRow) o4).sizeInBytes();
                    i3 = i3 + i4;
                case 9:
                    i1 = i1 + 1;
                    block = 6; continue;
                case 10:
                    o1 = api.java.lang.System.out;
                    o4 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o4).$init();
                    o5 = "Linear System -> Table size: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    i5 = ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE;
                    ((api.java.lang.StringBuilder) o4).append(i5);
                    o5 = " (";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    i5 = ((api.androidx.constraintlayout.core.LinearSystem) self).TABLE_SIZE;
                    i5 = i5 * i5;
                    o5 = ((api.androidx.constraintlayout.core.LinearSystem) self).getDisplaySize(i5);
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o5 = ") -- row sizes: ";
                    ((api.java.lang.StringBuilder) o4).append(o5);
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).getDisplaySize(i2);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ", actual size: ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).getDisplaySize(i3);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o2 = " rows: ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o2 = "/";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxRows;
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    o3 = " cols: ";
                    ((api.java.lang.StringBuilder) o4).append(o3);
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    ((api.java.lang.StringBuilder) o4).append(i3);
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mMaxColumns;
                    ((api.java.lang.StringBuilder) o4).append(i2);
                    o2 = " ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    ((api.java.lang.StringBuilder) o4).append(i0);
                    o2 = " occupied cells, ";
                    ((api.java.lang.StringBuilder) o4).append(o2);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).getDisplaySize(i0);
                    ((api.java.lang.StringBuilder) o4).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o4).$toString();
                    ((api.java.io.PrintStream) o1).println(o0);
                    return;
            }
        }
    }

    /** displayVariablesReadableRows()V */
    public static void displayVariablesReadableRows(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null, o4 = null;
        int i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).displaySolverVariables();
                    o0 = "";
                    i1 = 0;
                    o1 = null;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    o3 = "\n";
                    if (i1 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o2 = ((Object[]) o2)[i1];
                    o2 = ((api.androidx.constraintlayout.core.ArrayRow) o2).variable;
                    o2 = ((api.androidx.constraintlayout.core.SolverVariable) o2).mType;
                    o4 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    if (o2 != o4) { block = 4; continue; }
                case 3:
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o0 = ((Object[]) o0)[i1];
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) o0).toReadableString();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                    o2 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o2).$init();
                    ((api.java.lang.StringBuilder) o2).append(o0);
                    ((api.java.lang.StringBuilder) o2).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o2).$toString();
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = api.java.lang.StringBuilder.$allocate();
                    ((api.java.lang.StringBuilder) o1).$init();
                    ((api.java.lang.StringBuilder) o1).append(o0);
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    ((api.java.lang.StringBuilder) o1).append$2(o0);
                    ((api.java.lang.StringBuilder) o1).append(o3);
                    o0 = ((api.java.lang.StringBuilder) o1).$toString();
                    o1 = api.java.lang.System.out;
                    ((api.java.io.PrintStream) o1).println(o0);
                    return;
            }
        }
    }

    /** fillMetrics(Landroidx/constraintlayout/core/Metrics;)V */
    public static void fillMetrics(Object self, Object arg1) throws Throwable {
        api.androidx.constraintlayout.core.LinearSystem.sMetrics = arg1;
        return;
    }

    /** getCache()Landroidx/constraintlayout/core/Cache; */
    public static Object getCache(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
        return o0;
    }

    /** getGoal()Landroidx/constraintlayout/core/LinearSystem$Row; */
    public static Object getGoal(Object self) throws Throwable {
        Object o0 = null;
        o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
        return o0;
    }

    /** getMemoryUsed()I */
    public static int getMemoryUsed(Object self) throws Throwable {
        Object o0 = null, o2 = null;
        int i0 = 0, i1 = 0, i2 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i0 >= i2) { block = 5; continue; }
                case 2:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o2 = ((Object[]) o2)[i0];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    i2 = ((api.androidx.constraintlayout.core.ArrayRow) o2).sizeInBytes();
                    i1 = i1 + i2;
                case 4:
                    i0 = i0 + 1;
                    block = 1; continue;
                case 5:
                    return i1;
            }
        }
    }

    /** getNumEquations()I */
    public static int getNumEquations(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
        return i0;
    }

    /** getNumVariables()I */
    public static int getNumVariables(Object self) throws Throwable {
        int i0 = 0;
        i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID;
        return i0;
    }

    /** getObjectVariableValue(Ljava/lang/Object;)I */
    public static int getObjectVariableValue(Object self, Object arg1) throws Throwable {
        int i0 = 0, iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    arg1 = bridge.Runtime.cast(arg1, api.androidx.constraintlayout.core.widgets.ConstraintAnchor.class);
                    arg1 = ((api.androidx.constraintlayout.core.widgets.ConstraintAnchor) arg1).getSolverVariable();
                    if (arg1 == null) { block = 2; continue; }
                case 1:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) arg1).computedValue);
                    i0 = 0x3f000000;
                    iA1 = Float.floatToRawIntBits(Float.intBitsToFloat(iA1) + Float.intBitsToFloat(i0));
                    iA1 = (int) Float.intBitsToFloat(iA1);
                    return iA1;
                case 2:
                    iA1 = 0;
                    arg1 = null;
                    return iA1;
            }
        }
    }

    /** getRow(I)Landroidx/constraintlayout/core/ArrayRow; */
    public static Object getRow(Object self, int arg1) throws Throwable {
        Object o0 = null, oA1 = null;
        o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
        oA1 = ((Object[]) o0)[arg1];
        return oA1;
    }

    /** getValueFor(Ljava/lang/String;)F */
    public static float getValueFor(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int iA1 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.SolverVariable$Type.UNRESTRICTED;
                    arg1 = ((api.androidx.constraintlayout.core.LinearSystem) self).getVariable(arg1, o0);
                    if (arg1 != null) { block = 2; continue; }
                case 1:
                    iA1 = 0;
                    arg1 = null;
                    return Float.intBitsToFloat(iA1);
                case 2:
                    iA1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.SolverVariable) arg1).computedValue);
                    return Float.intBitsToFloat(iA1);
            }
        }
    }

    /** getVariable(Ljava/lang/String;Landroidx/constraintlayout/core/SolverVariable$Type;)Landroidx/constraintlayout/core/SolverVariable; */
    public static Object getVariable(Object self, Object arg1, Object arg2) throws Throwable {
        Object o0 = null;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables;
                    if (o0 != null) { block = 2; continue; }
                case 1:
                    o0 = api.java.util.HashMap.$allocate();
                    ((api.java.util.HashMap) o0).$init();
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables = o0;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables;
                    o0 = ((api.java.util.HashMap) o0).get(arg1);
                    o0 = bridge.Runtime.cast(o0, api.androidx.constraintlayout.core.SolverVariable.class);
                    if (o0 != null) { block = 4; continue; }
                case 3:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).createVariable(arg1, arg2);
                case 4:
                    return o0;
            }
        }
    }

    /** minimize()V */
    public static void minimize(Object self) throws Throwable {
        Object o0 = null, o3 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    l1 = 1L;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l3 = ((api.androidx.constraintlayout.core.Metrics) o0).minimize;
                    l3 = l3 + l1;
                    ((api.androidx.constraintlayout.core.Metrics) o0).minimize = l3;
                case 2:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem$Row) o0).isEmpty();
                    if (i0 == 0) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).computeValues();
                    return;
                case 4:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).graphOptimizer;
                    if (i0 != 0) { block = 8; continue; }
                case 5:
                    i0 = ((api.androidx.constraintlayout.core.LinearSystem) self).newgraphOptimizer;
                    if (i0 == 0) { block = 7; continue; }
                case 6:
                    block = 8; continue;
                case 7:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).minimizeGoal(o0);
                    block = 18; continue;
                case 8:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o0 == null) { block = 10; continue; }
                case 9:
                    l3 = ((api.androidx.constraintlayout.core.Metrics) o0).graphOptimizer;
                    l3 = l3 + l1;
                    ((api.androidx.constraintlayout.core.Metrics) o0).graphOptimizer = l3;
                case 10:
                    i0 = 0;
                    o0 = null;
                case 11:
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i0 >= i3) { block = 15; continue; }
                case 12:
                    o3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o3 = ((Object[]) o3)[i0];
                    i3 = ((api.androidx.constraintlayout.core.ArrayRow) o3).isSimpleDefinition;
                    if (i3 != 0) { block = 14; continue; }
                case 13:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).minimizeGoal(o0);
                    block = 18; continue;
                case 14:
                    i0 = i0 + 1;
                    block = 11; continue;
                case 15:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o0 == null) { block = 17; continue; }
                case 16:
                    l3 = ((api.androidx.constraintlayout.core.Metrics) o0).fullySolved;
                    l3 = l3 + l1;
                    ((api.androidx.constraintlayout.core.Metrics) o0).fullySolved = l3;
                case 17:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).computeValues();
                case 18:
                    return;
            }
        }
    }

    /** minimizeGoal(Landroidx/constraintlayout/core/LinearSystem$Row;)V */
    public static void minimizeGoal(Object self, Object arg1) throws Throwable {
        Object o0 = null;
        int i0 = 0, i3 = 0;
        long l1 = 0L, l3 = 0L;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    if (o0 == null) { block = 2; continue; }
                case 1:
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).minimizeGoal;
                    l3 = 1L;
                    l1 = l1 + l3;
                    ((api.androidx.constraintlayout.core.Metrics) o0).minimizeGoal = l1;
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).maxVariables;
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns;
                    l3 = (long) i3;
                    l1 = api.java.lang.Math.max(l1, l3);
                    ((api.androidx.constraintlayout.core.Metrics) o0).maxVariables = l1;
                    o0 = api.androidx.constraintlayout.core.LinearSystem.sMetrics;
                    l1 = ((api.androidx.constraintlayout.core.Metrics) o0).maxRows;
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    l3 = (long) i3;
                    l1 = api.java.lang.Math.max(l1, l3);
                    ((api.androidx.constraintlayout.core.Metrics) o0).maxRows = l1;
                case 2:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).enforceBFS(arg1);
                    i0 = 0;
                    o0 = null;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).optimize(arg1, i0);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).computeValues();
                    return;
            }
        }
    }

    /** removeRow(Landroidx/constraintlayout/core/ArrayRow;)V */
    public static void removeRow(Object self, Object arg1) throws Throwable {
        Object o0 = null, o1 = null, o3 = null, o4 = null;
        int i0 = 0, i1 = 0, i2 = 0, i5 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).isSimpleDefinition;
                    if (i0 == 0) { block = 13; continue; }
                case 1:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    if (o0 == null) { block = 13; continue; }
                case 2:
                    i0 = ((api.androidx.constraintlayout.core.SolverVariable) o0).definitionId;
                    i1 = -1;
                    if (i0 == i1) { block = 8; continue; }
                case 3:
                    i1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    i2 = i1 + -1;
                    if (i0 >= i2) { block = 7; continue; }
                case 4:
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    i2 = i0 + 1;
                    o3 = ((Object[]) o1)[i2];
                    o4 = ((api.androidx.constraintlayout.core.ArrayRow) o3).variable;
                    i5 = ((api.androidx.constraintlayout.core.SolverVariable) o4).definitionId;
                    if (i5 != i2) { block = 6; continue; }
                case 5:
                    ((api.androidx.constraintlayout.core.SolverVariable) o4).definitionId = i0;
                case 6:
                    ((Object[]) o1)[i0] = o3;
                    i0 = i2;
                    block = 3; continue;
                case 7:
                    i1 = i1 + -1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows = i1;
                case 8:
                    o0 = ((api.androidx.constraintlayout.core.ArrayRow) arg1).variable;
                    i1 = ((api.androidx.constraintlayout.core.SolverVariable) o0).isFinalValue;
                    if (i1 != 0) { block = 10; continue; }
                case 9:
                    i1 = Float.floatToRawIntBits(((api.androidx.constraintlayout.core.ArrayRow) arg1).constantValue);
                    ((api.androidx.constraintlayout.core.SolverVariable) o0).setFinalValue(self, Float.intBitsToFloat(i1));
                case 10:
                    i0 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    if (i0 == 0) { block = 12; continue; }
                case 11:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).optimizedArrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o0).release(arg1);
                    block = 13; continue;
                case 12:
                    o0 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o0 = ((api.androidx.constraintlayout.core.Cache) o0).arrayRowPool;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o0).release(arg1);
                case 13:
                    return;
            }
        }
    }

    /** reset()V */
    public static void reset(Object self) throws Throwable {
        Object o0 = null, o1 = null, o2 = null, o3 = null;
        int i0 = 0, i1 = 0, i2 = 0, i3 = 0, i4 = 0;
        int block = 0;
        for (;;) {
            switch (block) {
                case 0:
                    i0 = 0;
                    o0 = null;
                    i1 = i0;
                case 1:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o3 = ((api.androidx.constraintlayout.core.Cache) o2).mIndexedVariables;
                    i4 = java.lang.reflect.Array.getLength(o3);
                    if (i1 >= i4) { block = 5; continue; }
                case 2:
                    o2 = ((Object[]) o3)[i1];
                    if (o2 == null) { block = 4; continue; }
                case 3:
                    ((api.androidx.constraintlayout.core.SolverVariable) o2).reset();
                case 4:
                    i1 = i1 + 1;
                    block = 1; continue;
                case 5:
                    o1 = ((api.androidx.constraintlayout.core.Cache) o2).solverVariablePool;
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariables;
                    i3 = ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariablesCount;
                    ((api.androidx.constraintlayout.core.Pools$Pool) o1).releaseAll(o2, i3);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mPoolVariablesCount = i0;
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    o1 = ((api.androidx.constraintlayout.core.Cache) o1).mIndexedVariables;
                    i2 = 0;
                    o2 = null;
                    api.java.util.Arrays.fill(o1, o2);
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mVariables;
                    if (o1 == null) { block = 7; continue; }
                case 6:
                    ((api.java.util.HashMap) o1).clear();
                case 7:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mVariablesID = i0;
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mGoal;
                    ((api.androidx.constraintlayout.core.LinearSystem$Row) o1).clear();
                    i1 = 1;
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumColumns = i1;
                    i1 = i0;
                case 8:
                    i2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows;
                    if (i1 >= i2) { block = 12; continue; }
                case 9:
                    o2 = ((api.androidx.constraintlayout.core.LinearSystem) self).mRows;
                    o2 = ((Object[]) o2)[i1];
                    if (o2 == null) { block = 11; continue; }
                case 10:
                    ((api.androidx.constraintlayout.core.ArrayRow) o2).used = i0;
                case 11:
                    i1 = i1 + 1;
                    block = 8; continue;
                case 12:
                    ((api.androidx.constraintlayout.core.LinearSystem) self).releaseRows();
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mNumRows = i0;
                    i0 = api.androidx.constraintlayout.core.LinearSystem.OPTIMIZED_ENGINE;
                    if (i0 == 0) { block = 14; continue; }
                case 13:
                    o0 = api.androidx.constraintlayout.core.LinearSystem$ValuesRow.$allocate();
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    ((api.androidx.constraintlayout.core.LinearSystem$ValuesRow) o0).$init(self, o1);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mTempGoal = o0;
                    block = 15; continue;
                case 14:
                    o0 = api.androidx.constraintlayout.core.ArrayRow.$allocate();
                    o1 = ((api.androidx.constraintlayout.core.LinearSystem) self).mCache;
                    ((api.androidx.constraintlayout.core.ArrayRow) o0).$init(o1);
                    ((api.androidx.constraintlayout.core.LinearSystem) self).mTempGoal = o0;
                case 15:
                    return;
            }
        }
    }
}
