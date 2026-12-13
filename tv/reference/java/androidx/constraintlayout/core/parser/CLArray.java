package androidx.constraintlayout.core.parser;

/* JADX INFO: loaded from: classes.dex */
public class CLArray extends CLContainer {
    public CLArray(char[] cArr) {
        super(cArr);
    }

    public static CLElement allocate(char[] cArr) {
        return new CLArray(cArr);
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toFormattedJSON(int i9, int i10) {
        StringBuilder sb = new StringBuilder();
        String json = toJSON();
        if (i10 > 0 || json.length() + i9 >= CLElement.MAX_LINE) {
            sb.append("[\n");
            boolean z9 = true;
            for (CLElement cLElement : this.mElements) {
                if (z9) {
                    z9 = false;
                } else {
                    sb.append(",\n");
                }
                addIndent(sb, CLElement.BASE_INDENT + i9);
                sb.append(cLElement.toFormattedJSON(CLElement.BASE_INDENT + i9, i10 - 1));
            }
            sb.append("\n");
            addIndent(sb, i9);
            sb.append("]");
        } else {
            sb.append(json);
        }
        return sb.toString();
    }

    @Override // androidx.constraintlayout.core.parser.CLElement
    public String toJSON() {
        StringBuilder sb = new StringBuilder(getDebugName() + "[");
        boolean z9 = true;
        for (int i9 = 0; i9 < this.mElements.size(); i9++) {
            if (z9) {
                z9 = false;
            } else {
                sb.append(", ");
            }
            sb.append(this.mElements.get(i9).toJSON());
        }
        return ((Object) sb) + "]";
    }
}
