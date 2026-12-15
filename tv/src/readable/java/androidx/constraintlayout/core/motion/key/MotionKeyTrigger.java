package androidx.constraintlayout.core.motion.key;

import androidx.constraintlayout.core.motion.CustomVariable;
import androidx.constraintlayout.core.motion.MotionWidget;
import androidx.constraintlayout.core.motion.utils.FloatRect;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Locale;

public class MotionKeyTrigger extends MotionKey {
    public static final String CROSS = "CROSS";
    public static final int KEY_TYPE = 5;
    public static final String NEGATIVE_CROSS = "negativeCross";
    public static final String POSITIVE_CROSS = "positiveCross";
    public static final String POST_LAYOUT = "postLayout";
    private static final String TAG = "KeyTrigger";
    public static final String TRIGGER_COLLISION_ID = "triggerCollisionId";
    public static final String TRIGGER_COLLISION_VIEW = "triggerCollisionView";
    public static final String TRIGGER_ID = "triggerID";
    public static final String TRIGGER_RECEIVER = "triggerReceiver";
    public static final String TRIGGER_SLACK = "triggerSlack";
    public static final int TYPE_CROSS = 312;
    public static final int TYPE_NEGATIVE_CROSS = 310;
    public static final int TYPE_POSITIVE_CROSS = 309;
    public static final int TYPE_POST_LAYOUT = 304;
    public static final int TYPE_TRIGGER_COLLISION_ID = 307;
    public static final int TYPE_TRIGGER_COLLISION_VIEW = 306;
    public static final int TYPE_TRIGGER_ID = 308;
    public static final int TYPE_TRIGGER_RECEIVER = 311;
    public static final int TYPE_TRIGGER_SLACK = 305;
    public static final int TYPE_VIEW_TRANSITION_ON_CROSS = 301;
    public static final int TYPE_VIEW_TRANSITION_ON_NEGATIVE_CROSS = 303;
    public static final int TYPE_VIEW_TRANSITION_ON_POSITIVE_CROSS = 302;
    public static final String VIEW_TRANSITION_ON_CROSS = "viewTransitionOnCross";
    public static final String VIEW_TRANSITION_ON_NEGATIVE_CROSS = "viewTransitionOnNegativeCross";
    public static final String VIEW_TRANSITION_ON_POSITIVE_CROSS = "viewTransitionOnPositiveCross";
    FloatRect mCollisionRect;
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
    FloatRect mTargetRect;
    private int mTriggerCollisionId;
    private int mTriggerID;
    private int mTriggerReceiver;
    float mTriggerSlack;
    int mViewTransitionOnCross;
    int mViewTransitionOnNegativeCross;
    int mViewTransitionOnPositiveCross;

    public MotionKeyTrigger() {
        this.mCross = null;
        int number = MotionKey.UNSET;
        this.mTriggerReceiver = number;
        this.mNegativeCross = null;
        this.mPositiveCross = null;
        this.mTriggerID = number;
        this.mTriggerCollisionId = number;
        this.mTriggerSlack = 0.1F;
        this.mFireCrossReset = true;
        this.mFireNegativeReset = true;
        this.mFirePositiveReset = true;
        this.mFireThreshold = Float.NaN;
        this.mPostLayout = false;
        this.mViewTransitionOnNegativeCross = number;
        this.mViewTransitionOnPositiveCross = number;
        this.mViewTransitionOnCross = number;
        this.mCollisionRect = new FloatRect();
        this.mTargetRect = new FloatRect();
        this.mMethodHashMap = new HashMap();
        super.mType = 5;
        super.mCustom = new HashMap();
    }

    private void fireCustom(String text, MotionWidget motionWidget) {
        boolean flag = text.length() == 1;

        String text2 = text;
        if (!flag) {
            text2 = text.substring(1).toLowerCase(Locale.ROOT);
        }

        for (Object elementOfvar6 : super.mCustom.keySet()) {
            String text3 = (String) elementOfvar6;
            String text4 = text3.toLowerCase(Locale.ROOT);
            if (flag || text4.matches(text2)) {
                CustomVariable customVariable = (CustomVariable)super.mCustom.get(text3);
                if (customVariable != null) {
                    customVariable.applyToWidget(motionWidget);
                }
            }
        }
    }

    public void addValues(HashMap hashMap) {
    }

    public MotionKey clone() {
        return new MotionKeyTrigger().copy(this);
    }

    public void conditionallyFire(float amount, MotionWidget motionWidget) {
    }

