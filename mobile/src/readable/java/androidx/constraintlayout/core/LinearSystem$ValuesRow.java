package androidx.constraintlayout.core;

/** LinearSystem.java */
class LinearSystem$ValuesRow extends ArrayRow {
    final LinearSystem this$0;

    public LinearSystem$ValuesRow(LinearSystem this$0, Cache cache) {
        this.this$0 = this$0;
        super.variables = new SolverVariableValues(this, cache);
    }
}
