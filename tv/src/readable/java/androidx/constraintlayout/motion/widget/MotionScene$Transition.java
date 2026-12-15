package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.constraintlayout.motion.widget.MotionScene$Transition$TransitionOnClick;
import androidx.constraintlayout.widget.ConstraintSet;
import androidx.constraintlayout.widget.R.styleable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.xmlpull.v1.XmlPullParser;

/** MotionScene.java */
public class MotionScene$Transition {
    public static final int AUTO_ANIMATE_TO_END = 4;
    public static final int AUTO_ANIMATE_TO_START = 3;
    public static final int AUTO_JUMP_TO_END = 2;
    public static final int AUTO_JUMP_TO_START = 1;
    public static final int AUTO_NONE = 0;
    static final int TRANSITION_FLAG_FIRST_DRAW = 1;
    static final int TRANSITION_FLAG_INTRA_AUTO = 2;
    private int mAutoTransition;
    private int mConstraintSetEnd;
    private int mConstraintSetStart;
    private int mDefaultInterpolator;
    private int mDefaultInterpolatorID;
    private String mDefaultInterpolatorString;
    private boolean mDisable;
    private int mDuration;
    private int mId = -1;
    private boolean mIsAbstract = false;
    private ArrayList mKeyFramesList;
    private int mLayoutDuringTransition;
    private final MotionScene mMotionScene;
    private ArrayList mOnClicks;
    private int mPathMotionArc;
    private float mStagger;
    private TouchResponse mTouchResponse;
    private int mTransitionFlags;

    public MotionScene$Transition(int mId, MotionScene mMotionScene, int mConstraintSetStart, int mConstraintSetEnd) {
        this.mConstraintSetEnd = -1;
        this.mConstraintSetStart = -1;
        this.mDefaultInterpolator = 0;
        this.mDefaultInterpolatorString = null;
        this.mDefaultInterpolatorID = -1;
        this.mDuration = 400;
        this.mStagger = 0.0F;
        this.mKeyFramesList = new ArrayList();
        this.mTouchResponse = null;
        this.mOnClicks = new ArrayList();
        this.mAutoTransition = 0;
        this.mDisable = false;
        this.mPathMotionArc = -1;
        this.mLayoutDuringTransition = 0;
        this.mTransitionFlags = 0;
        this.mId = mId;
        this.mMotionScene = mMotionScene;
        this.mConstraintSetStart = mConstraintSetStart;
        this.mConstraintSetEnd = mConstraintSetEnd;
        this.mDuration = MotionScene.access$900(mMotionScene);
        this.mLayoutDuringTransition = MotionScene.access$1000(mMotionScene);
    }

    public MotionScene$Transition(MotionScene mMotionScene, Context context, XmlPullParser xmlPullParser) {
        this.mConstraintSetEnd = -1;
        this.mConstraintSetStart = -1;
        this.mDefaultInterpolator = 0;
        this.mDefaultInterpolatorString = null;
        this.mDefaultInterpolatorID = -1;
        this.mDuration = 400;
        this.mStagger = 0.0F;
        this.mKeyFramesList = new ArrayList();
        this.mTouchResponse = null;
        this.mOnClicks = new ArrayList();
        this.mAutoTransition = 0;
        this.mDisable = false;
        this.mPathMotionArc = -1;
        this.mLayoutDuringTransition = 0;
        this.mTransitionFlags = 0;
        this.mDuration = MotionScene.access$900(mMotionScene);
        this.mLayoutDuringTransition = MotionScene.access$1000(mMotionScene);
        this.mMotionScene = mMotionScene;
        this.fillFromAttributeList(mMotionScene, context, Xml.asAttributeSet(xmlPullParser));
    }

