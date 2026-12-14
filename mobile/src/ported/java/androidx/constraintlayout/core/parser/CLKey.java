package androidx.constraintlayout.core.parser;

/** CLKey.java */
public class CLKey extends androidx.constraintlayout.core.parser.CLContainer {
    private static java.util.ArrayList sections;

    static {
        java.util.ArrayList arrayList = new java.util.ArrayList();
        sections = arrayList;
        arrayList.add((Object) "ConstraintSets");
        java.util.ArrayList arrayList2 = androidx.constraintlayout.core.parser.CLKey.sections;
        arrayList2.add((Object) "Variables");
        java.util.ArrayList arrayList3 = androidx.constraintlayout.core.parser.CLKey.sections;
        arrayList3.add((Object) "Generate");
        java.util.ArrayList arrayList4 = androidx.constraintlayout.core.parser.CLKey.sections;
        arrayList4.add((Object) "Transitions");
        java.util.ArrayList arrayList5 = androidx.constraintlayout.core.parser.CLKey.sections;
        arrayList5.add((Object) "KeyFrames");
        java.util.ArrayList arrayList6 = androidx.constraintlayout.core.parser.CLKey.sections;
        arrayList6.add((Object) "KeyAttributes");
        java.util.ArrayList arrayList7 = androidx.constraintlayout.core.parser.CLKey.sections;
        arrayList7.add((Object) "KeyPositions");
        java.util.ArrayList arrayList8 = androidx.constraintlayout.core.parser.CLKey.sections;
        arrayList8.add((Object) "KeyCycles");
    }

    public CLKey(char[] array) {
        super(array);
    }

    public static androidx.constraintlayout.core.parser.CLElement allocate(String text, androidx.constraintlayout.core.parser.CLElement cLElement) {
        char[] array = text.toCharArray();
        androidx.constraintlayout.core.parser.CLKey cLKey = new androidx.constraintlayout.core.parser.CLKey(array);
        ((androidx.constraintlayout.core.parser.CLElement) cLKey).setStart(0L);
        int value = text.length();
        int value2 = (value + -1);
        long value3 = (long) value2;
        ((androidx.constraintlayout.core.parser.CLElement) cLKey).setEnd(value3);
        cLKey.set(cLElement);
        return cLKey;
    }

    public static androidx.constraintlayout.core.parser.CLElement allocate(char[] array) {
        androidx.constraintlayout.core.parser.CLKey cLKey = new androidx.constraintlayout.core.parser.CLKey(array);
        return cLKey;
    }

    public String getName() {
        return this.content();
    }

    public androidx.constraintlayout.core.parser.CLElement getValue() {
        java.util.ArrayList arrayList = this.mElements;
        int value = arrayList.size();
        if (value <= 0) {
            return null;
        }
        java.util.ArrayList arrayList2 = this.mElements;
        Object object = arrayList2.get(0);
        return (androidx.constraintlayout.core.parser.CLElement) object;
    }

    public void set(androidx.constraintlayout.core.parser.CLElement cLElement) {
        java.util.ArrayList arrayList = this.mElements;
        int value = arrayList.size();
        if (value <= 0) {
            java.util.ArrayList arrayList2 = this.mElements;
            arrayList2.add((Object) cLElement);
            return;
        }
        java.util.ArrayList arrayList3 = this.mElements;
        arrayList3.set(0, (Object) cLElement);
    }

