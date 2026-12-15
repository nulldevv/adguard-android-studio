package androidx.emoji2.text.flatbuffer;

import androidx.emoji2.text.flatbuffer.FlexBuffers$Blob;
import androidx.emoji2.text.flatbuffer.FlexBuffers$FlexBufferException;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Key;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Map;
import androidx.emoji2.text.flatbuffer.FlexBuffers$TypedVector;
import androidx.emoji2.text.flatbuffer.FlexBuffers$Vector;

/** FlexBuffers.java */
public class FlexBuffers$Reference {
    private static final FlexBuffers$Reference NULL_REFERENCE = new FlexBuffers$Reference(FlexBuffers.access$000(), 0, 1, 0);
    private ReadBuf bb;
    private int byteWidth;
    private int end;
    private int parentWidth;
    private int type;

    public FlexBuffers$Reference(ReadBuf readBuf, int number, int number2, int number3) {
        this(readBuf, number, number2, 1 << (number3 & 3), number3 >> 2);
    }

    public FlexBuffers$Reference(ReadBuf readBuf, int end, int parentWidth, int byteWidth, int type) {
        this.bb = readBuf;
        this.end = end;
        this.parentWidth = parentWidth;
        this.byteWidth = byteWidth;
        this.type = type;
    }

    public static FlexBuffers$Reference access$600() {
        return NULL_REFERENCE;
    }

    public FlexBuffers$Blob asBlob() {
        if (!this.isBlob() && !this.isString()) {
            return FlexBuffers$Blob.empty();
        } else {
            ReadBuf readBuf = this.bb;
            return new FlexBuffers$Blob(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.byteWidth);
        }
    }

    public boolean asBoolean() {
        boolean flag = this.isBoolean();
        boolean flag2 = false;
        boolean flag3 = false;
        if (flag) {
            flag2 = flag3;
            if (this.bb.get(this.end) != 0) {
                flag2 = true;
            }

            return flag2;
        } else {
            if (this.asUInt() != 0L) {
                flag2 = true;
            }

            return flag2;
        }
    }

    public double asFloat() {
        int type = this.type;
        if (type == 3) {
            return FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
        } else if (type != 1) {
            if (type != 2) {
                if (type == 5) {
                    return Double.parseDouble(this.asString());
                }

                if (type == 6) {
                    ReadBuf readBuf = this.bb;
                    return FlexBuffers.access$100(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.byteWidth);
                }

                if (type == 7) {
                    ReadBuf readBuf2 = this.bb;
                    return FlexBuffers.access$300(readBuf2, FlexBuffers.access$200(readBuf2, this.end, this.parentWidth), this.byteWidth);
                }

                if (type == 8) {
                    ReadBuf readBuf3 = this.bb;
                    return FlexBuffers.access$400(readBuf3, FlexBuffers.access$200(readBuf3, this.end, this.parentWidth), this.byteWidth);
                }

                if (type == 10) {
                    return this.asVector().size();
                }

                if (type != 26) {
                    return 0.0;
                }
            }

            return FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        } else {
            return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
        }
    }

    public int asInt() {
        int type = this.type;
        if (type == 1) {
            return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
        } else if (type != 2) {
            if (type != 3) {
                if (type != 5) {
                    if (type != 6) {
                        if (type != 7) {
                            if (type != 8) {
                                if (type != 10) {
                                    return type != 26 ? 0 : FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
                                } else {
                                    return this.asVector().size();
                                }
                            } else {
                                ReadBuf readBuf = this.bb;
                                return (int)FlexBuffers.access$400(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.byteWidth);
                            }
                        } else {
                            ReadBuf readBuf2 = this.bb;
                            return (int)FlexBuffers.access$300(readBuf2, FlexBuffers.access$200(readBuf2, this.end, this.parentWidth), this.parentWidth);
                        }
                    } else {
                        ReadBuf readBuf3 = this.bb;
                        return FlexBuffers.access$100(readBuf3, FlexBuffers.access$200(readBuf3, this.end, this.parentWidth), this.byteWidth);
                    }
                } else {
                    return Integer.parseInt(this.asString());
                }
            } else {
                return (int)FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
            }
        } else {
            return (int)FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        }
    }

