package androidx.constraintlayout.core.parser;

public class CLNumber extends CLElement {
    float value;

    public CLNumber(float value) {
        super(null);
        this.value = value;
    }

    public CLNumber(char[] characters) {
        super(characters);
        this.value = Float.NaN;
    }

    public static CLElement allocate(char[] characters) {
        return new CLNumber(characters);
    }

    public float getFloat() {
        if (Float.isNaN(this.value)) {
            this.value = Float.parseFloat(this.content());
        }

        return this.value;
    }

    public int getInt() {
        if (Float.isNaN(this.value)) {
            this.value = Integer.parseInt(this.content());
        }

        return (int)this.value;
    }

    public boolean isInt() {
        float amount = this.getFloat();
        boolean flag = (int)amount == amount;

        return flag;
    }

    public void putValue(float value) {
        this.value = value;
    }

    public String toFormattedJSON(int number, int number2) {
        StringBuilder builder = new StringBuilder();
        this.addIndent(builder, number);
        float amount = this.getFloat();
        number = (int)amount;
        if (number == amount) {
            builder.append(number);
        } else {
            builder.append(amount);
        }

        return builder.toString();
    }

    public String toJSON() {
        float amount = this.getFloat();
        int number = (int)amount;
        if (number == amount) {
            StringBuilder builder = new StringBuilder();
            builder.append("");
            builder.append(number);
            return builder.toString();
        } else {
            StringBuilder builder2 = new StringBuilder();
            builder2.append("");
            builder2.append(amount);
            return builder2.toString();
        }
    }
}