    public MotionKeyTrigger copy(MotionKey motionKey) {
        super.copy(motionKey);
        MotionKeyTrigger motionKeyTrigger = (MotionKeyTrigger)motionKey;
        this.mCurveFit = motionKeyTrigger.mCurveFit;
        this.mCross = motionKeyTrigger.mCross;
        this.mTriggerReceiver = motionKeyTrigger.mTriggerReceiver;
        this.mNegativeCross = motionKeyTrigger.mNegativeCross;
        this.mPositiveCross = motionKeyTrigger.mPositiveCross;
        this.mTriggerID = motionKeyTrigger.mTriggerID;
        this.mTriggerCollisionId = motionKeyTrigger.mTriggerCollisionId;
        this.mTriggerSlack = motionKeyTrigger.mTriggerSlack;
        this.mFireCrossReset = motionKeyTrigger.mFireCrossReset;
        this.mFireNegativeReset = motionKeyTrigger.mFireNegativeReset;
        this.mFirePositiveReset = motionKeyTrigger.mFirePositiveReset;
        this.mFireThreshold = motionKeyTrigger.mFireThreshold;
        this.mFireLastPos = motionKeyTrigger.mFireLastPos;
        this.mPostLayout = motionKeyTrigger.mPostLayout;
        this.mCollisionRect = motionKeyTrigger.mCollisionRect;
        this.mTargetRect = motionKeyTrigger.mTargetRect;
        this.mMethodHashMap = motionKeyTrigger.mMethodHashMap;
        return this;
    }

    public void getAttributeNames(HashSet hashSet) {
    }

    public int getId(String text) {
        byte octet;
        label67: {
            text.hashCode();
            switch (text.hashCode()) {
                case -1594793529:
                    if (text.equals("positiveCross")) {
                        octet = 0;
                        break label67;
                    }
                    break;
                case -966421266:
                    if (text.equals("viewTransitionOnPositiveCross")) {
                        octet = 1;
                        break label67;
                    }
                    break;
                case -786670827:
                    if (text.equals("triggerCollisionId")) {
                        octet = 2;
                        break label67;
                    }
                    break;
                case -648752941:
                    if (text.equals("triggerID")) {
                        octet = 3;
                        break label67;
                    }
                    break;
                case -638126837:
                    if (text.equals("negativeCross")) {
                        octet = 4;
                        break label67;
                    }
                    break;
                case -76025313:
                    if (text.equals("triggerCollisionView")) {
                        octet = 5;
                        break label67;
                    }
                    break;
                case -9754574:
                    if (text.equals("viewTransitionOnNegativeCross")) {
                        octet = 6;
                        break label67;
                    }
                    break;
                case 364489912:
                    if (text.equals("triggerSlack")) {
                        octet = 7;
                        break label67;
                    }
                    break;
                case 1301930599:
                    if (text.equals("viewTransitionOnCross")) {
                        octet = 8;
                        break label67;
                    }
                    break;
                case 1401391082:
                    if (text.equals("postLayout")) {
                        octet = 9;
                        break label67;
                    }
                    break;
                case 1535404999:
                    if (text.equals("triggerReceiver")) {
                        octet = 10;
                        break label67;
                    }
            }

            octet = -1;
        }

        switch (octet) {
            case 0:
                return 309;
            case 1:
                return 302;
            case 2:
                return 307;
            case 3:
                return 308;
            case 4:
                return 310;
            case 5:
                return 306;
            case 6:
                return 303;
            case 7:
                return 305;
            case 8:
                return 301;
            case 9:
                return 304;
            case 10:
                return 311;
            default:
                return -1;
        }
    }

    public boolean setValue(int number, float mTriggerSlack) {
        if (number != 305) {
            return super.setValue(number, mTriggerSlack);
        } else {
            this.mTriggerSlack = mTriggerSlack;
            return true;
        }
    }

    public boolean setValue(int number, int mViewTransitionOnCross) {
        if (number != 307) {
            if (number != 308) {
                if (number != 311) {
                    switch (number) {
                        case 301:
                            this.mViewTransitionOnCross = mViewTransitionOnCross;
                            break;
                        case 302:
                            this.mViewTransitionOnPositiveCross = mViewTransitionOnCross;
                            break;
                        case 303:
                            this.mViewTransitionOnNegativeCross = mViewTransitionOnCross;
                            break;
                        default:
                            return super.setValue(number, mViewTransitionOnCross);
                    }
                } else {
                    this.mTriggerReceiver = mViewTransitionOnCross;
                }
            } else {
                this.mTriggerID = this.toInt(mViewTransitionOnCross);
            }
        } else {
            this.mTriggerCollisionId = mViewTransitionOnCross;
        }

        return true;
    }

    public boolean setValue(int number, String mCross) {
        if (number != 309) {
            if (number != 310) {
                if (number != 312) {
                    return super.setValue(number, mCross);
                }

                this.mCross = mCross;
            } else {
                this.mNegativeCross = mCross;
            }
        } else {
            this.mPositiveCross = mCross;
        }

        return true;
    }

    public boolean setValue(int number, boolean mPostLayout) {
        if (number != 304) {
            return super.setValue(number, mPostLayout);
        } else {
            this.mPostLayout = mPostLayout;
            return true;
        }
    }
}
