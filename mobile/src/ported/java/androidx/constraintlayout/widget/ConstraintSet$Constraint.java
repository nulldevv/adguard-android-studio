package androidx.constraintlayout.widget;

/** ConstraintSet.java */
public class ConstraintSet$Constraint {
    public final androidx.constraintlayout.widget.ConstraintSet$Layout layout;
    public java.util.HashMap mCustomConstraints;
    androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta mDelta;
    String mTargetString;
    int mViewId;
    public final androidx.constraintlayout.widget.ConstraintSet$Motion motion;
    public final androidx.constraintlayout.widget.ConstraintSet$PropertySet propertySet;
    public final androidx.constraintlayout.widget.ConstraintSet$Transform transform;

    public ConstraintSet$Constraint() {
        androidx.constraintlayout.widget.ConstraintSet$PropertySet propertySet = new androidx.constraintlayout.widget.ConstraintSet$PropertySet();
        this.propertySet = propertySet;
        androidx.constraintlayout.widget.ConstraintSet$Motion motion = new androidx.constraintlayout.widget.ConstraintSet$Motion();
        this.motion = motion;
        androidx.constraintlayout.widget.ConstraintSet$Layout layout = new androidx.constraintlayout.widget.ConstraintSet$Layout();
        this.layout = layout;
        androidx.constraintlayout.widget.ConstraintSet$Transform transform = new androidx.constraintlayout.widget.ConstraintSet$Transform();
        this.transform = transform;
        java.util.HashMap hashMap = new java.util.HashMap();
        this.mCustomConstraints = hashMap;
    }

    public static void access$000(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint, int value, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams) {
        constraint.fillFrom(value, layoutParams);
    }

    public static void access$1000(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint, String text, int value) {
        constraint.setColorValue(text, value);
    }

    public static void access$1100(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint, String text, float value) {
        constraint.setFloatValue(text, value);
    }

    public static void access$1200(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint, String text, String text2) {
        constraint.setStringValue(text, text2);
    }

    public static void access$700(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint, androidx.constraintlayout.widget.ConstraintHelper constraintHelper, int value, androidx.constraintlayout.widget.Constraints$LayoutParams layoutParams) {
        constraint.fillFromConstraints(constraintHelper, value, layoutParams);
    }

    public static void access$800(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint, int value, androidx.constraintlayout.widget.Constraints$LayoutParams layoutParams) {
        constraint.fillFromConstraints(value, layoutParams);
    }

    public static void access$900(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint, String text, int value) {
        constraint.setIntValue(text, value);
    }