    public MotionScene$Transition(MotionScene mMotionScene, MotionScene$Transition transition) {
        this.mConstraintSetEnd = -1;
        this.mConstraintSetStart = -1;
        this.mDefaultInterpolator = 0;
        this.mDefaultInterpolatorString = null;
        this.mDefaultInterpolatorID = -1;
        this.mDuration = 400;
        this.mStagger = 0.0F;
        this.mKeyFramesList = new ArrayList();
        this.mTouchResponse = null;
        this.mOnClicks = new ArrayList();
        this.mAutoTransition = 0;
        this.mDisable = false;
        this.mPathMotionArc = -1;
        this.mLayoutDuringTransition = 0;
        this.mTransitionFlags = 0;
        this.mMotionScene = mMotionScene;
        this.mDuration = MotionScene.access$900(mMotionScene);
        if (transition != null) {
            this.mPathMotionArc = transition.mPathMotionArc;
            this.mDefaultInterpolator = transition.mDefaultInterpolator;
            this.mDefaultInterpolatorString = transition.mDefaultInterpolatorString;
            this.mDefaultInterpolatorID = transition.mDefaultInterpolatorID;
            this.mDuration = transition.mDuration;
            this.mKeyFramesList = transition.mKeyFramesList;
            this.mStagger = transition.mStagger;
            this.mLayoutDuringTransition = transition.mLayoutDuringTransition;
        }
    }

    public static int access$000(MotionScene$Transition transition) {
        return transition.mConstraintSetEnd;
    }

    public static int access$002(MotionScene$Transition transition, int number) {
        transition.mConstraintSetEnd = number;
        return number;
    }

    public static int access$100(MotionScene$Transition transition) {
        return transition.mConstraintSetStart;
    }

    public static int access$102(MotionScene$Transition transition, int number) {
        transition.mConstraintSetStart = number;
        return number;
    }

    public static boolean access$1300(MotionScene$Transition transition) {
        return transition.mIsAbstract;
    }

    public static ArrayList access$1400(MotionScene$Transition transition) {
        return transition.mKeyFramesList;
    }

    public static int access$1500(MotionScene$Transition transition) {
        return transition.mDefaultInterpolator;
    }

    public static String access$1600(MotionScene$Transition transition) {
        return transition.mDefaultInterpolatorString;
    }

    public static int access$1700(MotionScene$Transition transition) {
        return transition.mDefaultInterpolatorID;
    }

    public static int access$1800(MotionScene$Transition transition) {
        return transition.mDuration;
    }

    public static int access$1900(MotionScene$Transition transition) {
        return transition.mPathMotionArc;
    }

    public static TouchResponse access$200(MotionScene$Transition transition) {
        return transition.mTouchResponse;
    }

    public static float access$2000(MotionScene$Transition transition) {
        return transition.mStagger;
    }

    public static TouchResponse access$202(MotionScene$Transition transition, TouchResponse touchResponse) {
        transition.mTouchResponse = touchResponse;
        return touchResponse;
    }

    public static int access$300(MotionScene$Transition transition) {
        return transition.mId;
    }

    public static ArrayList access$400(MotionScene$Transition transition) {
        return transition.mOnClicks;
    }

    public static boolean access$500(MotionScene$Transition transition) {
        return transition.mDisable;
    }

    public static int access$600(MotionScene$Transition transition) {
        return transition.mAutoTransition;
    }

    public static MotionScene access$800(MotionScene$Transition transition) {
        return transition.mMotionScene;
    }

