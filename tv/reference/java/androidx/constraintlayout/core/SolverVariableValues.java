package androidx.constraintlayout.core;

import java.util.Arrays;

/* JADX INFO: loaded from: classes.dex */
public class SolverVariableValues implements ArrayRow.ArrayRowVariables {
    private static final boolean DEBUG = false;
    private static final boolean HASH = true;
    private static float epsilon = 0.001f;
    protected final Cache mCache;
    private final ArrayRow mRow;
    private final int NONE = -1;
    private int SIZE = 16;
    private int HASH_SIZE = 16;
    int[] keys = new int[16];
    int[] nextKeys = new int[16];
    int[] variables = new int[16];
    float[] values = new float[16];
    int[] previous = new int[16];
    int[] next = new int[16];
    int mCount = 0;
    int head = -1;

    public SolverVariableValues(ArrayRow arrayRow, Cache cache) {
        this.mRow = arrayRow;
        this.mCache = cache;
        clear();
    }

    private void addToHashMap(SolverVariable solverVariable, int i9) {
        int[] iArr;
        int i10 = solverVariable.f7370id % this.HASH_SIZE;
        int[] iArr2 = this.keys;
        int i11 = iArr2[i10];
        if (i11 == -1) {
            iArr2[i10] = i9;
        } else {
            while (true) {
                iArr = this.nextKeys;
                int i12 = iArr[i11];
                if (i12 == -1) {
                    break;
                } else {
                    i11 = i12;
                }
            }
            iArr[i11] = i9;
        }
        this.nextKeys[i9] = -1;
    }

    private void addVariable(int i9, SolverVariable solverVariable, float f9) {
        this.variables[i9] = solverVariable.f7370id;
        this.values[i9] = f9;
        this.previous[i9] = -1;
        this.next[i9] = -1;
        solverVariable.addToRow(this.mRow);
        solverVariable.usageInRowCount++;
        this.mCount++;
    }

    private void displayHash() {
        for (int i9 = 0; i9 < this.HASH_SIZE; i9++) {
            if (this.keys[i9] != -1) {
                String str = hashCode() + " hash [" + i9 + "] => ";
                int i10 = this.keys[i9];
                boolean z9 = false;
                while (!z9) {
                    str = str + " " + this.variables[i10];
                    int i11 = this.nextKeys[i10];
                    if (i11 != -1) {
                        i10 = i11;
                    } else {
                        z9 = true;
                    }
                }
                System.out.println(str);
            }
        }
    }

    private int findEmptySlot() {
        for (int i9 = 0; i9 < this.SIZE; i9++) {
            if (this.variables[i9] == -1) {
                return i9;
            }
        }
        return -1;
    }

    private void increaseSize() {
        int i9 = this.SIZE * 2;
        this.variables = Arrays.copyOf(this.variables, i9);
        this.values = Arrays.copyOf(this.values, i9);
        this.previous = Arrays.copyOf(this.previous, i9);
        this.next = Arrays.copyOf(this.next, i9);
        this.nextKeys = Arrays.copyOf(this.nextKeys, i9);
        for (int i10 = this.SIZE; i10 < i9; i10++) {
            this.variables[i10] = -1;
            this.nextKeys[i10] = -1;
        }
        this.SIZE = i9;
    }

    private void insertVariable(int i9, SolverVariable solverVariable, float f9) {
        int iFindEmptySlot = findEmptySlot();
        addVariable(iFindEmptySlot, solverVariable, f9);
        if (i9 != -1) {
            this.previous[iFindEmptySlot] = i9;
            int[] iArr = this.next;
            iArr[iFindEmptySlot] = iArr[i9];
            iArr[i9] = iFindEmptySlot;
        } else {
            this.previous[iFindEmptySlot] = -1;
            if (this.mCount > 0) {
                this.next[iFindEmptySlot] = this.head;
                this.head = iFindEmptySlot;
            } else {
                this.next[iFindEmptySlot] = -1;
            }
        }
        int i10 = this.next[iFindEmptySlot];
        if (i10 != -1) {
            this.previous[i10] = iFindEmptySlot;
        }
        addToHashMap(solverVariable, iFindEmptySlot);
    }

