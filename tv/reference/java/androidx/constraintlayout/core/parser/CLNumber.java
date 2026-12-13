package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLNumber extends CLElement {
    float value;

    public CLNumber(char[] cArr) {
        super(cArr);
        this.value = Float.NaN;
    }

    public static CLElement allocate(char[] cArr) {
        return new CLNumber(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public float getFloat() {
        if (Float.isNaN(this.value)) {
            this.value = Float.parseFloat(content());
        }
        return this.value;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public int getInt() {
        if (Float.isNaN(this.value)) {
            this.value = Integer.parseInt(content());
        }
        return (int) this.value;
    }

    public boolean isInt() {
        float f9 = getFloat();
        return ((float) ((int) f9)) == f9;
    }

    public void putValue(float f9) {
        this.value = f9;
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i9, int i10) {
        StringBuilder sb = new StringBuilder();
        addIndent(sb, i9);
        float f9 = getFloat();
        int i11 = (int) f9;
        if (i11 == f9) {
            sb.append(i11);
        } else {
            sb.append(f9);
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        float f9 = getFloat();
        int i9 = (int) f9;
        if (i9 == f9) {
            return "" + i9;
        }
        return "" + f9;
    }

    public CLNumber(float f9) {
        super(null);
        this.value = f9;
    }
}