    private void fill(MotionScene motionScene, Context context, TypedArray typedArray) {
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            if (index2 == styleable.Transition_constraintSetEnd) {
                this.mConstraintSetEnd = typedArray.getResourceId(index2, -1);
                String resources = context.getResources().getResourceTypeName(this.mConstraintSetEnd);
                if ("layout".equals(resources)) {
                    ConstraintSet constraintSet = new ConstraintSet();
                    constraintSet.load(context, this.mConstraintSetEnd);
                    MotionScene.access$1100(motionScene).append(this.mConstraintSetEnd, constraintSet);
                } else if ("xml".equals(resources)) {
                    this.mConstraintSetEnd = MotionScene.access$1200(motionScene, context, this.mConstraintSetEnd);
                }
            } else if (index2 == styleable.Transition_constraintSetStart) {
                this.mConstraintSetStart = typedArray.getResourceId(index2, this.mConstraintSetStart);
                String resources2 = context.getResources().getResourceTypeName(this.mConstraintSetStart);
                if ("layout".equals(resources2)) {
                    ConstraintSet constraintSet2 = new ConstraintSet();
                    constraintSet2.load(context, this.mConstraintSetStart);
                    MotionScene.access$1100(motionScene).append(this.mConstraintSetStart, constraintSet2);
                } else if ("xml".equals(resources2)) {
                    this.mConstraintSetStart = MotionScene.access$1200(motionScene, context, this.mConstraintSetStart);
                }
            } else if (index2 == styleable.Transition_motionInterpolator) {
                int resourceId = typedArray.peekValue(index2).type;
                if (resourceId == 1) {
                    resourceId = typedArray.getResourceId(index2, -1);
                    this.mDefaultInterpolatorID = resourceId;
                    if (resourceId != -1) {
                        this.mDefaultInterpolator = -2;
                    }
                } else if (resourceId == 3) {
                    String string = typedArray.getString(index2);
                    this.mDefaultInterpolatorString = string;
                    if (string != null) {
                        if (string.indexOf("/") > 0) {
                            this.mDefaultInterpolatorID = typedArray.getResourceId(index2, -1);
                            this.mDefaultInterpolator = -2;
                        } else {
                            this.mDefaultInterpolator = -1;
                        }
                    }
                } else {
                    this.mDefaultInterpolator = typedArray.getInteger(index2, this.mDefaultInterpolator);
                }
            } else if (index2 == styleable.Transition_duration) {
                int number = typedArray.getInt(index2, this.mDuration);
                this.mDuration = number;
                if (number < 8) {
                    this.mDuration = 8;
                }
            } else if (index2 == styleable.Transition_staggered) {
                this.mStagger = typedArray.getFloat(index2, this.mStagger);
            } else if (index2 == styleable.Transition_autoTransition) {
                this.mAutoTransition = typedArray.getInteger(index2, this.mAutoTransition);
            } else if (index2 == styleable.Transition_android_id) {
                this.mId = typedArray.getResourceId(index2, this.mId);
            } else if (index2 == styleable.Transition_transitionDisable) {
                this.mDisable = typedArray.getBoolean(index2, this.mDisable);
            } else if (index2 == styleable.Transition_pathMotionArc) {
                this.mPathMotionArc = typedArray.getInteger(index2, -1);
            } else if (index2 == styleable.Transition_layoutDuringTransition) {
                this.mLayoutDuringTransition = typedArray.getInteger(index2, 0);
            } else if (index2 == styleable.Transition_transitionFlags) {
                this.mTransitionFlags = typedArray.getInteger(index2, 0);
            }
        }

