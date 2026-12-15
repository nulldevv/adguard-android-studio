package androidx.collection;

public class SparseArrayCompat implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage = false;
    private int[] mKeys;
    private int mSize;
    private Object[] mValues;

    public SparseArrayCompat() {
        this(10);
    }

    public SparseArrayCompat(int number) {
        if (number == 0) {
            this.mKeys = ContainerHelpers.EMPTY_INTS;
            this.mValues = ContainerHelpers.EMPTY_OBJECTS;
        } else {
            number = ContainerHelpers.idealIntArraySize(number);
            this.mKeys = new int[number];
            this.mValues = new Object[number];
        }
    }

    private void gc() {
        int mSize = this.mSize;
        int[] mKeys = this.mKeys;
        Object[] mValues = this.mValues;
        int number = 0;
        int number2 = 0;

        while (number < mSize) {
            Object value = mValues[number];
            int number3 = number2;
            if (value != DELETED) {
                if (number != number2) {
                    mKeys[number2] = mKeys[number];
                    mValues[number2] = value;
                    mValues[number] = null;
                }

                number3 = number2 + 1;
            }

            number++;
            number2 = number3;
        }

        this.mGarbage = false;
        this.mSize = number2;
    }

    public void append(int number, Object value) {
        int mSize = this.mSize;
        if (mSize != 0 && number <= this.mKeys[mSize - 1]) {
            this.put(number, value);
        } else {
            if (this.mGarbage && mSize >= this.mKeys.length) {
                this.gc();
            }

            mSize = this.mSize;
            if (mSize >= this.mKeys.length) {
                int number2 = ContainerHelpers.idealIntArraySize(mSize + 1);
                int[] indices = new int[number2];
                Object[] items = new Object[number2];
                int[] mKeys = this.mKeys;
                System.arraycopy(mKeys, 0, indices, 0, mKeys.length);
                Object[] mValues = this.mValues;
                System.arraycopy(mValues, 0, items, 0, mValues.length);
                this.mKeys = indices;
                this.mValues = items;
            }

            this.mKeys[mSize] = number;
            this.mValues[mSize] = value;
            this.mSize = mSize + 1;
        }
    }

    public void clear() {
        int mSize = this.mSize;
        Object[] mValues = this.mValues;

        for (int index = 0; index < mSize; index++) {
            mValues[index] = null;
        }

        this.mSize = 0;
        this.mGarbage = false;
    }

    public SparseArrayCompat clone() {
        try {
            SparseArrayCompat sparseArrayCompat = (SparseArrayCompat)super.clone();
            sparseArrayCompat.mKeys = (int[])this.mKeys.clone();
            sparseArrayCompat.mValues = (Object[])this.mValues.clone();
            return sparseArrayCompat;
        } catch (CloneNotSupportedException cloneNotSupportedException) {
            throw new AssertionError(cloneNotSupportedException);
        }
    }

    public boolean containsKey(int number) {
        boolean flag = this.indexOfKey(number) >= 0;

        return flag;
    }

    public boolean containsValue(Object value) {
        boolean flag = this.indexOfValue(value) >= 0;

        return flag;
    }

    public void delete(int number) {
        this.remove(number);
    }

    public Object get(int number) {
        return this.get(number, null);
    }

    public Object get(int number, Object value) {
        number = ContainerHelpers.binarySearch(this.mKeys, this.mSize, number);
        if (number >= 0) {
            Object value2 = this.mValues[number];
            if (value2 != DELETED) {
                return value2;
            }
        }

        return value;
    }

    public int indexOfKey(int number) {
        if (this.mGarbage) {
            this.gc();
        }

        return ContainerHelpers.binarySearch(this.mKeys, this.mSize, number);
    }

    public int indexOfValue(Object value) {
        if (this.mGarbage) {
            this.gc();
        }

        for (int index = 0; index < this.mSize; index++) {
            if (this.mValues[index] == value) {
                return index;
            }
        }

        return -1;
    }

    public boolean isEmpty() {
        boolean flag = this.size() == 0;

        return flag;
    }

    public int keyAt(int number) {
        if (this.mGarbage) {
            this.gc();
        }

        return this.mKeys[number];
    }

    public void put(int number, Object value) {
        int number2 = ContainerHelpers.binarySearch(this.mKeys, this.mSize, number);
        if (number2 >= 0) {
            this.mValues[number2] = value;
        } else {
            int mSize = ~number2;
            int mSize2 = this.mSize;
            if (mSize < mSize2) {
                Object[] mValues = this.mValues;
                if (mValues[mSize] == DELETED) {
                    this.mKeys[mSize] = number;
                    mValues[mSize] = value;
                    return;
                }
            }

            number2 = mSize;
            if (this.mGarbage) {
                number2 = mSize;
                if (mSize2 >= this.mKeys.length) {
                    this.gc();
                    number2 = ~ContainerHelpers.binarySearch(this.mKeys, this.mSize, number);
                }
            }

            mSize = this.mSize;
            if (mSize >= this.mKeys.length) {
                mSize = ContainerHelpers.idealIntArraySize(mSize + 1);
                int[] indices = new int[mSize];
                Object[] items = new Object[mSize];
                int[] mKeys = this.mKeys;
                System.arraycopy(mKeys, 0, indices, 0, mKeys.length);
                Object[] mValues2 = this.mValues;
                System.arraycopy(mValues2, 0, items, 0, mValues2.length);
                this.mKeys = indices;
                this.mValues = items;
            }

            mSize = this.mSize;
            if (mSize - number2 != 0) {
                int[] mKeys2 = this.mKeys;
                mSize2 = number2 + 1;
                System.arraycopy(mKeys2, number2, mKeys2, mSize2, mSize - number2);
                Object[] mValues3 = this.mValues;
                System.arraycopy(mValues3, number2, mValues3, mSize2, this.mSize - number2);
            }

            this.mKeys[number2] = number;
            this.mValues[number2] = value;
            this.mSize++;
        }
    }

    public void putAll(SparseArrayCompat sparseArrayCompat) {
        int number = sparseArrayCompat.size();

        for (int index = 0; index < number; index++) {
            this.put(sparseArrayCompat.keyAt(index), sparseArrayCompat.valueAt(index));
        }
    }

    public Object putIfAbsent(int number, Object value) {
        Object value2 = this.get(number);
        if (value2 == null) {
            this.put(number, value);
        }

        return value2;
    }

    public void remove(int number) {
        number = ContainerHelpers.binarySearch(this.mKeys, this.mSize, number);
        if (number >= 0) {
            Object[] mValues = this.mValues;
            Object value = mValues[number];
            Object value2 = DELETED;
            if (value != value2) {
                mValues[number] = value2;
                this.mGarbage = true;
            }
        }
    }

    public boolean remove(int number, Object value) {
        number = this.indexOfKey(number);
        if (number >= 0) {
            Object value2 = this.valueAt(number);
            if (value == value2 || value != null && value.equals(value2)) {
                this.removeAt(number);
                return true;
            }
        }

        return false;
    }

    public void removeAt(int number) {
        Object[] mValues = this.mValues;
        Object value = mValues[number];
        Object value2 = DELETED;
        if (value != value2) {
            mValues[number] = value2;
            this.mGarbage = true;
        }
    }

    public void removeAtRange(int number, int number2) {
        for (int index = Math.min(this.mSize, number2 + number); number < index; number++) {
            this.removeAt(number);
        }
    }

    public Object replace(int number, Object value) {
        number = this.indexOfKey(number);
        if (number >= 0) {
            Object[] mValues = this.mValues;
            Object value2 = mValues[number];
            mValues[number] = value;
            return value2;
        } else {
            return null;
        }
    }

    public boolean replace(int number, Object value, Object value2) {
        number = this.indexOfKey(number);
        if (number >= 0) {
            Object value3 = this.mValues[number];
            if (value3 == value || value != null && value.equals(value3)) {
                this.mValues[number] = value2;
                return true;
            }
        }

        return false;
    }

    public void setValueAt(int number, Object value) {
        if (this.mGarbage) {
            this.gc();
        }

        this.mValues[number] = value;
    }

    public int size() {
        if (this.mGarbage) {
            this.gc();
        }

        return this.mSize;
    }

    public String toString() {
        if (this.size() <= 0) {
            return "{}";
        } else {
            StringBuilder builder = new StringBuilder(this.mSize * 28);
            builder.append('{');

            for (int index = 0; index < this.mSize; index++) {
                if (index > 0) {
                    builder.append(", ");
                }

                builder.append(this.keyAt(index));
                builder.append('=');
                Object value = this.valueAt(index);
                if (value != this) {
                    builder.append(value);
                } else {
                    builder.append("(this Map)");
                }
            }

            builder.append('}');
            return builder.toString();
        }
    }

    public Object valueAt(int number) {
        if (this.mGarbage) {
            this.gc();
        }

        return this.mValues[number];
    }
}
