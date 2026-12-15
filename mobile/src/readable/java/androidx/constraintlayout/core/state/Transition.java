package androidx.constraintlayout.core.state;

import androidx.constraintlayout.core.motion.Motion;
import androidx.constraintlayout.core.motion.utils.TypedBundle;
import androidx.constraintlayout.core.state.Transition$KeyPosition;
import androidx.constraintlayout.core.state.Transition$WidgetState;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.HashMap;

public class Transition {
    public static final int END = 1;
    public static final int INTERPOLATED = 2;
    public static final int START = 0;
    HashMap keyPositions;
    private int pathMotionArc;
    HashMap state = new HashMap();

    public Transition() {
        this.keyPositions = new HashMap();
        this.pathMotionArc = -1;
    }

    private Transition$WidgetState getWidgetState(String text, ConstraintWidget constraintWidget, int number) {
        Transition$WidgetState widgetState = (Transition$WidgetState)this.state.get(text);
        Transition$WidgetState widgetState2 = widgetState;
        if (widgetState == null) {
            widgetState = new Transition$WidgetState();
            int pathMotionArc = this.pathMotionArc;
            if (pathMotionArc != -1) {
                widgetState.motionControl.setPathMotionArc(pathMotionArc);
            }

            this.state.put(text, widgetState);
            widgetState2 = widgetState;
            if (constraintWidget != null) {
                widgetState.update(constraintWidget, number);
                widgetState2 = widgetState;
            }
        }

        return widgetState2;
    }

    public void addCustomColor(int number, String text, String text2, int number2) {
        this.getWidgetState(text, null, number).getFrame(number).addCustomColor(text2, number2);
    }

    public void addCustomFloat(int number, String text, String text2, float amount) {
        this.getWidgetState(text, null, number).getFrame(number).addCustomFloat(text2, amount);
    }

    public void addKeyAttribute(String text, TypedBundle typedBundle) {
        this.getWidgetState(text, null, 0).setKeyAttribute(typedBundle);
    }

    public void addKeyCycle(String text, TypedBundle typedBundle) {
        this.getWidgetState(text, null, 0).setKeyCycle(typedBundle);
    }

    public void addKeyPosition(String text, int number, int number2, float amount, float amount2) {
        TypedBundle typedBundle = new TypedBundle();
        typedBundle.add(510, 2);
        typedBundle.add(100, number);
        typedBundle.add(506, amount);
        typedBundle.add(507, amount2);
        this.getWidgetState(text, null, 0).setKeyPosition(typedBundle);
        Transition$KeyPosition keyPosition = new Transition$KeyPosition(text, number, number2, amount, amount2);
        HashMap hashMap = (HashMap)this.keyPositions.get(number);
        HashMap hashMap2 = hashMap;
        if (hashMap == null) {
            hashMap2 = new HashMap();
            this.keyPositions.put(number, hashMap2);
        }

        hashMap2.put(text, keyPosition);
    }

    public void addKeyPosition(String text, TypedBundle typedBundle) {
        this.getWidgetState(text, null, 0).setKeyPosition(typedBundle);
    }

    public void clear() {
        this.state.clear();
    }

    public boolean contains(String text) {
        return this.state.containsKey(text);
    }

    public void fillKeyPositions(WidgetFrame widgetFrame, float[] values, float[] values2, float[] values3) {
        int number = 0;
        int number2 = 0;

        while (number <= 100) {
            HashMap hashMap = (HashMap)this.keyPositions.get(number);
            int number3 = number2;
            if (hashMap != null) {
                Transition$KeyPosition keyPosition = (Transition$KeyPosition)hashMap.get(widgetFrame.widget.stringId);
                number3 = number2;
                if (keyPosition != null) {
                    values[number2] = keyPosition.x;
                    values2[number2] = keyPosition.y;
                    values3[number2] = keyPosition.frame;
                    number3 = number2 + 1;
                }
            }

            number++;
            number2 = number3;
        }
    }

