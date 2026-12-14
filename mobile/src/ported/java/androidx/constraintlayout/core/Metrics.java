package androidx.constraintlayout.core;

/** Metrics.java */
public class Metrics {
    public long additionalMeasures;
    public long barrierConnectionResolved;
    public long bfs;
    public long centerConnectionResolved;
    public long chainConnectionResolved;
    public long constraints;
    public long determineGroups;
    public long errors;
    public long extravariables;
    public long fullySolved;
    public long graphOptimizer;
    public long graphSolved;
    public long grouping;
    public long infeasibleDetermineGroups;
    public long iterations;
    public long lastTableSize;
    public long layouts;
    public long linearSolved;
    public long matchConnectionResolved;
    public long maxRows;
    public long maxTableSize;
    public long maxVariables;
    public long measuredMatchWidgets;
    public long measuredWidgets;
    public long measures;
    public long measuresLayoutDuration;
    public long measuresWidgetsDuration;
    public long measuresWrap;
    public long measuresWrapInfeasible;
    public long minimize;
    public long minimizeGoal;
    public long nonresolvedWidgets;
    public long oldresolvedWidgets;
    public long optimize;
    public long pivots;
    public java.util.ArrayList problematicLayouts;
    public long resolutions;
    public long resolvedWidgets;
    public long simpleconstraints;
    public long slackvariables;
    public long tableSizeIncrease;
    public long variables;
    public long widgets;

    public Metrics() {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        this.problematicLayouts = arrayList;
    }

    public void reset() {
        this.measures = 0L;
        this.widgets = 0L;
        this.additionalMeasures = 0L;
        this.resolutions = 0L;
        this.tableSizeIncrease = 0L;
        this.maxTableSize = 0L;
        this.lastTableSize = 0L;
        this.maxVariables = 0L;
        this.maxRows = 0L;
        this.minimize = 0L;
        this.minimizeGoal = 0L;
        this.constraints = 0L;
        this.simpleconstraints = 0L;
        this.optimize = 0L;
        this.iterations = 0L;
        this.pivots = 0L;
        this.bfs = 0L;
        this.variables = 0L;
        this.errors = 0L;
        this.slackvariables = 0L;
        this.extravariables = 0L;
        this.fullySolved = 0L;
        this.graphOptimizer = 0L;
        this.graphSolved = 0L;
        this.resolvedWidgets = 0L;
        this.oldresolvedWidgets = 0L;
        this.nonresolvedWidgets = 0L;
        this.centerConnectionResolved = 0L;
        this.matchConnectionResolved = 0L;
        this.chainConnectionResolved = 0L;
        this.barrierConnectionResolved = 0L;
        java.util.ArrayList arrayList = this.problematicLayouts;
        arrayList.clear();
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("\n*** Metrics ***\nmeasures: ");
        long value = this.measures;
        stringBuilder.append(value);
        stringBuilder.append("\nmeasuresWrap: ");
        long value2 = this.measuresWrap;
        stringBuilder.append(value2);
        stringBuilder.append("\nmeasuresWrapInfeasible: ");
        long value3 = this.measuresWrapInfeasible;
        stringBuilder.append(value3);
        stringBuilder.append("\ndetermineGroups: ");
        long value4 = this.determineGroups;
        stringBuilder.append(value4);
        stringBuilder.append("\ninfeasibleDetermineGroups: ");
        long value5 = this.infeasibleDetermineGroups;
        stringBuilder.append(value5);
        stringBuilder.append("\ngraphOptimizer: ");
        long value6 = this.graphOptimizer;
        stringBuilder.append(value6);
        stringBuilder.append("\nwidgets: ");
        long value7 = this.widgets;
        stringBuilder.append(value7);
        stringBuilder.append("\ngraphSolved: ");
        long value8 = this.graphSolved;
        stringBuilder.append(value8);
        stringBuilder.append("\nlinearSolved: ");
        long value9 = this.linearSolved;
        stringBuilder.append(value9);
        stringBuilder.append("\n");
        return stringBuilder.toString();
    }
}
