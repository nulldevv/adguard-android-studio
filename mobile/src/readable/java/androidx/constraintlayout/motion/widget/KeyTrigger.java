package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.motion.widget.KeyTrigger$Loader;
import androidx.constraintlayout.widget.ConstraintAttribute;
import androidx.constraintlayout.widget.R.styleable;
import io.sentry.android.core.w0;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class KeyTrigger extends Key {
    public static final String CROSS = "CROSS";
    public static final int KEY_TYPE = 5;
    static final String NAME = "KeyTrigger";
    public static final String NEGATIVE_CROSS = "negativeCross";
    public static final String POSITIVE_CROSS = "positiveCross";
    public static final String POST_LAYOUT = "postLayout";
    private static final String TAG = "KeyTrigger";
    public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
    public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    public static final String TRIGGER_ID = "triggerID";
    public static final String TRIGGER_RECEIVER = "triggerReceiver";
    public static final String TRIGGER_SLACK = "triggerSlack";
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
    RectF mCollisionRect;
    private String mCross;
    private int mCurveFit = -1;
    private boolean mFireCrossReset;
    private float mFireLastPos;
    private boolean mFireNegativeReset;
    private boolean mFirePositiveReset;
    private float mFireThreshold;
    HashMap mMethodHashMap;
    private String mNegativeCross;
    private String mPositiveCross;
    private boolean mPostLayout;
    RectF mTargetRect;
    private int mTriggerCollisionId;
    private View mTriggerCollisionView;
    private int mTriggerID;
    private int mTriggerReceiver;
    float mTriggerSlack;
    int mViewTransitionOnCross;
    int mViewTransitionOnNegativeCross;
    int mViewTransitionOnPositiveCross;

    public KeyTrigger() {
        this.mCross = null;
        int number = Key.UNSET;
        this.mTriggerReceiver = number;
        this.mNegativeCross = null;
        this.mPositiveCross = null;
        this.mTriggerID = number;
        this.mTriggerCollisionId = number;
        this.mTriggerCollisionView = null;
        this.mTriggerSlack = 0.1F;
        this.mFireCrossReset = true;
        this.mFireNegativeReset = true;
        this.mFirePositiveReset = true;
        this.mFireThreshold = Float.NaN;
        this.mPostLayout = false;
        this.mViewTransitionOnNegativeCross = number;
        this.mViewTransitionOnPositiveCross = number;
        this.mViewTransitionOnCross = number;
        this.mCollisionRect = new RectF();
        this.mTargetRect = new RectF();
        this.mMethodHashMap = new HashMap();
        super.mType = 5;
        super.mCustomConstraints = new HashMap();
    }

    public static float access$002(KeyTrigger keyTrigger, float amount) {
        keyTrigger.mFireThreshold = amount;
        return amount;
    }

    public static String access$102(KeyTrigger keyTrigger, String text) {
        keyTrigger.mNegativeCross = text;
        return text;
    }

    public static String access$202(KeyTrigger keyTrigger, String text) {
        keyTrigger.mPositiveCross = text;
        return text;
    }

    public static String access$302(KeyTrigger keyTrigger, String text) {
        keyTrigger.mCross = text;
        return text;
    }

    public static int access$400(KeyTrigger keyTrigger) {
        return keyTrigger.mTriggerID;
    }

    public static int access$402(KeyTrigger keyTrigger, int number) {
        keyTrigger.mTriggerID = number;
        return number;
    }

    public static int access$500(KeyTrigger keyTrigger) {
        return keyTrigger.mTriggerCollisionId;
    }

    public static int access$502(KeyTrigger keyTrigger, int number) {
        keyTrigger.mTriggerCollisionId = number;
        return number;
    }

    public static boolean access$600(KeyTrigger keyTrigger) {
        return keyTrigger.mPostLayout;
    }

    public static boolean access$602(KeyTrigger keyTrigger, boolean flag) {
        keyTrigger.mPostLayout = flag;
        return flag;
    }

    public static int access$700(KeyTrigger keyTrigger) {
        return keyTrigger.mTriggerReceiver;
    }

    public static int access$702(KeyTrigger keyTrigger, int number) {
        keyTrigger.mTriggerReceiver = number;
        return number;
    }

    private void fire(String text, View view) {
        if (text != null) {
            if (text.startsWith(".")) {
                this.fireCustom(text, view);
            } else {
                Method method;
                if (this.mMethodHashMap.containsKey(text)) {
                    Method method2 = (Method)this.mMethodHashMap.get(text);
                    method = method2;
                    if (method2 == null) {
                        return;
                    }
                } else {
                    method = null;
                }

                Method method3 = method;
                if (method == null) {
                    try {
                        method3 = view.getClass().getMethod(text, null);
                        this.mMethodHashMap.put(text, method3);
                    } catch (NoSuchMethodException noSuchMethodException) {
                        this.mMethodHashMap.put(text, null);
                        StringBuilder builder = new StringBuilder();
                        builder.append("Could not find method \"");
                        builder.append(text);
                        builder.append("\"on class ");
                        builder.append(view.getClass().getSimpleName());
                        builder.append(" ");
                        builder.append(Debug.getName(view));
                        w0.d("KeyTrigger", builder.toString());
                        return;
                    }
                }

                try {
                    method3.invoke(view, null);
                } catch (Exception error) {
                    StringBuilder builder2 = new StringBuilder();
                    builder2.append("Exception in call \"");
                    builder2.append(this.mCross);
                    builder2.append("\"on class ");
                    builder2.append(view.getClass().getSimpleName());
                    builder2.append(" ");
                    builder2.append(Debug.getName(view));
                    w0.d("KeyTrigger", builder2.toString());
                }
            }
        }
    }

    private void fireCustom(String text, View view) {
        boolean flag = text.length() == 1;

        String text2 = text;
        if (!flag) {
            text2 = text.substring(1).toLowerCase(Locale.ROOT);
        }

        for (Object elementOfvar6 : super.mCustomConstraints.keySet()) {
            String text3 = (String) elementOfvar6;
            String text4 = text3.toLowerCase(Locale.ROOT);
            if (flag || text4.matches(text2)) {
                ConstraintAttribute constraintAttribute = (ConstraintAttribute)super.mCustomConstraints.get(text3);
                if (constraintAttribute != null) {
                    constraintAttribute.applyCustom(view);
                }
            }
        }
    }

    private void setUpRect(RectF rectF, View view, boolean flag) {
        rectF.top = view.getTop();
        rectF.bottom = view.getBottom();
        rectF.left = view.getLeft();
        rectF.right = view.getRight();
        if (flag) {
            view.getMatrix().mapRect(rectF);
        }
    }

    public void addValues(HashMap hashMap) {
    }

    public Key clone() {
        return new KeyTrigger().copy(this);
    }

    public void conditionallyFire(float mFireLastPos, View view) {
        int mTriggerCollisionId = this.mTriggerCollisionId;
        int number = Key.UNSET;
        boolean flag = true;
        boolean flag2 = false;
        boolean flag3;
        if (mTriggerCollisionId != number) {
            if (this.mTriggerCollisionView == null) {
                this.mTriggerCollisionView = ((ViewGroup)view.getParent()).findViewById(this.mTriggerCollisionId);
            }

            this.setUpRect(this.mCollisionRect, this.mTriggerCollisionView, this.mPostLayout);
            this.setUpRect(this.mTargetRect, view, this.mPostLayout);
            if (this.mCollisionRect.intersect(this.mTargetRect)) {
                if (this.mFireCrossReset) {
                    this.mFireCrossReset = false;
                    flag3 = true;
                } else {
                    flag3 = false;
                }

                if (this.mFirePositiveReset) {
                    this.mFirePositiveReset = false;
                    flag = true;
                } else {
                    flag = false;
                }

                this.mFireNegativeReset = true;
            } else {
                if (!this.mFireCrossReset) {
                    this.mFireCrossReset = true;
                    flag3 = true;
                } else {
                    flag3 = false;
                }

                if (this.mFireNegativeReset) {
                    this.mFireNegativeReset = false;
                    flag2 = true;
                } else {
                    flag2 = false;
                }

                this.mFirePositiveReset = true;
                flag = false;
            }
        } else {
            label119: {
                if (this.mFireCrossReset) {
                    float mFireThreshold = this.mFireThreshold;
                    if ((mFireLastPos - mFireThreshold) * (this.mFireLastPos - mFireThreshold) < 0.0F) {
                        this.mFireCrossReset = false;
                        flag3 = true;
                        break label119;
                    }
                } else if (Math.abs(mFireLastPos - this.mFireThreshold) > this.mTriggerSlack) {
                    this.mFireCrossReset = true;
                }

                flag3 = false;
            }

            label114: {
                if (this.mFireNegativeReset) {
                    float mFireThreshold2 = this.mFireThreshold;
                    float amount = mFireLastPos - mFireThreshold2;
                    if ((this.mFireLastPos - mFireThreshold2) * amount < 0.0F && amount < 0.0F) {
                        this.mFireNegativeReset = false;
                        flag2 = true;
                        break label114;
                    }
                } else if (Math.abs(mFireLastPos - this.mFireThreshold) > this.mTriggerSlack) {
                    this.mFireNegativeReset = true;
                }

                flag2 = false;
            }

            if (this.mFirePositiveReset) {
                float mFireThreshold3 = this.mFireThreshold;
                float amount2 = mFireLastPos - mFireThreshold3;
                if ((this.mFireLastPos - mFireThreshold3) * amount2 < 0.0F && amount2 > 0.0F) {
                    this.mFirePositiveReset = false;
                } else {
                    flag = false;
                }
            } else {
                if (Math.abs(mFireLastPos - this.mFireThreshold) > this.mTriggerSlack) {
                    this.mFirePositiveReset = true;
                }

                flag = false;
            }
        }

        this.mFireLastPos = mFireLastPos;
        if (flag2 || flag3 || flag) {
            ((MotionLayout)view.getParent()).fireTrigger(this.mTriggerID, flag, mFireLastPos);
        }

        View view2;
        if (this.mTriggerReceiver == Key.UNSET) {
            view2 = view;
        } else {
            view2 = ((MotionLayout)view.getParent()).findViewById(this.mTriggerReceiver);
        }

        if (flag2) {
            String mNegativeCross = this.mNegativeCross;
            if (mNegativeCross != null) {
                this.fire(mNegativeCross, view2);
            }

            if (this.mViewTransitionOnNegativeCross != Key.UNSET) {
                ((MotionLayout)view.getParent()).viewTransition(this.mViewTransitionOnNegativeCross, new View[]{view2});
            }
        }

        if (flag) {
            String mPositiveCross = this.mPositiveCross;
            if (mPositiveCross != null) {
                this.fire(mPositiveCross, view2);
            }

            if (this.mViewTransitionOnPositiveCross != Key.UNSET) {
                ((MotionLayout)view.getParent()).viewTransition(this.mViewTransitionOnPositiveCross, new View[]{view2});
            }
        }

        if (flag3) {
            String mCross = this.mCross;
            if (mCross != null) {
                this.fire(mCross, view2);
            }

            if (this.mViewTransitionOnCross != Key.UNSET) {
                ((MotionLayout)view.getParent()).viewTransition(this.mViewTransitionOnCross, new View[]{view2});
            }
        }
    }

    public Key copy(Key key) {
        super.copy(key);
        KeyTrigger keyTrigger = (KeyTrigger)key;
        this.mCurveFit = keyTrigger.mCurveFit;
        this.mCross = keyTrigger.mCross;
        this.mTriggerReceiver = keyTrigger.mTriggerReceiver;
        this.mNegativeCross = keyTrigger.mNegativeCross;
        this.mPositiveCross = keyTrigger.mPositiveCross;
        this.mTriggerID = keyTrigger.mTriggerID;
        this.mTriggerCollisionId = keyTrigger.mTriggerCollisionId;
        this.mTriggerCollisionView = keyTrigger.mTriggerCollisionView;
        this.mTriggerSlack = keyTrigger.mTriggerSlack;
        this.mFireCrossReset = keyTrigger.mFireCrossReset;
        this.mFireNegativeReset = keyTrigger.mFireNegativeReset;
        this.mFirePositiveReset = keyTrigger.mFirePositiveReset;
        this.mFireThreshold = keyTrigger.mFireThreshold;
        this.mFireLastPos = keyTrigger.mFireLastPos;
        this.mPostLayout = keyTrigger.mPostLayout;
        this.mCollisionRect = keyTrigger.mCollisionRect;
        this.mTargetRect = keyTrigger.mTargetRect;
        this.mMethodHashMap = keyTrigger.mMethodHashMap;
        return this;
    }

    public void getAttributeNames(HashSet hashSet) {
    }

    public int getCurveFit() {
        return this.mCurveFit;
    }

    public void load(Context context, AttributeSet attributeSet) {
        KeyTrigger$Loader.read(this, context.obtainStyledAttributes(attributeSet, styleable.KeyTrigger), context);
    }

    public void setValue(String text, Object value) {
        text.hashCode();
        int number = text.hashCode();
        byte octet = -1;
        switch (number) {
            case -1594793529:
                if (text.equals("positiveCross")) {
                    octet = 0;
                }
                break;
            case -966421266:
                if (text.equals("viewTransitionOnPositiveCross")) {
                    octet = 1;
                }
                break;
            case -786670827:
                if (text.equals("triggerCollisionId")) {
                    octet = 2;
                }
                break;
            case -648752941:
                if (text.equals("triggerID")) {
                    octet = 3;
                }
                break;
            case -638126837:
                if (text.equals("negativeCross")) {
                    octet = 4;
                }
                break;
            case -76025313:
                if (text.equals("triggerCollisionView")) {
                    octet = 5;
                }
                break;
            case -9754574:
                if (text.equals("viewTransitionOnNegativeCross")) {
                    octet = 6;
                }
                break;
            case 64397344:
                if (text.equals("CROSS")) {
                    octet = 7;
                }
                break;
            case 364489912:
                if (text.equals("triggerSlack")) {
                    octet = 8;
                }
                break;
            case 1301930599:
                if (text.equals("viewTransitionOnCross")) {
                    octet = 9;
                }
                break;
            case 1401391082:
                if (text.equals("postLayout")) {
                    octet = 10;
                }
                break;
            case 1535404999:
                if (text.equals("triggerReceiver")) {
                    octet = 11;
                }
        }

        switch (octet) {
            case 0:
                this.mPositiveCross = value.toString();
                break;
            case 1:
                this.mViewTransitionOnPositiveCross = this.toInt(value);
                break;
            case 2:
                this.mTriggerCollisionId = this.toInt(value);
                break;
            case 3:
                this.mTriggerID = this.toInt(value);
                break;
            case 4:
                this.mNegativeCross = value.toString();
                break;
            case 5:
                this.mTriggerCollisionView = (View)value;
                break;
            case 6:
                this.mViewTransitionOnNegativeCross = this.toInt(value);
                break;
            case 7:
                this.mCross = value.toString();
                break;
            case 8:
                this.mTriggerSlack = this.toFloat(value);
                break;
            case 9:
                this.mViewTransitionOnCross = this.toInt(value);
                break;
            case 10:
                this.mPostLayout = this.toBoolean(value);
                break;
            case 11:
                this.mTriggerReceiver = this.toInt(value);
        }
    }
}