    private void fillFrom(int value, androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams) {
        this.mViewId = value;
        androidx.constraintlayout.widget.ConstraintSet$Layout layout2 = this.layout;
        int value2 = layoutParams.leftToLeft;
        layout2.leftToLeft = value2;
        int value3 = layoutParams.leftToRight;
        layout2.leftToRight = value3;
        int value4 = layoutParams.rightToLeft;
        layout2.rightToLeft = value4;
        int value5 = layoutParams.rightToRight;
        layout2.rightToRight = value5;
        int value6 = layoutParams.topToTop;
        layout2.topToTop = value6;
        int value7 = layoutParams.topToBottom;
        layout2.topToBottom = value7;
        int value8 = layoutParams.bottomToTop;
        layout2.bottomToTop = value8;
        int value9 = layoutParams.bottomToBottom;
        layout2.bottomToBottom = value9;
        int value10 = layoutParams.baselineToBaseline;
        layout2.baselineToBaseline = value10;
        int value11 = layoutParams.baselineToTop;
        layout2.baselineToTop = value11;
        int value12 = layoutParams.baselineToBottom;
        layout2.baselineToBottom = value12;
        int value13 = layoutParams.startToEnd;
        layout2.startToEnd = value13;
        int value14 = layoutParams.startToStart;
        layout2.startToStart = value14;
        int value15 = layoutParams.endToStart;
        layout2.endToStart = value15;
        int value16 = layoutParams.endToEnd;
        layout2.endToEnd = value16;
        float value17 = layoutParams.horizontalBias;
        layout2.horizontalBias = value17;
        float value18 = layoutParams.verticalBias;
        layout2.verticalBias = value18;
        String text = layoutParams.dimensionRatio;
        layout2.dimensionRatio = text;
        int value19 = layoutParams.circleConstraint;
        layout2.circleConstraint = value19;
        int value20 = layoutParams.circleRadius;
        layout2.circleRadius = value20;
        float value21 = layoutParams.circleAngle;
        layout2.circleAngle = value21;
        int value22 = layoutParams.editorAbsoluteX;
        layout2.editorAbsoluteX = value22;
        int value23 = layoutParams.editorAbsoluteY;
        layout2.editorAbsoluteY = value23;
        int value24 = layoutParams.orientation;
        layout2.orientation = value24;
        float value25 = layoutParams.guidePercent;
        layout2.guidePercent = value25;
        int value26 = layoutParams.guideBegin;
        layout2.guideBegin = value26;
        int value27 = layoutParams.guideEnd;
        layout2.guideEnd = value27;
        int value28 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).width;
        layout2.mWidth = value28;
        int value29 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).height;
        layout2.mHeight = value29;
        int value30 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).leftMargin;
        layout2.leftMargin = value30;
        int value31 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).rightMargin;
        layout2.rightMargin = value31;
        int value32 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).topMargin;
        layout2.topMargin = value32;
        int value33 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).bottomMargin;
        layout2.bottomMargin = value33;
        int value34 = layoutParams.baselineMargin;
        layout2.baselineMargin = value34;
        float value35 = layoutParams.verticalWeight;
        layout2.verticalWeight = value35;
        float value36 = layoutParams.horizontalWeight;
        layout2.horizontalWeight = value36;
        int value37 = layoutParams.verticalChainStyle;
        layout2.verticalChainStyle = value37;
        int value38 = layoutParams.horizontalChainStyle;
        layout2.horizontalChainStyle = value38;
        boolean flag = layoutParams.constrainedWidth;
        layout2.constrainedWidth = flag;
        boolean flag2 = layoutParams.constrainedHeight;
        layout2.constrainedHeight = flag2;
        int value39 = layoutParams.matchConstraintDefaultWidth;
        layout2.widthDefault = value39;
        int value40 = layoutParams.matchConstraintDefaultHeight;
        layout2.heightDefault = value40;
        int value41 = layoutParams.matchConstraintMaxWidth;
        layout2.widthMax = value41;
        int value42 = layoutParams.matchConstraintMaxHeight;
        layout2.heightMax = value42;
        int value43 = layoutParams.matchConstraintMinWidth;
        layout2.widthMin = value43;
        int value44 = layoutParams.matchConstraintMinHeight;
        layout2.heightMin = value44;
        float value45 = layoutParams.matchConstraintPercentWidth;
        layout2.widthPercent = value45;
        float value46 = layoutParams.matchConstraintPercentHeight;
        layout2.heightPercent = value46;
        String text2 = layoutParams.constraintTag;
        layout2.mConstraintTag = text2;
        int value47 = layoutParams.goneTopMargin;
        layout2.goneTopMargin = value47;
        int value48 = layoutParams.goneBottomMargin;
        layout2.goneBottomMargin = value48;
        int value49 = layoutParams.goneLeftMargin;
        layout2.goneLeftMargin = value49;
        int value50 = layoutParams.goneRightMargin;
        layout2.goneRightMargin = value50;
        int value51 = layoutParams.goneStartMargin;
        layout2.goneStartMargin = value51;
        int value52 = layoutParams.goneEndMargin;
        layout2.goneEndMargin = value52;
        int value53 = layoutParams.goneBaselineMargin;
        layout2.goneBaselineMargin = value53;
        int value54 = layoutParams.wrapBehaviorInParent;
        layout2.mWrapBehavior = value54;
        int value55 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).getMarginEnd();
        layout2.endMargin = value55;
        androidx.constraintlayout.widget.ConstraintSet$Layout layout3 = this.layout;
        int value56 = ((android.view.ViewGroup.MarginLayoutParams) layoutParams).getMarginStart();
        layout3.startMargin = value56;
    }

    private void fillFromConstraints(int value, androidx.constraintlayout.widget.Constraints$LayoutParams layoutParams) {
        this.fillFrom(value, (androidx.constraintlayout.widget.ConstraintLayout$LayoutParams) layoutParams);
        androidx.constraintlayout.widget.ConstraintSet$PropertySet propertySet2 = this.propertySet;
        float value2 = layoutParams.alpha;
        propertySet2.alpha = value2;
        androidx.constraintlayout.widget.ConstraintSet$Transform transform2 = this.transform;
        float value3 = layoutParams.rotation;
        transform2.rotation = value3;
        float value4 = layoutParams.rotationX;
        transform2.rotationX = value4;
        float value5 = layoutParams.rotationY;
        transform2.rotationY = value5;
        float value6 = layoutParams.scaleX;
        transform2.scaleX = value6;
        float value7 = layoutParams.scaleY;
        transform2.scaleY = value7;
        float value8 = layoutParams.transformPivotX;
        transform2.transformPivotX = value8;
        float value9 = layoutParams.transformPivotY;
        transform2.transformPivotY = value9;
        float value10 = layoutParams.translationX;
        transform2.translationX = value10;
        float value11 = layoutParams.translationY;
        transform2.translationY = value11;
        float value12 = layoutParams.translationZ;
        transform2.translationZ = value12;
        float value13 = layoutParams.elevation;
        transform2.elevation = value13;
        boolean flag = layoutParams.applyElevation;
        transform2.applyElevation = flag;
    }

    private void fillFromConstraints(androidx.constraintlayout.widget.ConstraintHelper constraintHelper, int value, androidx.constraintlayout.widget.Constraints$LayoutParams layoutParams) {
        this.fillFromConstraints(value, layoutParams);
        boolean flag = constraintHelper instanceof androidx.constraintlayout.widget.Barrier;
        if (!flag) {
            return;
        }
        androidx.constraintlayout.widget.ConstraintSet$Layout layout2 = this.layout;
        layout2.mHelperType = 1;
        androidx.constraintlayout.widget.Barrier barrier = (androidx.constraintlayout.widget.Barrier) constraintHelper;
        int value2 = barrier.getType();
        layout2.mBarrierDirection = value2;
        androidx.constraintlayout.widget.ConstraintSet$Layout layout3 = this.layout;
        int[] array = ((androidx.constraintlayout.widget.ConstraintHelper) barrier).getReferencedIds();
        layout3.mReferenceIds = array;
        androidx.constraintlayout.widget.ConstraintSet$Layout layout4 = this.layout;
        int value3 = barrier.getMargin();
        layout4.mBarrierMargin = value3;
    }

    private androidx.constraintlayout.widget.ConstraintAttribute get(String text, androidx.constraintlayout.widget.ConstraintAttribute$AttributeType attributeType) {
        java.util.HashMap hashMap = this.mCustomConstraints;
        boolean flag = hashMap.containsKey((Object) text);
        if (!flag) {
            androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute = new androidx.constraintlayout.widget.ConstraintAttribute(text, attributeType);
            java.util.HashMap hashMap2 = this.mCustomConstraints;
            hashMap2.put((Object) text, (Object) constraintAttribute);
            return constraintAttribute;
        }
        java.util.HashMap hashMap3 = this.mCustomConstraints;
        Object object = hashMap3.get((Object) text);
        androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute2 = (androidx.constraintlayout.widget.ConstraintAttribute) object;
        androidx.constraintlayout.widget.ConstraintAttribute$AttributeType attributeType2 = constraintAttribute2.getType();
        if (attributeType2 != attributeType) {
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("ConstraintAttribute is already a ");
            androidx.constraintlayout.widget.ConstraintAttribute$AttributeType attributeType3 = constraintAttribute2.getType();
            String text2 = ((Enum) attributeType3).name();
            stringBuilder.append(text2);
            String text3 = stringBuilder.toString();
            IllegalArgumentException illegalArgumentException = new IllegalArgumentException(text3);
            throw illegalArgumentException;
        }
        return constraintAttribute2;
    }

    private void setColorValue(String text, int value) {
        androidx.constraintlayout.widget.ConstraintAttribute$AttributeType attributeType = androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.COLOR_TYPE;
        androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute = this.get(text, attributeType);
        constraintAttribute.setColorValue(value);
    }

    private void setFloatValue(String text, float value) {
        androidx.constraintlayout.widget.ConstraintAttribute$AttributeType attributeType = androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.FLOAT_TYPE;
        androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute = this.get(text, attributeType);
        constraintAttribute.setFloatValue(value);
    }

    private void setIntValue(String text, int value) {
        androidx.constraintlayout.widget.ConstraintAttribute$AttributeType attributeType = androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.INT_TYPE;
        androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute = this.get(text, attributeType);
        constraintAttribute.setIntValue(value);
    }

    private void setStringValue(String text, String text2) {
        androidx.constraintlayout.widget.ConstraintAttribute$AttributeType attributeType = androidx.constraintlayout.widget.ConstraintAttribute$AttributeType.STRING_TYPE;
        androidx.constraintlayout.widget.ConstraintAttribute constraintAttribute = this.get(text, attributeType);
        constraintAttribute.setStringValue(text2);
    }

    public void applyDelta(androidx.constraintlayout.widget.ConstraintSet$Constraint constraint) {
        androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta delta = this.mDelta;
        if (delta == null) {
            return;
        }
        delta.applyDelta(constraint);
    }

    public void applyTo(androidx.constraintlayout.widget.ConstraintLayout$LayoutParams layoutParams) {
        androidx.constraintlayout.widget.ConstraintSet$Layout layout2 = this.layout;
        int value = layout2.leftToLeft;
        layoutParams.leftToLeft = value;
        int value2 = layout2.leftToRight;
        layoutParams.leftToRight = value2;
        int value3 = layout2.rightToLeft;
        layoutParams.rightToLeft = value3;
        int value4 = layout2.rightToRight;
        layoutParams.rightToRight = value4;
        int value5 = layout2.topToTop;
        layoutParams.topToTop = value5;
        int value6 = layout2.topToBottom;
        layoutParams.topToBottom = value6;
        int value7 = layout2.bottomToTop;
        layoutParams.bottomToTop = value7;
        int value8 = layout2.bottomToBottom;
        layoutParams.bottomToBottom = value8;
        int value9 = layout2.baselineToBaseline;
        layoutParams.baselineToBaseline = value9;
        int value10 = layout2.baselineToTop;
        layoutParams.baselineToTop = value10;
        int value11 = layout2.baselineToBottom;
        layoutParams.baselineToBottom = value11;
        int value12 = layout2.startToEnd;
        layoutParams.startToEnd = value12;
        int value13 = layout2.startToStart;
        layoutParams.startToStart = value13;
        int value14 = layout2.endToStart;
        layoutParams.endToStart = value14;
        int value15 = layout2.endToEnd;
        layoutParams.endToEnd = value15;
        int value16 = layout2.leftMargin;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).leftMargin = value16;
        int value17 = layout2.rightMargin;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).rightMargin = value17;
        int value18 = layout2.topMargin;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).topMargin = value18;
        int value19 = layout2.bottomMargin;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).bottomMargin = value19;
        int value20 = layout2.goneStartMargin;
        layoutParams.goneStartMargin = value20;
        int value21 = layout2.goneEndMargin;
        layoutParams.goneEndMargin = value21;
        int value22 = layout2.goneTopMargin;
        layoutParams.goneTopMargin = value22;
        int value23 = layout2.goneBottomMargin;
        layoutParams.goneBottomMargin = value23;
        float value24 = layout2.horizontalBias;
        layoutParams.horizontalBias = value24;
        float value25 = layout2.verticalBias;
        layoutParams.verticalBias = value25;
        int value26 = layout2.circleConstraint;
        layoutParams.circleConstraint = value26;
        int value27 = layout2.circleRadius;
        layoutParams.circleRadius = value27;
        float value28 = layout2.circleAngle;
        layoutParams.circleAngle = value28;
        String text = layout2.dimensionRatio;
        layoutParams.dimensionRatio = text;
        int value29 = layout2.editorAbsoluteX;
        layoutParams.editorAbsoluteX = value29;
        int value30 = layout2.editorAbsoluteY;
        layoutParams.editorAbsoluteY = value30;
        float value31 = layout2.verticalWeight;
        layoutParams.verticalWeight = value31;
        float value32 = layout2.horizontalWeight;
        layoutParams.horizontalWeight = value32;
        int value33 = layout2.verticalChainStyle;
        layoutParams.verticalChainStyle = value33;
        int value34 = layout2.horizontalChainStyle;
        layoutParams.horizontalChainStyle = value34;
        boolean flag = layout2.constrainedWidth;
        layoutParams.constrainedWidth = flag;
        boolean flag2 = layout2.constrainedHeight;
        layoutParams.constrainedHeight = flag2;
        int value35 = layout2.widthDefault;
        layoutParams.matchConstraintDefaultWidth = value35;
        int value36 = layout2.heightDefault;
        layoutParams.matchConstraintDefaultHeight = value36;
        int value37 = layout2.widthMax;
        layoutParams.matchConstraintMaxWidth = value37;
        int value38 = layout2.heightMax;
        layoutParams.matchConstraintMaxHeight = value38;
        int value39 = layout2.widthMin;
        layoutParams.matchConstraintMinWidth = value39;
        int value40 = layout2.heightMin;
        layoutParams.matchConstraintMinHeight = value40;
        float value41 = layout2.widthPercent;
        layoutParams.matchConstraintPercentWidth = value41;
        float value42 = layout2.heightPercent;
        layoutParams.matchConstraintPercentHeight = value42;
        int value43 = layout2.orientation;
        layoutParams.orientation = value43;
        float value44 = layout2.guidePercent;
        layoutParams.guidePercent = value44;
        int value45 = layout2.guideBegin;
        layoutParams.guideBegin = value45;
        int value46 = layout2.guideEnd;
        layoutParams.guideEnd = value46;
        int value47 = layout2.mWidth;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).width = value47;
        int value48 = layout2.mHeight;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).height = value48;
        String text2 = layout2.mConstraintTag;
        if (text2 == null) {
            int value49 = layout2.mWrapBehavior;
            layoutParams.wrapBehaviorInParent = value49;
            int value50 = layout2.startMargin;
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(value50);
            androidx.constraintlayout.widget.ConstraintSet$Layout layout3 = this.layout;
            int value51 = layout3.endMargin;
            ((android.view.ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(value51);
            layoutParams.validate();
            return;
        }
        layoutParams.constraintTag = text2;
        int value52 = layout2.mWrapBehavior;
        layoutParams.wrapBehaviorInParent = value52;
        int value53 = layout2.startMargin;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).setMarginStart(value53);
        androidx.constraintlayout.widget.ConstraintSet$Layout layout4 = this.layout;
        int value54 = layout4.endMargin;
        ((android.view.ViewGroup.MarginLayoutParams) layoutParams).setMarginEnd(value54);
        layoutParams.validate();
    }

    public androidx.constraintlayout.widget.ConstraintSet$Constraint cloneTyped() {
        androidx.constraintlayout.widget.ConstraintSet$Constraint constraint = new androidx.constraintlayout.widget.ConstraintSet$Constraint();
        androidx.constraintlayout.widget.ConstraintSet$Layout layout = constraint.layout;
        androidx.constraintlayout.widget.ConstraintSet$Layout layout2 = this.layout;
        layout.copyFrom(layout2);
        androidx.constraintlayout.widget.ConstraintSet$Motion motion = constraint.motion;
        androidx.constraintlayout.widget.ConstraintSet$Motion motion2 = this.motion;
        motion.copyFrom(motion2);
        androidx.constraintlayout.widget.ConstraintSet$PropertySet propertySet = constraint.propertySet;
        androidx.constraintlayout.widget.ConstraintSet$PropertySet propertySet2 = this.propertySet;
        propertySet.copyFrom(propertySet2);
        androidx.constraintlayout.widget.ConstraintSet$Transform transform = constraint.transform;
        androidx.constraintlayout.widget.ConstraintSet$Transform transform2 = this.transform;
        transform.copyFrom(transform2);
        int value = this.mViewId;
        constraint.mViewId = value;
        androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta delta = this.mDelta;
        constraint.mDelta = delta;
        return constraint;
    }

    public Object clone() {
        androidx.constraintlayout.widget.ConstraintSet$Constraint constraint = this.cloneTyped();
        return constraint;
    }

    public void printDelta(String text) {
        androidx.constraintlayout.widget.ConstraintSet$Constraint$Delta delta = this.mDelta;
        if (delta == null) {
            android.util.Log.v(text, "DELTA IS NULL");
            return;
        }
        delta.printDelta(text);
    }
}