    public FlexBuffers$Key asKey() {
        if (this.isKey()) {
            ReadBuf readBuf = this.bb;
            return new FlexBuffers$Key(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.byteWidth);
        } else {
            return FlexBuffers$Key.empty();
        }
    }

    public long asLong() {
        int type = this.type;
        if (type == 1) {
            return FlexBuffers.access$500(this.bb, this.end, this.parentWidth);
        } else if (type != 2) {
            if (type != 3) {
                if (type != 5) {
                    if (type != 6) {
                        if (type != 7) {
                            if (type != 8) {
                                if (type != 10) {
                                    return type != 26 ? 0L : FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
                                } else {
                                    return this.asVector().size();
                                }
                            } else {
                                ReadBuf readBuf = this.bb;
                                return (long)FlexBuffers.access$400(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.byteWidth);
                            }
                        } else {
                            ReadBuf readBuf2 = this.bb;
                            return FlexBuffers.access$300(readBuf2, FlexBuffers.access$200(readBuf2, this.end, this.parentWidth), this.parentWidth);
                        }
                    } else {
                        ReadBuf readBuf3 = this.bb;
                        return FlexBuffers.access$500(readBuf3, FlexBuffers.access$200(readBuf3, this.end, this.parentWidth), this.byteWidth);
                    }
                } else {
                    try {
                        return Long.parseLong(this.asString());
                    } catch (NumberFormatException numberFormatException) {
                        return 0L;
                    }
                }
            } else {
                return (long)FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
            }
        } else {
            return FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        }
    }

    public FlexBuffers$Map asMap() {
        if (this.isMap()) {
            ReadBuf readBuf = this.bb;
            return new FlexBuffers$Map(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.byteWidth);
        } else {
            return FlexBuffers$Map.empty();
        }
    }

    public String asString() {
        if (this.isString()) {
            int number = FlexBuffers.access$200(this.bb, this.end, this.parentWidth);
            ReadBuf readBuf = this.bb;
            int byteWidth = this.byteWidth;
            byteWidth = (int)FlexBuffers.access$300(readBuf, number - byteWidth, byteWidth);
            return this.bb.getString(number, byteWidth);
        } else if (!this.isKey()) {
            return "";
        } else {
            int number2 = FlexBuffers.access$200(this.bb, this.end, this.byteWidth);
            int number3 = number2;

            while (this.bb.get(number3) != 0) {
                number3++;
            }

            return this.bb.getString(number2, number3 - number2);
        }
    }

    public long asUInt() {
        int type = this.type;
        if (type == 2) {
            return FlexBuffers.access$300(this.bb, this.end, this.parentWidth);
        } else if (type != 1) {
            if (type != 3) {
                if (type != 10) {
                    if (type != 26) {
                        if (type != 5) {
                            if (type != 6) {
                                if (type != 7) {
                                    if (type != 8) {
                                        return 0L;
                                    } else {
                                        ReadBuf readBuf = this.bb;
                                        return (long)FlexBuffers.access$400(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.parentWidth);
                                    }
                                } else {
                                    ReadBuf readBuf2 = this.bb;
                                    return FlexBuffers.access$300(readBuf2, FlexBuffers.access$200(readBuf2, this.end, this.parentWidth), this.byteWidth);
                                }
                            } else {
                                ReadBuf readBuf3 = this.bb;
                                return FlexBuffers.access$500(readBuf3, FlexBuffers.access$200(readBuf3, this.end, this.parentWidth), this.byteWidth);
                            }
                        } else {
                            return Long.parseLong(this.asString());
                        }
                    } else {
                        return FlexBuffers.access$100(this.bb, this.end, this.parentWidth);
                    }
                } else {
                    return this.asVector().size();
                }
            } else {
                return (long)FlexBuffers.access$400(this.bb, this.end, this.parentWidth);
            }
        } else {
            return FlexBuffers.access$500(this.bb, this.end, this.parentWidth);
        }
    }

