package androidx.constraintlayout.core.motion;

import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.constraintlayout.core.state.WidgetFrame;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import java.util.Set;

/* JADX INFO: loaded from: classes.dex */
public class MotionWidget implements TypedValues {
    public static final int FILL_PARENT = -1;
    public static final int GONE_UNSET = Integer.MIN_VALUE;
    private static final int INTERNAL_MATCH_CONSTRAINT = -3;
    private static final int INTERNAL_MATCH_PARENT = -1;
    private static final int INTERNAL_WRAP_CONTENT = -2;
    private static final int INTERNAL_WRAP_CONTENT_CONSTRAINED = -4;
    public static final int INVISIBLE = 0;
    public static final int MATCH_CONSTRAINT = 0;
    public static final int MATCH_CONSTRAINT_WRAP = 1;
    public static final int MATCH_PARENT = -1;
    public static final int PARENT_ID = 0;
    public static final int ROTATE_LEFT_OF_PORTRATE = 4;
    public static final int ROTATE_NONE = 0;
    public static final int ROTATE_PORTRATE_OF_LEFT = 2;
    public static final int ROTATE_PORTRATE_OF_RIGHT = 1;
    public static final int ROTATE_RIGHT_OF_PORTRATE = 3;
    public static final int UNSET = -1;
    public static final int VISIBILITY_MODE_IGNORE = 1;
    public static final int VISIBILITY_MODE_NORMAL = 0;
    public static final int VISIBLE = 4;
    public static final int WRAP_CONTENT = -2;
    private float mProgress;
    float mTransitionPathRotate;
    Motion motion;
    PropertySet propertySet;
    WidgetFrame widgetFrame;

    public static class Motion {
        private static final int INTERPOLATOR_REFERENCE_ID = -2;
        private static final int INTERPOLATOR_UNDEFINED = -3;
        private static final int SPLINE_STRING = -1;
        public int mAnimateRelativeTo = -1;
        public int mAnimateCircleAngleTo = 0;
        public String mTransitionEasing = null;
        public int mPathMotionArc = -1;
        public int mDrawPath = 0;
        public float mMotionStagger = Float.NaN;
        public int mPolarRelativeTo = -1;
        public float mPathRotate = Float.NaN;
        public float mQuantizeMotionPhase = Float.NaN;
        public int mQuantizeMotionSteps = -1;
        public String mQuantizeInterpolatorString = null;
        public int mQuantizeInterpolatorType = -3;
        public int mQuantizeInterpolatorID = -1;
    }

    public static class PropertySet {
        public int visibility = 4;
        public int mVisibilityMode = 0;
        public float alpha = 1.0f;
        public float mProgress = Float.NaN;
    }

    public MotionWidget() {
        this.widgetFrame = new WidgetFrame();
        this.motion = new Motion();
        this.propertySet = new PropertySet();
    }

    public MotionWidget findViewById(int i9) {
        return null;
    }

    public float getAlpha() {
        return this.propertySet.alpha;
    }

    public int getBottom() {
        return this.widgetFrame.bottom;
    }

    public CustomVariable getCustomAttribute(String str) {
        return this.widgetFrame.getCustomAttribute(str);
    }

    public Set<String> getCustomAttributeNames() {
        return this.widgetFrame.getCustomAttributeNames();
    }

