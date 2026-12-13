package androidx.constraintlayout.core.widgets.analyzer;

import androidx.constraintlayout.core.widgets.ConstraintAnchor;
import androidx.constraintlayout.core.widgets.ConstraintWidget;
import androidx.constraintlayout.core.widgets.ConstraintWidgetContainer;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class ChainRun extends WidgetRun {
    private int chainStyle;
    ArrayList<WidgetRun> widgets;

    public ChainRun(ConstraintWidget constraintWidget, int i9) {
        super(constraintWidget);
        this.widgets = new ArrayList<>();
        this.orientation = i9;
        build();
    }

    private void build() {
        ConstraintWidget constraintWidget;
        ConstraintWidget constraintWidget2 = this.widget;
        ConstraintWidget previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
        while (true) {
            ConstraintWidget constraintWidget3 = previousChainMember;
            constraintWidget = constraintWidget2;
            constraintWidget2 = constraintWidget3;
            if (constraintWidget2 == null) {
                break;
            } else {
                previousChainMember = constraintWidget2.getPreviousChainMember(this.orientation);
            }
        }
        this.widget = constraintWidget;
        this.widgets.add(constraintWidget.getRun(this.orientation));
        ConstraintWidget nextChainMember = constraintWidget.getNextChainMember(this.orientation);
        while (nextChainMember != null) {
            this.widgets.add(nextChainMember.getRun(this.orientation));
            nextChainMember = nextChainMember.getNextChainMember(this.orientation);
        }
        for (WidgetRun widgetRun : this.widgets) {
            int i9 = this.orientation;
            if (i9 == 0) {
                widgetRun.widget.horizontalChainRun = this;
            } else if (i9 == 1) {
                widgetRun.widget.verticalChainRun = this;
            }
        }
        if (this.orientation == 0 && ((ConstraintWidgetContainer) this.widget.getParent()).isRtl() && this.widgets.size() > 1) {
            ArrayList<WidgetRun> arrayList = this.widgets;
            this.widget = arrayList.get(arrayList.size() - 1).widget;
        }
        this.chainStyle = this.orientation == 0 ? this.widget.getHorizontalChainStyle() : this.widget.getVerticalChainStyle();
    }

    private ConstraintWidget getFirstVisibleWidget() {
        for (int i9 = 0; i9 < this.widgets.size(); i9++) {
            WidgetRun widgetRun = this.widgets.get(i9);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    private ConstraintWidget getLastVisibleWidget() {
        for (int size = this.widgets.size() - 1; size >= 0; size--) {
            WidgetRun widgetRun = this.widgets.get(size);
            if (widgetRun.widget.getVisibility() != 8) {
                return widgetRun.widget;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void apply() {
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().apply();
        }
        int size = this.widgets.size();
        if (size < 1) {
            return;
        }
        ConstraintWidget constraintWidget = this.widgets.get(0).widget;
        ConstraintWidget constraintWidget2 = this.widgets.get(size - 1).widget;
        if (this.orientation == 0) {
            ConstraintAnchor constraintAnchor = constraintWidget.mLeft;
            ConstraintAnchor constraintAnchor2 = constraintWidget2.mRight;
            DependencyNode target = getTarget(constraintAnchor, 0);
            int margin = constraintAnchor.getMargin();
            ConstraintWidget firstVisibleWidget = getFirstVisibleWidget();
            if (firstVisibleWidget != null) {
                margin = firstVisibleWidget.mLeft.getMargin();
            }
            if (target != null) {
                addTarget(this.start, target, margin);
            }
            DependencyNode target2 = getTarget(constraintAnchor2, 0);
            int margin2 = constraintAnchor2.getMargin();
            ConstraintWidget lastVisibleWidget = getLastVisibleWidget();
            if (lastVisibleWidget != null) {
                margin2 = lastVisibleWidget.mRight.getMargin();
            }
            if (target2 != null) {
                addTarget(this.end, target2, -margin2);
            }
        } else {
            ConstraintAnchor constraintAnchor3 = constraintWidget.mTop;
            ConstraintAnchor constraintAnchor4 = constraintWidget2.mBottom;
            DependencyNode target3 = getTarget(constraintAnchor3, 1);
            int margin3 = constraintAnchor3.getMargin();
            ConstraintWidget firstVisibleWidget2 = getFirstVisibleWidget();
            if (firstVisibleWidget2 != null) {
                margin3 = firstVisibleWidget2.mTop.getMargin();
            }
            if (target3 != null) {
                addTarget(this.start, target3, margin3);
            }
            DependencyNode target4 = getTarget(constraintAnchor4, 1);
            int margin4 = constraintAnchor4.getMargin();
            ConstraintWidget lastVisibleWidget2 = getLastVisibleWidget();
            if (lastVisibleWidget2 != null) {
                margin4 = lastVisibleWidget2.mBottom.getMargin();
            }
            if (target4 != null) {
                addTarget(this.end, target4, -margin4);
            }
        }
        this.start.updateDelegate = this;
        this.end.updateDelegate = this;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void applyToWidget() {
        for (int i9 = 0; i9 < this.widgets.size(); i9++) {
            this.widgets.get(i9).applyToWidget();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void clear() {
        this.runGroup = null;
        Iterator<WidgetRun> it = this.widgets.iterator();
        while (it.hasNext()) {
            it.next().clear();
        }
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public long getWrapDimension() {
        int size = this.widgets.size();
        long wrapDimension = 0;
        for (int i9 = 0; i9 < size; i9++) {
            WidgetRun widgetRun = this.widgets.get(i9);
            wrapDimension = wrapDimension + ((long) widgetRun.start.margin) + widgetRun.getWrapDimension() + ((long) widgetRun.end.margin);
        }
        return wrapDimension;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public void reset() {
        this.start.resolved = false;
        this.end.resolved = false;
    }

    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun
    public boolean supportsWrapComputation() {
        int size = this.widgets.size();
        for (int i9 = 0; i9 < size; i9++) {
            if (!this.widgets.get(i9).supportsWrapComputation()) {
                return false;
            }
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("ChainRun ");
        sb.append(this.orientation == 0 ? "horizontal : " : "vertical : ");
        for (WidgetRun widgetRun : this.widgets) {
            sb.append("<");
            sb.append(widgetRun);
            sb.append("> ");
        }
        return sb.toString();
    }

    /* JADX WARN: Code duplicated, block: B:293:0x00f4 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:62:0x00d7  */
    /* JADX WARN: Code duplicated, block: B:64:0x00e6  */
    /* JADX WARN: Code duplicated, block: B:65:0x00e9  */
    /* JADX WARN: Code duplicated, block: B:67:0x00ec A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:90:0x0153  */
    @Override // androidx.constraintlayout.core.widgets.analyzer.WidgetRun, androidx.constraintlayout.core.widgets.analyzer.Dependency
    public void update(Dependency dependency) {
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        float f9;
        boolean z9;
        int i14;
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        int i20;
        int i21;
        float f10;
        if (this.start.resolved && this.end.resolved) {
            ConstraintWidget parent = this.widget.getParent();
            boolean zIsRtl = parent instanceof ConstraintWidgetContainer ? ((ConstraintWidgetContainer) parent).isRtl() : false;
            int i22 = this.end.value - this.start.value;
            int size = this.widgets.size();
            int i23 = 0;
            while (true) {
                i9 = -1;
                i10 = 8;
                if (i23 >= size) {
                    i23 = -1;
                    break;
                } else if (this.widgets.get(i23).widget.getVisibility() != 8) {
                    break;
                } else {
                    i23++;
                }
            }
            int i24 = size - 1;
            for (int i25 = i24; i25 >= 0; i25--) {
                if (this.widgets.get(i25).widget.getVisibility() != 8) {
                    i9 = i25;
                    break;
                }
            }
            int i26 = 0;
            while (true) {
                if (i26 >= 2) {
                    i11 = 0;
                    i12 = 0;
                    i13 = 0;
                    f9 = 0.0f;
                    break;
                }
                int i27 = 0;
                i12 = 0;
                i13 = 0;
                int i28 = 0;
                f9 = 0.0f;
                while (i27 < size) {
                    WidgetRun widgetRun = this.widgets.get(i27);
                    if (widgetRun.widget.getVisibility() != i10) {
                        i28++;
                        if (i27 > 0 && i27 >= i23) {
                            i12 += widgetRun.start.margin;
                        }
                        DimensionDependency dimensionDependency = widgetRun.dimension;
                        int i29 = dimensionDependency.value;
                        boolean z10 = widgetRun.dimensionBehavior != ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT;
                        if (z10) {
                            int i30 = this.orientation;
                            if (i30 == 0 && !widgetRun.widget.horizontalRun.dimension.resolved) {
                                return;
                            }
                            if (i30 == 1 && !widgetRun.widget.verticalRun.dimension.resolved) {
                                return;
                            } else {
                                i20 = i29;
                            }
                        } else {
                            i20 = i29;
                            if (widgetRun.matchConstraintsType == 1 && i26 == 0) {
                                i21 = dimensionDependency.wrapValue;
                                i13++;
                            } else {
                                if (dimensionDependency.resolved) {
                                    i21 = i20;
                                }
                                if (z10) {
                                    i12 += i21;
                                } else {
                                    i13++;
                                    f10 = widgetRun.widget.mWeight[this.orientation];
                                    if (f10 >= 0.0f) {
                                        f9 += f10;
                                    }
                                }
                                if (i27 >= i24 && i27 < i9) {
                                    i12 += -widgetRun.end.margin;
                                }
                            }
                            z10 = true;
                            if (z10) {
                                i13++;
                                f10 = widgetRun.widget.mWeight[this.orientation];
                                if (f10 >= 0.0f) {
                                    f9 += f10;
                                }
                            } else {
                                i12 += i21;
                            }
                            if (i27 >= i24) {
                            }
                        }
                        i21 = i20;
                        if (z10) {
                            i13++;
                            f10 = widgetRun.widget.mWeight[this.orientation];
                            if (f10 >= 0.0f) {
                                f9 += f10;
                            }
                        } else {
                            i12 += i21;
                        }
                        if (i27 >= i24) {
                        }
                    }
                    i27++;
                    i10 = 8;
                }
                if (i12 < i22 || i13 == 0) {
                    i11 = i28;
                    break;
                } else {
                    i26++;
                    i10 = 8;
                }
            }
            int i31 = this.start.value;
            if (zIsRtl) {
                i31 = this.end.value;
            }
            if (i12 > i22) {
                i31 = zIsRtl ? i31 + ((int) (((i12 - i22) / 2.0f) + 0.5f)) : i31 - ((int) (((i12 - i22) / 2.0f) + 0.5f));
            }
            if (i13 > 0) {
                float f11 = i22 - i12;
                int i32 = (int) ((f11 / i13) + 0.5f);
                int i33 = 0;
                int i34 = 0;
                while (i33 < size) {
                    WidgetRun widgetRun2 = this.widgets.get(i33);
                    int i35 = i32;
                    int i36 = i12;
                    if (widgetRun2.widget.getVisibility() != 8 && widgetRun2.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT) {
                        DimensionDependency dimensionDependency2 = widgetRun2.dimension;
                        if (dimensionDependency2.resolved) {
                            zIsRtl = zIsRtl;
                            i31 = i31;
                            f11 = f11;
                        } else {
                            int i37 = f9 > 0.0f ? (int) (((widgetRun2.widget.mWeight[this.orientation] * f11) / f9) + 0.5f) : i35;
                            if (this.orientation == 0) {
                                ConstraintWidget constraintWidget = widgetRun2.widget;
                                i19 = constraintWidget.mMatchConstraintMaxWidth;
                                i18 = constraintWidget.mMatchConstraintMinWidth;
                            } else {
                                ConstraintWidget constraintWidget2 = widgetRun2.widget;
                                int i38 = constraintWidget2.mMatchConstraintMaxHeight;
                                i18 = constraintWidget2.mMatchConstraintMinHeight;
                                i19 = i38;
                            }
                            int iMax = Math.max(i18, widgetRun2.matchConstraintsType == 1 ? Math.min(i37, dimensionDependency2.wrapValue) : i37);
                            if (i19 > 0) {
                                iMax = Math.min(i19, iMax);
                            }
                            if (iMax != i37) {
                                i34++;
                                i37 = iMax;
                            }
                            widgetRun2.dimension.resolve(i37);
                        }
                    } else {
                        zIsRtl = zIsRtl;
                        i31 = i31;
                        f11 = f11;
                    }
                    i33++;
                    i32 = i35;
                    i12 = i36;
                    i31 = i31;
                    f11 = f11;
                    zIsRtl = zIsRtl;
                    i11 = i11;
                }
                z9 = zIsRtl;
                i14 = i11;
                i15 = i31;
                int i39 = i12;
                if (i34 > 0) {
                    i13 -= i34;
                    i12 = 0;
                    for (int i40 = 0; i40 < size; i40++) {
                        WidgetRun widgetRun3 = this.widgets.get(i40);
                        if (widgetRun3.widget.getVisibility() != 8) {
                            if (i40 > 0 && i40 >= i23) {
                                i12 += widgetRun3.start.margin;
                            }
                            i12 += widgetRun3.dimension.value;
                            if (i40 < i24 && i40 < i9) {
                                i12 += -widgetRun3.end.margin;
                            }
                        }
                    }
                } else {
                    i12 = i39;
                }
                i17 = 2;
                if (this.chainStyle == 2 && i34 == 0) {
                    i16 = 0;
                    this.chainStyle = 0;
                } else {
                    i16 = 0;
                }
            } else {
                z9 = zIsRtl;
                i14 = i11;
                i15 = i31;
                i16 = 0;
                i17 = 2;
            }
            if (i12 > i22) {
                this.chainStyle = i17;
            }
            if (i14 > 0 && i13 == 0 && i23 == i9) {
                this.chainStyle = i17;
            }
            int i41 = this.chainStyle;
            if (i41 == 1) {
                int i42 = i14;
                int i43 = i42 > 1 ? (i22 - i12) / (i42 - 1) : i42 == 1 ? (i22 - i12) / 2 : i16;
                if (i13 > 0) {
                    i43 = i16;
                }
                int i44 = i15;
                for (int i45 = i16; i45 < size; i45++) {
                    WidgetRun widgetRun4 = this.widgets.get(z9 ? size - (i45 + 1) : i45);
                    if (widgetRun4.widget.getVisibility() == 8) {
                        widgetRun4.start.resolve(i44);
                        widgetRun4.end.resolve(i44);
                    } else {
                        if (i45 > 0) {
                            i44 = z9 ? i44 - i43 : i44 + i43;
                        }
                        if (i45 > 0 && i45 >= i23) {
                            i44 = z9 ? i44 - widgetRun4.start.margin : i44 + widgetRun4.start.margin;
                        }
                        if (z9) {
                            widgetRun4.end.resolve(i44);
                        } else {
                            widgetRun4.start.resolve(i44);
                        }
                        DimensionDependency dimensionDependency3 = widgetRun4.dimension;
                        int i46 = dimensionDependency3.value;
                        if (widgetRun4.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun4.matchConstraintsType == 1) {
                            i46 = dimensionDependency3.wrapValue;
                        }
                        i44 = z9 ? i44 - i46 : i44 + i46;
                        if (z9) {
                            widgetRun4.start.resolve(i44);
                        } else {
                            widgetRun4.end.resolve(i44);
                        }
                        widgetRun4.resolved = true;
                        if (i45 < i24 && i45 < i9) {
                            i44 = z9 ? i44 - (-widgetRun4.end.margin) : i44 + (-widgetRun4.end.margin);
                        }
                    }
                }
                return;
            }
            int i47 = i14;
            if (i41 == 0) {
                int i48 = (i22 - i12) / (i47 + 1);
                if (i13 > 0) {
                    i48 = i16;
                }
                int i49 = i15;
                for (int i50 = i16; i50 < size; i50++) {
                    WidgetRun widgetRun5 = this.widgets.get(z9 ? size - (i50 + 1) : i50);
                    if (widgetRun5.widget.getVisibility() == 8) {
                        widgetRun5.start.resolve(i49);
                        widgetRun5.end.resolve(i49);
                    } else {
                        int i51 = z9 ? i49 - i48 : i49 + i48;
                        if (i50 > 0 && i50 >= i23) {
                            i51 = z9 ? i51 - widgetRun5.start.margin : i51 + widgetRun5.start.margin;
                        }
                        if (z9) {
                            widgetRun5.end.resolve(i51);
                        } else {
                            widgetRun5.start.resolve(i51);
                        }
                        DimensionDependency dimensionDependency4 = widgetRun5.dimension;
                        int iMin = dimensionDependency4.value;
                        if (widgetRun5.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun5.matchConstraintsType == 1) {
                            iMin = Math.min(iMin, dimensionDependency4.wrapValue);
                        }
                        i49 = z9 ? i51 - iMin : i51 + iMin;
                        if (z9) {
                            widgetRun5.start.resolve(i49);
                        } else {
                            widgetRun5.end.resolve(i49);
                        }
                        if (i50 < i24 && i50 < i9) {
                            i49 = z9 ? i49 - (-widgetRun5.end.margin) : i49 + (-widgetRun5.end.margin);
                        }
                    }
                }
                return;
            }
            if (i41 == 2) {
                float horizontalBiasPercent = this.orientation == 0 ? this.widget.getHorizontalBiasPercent() : this.widget.getVerticalBiasPercent();
                if (z9) {
                    horizontalBiasPercent = 1.0f - horizontalBiasPercent;
                }
                int i52 = (int) (((i22 - i12) * horizontalBiasPercent) + 0.5f);
                if (i52 < 0 || i13 > 0) {
                    i52 = i16;
                }
                int i53 = z9 ? i15 - i52 : i15 + i52;
                for (int i54 = i16; i54 < size; i54++) {
                    WidgetRun widgetRun6 = this.widgets.get(z9 ? size - (i54 + 1) : i54);
                    if (widgetRun6.widget.getVisibility() == 8) {
                        widgetRun6.start.resolve(i53);
                        widgetRun6.end.resolve(i53);
                    } else {
                        if (i54 > 0 && i54 >= i23) {
                            i53 = z9 ? i53 - widgetRun6.start.margin : i53 + widgetRun6.start.margin;
                        }
                        if (z9) {
                            widgetRun6.end.resolve(i53);
                        } else {
                            widgetRun6.start.resolve(i53);
                        }
                        DimensionDependency dimensionDependency5 = widgetRun6.dimension;
                        int i55 = dimensionDependency5.value;
                        if (widgetRun6.dimensionBehavior == ConstraintWidget.DimensionBehaviour.MATCH_CONSTRAINT && widgetRun6.matchConstraintsType == 1) {
                            i55 = dimensionDependency5.wrapValue;
                        }
                        i53 = z9 ? i53 - i55 : i53 + i55;
                        if (z9) {
                            widgetRun6.start.resolve(i53);
                        } else {
                            widgetRun6.end.resolve(i53);
                        }
                        if (i54 < i24 && i54 < i9) {
                            i53 = z9 ? i53 - (-widgetRun6.end.margin) : i53 + (-widgetRun6.end.margin);
                        }
                    }
                }
            }
        }
    }
}
