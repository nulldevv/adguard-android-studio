package com.fasterxml.jackson.annotation;

/** JsonSetter.java */
public class JsonSetter$Value implements com.fasterxml.jackson.annotation.JacksonAnnotationValue, java.io.Serializable {
    protected static final com.fasterxml.jackson.annotation.JsonSetter$Value EMPTY;
    private static final long serialVersionUID = 1L;
    private final com.fasterxml.jackson.annotation.Nulls _contentNulls;
    private final com.fasterxml.jackson.annotation.Nulls _nulls;

    static {
        com.fasterxml.jackson.annotation.Nulls nulls = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        com.fasterxml.jackson.annotation.JsonSetter$Value value = new com.fasterxml.jackson.annotation.JsonSetter$Value(nulls, nulls);
        EMPTY = value;
    }

    public JsonSetter$Value(com.fasterxml.jackson.annotation.Nulls nulls, com.fasterxml.jackson.annotation.Nulls nulls2) {
        this._nulls = nulls;
        this._contentNulls = nulls2;
    }

    private static boolean _empty(com.fasterxml.jackson.annotation.Nulls nulls, com.fasterxml.jackson.annotation.Nulls nulls2) {
        com.fasterxml.jackson.annotation.Nulls nulls3 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        if (nulls != nulls3) {
            return false;
        }
        if (nulls2 != nulls3) {
            return false;
        }
        return true;
    }

    public static com.fasterxml.jackson.annotation.JsonSetter$Value construct(com.fasterxml.jackson.annotation.Nulls nulls, com.fasterxml.jackson.annotation.Nulls nulls2) {
        if (nulls != null) {
            if (nulls2 != null) {
                boolean flag = com.fasterxml.jackson.annotation.JsonSetter$Value._empty(nulls, nulls2);
                if (!flag) {
                    return new com.fasterxml.jackson.annotation.JsonSetter$Value(nulls, nulls2);
                }
                return com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
            }
            com.fasterxml.jackson.annotation.Nulls nulls3 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
            boolean flag2 = com.fasterxml.jackson.annotation.JsonSetter$Value._empty(nulls, nulls3);
            if (!flag2) {
                return new com.fasterxml.jackson.annotation.JsonSetter$Value(nulls, nulls3);
            }
            return com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
        }
        com.fasterxml.jackson.annotation.Nulls nulls4 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        if (nulls2 != null) {
            boolean flag3 = com.fasterxml.jackson.annotation.JsonSetter$Value._empty(nulls4, nulls2);
            if (!flag3) {
                return new com.fasterxml.jackson.annotation.JsonSetter$Value(nulls4, nulls2);
            }
            return com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
        }
        com.fasterxml.jackson.annotation.Nulls nulls5 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        boolean flag4 = com.fasterxml.jackson.annotation.JsonSetter$Value._empty(nulls4, nulls5);
        if (!flag4) {
            return new com.fasterxml.jackson.annotation.JsonSetter$Value(nulls4, nulls5);
        }
        return com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
    }

    public static com.fasterxml.jackson.annotation.JsonSetter$Value empty() {
        return com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
    }

