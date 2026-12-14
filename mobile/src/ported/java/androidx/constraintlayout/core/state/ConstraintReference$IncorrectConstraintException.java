package androidx.constraintlayout.core.state;

/** ConstraintReference.java */
class ConstraintReference$IncorrectConstraintException extends Exception {
    private final java.util.ArrayList mErrors;

    public ConstraintReference$IncorrectConstraintException(java.util.ArrayList arrayList) {
        super();
        this.mErrors = arrayList;
    }

    public java.util.ArrayList getErrors() {
        return this.mErrors;
    }

    public String toString() {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append("IncorrectConstraintException: ");
        java.util.ArrayList arrayList = this.mErrors;
        String text = arrayList.toString();
        stringBuilder.append(text);
        return stringBuilder.toString();
    }
}