    public Transition$KeyPosition findNextPosition(String text, int number) {
        while (number <= 100) {
            HashMap hashMap = (HashMap)this.keyPositions.get(number);
            if (hashMap != null) {
                Transition$KeyPosition keyPosition = (Transition$KeyPosition)hashMap.get(text);
                if (keyPosition != null) {
                    return keyPosition;
                }
            }

            number++;
        }

        return null;
    }

    public Transition$KeyPosition findPreviousPosition(String text, int number) {
        while (number >= 0) {
            HashMap hashMap = (HashMap)this.keyPositions.get(number);
            if (hashMap != null) {
                Transition$KeyPosition keyPosition = (Transition$KeyPosition)hashMap.get(text);
                if (keyPosition != null) {
                    return keyPosition;
                }
            }

            number--;
        }

        return null;
    }

    public WidgetFrame getEnd(ConstraintWidget constraintWidget) {
        return this.getWidgetState(constraintWidget.stringId, null, 1).end;
    }

    public WidgetFrame getEnd(String text) {
        Transition$WidgetState widgetState = (Transition$WidgetState)this.state.get(text);
        return widgetState == null ? null : widgetState.end;
    }

    public WidgetFrame getInterpolated(ConstraintWidget constraintWidget) {
        return this.getWidgetState(constraintWidget.stringId, null, 2).interpolated;
    }

    public WidgetFrame getInterpolated(String text) {
        Transition$WidgetState widgetState = (Transition$WidgetState)this.state.get(text);
        return widgetState == null ? null : widgetState.interpolated;
    }

    public int getKeyFrames(String text, float[] values, int[] indices, int[] indices2) {
        return ((Transition$WidgetState)this.state.get(text)).motionControl.buildKeyFrames(values, indices, indices2);
    }

    public Motion getMotion(String text) {
        return this.getWidgetState(text, null, 0).motionControl;
    }

    public int getNumberKeyPositions(WidgetFrame widgetFrame) {
        int number = 0;
        int number2 = 0;

        while (number <= 100) {
            HashMap hashMap = (HashMap)this.keyPositions.get(number);
            int number3 = number2;
            if (hashMap != null) {
                number3 = number2;
                if ((Transition$KeyPosition)hashMap.get(widgetFrame.widget.stringId) != null) {
                    number3 = number2 + 1;
                }
            }

            number++;
            number2 = number3;
        }

        return number2;
    }

    public float[] getPath(String text) {
        Transition$WidgetState widgetState = (Transition$WidgetState)this.state.get(text);
        float[] values = new float[124];
        widgetState.motionControl.buildPath(values, 62);
        return values;
    }

    public WidgetFrame getStart(ConstraintWidget constraintWidget) {
        return this.getWidgetState(constraintWidget.stringId, null, 0).start;
    }

    public WidgetFrame getStart(String text) {
        Transition$WidgetState widgetState = (Transition$WidgetState)this.state.get(text);
        return widgetState == null ? null : widgetState.start;
    }

    public boolean hasPositionKeyframes() {
        boolean flag = this.keyPositions.size() > 0;

        return flag;
    }

    public void interpolate(int number, int number2, float amount) {
        for (Object elementOfvar4 : this.state.keySet()) {
            String text = (String) elementOfvar4;
            ((Transition$WidgetState)this.state.get(text)).interpolate(number, number2, amount, this);
        }
    }

    public boolean isEmpty() {
        return this.state.isEmpty();
    }

    public void setTransitionProperties(TypedBundle typedBundle) {
        this.pathMotionArc = typedBundle.getInteger(509);
    }

    public void updateFrom(ConstraintWidgetContainer constraintWidgetContainer, int number) {
        ArrayList children = constraintWidgetContainer.getChildren();
        int number2 = children.size();

        for (int index = 0; index < number2; index++) {
            ConstraintWidget constraintWidget = (ConstraintWidget)children.get(index);
            this.getWidgetState(constraintWidget.stringId, null, number).update(constraintWidget, number);
        }
    }
}