    public int getHeight() {
        WidgetFrame widgetFrame = this.widgetFrame;
        return widgetFrame.bottom - widgetFrame.top;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public int getId(String str) {
        int id = TypedValues.Attributes.getId(str);
        return id != -1 ? id : TypedValues.Motion.getId(str);
    }

    public int getLeft() {
        return this.widgetFrame.left;
    }

    public String getName() {
        return getClass().getSimpleName();
    }

    public MotionWidget getParent() {
        return null;
    }

    public float getPivotX() {
        return this.widgetFrame.pivotX;
    }

    public float getPivotY() {
        return this.widgetFrame.pivotY;
    }

    public int getRight() {
        return this.widgetFrame.right;
    }

    public float getRotationX() {
        return this.widgetFrame.rotationX;
    }

    public float getRotationY() {
        return this.widgetFrame.rotationY;
    }

    public float getRotationZ() {
        return this.widgetFrame.rotationZ;
    }

    public float getScaleX() {
        return this.widgetFrame.scaleX;
    }

    public float getScaleY() {
        return this.widgetFrame.scaleY;
    }

    public int getTop() {
        return this.widgetFrame.top;
    }

    public float getTranslationX() {
        return this.widgetFrame.translationX;
    }

    public float getTranslationY() {
        return this.widgetFrame.translationY;
    }

    public float getTranslationZ() {
        return this.widgetFrame.translationZ;
    }

    public float getValueAttributes(int i9) {
        switch (i9) {
            case 303:
                return this.widgetFrame.alpha;
            case 304:
                return this.widgetFrame.translationX;
            case 305:
                return this.widgetFrame.translationY;
            case 306:
                return this.widgetFrame.translationZ;
            case 307:
            default:
                return Float.NaN;
            case 308:
                return this.widgetFrame.rotationX;
            case 309:
                return this.widgetFrame.rotationY;
            case 310:
                return this.widgetFrame.rotationZ;
            case 311:
                return this.widgetFrame.scaleX;
            case 312:
                return this.widgetFrame.scaleY;
            case 313:
                return this.widgetFrame.pivotX;
            case 314:
                return this.widgetFrame.pivotY;
            case 315:
                return this.mProgress;
            case TypedValues.Attributes.TYPE_PATH_ROTATE /* 316 */:
                return this.mTransitionPathRotate;
        }
    }

    public int getVisibility() {
        return this.propertySet.visibility;
    }

    public WidgetFrame getWidgetFrame() {
        return this.widgetFrame;
    }

    public int getWidth() {
        WidgetFrame widgetFrame = this.widgetFrame;
        return widgetFrame.right - widgetFrame.left;
    }

    public int getX() {
        return this.widgetFrame.left;
    }

    public int getY() {
        return this.widgetFrame.top;
    }

    public void layout(int i9, int i10, int i11, int i12) {
        setBounds(i9, i10, i11, i12);
    }

    public void setBounds(int i9, int i10, int i11, int i12) {
        if (this.widgetFrame == null) {
            this.widgetFrame = new WidgetFrame((ConstraintWidget) null);
        }
        WidgetFrame widgetFrame = this.widgetFrame;
        widgetFrame.top = i10;
        widgetFrame.left = i9;
        widgetFrame.right = i11;
        widgetFrame.bottom = i12;
    }

    public void setCustomAttribute(String str, int i9, float f9) {
        this.widgetFrame.setCustomAttribute(str, i9, f9);
    }

    public void setPivotX(float f9) {
        this.widgetFrame.pivotX = f9;
    }

    public void setPivotY(float f9) {
        this.widgetFrame.pivotY = f9;
    }

    public void setRotationX(float f9) {
        this.widgetFrame.rotationX = f9;
    }

    public void setRotationY(float f9) {
        this.widgetFrame.rotationY = f9;
    }

    public void setRotationZ(float f9) {
        this.widgetFrame.rotationZ = f9;
    }

    public void setScaleX(float f9) {
        this.widgetFrame.scaleX = f9;
    }

    public void setScaleY(float f9) {
        this.widgetFrame.scaleY = f9;
    }

    public void setTranslationX(float f9) {
        this.widgetFrame.translationX = f9;
    }

    public void setTranslationY(float f9) {
        this.widgetFrame.translationY = f9;
    }

    public void setTranslationZ(float f9) {
        this.widgetFrame.translationZ = f9;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i9, boolean z9) {
        return false;
    }

    public boolean setValueAttributes(int i9, float f9) {
        switch (i9) {
            case 303:
                this.widgetFrame.alpha = f9;
                return true;
            case 304:
                this.widgetFrame.translationX = f9;
                return true;
            case 305:
                this.widgetFrame.translationY = f9;
                return true;
            case 306:
                this.widgetFrame.translationZ = f9;
                return true;
            case 307:
            default:
                return false;
            case 308:
                this.widgetFrame.rotationX = f9;
                return true;
            case 309:
                this.widgetFrame.rotationY = f9;
                return true;
            case 310:
                this.widgetFrame.rotationZ = f9;
                return true;
            case 311:
                this.widgetFrame.scaleX = f9;
                return true;
            case 312:
                this.widgetFrame.scaleY = f9;
                return true;
            case 313:
                this.widgetFrame.pivotX = f9;
                return true;
            case 314:
                this.widgetFrame.pivotY = f9;
                return true;
            case 315:
                this.mProgress = f9;
                return true;
            case TypedValues.Attributes.TYPE_PATH_ROTATE /* 316 */:
                this.mTransitionPathRotate = f9;
                return true;
        }
    }

    public boolean setValueMotion(int i9, int i10) {
        switch (i9) {
            case TypedValues.Motion.TYPE_ANIMATE_RELATIVE_TO /* 605 */:
                this.motion.mAnimateRelativeTo = i10;
                return true;
            case TypedValues.Motion.TYPE_ANIMATE_CIRCLEANGLE_TO /* 606 */:
                this.motion.mAnimateCircleAngleTo = i10;
                return true;
            case TypedValues.Motion.TYPE_PATHMOTION_ARC /* 607 */:
                this.motion.mPathMotionArc = i10;
                return true;
            case TypedValues.Motion.TYPE_DRAW_PATH /* 608 */:
                this.motion.mDrawPath = i10;
                return true;
            case TypedValues.Motion.TYPE_POLAR_RELATIVETO /* 609 */:
                this.motion.mPolarRelativeTo = i10;
                return true;
            case TypedValues.Motion.TYPE_QUANTIZE_MOTIONSTEPS /* 610 */:
                this.motion.mQuantizeMotionSteps = i10;
                return true;
            case TypedValues.Motion.TYPE_QUANTIZE_INTERPOLATOR_TYPE /* 611 */:
                this.motion.mQuantizeInterpolatorType = i10;
                return true;
            case TypedValues.Motion.TYPE_QUANTIZE_INTERPOLATOR_ID /* 612 */:
                this.motion.mQuantizeInterpolatorID = i10;
                return true;
            default:
                return false;
        }
    }

    public void setVisibility(int i9) {
        this.propertySet.visibility = i9;
    }

    public String toString() {
        return this.widgetFrame.left + ", " + this.widgetFrame.top + ", " + this.widgetFrame.right + ", " + this.widgetFrame.bottom;
    }

    public void setCustomAttribute(String str, int i9, int i10) {
        this.widgetFrame.setCustomAttribute(str, i9, i10);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i9, int i10) {
        return setValueAttributes(i9, i10);
    }

    public void setCustomAttribute(String str, int i9, boolean z9) {
        this.widgetFrame.setCustomAttribute(str, i9, z9);
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i9, float f9) {
        if (setValueAttributes(i9, f9)) {
            return true;
        }
        return setValueMotion(i9, f9);
    }

    public void setCustomAttribute(String str, int i9, String str2) {
        this.widgetFrame.setCustomAttribute(str, i9, str2);
    }

    public MotionWidget(WidgetFrame widgetFrame) {
        this.widgetFrame = new WidgetFrame();
        this.motion = new Motion();
        this.propertySet = new PropertySet();
        this.widgetFrame = widgetFrame;
    }

    @Override // androidx.constraintlayout.core.motion.utils.TypedValues
    public boolean setValue(int i9, String str) {
        return setValueMotion(i9, str);
    }

    public boolean setValueMotion(int i9, String str) {
        if (i9 == 603) {
            this.motion.mTransitionEasing = str;
            return true;
        }
        if (i9 != 604) {
            return false;
        }
        this.motion.mQuantizeInterpolatorString = str;
        return true;
    }

    public boolean setValueMotion(int i9, float f9) {
        switch (i9) {
            case TypedValues.Motion.TYPE_STAGGER /* 600 */:
                this.motion.mMotionStagger = f9;
                return true;
            case TypedValues.Motion.TYPE_PATH_ROTATE /* 601 */:
                this.motion.mPathRotate = f9;
                return true;
            case TypedValues.Motion.TYPE_QUANTIZE_MOTION_PHASE /* 602 */:
                this.motion.mQuantizeMotionPhase = f9;
                return true;
            default:
                return false;
        }
    }
}
