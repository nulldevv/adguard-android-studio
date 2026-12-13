package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.ArrayRow;
import androidx.constraintlayout.core.Cache;
import androidx.constraintlayout.core.LinearSystem;
import androidx.constraintlayout.core.Metrics;
import androidx.constraintlayout.core.SolverVariable;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.analyzer.ChainRun;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode;
import androidx.constraintlayout.core.widgets.analyzer.HorizontalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.VerticalWidgetRun;
import androidx.constraintlayout.core.widgets.analyzer.WidgetRun;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ConstraintWidget {
    public static final int ANCHOR_BASELINE = 4;
    public static final int ANCHOR_BOTTOM = 3;
    public static final int ANCHOR_LEFT = 0;
    public static final int ANCHOR_RIGHT = 1;
    public static final int ANCHOR_TOP = 2;
    private static final boolean AUTOTAG_CENTER = false;
    public static final int BOTH = 2;
    public static final int CHAIN_PACKED = 2;
    public static final int CHAIN_SPREAD = 0;
    public static final int CHAIN_SPREAD_INSIDE = 1;
    public static float DEFAULT_BIAS = 0.5f;
    static final int DIMENSION_HORIZONTAL = 0;
    static final int DIMENSION_VERTICAL = 1;
    protected static final int DIRECT = 2;
    public static final int GONE = 8;
    public static final int HORIZONTAL = 0;
    public static final int INVISIBLE = 4;
    public static final int MATCH_CONSTRAINT_PERCENT = 2;
    public static final int MATCH_CONSTRAINT_RATIO = 3;
    public static final int MATCH_CONSTRAINT_RATIO_RESOLVED = 4;
    public static final int MATCH_CONSTRAINT_SPREAD = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    protected static final int SOLVER = 1;
    public static final int UNKNOWN = -1;
    private static final boolean USE_WRAP_DIMENSION_FOR_SPREAD = false;
    public static final int VERTICAL = 1;
    public static final int VISIBLE = 0;
    private static final int WRAP = -2;
    public static final int WRAP_BEHAVIOR_HORIZONTAL_ONLY = 1;
    public static final int WRAP_BEHAVIOR_INCLUDED = 0;
    public static final int WRAP_BEHAVIOR_SKIPPED = 3;
    public static final int WRAP_BEHAVIOR_VERTICAL_ONLY = 2;
    private boolean OPTIMIZE_WRAP;
    private boolean OPTIMIZE_WRAP_ON_RESOLVED;
    public WidgetFrame frame;
    private boolean hasBaseline;
    public ChainRun horizontalChainRun;
    public int horizontalGroup;
    public HorizontalWidgetRun horizontalRun;
    private boolean horizontalSolvingPass;
    private boolean inPlaceholder;
    public boolean[] isTerminalWidget;
    protected ArrayList<ConstraintAnchor> mAnchors;
    public ConstraintAnchor mBaseline;
    int mBaselineDistance;
    public ConstraintAnchor mBottom;
    boolean mBottomHasCentered;
    public ConstraintAnchor mCenter;
    ConstraintAnchor mCenterX;
    ConstraintAnchor mCenterY;
    private float mCircleConstraintAngle;
    private Object mCompanionWidget;
    private int mContainerItemSkip;
    private String mDebugName;
    public float mDimensionRatio;
    protected int mDimensionRatioSide;
    int mDistToBottom;
    int mDistToLeft;
    int mDistToRight;
    int mDistToTop;
    boolean mGroupsToSolver;
    int mHeight;
    private int mHeightOverride;
    float mHorizontalBiasPercent;
    boolean mHorizontalChainFixedPosition;
    int mHorizontalChainStyle;
    ConstraintWidget mHorizontalNextWidget;
    public int mHorizontalResolution;
    boolean mHorizontalWrapVisited;
    private boolean mInVirtualLayout;
    public boolean mIsHeightWrapContent;
    private boolean[] mIsInBarrier;
    public boolean mIsWidthWrapContent;
    private int mLastHorizontalMeasureSpec;
    private int mLastVerticalMeasureSpec;
    public ConstraintAnchor mLeft;
    boolean mLeftHasCentered;
    public ConstraintAnchor[] mListAnchors;
    public DimensionBehaviour[] mListDimensionBehaviors;
    protected ConstraintWidget[] mListNextMatchConstraintsWidget;
    public int mMatchConstraintDefaultHeight;
    public int mMatchConstraintDefaultWidth;
    public int mMatchConstraintMaxHeight;
    public int mMatchConstraintMaxWidth;
    public int mMatchConstraintMinHeight;
    public int mMatchConstraintMinWidth;
    public float mMatchConstraintPercentHeight;
    public float mMatchConstraintPercentWidth;
    private int[] mMaxDimension;
    private boolean mMeasureRequested;
    protected int mMinHeight;
    protected int mMinWidth;
    protected ConstraintWidget[] mNextChainWidget;
    protected int mOffsetX;
    protected int mOffsetY;
    public ConstraintWidget mParent;
    int mRelX;
    int mRelY;
    float mResolvedDimensionRatio;
    int mResolvedDimensionRatioSide;
    boolean mResolvedHasRatio;
    public int[] mResolvedMatchConstraintDefault;
    public ConstraintAnchor mRight;
    boolean mRightHasCentered;
    public ConstraintAnchor mTop;
    boolean mTopHasCentered;
    private String mType;
    float mVerticalBiasPercent;
    boolean mVerticalChainFixedPosition;
    int mVerticalChainStyle;
    ConstraintWidget mVerticalNextWidget;
    public int mVerticalResolution;
    boolean mVerticalWrapVisited;
    private int mVisibility;
    public float[] mWeight;
    int mWidth;
    private int mWidthOverride;
    private int mWrapBehaviorInParent;

    /* JADX INFO: renamed from: mX */
    protected int f7395mX;

    /* JADX INFO: renamed from: mY */
    protected int f7396mY;
    public boolean measured;
    private boolean resolvedHorizontal;
    private boolean resolvedVertical;
    public WidgetRun[] run;
    public String stringId;
    public ChainRun verticalChainRun;
    public int verticalGroup;
    public VerticalWidgetRun verticalRun;
    private boolean verticalSolvingPass;

    /* JADX INFO: renamed from: androidx.constraintlayout.core.widgets.ConstraintWidget$1 */
    public static /* synthetic */ class C23511 {

        /* JADX INFO: renamed from: $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintAnchor$Type */
        static final /* synthetic */ int[] f7397x6930e354;

        /* JADX INFO: renamed from: $SwitchMap$androidx$constraintlayout$core$widgets$ConstraintWidget$DimensionBehaviour */
        static final /* synthetic */ int[] f7398x6d00e4a2;

        static {
            int[] iArr = new int[DimensionBehaviour.values().length];
            f7398x6d00e4a2 = iArr;
            try {
                iArr[DimensionBehaviour.FIXED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f7398x6d00e4a2[DimensionBehaviour.WRAP_CONTENT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f7398x6d00e4a2[DimensionBehaviour.MATCH_PARENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f7398x6d00e4a2[DimensionBehaviour.MATCH_CONSTRAINT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[ConstraintAnchor.Type.values().length];
            f7397x6930e354 = iArr2;
            try {
                iArr2[ConstraintAnchor.Type.LEFT.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.TOP.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.RIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.BOTTOM.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.BASELINE.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.CENTER.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.CENTER_X.ordinal()] = 7;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.CENTER_Y.ordinal()] = 8;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                f7397x6930e354[ConstraintAnchor.Type.NONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused13) {
            }
        }
    }

    public enum DimensionBehaviour {
        FIXED,
        WRAP_CONTENT,
        MATCH_CONSTRAINT,
        MATCH_PARENT
    }

    public ConstraintWidget() {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.f7395mX = 0;
        this.f7396mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f9 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f9;
        this.mVerticalBiasPercent = f9;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
    }

    private void addAnchors() {
        this.mAnchors.add(this.mLeft);
        this.mAnchors.add(this.mTop);
        this.mAnchors.add(this.mRight);
        this.mAnchors.add(this.mBottom);
        this.mAnchors.add(this.mCenterX);
        this.mAnchors.add(this.mCenterY);
        this.mAnchors.add(this.mCenter);
        this.mAnchors.add(this.mBaseline);
    }

    /* JADX WARN: Code duplicated, block: B:104:0x0197  */
    /* JADX WARN: Code duplicated, block: B:107:0x01cd  */
    /* JADX WARN: Code duplicated, block: B:109:0x01d4  */
    /* JADX WARN: Code duplicated, block: B:235:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:237:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:243:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:245:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:252:0x040d  */
    /* JADX WARN: Code duplicated, block: B:261:0x042f  */
    /* JADX WARN: Code duplicated, block: B:271:0x0447  */
    /* JADX WARN: Code duplicated, block: B:274:0x044d  */
    /* JADX WARN: Code duplicated, block: B:275:0x044f A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:278:0x0455 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:281:0x045a  */
    /* JADX WARN: Code duplicated, block: B:284:0x0460  */
    /* JADX WARN: Code duplicated, block: B:286:0x0464  */
    /* JADX WARN: Code duplicated, block: B:289:0x0469  */
    /* JADX WARN: Code duplicated, block: B:291:0x046d  */
    /* JADX WARN: Code duplicated, block: B:293:0x0470  */
    /* JADX WARN: Code duplicated, block: B:296:0x0477  */
    /* JADX WARN: Code duplicated, block: B:298:0x047d A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:302:0x0485  */
    /* JADX WARN: Code duplicated, block: B:305:0x0497  */
    /* JADX WARN: Code duplicated, block: B:307:0x049b  */
    /* JADX WARN: Code duplicated, block: B:308:0x04a0  */
    /* JADX WARN: Code duplicated, block: B:310:0x04a3  */
    /* JADX WARN: Code duplicated, block: B:312:0x04a9 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:31:0x008c  */
    /* JADX WARN: Code duplicated, block: B:320:0x04c4  */
    /* JADX WARN: Code duplicated, block: B:38:0x00a1  */
    /* JADX WARN: Code duplicated, block: B:40:0x00a6  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b2 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:45:0x00b4 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:48:0x00bf A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:49:0x00c1  */
    /* JADX WARN: Code duplicated, block: B:51:0x00ca  */
    /* JADX WARN: Code duplicated, block: B:54:0x00d2  */
    /* JADX WARN: Code duplicated, block: B:55:0x00d6  */
    /* JADX WARN: Code duplicated, block: B:57:0x00ea  */
    /* JADX WARN: Code duplicated, block: B:67:0x0113  */
    /* JADX WARN: Code duplicated, block: B:69:0x0116  */
    /* JADX WARN: Code duplicated, block: B:70:0x0118  */
    /* JADX WARN: Code duplicated, block: B:72:0x011b  */
    /* JADX WARN: Code duplicated, block: B:73:0x011d  */
    /* JADX WARN: Code duplicated, block: B:75:0x0120  */
    /* JADX WARN: Code duplicated, block: B:80:0x0128  */
    /* JADX WARN: Code duplicated, block: B:83:0x0132  */
    /* JADX WARN: Code duplicated, block: B:84:0x0134 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:86:0x0137  */
    /* JADX WARN: Code duplicated, block: B:89:0x0140 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:90:0x0142  */
    /* JADX WARN: Code duplicated, block: B:91:0x0147 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:92:0x0149  */
    /* JADX WARN: Code duplicated, block: B:93:0x0151  */
    /* JADX WARN: Code duplicated, block: B:95:0x0166  */
    /* JADX WARN: Code duplicated, block: B:97:0x016a  */
    /* JADX WARN: Code duplicated, block: B:99:0x0172  */
    private void applyConstraints(LinearSystem linearSystem, boolean z9, boolean z10, boolean z11, boolean z12, SolverVariable solverVariable, SolverVariable solverVariable2, DimensionBehaviour dimensionBehaviour, boolean z13, ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i9, int i10, int i11, int i12, float f9, boolean z14, boolean z15, boolean z16, boolean z17, boolean z18, int i13, int i14, int i15, int i16, float f10, boolean z19) {
        int i17;
        boolean z20;
        int iMin;
        int i18;
        int i19;
        int i20;
        int i21;
        int i22;
        boolean z21;
        boolean z22;
        ConstraintAnchor.Type type;
        ConstraintAnchor.Type type2;
        SolverVariable solverVariableCreateObjectVariable;
        SolverVariable solverVariableCreateObjectVariable2;
        int i23;
        char c9;
        ConstraintAnchor constraintAnchor3;
        int i24;
        int i25;
        boolean z23;
        boolean z24;
        boolean z25;
        boolean z26;
        int i26;
        ConstraintWidget constraintWidget;
        boolean z27;
        ConstraintWidget constraintWidget2;
        int iMax;
        int i27;
        int i28;
        int margin;
        int iMin2;
        int i29;
        int i30;
        boolean z28;
        int i31;
        int i32;
        int i33;
        boolean z29;
        int i34;
        boolean z30;
        ConstraintWidget constraintWidget3;
        int i35;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(constraintAnchor);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(constraintAnchor2);
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem.createObjectVariable(constraintAnchor.getTarget());
        SolverVariable solverVariableCreateObjectVariable6 = linearSystem.createObjectVariable(constraintAnchor2.getTarget());
        if (LinearSystem.getMetrics() != null) {
            LinearSystem.getMetrics().nonresolvedWidgets++;
        }
        boolean zIsConnected = constraintAnchor.isConnected();
        boolean zIsConnected2 = constraintAnchor2.isConnected();
        boolean zIsConnected3 = this.mCenter.isConnected();
        int i36 = zIsConnected2 ? (zIsConnected ? 1 : 0) + 1 : zIsConnected ? 1 : 0;
        if (zIsConnected3) {
            i36++;
        }
        int i37 = z14 ? 3 : i13;
        int i38 = C23511.f7398x6d00e4a2[dimensionBehaviour.ordinal()];
        if (i38 != 1 && i38 != 2 && i38 != 3 && i38 == 4) {
            i17 = i37;
            z20 = i17 != 4;
            iMin = this.mWidthOverride;
            if (iMin == -1 && z9) {
                this.mWidthOverride = -1;
                z20 = false;
            } else {
                iMin = i10;
            }
            i18 = this.mHeightOverride;
            if (i18 != -1 && !z9) {
                this.mHeightOverride = -1;
                iMin = i18;
                z20 = false;
            }
            if (this.mVisibility == 8) {
                iMin = 0;
                z20 = false;
            }
            if (z19) {
                if (zIsConnected && !zIsConnected2 && !zIsConnected3) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, i9);
                } else if (zIsConnected && !zIsConnected2) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                }
            }
            if (!z20) {
                if (z13) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 3);
                    if (i11 > 0) {
                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i11, 8);
                    }
                    if (i12 < Integer.MAX_VALUE) {
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i12, 8);
                    }
                } else {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                i20 = i16;
                i21 = i36;
                z21 = z20;
                z22 = z12;
                i22 = i15;
            } else if (i36 == 2 && !z14 && (i17 == 1 || i17 == 0)) {
                int iMax2 = Math.max(i15, iMin);
                if (i16 > 0) {
                    iMax2 = Math.min(i16, iMax2);
                }
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMax2, 8);
                z22 = z12;
                i20 = i16;
                i21 = i36;
                z21 = false;
                i22 = i15;
            } else {
                if (i15 == -2) {
                    i19 = iMin;
                } else {
                    i19 = i15;
                }
                if (i16 == -2) {
                    i20 = iMin;
                } else {
                    i20 = i16;
                }
                if (iMin > 0 && i17 != 1) {
                    iMin = 0;
                }
                if (i19 > 0) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i19, 8);
                    iMin = Math.max(iMin, i19);
                }
                if (i20 > 0) {
                    if (z10 || i17 != 1) {
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i20, 8);
                    }
                    iMin = Math.min(iMin, i20);
                }
                if (i17 == 1) {
                    if (z10) {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                    } else if (z16) {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                    } else {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                        linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                    }
                    i21 = i36;
                    z21 = z20;
                    z22 = z12;
                    i22 = i19;
                } else if (i17 == 2) {
                    type = constraintAnchor.getType();
                    type2 = ConstraintAnchor.Type.TOP;
                    if (type != type2 || constraintAnchor.getType() == ConstraintAnchor.Type.BOTTOM) {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                    } else {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.LEFT));
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.RIGHT));
                    }
                    SolverVariable solverVariable3 = solverVariableCreateObjectVariable;
                    SolverVariable solverVariable4 = solverVariableCreateObjectVariable2;
                    ArrayRow arrayRowCreateRow = linearSystem.createRow();
                    i21 = i36 == true ? 1 : 0;
                    i22 = i19;
                    linearSystem.addConstraint(arrayRowCreateRow.createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable4, solverVariable3, f10));
                    if (z10) {
                        z20 = false;
                    }
                    z21 = z20;
                    z22 = z12;
                } else {
                    i21 = i36;
                    i22 = i19;
                    z21 = z20;
                    z22 = true;
                }
            }
            if (z19 || z16) {
                i23 = 0;
                c9 = 2;
                if (i21 >= c9 && z10 && z22) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, i23, 8);
                    int i39 = (z9 || this.mBaseline.mTarget == null) ? 1 : i23;
                    if (!z9 && (constraintAnchor3 = this.mBaseline.mTarget) != null) {
                        ConstraintWidget constraintWidget5 = constraintAnchor3.mOwner;
                        if (constraintWidget5.mDimensionRatio == 0.0f) {
                            return;
                        }
                        DimensionBehaviour[] dimensionBehaviourArr = constraintWidget5.mListDimensionBehaviors;
                        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[i23];
                        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
                        if (dimensionBehaviour2 != dimensionBehaviour3 || dimensionBehaviourArr[1] != dimensionBehaviour3) {
                            return;
                        }
                    } else if (i39 == 0) {
                        return;
                    }
                    linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, i23, 8);
                    return;
                }
                return;
            }
            if (zIsConnected || zIsConnected2 || zIsConnected3) {
                if (!zIsConnected || zIsConnected2) {
                    if (zIsConnected || !zIsConnected2) {
                        if (zIsConnected && zIsConnected2) {
                            ConstraintWidget constraintWidget6 = constraintAnchor.mTarget.mOwner;
                            ConstraintWidget constraintWidget7 = constraintAnchor2.mTarget.mOwner;
                            ConstraintWidget parent = getParent();
                            int i40 = 6;
                            if (z21) {
                                if (i17 == 0) {
                                    if (i20 != 0 || i22 != 0) {
                                        z29 = false;
                                        i32 = 5;
                                        i34 = 5;
                                        z30 = true;
                                        z23 = true;
                                    } else if (solverVariableCreateObjectVariable5.isFinalValue && solverVariableCreateObjectVariable6.isFinalValue) {
                                        linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), 8);
                                        return;
                                    } else {
                                        z30 = false;
                                        z23 = false;
                                        i32 = 8;
                                        i34 = 8;
                                        z29 = true;
                                    }
                                    if ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                        solverVariable2 = solverVariable2;
                                        i24 = i32;
                                        i40 = 6;
                                        z25 = z29;
                                        z24 = z30;
                                        i25 = 4;
                                    } else {
                                        z25 = z29;
                                        z24 = z30;
                                        i25 = i34;
                                        i24 = i32;
                                        i40 = 6;
                                    }
                                } else if (i17 == 2) {
                                    if (!(constraintWidget6 instanceof Barrier) && !(constraintWidget7 instanceof Barrier)) {
                                        solverVariable2 = solverVariable2;
                                        i40 = 6;
                                        i24 = 5;
                                        i25 = 5;
                                    }
                                    z24 = true;
                                    z23 = true;
                                    z25 = false;
                                } else if (i17 == 1) {
                                    i24 = 8;
                                    i25 = 4;
                                    z24 = true;
                                    z23 = true;
                                    z25 = false;
                                } else if (i17 == 3) {
                                    if (this.mResolvedDimensionRatioSide == -1) {
                                        if (z17) {
                                            solverVariable2 = solverVariable2;
                                            i40 = z10 ? 5 : 4;
                                        } else {
                                            solverVariable2 = solverVariable2;
                                            i40 = 8;
                                        }
                                        i24 = 8;
                                    } else if (z14) {
                                        if (i14 == 2 || i14 == 1) {
                                            i32 = 5;
                                            i33 = 4;
                                        } else {
                                            i32 = 8;
                                            i33 = 5;
                                        }
                                        i25 = i33;
                                        z24 = true;
                                        z23 = true;
                                        z25 = true;
                                        i24 = i32;
                                        i40 = 6;
                                    } else {
                                        if (i20 > 0) {
                                            solverVariable2 = solverVariable2;
                                            i40 = 6;
                                            i24 = 5;
                                        } else {
                                            if (i20 != 0 || i22 != 0) {
                                                i24 = 5;
                                            } else if (z17) {
                                                i24 = (constraintWidget6 == parent || constraintWidget7 == parent) ? 5 : 4;
                                            } else {
                                                solverVariable2 = solverVariable2;
                                                i40 = 6;
                                                i24 = 5;
                                                i25 = 8;
                                            }
                                            i25 = 4;
                                        }
                                        z24 = true;
                                        z23 = true;
                                        z25 = true;
                                    }
                                    i25 = 5;
                                    z24 = true;
                                    z23 = true;
                                    z25 = true;
                                } else {
                                    solverVariable2 = solverVariable2;
                                    i40 = 6;
                                    i24 = 5;
                                    i25 = 4;
                                    z24 = false;
                                    z23 = false;
                                    z25 = false;
                                }
                                if (z23 || solverVariableCreateObjectVariable5 != solverVariableCreateObjectVariable6 || constraintWidget6 == parent) {
                                    z26 = true;
                                } else {
                                    z23 = false;
                                    z26 = false;
                                }
                                if (z24) {
                                    if (z21 && !z15 && !z17 && solverVariableCreateObjectVariable5 == solverVariable && solverVariableCreateObjectVariable6 == solverVariable2) {
                                        z27 = false;
                                        i31 = 8;
                                        i30 = 8;
                                        z28 = false;
                                    } else {
                                        z27 = z10;
                                        i30 = i40;
                                        z28 = z26;
                                        i31 = i24;
                                    }
                                    i26 = i17;
                                    constraintWidget = parent;
                                    linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f9, solverVariableCreateObjectVariable6, solverVariableCreateObjectVariable4, constraintAnchor2.getMargin(), i30);
                                    i24 = i31;
                                    z26 = z28;
                                } else {
                                    i26 = i17;
                                    constraintWidget = parent;
                                    z27 = z10;
                                }
                                if (this.mVisibility != 8 && !constraintAnchor2.hasDependents()) {
                                    return;
                                }
                                if (z23) {
                                    if (z27 && solverVariableCreateObjectVariable5 != solverVariableCreateObjectVariable6 && !z21 && ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier))) {
                                        i24 = 6;
                                    }
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), i24);
                                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), i24);
                                } else {
                                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                                }
                                if (z27 || !z18 || (constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                    constraintWidget2 = constraintWidget;
                                } else {
                                    constraintWidget2 = constraintWidget;
                                    if (constraintWidget7 != constraintWidget2) {
                                        i24 = 6;
                                        iMax = 6;
                                        z26 = true;
                                    }
                                    if (z26) {
                                        if (z25 && (!z17 || z11)) {
                                            if (constraintWidget6 != constraintWidget2 || constraintWidget7 == constraintWidget2) {
                                                i29 = 6;
                                            } else {
                                                i29 = iMax;
                                            }
                                            if ((constraintWidget6 instanceof Guideline) || (constraintWidget7 instanceof Guideline)) {
                                                i29 = 5;
                                            }
                                            if ((constraintWidget6 instanceof Barrier) || (constraintWidget7 instanceof Barrier)) {
                                                i29 = 5;
                                            }
                                            if (z17) {
                                                i29 = 5;
                                            }
                                            iMax = Math.max(i29, iMax);
                                        }
                                        if (z27) {
                                            iMin2 = Math.min(i24, iMax);
                                            if (z14 || z17 || !(constraintWidget6 == constraintWidget2 || constraintWidget7 == constraintWidget2)) {
                                                iMax = iMin2;
                                            } else {
                                                iMax = 4;
                                            }
                                        }
                                        linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), iMax);
                                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), iMax);
                                    }
                                    if (z27) {
                                        if (solverVariable == solverVariableCreateObjectVariable5) {
                                            margin = constraintAnchor.getMargin();
                                        } else {
                                            margin = 0;
                                        }
                                        if (solverVariableCreateObjectVariable5 != solverVariable) {
                                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, margin, 5);
                                        }
                                    }
                                    if (z27 || !z21 || i11 != 0 || i22 != 0) {
                                        i27 = 5;
                                        i28 = 0;
                                    } else if (z21 && i26 == 3) {
                                        i28 = 0;
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 8);
                                        i27 = 5;
                                    } else {
                                        i28 = 0;
                                        i27 = 5;
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 5);
                                    }
                                }
                                iMax = i25;
                                if (z26) {
                                    if (z25) {
                                        if (constraintWidget6 != constraintWidget2) {
                                            i29 = 6;
                                        } else {
                                            i29 = 6;
                                        }
                                        if (constraintWidget6 instanceof Guideline) {
                                            i29 = 5;
                                        } else {
                                            i29 = 5;
                                        }
                                        if (constraintWidget6 instanceof Barrier) {
                                            i29 = 5;
                                        } else {
                                            i29 = 5;
                                        }
                                        if (z17) {
                                            i29 = 5;
                                        }
                                        iMax = Math.max(i29, iMax);
                                    }
                                    if (z27) {
                                        iMin2 = Math.min(i24, iMax);
                                        if (z14) {
                                            iMax = iMin2;
                                        } else {
                                            iMax = iMin2;
                                        }
                                    }
                                    linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), iMax);
                                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), iMax);
                                }
                                if (z27) {
                                    if (solverVariable == solverVariableCreateObjectVariable5) {
                                        margin = constraintAnchor.getMargin();
                                    } else {
                                        margin = 0;
                                    }
                                    if (solverVariableCreateObjectVariable5 != solverVariable) {
                                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, margin, 5);
                                    }
                                }
                                if (z27) {
                                    i27 = 5;
                                    i28 = 0;
                                } else {
                                    i27 = 5;
                                    i28 = 0;
                                }
                            } else if (solverVariableCreateObjectVariable5.isFinalValue && solverVariableCreateObjectVariable6.isFinalValue) {
                                linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f9, solverVariableCreateObjectVariable6, solverVariableCreateObjectVariable4, constraintAnchor2.getMargin(), 8);
                                if (z10 && z22) {
                                    int margin2 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : 0;
                                    if (solverVariableCreateObjectVariable6 != solverVariable2) {
                                        linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, margin2, 5);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            }
                            i24 = 5;
                            i25 = 4;
                            z24 = true;
                            z23 = true;
                            z25 = false;
                            if (z23) {
                                z26 = true;
                            } else {
                                z26 = true;
                            }
                            if (z24) {
                                if (z21) {
                                    z27 = z10;
                                    i30 = i40;
                                    z28 = z26;
                                    i31 = i24;
                                } else {
                                    z27 = z10;
                                    i30 = i40;
                                    z28 = z26;
                                    i31 = i24;
                                }
                                i26 = i17;
                                constraintWidget = parent;
                                linearSystem.addCentering(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), f9, solverVariableCreateObjectVariable6, solverVariableCreateObjectVariable4, constraintAnchor2.getMargin(), i30);
                                i24 = i31;
                                z26 = z28;
                            } else {
                                i26 = i17;
                                constraintWidget = parent;
                                z27 = z10;
                            }
                            if (this.mVisibility != 8) {
                            }
                            if (z23) {
                                if (z27) {
                                    i24 = 6;
                                }
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), i24);
                                solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                                linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), i24);
                            } else {
                                solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                            }
                            if (z27) {
                                constraintWidget2 = constraintWidget;
                                iMax = i25;
                            } else {
                                constraintWidget2 = constraintWidget;
                                iMax = i25;
                            }
                            if (z26) {
                                if (z25) {
                                    if (constraintWidget6 != constraintWidget2) {
                                        i29 = 6;
                                    } else {
                                        i29 = 6;
                                    }
                                    if (constraintWidget6 instanceof Guideline) {
                                        i29 = 5;
                                    } else {
                                        i29 = 5;
                                    }
                                    if (constraintWidget6 instanceof Barrier) {
                                        i29 = 5;
                                    } else {
                                        i29 = 5;
                                    }
                                    if (z17) {
                                        i29 = 5;
                                    }
                                    iMax = Math.max(i29, iMax);
                                }
                                if (z27) {
                                    iMin2 = Math.min(i24, iMax);
                                    if (z14) {
                                        iMax = iMin2;
                                    } else {
                                        iMax = iMin2;
                                    }
                                }
                                linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), iMax);
                                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), iMax);
                            }
                            if (z27) {
                                if (solverVariable == solverVariableCreateObjectVariable5) {
                                    margin = constraintAnchor.getMargin();
                                } else {
                                    margin = 0;
                                }
                                if (solverVariableCreateObjectVariable5 != solverVariable) {
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, margin, 5);
                                }
                            }
                            if (z27) {
                                i27 = 5;
                                i28 = 0;
                            } else {
                                i27 = 5;
                                i28 = 0;
                            }
                        }
                        i35 = i27;
                    } else {
                        linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable6, -constraintAnchor2.getMargin(), 8);
                        if (z10) {
                            if (this.OPTIMIZE_WRAP && solverVariableCreateObjectVariable3.isFinalValue && (constraintWidget3 = this.mParent) != null) {
                                ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget3;
                                if (z9) {
                                    constraintWidgetContainer.addHorizontalWrapMinVariable(constraintAnchor);
                                } else {
                                    constraintWidgetContainer.addVerticalWrapMinVariable(constraintAnchor);
                                }
                            } else {
                                i27 = 5;
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable3, solverVariable, 0, 5);
                                i28 = 0;
                            }
                        }
                    }
                    i28 = 0;
                    i27 = 5;
                } else {
                    z27 = z10;
                    i28 = 0;
                    i35 = (z10 && (constraintAnchor.mTarget.mOwner instanceof Barrier)) ? 8 : 5;
                    solverVariableCreateObjectVariable4 = solverVariableCreateObjectVariable4;
                }
                if (z27 || !z22) {
                    return;
                }
                int margin3 = constraintAnchor2.mTarget != null ? constraintAnchor2.getMargin() : i28;
                if (solverVariableCreateObjectVariable6 != solverVariable2) {
                    if (!this.OPTIMIZE_WRAP || !solverVariableCreateObjectVariable4.isFinalValue || (constraintWidget4 = this.mParent) == null) {
                        linearSystem.addGreaterThan(solverVariable2, solverVariableCreateObjectVariable4, margin3, i35);
                        return;
                    }
                    ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget4;
                    if (z9) {
                        constraintWidgetContainer2.addHorizontalWrapMaxVariable(constraintAnchor2);
                        return;
                    } else {
                        constraintWidgetContainer2.addVerticalWrapMaxVariable(constraintAnchor2);
                        return;
                    }
                }
                return;
            }
            i27 = 5;
            i28 = 0;
            z27 = z10;
            i35 = i27;
            if (z27) {
                return;
            } else {
                return;
            }
        }
        i17 = i37;
        iMin = this.mWidthOverride;
        if (iMin == -1) {
            iMin = i10;
        } else {
            iMin = i10;
        }
        i18 = this.mHeightOverride;
        if (i18 != -1) {
            this.mHeightOverride = -1;
            iMin = i18;
            z20 = false;
        }
        if (this.mVisibility == 8) {
            iMin = 0;
            z20 = false;
        }
        if (z19) {
            if (zIsConnected) {
                if (zIsConnected) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
                }
            } else if (zIsConnected) {
                linearSystem.addEquality(solverVariableCreateObjectVariable3, solverVariableCreateObjectVariable5, constraintAnchor.getMargin(), 8);
            }
        }
        if (!z20) {
            if (z13) {
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, 0, 3);
                if (i11 > 0) {
                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i11, 8);
                }
                if (i12 < Integer.MAX_VALUE) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i12, 8);
                }
            } else {
                linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
            }
            i20 = i16;
            i21 = i36;
            z21 = z20;
            z22 = z12;
            i22 = i15;
        } else if (i36 == 2) {
            if (i15 == -2) {
                i19 = iMin;
            } else {
                i19 = i15;
            }
            if (i16 == -2) {
                i20 = iMin;
            } else {
                i20 = i16;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i19 > 0) {
                linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i19, 8);
                iMin = Math.max(iMin, i19);
            }
            if (i20 > 0) {
                if (z10) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i20, 8);
                } else {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i20, 8);
                }
                iMin = Math.min(iMin, i20);
            }
            if (i17 == 1) {
                if (z10) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else if (z16) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                i21 = i36;
                z21 = z20;
                z22 = z12;
                i22 = i19;
            } else if (i17 == 2) {
                type = constraintAnchor.getType();
                type2 = ConstraintAnchor.Type.TOP;
                if (type != type2) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                } else {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                }
                SolverVariable solverVariable5 = solverVariableCreateObjectVariable;
                SolverVariable solverVariable6 = solverVariableCreateObjectVariable2;
                ArrayRow arrayRowCreateRow2 = linearSystem.createRow();
                i21 = i36 == true ? 1 : 0;
                i22 = i19;
                linearSystem.addConstraint(arrayRowCreateRow2.createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable6, solverVariable5, f10));
                if (z10) {
                    z20 = false;
                }
                z21 = z20;
                z22 = z12;
            } else {
                i21 = i36;
                i22 = i19;
                z21 = z20;
                z22 = true;
            }
        } else {
            if (i15 == -2) {
                i19 = iMin;
            } else {
                i19 = i15;
            }
            if (i16 == -2) {
                i20 = iMin;
            } else {
                i20 = i16;
            }
            if (iMin > 0) {
                iMin = 0;
            }
            if (i19 > 0) {
                linearSystem.addGreaterThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i19, 8);
                iMin = Math.max(iMin, i19);
            }
            if (i20 > 0) {
                if (z10) {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i20, 8);
                } else {
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, i20, 8);
                }
                iMin = Math.min(iMin, i20);
            }
            if (i17 == 1) {
                if (z10) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else if (z16) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                } else {
                    linearSystem.addEquality(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 5);
                    linearSystem.addLowerThan(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, iMin, 8);
                }
                i21 = i36;
                z21 = z20;
                z22 = z12;
                i22 = i19;
            } else if (i17 == 2) {
                type = constraintAnchor.getType();
                type2 = ConstraintAnchor.Type.TOP;
                if (type != type2) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                } else {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mParent.getAnchor(type2));
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mParent.getAnchor(ConstraintAnchor.Type.BOTTOM));
                }
                SolverVariable solverVariable7 = solverVariableCreateObjectVariable;
                SolverVariable solverVariable8 = solverVariableCreateObjectVariable2;
                ArrayRow arrayRowCreateRow3 = linearSystem.createRow();
                i21 = i36 == true ? 1 : 0;
                i22 = i19;
                linearSystem.addConstraint(arrayRowCreateRow3.createRowDimensionRatio(solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, solverVariable8, solverVariable7, f10));
                if (z10) {
                    z20 = false;
                }
                z21 = z20;
                z22 = z12;
            } else {
                i21 = i36;
                i22 = i19;
                z21 = z20;
                z22 = true;
            }
        }
        if (z19) {
            i23 = 0;
            c9 = 2;
        } else {
            i23 = 0;
            c9 = 2;
        }
        if (i21 >= c9) {
        }
    }

    private boolean isChainHead(int i9) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        int i10 = i9 * 2;
        ConstraintAnchor[] constraintAnchorArr = this.mListAnchors;
        ConstraintAnchor constraintAnchor3 = constraintAnchorArr[i10];
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return (constraintAnchor4 == null || constraintAnchor4.mTarget == constraintAnchor3 || (constraintAnchor2 = (constraintAnchor = constraintAnchorArr[i10 + 1]).mTarget) == null || constraintAnchor2.mTarget != constraintAnchor) ? false : true;
    }

    private void serializeAnchor(StringBuilder sb, String str, ConstraintAnchor constraintAnchor) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb.append(str);
        sb.append(" : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("',");
        sb.append(constraintAnchor.mMargin);
        sb.append(",");
        sb.append(constraintAnchor.mGoneMargin);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeAttribute(StringBuilder sb, String str, float f9, float f10) {
        if (f9 == f10) {
            return;
        }
        sb.append(str);
        sb.append(" :   ");
        sb.append(f10);
        sb.append(",\n");
    }

    private void serializeCircle(StringBuilder sb, ConstraintAnchor constraintAnchor, float f9) {
        if (constraintAnchor.mTarget == null) {
            return;
        }
        sb.append("circle : [ '");
        sb.append(constraintAnchor.mTarget);
        sb.append("',");
        sb.append(constraintAnchor.mMargin);
        sb.append(",");
        sb.append(f9);
        sb.append(",");
        sb.append(" ] ,\n");
    }

    private void serializeDimensionRatio(StringBuilder sb, String str, float f9, int i9) {
        if (f9 == 0.0f) {
            return;
        }
        sb.append(str);
        sb.append(" :  [");
        sb.append(f9);
        sb.append(",");
        sb.append(i9);
        sb.append("");
        sb.append("],\n");
    }

    private void serializeSize(StringBuilder sb, String str, int i9, int i10, int i11, int i12, int i13, int i14, float f9, float f10) {
        sb.append(str);
        sb.append(" :  {\n");
        serializeAttribute(sb, "size", i9, -2.1474836E9f);
        serializeAttribute(sb, "min", i10, 0.0f);
        serializeAttribute(sb, "max", i11, 2.1474836E9f);
        serializeAttribute(sb, "matchMin", i13, 0.0f);
        float f11 = i14;
        serializeAttribute(sb, "matchDef", f11, 0.0f);
        serializeAttribute(sb, "matchPercent", f11, 1.0f);
        sb.append("},\n");
    }

    public void addChildrenToSolverByDependency(ConstraintWidgetContainer constraintWidgetContainer, LinearSystem linearSystem, HashSet<ConstraintWidget> hashSet, int i9, boolean z9) {
        if (z9) {
            if (!hashSet.contains(this)) {
                return;
            }
            Optimizer.checkMatchParent(constraintWidgetContainer, linearSystem, this);
            hashSet.remove(this);
            addToSolver(linearSystem, constraintWidgetContainer.optimizeFor(64));
        }
        if (i9 == 0) {
            HashSet<ConstraintAnchor> dependents = this.mLeft.getDependents();
            if (dependents != null) {
                Iterator<ConstraintAnchor> it = dependents.iterator();
                while (it.hasNext()) {
                    it.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i9, true);
                }
            }
            HashSet<ConstraintAnchor> dependents2 = this.mRight.getDependents();
            if (dependents2 != null) {
                Iterator<ConstraintAnchor> it2 = dependents2.iterator();
                while (it2.hasNext()) {
                    it2.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i9, true);
                }
                return;
            }
            return;
        }
        HashSet<ConstraintAnchor> dependents3 = this.mTop.getDependents();
        if (dependents3 != null) {
            Iterator<ConstraintAnchor> it3 = dependents3.iterator();
            while (it3.hasNext()) {
                it3.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i9, true);
            }
        }
        HashSet<ConstraintAnchor> dependents4 = this.mBottom.getDependents();
        if (dependents4 != null) {
            Iterator<ConstraintAnchor> it4 = dependents4.iterator();
            while (it4.hasNext()) {
                it4.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i9, true);
            }
        }
        HashSet<ConstraintAnchor> dependents5 = this.mBaseline.getDependents();
        if (dependents5 != null) {
            Iterator<ConstraintAnchor> it5 = dependents5.iterator();
            while (it5.hasNext()) {
                it5.next().mOwner.addChildrenToSolverByDependency(constraintWidgetContainer, linearSystem, hashSet, i9, true);
            }
        }
    }

    public boolean addFirst() {
        return (this instanceof VirtualLayout) || (this instanceof Guideline);
    }

    /* JADX WARN: Code duplicated, block: B:188:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:190:0x02dc A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:192:0x02e1  */
    /* JADX WARN: Code duplicated, block: B:195:0x02e6  */
    /* JADX WARN: Code duplicated, block: B:199:0x02f0  */
    /* JADX WARN: Code duplicated, block: B:19:0x004f  */
    /* JADX WARN: Code duplicated, block: B:202:0x02fb  */
    /* JADX WARN: Code duplicated, block: B:205:0x0301  */
    /* JADX WARN: Code duplicated, block: B:207:0x0304  */
    /* JADX WARN: Code duplicated, block: B:208:0x0307  */
    /* JADX WARN: Code duplicated, block: B:211:0x0320  */
    /* JADX WARN: Code duplicated, block: B:220:0x0336  */
    /* JADX WARN: Code duplicated, block: B:232:0x038e  */
    /* JADX WARN: Code duplicated, block: B:235:0x03a8  */
    /* JADX WARN: Code duplicated, block: B:236:0x03b0  */
    /* JADX WARN: Code duplicated, block: B:239:0x03b6  */
    /* JADX WARN: Code duplicated, block: B:240:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:243:0x03e3  */
    /* JADX WARN: Code duplicated, block: B:244:0x03e6  */
    /* JADX WARN: Code duplicated, block: B:247:0x0447  */
    /* JADX WARN: Code duplicated, block: B:249:0x044d  */
    /* JADX WARN: Code duplicated, block: B:251:0x0453  */
    /* JADX WARN: Code duplicated, block: B:264:0x04ab  */
    /* JADX WARN: Code duplicated, block: B:269:0x04c1 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:274:0x04cf  */
    /* JADX WARN: Code duplicated, block: B:277:0x04d5  */
    /* JADX WARN: Code duplicated, block: B:279:0x04d8  */
    /* JADX WARN: Code duplicated, block: B:282:0x04de  */
    /* JADX WARN: Code duplicated, block: B:283:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:286:0x04ec  */
    /* JADX WARN: Code duplicated, block: B:287:0x04f4  */
    /* JADX WARN: Code duplicated, block: B:290:0x04fa  */
    /* JADX WARN: Code duplicated, block: B:292:0x04fe  */
    /* JADX WARN: Code duplicated, block: B:294:0x0504  */
    /* JADX WARN: Code duplicated, block: B:296:0x051e  */
    /* JADX WARN: Code duplicated, block: B:298:0x052b  */
    /* JADX WARN: Code duplicated, block: B:300:0x052f  */
    /* JADX WARN: Code duplicated, block: B:301:0x0537  */
    /* JADX WARN: Code duplicated, block: B:305:0x055e  */
    /* JADX WARN: Code duplicated, block: B:306:0x0561  */
    /* JADX WARN: Code duplicated, block: B:308:0x05a2  */
    /* JADX WARN: Code duplicated, block: B:311:0x05aa  */
    /* JADX WARN: Code duplicated, block: B:313:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:314:0x05c1  */
    /* JADX WARN: Code duplicated, block: B:317:0x05d8  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r15v1 */
    /* JADX WARN: Type inference failed for: r15v2 */
    /* JADX WARN: Type inference failed for: r15v3, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r15v5, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r15v6 */
    /* JADX WARN: Type inference failed for: r15v7 */
    /* JADX WARN: Type inference failed for: r15v8 */
    /* JADX WARN: Type inference failed for: r27v1 */
    /* JADX WARN: Type inference failed for: r27v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r27v3 */
    /* JADX WARN: Type inference failed for: r53v0, types: [androidx.constraintlayout.core.widgets.ConstraintWidget] */
    /* JADX WARN: Type inference failed for: r9v4 */
    /* JADX WARN: Type inference failed for: r9v5, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v6 */
    public void addToSolver(LinearSystem linearSystem, boolean z9) {
        boolean z10;
        boolean z11;
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2;
        boolean z12;
        boolean z13;
        int i9;
        boolean z14;
        int i10;
        boolean z15;
        DimensionBehaviour dimensionBehaviour;
        DimensionBehaviour dimensionBehaviour2;
        boolean z16;
        int i11;
        boolean z17;
        boolean z18;
        SolverVariable solverVariable;
        SolverVariable solverVariable2;
        int i12;
        int i13;
        int i14;
        ?? r15;
        int i15;
        ?? r16;
        ?? r9;
        ConstraintWidget constraintWidget3;
        SolverVariable solverVariableCreateObjectVariable;
        ConstraintWidget constraintWidget4;
        SolverVariable solverVariableCreateObjectVariable2;
        ConstraintAnchor constraintAnchor;
        ?? r27;
        DimensionBehaviour[] dimensionBehaviourArr;
        boolean z19;
        VerticalWidgetRun verticalWidgetRun;
        DependencyNode dependencyNode;
        ConstraintWidget constraintWidget5;
        SolverVariable solverVariableCreateObjectVariable3;
        ConstraintWidget constraintWidget6;
        SolverVariable solverVariableCreateObjectVariable4;
        DimensionBehaviour[] dimensionBehaviourArr2;
        boolean z20;
        HorizontalWidgetRun horizontalWidgetRun;
        int i16;
        int i17;
        boolean zIsInHorizontalChain;
        boolean zIsInVerticalChain;
        HorizontalWidgetRun horizontalWidgetRun2;
        VerticalWidgetRun verticalWidgetRun2;
        SolverVariable solverVariableCreateObjectVariable5 = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable6 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable7 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable8 = linearSystem.createObjectVariable(this.mBottom);
        SolverVariable solverVariableCreateObjectVariable9 = linearSystem.createObjectVariable(this.mBaseline);
        ConstraintWidget constraintWidget7 = this.mParent;
        if (constraintWidget7 == null) {
            z10 = false;
            z11 = false;
        } else {
            boolean z21 = constraintWidget7 != null && constraintWidget7.mListDimensionBehaviors[0] == DimensionBehaviour.WRAP_CONTENT;
            boolean z22 = constraintWidget7 != null && constraintWidget7.mListDimensionBehaviors[1] == DimensionBehaviour.WRAP_CONTENT;
            int i18 = this.mWrapBehaviorInParent;
            if (i18 == 1) {
                z10 = z21;
                z11 = false;
            } else if (i18 == 2) {
                z11 = z22;
                z10 = false;
            } else if (i18 != 3) {
                z11 = z22;
                z10 = z21;
            } else {
                z10 = false;
                z11 = false;
            }
        }
        if (this.mVisibility == 8 && !hasDependencies()) {
            boolean[] zArr = this.mIsInBarrier;
            if (!zArr[0] && !zArr[1]) {
                return;
            }
        }
        boolean z23 = this.resolvedHorizontal;
        if (z23 || this.resolvedVertical) {
            if (z23) {
                linearSystem.addEquality(solverVariableCreateObjectVariable5, this.f7395mX);
                linearSystem.addEquality(solverVariableCreateObjectVariable6, this.f7395mX + this.mWidth);
                if (z10 && (constraintWidget2 = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer = (ConstraintWidgetContainer) constraintWidget2;
                        constraintWidgetContainer.addHorizontalWrapMinVariable(this.mLeft);
                        constraintWidgetContainer.addHorizontalWrapMaxVariable(this.mRight);
                    } else {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(constraintWidget2.mRight), solverVariableCreateObjectVariable6, 0, 5);
                    }
                }
            }
            if (this.resolvedVertical) {
                linearSystem.addEquality(solverVariableCreateObjectVariable7, this.f7396mY);
                linearSystem.addEquality(solverVariableCreateObjectVariable8, this.f7396mY + this.mHeight);
                if (this.mBaseline.hasDependents()) {
                    linearSystem.addEquality(solverVariableCreateObjectVariable9, this.f7396mY + this.mBaselineDistance);
                }
                if (z11 && (constraintWidget = this.mParent) != null) {
                    if (this.OPTIMIZE_WRAP_ON_RESOLVED) {
                        ConstraintWidgetContainer constraintWidgetContainer2 = (ConstraintWidgetContainer) constraintWidget;
                        constraintWidgetContainer2.addVerticalWrapMinVariable(this.mTop);
                        constraintWidgetContainer2.addVerticalWrapMaxVariable(this.mBottom);
                    } else {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(constraintWidget.mBottom), solverVariableCreateObjectVariable8, 0, 5);
                    }
                }
            }
            if (this.resolvedHorizontal && this.resolvedVertical) {
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        Metrics metrics = LinearSystem.sMetrics;
        if (metrics != null) {
            metrics.widgets++;
        }
        if (z9 && (horizontalWidgetRun2 = this.horizontalRun) != null && (verticalWidgetRun2 = this.verticalRun) != null) {
            DependencyNode dependencyNode2 = horizontalWidgetRun2.start;
            if (dependencyNode2.resolved && horizontalWidgetRun2.end.resolved && verticalWidgetRun2.start.resolved && verticalWidgetRun2.end.resolved) {
                if (metrics != null) {
                    metrics.graphSolved++;
                }
                linearSystem.addEquality(solverVariableCreateObjectVariable5, dependencyNode2.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable6, this.horizontalRun.end.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable7, this.verticalRun.start.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable8, this.verticalRun.end.value);
                linearSystem.addEquality(solverVariableCreateObjectVariable9, this.verticalRun.baseline.value);
                if (this.mParent != null) {
                    if (z10 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable6, 0, 8);
                    }
                    if (z11 && this.isTerminalWidget[1] && !isInVerticalChain()) {
                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable8, 0, 8);
                    }
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
                return;
            }
        }
        if (metrics != null) {
            metrics.linearSolved++;
        }
        if (this.mParent != null) {
            if (isChainHead(0)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, 0);
                zIsInHorizontalChain = true;
            } else {
                zIsInHorizontalChain = isInHorizontalChain();
            }
            if (isChainHead(1)) {
                ((ConstraintWidgetContainer) this.mParent).addChain(this, 1);
                zIsInVerticalChain = true;
            } else {
                zIsInVerticalChain = isInVerticalChain();
            }
            if (!zIsInHorizontalChain && z10 && this.mVisibility != 8 && this.mLeft.mTarget == null && this.mRight.mTarget == null) {
                linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable6, 0, 1);
            }
            if (!zIsInVerticalChain && z11 && this.mVisibility != 8 && this.mTop.mTarget == null && this.mBottom.mTarget == null && this.mBaseline == null) {
                linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mBottom), solverVariableCreateObjectVariable8, 0, 1);
            }
            z13 = zIsInHorizontalChain;
            z12 = zIsInVerticalChain;
        } else {
            z12 = false;
            z13 = false;
        }
        int i19 = this.mWidth;
        int i20 = this.mMinWidth;
        if (i19 >= i20) {
            i20 = i19;
        }
        int i21 = this.mHeight;
        int i22 = this.mMinHeight;
        if (i21 >= i22) {
            i22 = i21;
        }
        DimensionBehaviour[] dimensionBehaviourArr3 = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour3 = dimensionBehaviourArr3[0];
        DimensionBehaviour dimensionBehaviour4 = DimensionBehaviour.MATCH_CONSTRAINT;
        int i23 = i20;
        boolean z24 = dimensionBehaviour3 != dimensionBehaviour4;
        DimensionBehaviour dimensionBehaviour5 = dimensionBehaviourArr3[1];
        int i24 = i22;
        SolverVariable solverVariable3 = solverVariableCreateObjectVariable9;
        boolean z25 = dimensionBehaviour5 != dimensionBehaviour4;
        int i25 = this.mDimensionRatioSide;
        this.mResolvedDimensionRatioSide = i25;
        SolverVariable solverVariable4 = solverVariableCreateObjectVariable8;
        float f9 = this.mDimensionRatio;
        this.mResolvedDimensionRatio = f9;
        SolverVariable solverVariable5 = solverVariableCreateObjectVariable7;
        int i26 = this.mMatchConstraintDefaultWidth;
        int i27 = this.mMatchConstraintDefaultHeight;
        if (f9 > 0.0f && this.mVisibility != 8) {
            if (dimensionBehaviour3 == dimensionBehaviour4 && i26 == 0) {
                i26 = 3;
            }
            if (dimensionBehaviour5 == dimensionBehaviour4 && i27 == 0) {
                i27 = 3;
            }
            if (dimensionBehaviour3 == dimensionBehaviour4 && dimensionBehaviour5 == dimensionBehaviour4) {
                i17 = 3;
                if (i26 == 3 && i27 == 3) {
                    setupDimensionRatio(z10, z11, z24, z25);
                }
                i23 = i23;
                i9 = i24;
                z14 = true;
                int[] iArr = this.mResolvedMatchConstraintDefault;
                iArr[0] = i26;
                iArr[1] = i27;
                this.mResolvedHasRatio = z14;
                if (z14) {
                    int i28 = this.mResolvedDimensionRatioSide;
                    i10 = -1;
                    boolean z26 = i28 != 0 || i28 == -1;
                    if (z14 || !((i16 = this.mResolvedDimensionRatioSide) == 1 || i16 == i10)) {
                        z15 = false;
                    } else {
                        z15 = true;
                    }
                    dimensionBehaviour = this.mListDimensionBehaviors[0];
                    dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                    if (dimensionBehaviour == dimensionBehaviour2 || !(this instanceof ConstraintWidgetContainer)) {
                        z16 = false;
                    } else {
                        z16 = true;
                    }
                    if (z16) {
                        i11 = 0;
                    } else {
                        i11 = i23;
                    }
                    z17 = !this.mCenter.isConnected();
                    boolean[] zArr2 = this.mIsInBarrier;
                    boolean z27 = zArr2[0];
                    z18 = zArr2[1];
                    if (this.mHorizontalResolution != 2 || this.resolvedHorizontal) {
                        solverVariable = solverVariableCreateObjectVariable6;
                        solverVariable2 = solverVariableCreateObjectVariable5;
                    } else if (!z9 || (horizontalWidgetRun = this.horizontalRun) == null) {
                        constraintWidget5 = this.mParent;
                        if (constraintWidget5 != null) {
                            solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(constraintWidget5.mRight);
                        } else {
                            solverVariableCreateObjectVariable3 = null;
                        }
                        constraintWidget6 = this.mParent;
                        if (constraintWidget6 != null) {
                            solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(constraintWidget6.mLeft);
                        } else {
                            solverVariableCreateObjectVariable4 = null;
                        }
                        boolean z28 = this.isTerminalWidget[0];
                        dimensionBehaviourArr2 = this.mListDimensionBehaviors;
                        DimensionBehaviour dimensionBehaviour6 = dimensionBehaviourArr2[0];
                        ConstraintAnchor constraintAnchor2 = this.mLeft;
                        ConstraintAnchor constraintAnchor3 = this.mRight;
                        int i29 = this.f7395mX;
                        int i30 = this.mMinWidth;
                        int i31 = this.mMaxDimension[0];
                        float f10 = this.mHorizontalBiasPercent;
                        if (dimensionBehaviourArr2[1] == dimensionBehaviour4) {
                            z20 = true;
                        } else {
                            z20 = false;
                        }
                        solverVariable = solverVariableCreateObjectVariable6;
                        solverVariable2 = solverVariableCreateObjectVariable5;
                        applyConstraints(linearSystem, true, z10, z11, z28, solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, dimensionBehaviour6, z16, constraintAnchor2, constraintAnchor3, i29, i11, i30, i31, f10, z26, z20, z13, z12, z27, i26, i27, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z17);
                    } else {
                        DependencyNode dependencyNode3 = horizontalWidgetRun.start;
                        if (!dependencyNode3.resolved || !horizontalWidgetRun.end.resolved) {
                            constraintWidget5 = this.mParent;
                            if (constraintWidget5 != null) {
                                solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(constraintWidget5.mRight);
                            } else {
                                solverVariableCreateObjectVariable3 = null;
                            }
                            constraintWidget6 = this.mParent;
                            if (constraintWidget6 != null) {
                                solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(constraintWidget6.mLeft);
                            } else {
                                solverVariableCreateObjectVariable4 = null;
                            }
                            boolean z29 = this.isTerminalWidget[0];
                            dimensionBehaviourArr2 = this.mListDimensionBehaviors;
                            DimensionBehaviour dimensionBehaviour7 = dimensionBehaviourArr2[0];
                            ConstraintAnchor constraintAnchor4 = this.mLeft;
                            ConstraintAnchor constraintAnchor5 = this.mRight;
                            int i210 = this.f7395mX;
                            int i32 = this.mMinWidth;
                            int i33 = this.mMaxDimension[0];
                            float f11 = this.mHorizontalBiasPercent;
                            if (dimensionBehaviourArr2[1] == dimensionBehaviour4) {
                                z20 = true;
                            } else {
                                z20 = false;
                            }
                            solverVariable = solverVariableCreateObjectVariable6;
                            solverVariable2 = solverVariableCreateObjectVariable5;
                            applyConstraints(linearSystem, true, z10, z11, z29, solverVariableCreateObjectVariable4, solverVariableCreateObjectVariable3, dimensionBehaviour7, z16, constraintAnchor4, constraintAnchor5, i210, i11, i32, i33, f11, z26, z20, z13, z12, z27, i26, i27, this.mMatchConstraintMinWidth, this.mMatchConstraintMaxWidth, this.mMatchConstraintPercentWidth, z17);
                        } else if (z9) {
                            linearSystem.addEquality(solverVariableCreateObjectVariable5, dependencyNode3.value);
                            linearSystem.addEquality(solverVariableCreateObjectVariable6, this.horizontalRun.end.value);
                            if (this.mParent != null && z10 && this.isTerminalWidget[0] && !isInHorizontalChain()) {
                                linearSystem.addGreaterThan(linearSystem.createObjectVariable(this.mParent.mRight), solverVariableCreateObjectVariable6, 0, 8);
                            }
                            solverVariable = solverVariableCreateObjectVariable6;
                            solverVariable2 = solverVariableCreateObjectVariable5;
                        } else {
                            solverVariable = solverVariableCreateObjectVariable6;
                            solverVariable2 = solverVariableCreateObjectVariable5;
                        }
                    }
                    if (z9) {
                        ?? r17 = this;
                        verticalWidgetRun = r17.verticalRun;
                        if (verticalWidgetRun != null) {
                            dependencyNode = verticalWidgetRun.start;
                            if (!dependencyNode.resolved && verticalWidgetRun.end.resolved) {
                                linearSystem = linearSystem;
                                solverVariable5 = solverVariable5;
                                linearSystem.addEquality(solverVariable5, dependencyNode.value);
                                solverVariable4 = solverVariable4;
                                linearSystem.addEquality(solverVariable4, r17.verticalRun.end.value);
                                solverVariable3 = solverVariable3;
                                linearSystem.addEquality(solverVariable3, r17.verticalRun.baseline.value);
                                ConstraintWidget constraintWidget8 = r17.mParent;
                                if (constraintWidget8 == null || z12 || !z11) {
                                    i12 = 8;
                                    i13 = 0;
                                    i14 = 1;
                                } else {
                                    i14 = 1;
                                    if (r17.isTerminalWidget[1]) {
                                        i12 = 8;
                                        i13 = 0;
                                        linearSystem.addGreaterThan(linearSystem.createObjectVariable(constraintWidget8.mBottom), solverVariable4, 0, 8);
                                    } else {
                                        i12 = 8;
                                        i13 = 0;
                                    }
                                }
                                i15 = i13;
                                r16 = r17;
                            }
                            if (r16.mVerticalResolution == 2 && i15 != 0 && !r16.resolvedVertical) {
                                if (r16.mListDimensionBehaviors[i14] == dimensionBehaviour2 || !(r16 instanceof ConstraintWidgetContainer)) {
                                    r9 = i13;
                                } else {
                                    r9 = i14;
                                }
                                if (r9 != 0) {
                                    i9 = i13;
                                }
                                constraintWidget3 = r16.mParent;
                                if (constraintWidget3 != null) {
                                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                                } else {
                                    solverVariableCreateObjectVariable = null;
                                }
                                constraintWidget4 = r16.mParent;
                                if (constraintWidget4 != null) {
                                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                                } else {
                                    solverVariableCreateObjectVariable2 = null;
                                }
                                if (r16.mBaselineDistance <= 0 || r16.mVisibility == i12) {
                                    constraintAnchor = r16.mBaseline;
                                    if (constraintAnchor.mTarget != null) {
                                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                                        if (z11 != 0) {
                                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                                        }
                                        r27 = i13;
                                    } else {
                                        if (r16.mVisibility == i12) {
                                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                                        } else {
                                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                                        }
                                        r27 = z17;
                                    }
                                } else {
                                    r27 = z17;
                                }
                                boolean z30 = r16.isTerminalWidget[i14];
                                dimensionBehaviourArr = r16.mListDimensionBehaviors;
                                DimensionBehaviour dimensionBehaviour8 = dimensionBehaviourArr[i14];
                                ConstraintAnchor constraintAnchor6 = r16.mTop;
                                ConstraintAnchor constraintAnchor7 = r16.mBottom;
                                int i34 = r16.f7396mY;
                                int i35 = r16.mMinHeight;
                                int i36 = r16.mMaxDimension[i14];
                                float f12 = r16.mVerticalBiasPercent;
                                if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                                    z19 = true;
                                } else {
                                    z19 = false;
                                }
                                applyConstraints(linearSystem, false, z11, z10, z30, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour8, r9, constraintAnchor6, constraintAnchor7, i34, i9, i35, i36, f12, z15, z19, z12, z13, z18, i27, i26, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                            }
                            if (z14) {
                                if (this.mResolvedDimensionRatioSide == 1) {
                                    linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                                } else {
                                    linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                                }
                            }
                            if (this.mCenter.isConnected()) {
                                linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                            }
                            this.resolvedHorizontal = false;
                            this.resolvedVertical = false;
                        }
                        i12 = 8;
                        i13 = 0;
                        i14 = 1;
                        r15 = r17;
                    } else {
                        i12 = 8;
                        i13 = 0;
                        i14 = 1;
                        r15 = this;
                    }
                    i15 = i14;
                    r16 = r15;
                    if (r16.mVerticalResolution == 2) {
                        if (r16.mListDimensionBehaviors[i14] == dimensionBehaviour2) {
                            r9 = i13;
                        } else {
                            r9 = i13;
                        }
                        if (r9 != 0) {
                            i9 = i13;
                        }
                        constraintWidget3 = r16.mParent;
                        if (constraintWidget3 != null) {
                            solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                        } else {
                            solverVariableCreateObjectVariable = null;
                        }
                        constraintWidget4 = r16.mParent;
                        if (constraintWidget4 != null) {
                            solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                        } else {
                            solverVariableCreateObjectVariable2 = null;
                        }
                        if (r16.mBaselineDistance <= 0) {
                            constraintAnchor = r16.mBaseline;
                            if (constraintAnchor.mTarget != null) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                                linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                                if (z11 != 0) {
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                                }
                                r27 = i13;
                            } else {
                                if (r16.mVisibility == i12) {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                                } else {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                                }
                                r27 = z17;
                            }
                        } else {
                            constraintAnchor = r16.mBaseline;
                            if (constraintAnchor.mTarget != null) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                                linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                                if (z11 != 0) {
                                    linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                                }
                                r27 = i13;
                            } else {
                                if (r16.mVisibility == i12) {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                                } else {
                                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                                }
                                r27 = z17;
                            }
                        }
                        boolean z31 = r16.isTerminalWidget[i14];
                        dimensionBehaviourArr = r16.mListDimensionBehaviors;
                        DimensionBehaviour dimensionBehaviour9 = dimensionBehaviourArr[i14];
                        ConstraintAnchor constraintAnchor8 = r16.mTop;
                        ConstraintAnchor constraintAnchor9 = r16.mBottom;
                        int i37 = r16.f7396mY;
                        int i38 = r16.mMinHeight;
                        int i39 = r16.mMaxDimension[i14];
                        float f13 = r16.mVerticalBiasPercent;
                        if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                            z19 = true;
                        } else {
                            z19 = false;
                        }
                        applyConstraints(linearSystem, false, z11, z10, z31, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour9, r9, constraintAnchor8, constraintAnchor9, i37, i9, i38, i39, f13, z15, z19, z12, z13, z18, i27, i26, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                    }
                    if (z14) {
                        if (this.mResolvedDimensionRatioSide == 1) {
                            linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                        } else {
                            linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                        }
                    }
                    if (this.mCenter.isConnected()) {
                        linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                    }
                    this.resolvedHorizontal = false;
                    this.resolvedVertical = false;
                }
                i10 = -1;
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                dimensionBehaviour = this.mListDimensionBehaviors[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16) {
                    i11 = 0;
                } else {
                    i11 = i23;
                }
                z17 = !this.mCenter.isConnected();
                boolean[] zArr3 = this.mIsInBarrier;
                boolean z210 = zArr3[0];
                z18 = zArr3[1];
                if (this.mHorizontalResolution != 2) {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                } else {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                }
                if (z9) {
                    ?? r18 = this;
                    verticalWidgetRun = r18.verticalRun;
                    if (verticalWidgetRun != null) {
                        dependencyNode = verticalWidgetRun.start;
                        if (!dependencyNode.resolved) {
                        }
                    }
                    i12 = 8;
                    i13 = 0;
                    i14 = 1;
                    r15 = r18;
                } else {
                    i12 = 8;
                    i13 = 0;
                    i14 = 1;
                    r15 = this;
                }
                i15 = i14;
                r16 = r15;
                if (r16.mVerticalResolution == 2) {
                    if (r16.mListDimensionBehaviors[i14] == dimensionBehaviour2) {
                        r9 = i13;
                    } else {
                        r9 = i13;
                    }
                    if (r9 != 0) {
                        i9 = i13;
                    }
                    constraintWidget3 = r16.mParent;
                    if (constraintWidget3 != null) {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                    } else {
                        solverVariableCreateObjectVariable = null;
                    }
                    constraintWidget4 = r16.mParent;
                    if (constraintWidget4 != null) {
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                    } else {
                        solverVariableCreateObjectVariable2 = null;
                    }
                    if (r16.mBaselineDistance <= 0) {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                            if (z11 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                            }
                            r27 = i13;
                        } else {
                            if (r16.mVisibility == i12) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            }
                            r27 = z17;
                        }
                    } else {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                            if (z11 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                            }
                            r27 = i13;
                        } else {
                            if (r16.mVisibility == i12) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            }
                            r27 = z17;
                        }
                    }
                    boolean z32 = r16.isTerminalWidget[i14];
                    dimensionBehaviourArr = r16.mListDimensionBehaviors;
                    DimensionBehaviour dimensionBehaviour10 = dimensionBehaviourArr[i14];
                    ConstraintAnchor constraintAnchor10 = r16.mTop;
                    ConstraintAnchor constraintAnchor11 = r16.mBottom;
                    int i310 = r16.f7396mY;
                    int i311 = r16.mMinHeight;
                    int i312 = r16.mMaxDimension[i14];
                    float f14 = r16.mVerticalBiasPercent;
                    if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    applyConstraints(linearSystem, false, z11, z10, z32, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour10, r9, constraintAnchor10, constraintAnchor11, i310, i9, i311, i312, f14, z15, z19, z12, z13, z18, i27, i26, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                }
                if (z14) {
                    if (this.mResolvedDimensionRatioSide == 1) {
                        linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                    } else {
                        linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                    }
                }
                if (this.mCenter.isConnected()) {
                    linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
            }
            i17 = 3;
            if (dimensionBehaviour3 == dimensionBehaviour4 && i26 == i17) {
                this.mResolvedDimensionRatioSide = 0;
                int i40 = (int) (f9 * i21);
                if (dimensionBehaviour5 != dimensionBehaviour4) {
                    i26 = 4;
                    i27 = i27;
                    i9 = i24;
                    z14 = false;
                    i23 = i40;
                } else {
                    i23 = i40;
                    i9 = i24;
                    z14 = true;
                }
            } else {
                if (dimensionBehaviour5 == dimensionBehaviour4 && i27 == i17) {
                    this.mResolvedDimensionRatioSide = 1;
                    if (i25 == -1) {
                        this.mResolvedDimensionRatio = 1.0f / f9;
                    }
                    int i41 = (int) (this.mResolvedDimensionRatio * i19);
                    if (dimensionBehaviour3 != dimensionBehaviour4) {
                        i27 = 4;
                        i9 = i41;
                        i26 = i26;
                    } else {
                        i9 = i41;
                        i26 = i26;
                        i27 = i27;
                        i23 = i23;
                    }
                } else {
                    i23 = i23;
                    i9 = i24;
                }
                z14 = true;
            }
            int[] iArr2 = this.mResolvedMatchConstraintDefault;
            iArr2[0] = i26;
            iArr2[1] = i27;
            this.mResolvedHasRatio = z14;
            if (z14) {
                int i211 = this.mResolvedDimensionRatioSide;
                i10 = -1;
                if (i211 != 0) {
                }
                if (z14) {
                    z15 = false;
                } else {
                    z15 = false;
                }
                dimensionBehaviour = this.mListDimensionBehaviors[0];
                dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
                if (dimensionBehaviour == dimensionBehaviour2) {
                    z16 = false;
                } else {
                    z16 = false;
                }
                if (z16) {
                    i11 = 0;
                } else {
                    i11 = i23;
                }
                z17 = !this.mCenter.isConnected();
                boolean[] zArr4 = this.mIsInBarrier;
                boolean z211 = zArr4[0];
                z18 = zArr4[1];
                if (this.mHorizontalResolution != 2) {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                } else {
                    solverVariable = solverVariableCreateObjectVariable6;
                    solverVariable2 = solverVariableCreateObjectVariable5;
                }
                if (z9) {
                    ?? r19 = this;
                    verticalWidgetRun = r19.verticalRun;
                    if (verticalWidgetRun != null) {
                        dependencyNode = verticalWidgetRun.start;
                        if (!dependencyNode.resolved) {
                        }
                    }
                    i12 = 8;
                    i13 = 0;
                    i14 = 1;
                    r15 = r19;
                } else {
                    i12 = 8;
                    i13 = 0;
                    i14 = 1;
                    r15 = this;
                }
                i15 = i14;
                r16 = r15;
                if (r16.mVerticalResolution == 2) {
                    if (r16.mListDimensionBehaviors[i14] == dimensionBehaviour2) {
                        r9 = i13;
                    } else {
                        r9 = i13;
                    }
                    if (r9 != 0) {
                        i9 = i13;
                    }
                    constraintWidget3 = r16.mParent;
                    if (constraintWidget3 != null) {
                        solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                    } else {
                        solverVariableCreateObjectVariable = null;
                    }
                    constraintWidget4 = r16.mParent;
                    if (constraintWidget4 != null) {
                        solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                    } else {
                        solverVariableCreateObjectVariable2 = null;
                    }
                    if (r16.mBaselineDistance <= 0) {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                            if (z11 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                            }
                            r27 = i13;
                        } else {
                            if (r16.mVisibility == i12) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            }
                            r27 = z17;
                        }
                    } else {
                        constraintAnchor = r16.mBaseline;
                        if (constraintAnchor.mTarget != null) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                            if (z11 != 0) {
                                linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                            }
                            r27 = i13;
                        } else {
                            if (r16.mVisibility == i12) {
                                linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                            } else {
                                linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                            }
                            r27 = z17;
                        }
                    }
                    boolean z33 = r16.isTerminalWidget[i14];
                    dimensionBehaviourArr = r16.mListDimensionBehaviors;
                    DimensionBehaviour dimensionBehaviour11 = dimensionBehaviourArr[i14];
                    ConstraintAnchor constraintAnchor12 = r16.mTop;
                    ConstraintAnchor constraintAnchor13 = r16.mBottom;
                    int i313 = r16.f7396mY;
                    int i314 = r16.mMinHeight;
                    int i315 = r16.mMaxDimension[i14];
                    float f15 = r16.mVerticalBiasPercent;
                    if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                        z19 = true;
                    } else {
                        z19 = false;
                    }
                    applyConstraints(linearSystem, false, z11, z10, z33, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour11, r9, constraintAnchor12, constraintAnchor13, i313, i9, i314, i315, f15, z15, z19, z12, z13, z18, i27, i26, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
                }
                if (z14) {
                    if (this.mResolvedDimensionRatioSide == 1) {
                        linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                    } else {
                        linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                    }
                }
                if (this.mCenter.isConnected()) {
                    linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
                }
                this.resolvedHorizontal = false;
                this.resolvedVertical = false;
            }
            i10 = -1;
            if (z14) {
                z15 = false;
            } else {
                z15 = false;
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z16) {
                i11 = 0;
            } else {
                i11 = i23;
            }
            z17 = !this.mCenter.isConnected();
            boolean[] zArr5 = this.mIsInBarrier;
            boolean z212 = zArr5[0];
            z18 = zArr5[1];
            if (this.mHorizontalResolution != 2) {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            } else {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            }
            if (z9) {
                ?? r110 = this;
                verticalWidgetRun = r110.verticalRun;
                if (verticalWidgetRun != null) {
                    dependencyNode = verticalWidgetRun.start;
                    if (!dependencyNode.resolved) {
                    }
                }
                i12 = 8;
                i13 = 0;
                i14 = 1;
                r15 = r110;
            } else {
                i12 = 8;
                i13 = 0;
                i14 = 1;
                r15 = this;
            }
            i15 = i14;
            r16 = r15;
            if (r16.mVerticalResolution == 2) {
                if (r16.mListDimensionBehaviors[i14] == dimensionBehaviour2) {
                    r9 = i13;
                } else {
                    r9 = i13;
                }
                if (r9 != 0) {
                    i9 = i13;
                }
                constraintWidget3 = r16.mParent;
                if (constraintWidget3 != null) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                } else {
                    solverVariableCreateObjectVariable = null;
                }
                constraintWidget4 = r16.mParent;
                if (constraintWidget4 != null) {
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                } else {
                    solverVariableCreateObjectVariable2 = null;
                }
                if (r16.mBaselineDistance <= 0) {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                        if (z11 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                        }
                        r27 = i13;
                    } else {
                        if (r16.mVisibility == i12) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        }
                        r27 = z17;
                    }
                } else {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                        if (z11 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                        }
                        r27 = i13;
                    } else {
                        if (r16.mVisibility == i12) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        }
                        r27 = z17;
                    }
                }
                boolean z34 = r16.isTerminalWidget[i14];
                dimensionBehaviourArr = r16.mListDimensionBehaviors;
                DimensionBehaviour dimensionBehaviour12 = dimensionBehaviourArr[i14];
                ConstraintAnchor constraintAnchor14 = r16.mTop;
                ConstraintAnchor constraintAnchor15 = r16.mBottom;
                int i316 = r16.f7396mY;
                int i317 = r16.mMinHeight;
                int i318 = r16.mMaxDimension[i14];
                float f16 = r16.mVerticalBiasPercent;
                if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                applyConstraints(linearSystem, false, z11, z10, z34, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour12, r9, constraintAnchor14, constraintAnchor15, i316, i9, i317, i318, f16, z15, z19, z12, z13, z18, i27, i26, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
            }
            if (z14) {
                if (this.mResolvedDimensionRatioSide == 1) {
                    linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                } else {
                    linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                }
            }
            if (this.mCenter.isConnected()) {
                linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
            }
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
        i26 = i26;
        i27 = i27;
        i9 = i24;
        z14 = false;
        int[] iArr3 = this.mResolvedMatchConstraintDefault;
        iArr3[0] = i26;
        iArr3[1] = i27;
        this.mResolvedHasRatio = z14;
        if (z14) {
            int i212 = this.mResolvedDimensionRatioSide;
            i10 = -1;
            if (i212 != 0) {
            }
            if (z14) {
                z15 = false;
            } else {
                z15 = false;
            }
            dimensionBehaviour = this.mListDimensionBehaviors[0];
            dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
            if (dimensionBehaviour == dimensionBehaviour2) {
                z16 = false;
            } else {
                z16 = false;
            }
            if (z16) {
                i11 = 0;
            } else {
                i11 = i23;
            }
            z17 = !this.mCenter.isConnected();
            boolean[] zArr6 = this.mIsInBarrier;
            boolean z213 = zArr6[0];
            z18 = zArr6[1];
            if (this.mHorizontalResolution != 2) {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            } else {
                solverVariable = solverVariableCreateObjectVariable6;
                solverVariable2 = solverVariableCreateObjectVariable5;
            }
            if (z9) {
                ?? r111 = this;
                verticalWidgetRun = r111.verticalRun;
                if (verticalWidgetRun != null) {
                    dependencyNode = verticalWidgetRun.start;
                    if (!dependencyNode.resolved) {
                    }
                }
                i12 = 8;
                i13 = 0;
                i14 = 1;
                r15 = r111;
            } else {
                i12 = 8;
                i13 = 0;
                i14 = 1;
                r15 = this;
            }
            i15 = i14;
            r16 = r15;
            if (r16.mVerticalResolution == 2) {
                if (r16.mListDimensionBehaviors[i14] == dimensionBehaviour2) {
                    r9 = i13;
                } else {
                    r9 = i13;
                }
                if (r9 != 0) {
                    i9 = i13;
                }
                constraintWidget3 = r16.mParent;
                if (constraintWidget3 != null) {
                    solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
                } else {
                    solverVariableCreateObjectVariable = null;
                }
                constraintWidget4 = r16.mParent;
                if (constraintWidget4 != null) {
                    solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
                } else {
                    solverVariableCreateObjectVariable2 = null;
                }
                if (r16.mBaselineDistance <= 0) {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                        if (z11 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                        }
                        r27 = i13;
                    } else {
                        if (r16.mVisibility == i12) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        }
                        r27 = z17;
                    }
                } else {
                    constraintAnchor = r16.mBaseline;
                    if (constraintAnchor.mTarget != null) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                        if (z11 != 0) {
                            linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                        }
                        r27 = i13;
                    } else {
                        if (r16.mVisibility == i12) {
                            linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                        } else {
                            linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                        }
                        r27 = z17;
                    }
                }
                boolean z35 = r16.isTerminalWidget[i14];
                dimensionBehaviourArr = r16.mListDimensionBehaviors;
                DimensionBehaviour dimensionBehaviour13 = dimensionBehaviourArr[i14];
                ConstraintAnchor constraintAnchor16 = r16.mTop;
                ConstraintAnchor constraintAnchor17 = r16.mBottom;
                int i319 = r16.f7396mY;
                int i3110 = r16.mMinHeight;
                int i3111 = r16.mMaxDimension[i14];
                float f17 = r16.mVerticalBiasPercent;
                if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                    z19 = true;
                } else {
                    z19 = false;
                }
                applyConstraints(linearSystem, false, z11, z10, z35, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour13, r9, constraintAnchor16, constraintAnchor17, i319, i9, i3110, i3111, f17, z15, z19, z12, z13, z18, i27, i26, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
            }
            if (z14) {
                if (this.mResolvedDimensionRatioSide == 1) {
                    linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
                } else {
                    linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
                }
            }
            if (this.mCenter.isConnected()) {
                linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
            }
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
        i10 = -1;
        if (z14) {
            z15 = false;
        } else {
            z15 = false;
        }
        dimensionBehaviour = this.mListDimensionBehaviors[0];
        dimensionBehaviour2 = DimensionBehaviour.WRAP_CONTENT;
        if (dimensionBehaviour == dimensionBehaviour2) {
            z16 = false;
        } else {
            z16 = false;
        }
        if (z16) {
            i11 = 0;
        } else {
            i11 = i23;
        }
        z17 = !this.mCenter.isConnected();
        boolean[] zArr7 = this.mIsInBarrier;
        boolean z214 = zArr7[0];
        z18 = zArr7[1];
        if (this.mHorizontalResolution != 2) {
            solverVariable = solverVariableCreateObjectVariable6;
            solverVariable2 = solverVariableCreateObjectVariable5;
        } else {
            solverVariable = solverVariableCreateObjectVariable6;
            solverVariable2 = solverVariableCreateObjectVariable5;
        }
        if (z9) {
            ?? r112 = this;
            verticalWidgetRun = r112.verticalRun;
            if (verticalWidgetRun != null) {
                dependencyNode = verticalWidgetRun.start;
                if (!dependencyNode.resolved) {
                }
            }
            i12 = 8;
            i13 = 0;
            i14 = 1;
            r15 = r112;
        } else {
            i12 = 8;
            i13 = 0;
            i14 = 1;
            r15 = this;
        }
        i15 = i14;
        r16 = r15;
        if (r16.mVerticalResolution == 2) {
            if (r16.mListDimensionBehaviors[i14] == dimensionBehaviour2) {
                r9 = i13;
            } else {
                r9 = i13;
            }
            if (r9 != 0) {
                i9 = i13;
            }
            constraintWidget3 = r16.mParent;
            if (constraintWidget3 != null) {
                solverVariableCreateObjectVariable = linearSystem.createObjectVariable(constraintWidget3.mBottom);
            } else {
                solverVariableCreateObjectVariable = null;
            }
            constraintWidget4 = r16.mParent;
            if (constraintWidget4 != null) {
                solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(constraintWidget4.mTop);
            } else {
                solverVariableCreateObjectVariable2 = null;
            }
            if (r16.mBaselineDistance <= 0) {
                constraintAnchor = r16.mBaseline;
                if (constraintAnchor.mTarget != null) {
                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                    linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                    if (z11 != 0) {
                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                    }
                    r27 = i13;
                } else {
                    if (r16.mVisibility == i12) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                    } else {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                    }
                    r27 = z17;
                }
            } else {
                constraintAnchor = r16.mBaseline;
                if (constraintAnchor.mTarget != null) {
                    linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                    linearSystem.addEquality(solverVariable3, linearSystem.createObjectVariable(r16.mBaseline.mTarget), r16.mBaseline.getMargin(), i12);
                    if (z11 != 0) {
                        linearSystem.addGreaterThan(solverVariableCreateObjectVariable, linearSystem.createObjectVariable(r16.mBottom), i13, 5);
                    }
                    r27 = i13;
                } else {
                    if (r16.mVisibility == i12) {
                        linearSystem.addEquality(solverVariable3, solverVariable5, constraintAnchor.getMargin(), i12);
                    } else {
                        linearSystem.addEquality(solverVariable3, solverVariable5, getBaselineDistance(), i12);
                    }
                    r27 = z17;
                }
            }
            boolean z36 = r16.isTerminalWidget[i14];
            dimensionBehaviourArr = r16.mListDimensionBehaviors;
            DimensionBehaviour dimensionBehaviour14 = dimensionBehaviourArr[i14];
            ConstraintAnchor constraintAnchor18 = r16.mTop;
            ConstraintAnchor constraintAnchor19 = r16.mBottom;
            int i3112 = r16.f7396mY;
            int i3113 = r16.mMinHeight;
            int i3114 = r16.mMaxDimension[i14];
            float f18 = r16.mVerticalBiasPercent;
            if (dimensionBehaviourArr[0] == dimensionBehaviour4) {
                z19 = true;
            } else {
                z19 = false;
            }
            applyConstraints(linearSystem, false, z11, z10, z36, solverVariableCreateObjectVariable2, solverVariableCreateObjectVariable, dimensionBehaviour14, r9, constraintAnchor18, constraintAnchor19, i3112, i9, i3113, i3114, f18, z15, z19, z12, z13, z18, i27, i26, r16.mMatchConstraintMinHeight, r16.mMatchConstraintMaxHeight, r16.mMatchConstraintPercentHeight, r27);
        }
        if (z14) {
            if (this.mResolvedDimensionRatioSide == 1) {
                linearSystem.addRatio(solverVariable4, solverVariable5, solverVariable, solverVariable2, this.mResolvedDimensionRatio, 8);
            } else {
                linearSystem.addRatio(solverVariable, solverVariable2, solverVariable4, solverVariable5, this.mResolvedDimensionRatio, 8);
            }
        }
        if (this.mCenter.isConnected()) {
            linearSystem.addCenterPoint(this, this.mCenter.getTarget().getOwner(), (float) Math.toRadians(this.mCircleConstraintAngle + 90.0f), this.mCenter.getMargin());
        }
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
    }

    public boolean allowedInBarrier() {
        return this.mVisibility != 8;
    }

    public void connect(ConstraintAnchor constraintAnchor, ConstraintAnchor constraintAnchor2, int i9) {
        if (constraintAnchor.getOwner() == this) {
            connect(constraintAnchor.getType(), constraintAnchor2.getOwner(), constraintAnchor2.getType(), i9);
        }
    }

    public void connectCircularConstraint(ConstraintWidget constraintWidget, float f9, int i9) {
        ConstraintAnchor.Type type = ConstraintAnchor.Type.CENTER;
        immediateConnect(type, constraintWidget, type, i9, 0);
        this.mCircleConstraintAngle = f9;
    }

    public void copy(ConstraintWidget constraintWidget, HashMap<ConstraintWidget, ConstraintWidget> map) {
        this.mHorizontalResolution = constraintWidget.mHorizontalResolution;
        this.mVerticalResolution = constraintWidget.mVerticalResolution;
        this.mMatchConstraintDefaultWidth = constraintWidget.mMatchConstraintDefaultWidth;
        this.mMatchConstraintDefaultHeight = constraintWidget.mMatchConstraintDefaultHeight;
        int[] iArr = this.mResolvedMatchConstraintDefault;
        int[] iArr2 = constraintWidget.mResolvedMatchConstraintDefault;
        iArr[0] = iArr2[0];
        iArr[1] = iArr2[1];
        this.mMatchConstraintMinWidth = constraintWidget.mMatchConstraintMinWidth;
        this.mMatchConstraintMaxWidth = constraintWidget.mMatchConstraintMaxWidth;
        this.mMatchConstraintMinHeight = constraintWidget.mMatchConstraintMinHeight;
        this.mMatchConstraintMaxHeight = constraintWidget.mMatchConstraintMaxHeight;
        this.mMatchConstraintPercentHeight = constraintWidget.mMatchConstraintPercentHeight;
        this.mIsWidthWrapContent = constraintWidget.mIsWidthWrapContent;
        this.mIsHeightWrapContent = constraintWidget.mIsHeightWrapContent;
        this.mResolvedDimensionRatioSide = constraintWidget.mResolvedDimensionRatioSide;
        this.mResolvedDimensionRatio = constraintWidget.mResolvedDimensionRatio;
        int[] iArr3 = constraintWidget.mMaxDimension;
        this.mMaxDimension = Arrays.copyOf(iArr3, iArr3.length);
        this.mCircleConstraintAngle = constraintWidget.mCircleConstraintAngle;
        this.hasBaseline = constraintWidget.hasBaseline;
        this.inPlaceholder = constraintWidget.inPlaceholder;
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mListDimensionBehaviors = (DimensionBehaviour[]) Arrays.copyOf(this.mListDimensionBehaviors, 2);
        this.mParent = this.mParent == null ? null : map.get(constraintWidget.mParent);
        this.mWidth = constraintWidget.mWidth;
        this.mHeight = constraintWidget.mHeight;
        this.mDimensionRatio = constraintWidget.mDimensionRatio;
        this.mDimensionRatioSide = constraintWidget.mDimensionRatioSide;
        this.f7395mX = constraintWidget.f7395mX;
        this.f7396mY = constraintWidget.f7396mY;
        this.mRelX = constraintWidget.mRelX;
        this.mRelY = constraintWidget.mRelY;
        this.mOffsetX = constraintWidget.mOffsetX;
        this.mOffsetY = constraintWidget.mOffsetY;
        this.mBaselineDistance = constraintWidget.mBaselineDistance;
        this.mMinWidth = constraintWidget.mMinWidth;
        this.mMinHeight = constraintWidget.mMinHeight;
        this.mHorizontalBiasPercent = constraintWidget.mHorizontalBiasPercent;
        this.mVerticalBiasPercent = constraintWidget.mVerticalBiasPercent;
        this.mCompanionWidget = constraintWidget.mCompanionWidget;
        this.mContainerItemSkip = constraintWidget.mContainerItemSkip;
        this.mVisibility = constraintWidget.mVisibility;
        this.mDebugName = constraintWidget.mDebugName;
        this.mType = constraintWidget.mType;
        this.mDistToTop = constraintWidget.mDistToTop;
        this.mDistToLeft = constraintWidget.mDistToLeft;
        this.mDistToRight = constraintWidget.mDistToRight;
        this.mDistToBottom = constraintWidget.mDistToBottom;
        this.mLeftHasCentered = constraintWidget.mLeftHasCentered;
        this.mRightHasCentered = constraintWidget.mRightHasCentered;
        this.mTopHasCentered = constraintWidget.mTopHasCentered;
        this.mBottomHasCentered = constraintWidget.mBottomHasCentered;
        this.mHorizontalWrapVisited = constraintWidget.mHorizontalWrapVisited;
        this.mVerticalWrapVisited = constraintWidget.mVerticalWrapVisited;
        this.mHorizontalChainStyle = constraintWidget.mHorizontalChainStyle;
        this.mVerticalChainStyle = constraintWidget.mVerticalChainStyle;
        this.mHorizontalChainFixedPosition = constraintWidget.mHorizontalChainFixedPosition;
        this.mVerticalChainFixedPosition = constraintWidget.mVerticalChainFixedPosition;
        float[] fArr = this.mWeight;
        float[] fArr2 = constraintWidget.mWeight;
        fArr[0] = fArr2[0];
        fArr[1] = fArr2[1];
        ConstraintWidget[] constraintWidgetArr = this.mListNextMatchConstraintsWidget;
        ConstraintWidget[] constraintWidgetArr2 = constraintWidget.mListNextMatchConstraintsWidget;
        constraintWidgetArr[0] = constraintWidgetArr2[0];
        constraintWidgetArr[1] = constraintWidgetArr2[1];
        ConstraintWidget[] constraintWidgetArr3 = this.mNextChainWidget;
        ConstraintWidget[] constraintWidgetArr4 = constraintWidget.mNextChainWidget;
        constraintWidgetArr3[0] = constraintWidgetArr4[0];
        constraintWidgetArr3[1] = constraintWidgetArr4[1];
        ConstraintWidget constraintWidget2 = constraintWidget.mHorizontalNextWidget;
        this.mHorizontalNextWidget = constraintWidget2 == null ? null : map.get(constraintWidget2);
        ConstraintWidget constraintWidget3 = constraintWidget.mVerticalNextWidget;
        this.mVerticalNextWidget = constraintWidget3 != null ? map.get(constraintWidget3) : null;
    }

    public void createObjectVariables(LinearSystem linearSystem) {
        linearSystem.createObjectVariable(this.mLeft);
        linearSystem.createObjectVariable(this.mTop);
        linearSystem.createObjectVariable(this.mRight);
        linearSystem.createObjectVariable(this.mBottom);
        if (this.mBaselineDistance > 0) {
            linearSystem.createObjectVariable(this.mBaseline);
        }
    }

    public void ensureMeasureRequested() {
        this.mMeasureRequested = true;
    }

    public void ensureWidgetRuns() {
        if (this.horizontalRun == null) {
            this.horizontalRun = new HorizontalWidgetRun(this);
        }
        if (this.verticalRun == null) {
            this.verticalRun = new VerticalWidgetRun(this);
        }
    }

    public ConstraintAnchor getAnchor(ConstraintAnchor.Type type) {
        switch (C23511.f7397x6930e354[type.ordinal()]) {
            case 1:
                return this.mLeft;
            case 2:
                return this.mTop;
            case 3:
                return this.mRight;
            case 4:
                return this.mBottom;
            case 5:
                return this.mBaseline;
            case 6:
                return this.mCenter;
            case 7:
                return this.mCenterX;
            case 8:
                return this.mCenterY;
            case 9:
                return null;
            default:
                throw new AssertionError(type.name());
        }
    }

    public ArrayList<ConstraintAnchor> getAnchors() {
        return this.mAnchors;
    }

    public int getBaselineDistance() {
        return this.mBaselineDistance;
    }

    public float getBiasPercent(int i9) {
        if (i9 == 0) {
            return this.mHorizontalBiasPercent;
        }
        if (i9 == 1) {
            return this.mVerticalBiasPercent;
        }
        return -1.0f;
    }

    public int getBottom() {
        return getY() + this.mHeight;
    }

    public Object getCompanionWidget() {
        return this.mCompanionWidget;
    }

    public int getContainerItemSkip() {
        return this.mContainerItemSkip;
    }

    public String getDebugName() {
        return this.mDebugName;
    }

    public DimensionBehaviour getDimensionBehaviour(int i9) {
        if (i9 == 0) {
            return getHorizontalDimensionBehaviour();
        }
        if (i9 == 1) {
            return getVerticalDimensionBehaviour();
        }
        return null;
    }

    public float getDimensionRatio() {
        return this.mDimensionRatio;
    }

    public int getDimensionRatioSide() {
        return this.mDimensionRatioSide;
    }

    public boolean getHasBaseline() {
        return this.hasBaseline;
    }

    public int getHeight() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mHeight;
    }

    public float getHorizontalBiasPercent() {
        return this.mHorizontalBiasPercent;
    }

    public ConstraintWidget getHorizontalChainControlWidget() {
        if (!isInHorizontalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.LEFT);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.RIGHT).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int getHorizontalChainStyle() {
        return this.mHorizontalChainStyle;
    }

    public DimensionBehaviour getHorizontalDimensionBehaviour() {
        return this.mListDimensionBehaviors[0];
    }

    public int getHorizontalMargin() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        int i9 = constraintAnchor != null ? constraintAnchor.mMargin : 0;
        ConstraintAnchor constraintAnchor2 = this.mRight;
        return constraintAnchor2 != null ? i9 + constraintAnchor2.mMargin : i9;
    }

    public int getLastHorizontalMeasureSpec() {
        return this.mLastHorizontalMeasureSpec;
    }

    public int getLastVerticalMeasureSpec() {
        return this.mLastVerticalMeasureSpec;
    }

    public int getLeft() {
        return getX();
    }

    public int getLength(int i9) {
        if (i9 == 0) {
            return getWidth();
        }
        if (i9 == 1) {
            return getHeight();
        }
        return 0;
    }

    public int getMaxHeight() {
        return this.mMaxDimension[1];
    }

    public int getMaxWidth() {
        return this.mMaxDimension[0];
    }

    public int getMinHeight() {
        return this.mMinHeight;
    }

    public int getMinWidth() {
        return this.mMinWidth;
    }

    public ConstraintWidget getNextChainMember(int i9) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i9 != 0) {
            if (i9 == 1 && (constraintAnchor2 = (constraintAnchor = this.mBottom).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public int getOptimizerWrapHeight() {
        int iMax;
        int i9 = this.mHeight;
        if (this.mListDimensionBehaviors[1] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i9;
        }
        if (this.mMatchConstraintDefaultHeight == 1) {
            iMax = Math.max(this.mMatchConstraintMinHeight, i9);
        } else {
            iMax = this.mMatchConstraintMinHeight;
            if (iMax > 0) {
                this.mHeight = iMax;
            } else {
                iMax = 0;
            }
        }
        int i10 = this.mMatchConstraintMaxHeight;
        return (i10 <= 0 || i10 >= iMax) ? iMax : i10;
    }

    public int getOptimizerWrapWidth() {
        int iMax;
        int i9 = this.mWidth;
        if (this.mListDimensionBehaviors[0] != DimensionBehaviour.MATCH_CONSTRAINT) {
            return i9;
        }
        if (this.mMatchConstraintDefaultWidth == 1) {
            iMax = Math.max(this.mMatchConstraintMinWidth, i9);
        } else {
            iMax = this.mMatchConstraintMinWidth;
            if (iMax > 0) {
                this.mWidth = iMax;
            } else {
                iMax = 0;
            }
        }
        int i10 = this.mMatchConstraintMaxWidth;
        return (i10 <= 0 || i10 >= iMax) ? iMax : i10;
    }

    public ConstraintWidget getParent() {
        return this.mParent;
    }

    public ConstraintWidget getPreviousChainMember(int i9) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i9 != 0) {
            if (i9 == 1 && (constraintAnchor2 = (constraintAnchor = this.mTop).mTarget) != null && constraintAnchor2.mTarget == constraintAnchor) {
                return constraintAnchor2.mOwner;
            }
            return null;
        }
        ConstraintAnchor constraintAnchor3 = this.mLeft;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        if (constraintAnchor4 == null || constraintAnchor4.mTarget != constraintAnchor3) {
            return null;
        }
        return constraintAnchor4.mOwner;
    }

    public int getRelativePositioning(int i9) {
        if (i9 == 0) {
            return this.mRelX;
        }
        if (i9 == 1) {
            return this.mRelY;
        }
        return 0;
    }

    public int getRight() {
        return getX() + this.mWidth;
    }

    public int getRootX() {
        return this.f7395mX + this.mOffsetX;
    }

    public int getRootY() {
        return this.f7396mY + this.mOffsetY;
    }

    public WidgetRun getRun(int i9) {
        if (i9 == 0) {
            return this.horizontalRun;
        }
        if (i9 == 1) {
            return this.verticalRun;
        }
        return null;
    }

    public int getTop() {
        return getY();
    }

    public String getType() {
        return this.mType;
    }

    public float getVerticalBiasPercent() {
        return this.mVerticalBiasPercent;
    }

    public ConstraintWidget getVerticalChainControlWidget() {
        if (!isInVerticalChain()) {
            return null;
        }
        ConstraintWidget constraintWidget = this;
        ConstraintWidget constraintWidget2 = null;
        while (constraintWidget2 == null && constraintWidget != null) {
            ConstraintAnchor anchor = constraintWidget.getAnchor(ConstraintAnchor.Type.TOP);
            ConstraintAnchor target = anchor == null ? null : anchor.getTarget();
            ConstraintWidget owner = target == null ? null : target.getOwner();
            if (owner == getParent()) {
                return constraintWidget;
            }
            ConstraintAnchor target2 = owner == null ? null : owner.getAnchor(ConstraintAnchor.Type.BOTTOM).getTarget();
            if (target2 == null || target2.getOwner() == constraintWidget) {
                constraintWidget = owner;
            } else {
                constraintWidget2 = constraintWidget;
            }
        }
        return constraintWidget2;
    }

    public int getVerticalChainStyle() {
        return this.mVerticalChainStyle;
    }

    public DimensionBehaviour getVerticalDimensionBehaviour() {
        return this.mListDimensionBehaviors[1];
    }

    public int getVerticalMargin() {
        int i9 = this.mLeft != null ? this.mTop.mMargin : 0;
        return this.mRight != null ? i9 + this.mBottom.mMargin : i9;
    }

    public int getVisibility() {
        return this.mVisibility;
    }

    public int getWidth() {
        if (this.mVisibility == 8) {
            return 0;
        }
        return this.mWidth;
    }

    public int getWrapBehaviorInParent() {
        return this.mWrapBehaviorInParent;
    }

    public int getX() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f7395mX : ((ConstraintWidgetContainer) constraintWidget).mPaddingLeft + this.f7395mX;
    }

    public int getY() {
        ConstraintWidget constraintWidget = this.mParent;
        return (constraintWidget == null || !(constraintWidget instanceof ConstraintWidgetContainer)) ? this.f7396mY : ((ConstraintWidgetContainer) constraintWidget).mPaddingTop + this.f7396mY;
    }

    public boolean hasBaseline() {
        return this.hasBaseline;
    }

    public boolean hasDanglingDimension(int i9) {
        if (i9 == 0) {
            return (this.mLeft.mTarget != null ? 1 : 0) + (this.mRight.mTarget != null ? 1 : 0) < 2;
        }
        return ((this.mTop.mTarget != null ? 1 : 0) + (this.mBottom.mTarget != null ? 1 : 0)) + (this.mBaseline.mTarget != null ? 1 : 0) < 2;
    }

    public boolean hasDependencies() {
        int size = this.mAnchors.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (this.mAnchors.get(i9).hasDependents()) {
                return true;
            }
        }
        return false;
    }

    public boolean hasDimensionOverride() {
        return (this.mWidthOverride == -1 && this.mHeightOverride == -1) ? false : true;
    }

    public boolean hasResolvedTargets(int i9, int i10) {
        ConstraintAnchor constraintAnchor;
        ConstraintAnchor constraintAnchor2;
        if (i9 == 0) {
            ConstraintAnchor constraintAnchor3 = this.mLeft.mTarget;
            return constraintAnchor3 != null && constraintAnchor3.hasFinalValue() && (constraintAnchor2 = this.mRight.mTarget) != null && constraintAnchor2.hasFinalValue() && (this.mRight.mTarget.getFinalValue() - this.mRight.getMargin()) - (this.mLeft.mTarget.getFinalValue() + this.mLeft.getMargin()) >= i10;
        }
        ConstraintAnchor constraintAnchor4 = this.mTop.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.hasFinalValue() && (constraintAnchor = this.mBottom.mTarget) != null && constraintAnchor.hasFinalValue() && (this.mBottom.mTarget.getFinalValue() - this.mBottom.getMargin()) - (this.mTop.mTarget.getFinalValue() + this.mTop.getMargin()) >= i10;
        return false;
    }

    public void immediateConnect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i9, int i10) {
        getAnchor(type).connect(constraintWidget.getAnchor(type2), i9, i10, true);
    }

    public boolean isHeightWrapContent() {
        return this.mIsHeightWrapContent;
    }

    public boolean isHorizontalSolvingPassDone() {
        return this.horizontalSolvingPass;
    }

    public boolean isInBarrier(int i9) {
        return this.mIsInBarrier[i9];
    }

    public boolean isInHorizontalChain() {
        ConstraintAnchor constraintAnchor = this.mLeft;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mRight;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInPlaceholder() {
        return this.inPlaceholder;
    }

    public boolean isInVerticalChain() {
        ConstraintAnchor constraintAnchor = this.mTop;
        ConstraintAnchor constraintAnchor2 = constraintAnchor.mTarget;
        if (constraintAnchor2 != null && constraintAnchor2.mTarget == constraintAnchor) {
            return true;
        }
        ConstraintAnchor constraintAnchor3 = this.mBottom;
        ConstraintAnchor constraintAnchor4 = constraintAnchor3.mTarget;
        return constraintAnchor4 != null && constraintAnchor4.mTarget == constraintAnchor3;
    }

    public boolean isInVirtualLayout() {
        return this.mInVirtualLayout;
    }

    public boolean isMeasureRequested() {
        return this.mMeasureRequested && this.mVisibility != 8;
    }

    public boolean isResolvedHorizontally() {
        return this.resolvedHorizontal || (this.mLeft.hasFinalValue() && this.mRight.hasFinalValue());
    }

    public boolean isResolvedVertically() {
        return this.resolvedVertical || (this.mTop.hasFinalValue() && this.mBottom.hasFinalValue());
    }

    public boolean isRoot() {
        return this.mParent == null;
    }

    public boolean isSpreadHeight() {
        return this.mMatchConstraintDefaultHeight == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinHeight == 0 && this.mMatchConstraintMaxHeight == 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isSpreadWidth() {
        return this.mMatchConstraintDefaultWidth == 0 && this.mDimensionRatio == 0.0f && this.mMatchConstraintMinWidth == 0 && this.mMatchConstraintMaxWidth == 0 && this.mListDimensionBehaviors[0] == DimensionBehaviour.MATCH_CONSTRAINT;
    }

    public boolean isVerticalSolvingPassDone() {
        return this.verticalSolvingPass;
    }

    public boolean isWidthWrapContent() {
        return this.mIsWidthWrapContent;
    }

    public void markHorizontalSolvingPassDone() {
        this.horizontalSolvingPass = true;
    }

    public void markVerticalSolvingPassDone() {
        this.verticalSolvingPass = true;
    }

    public boolean oppositeDimensionDependsOn(int i9) {
        char c9 = i9 == 0 ? (char) 1 : (char) 0;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[i9];
        DimensionBehaviour dimensionBehaviour2 = dimensionBehaviourArr[c9];
        DimensionBehaviour dimensionBehaviour3 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour3 && dimensionBehaviour2 == dimensionBehaviour3;
    }

    public boolean oppositeDimensionsTied() {
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.MATCH_CONSTRAINT;
        return dimensionBehaviour == dimensionBehaviour2 && dimensionBehaviourArr[1] == dimensionBehaviour2;
    }

    public void reset() {
        this.mLeft.reset();
        this.mTop.reset();
        this.mRight.reset();
        this.mBottom.reset();
        this.mBaseline.reset();
        this.mCenterX.reset();
        this.mCenterY.reset();
        this.mCenter.reset();
        this.mParent = null;
        this.mCircleConstraintAngle = 0.0f;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.f7395mX = 0;
        this.f7396mY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        this.mMinWidth = 0;
        this.mMinHeight = 0;
        float f9 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f9;
        this.mVerticalBiasPercent = f9;
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        dimensionBehaviourArr[0] = dimensionBehaviour;
        dimensionBehaviourArr[1] = dimensionBehaviour;
        this.mCompanionWidget = null;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mType = null;
        this.mHorizontalWrapVisited = false;
        this.mVerticalWrapVisited = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mHorizontalChainFixedPosition = false;
        this.mVerticalChainFixedPosition = false;
        float[] fArr = this.mWeight;
        fArr[0] = -1.0f;
        fArr[1] = -1.0f;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        int[] iArr = this.mMaxDimension;
        iArr[0] = Integer.MAX_VALUE;
        iArr[1] = Integer.MAX_VALUE;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mMatchConstraintMaxWidth = Integer.MAX_VALUE;
        this.mMatchConstraintMaxHeight = Integer.MAX_VALUE;
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMinHeight = 0;
        this.mResolvedHasRatio = false;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mGroupsToSolver = false;
        boolean[] zArr = this.isTerminalWidget;
        zArr[0] = true;
        zArr[1] = true;
        this.mInVirtualLayout = false;
        boolean[] zArr2 = this.mIsInBarrier;
        zArr2[0] = false;
        zArr2[1] = false;
        this.mMeasureRequested = true;
        int[] iArr2 = this.mResolvedMatchConstraintDefault;
        iArr2[0] = 0;
        iArr2[1] = 0;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
    }

    public void resetAllConstraints() {
        resetAnchors();
        setVerticalBiasPercent(DEFAULT_BIAS);
        setHorizontalBiasPercent(DEFAULT_BIAS);
    }

    public void resetAnchor(ConstraintAnchor constraintAnchor) {
        if (getParent() != null && (getParent() instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        ConstraintAnchor anchor = getAnchor(ConstraintAnchor.Type.LEFT);
        ConstraintAnchor anchor2 = getAnchor(ConstraintAnchor.Type.RIGHT);
        ConstraintAnchor anchor3 = getAnchor(ConstraintAnchor.Type.TOP);
        ConstraintAnchor anchor4 = getAnchor(ConstraintAnchor.Type.BOTTOM);
        ConstraintAnchor anchor5 = getAnchor(ConstraintAnchor.Type.CENTER);
        ConstraintAnchor anchor6 = getAnchor(ConstraintAnchor.Type.CENTER_X);
        ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.CENTER_Y);
        if (constraintAnchor == anchor5) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor.reset();
                anchor2.reset();
            }
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor6) {
            if (anchor.isConnected() && anchor2.isConnected() && anchor.getTarget().getOwner() == anchor2.getTarget().getOwner()) {
                anchor.reset();
                anchor2.reset();
            }
            this.mHorizontalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor7) {
            if (anchor3.isConnected() && anchor4.isConnected() && anchor3.getTarget().getOwner() == anchor4.getTarget().getOwner()) {
                anchor3.reset();
                anchor4.reset();
            }
            this.mVerticalBiasPercent = 0.5f;
        } else if (constraintAnchor == anchor || constraintAnchor == anchor2) {
            if (anchor.isConnected() && anchor.getTarget() == anchor2.getTarget()) {
                anchor5.reset();
            }
        } else if ((constraintAnchor == anchor3 || constraintAnchor == anchor4) && anchor3.isConnected() && anchor3.getTarget() == anchor4.getTarget()) {
            anchor5.reset();
        }
        constraintAnchor.reset();
    }

    public void resetAnchors() {
        ConstraintWidget parent = getParent();
        if (parent != null && (parent instanceof ConstraintWidgetContainer) && ((ConstraintWidgetContainer) getParent()).handlesInternalConstraints()) {
            return;
        }
        int size = this.mAnchors.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.mAnchors.get(i9).reset();
        }
    }

    public void resetFinalResolution() {
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        int size = this.mAnchors.size();
        for (int i9 = 0; i9 < size; i9++) {
            this.mAnchors.get(i9).resetFinalResolution();
        }
    }

    public void resetSolverVariables(Cache cache) {
        this.mLeft.resetSolverVariable(cache);
        this.mTop.resetSolverVariable(cache);
        this.mRight.resetSolverVariable(cache);
        this.mBottom.resetSolverVariable(cache);
        this.mBaseline.resetSolverVariable(cache);
        this.mCenter.resetSolverVariable(cache);
        this.mCenterX.resetSolverVariable(cache);
        this.mCenterY.resetSolverVariable(cache);
    }

    public void resetSolvingPassFlag() {
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
    }

    public StringBuilder serialize(StringBuilder sb) {
        sb.append("{\n");
        serializeAnchor(sb, "left", this.mLeft);
        serializeAnchor(sb, "top", this.mTop);
        serializeAnchor(sb, "right", this.mRight);
        serializeAnchor(sb, "bottom", this.mBottom);
        serializeAnchor(sb, "baseline", this.mBaseline);
        serializeAnchor(sb, "centerX", this.mCenterX);
        serializeAnchor(sb, "centerY", this.mCenterY);
        serializeCircle(sb, this.mCenter, this.mCircleConstraintAngle);
        serializeSize(sb, "width", this.mWidth, this.mMinWidth, this.mMaxDimension[0], this.mWidthOverride, this.mMatchConstraintMinWidth, this.mMatchConstraintDefaultWidth, this.mMatchConstraintPercentWidth, this.mWeight[0]);
        serializeSize(sb, "height", this.mHeight, this.mMinHeight, this.mMaxDimension[1], this.mHeightOverride, this.mMatchConstraintMinHeight, this.mMatchConstraintDefaultHeight, this.mMatchConstraintPercentHeight, this.mWeight[1]);
        serializeDimensionRatio(sb, "dimensionRatio", this.mDimensionRatio, this.mDimensionRatioSide);
        serializeAttribute(sb, "horizontalBias", this.mHorizontalBiasPercent, DEFAULT_BIAS);
        serializeAttribute(sb, "verticalBias", this.mVerticalBiasPercent, DEFAULT_BIAS);
        sb.append("}\n");
        return sb;
    }

    public void setBaselineDistance(int i9) {
        this.mBaselineDistance = i9;
        this.hasBaseline = i9 > 0;
    }

    public void setCompanionWidget(Object obj) {
        this.mCompanionWidget = obj;
    }

    public void setContainerItemSkip(int i9) {
        if (i9 >= 0) {
            this.mContainerItemSkip = i9;
        } else {
            this.mContainerItemSkip = 0;
        }
    }

    public void setDebugName(String str) {
        this.mDebugName = str;
    }

    public void setDebugSolverName(LinearSystem linearSystem, String str) {
        this.mDebugName = str;
        SolverVariable solverVariableCreateObjectVariable = linearSystem.createObjectVariable(this.mLeft);
        SolverVariable solverVariableCreateObjectVariable2 = linearSystem.createObjectVariable(this.mTop);
        SolverVariable solverVariableCreateObjectVariable3 = linearSystem.createObjectVariable(this.mRight);
        SolverVariable solverVariableCreateObjectVariable4 = linearSystem.createObjectVariable(this.mBottom);
        solverVariableCreateObjectVariable.setName(str + ".left");
        solverVariableCreateObjectVariable2.setName(str + ".top");
        solverVariableCreateObjectVariable3.setName(str + ".right");
        solverVariableCreateObjectVariable4.setName(str + ".bottom");
        linearSystem.createObjectVariable(this.mBaseline).setName(str + ".baseline");
    }

    public void setDimension(int i9, int i10) {
        this.mWidth = i9;
        int i11 = this.mMinWidth;
        if (i9 < i11) {
            this.mWidth = i11;
        }
        this.mHeight = i10;
        int i12 = this.mMinHeight;
        if (i10 < i12) {
            this.mHeight = i12;
        }
    }

    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[PHI: r0
  0x0086: PHI (r0v2 int) = (r0v1 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int), (r0v0 int) binds: [B:46:0x0086, B:36:0x007f, B:24:0x0051, B:26:0x0057, B:28:0x0063, B:30:0x0067] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:39:0x0086 -> B:40:0x0087). Please report as a decompilation issue!!! */
    public void setDimensionRatio(String str) {
        float fAbs;
        int i9 = 0;
        if (str == null || str.length() == 0) {
            this.mDimensionRatio = 0.0f;
            return;
        }
        int length = str.length();
        int iIndexOf = str.indexOf(44);
        int i10 = 0;
        int i11 = -1;
        if (iIndexOf > 0 && iIndexOf < length - 1) {
            String strSubstring = str.substring(0, iIndexOf);
            if (!strSubstring.equalsIgnoreCase("W")) {
                i10 = strSubstring.equalsIgnoreCase("H") ? 1 : -1;
            }
            i11 = i10;
            i10 = iIndexOf + 1;
        }
        int iIndexOf2 = str.indexOf(58);
        try {
            if (iIndexOf2 < 0 || iIndexOf2 >= length - 1) {
                String strSubstring2 = str.substring(i10);
                if (strSubstring2.length() > 0) {
                    fAbs = Float.parseFloat(strSubstring2);
                } else {
                    fAbs = i9;
                }
            } else {
                String strSubstring3 = str.substring(i10, iIndexOf2);
                String strSubstring4 = str.substring(iIndexOf2 + 1);
                if (strSubstring3.length() <= 0 || strSubstring4.length() <= 0) {
                    fAbs = i9;
                } else {
                    float f9 = Float.parseFloat(strSubstring3);
                    float f10 = Float.parseFloat(strSubstring4);
                    if (f9 <= 0.0f || f10 <= 0.0f) {
                        fAbs = i9;
                    } else {
                        fAbs = i11 == 1 ? Math.abs(f10 / f9) : Math.abs(f9 / f10);
                    }
                }
            }
        } catch (NumberFormatException unused) {
        }
        i9 = (fAbs > i9 ? 1 : (fAbs == i9 ? 0 : -1));
        if (i9 > 0) {
            this.mDimensionRatio = fAbs;
            this.mDimensionRatioSide = i11;
        }
    }

    public void setFinalBaseline(int i9) {
        if (this.hasBaseline) {
            int i10 = i9 - this.mBaselineDistance;
            int i11 = this.mHeight + i10;
            this.f7396mY = i10;
            this.mTop.setFinalValue(i10);
            this.mBottom.setFinalValue(i11);
            this.mBaseline.setFinalValue(i9);
            this.resolvedVertical = true;
        }
    }

    public void setFinalFrame(int i9, int i10, int i11, int i12, int i13, int i14) {
        setFrame(i9, i10, i11, i12);
        setBaselineDistance(i13);
        if (i14 == 0) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = false;
        } else if (i14 == 1) {
            this.resolvedHorizontal = false;
            this.resolvedVertical = true;
        } else if (i14 == 2) {
            this.resolvedHorizontal = true;
            this.resolvedVertical = true;
        } else {
            this.resolvedHorizontal = false;
            this.resolvedVertical = false;
        }
    }

    public void setFinalHorizontal(int i9, int i10) {
        if (this.resolvedHorizontal) {
            return;
        }
        this.mLeft.setFinalValue(i9);
        this.mRight.setFinalValue(i10);
        this.f7395mX = i9;
        this.mWidth = i10 - i9;
        this.resolvedHorizontal = true;
    }

    public void setFinalLeft(int i9) {
        this.mLeft.setFinalValue(i9);
        this.f7395mX = i9;
    }

    public void setFinalTop(int i9) {
        this.mTop.setFinalValue(i9);
        this.f7396mY = i9;
    }

    public void setFinalVertical(int i9, int i10) {
        if (this.resolvedVertical) {
            return;
        }
        this.mTop.setFinalValue(i9);
        this.mBottom.setFinalValue(i10);
        this.f7396mY = i9;
        this.mHeight = i10 - i9;
        if (this.hasBaseline) {
            this.mBaseline.setFinalValue(i9 + this.mBaselineDistance);
        }
        this.resolvedVertical = true;
    }

    public void setFrame(int i9, int i10, int i11, int i12) {
        int i13;
        int i14;
        int i15 = i11 - i9;
        int i16 = i12 - i10;
        this.f7395mX = i9;
        this.f7396mY = i10;
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        DimensionBehaviour[] dimensionBehaviourArr = this.mListDimensionBehaviors;
        DimensionBehaviour dimensionBehaviour = dimensionBehaviourArr[0];
        DimensionBehaviour dimensionBehaviour2 = DimensionBehaviour.FIXED;
        if (dimensionBehaviour == dimensionBehaviour2 && i15 < (i14 = this.mWidth)) {
            i15 = i14;
        }
        if (dimensionBehaviourArr[1] == dimensionBehaviour2 && i16 < (i13 = this.mHeight)) {
            i16 = i13;
        }
        this.mWidth = i15;
        this.mHeight = i16;
        int i17 = this.mMinHeight;
        if (i16 < i17) {
            this.mHeight = i17;
        }
        int i18 = this.mMinWidth;
        if (i15 < i18) {
            this.mWidth = i18;
        }
        int i19 = this.mMatchConstraintMaxWidth;
        if (i19 > 0 && dimensionBehaviour == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mWidth = Math.min(this.mWidth, i19);
        }
        int i20 = this.mMatchConstraintMaxHeight;
        if (i20 > 0 && this.mListDimensionBehaviors[1] == DimensionBehaviour.MATCH_CONSTRAINT) {
            this.mHeight = Math.min(this.mHeight, i20);
        }
        int i21 = this.mWidth;
        if (i15 != i21) {
            this.mWidthOverride = i21;
        }
        int i22 = this.mHeight;
        if (i16 != i22) {
            this.mHeightOverride = i22;
        }
    }

    public void setGoneMargin(ConstraintAnchor.Type type, int i9) {
        int i10 = C23511.f7397x6930e354[type.ordinal()];
        if (i10 == 1) {
            this.mLeft.mGoneMargin = i9;
            return;
        }
        if (i10 == 2) {
            this.mTop.mGoneMargin = i9;
            return;
        }
        if (i10 == 3) {
            this.mRight.mGoneMargin = i9;
        } else if (i10 == 4) {
            this.mBottom.mGoneMargin = i9;
        } else {
            if (i10 != 5) {
                return;
            }
            this.mBaseline.mGoneMargin = i9;
        }
    }

    public void setHasBaseline(boolean z9) {
        this.hasBaseline = z9;
    }

    public void setHeight(int i9) {
        this.mHeight = i9;
        int i10 = this.mMinHeight;
        if (i9 < i10) {
            this.mHeight = i10;
        }
    }

    public void setHeightWrapContent(boolean z9) {
        this.mIsHeightWrapContent = z9;
    }

    public void setHorizontalBiasPercent(float f9) {
        this.mHorizontalBiasPercent = f9;
    }

    public void setHorizontalChainStyle(int i9) {
        this.mHorizontalChainStyle = i9;
    }

    public void setHorizontalDimension(int i9, int i10) {
        this.f7395mX = i9;
        int i11 = i10 - i9;
        this.mWidth = i11;
        int i12 = this.mMinWidth;
        if (i11 < i12) {
            this.mWidth = i12;
        }
    }

    public void setHorizontalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[0] = dimensionBehaviour;
    }

    public void setHorizontalMatchStyle(int i9, int i10, int i11, float f9) {
        this.mMatchConstraintDefaultWidth = i9;
        this.mMatchConstraintMinWidth = i10;
        if (i11 == Integer.MAX_VALUE) {
            i11 = 0;
        }
        this.mMatchConstraintMaxWidth = i11;
        this.mMatchConstraintPercentWidth = f9;
        if (f9 <= 0.0f || f9 >= 1.0f || i9 != 0) {
            return;
        }
        this.mMatchConstraintDefaultWidth = 2;
    }

    public void setHorizontalWeight(float f9) {
        this.mWeight[0] = f9;
    }

    public void setInBarrier(int i9, boolean z9) {
        this.mIsInBarrier[i9] = z9;
    }

    public void setInPlaceholder(boolean z9) {
        this.inPlaceholder = z9;
    }

    public void setInVirtualLayout(boolean z9) {
        this.mInVirtualLayout = z9;
    }

    public void setLastMeasureSpec(int i9, int i10) {
        this.mLastHorizontalMeasureSpec = i9;
        this.mLastVerticalMeasureSpec = i10;
        setMeasureRequested(false);
    }

    public void setLength(int i9, int i10) {
        if (i10 == 0) {
            setWidth(i9);
        } else if (i10 == 1) {
            setHeight(i9);
        }
    }

    public void setMaxHeight(int i9) {
        this.mMaxDimension[1] = i9;
    }

    public void setMaxWidth(int i9) {
        this.mMaxDimension[0] = i9;
    }

    public void setMeasureRequested(boolean z9) {
        this.mMeasureRequested = z9;
    }

    public void setMinHeight(int i9) {
        if (i9 < 0) {
            this.mMinHeight = 0;
        } else {
            this.mMinHeight = i9;
        }
    }

    public void setMinWidth(int i9) {
        if (i9 < 0) {
            this.mMinWidth = 0;
        } else {
            this.mMinWidth = i9;
        }
    }

    public void setOffset(int i9, int i10) {
        this.mOffsetX = i9;
        this.mOffsetY = i10;
    }

    public void setOrigin(int i9, int i10) {
        this.f7395mX = i9;
        this.f7396mY = i10;
    }

    public void setParent(ConstraintWidget constraintWidget) {
        this.mParent = constraintWidget;
    }

    public void setRelativePositioning(int i9, int i10) {
        if (i10 == 0) {
            this.mRelX = i9;
        } else if (i10 == 1) {
            this.mRelY = i9;
        }
    }

    public void setType(String str) {
        this.mType = str;
    }

    public void setVerticalBiasPercent(float f9) {
        this.mVerticalBiasPercent = f9;
    }

    public void setVerticalChainStyle(int i9) {
        this.mVerticalChainStyle = i9;
    }

    public void setVerticalDimension(int i9, int i10) {
        this.f7396mY = i9;
        int i11 = i10 - i9;
        this.mHeight = i11;
        int i12 = this.mMinHeight;
        if (i11 < i12) {
            this.mHeight = i12;
        }
    }

    public void setVerticalDimensionBehaviour(DimensionBehaviour dimensionBehaviour) {
        this.mListDimensionBehaviors[1] = dimensionBehaviour;
    }

    public void setVerticalMatchStyle(int i9, int i10, int i11, float f9) {
        this.mMatchConstraintDefaultHeight = i9;
        this.mMatchConstraintMinHeight = i10;
        if (i11 == Integer.MAX_VALUE) {
            i11 = 0;
        }
        this.mMatchConstraintMaxHeight = i11;
        this.mMatchConstraintPercentHeight = f9;
        if (f9 <= 0.0f || f9 >= 1.0f || i9 != 0) {
            return;
        }
        this.mMatchConstraintDefaultHeight = 2;
    }

    public void setVerticalWeight(float f9) {
        this.mWeight[1] = f9;
    }

    public void setVisibility(int i9) {
        this.mVisibility = i9;
    }

    public void setWidth(int i9) {
        this.mWidth = i9;
        int i10 = this.mMinWidth;
        if (i9 < i10) {
            this.mWidth = i10;
        }
    }

    public void setWidthWrapContent(boolean z9) {
        this.mIsWidthWrapContent = z9;
    }

    public void setWrapBehaviorInParent(int i9) {
        if (i9 < 0 || i9 > 3) {
            return;
        }
        this.mWrapBehaviorInParent = i9;
    }

    public void setX(int i9) {
        this.f7395mX = i9;
    }

    public void setY(int i9) {
        this.f7396mY = i9;
    }

    public void setupDimensionRatio(boolean z9, boolean z10, boolean z11, boolean z12) {
        if (this.mResolvedDimensionRatioSide == -1) {
            if (z11 && !z12) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (!z11 && z12) {
                this.mResolvedDimensionRatioSide = 1;
                if (this.mDimensionRatioSide == -1) {
                    this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                }
            }
        }
        if (this.mResolvedDimensionRatioSide == 0 && (!this.mTop.isConnected() || !this.mBottom.isConnected())) {
            this.mResolvedDimensionRatioSide = 1;
        } else if (this.mResolvedDimensionRatioSide == 1 && (!this.mLeft.isConnected() || !this.mRight.isConnected())) {
            this.mResolvedDimensionRatioSide = 0;
        }
        if (this.mResolvedDimensionRatioSide == -1 && (!this.mTop.isConnected() || !this.mBottom.isConnected() || !this.mLeft.isConnected() || !this.mRight.isConnected())) {
            if (this.mTop.isConnected() && this.mBottom.isConnected()) {
                this.mResolvedDimensionRatioSide = 0;
            } else if (this.mLeft.isConnected() && this.mRight.isConnected()) {
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
        if (this.mResolvedDimensionRatioSide == -1) {
            int i9 = this.mMatchConstraintMinWidth;
            if (i9 > 0 && this.mMatchConstraintMinHeight == 0) {
                this.mResolvedDimensionRatioSide = 0;
            } else {
                if (i9 != 0 || this.mMatchConstraintMinHeight <= 0) {
                    return;
                }
                this.mResolvedDimensionRatio = 1.0f / this.mResolvedDimensionRatio;
                this.mResolvedDimensionRatioSide = 1;
            }
        }
    }

    public String toString() {
        String str;
        StringBuilder sb = new StringBuilder();
        String str2 = "";
        if (this.mType != null) {
            str = "type: " + this.mType + " ";
        } else {
            str = "";
        }
        sb.append(str);
        if (this.mDebugName != null) {
            str2 = "id: " + this.mDebugName + " ";
        }
        sb.append(str2);
        sb.append("(");
        sb.append(this.f7395mX);
        sb.append(", ");
        sb.append(this.f7396mY);
        sb.append(") - (");
        sb.append(this.mWidth);
        sb.append(" x ");
        sb.append(this.mHeight);
        sb.append(")");
        return sb.toString();
    }

    public void updateFromRuns(boolean z9, boolean z10) {
        int i9;
        int i10;
        boolean zIsResolved = z9 & this.horizontalRun.isResolved();
        boolean zIsResolved2 = z10 & this.verticalRun.isResolved();
        HorizontalWidgetRun horizontalWidgetRun = this.horizontalRun;
        int i11 = horizontalWidgetRun.start.value;
        VerticalWidgetRun verticalWidgetRun = this.verticalRun;
        int i12 = verticalWidgetRun.start.value;
        int i13 = horizontalWidgetRun.end.value;
        int i14 = verticalWidgetRun.end.value;
        int i15 = i14 - i12;
        if (i13 - i11 < 0 || i15 < 0 || i11 == Integer.MIN_VALUE || i11 == Integer.MAX_VALUE || i12 == Integer.MIN_VALUE || i12 == Integer.MAX_VALUE || i13 == Integer.MIN_VALUE || i13 == Integer.MAX_VALUE || i14 == Integer.MIN_VALUE || i14 == Integer.MAX_VALUE) {
            i13 = 0;
            i11 = 0;
            i14 = 0;
            i12 = 0;
        }
        int i16 = i13 - i11;
        int i17 = i14 - i12;
        if (zIsResolved) {
            this.f7395mX = i11;
        }
        if (zIsResolved2) {
            this.f7396mY = i12;
        }
        if (this.mVisibility == 8) {
            this.mWidth = 0;
            this.mHeight = 0;
            return;
        }
        if (zIsResolved) {
            if (this.mListDimensionBehaviors[0] == DimensionBehaviour.FIXED && i16 < (i10 = this.mWidth)) {
                i16 = i10;
            }
            this.mWidth = i16;
            int i18 = this.mMinWidth;
            if (i16 < i18) {
                this.mWidth = i18;
            }
        }
        if (zIsResolved2) {
            if (this.mListDimensionBehaviors[1] == DimensionBehaviour.FIXED && i17 < (i9 = this.mHeight)) {
                i17 = i9;
            }
            this.mHeight = i17;
            int i19 = this.mMinHeight;
            if (i17 < i19) {
                this.mHeight = i19;
            }
        }
    }

    public void updateFromSolver(LinearSystem linearSystem, boolean z9) {
        VerticalWidgetRun verticalWidgetRun;
        HorizontalWidgetRun horizontalWidgetRun;
        int objectVariableValue = linearSystem.getObjectVariableValue(this.mLeft);
        int objectVariableValue2 = linearSystem.getObjectVariableValue(this.mTop);
        int objectVariableValue3 = linearSystem.getObjectVariableValue(this.mRight);
        int objectVariableValue4 = linearSystem.getObjectVariableValue(this.mBottom);
        if (z9 && (horizontalWidgetRun = this.horizontalRun) != null) {
            DependencyNode dependencyNode = horizontalWidgetRun.start;
            if (dependencyNode.resolved) {
                DependencyNode dependencyNode2 = horizontalWidgetRun.end;
                if (dependencyNode2.resolved) {
                    objectVariableValue = dependencyNode.value;
                    objectVariableValue3 = dependencyNode2.value;
                }
            }
        }
        if (z9 && (verticalWidgetRun = this.verticalRun) != null) {
            DependencyNode dependencyNode3 = verticalWidgetRun.start;
            if (dependencyNode3.resolved) {
                DependencyNode dependencyNode4 = verticalWidgetRun.end;
                if (dependencyNode4.resolved) {
                    objectVariableValue2 = dependencyNode3.value;
                    objectVariableValue4 = dependencyNode4.value;
                }
            }
        }
        int i9 = objectVariableValue4 - objectVariableValue2;
        if (objectVariableValue3 - objectVariableValue < 0 || i9 < 0 || objectVariableValue == Integer.MIN_VALUE || objectVariableValue == Integer.MAX_VALUE || objectVariableValue2 == Integer.MIN_VALUE || objectVariableValue2 == Integer.MAX_VALUE || objectVariableValue3 == Integer.MIN_VALUE || objectVariableValue3 == Integer.MAX_VALUE || objectVariableValue4 == Integer.MIN_VALUE || objectVariableValue4 == Integer.MAX_VALUE) {
            objectVariableValue = 0;
            objectVariableValue4 = 0;
            objectVariableValue2 = 0;
            objectVariableValue3 = 0;
        }
        setFrame(objectVariableValue, objectVariableValue2, objectVariableValue3, objectVariableValue4);
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2) {
        connect(type, constraintWidget, type2, 0);
    }

    public void connect(ConstraintAnchor.Type type, ConstraintWidget constraintWidget, ConstraintAnchor.Type type2, int i9) {
        ConstraintAnchor.Type type3;
        ConstraintAnchor.Type type4;
        boolean z9;
        ConstraintAnchor.Type type5 = ConstraintAnchor.Type.CENTER;
        if (type == type5) {
            if (type2 == type5) {
                ConstraintAnchor.Type type6 = ConstraintAnchor.Type.LEFT;
                ConstraintAnchor anchor = getAnchor(type6);
                ConstraintAnchor.Type type7 = ConstraintAnchor.Type.RIGHT;
                ConstraintAnchor anchor2 = getAnchor(type7);
                ConstraintAnchor.Type type8 = ConstraintAnchor.Type.TOP;
                ConstraintAnchor anchor3 = getAnchor(type8);
                ConstraintAnchor.Type type9 = ConstraintAnchor.Type.BOTTOM;
                ConstraintAnchor anchor4 = getAnchor(type9);
                boolean z10 = true;
                if ((anchor == null || !anchor.isConnected()) && (anchor2 == null || !anchor2.isConnected())) {
                    connect(type6, constraintWidget, type6, 0);
                    connect(type7, constraintWidget, type7, 0);
                    z9 = true;
                } else {
                    z9 = false;
                }
                if ((anchor3 == null || !anchor3.isConnected()) && (anchor4 == null || !anchor4.isConnected())) {
                    connect(type8, constraintWidget, type8, 0);
                    connect(type9, constraintWidget, type9, 0);
                } else {
                    z10 = false;
                }
                if (z9 && z10) {
                    getAnchor(type5).connect(constraintWidget.getAnchor(type5), 0);
                    return;
                }
                if (z9) {
                    ConstraintAnchor.Type type10 = ConstraintAnchor.Type.CENTER_X;
                    getAnchor(type10).connect(constraintWidget.getAnchor(type10), 0);
                    return;
                } else {
                    if (z10) {
                        ConstraintAnchor.Type type11 = ConstraintAnchor.Type.CENTER_Y;
                        getAnchor(type11).connect(constraintWidget.getAnchor(type11), 0);
                        return;
                    }
                    return;
                }
            }
            ConstraintAnchor.Type type12 = ConstraintAnchor.Type.LEFT;
            if (type2 != type12 && type2 != ConstraintAnchor.Type.RIGHT) {
                ConstraintAnchor.Type type13 = ConstraintAnchor.Type.TOP;
                if (type2 == type13 || type2 == ConstraintAnchor.Type.BOTTOM) {
                    connect(type13, constraintWidget, type2, 0);
                    connect(ConstraintAnchor.Type.BOTTOM, constraintWidget, type2, 0);
                    getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
                    return;
                }
                return;
            }
            connect(type12, constraintWidget, type2, 0);
            connect(ConstraintAnchor.Type.RIGHT, constraintWidget, type2, 0);
            getAnchor(type5).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor.Type type14 = ConstraintAnchor.Type.CENTER_X;
        if (type == type14 && (type2 == (type4 = ConstraintAnchor.Type.LEFT) || type2 == ConstraintAnchor.Type.RIGHT)) {
            ConstraintAnchor anchor5 = getAnchor(type4);
            ConstraintAnchor anchor6 = constraintWidget.getAnchor(type2);
            ConstraintAnchor anchor7 = getAnchor(ConstraintAnchor.Type.RIGHT);
            anchor5.connect(anchor6, 0);
            anchor7.connect(anchor6, 0);
            getAnchor(type14).connect(anchor6, 0);
            return;
        }
        ConstraintAnchor.Type type15 = ConstraintAnchor.Type.CENTER_Y;
        if (type == type15 && (type2 == (type3 = ConstraintAnchor.Type.TOP) || type2 == ConstraintAnchor.Type.BOTTOM)) {
            ConstraintAnchor anchor8 = constraintWidget.getAnchor(type2);
            getAnchor(type3).connect(anchor8, 0);
            getAnchor(ConstraintAnchor.Type.BOTTOM).connect(anchor8, 0);
            getAnchor(type15).connect(anchor8, 0);
            return;
        }
        if (type == type14 && type2 == type14) {
            ConstraintAnchor.Type type16 = ConstraintAnchor.Type.LEFT;
            getAnchor(type16).connect(constraintWidget.getAnchor(type16), 0);
            ConstraintAnchor.Type type17 = ConstraintAnchor.Type.RIGHT;
            getAnchor(type17).connect(constraintWidget.getAnchor(type17), 0);
            getAnchor(type14).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        if (type == type15 && type2 == type15) {
            ConstraintAnchor.Type type18 = ConstraintAnchor.Type.TOP;
            getAnchor(type18).connect(constraintWidget.getAnchor(type18), 0);
            ConstraintAnchor.Type type19 = ConstraintAnchor.Type.BOTTOM;
            getAnchor(type19).connect(constraintWidget.getAnchor(type19), 0);
            getAnchor(type15).connect(constraintWidget.getAnchor(type2), 0);
            return;
        }
        ConstraintAnchor anchor9 = getAnchor(type);
        ConstraintAnchor anchor10 = constraintWidget.getAnchor(type2);
        if (anchor9.isValidConnection(anchor10)) {
            ConstraintAnchor.Type type20 = ConstraintAnchor.Type.BASELINE;
            if (type == type20) {
                ConstraintAnchor anchor11 = getAnchor(ConstraintAnchor.Type.TOP);
                ConstraintAnchor anchor12 = getAnchor(ConstraintAnchor.Type.BOTTOM);
                if (anchor11 != null) {
                    anchor11.reset();
                }
                if (anchor12 != null) {
                    anchor12.reset();
                }
            } else if (type != ConstraintAnchor.Type.TOP && type != ConstraintAnchor.Type.BOTTOM) {
                if (type == ConstraintAnchor.Type.LEFT || type == ConstraintAnchor.Type.RIGHT) {
                    ConstraintAnchor anchor13 = getAnchor(type5);
                    if (anchor13.getTarget() != anchor10) {
                        anchor13.reset();
                    }
                    ConstraintAnchor opposite = getAnchor(type).getOpposite();
                    ConstraintAnchor anchor14 = getAnchor(type14);
                    if (anchor14.isConnected()) {
                        opposite.reset();
                        anchor14.reset();
                    }
                }
            } else {
                ConstraintAnchor anchor15 = getAnchor(type20);
                if (anchor15 != null) {
                    anchor15.reset();
                }
                ConstraintAnchor anchor16 = getAnchor(type5);
                if (anchor16.getTarget() != anchor10) {
                    anchor16.reset();
                }
                ConstraintAnchor opposite2 = getAnchor(type).getOpposite();
                ConstraintAnchor anchor17 = getAnchor(type15);
                if (anchor17.isConnected()) {
                    opposite2.reset();
                    anchor17.reset();
                }
            }
            anchor9.connect(anchor10, i9);
        }
    }

    public void setDimensionRatio(float f9, int i9) {
        this.mDimensionRatio = f9;
        this.mDimensionRatioSide = i9;
    }

    public void setFrame(int i9, int i10, int i11) {
        if (i11 == 0) {
            setHorizontalDimension(i9, i10);
        } else if (i11 == 1) {
            setVerticalDimension(i9, i10);
        }
    }

    public ConstraintWidget(String str) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mWidth = 0;
        this.mHeight = 0;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.f7395mX = 0;
        this.f7396mY = 0;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f9 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f9;
        this.mVerticalBiasPercent = f9;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        addAnchors();
        setDebugName(str);
    }

    public ConstraintWidget(int i9, int i10, int i11, int i12) {
        this.measured = false;
        this.run = new WidgetRun[2];
        this.horizontalRun = null;
        this.verticalRun = null;
        this.isTerminalWidget = new boolean[]{true, true};
        this.mResolvedHasRatio = false;
        this.mMeasureRequested = true;
        this.OPTIMIZE_WRAP = false;
        this.OPTIMIZE_WRAP_ON_RESOLVED = true;
        this.mWidthOverride = -1;
        this.mHeightOverride = -1;
        this.frame = new WidgetFrame(this);
        this.resolvedHorizontal = false;
        this.resolvedVertical = false;
        this.horizontalSolvingPass = false;
        this.verticalSolvingPass = false;
        this.mHorizontalResolution = -1;
        this.mVerticalResolution = -1;
        this.mWrapBehaviorInParent = 0;
        this.mMatchConstraintDefaultWidth = 0;
        this.mMatchConstraintDefaultHeight = 0;
        this.mResolvedMatchConstraintDefault = new int[2];
        this.mMatchConstraintMinWidth = 0;
        this.mMatchConstraintMaxWidth = 0;
        this.mMatchConstraintPercentWidth = 1.0f;
        this.mMatchConstraintMinHeight = 0;
        this.mMatchConstraintMaxHeight = 0;
        this.mMatchConstraintPercentHeight = 1.0f;
        this.mResolvedDimensionRatioSide = -1;
        this.mResolvedDimensionRatio = 1.0f;
        this.mMaxDimension = new int[]{Integer.MAX_VALUE, Integer.MAX_VALUE};
        this.mCircleConstraintAngle = 0.0f;
        this.hasBaseline = false;
        this.mInVirtualLayout = false;
        this.mLastHorizontalMeasureSpec = 0;
        this.mLastVerticalMeasureSpec = 0;
        this.mLeft = new ConstraintAnchor(this, ConstraintAnchor.Type.LEFT);
        this.mTop = new ConstraintAnchor(this, ConstraintAnchor.Type.TOP);
        this.mRight = new ConstraintAnchor(this, ConstraintAnchor.Type.RIGHT);
        this.mBottom = new ConstraintAnchor(this, ConstraintAnchor.Type.BOTTOM);
        this.mBaseline = new ConstraintAnchor(this, ConstraintAnchor.Type.BASELINE);
        this.mCenterX = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_X);
        this.mCenterY = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER_Y);
        ConstraintAnchor constraintAnchor = new ConstraintAnchor(this, ConstraintAnchor.Type.CENTER);
        this.mCenter = constraintAnchor;
        this.mListAnchors = new ConstraintAnchor[]{this.mLeft, this.mRight, this.mTop, this.mBottom, this.mBaseline, constraintAnchor};
        this.mAnchors = new ArrayList<>();
        this.mIsInBarrier = new boolean[2];
        DimensionBehaviour dimensionBehaviour = DimensionBehaviour.FIXED;
        this.mListDimensionBehaviors = new DimensionBehaviour[]{dimensionBehaviour, dimensionBehaviour};
        this.mParent = null;
        this.mDimensionRatio = 0.0f;
        this.mDimensionRatioSide = -1;
        this.mRelX = 0;
        this.mRelY = 0;
        this.mOffsetX = 0;
        this.mOffsetY = 0;
        this.mBaselineDistance = 0;
        float f9 = DEFAULT_BIAS;
        this.mHorizontalBiasPercent = f9;
        this.mVerticalBiasPercent = f9;
        this.mContainerItemSkip = 0;
        this.mVisibility = 0;
        this.mDebugName = null;
        this.mType = null;
        this.mGroupsToSolver = false;
        this.mHorizontalChainStyle = 0;
        this.mVerticalChainStyle = 0;
        this.mWeight = new float[]{-1.0f, -1.0f};
        this.mListNextMatchConstraintsWidget = new ConstraintWidget[]{null, null};
        this.mNextChainWidget = new ConstraintWidget[]{null, null};
        this.mHorizontalNextWidget = null;
        this.mVerticalNextWidget = null;
        this.horizontalGroup = -1;
        this.verticalGroup = -1;
        this.f7395mX = i9;
        this.f7396mY = i10;
        this.mWidth = i11;
        this.mHeight = i12;
        addAnchors();
    }

    public ConstraintWidget(String str, int i9, int i10, int i11, int i12) {
        this(i9, i10, i11, i12);
        setDebugName(str);
    }

    public ConstraintWidget(int i9, int i10) {
        this(0, 0, i9, i10);
    }

    public ConstraintWidget(String str, int i9, int i10) {
        this(i9, i10);
        setDebugName(str);
    }
}
