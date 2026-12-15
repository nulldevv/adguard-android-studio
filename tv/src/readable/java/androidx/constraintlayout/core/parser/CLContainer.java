package androidx.constraintlayout.core.parser;

import java.io.PrintStream;
import java.util.ArrayList;

public class CLContainer extends CLElement {
    ArrayList mElements = new ArrayList();

    public CLContainer(char[] characters) {
        super(characters);
    }

    public static CLElement allocate(char[] characters) {
        return new CLContainer(characters);
    }

    public void add(CLElement cLElement) {
        this.mElements.add(cLElement);
        if (CLParser.DEBUG) {
            PrintStream printStream = System.out;
            StringBuilder builder = new StringBuilder();
            builder.append("added element ");
            builder.append(cLElement);
            builder.append(" to ");
            builder.append(this);
            printStream.println(builder.toString());
        }
    }

    public CLElement get(int number) throws androidx.constraintlayout.core.parser.CLParsingException {
        if (number >= 0 && number < this.mElements.size()) {
            return (CLElement)this.mElements.get(number);
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no element at index ");
            builder.append(number);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public CLElement get(String text) throws androidx.constraintlayout.core.parser.CLParsingException {
        for (Object elementOfvar3 : this.mElements) {
            CLKey cLKey = (CLKey) elementOfvar3;
            if (cLKey.content().equals(text)) {
                return cLKey.getValue();
            }
        }

        StringBuilder builder = new StringBuilder();
        builder.append("no element for key <");
        builder.append(text);
        builder.append(">");
        throw new CLParsingException(builder.toString(), this);
    }

    public CLArray getArray(int number) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(number);
        if (cLElement instanceof CLArray) {
            return (CLArray)cLElement;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no array at index ");
            builder.append(number);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public CLArray getArray(String text) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(text);
        if (cLElement instanceof CLArray) {
            return (CLArray)cLElement;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no array found for key <");
            builder.append(text);
            builder.append(">, found [");
            builder.append(cLElement.getStrClass());
            builder.append("] : ");
            builder.append(cLElement);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public CLArray getArrayOrNull(String text) {
        CLElement orNull = this.getOrNull(text);
        return orNull instanceof CLArray ? (CLArray)orNull : null;
    }

    public boolean getBoolean(int number) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(number);
        if (cLElement instanceof CLToken) {
            return ((CLToken)cLElement).getBoolean();
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no boolean at index ");
            builder.append(number);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public boolean getBoolean(String text) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(text);
        if (cLElement instanceof CLToken) {
            return ((CLToken)cLElement).getBoolean();
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no boolean found for key <");
            builder.append(text);
            builder.append(">, found [");
            builder.append(cLElement.getStrClass());
            builder.append("] : ");
            builder.append(cLElement);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public float getFloat(int number) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(number);
        if (cLElement != null) {
            return cLElement.getFloat();
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no float at index ");
            builder.append(number);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public float getFloat(String text) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(text);
        if (cLElement != null) {
            return cLElement.getFloat();
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no float found for key <");
            builder.append(text);
            builder.append(">, found [");
            builder.append(cLElement.getStrClass());
            builder.append("] : ");
            builder.append(cLElement);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public float getFloatOrNaN(String text) {
        CLElement orNull = this.getOrNull(text);
        return orNull instanceof CLNumber ? orNull.getFloat() : Float.NaN;
    }

    public int getInt(int number) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(number);
        if (cLElement != null) {
            return cLElement.getInt();
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no int at index ");
            builder.append(number);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public int getInt(String text) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(text);
        if (cLElement != null) {
            return cLElement.getInt();
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no int found for key <");
            builder.append(text);
            builder.append(">, found [");
            builder.append(cLElement.getStrClass());
            builder.append("] : ");
            builder.append(cLElement);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public CLObject getObject(int number) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(number);
        if (cLElement instanceof CLObject) {
            return (CLObject)cLElement;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no object at index ");
            builder.append(number);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public CLObject getObject(String text) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(text);
        if (cLElement instanceof CLObject) {
            return (CLObject)cLElement;
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no object found for key <");
            builder.append(text);
            builder.append(">, found [");
            builder.append(cLElement.getStrClass());
            builder.append("] : ");
            builder.append(cLElement);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public CLObject getObjectOrNull(String text) {
        CLElement orNull = this.getOrNull(text);
        return orNull instanceof CLObject ? (CLObject)orNull : null;
    }

    public CLElement getOrNull(int number) {
        return number >= 0 && number < this.mElements.size() ? (CLElement)this.mElements.get(number) : null;
    }

    public CLElement getOrNull(String text) {
        for (Object elementOfvar3 : this.mElements) {
            CLKey cLKey = (CLKey) elementOfvar3;
            if (cLKey.content().equals(text)) {
                return cLKey.getValue();
            }
        }

        return null;
    }

    public String getString(int number) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(number);
        if (cLElement instanceof CLString) {
            return cLElement.content();
        } else {
            StringBuilder builder = new StringBuilder();
            builder.append("no string at index ");
            builder.append(number);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public String getString(String text) throws androidx.constraintlayout.core.parser.CLParsingException {
        CLElement cLElement = this.get(text);
        if (cLElement instanceof CLString) {
            return cLElement.content();
        } else {
            String strClass;
            if (cLElement != null) {
                strClass = cLElement.getStrClass();
            } else {
                strClass = null;
            }

            StringBuilder builder = new StringBuilder();
            builder.append("no string found for key <");
            builder.append(text);
            builder.append(">, found [");
            builder.append(strClass);
            builder.append("] : ");
            builder.append(cLElement);
            throw new CLParsingException(builder.toString(), this);
        }
    }

    public String getStringOrNull(int number) {
        CLElement orNull = this.getOrNull(number);
        return orNull instanceof CLString ? orNull.content() : null;
    }

    public String getStringOrNull(String text) {
        CLElement orNull = this.getOrNull(text);
        return orNull instanceof CLString ? orNull.content() : null;
    }

    public boolean has(String text) {
        for (Object elementOfvar2 : this.mElements) {
            CLElement cLElement = (CLElement) elementOfvar2;
            if (cLElement instanceof CLKey && ((CLKey)cLElement).content().equals(text)) {
                return true;
            }
        }

        return false;
    }

    public ArrayList names() {
        ArrayList arrayList = new ArrayList();

        for (Object elementOfvar2 : this.mElements) {
            CLElement cLElement = (CLElement) elementOfvar2;
            if (cLElement instanceof CLKey) {
                arrayList.add(((CLKey)cLElement).content());
            }
        }

        return arrayList;
    }

    public void put(String text, CLElement cLElement) {
        for (Object elementOfvar4 : this.mElements) {
            CLKey cLKey = (CLKey) elementOfvar4;
            if (cLKey.content().equals(text)) {
                cLKey.set(cLElement);
                return;
            }
        }

        CLKey cLKey2 = (CLKey)CLKey.allocate(text, cLElement);
        this.mElements.add(cLKey2);
    }

    public void putNumber(String text, float amount) {
        this.put(text, new CLNumber(amount));
    }

    public void remove(String text) {
        ArrayList arrayList = new ArrayList();

        for (Object elementOfvar3 : this.mElements) {
            CLElement cLElement = (CLElement) elementOfvar3;
            if (((CLKey)cLElement).content().equals(text)) {
                arrayList.add(cLElement);
            }
        }

        for (Object elementOfvar5 : arrayList) {
            CLElement cLElement2 = (CLElement) elementOfvar5;
            this.mElements.remove(cLElement2);
        }
    }

    public int size() {
        return this.mElements.size();
    }

    public String toString() {
        StringBuilder builder = new StringBuilder();

        for (Object elementOfvar2 : this.mElements) {
            CLElement cLElement = (CLElement) elementOfvar2;
            if (builder.length() > 0) {
                builder.append("; ");
            }

            builder.append(cLElement);
        }

        StringBuilder builder2 = new StringBuilder();
        builder2.append(super.toString());
        builder2.append(" = <");
        builder2.append((Object)builder);
        builder2.append(" >");
        return builder2.toString();
    }
}
