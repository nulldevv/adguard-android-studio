package androidx.constraintlayout.motion.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.Xml;
import android.view.View;
import android.view.View.OnClickListener;
import androidx.constraintlayout.motion.widget.MotionScene$Transition;
import androidx.constraintlayout.widget.R.styleable;
import io.sentry.android.core.w0;
import org.xmlpull.v1.XmlPullParser;

/** MotionScene.java */
public class MotionScene$Transition$TransitionOnClick implements OnClickListener {
    public static final int ANIM_TOGGLE = 17;
    public static final int ANIM_TO_END = 1;
    public static final int ANIM_TO_START = 16;
    public static final int JUMP_TO_END = 256;
    public static final int JUMP_TO_START = 4096;
    int mMode;
    int mTargetId;
    private final MotionScene$Transition mTransition;

    public MotionScene$Transition$TransitionOnClick(Context context, MotionScene$Transition mTransition, XmlPullParser xmlPullParser) {
        this.mTargetId = -1;
        this.mMode = 17;
        this.mTransition = mTransition;
        TypedArray typedArray = context.obtainStyledAttributes(Xml.asAttributeSet(xmlPullParser), styleable.OnClick);
        int indexCount = typedArray.getIndexCount();

        for (int index = 0; index < indexCount; index++) {
            int index2 = typedArray.getIndex(index);
            if (index2 == styleable.OnClick_targetId) {
                this.mTargetId = typedArray.getResourceId(index2, this.mTargetId);
            } else if (index2 == styleable.OnClick_clickAction) {
                this.mMode = typedArray.getInt(index2, this.mMode);
            }
        }

        typedArray.recycle();
    }

    public MotionScene$Transition$TransitionOnClick(MotionScene$Transition mTransition, int mTargetId, int mMode) {
        this.mTransition = mTransition;
        this.mTargetId = mTargetId;
        this.mMode = mMode;
    }

    public void addOnClickListeners(MotionLayout motionLayout, int number, MotionScene$Transition transition) {
        int mTargetId = this.mTargetId;
        if (mTargetId != -1) {
            motionLayout = motionLayout.findViewById(mTargetId);
        }

        if (motionLayout == null) {
            StringBuilder builder = new StringBuilder();
            builder.append("OnClick could not find id ");
            builder.append(this.mTargetId);
            w0.d("MotionScene", builder.toString());
        } else {
            int number2 = MotionScene$Transition.access$100(transition);
            int number3 = MotionScene$Transition.access$000(transition);
            if (number2 == -1) {
                motionLayout.setOnClickListener(this);
            } else {
                int mMode = this.mMode;
                boolean flag = false;
                boolean flag2 = (mMode & 1) != 0 && number == number2;

                boolean flag3 = (mMode & 256) != 0 && number == number2;

                boolean flag4 = (mMode & 1) != 0 && number == number2;

                boolean flag5 = (mMode & 16) != 0 && number == number3;

                boolean flag6 = flag;
                if ((mMode & 4096) != 0) {
                    flag6 = flag;
                    if (number == number3) {
                        flag6 = true;
                    }
                }

                if (flag4 | flag2 | flag3 | flag5 | flag6) {
                    motionLayout.setOnClickListener(this);
                }
            }
        }
    }

    public boolean isTransitionViable(MotionScene$Transition transition, MotionLayout motionLayout) {
        MotionScene$Transition mTransition = this.mTransition;
        boolean flag = true;
        boolean flag2 = true;
        if (mTransition == transition) {
            return true;
        } else {
            int number = MotionScene$Transition.access$000(mTransition);
            int number2 = MotionScene$Transition.access$100(this.mTransition);
            if (number2 == -1) {
                if (motionLayout.mCurrentState == number) {
                    flag2 = false;
                }

                return flag2;
            } else {
                int number3 = motionLayout.mCurrentState;
                flag2 = flag;
                if (number3 != number2) {
                    if (number3 == number) {
                        flag2 = flag;
                    } else {
                        flag2 = false;
                    }
                }

                return flag2;
            }
        }
    }

    public void onClick(View view) {
        MotionLayout motionLayout = MotionScene.access$700(MotionScene$Transition.access$800(this.mTransition));
        if (motionLayout.isInteractionEnabled()) {
            if (MotionScene$Transition.access$100(this.mTransition) == -1) {
                int currentState = motionLayout.getCurrentState();
                if (currentState == -1) {
                    motionLayout.transitionToState(MotionScene$Transition.access$000(this.mTransition));
                } else {
                    MotionScene$Transition transition = new MotionScene$Transition(MotionScene$Transition.access$800(this.mTransition), this.mTransition);
                    MotionScene$Transition.access$102(transition, currentState);
                    MotionScene$Transition.access$002(transition, MotionScene$Transition.access$000(this.mTransition));
                    motionLayout.setTransition(transition);
                    motionLayout.transitionToEnd();
                }
            } else {
                MotionScene$Transition transition2 = MotionScene$Transition.access$800(this.mTransition).mCurrentTransition;
                int mMode = this.mMode;
                boolean flag = false;
                boolean flag2;
                if ((mMode & 1) == 0 && (mMode & 256) == 0) {
                    flag2 = false;
                } else {
                    flag2 = true;
                }

                boolean flag3;
                if ((mMode & 16) == 0 && (mMode & 4096) == 0) {
                    flag3 = false;
                } else {
                    flag3 = true;
                }

                boolean flag4;
                boolean flag5;
                label71: {
                    flag4 = flag3;
                    if (flag2) {
                        flag4 = flag3;
                        if (flag3) {
                            MotionScene$Transition transition3 = MotionScene$Transition.access$800(this.mTransition).mCurrentTransition;
                            MotionScene$Transition mTransition = this.mTransition;
                            if (transition3 != mTransition) {
                                motionLayout.setTransition(mTransition);
                            }

                            flag4 = flag3;
                            flag5 = flag;
                            if (motionLayout.getCurrentState() == motionLayout.getEndState()) {
                                break label71;
                            }

                            if (motionLayout.getProgress() > 0.5F) {
                                flag4 = flag3;
                                flag5 = flag;
                                break label71;
                            }

                            flag4 = false;
                        }
                    }

                    flag5 = flag2;
                }

                if (this.isTransitionViable(transition2, motionLayout)) {
                    if (flag5 && (this.mMode & 1) != 0) {
                        motionLayout.setTransition(this.mTransition);
                        motionLayout.transitionToEnd();
                    } else if (flag4 && (this.mMode & 16) != 0) {
                        motionLayout.setTransition(this.mTransition);
                        motionLayout.transitionToStart();
                    } else if (flag5 && (this.mMode & 256) != 0) {
                        motionLayout.setTransition(this.mTransition);
                        motionLayout.setProgress(1.0F);
                    } else if (flag4 && (this.mMode & 4096) != 0) {
                        motionLayout.setTransition(this.mTransition);
                        motionLayout.setProgress(0.0F);
                    }
                }
            }
        }
    }

    public void removeOnClickListeners(MotionLayout motionLayout) {
        int mTargetId = this.mTargetId;
        if (mTargetId != -1) {
            View view = motionLayout.findViewById(mTargetId);
            if (view == null) {
                StringBuilder builder = new StringBuilder();
                builder.append(" (*)  could not find id ");
                builder.append(this.mTargetId);
                w0.d("MotionScene", builder.toString());
            } else {
                view.setOnClickListener(null);
            }
        }
    }
}