    private void removeFromHashMap(SolverVariable solverVariable) {
        int[] iArr;
        int i9;
        int i10 = solverVariable.f7370id;
        int i11 = i10 % this.HASH_SIZE;
        int[] iArr2 = this.keys;
        int i12 = iArr2[i11];
        if (i12 == -1) {
            return;
        }
        if (this.variables[i12] == i10) {
            int[] iArr3 = this.nextKeys;
            iArr2[i11] = iArr3[i12];
            iArr3[i12] = -1;
            return;
        }
        while (true) {
            iArr = this.nextKeys;
            i9 = iArr[i12];
            if (i9 == -1 || this.variables[i9] == i10) {
                break;
            } else {
                i12 = i9;
            }
        }
        if (i9 == -1 || this.variables[i9] != i10) {
            return;
        }
        iArr[i12] = iArr[i9];
        iArr[i9] = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void add(SolverVariable solverVariable, float f9, boolean z9) {
        float f10 = epsilon;
        if (f9 <= (-f10) || f9 >= f10) {
            int iIndexOf = indexOf(solverVariable);
            if (iIndexOf == -1) {
                put(solverVariable, f9);
                return;
            }
            float[] fArr = this.values;
            float f11 = fArr[iIndexOf] + f9;
            fArr[iIndexOf] = f11;
            float f12 = epsilon;
            if (f11 <= (-f12) || f11 >= f12) {
                return;
            }
            fArr[iIndexOf] = 0.0f;
            remove(solverVariable, z9);
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void clear() {
        int i9 = this.mCount;
        for (int i10 = 0; i10 < i9; i10++) {
            SolverVariable variable = getVariable(i10);
            if (variable != null) {
                variable.removeFromRow(this.mRow);
            }
        }
        for (int i11 = 0; i11 < this.SIZE; i11++) {
            this.variables[i11] = -1;
            this.nextKeys[i11] = -1;
        }
        for (int i12 = 0; i12 < this.HASH_SIZE; i12++) {
            this.keys[i12] = -1;
        }
        this.mCount = 0;
        this.head = -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public boolean contains(SolverVariable solverVariable) {
        return indexOf(solverVariable) != -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void display() {
        int i9 = this.mCount;
        System.out.print("{ ");
        for (int i10 = 0; i10 < i9; i10++) {
            SolverVariable variable = getVariable(i10);
            if (variable != null) {
                System.out.print(variable + " = " + getVariableValue(i10) + " ");
            }
        }
        System.out.println(" }");
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void divideByAmount(float f9) {
        int i9 = this.mCount;
        int i10 = this.head;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.values;
            fArr[i10] = fArr[i10] / f9;
            i10 = this.next[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float get(SolverVariable solverVariable) {
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf != -1) {
            return this.values[iIndexOf];
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int getCurrentSize() {
        return this.mCount;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public SolverVariable getVariable(int i9) {
        int i10 = this.mCount;
        if (i10 == 0) {
            return null;
        }
        int i11 = this.head;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9 && i11 != -1) {
                return this.mCache.mIndexedVariables[this.variables[i11]];
            }
            i11 = this.next[i11];
            if (i11 == -1) {
                break;
            }
        }
        return null;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float getVariableValue(int i9) {
        int i10 = this.mCount;
        int i11 = this.head;
        for (int i12 = 0; i12 < i10; i12++) {
            if (i12 == i9) {
                return this.values[i11];
            }
            i11 = this.next[i11];
            if (i11 == -1) {
                return 0.0f;
            }
        }
        return 0.0f;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int indexOf(SolverVariable solverVariable) {
        if (this.mCount != 0 && solverVariable != null) {
            int i9 = solverVariable.f7370id;
            int i10 = this.keys[i9 % this.HASH_SIZE];
            if (i10 == -1) {
                return -1;
            }
            if (this.variables[i10] == i9) {
                return i10;
            }
            do {
                i10 = this.nextKeys[i10];
                if (i10 == -1) {
                    break;
                }
            } while (this.variables[i10] != i9);
            if (i10 != -1 && this.variables[i10] == i9) {
                return i10;
            }
        }
        return -1;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void invert() {
        int i9 = this.mCount;
        int i10 = this.head;
        for (int i11 = 0; i11 < i9; i11++) {
            float[] fArr = this.values;
            fArr[i10] = fArr[i10] * (-1.0f);
            i10 = this.next[i10];
            if (i10 == -1) {
                return;
            }
        }
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public void put(SolverVariable solverVariable, float f9) {
        float f10 = epsilon;
        if (f9 > (-f10) && f9 < f10) {
            remove(solverVariable, true);
            return;
        }
        if (this.mCount == 0) {
            addVariable(0, solverVariable, f9);
            addToHashMap(solverVariable, 0);
            this.head = 0;
            return;
        }
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf != -1) {
            this.values[iIndexOf] = f9;
            return;
        }
        if (this.mCount + 1 >= this.SIZE) {
            increaseSize();
        }
        int i9 = this.mCount;
        int i10 = this.head;
        int i11 = -1;
        for (int i12 = 0; i12 < i9; i12++) {
            int i13 = this.variables[i10];
            int i14 = solverVariable.f7370id;
            if (i13 == i14) {
                this.values[i10] = f9;
                return;
            }
            if (i13 < i14) {
                i11 = i10;
            }
            i10 = this.next[i10];
            if (i10 == -1) {
                break;
            }
        }
        insertVariable(i11, solverVariable, f9);
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float remove(SolverVariable solverVariable, boolean z9) {
        int iIndexOf = indexOf(solverVariable);
        if (iIndexOf == -1) {
            return 0.0f;
        }
        removeFromHashMap(solverVariable);
        float f9 = this.values[iIndexOf];
        if (this.head == iIndexOf) {
            this.head = this.next[iIndexOf];
        }
        this.variables[iIndexOf] = -1;
        int[] iArr = this.previous;
        int i9 = iArr[iIndexOf];
        if (i9 != -1) {
            int[] iArr2 = this.next;
            iArr2[i9] = iArr2[iIndexOf];
        }
        int i10 = this.next[iIndexOf];
        if (i10 != -1) {
            iArr[i10] = iArr[iIndexOf];
        }
        this.mCount--;
        solverVariable.usageInRowCount--;
        if (z9) {
            solverVariable.removeFromRow(this.mRow);
        }
        return f9;
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public int sizeInBytes() {
        return 0;
    }

    public String toString() {
        String str = hashCode() + " { ";
        int i9 = this.mCount;
        for (int i10 = 0; i10 < i9; i10++) {
            SolverVariable variable = getVariable(i10);
            if (variable != null) {
                String str2 = str + variable + " = " + getVariableValue(i10) + " ";
                int iIndexOf = indexOf(variable);
                String str3 = str2 + "[p: ";
                String str4 = (this.previous[iIndexOf] != -1 ? str3 + this.mCache.mIndexedVariables[this.variables[this.previous[iIndexOf]]] : str3 + "none") + ", n: ";
                str = (this.next[iIndexOf] != -1 ? str4 + this.mCache.mIndexedVariables[this.variables[this.next[iIndexOf]]] : str4 + "none") + "]";
            }
        }
        return str + " }";
    }

    @Override // androidx.constraintlayout.core.ArrayRow.ArrayRowVariables
    public float use(ArrayRow arrayRow, boolean z9) {
        float f9 = get(arrayRow.variable);
        remove(arrayRow.variable, z9);
        SolverVariableValues solverVariableValues = (SolverVariableValues) arrayRow.variables;
        int currentSize = solverVariableValues.getCurrentSize();
        int i9 = 0;
        int i10 = 0;
        while (i9 < currentSize) {
            int i11 = solverVariableValues.variables[i10];
            if (i11 != -1) {
                add(this.mCache.mIndexedVariables[i11], solverVariableValues.values[i10] * f9, z9);
                i9++;
            }
            i10++;
        }
        return f9;
    }
}
