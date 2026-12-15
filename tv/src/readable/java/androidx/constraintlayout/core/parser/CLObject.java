package androidx.constraintlayout.core.parser;

import androidx.constraintlayout.core.parser.CLObject$CLObjectIterator;
import java.util.Iterator;

public class CLObject extends CLContainer implements Iterable {
    public CLObject(char[] characters) {
        super(characters);
    }

    public static CLObject allocate(char[] characters) {
        return new CLObject(characters);
    }

    public Iterator iterator() {
        return new CLObject$CLObjectIterator(this, this);
    }

    public String toFormattedJSON() {
        return this.toFormattedJSON(0, 0);
    }

    public String toFormattedJSON(int number, int number2) {
        StringBuilder builder = new StringBuilder(this.getDebugName());
        builder.append("{\n");
        Iterator iterator = super.mElements.iterator();
        boolean flag = true;

        while (iterator.hasNext()) {
            CLElement cLElement = (CLElement)iterator.next();
            if (!flag) {
                builder.append(",\n");
            } else {
                flag = false;
            }

            builder.append(cLElement.toFormattedJSON(CLElement.BASE_INDENT + number, number2 - 1));
        }

        builder.append("\n");
        this.addIndent(builder, number);
        builder.append("}");
        return builder.toString();
    }

    public String toJSON() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.getDebugName());
        builder.append("{ ");
        StringBuilder builder2 = new StringBuilder(builder.toString());
        Iterator iterator = super.mElements.iterator();
        boolean flag = true;

        while (iterator.hasNext()) {
            CLElement cLElement = (CLElement)iterator.next();
            if (!flag) {
                builder2.append(", ");
            } else {
                flag = false;
            }

            builder2.append(cLElement.toJSON());
        }

        builder2.append(" }");
        return builder2.toString();
    }
}