    public String toFormattedJSON(int value, int value2) {
        String text = this.getDebugName();
        StringBuilder stringBuilder = new StringBuilder(text);
        this.addIndent(stringBuilder, value);
        String text2 = this.content();
        java.util.ArrayList arrayList = this.mElements;
        int value3 = arrayList.size();
        if (value3 <= 0) {
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append(text2);
            stringBuilder2.append(": <> ");
            return stringBuilder2.toString();
        }
        stringBuilder.append(text2);
        stringBuilder.append(": ");
        java.util.ArrayList arrayList2 = androidx.constraintlayout.core.parser.CLKey.sections;
        boolean flag = arrayList2.contains((Object) text2);
        if (!flag) {
            if (value2 <= 0) {
                java.util.ArrayList arrayList3 = this.mElements;
                Object object = arrayList3.get(0);
                androidx.constraintlayout.core.parser.CLElement cLElement = (androidx.constraintlayout.core.parser.CLElement) object;
                String text3 = cLElement.toJSON();
                int value4 = text3.length();
                int value5 = (value4 + value);
                int value6 = androidx.constraintlayout.core.parser.CLElement.MAX_LINE;
                if (value5 >= value6) {
                    java.util.ArrayList arrayList4 = this.mElements;
                    Object object2 = arrayList4.get(0);
                    androidx.constraintlayout.core.parser.CLElement cLElement2 = (androidx.constraintlayout.core.parser.CLElement) object2;
                    int value7 = (value2 + -1);
                    String text4 = cLElement2.toFormattedJSON(value, value7);
                    stringBuilder.append(text4);
                    return stringBuilder.toString();
                }
                stringBuilder.append(text3);
                return stringBuilder.toString();
            }
            java.util.ArrayList arrayList5 = this.mElements;
            Object object3 = arrayList5.get(0);
            androidx.constraintlayout.core.parser.CLElement cLElement3 = (androidx.constraintlayout.core.parser.CLElement) object3;
            int value8 = (value2 + -1);
            String text5 = cLElement3.toFormattedJSON(value, value8);
            stringBuilder.append(text5);
            return stringBuilder.toString();
        }
        if (3 <= 0) {
            java.util.ArrayList arrayList6 = this.mElements;
            Object object4 = arrayList6.get(0);
            androidx.constraintlayout.core.parser.CLElement cLElement4 = (androidx.constraintlayout.core.parser.CLElement) object4;
            String text6 = cLElement4.toJSON();
            int value9 = text6.length();
            int value10 = (value9 + value);
            int value11 = androidx.constraintlayout.core.parser.CLElement.MAX_LINE;
            if (value10 >= value11) {
                java.util.ArrayList arrayList7 = this.mElements;
                Object object5 = arrayList7.get(0);
                androidx.constraintlayout.core.parser.CLElement cLElement5 = (androidx.constraintlayout.core.parser.CLElement) object5;
                int value12 = (3 + -1);
                String text7 = cLElement5.toFormattedJSON(value, value12);
                stringBuilder.append(text7);
                return stringBuilder.toString();
            }
            stringBuilder.append(text6);
            return stringBuilder.toString();
        }
        java.util.ArrayList arrayList8 = this.mElements;
        Object object6 = arrayList8.get(0);
        androidx.constraintlayout.core.parser.CLElement cLElement6 = (androidx.constraintlayout.core.parser.CLElement) object6;
        int value13 = (3 + -1);
        String text8 = cLElement6.toFormattedJSON(value, value13);
        stringBuilder.append(text8);
        return stringBuilder.toString();
    }

    public String toJSON() {
        java.util.ArrayList arrayList = this.mElements;
        int value = arrayList.size();
        if (value <= 0) {
            StringBuilder stringBuilder = new StringBuilder();
            String text = this.getDebugName();
            stringBuilder.append(text);
            String text2 = this.content();
            stringBuilder.append(text2);
            stringBuilder.append(": <> ");
            return stringBuilder.toString();
        }
        StringBuilder stringBuilder2 = new StringBuilder();
        String text3 = this.getDebugName();
        stringBuilder2.append(text3);
        String text4 = this.content();
        stringBuilder2.append(text4);
        stringBuilder2.append(": ");
        java.util.ArrayList arrayList2 = this.mElements;
        Object object = arrayList2.get(0);
        androidx.constraintlayout.core.parser.CLElement cLElement = (androidx.constraintlayout.core.parser.CLElement) object;
        String text5 = cLElement.toJSON();
        stringBuilder2.append(text5);
        return stringBuilder2.toString();
    }
}
