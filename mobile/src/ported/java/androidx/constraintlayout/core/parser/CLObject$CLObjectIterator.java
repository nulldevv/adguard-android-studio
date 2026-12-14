package androidx.constraintlayout.core.parser;

/** CLObject.java */
class CLObject$CLObjectIterator implements java.util.Iterator {
    int index;
    androidx.constraintlayout.core.parser.CLObject myObject;
    final androidx.constraintlayout.core.parser.CLObject this$0;

    public CLObject$CLObjectIterator(androidx.constraintlayout.core.parser.CLObject cLObject, androidx.constraintlayout.core.parser.CLObject cLObject2) {
        this.this$0 = cLObject;
        this.index = 0;
        this.myObject = cLObject2;
    }

    public boolean hasNext() {
        int value = this.index;
        androidx.constraintlayout.core.parser.CLObject cLObject = this.myObject;
        int value2 = ((androidx.constraintlayout.core.parser.CLContainer) cLObject).size();
        if (value >= value2) {
            return false;
        }
        return true;
    }

    public Object next() {
        androidx.constraintlayout.core.parser.CLObject cLObject = this.myObject;
        java.util.ArrayList arrayList = ((androidx.constraintlayout.core.parser.CLContainer) cLObject).mElements;
        int value = this.index;
        Object object = arrayList.get(value);
        androidx.constraintlayout.core.parser.CLKey cLKey = (androidx.constraintlayout.core.parser.CLKey) object;
        int value2 = this.index;
        int value3 = (value2 + 1);
        this.index = value3;
        return cLKey;
    }
}
