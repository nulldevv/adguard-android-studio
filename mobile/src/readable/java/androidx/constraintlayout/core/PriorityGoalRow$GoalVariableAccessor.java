package androidx.constraintlayout.core;

import java.util.Arrays;

/** PriorityGoalRow.java */
class PriorityGoalRow$GoalVariableAccessor {
    PriorityGoalRow row;
    final PriorityGoalRow this$0;
    SolverVariable variable;

    public PriorityGoalRow$GoalVariableAccessor(PriorityGoalRow this$0, PriorityGoalRow row) {
        this.this$0 = this$0;
        this.row = row;
    }

    public void add(SolverVariable solverVariable) {
        for (int index = 0; index < 9; index++) {
            float[] values = this.variable.goalStrengthVector;
            float amount = values[index] + solverVariable.goalStrengthVector[index];
            values[index] = amount;
            if (Math.abs(amount) < 1.0E-4F) {
                this.variable.goalStrengthVector[index] = 0.0F;
            }
        }
    }

    public boolean addToGoal(SolverVariable solverVariable, float amount) {
        boolean flag = this.variable.inGoal;
        int number = 0;
        boolean flag2 = true;
        if (flag) {
            for (int index = 0; index < 9; index++) {
                float[] values = this.variable.goalStrengthVector;
                float amount2 = values[index] + solverVariable.goalStrengthVector[index] * amount;
                values[index] = amount2;
                if (Math.abs(amount2) < 1.0E-4F) {
                    this.variable.goalStrengthVector[index] = 0.0F;
                } else {
                    flag2 = false;
                }
            }

            if (flag2) {
                PriorityGoalRow.access$000(this.this$0, this.variable);
            }

            return false;
        } else {
            for (; number < 9; number++) {
                float amount3 = solverVariable.goalStrengthVector[number];
                if (amount3 != 0.0F) {
                    float amount4 = amount3 * amount;
                    amount3 = amount4;
                    if (Math.abs(amount4) < 1.0E-4F) {
                        amount3 = 0.0F;
                    }

                    this.variable.goalStrengthVector[number] = amount3;
                } else {
                    this.variable.goalStrengthVector[number] = 0.0F;
                }
            }

            return true;
        }
    }

    public void init(SolverVariable solverVariable) {
        this.variable = solverVariable;
    }

    public final boolean isNegative() {
        for (int index = 8; index >= 0; index--) {
            float amount = this.variable.goalStrengthVector[index];
            if (amount > 0.0F) {
                return false;
            }

            if (amount < 0.0F) {
                return true;
            }
        }

        return false;
    }

    public final boolean isNull() {
        for (int index = 0; index < 9; index++) {
            if (this.variable.goalStrengthVector[index] != 0.0F) {
                return false;
            }
        }

        return true;
    }

    public final boolean isSmallerThan(SolverVariable solverVariable) {
        for (int index = 8; index >= 0; index--) {
            float amount = solverVariable.goalStrengthVector[index];
            float amount2 = this.variable.goalStrengthVector[index];
            if (amount2 != amount) {
                if (amount2 < amount) {
                    return true;
                }
                break;
            }
        }

        return false;
    }

    public void reset() {
        Arrays.fill(this.variable.goalStrengthVector, 0.0F);
    }

    public String toString() {
        SolverVariable solverVariable = this.variable;
        String text = "[ ";
        String text2 = text;
        if (solverVariable != null) {
            int number = 0;

            while (true) {
                text2 = text;
                if (number >= 9) {
                    break;
                }

                StringBuilder builder = new StringBuilder();
                builder.append(text);
                builder.append(this.variable.goalStrengthVector[number]);
                builder.append(" ");
                text = builder.toString();
                number++;
            }
        }

        StringBuilder builder2 = new StringBuilder();
        builder2.append(text2);
        builder2.append("] ");
        builder2.append(this.variable);
        return builder2.toString();
    }
}
