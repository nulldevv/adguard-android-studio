package androidx.constraintlayout.core.parser;

import java.util.Iterator;

public class CLArray extends CLContainer {
    public CLArray(char[] characters) {
        super(characters);
    }

    public static CLElement allocate(char[] characters) {
        return new CLArray(characters);
    }

    public String toFormattedJSON(int number, int number2) {
        StringBuilder builder = new StringBuilder();
        String text = this.toJSON();
        if (number2 <= 0 && text.length() + number < CLElement.MAX_LINE) {
            builder.append(text);
        } else {
            builder.append("[\n");
            Iterator iterator = super.mElements.iterator();
            boolean flag = true;

            while (iterator.hasNext()) {
                CLElement cLElement = (CLElement)iterator.next();
                if (!flag) {
                    builder.append(",\n");
                } else {
                    flag = false;
                }

                this.addIndent(builder, CLElement.BASE_INDENT + number);
                builder.append(cLElement.toFormattedJSON(CLElement.BASE_INDENT + number, number2 - 1));
            }

            builder.append("\n");
            this.addIndent(builder, number);
            builder.append("]");
        }

        return builder.toString();
    }

    public String toJSON() {
        StringBuilder builder = new StringBuilder();
        builder.append(this.getDebugName());
        builder.append("[");
        StringBuilder builder2 = new StringBuilder(builder.toString());
        boolean flag = true;

        for (int index = 0; index < super.mElements.size(); index++) {
            if (!flag) {
                builder2.append(", ");
            } else {
                flag = false;
            }

            builder2.append(((CLElement)super.mElements.get(index)).toJSON());
        }

        builder = new StringBuilder();
        builder.append((Object)builder2);
        builder.append("]");
        return builder.toString();
    }
}
