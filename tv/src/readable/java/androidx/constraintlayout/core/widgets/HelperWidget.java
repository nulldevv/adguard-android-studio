package androidx.constraintlayout.core.widgets;

import androidx.constraintlayout.core.widgets.analyzer.Grouping;
import androidx.constraintlayout.core.widgets.analyzer.WidgetGroup;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;

public class HelperWidget extends ConstraintWidget implements Helper {
    public ConstraintWidget[] mWidgets = new ConstraintWidget[4];
    public int mWidgetsCount = 0;

    public void add(ConstraintWidget constraintWidget) {
        if (constraintWidget != this && constraintWidget != null) {
            int mWidgetsCount = this.mWidgetsCount;
            ConstraintWidget[] mWidgets = this.mWidgets;
            if (mWidgetsCount + 1 > mWidgets.length) {
                this.mWidgets = (ConstraintWidget[])Arrays.copyOf((Object[])mWidgets, mWidgets.length * 2);
            }

            mWidgets = this.mWidgets;
            mWidgetsCount = this.mWidgetsCount;
            mWidgets[mWidgetsCount] = constraintWidget;
            this.mWidgetsCount = mWidgetsCount + 1;
        }
    }

    public void addDependents(ArrayList arrayList, int number, WidgetGroup widgetGroup) {
        byte octet = 0;
        int number2 = 0;

        while (true) {
            int number3 = octet;
            if (number2 >= this.mWidgetsCount) {
                while (number3 < this.mWidgetsCount) {
                    Grouping.findDependents(this.mWidgets[number3], number, arrayList, widgetGroup);
                    number3++;
                }

                return;
            }

            widgetGroup.add(this.mWidgets[number2]);
            number2++;
        }
    }

    public void copy(ConstraintWidget constraintWidget, HashMap hashMap) {
        super.copy(constraintWidget, hashMap);
        HelperWidget helperWidget = (HelperWidget)constraintWidget;
        int number = 0;
        this.mWidgetsCount = 0;

        for (int index = helperWidget.mWidgetsCount; number < index; number++) {
            this.add((ConstraintWidget)hashMap.get(helperWidget.mWidgets[number]));
        }
    }

    public int findGroupInDependents(int number) {
        for (int index = 0; index < this.mWidgetsCount; index++) {
            ConstraintWidget constraintWidget = this.mWidgets[index];
            if (number == 0) {
                int number2 = constraintWidget.horizontalGroup;
                if (number2 != -1) {
                    return number2;
                }
            }

            if (number == 1) {
                int number3 = constraintWidget.verticalGroup;
                if (number3 != -1) {
                    return number3;
                }
            }
        }

        return -1;
    }

    public void removeAllIds() {
        this.mWidgetsCount = 0;
        Arrays.fill(this.mWidgets, null);
    }

    public void updateConstraints(ConstraintWidgetContainer constraintWidgetContainer) {
    }
}