    public FlexBuffers$Vector asVector() {
        if (this.isVector()) {
            ReadBuf readBuf = this.bb;
            return new FlexBuffers$Vector(readBuf, FlexBuffers.access$200(readBuf, this.end, this.parentWidth), this.byteWidth);
        } else {
            int type = this.type;
            if (type == 15) {
                ReadBuf readBuf2 = this.bb;
                return new FlexBuffers$TypedVector(readBuf2, FlexBuffers.access$200(readBuf2, this.end, this.parentWidth), this.byteWidth, 4);
            } else if (FlexBuffers.isTypedVector(type)) {
                ReadBuf readBuf3 = this.bb;
                return new FlexBuffers$TypedVector(
                    readBuf3, FlexBuffers.access$200(readBuf3, this.end, this.parentWidth), this.byteWidth, FlexBuffers.toTypedVectorElementType(this.type)
                );
            } else {
                return FlexBuffers$Vector.empty();
            }
        }
    }

    public int getType() {
        return this.type;
    }

    public boolean isBlob() {
        boolean flag = this.type == 25;

        return flag;
    }

    public boolean isBoolean() {
        boolean flag = this.type == 26;

        return flag;
    }

    public boolean isFloat() {
        int type = this.type;
        boolean flag;
        if (type != 3 && type != 8) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean isInt() {
        int type = this.type;
        boolean flag = true;
        boolean flag2 = flag;
        if (type != 1) {
            if (type == 6) {
                flag2 = flag;
            } else {
                flag2 = false;
            }
        }

        return flag2;
    }

    public boolean isIntOrUInt() {
        boolean flag;
        if (!this.isInt() && !this.isUInt()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean isKey() {
        boolean flag = this.type == 4;

        return flag;
    }

    public boolean isMap() {
        boolean flag = this.type == 9;

        return flag;
    }

    public boolean isNull() {
        boolean flag = this.type == 0;

        return flag;
    }

    public boolean isNumeric() {
        boolean flag;
        if (!this.isIntOrUInt() && !this.isFloat()) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean isString() {
        boolean flag = this.type == 5;

        return flag;
    }

    public boolean isTypedVector() {
        return FlexBuffers.isTypedVector(this.type);
    }

    public boolean isUInt() {
        int type = this.type;
        boolean flag;
        if (type != 2 && type != 7) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public boolean isVector() {
        int type = this.type;
        boolean flag;
        if (type != 10 && type != 9) {
            flag = false;
        } else {
            flag = true;
        }

        return flag;
    }

    public String toString() {
        return this.toString(new StringBuilder(128)).toString();
    }

    public StringBuilder toString(StringBuilder builder) {
        int type = this.type;
        if (type != 36) {
            switch (type) {
                case 0:
                    builder.append("null");
                    return builder;
                case 1:
                case 6:
                    builder.append(this.asLong());
                    return builder;
                case 2:
                case 7:
                    builder.append(this.asUInt());
                    return builder;
                case 3:
                case 8:
                    builder.append(this.asFloat());
                    return builder;
                case 4:
                    FlexBuffers$Key key = this.asKey();
                    builder.append('"');
                    builder = key.toString(builder);
                    builder.append('"');
                    return builder;
                case 5:
                    builder.append('"');
                    builder.append(this.asString());
                    builder.append('"');
                    return builder;
                case 9:
                    return this.asMap().toString(builder);
                case 10:
                    return this.asVector().toString(builder);
                case 11:
                case 12:
                case 13:
                case 14:
                case 15:
                    break;
                case 16:
                case 17:
                case 18:
                case 19:
                case 20:
                case 21:
                case 22:
                case 23:
                case 24:
                    builder = new StringBuilder();
                    builder.append("not_implemented:");
                    builder.append(this.type);
                    throw new FlexBuffers$FlexBufferException(builder.toString());
                case 25:
                    return this.asBlob().toString(builder);
                case 26:
                    builder.append(this.asBoolean());
                    return builder;
                default:
                    return builder;
            }
        }

        builder.append(this.asVector());
        return builder;
    }
}