        if (this.mConstraintSetStart == -1) {
            this.mIsAbstract = true;
        }
    }

    private void fillFromAttributeList(MotionScene motionScene, Context context, AttributeSet attributeSet) {
        TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.Transition);
        this.fill(motionScene, context, typedArray);
        typedArray.recycle();
    }

    public void addKeyFrame(KeyFrames keyFrames) {
        this.mKeyFramesList.add(keyFrames);
    }

    public void addOnClick(int number, int number2) {
        for (Object elementOfvar4 : this.mOnClicks) {
            MotionScene$Transition$TransitionOnClick transitionOnClick = (MotionScene$Transition$TransitionOnClick) elementOfvar4;
            if (transitionOnClick.mTargetId == number) {
                transitionOnClick.mMode = number2;
                return;
            }
        }

        MotionScene$Transition$TransitionOnClick transitionOnClick2 = new MotionScene$Transition$TransitionOnClick(this, number, number2);
        this.mOnClicks.add(transitionOnClick2);
    }

    public void addOnClick(Context context, XmlPullParser xmlPullParser) {
        this.mOnClicks.add(new MotionScene$Transition$TransitionOnClick(context, this, xmlPullParser));
    }

    public String debugString(Context context) {
        String resources;
        if (this.mConstraintSetStart == -1) {
            resources = "null";
        } else {
            resources = context.getResources().getResourceEntryName(this.mConstraintSetStart);
        }

        String text;
        if (this.mConstraintSetEnd == -1) {
            StringBuilder builder = new StringBuilder();
            builder.append(resources);
            builder.append(" -> null");
            text = builder.toString();
        } else {
            StringBuilder builder2 = new StringBuilder();
            builder2.append(resources);
            builder2.append(" -> ");
            builder2.append(context.getResources().getResourceEntryName(this.mConstraintSetEnd));
            text = builder2.toString();
        }

        return text;
    }

    public int getAutoTransition() {
        return this.mAutoTransition;
    }

    public int getDuration() {
        return this.mDuration;
    }

    public int getEndConstraintSetId() {
        return this.mConstraintSetEnd;
    }

    public int getId() {
        return this.mId;
    }

    public List getKeyFrameList() {
        return this.mKeyFramesList;
    }

    public int getLayoutDuringTransition() {
        return this.mLayoutDuringTransition;
    }

    public List getOnClickList() {
        return this.mOnClicks;
    }

    public int getPathMotionArc() {
        return this.mPathMotionArc;
    }

    public float getStagger() {
        return this.mStagger;
    }

    public int getStartConstraintSetId() {
        return this.mConstraintSetStart;
    }

    public TouchResponse getTouchResponse() {
        return this.mTouchResponse;
    }

    public boolean isEnabled() {
        return this.mDisable ^ true;
    }

    public boolean isTransitionFlag(int number) {
        boolean flag = (number & this.mTransitionFlags) != 0;

        return flag;
    }

    public void removeOnClick(int number) {
        Iterator iterator = this.mOnClicks.iterator();

        MotionScene$Transition$TransitionOnClick transitionOnClick;
        do {
            if (!iterator.hasNext()) {
                transitionOnClick = null;
                break;
            }

            transitionOnClick = (MotionScene$Transition$TransitionOnClick)iterator.next();
        } while (transitionOnClick.mTargetId != number);

        if (transitionOnClick != null) {
            this.mOnClicks.remove(transitionOnClick);
        }
    }

    public void setAutoTransition(int mAutoTransition) {
        this.mAutoTransition = mAutoTransition;
    }

    public void setDuration(int number) {
        this.mDuration = Math.max(number, 8);
    }

    public void setEnable(boolean flag) {
        this.setEnabled(flag);
    }

    public void setEnabled(boolean flag) {
        this.mDisable = flag ^ true;
    }

    public void setInterpolatorInfo(int mDefaultInterpolator, String mDefaultInterpolatorString, int mDefaultInterpolatorID) {
        this.mDefaultInterpolator = mDefaultInterpolator;
        this.mDefaultInterpolatorString = mDefaultInterpolatorString;
        this.mDefaultInterpolatorID = mDefaultInterpolatorID;
    }

    public void setLayoutDuringTransition(int mLayoutDuringTransition) {
        this.mLayoutDuringTransition = mLayoutDuringTransition;
    }

    public void setOnSwipe(OnSwipe onSwipe) {
        TouchResponse touchResponse;
        if (onSwipe == null) {
            touchResponse = null;
        } else {
            touchResponse = new TouchResponse(MotionScene.access$700(this.mMotionScene), onSwipe);
        }

        this.mTouchResponse = touchResponse;
    }

    public void setOnTouchUp(int number) {
        TouchResponse touchResponse = this.getTouchResponse();
        if (touchResponse != null) {
            touchResponse.setTouchUpMode(number);
        }
    }

    public void setPathMotionArc(int mPathMotionArc) {
        this.mPathMotionArc = mPathMotionArc;
    }

    public void setStagger(float mStagger) {
        this.mStagger = mStagger;
    }

    public void setTransitionFlag(int mTransitionFlags) {
        this.mTransitionFlags = mTransitionFlags;
    }
}
