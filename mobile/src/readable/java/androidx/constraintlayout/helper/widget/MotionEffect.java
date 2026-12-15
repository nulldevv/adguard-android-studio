package androidx.constraintlayout.helper.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.util.Log;
import android.view.View;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.KeyAttributes;
import androidx.constraintlayout.motion.widget.KeyPosition;
import androidx.constraintlayout.motion.widget.MotionController;
import androidx.constraintlayout.motion.widget.MotionHelper;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.R.styleable;
import java.util.HashMap;

public class MotionEffect extends MotionHelper {
    public static final int AUTO = -1;
    public static final int EAST = 2;
    public static final int NORTH = 0;
    public static final int SOUTH = 1;
    public static final String TAG = "FadeMove";
    private static final int UNSET = -1;
    public static final int WEST = 3;
    private int fadeMove;
    private float motionEffectAlpha = 0.1F;
    private int motionEffectEnd;
    private int motionEffectStart = 49;
    private boolean motionEffectStrictMove;
    private int motionEffectTranslationX;
    private int motionEffectTranslationY;
    private int viewTransitionId;

    public MotionEffect(Context context) {
        super(context);
        this.motionEffectEnd = 50;
        this.motionEffectTranslationX = 0;
        this.motionEffectTranslationY = 0;
        this.motionEffectStrictMove = true;
        this.viewTransitionId = -1;
        this.fadeMove = -1;
    }

    public MotionEffect(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.motionEffectEnd = 50;
        this.motionEffectTranslationX = 0;
        this.motionEffectTranslationY = 0;
        this.motionEffectStrictMove = true;
        this.viewTransitionId = -1;
        this.fadeMove = -1;
        this.init(context, attributeSet);
    }

    public MotionEffect(Context context, AttributeSet attributeSet, int number) {
        super(context, attributeSet, number);
        this.motionEffectEnd = 50;
        this.motionEffectTranslationX = 0;
        this.motionEffectTranslationY = 0;
        this.motionEffectStrictMove = true;
        this.viewTransitionId = -1;
        this.fadeMove = -1;
        this.init(context, attributeSet);
    }

    private void init(Context context, AttributeSet attributeSet) {
        if (attributeSet != null) {
            TypedArray typedArray = context.obtainStyledAttributes(attributeSet, styleable.MotionEffect);
            int motionEffectStart = typedArray.getIndexCount();

            for (int index = 0; index < motionEffectStart; index++) {
                int index2 = typedArray.getIndex(index);
                if (index2 == styleable.MotionEffect_motionEffect_start) {
                    index2 = typedArray.getInt(index2, this.motionEffectStart);
                    this.motionEffectStart = index2;
                    this.motionEffectStart = Math.max(Math.min(index2, 99), 0);
                } else if (index2 == styleable.MotionEffect_motionEffect_end) {
                    index2 = typedArray.getInt(index2, this.motionEffectEnd);
                    this.motionEffectEnd = index2;
                    this.motionEffectEnd = Math.max(Math.min(index2, 99), 0);
                } else if (index2 == styleable.MotionEffect_motionEffect_translationX) {
                    this.motionEffectTranslationX = typedArray.getDimensionPixelOffset(index2, this.motionEffectTranslationX);
                } else if (index2 == styleable.MotionEffect_motionEffect_translationY) {
                    this.motionEffectTranslationY = typedArray.getDimensionPixelOffset(index2, this.motionEffectTranslationY);
                } else if (index2 == styleable.MotionEffect_motionEffect_alpha) {
                    this.motionEffectAlpha = typedArray.getFloat(index2, this.motionEffectAlpha);
                } else if (index2 == styleable.MotionEffect_motionEffect_move) {
                    this.fadeMove = typedArray.getInt(index2, this.fadeMove);
                } else if (index2 == styleable.MotionEffect_motionEffect_strict) {
                    this.motionEffectStrictMove = typedArray.getBoolean(index2, this.motionEffectStrictMove);
                } else if (index2 == styleable.MotionEffect_motionEffect_viewTransition) {
                    this.viewTransitionId = typedArray.getResourceId(index2, this.viewTransitionId);
                }
            }

            motionEffectStart = this.motionEffectStart;
            int motionEffectEnd = this.motionEffectEnd;
            if (motionEffectStart == motionEffectEnd) {
                if (motionEffectStart > 0) {
                    this.motionEffectStart = motionEffectStart - 1;
                } else {
                    this.motionEffectEnd = motionEffectEnd + 1;
                }
            }

            typedArray.recycle();
        }
    }

    public boolean isDecorator() {
        return true;
    }

