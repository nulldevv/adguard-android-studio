package s5;

/** GenericGFPoly.java */
public final class b {
    public final a a;
    public final int[] b;

    public b(a value, int[] indices) {
        if (indices.length == 0) {
            throw new IllegalArgumentException();
        } else {
            this.a = value;
            int number = indices.length;
            int number2 = 1;
            if (number > 1 && indices[0] == 0) {
                while (number2 < number && indices[number2] == 0) {
                    number2++;
                }

                if (number2 == number) {
                    this.b = new int[]{0};
                } else {
                    int[] indices2 = new int[number - number2];
                    this.b = indices2;
                    System.arraycopy(indices, number2, indices2, 0, indices2.length);
                }
            } else {
                this.b = indices;
            }
        }
    }

    public b a(b value) {
        if (!this.a.equals(value.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (this.f()) {
            return value;
        } else if (value.f()) {
            return this;
        } else {
            int[] indices = this.b;
            int[] indices2 = value.b;
            int[] indices3;
            if (indices.length > indices2.length) {
                indices3 = indices;
                indices = indices2;
            } else {
                indices3 = indices2;
            }

            indices2 = new int[indices3.length];
            int number = indices3.length - indices.length;
            System.arraycopy(indices3, 0, indices2, 0, number);

            for (int index = number; index < indices3.length; index++) {
                indices2[index] = s5.a.a(indices[index - number], indices3[index]);
            }

            return new b(this.a, indices2);
        }
    }

    public b[] b(b value) {
        if (!this.a.equals(value.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (value.f()) {
            throw new IllegalArgumentException("Divide by 0");
        } else {
            b value2 = this.a.e();
            int number = value.c(value.e());
            int number2 = this.a.f(number);
            b value3 = this;

            while (value3.e() >= value.e() && !value3.f()) {
                number = value3.e() - value.e();
                int number3 = this.a.h(value3.c(value3.e()), number2);
                b value4 = value.h(number, number3);
                value2 = value2.a(this.a.b(number, number3));
                value3 = value3.a(value4);
            }

            return new b[]{value2, value3};
        }
    }

    public int c(int number) {
        int[] indices = this.b;
        return indices[indices.length - 1 - number];
    }

    public int[] d() {
        return this.b;
    }

    public int e() {
        return this.b.length - 1;
    }

    public boolean f() {
        int[] indices = this.b;
        boolean flag = false;
        if (indices[0] == 0) {
            flag = true;
        }

        return flag;
    }

    public b g(b value) {
        if (!this.a.equals(value.a)) {
            throw new IllegalArgumentException("GenericGFPolys do not have same GenericGF field");
        } else if (!this.f() && !value.f()) {
            int[] indices = this.b;
            int number = indices.length;
            int[] indices2 = value.b;
            int number2 = indices2.length;
            int[] indices3 = new int[number + number2 - 1];

            for (int index = 0; index < number; index++) {
                int number3 = indices[index];

                for (int index2 = 0; index2 < number2; index2++) {
                    int number4 = index + index2;
                    indices3[number4] = s5.a.a(indices3[number4], this.a.h(number3, indices2[index2]));
                }
            }

            return new b(this.a, indices3);
        } else {
            return this.a.e();
        }
    }

    public b h(int number, int number2) {
        if (number < 0) {
            throw new IllegalArgumentException();
        } else if (number2 == 0) {
            return this.a.e();
        } else {
            int number3 = this.b.length;
            int[] indices = new int[number + number3];

            for (int index = 0; index < number3; index++) {
                indices[index] = this.a.h(this.b[index], number2);
            }

            return new b(this.a, indices);
        }
    }

    public String toString() {
        if (this.f()) {
            return "0";
        } else {
            StringBuilder builder = new StringBuilder(this.e() * 8);

            for (int index = this.e(); index >= 0; index--) {
                int number = this.c(index);
                if (number != 0) {
                    int number2;
                    if (number < 0) {
                        if (index == this.e()) {
                            builder.append("-");
                        } else {
                            builder.append(" - ");
                        }

                        number2 = -number;
                    } else {
                        number2 = number;
                        if (builder.length() > 0) {
                            builder.append(" + ");
                            number2 = number;
                        }
                    }

                    if (index == 0 || number2 != 1) {
                        number2 = this.a.g(number2);
                        if (number2 == 0) {
                            builder.append('1');
                        } else if (number2 == 1) {
                            builder.append('a');
                        } else {
                            builder.append("a^");
                            builder.append(number2);
                        }
                    }

                    if (index != 0) {
                        if (index == 1) {
                            builder.append('x');
                        } else {
                            builder.append("x^");
                            builder.append(index);
                        }
                    }
                }
            }

            return builder.toString();
        }
    }
}
