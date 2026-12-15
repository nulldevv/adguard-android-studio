package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.Barrier;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.analyzer.DependencyNode$Type;
import java.util.Iterator;

class HelperReferences extends WidgetRun {
    public HelperReferences(ConstraintWidget constraintWidget) {
        super(constraintWidget);
    }

    private void addDependency(DependencyNode dependencyNode) {
        super.start.dependencies.add(dependencyNode);
        dependencyNode.targets.add(super.start);
    }

    public void apply() {
        ConstraintWidget constraintWidget = super.widget;
        if (constraintWidget instanceof Barrier) {
            super.start.delegateToWidgetRun = true;
            Barrier barrier = (Barrier)constraintWidget;
            int barrierType = barrier.getBarrierType();
            boolean allowsGoneWidget = barrier.getAllowsGoneWidget();
            byte octet = 0;
            byte octet2 = 0;
            int number = 0;
            byte octet3 = 0;
            if (barrierType != 0) {
                if (barrierType != 1) {
                    if (barrierType != 2) {
                        if (barrierType == 3) {
                            super.start.type = DependencyNode$Type.BOTTOM;

                            for (int index = octet3; index < barrier.mWidgetsCount; index++) {
                                ConstraintWidget constraintWidget2 = barrier.mWidgets[index];
                                if (allowsGoneWidget || constraintWidget2.getVisibility() != 8) {
                                    DependencyNode dependencyNode = constraintWidget2.verticalRun.end;
                                    dependencyNode.dependencies.add(super.start);
                                    super.start.targets.add(dependencyNode);
                                }
                            }

                            this.addDependency(super.widget.verticalRun.start);
                            this.addDependency(super.widget.verticalRun.end);
                        }
                    } else {
                        super.start.type = DependencyNode$Type.TOP;

                        for (int index2 = octet; index2 < barrier.mWidgetsCount; index2++) {
                            ConstraintWidget constraintWidget3 = barrier.mWidgets[index2];
                            if (allowsGoneWidget || constraintWidget3.getVisibility() != 8) {
                                DependencyNode dependencyNode2 = constraintWidget3.verticalRun.start;
                                dependencyNode2.dependencies.add(super.start);
                                super.start.targets.add(dependencyNode2);
                            }
                        }

                        this.addDependency(super.widget.verticalRun.start);
                        this.addDependency(super.widget.verticalRun.end);
                    }
                } else {
                    super.start.type = DependencyNode$Type.RIGHT;

                    for (int index3 = octet2; index3 < barrier.mWidgetsCount; index3++) {
                        ConstraintWidget constraintWidget4 = barrier.mWidgets[index3];
                        if (allowsGoneWidget || constraintWidget4.getVisibility() != 8) {
                            DependencyNode dependencyNode3 = constraintWidget4.horizontalRun.end;
                            dependencyNode3.dependencies.add(super.start);
                            super.start.targets.add(dependencyNode3);
                        }
                    }

                    this.addDependency(super.widget.horizontalRun.start);
                    this.addDependency(super.widget.horizontalRun.end);
                }
            } else {
                for (super.start.type = DependencyNode$Type.LEFT; number < barrier.mWidgetsCount; number++) {
                    ConstraintWidget constraintWidget5 = barrier.mWidgets[number];
                    if (allowsGoneWidget || constraintWidget5.getVisibility() != 8) {
                        DependencyNode dependencyNode4 = constraintWidget5.horizontalRun.start;
                        dependencyNode4.dependencies.add(super.start);
                        super.start.targets.add(dependencyNode4);
                    }
                }

                this.addDependency(super.widget.horizontalRun.start);
                this.addDependency(super.widget.horizontalRun.end);
            }
        }
    }

    public void applyToWidget() {
        ConstraintWidget constraintWidget = super.widget;
        if (constraintWidget instanceof Barrier) {
            int number = ((Barrier)constraintWidget).getBarrierType();
            if (number != 0 && number != 1) {
                super.widget.setY(super.start.value);
            } else {
                super.widget.setX(super.start.value);
            }
        }
    }

    public void clear() {
        super.runGroup = null;
        super.start.clear();
    }

    public void reset() {
        super.start.resolved = false;
    }

    public boolean supportsWrapComputation() {
        return false;
    }

    public void update(Dependency dependency) {
        Barrier barrier = (Barrier)super.widget;
        int barrierType = barrier.getBarrierType();
        Iterator iterator = super.start.targets.iterator();
        int number = 0;
        int number2 = -1;

        while (iterator.hasNext()) {
            int number3;
            int number4;
            label28: {
                number4 = ((DependencyNode)iterator.next()).value;
                if (number2 != -1) {
                    number3 = number2;
                    if (number4 >= number2) {
                        break label28;
                    }
                }

                number3 = number4;
            }

            number2 = number3;
            if (number < number4) {
                number = number4;
                number2 = number3;
            }
        }

        if (barrierType != 0 && barrierType != 2) {
            super.start.resolve(number + barrier.getMargin());
        } else {
            super.start.resolve(number2 + barrier.getMargin());
        }
    }
}