    public void onPreSetup(MotionLayout motionLayout, HashMap hashMap) {
        View[] views = this.getViews((ConstraintLayout)this.getParent());
        if (views == null) {
            StringBuilder builder = new StringBuilder();
            builder.append(Debug.getLoc());
            builder.append(" views = null");
            Log.v("FadeMove", builder.toString());
        } else {
            KeyAttributes keyAttributes = new KeyAttributes();
            KeyAttributes keyAttributes2 = new KeyAttributes();
            keyAttributes.setValue("alpha", this.motionEffectAlpha);
            keyAttributes2.setValue("alpha", this.motionEffectAlpha);
            keyAttributes.setFramePosition(this.motionEffectStart);
            keyAttributes2.setFramePosition(this.motionEffectEnd);
            KeyPosition keyPosition = new KeyPosition();
            keyPosition.setFramePosition(this.motionEffectStart);
            keyPosition.setType(0);
            keyPosition.setValue("percentX", 0);
            keyPosition.setValue("percentY", 0);
            KeyPosition keyPosition2 = new KeyPosition();
            keyPosition2.setFramePosition(this.motionEffectEnd);
            keyPosition2.setType(0);
            int number = 1;
            keyPosition2.setValue("percentX", 1);
            keyPosition2.setValue("percentY", 1);
            int motionEffectTranslationX = this.motionEffectTranslationX;
            KeyAttributes keyAttributes3 = null;
            KeyAttributes keyAttributes4;
            KeyAttributes keyAttributes5;
            if (motionEffectTranslationX > 0) {
                keyAttributes5 = new KeyAttributes();
                keyAttributes4 = new KeyAttributes();
                keyAttributes5.setValue("translationX", this.motionEffectTranslationX);
                keyAttributes5.setFramePosition(this.motionEffectEnd);
                keyAttributes4.setValue("translationX", 0);
                keyAttributes4.setFramePosition(this.motionEffectEnd - 1);
            } else {
                keyAttributes5 = null;
                keyAttributes4 = null;
            }

            KeyAttributes keyAttributes6;
            if (this.motionEffectTranslationY > 0) {
                keyAttributes3 = new KeyAttributes();
                keyAttributes6 = new KeyAttributes();
                keyAttributes3.setValue("translationY", this.motionEffectTranslationY);
                keyAttributes3.setFramePosition(this.motionEffectEnd);
                keyAttributes6.setValue("translationY", 0);
                keyAttributes6.setFramePosition(this.motionEffectEnd - 1);
            } else {
                keyAttributes6 = null;
            }

            motionEffectTranslationX = this.fadeMove;
            int number2 = motionEffectTranslationX;
            if (motionEffectTranslationX == -1) {
                int[] indices = new int[4];

                for (int index = 0; index < views.length; index++) {
                    MotionController motionController = (MotionController)hashMap.get(views[index]);
                    if (motionController != null) {
                        float finalX = motionController.getFinalX() - motionController.getStartX();
                        float finalY = motionController.getFinalY() - motionController.getStartY();
                        if (finalY < 0.0F) {
                            indices[1]++;
                        }

                        if (finalY > 0.0F) {
                            indices[0]++;
                        }

                        if (finalX > 0.0F) {
                            indices[3]++;
                        }

                        if (finalX < 0.0F) {
                            indices[2]++;
                        }
                    }
                }

                int number3 = indices[0];
                int number4 = 0;
                motionEffectTranslationX = number;

                while (true) {
                    number2 = number4;
                    if (motionEffectTranslationX >= 4) {
                        break;
                    }

                    number = indices[motionEffectTranslationX];
                    number2 = number3;
                    if (number3 < number) {
                        number2 = number;
                        number4 = motionEffectTranslationX;
                    }

                    motionEffectTranslationX++;
                    number3 = number2;
                }
            }

            for (int index2 = 0; index2 < views.length; index2++) {
                MotionController motionController2 = (MotionController)hashMap.get(views[index2]);
                if (motionController2 != null) {
                    float finalX2 = motionController2.getFinalX() - motionController2.getStartX();
                    float finalY2 = motionController2.getFinalY() - motionController2.getStartY();
                    if (number2 == 0
                        ? !(finalY2 > 0.0F) || this.motionEffectStrictMove && finalX2 != 0.0F
                        : (
                            number2 == 1
                                ? !(finalY2 < 0.0F) || this.motionEffectStrictMove && finalX2 != 0.0F
                                : (
                                    number2 == 2
                                        ? !(finalX2 < 0.0F) || this.motionEffectStrictMove && finalY2 != 0.0F
                                        : number2 != 3 || !(finalX2 > 0.0F) || this.motionEffectStrictMove && finalY2 != 0.0F
                                )
                        )) {
                        int viewTransitionId = this.viewTransitionId;
                        if (viewTransitionId == -1) {
                            motionController2.addKey(keyAttributes);
                            motionController2.addKey(keyAttributes2);
                            motionController2.addKey(keyPosition);
                            motionController2.addKey(keyPosition2);
                            if (this.motionEffectTranslationX > 0) {
                                motionController2.addKey(keyAttributes5);
                                motionController2.addKey(keyAttributes4);
                            }

                            if (this.motionEffectTranslationY > 0) {
                                motionController2.addKey(keyAttributes3);
                                motionController2.addKey(keyAttributes6);
                            }
                        } else {
                            motionLayout.applyViewTransition(viewTransitionId, motionController2);
                        }
                    }
                }
            }
        }
    }
}