    public static com.fasterxml.jackson.annotation.JsonSetter$Value forContentNulls(com.fasterxml.jackson.annotation.Nulls nulls) {
        com.fasterxml.jackson.annotation.Nulls nulls2 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls2, nulls);
    }

    public static com.fasterxml.jackson.annotation.JsonSetter$Value forValueNulls(com.fasterxml.jackson.annotation.Nulls nulls) {
        com.fasterxml.jackson.annotation.Nulls nulls2 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls2);
    }

    public static com.fasterxml.jackson.annotation.JsonSetter$Value forValueNulls(com.fasterxml.jackson.annotation.Nulls nulls, com.fasterxml.jackson.annotation.Nulls nulls2) {
        return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls2);
    }

    public static com.fasterxml.jackson.annotation.JsonSetter$Value from(com.fasterxml.jackson.annotation.JsonSetter jsonSetter) {
        if (jsonSetter != null) {
            com.fasterxml.jackson.annotation.Nulls nulls = jsonSetter.nulls();
            com.fasterxml.jackson.annotation.Nulls nulls2 = jsonSetter.contentNulls();
            return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls2);
        }
        return com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
    }

    public static com.fasterxml.jackson.annotation.JsonSetter$Value merge(com.fasterxml.jackson.annotation.JsonSetter$Value value, com.fasterxml.jackson.annotation.JsonSetter$Value value2) {
        if (value != null) {
            return value.withOverrides(value2);
        }
        return value2;
    }

    public boolean equals(Object object) {
        if (object != this) {
            if (object != null) {
                Class type = object.getClass();
                Class type2 = this.getClass();
                if (type != type2) {
                    return false;
                }
                com.fasterxml.jackson.annotation.JsonSetter$Value value = (com.fasterxml.jackson.annotation.JsonSetter$Value) object;
                com.fasterxml.jackson.annotation.Nulls nulls = value._nulls;
                com.fasterxml.jackson.annotation.Nulls nulls2 = this._nulls;
                if (nulls != nulls2) {
                    return false;
                }
                com.fasterxml.jackson.annotation.Nulls nulls3 = value._contentNulls;
                com.fasterxml.jackson.annotation.Nulls nulls4 = this._contentNulls;
                if (nulls3 != nulls4) {
                    return false;
                }
                return true;
            }
            return false;
        }
        return true;
    }

    public com.fasterxml.jackson.annotation.Nulls getContentNulls() {
        return this._contentNulls;
    }

    public com.fasterxml.jackson.annotation.Nulls getValueNulls() {
        return this._nulls;
    }

    public int hashCode() {
        com.fasterxml.jackson.annotation.Nulls nulls = this._nulls;
        int value = ((Enum) nulls).ordinal();
        com.fasterxml.jackson.annotation.Nulls nulls2 = this._contentNulls;
        int value2 = ((Enum) nulls2).ordinal();
        int value3 = (value2 << 2);
        return (value + value3);
    }

    public com.fasterxml.jackson.annotation.Nulls nonDefaultContentNulls() {
        com.fasterxml.jackson.annotation.Nulls nulls = this._contentNulls;
        com.fasterxml.jackson.annotation.Nulls nulls2 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        if (nulls != nulls2) {
            return nulls;
        }
        return null;
    }

    public com.fasterxml.jackson.annotation.Nulls nonDefaultValueNulls() {
        com.fasterxml.jackson.annotation.Nulls nulls = this._nulls;
        com.fasterxml.jackson.annotation.Nulls nulls2 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        if (nulls != nulls2) {
            return nulls;
        }
        return null;
    }

    public Object readResolve() {
        com.fasterxml.jackson.annotation.Nulls nulls = this._nulls;
        com.fasterxml.jackson.annotation.Nulls nulls2 = this._contentNulls;
        boolean flag = com.fasterxml.jackson.annotation.JsonSetter$Value._empty(nulls, nulls2);
        if (!flag) {
            return this;
        }
        com.fasterxml.jackson.annotation.JsonSetter$Value value = com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
        return value;
    }

    public String toString() {
        com.fasterxml.jackson.annotation.Nulls nulls = this._nulls;
        com.fasterxml.jackson.annotation.Nulls nulls2 = this._contentNulls;
        Object[] array = new Object[] {nulls, nulls2};
        return String.format("JsonSetter.Value(valueNulls=%s,contentNulls=%s)", array);
    }

    public Class valueFor() {
        return com.fasterxml.jackson.annotation.JsonSetter.class;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value withContentNulls(com.fasterxml.jackson.annotation.Nulls nulls) {
        if (nulls != null) {
            com.fasterxml.jackson.annotation.Nulls nulls2 = this._contentNulls;
            if (nulls != nulls2) {
                com.fasterxml.jackson.annotation.Nulls nulls3 = this._nulls;
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls3, nulls);
            }
            return this;
        }
        com.fasterxml.jackson.annotation.Nulls nulls4 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        com.fasterxml.jackson.annotation.Nulls nulls5 = this._contentNulls;
        if (nulls4 != nulls5) {
            com.fasterxml.jackson.annotation.Nulls nulls6 = this._nulls;
            return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls6, nulls4);
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value withOverrides(com.fasterxml.jackson.annotation.JsonSetter$Value value) {
        if (value == null) {
            return this;
        }
        com.fasterxml.jackson.annotation.JsonSetter$Value value2 = com.fasterxml.jackson.annotation.JsonSetter$Value.EMPTY;
        if (value != value2) {
            com.fasterxml.jackson.annotation.Nulls nulls = value._nulls;
            com.fasterxml.jackson.annotation.Nulls nulls2 = value._contentNulls;
            com.fasterxml.jackson.annotation.Nulls nulls3 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
            if (nulls != nulls3) {
                if (nulls2 != nulls3) {
                    com.fasterxml.jackson.annotation.Nulls nulls4 = this._nulls;
                    if (nulls != nulls4) {
                        return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls2);
                    }
                    com.fasterxml.jackson.annotation.Nulls nulls5 = this._contentNulls;
                    if (nulls2 != nulls5) {
                        return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls2);
                    }
                    return this;
                }
                com.fasterxml.jackson.annotation.Nulls nulls6 = this._contentNulls;
                com.fasterxml.jackson.annotation.Nulls nulls7 = this._nulls;
                if (nulls != nulls7) {
                    return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls6);
                }
                com.fasterxml.jackson.annotation.Nulls nulls8 = this._contentNulls;
                if (nulls6 != nulls8) {
                    return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls6);
                }
                return this;
            }
            com.fasterxml.jackson.annotation.Nulls nulls9 = this._nulls;
            if (nulls2 != nulls3) {
                com.fasterxml.jackson.annotation.Nulls nulls10 = this._nulls;
                if (nulls9 != nulls10) {
                    return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls9, nulls2);
                }
                com.fasterxml.jackson.annotation.Nulls nulls11 = this._contentNulls;
                if (nulls2 != nulls11) {
                    return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls9, nulls2);
                }
                return this;
            }
            com.fasterxml.jackson.annotation.Nulls nulls12 = this._contentNulls;
            com.fasterxml.jackson.annotation.Nulls nulls13 = this._nulls;
            if (nulls9 != nulls13) {
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls9, nulls12);
            }
            com.fasterxml.jackson.annotation.Nulls nulls14 = this._contentNulls;
            if (nulls12 != nulls14) {
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls9, nulls12);
            }
            return this;
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value withValueNulls(com.fasterxml.jackson.annotation.Nulls nulls) {
        if (nulls != null) {
            com.fasterxml.jackson.annotation.Nulls nulls2 = this._nulls;
            if (nulls != nulls2) {
                com.fasterxml.jackson.annotation.Nulls nulls3 = this._contentNulls;
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls3);
            }
            return this;
        }
        com.fasterxml.jackson.annotation.Nulls nulls4 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        com.fasterxml.jackson.annotation.Nulls nulls5 = this._nulls;
        if (nulls4 != nulls5) {
            com.fasterxml.jackson.annotation.Nulls nulls6 = this._contentNulls;
            return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls4, nulls6);
        }
        return this;
    }

    public com.fasterxml.jackson.annotation.JsonSetter$Value withValueNulls(com.fasterxml.jackson.annotation.Nulls nulls, com.fasterxml.jackson.annotation.Nulls nulls2) {
        if (nulls != null) {
            if (nulls2 != null) {
                com.fasterxml.jackson.annotation.Nulls nulls3 = this._nulls;
                if (nulls != nulls3) {
                    return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls2);
                }
                com.fasterxml.jackson.annotation.Nulls nulls4 = this._contentNulls;
                if (nulls2 != nulls4) {
                    return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls2);
                }
                return this;
            }
            com.fasterxml.jackson.annotation.Nulls nulls5 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
            com.fasterxml.jackson.annotation.Nulls nulls6 = this._nulls;
            if (nulls != nulls6) {
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls5);
            }
            com.fasterxml.jackson.annotation.Nulls nulls7 = this._contentNulls;
            if (nulls5 != nulls7) {
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls, nulls5);
            }
            return this;
        }
        com.fasterxml.jackson.annotation.Nulls nulls8 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        if (nulls2 != null) {
            com.fasterxml.jackson.annotation.Nulls nulls9 = this._nulls;
            if (nulls8 != nulls9) {
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls8, nulls2);
            }
            com.fasterxml.jackson.annotation.Nulls nulls10 = this._contentNulls;
            if (nulls2 != nulls10) {
                return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls8, nulls2);
            }
            return this;
        }
        com.fasterxml.jackson.annotation.Nulls nulls11 = com.fasterxml.jackson.annotation.Nulls.DEFAULT;
        com.fasterxml.jackson.annotation.Nulls nulls12 = this._nulls;
        if (nulls8 != nulls12) {
            return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls8, nulls11);
        }
        com.fasterxml.jackson.annotation.Nulls nulls13 = this._contentNulls;
        if (nulls11 != nulls13) {
            return com.fasterxml.jackson.annotation.JsonSetter$Value.construct(nulls8, nulls11);
        }
        return this;
    }
}
