package u5;

/** TextEncoder.java */
public final class n extends u5.c {
    public n() {
        super();
    }

    public int c(char value, StringBuilder stringBuilder) {
        if ((int) value != 32) {
            if ((int) value < 48) {
                if ((int) value < 97) {
                    if ((int) value >= 32) {
                        if ((int) value > 47) {
                            if ((int) value > 64) {
                                if ((int) value < 91) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value2 = ((int) value + -128);
                                                char value3 = (char) value2;
                                                int value4 = this.c(value3, stringBuilder);
                                                return (value4 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value5 = ((int) value - 96);
                                            char value6 = (char) value5;
                                            stringBuilder.append(value6);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value7 = ((int) value - 64);
                                        char value8 = (char) value7;
                                        stringBuilder.append(value8);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                if ((int) value > 95) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value9 = ((int) value + -128);
                                                char value10 = (char) value9;
                                                int value11 = this.c(value10, stringBuilder);
                                                return (value11 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value12 = ((int) value - 96);
                                            char value13 = (char) value12;
                                            stringBuilder.append(value13);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value14 = ((int) value - 64);
                                        char value15 = (char) value14;
                                        stringBuilder.append(value15);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                stringBuilder.append((char) 1);
                                int value16 = ((int) value + -69);
                                char value17 = (char) value16;
                                stringBuilder.append(value17);
                                return 2;
                            }
                            stringBuilder.append((char) 1);
                            int value18 = ((int) value + -43);
                            char value19 = (char) value18;
                            stringBuilder.append(value19);
                            return 2;
                        }
                        stringBuilder.append((char) 1);
                        int value20 = ((int) value + -33);
                        char value21 = (char) value20;
                        stringBuilder.append(value21);
                        return 2;
                    }
                    stringBuilder.append((char) 0);
                    stringBuilder.append(value);
                    return 2;
                }
                if ((int) value > 122) {
                    if ((int) value >= 32) {
                        if ((int) value > 47) {
                            if ((int) value > 64) {
                                if ((int) value < 91) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value22 = ((int) value + -128);
                                                char value23 = (char) value22;
                                                int value24 = this.c(value23, stringBuilder);
                                                return (value24 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value25 = ((int) value - 96);
                                            char value26 = (char) value25;
                                            stringBuilder.append(value26);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value27 = ((int) value - 64);
                                        char value28 = (char) value27;
                                        stringBuilder.append(value28);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                if ((int) value > 95) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value29 = ((int) value + -128);
                                                char value30 = (char) value29;
                                                int value31 = this.c(value30, stringBuilder);
                                                return (value31 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value32 = ((int) value - 96);
                                            char value33 = (char) value32;
                                            stringBuilder.append(value33);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value34 = ((int) value - 64);
                                        char value35 = (char) value34;
                                        stringBuilder.append(value35);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                stringBuilder.append((char) 1);
                                int value36 = ((int) value + -69);
                                char value37 = (char) value36;
                                stringBuilder.append(value37);
                                return 2;
                            }
                            stringBuilder.append((char) 1);
                            int value38 = ((int) value + -43);
                            char value39 = (char) value38;
                            stringBuilder.append(value39);
                            return 2;
                        }
                        stringBuilder.append((char) 1);
                        int value40 = ((int) value + -33);
                        char value41 = (char) value40;
                        stringBuilder.append(value41);
                        return 2;
                    }
                    stringBuilder.append((char) 0);
                    stringBuilder.append(value);
                    return 2;
                }
                int value42 = ((int) value + -83);
                char value43 = (char) value42;
                stringBuilder.append(value43);
                return 1;
            }
            if ((int) value > 57) {
                if ((int) value < 97) {
                    if ((int) value >= 32) {
                        if ((int) value > 47) {
                            if ((int) value > 64) {
                                if ((int) value < 91) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value44 = ((int) value + -128);
                                                char value45 = (char) value44;
                                                int value46 = this.c(value45, stringBuilder);
                                                return (value46 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value47 = ((int) value - 96);
                                            char value48 = (char) value47;
                                            stringBuilder.append(value48);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value49 = ((int) value - 64);
                                        char value50 = (char) value49;
                                        stringBuilder.append(value50);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                if ((int) value > 95) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value51 = ((int) value + -128);
                                                char value52 = (char) value51;
                                                int value53 = this.c(value52, stringBuilder);
                                                return (value53 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value54 = ((int) value - 96);
                                            char value55 = (char) value54;
                                            stringBuilder.append(value55);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value56 = ((int) value - 64);
                                        char value57 = (char) value56;
                                        stringBuilder.append(value57);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                stringBuilder.append((char) 1);
                                int value58 = ((int) value + -69);
                                char value59 = (char) value58;
                                stringBuilder.append(value59);
                                return 2;
                            }
                            stringBuilder.append((char) 1);
                            int value60 = ((int) value + -43);
                            char value61 = (char) value60;
                            stringBuilder.append(value61);
                            return 2;
                        }
                        stringBuilder.append((char) 1);
                        int value62 = ((int) value + -33);
                        char value63 = (char) value62;
                        stringBuilder.append(value63);
                        return 2;
                    }
                    stringBuilder.append((char) 0);
                    stringBuilder.append(value);
                    return 2;
                }
                if ((int) value > 122) {
                    if ((int) value >= 32) {
                        if ((int) value > 47) {
                            if ((int) value > 64) {
                                if ((int) value < 91) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value64 = ((int) value + -128);
                                                char value65 = (char) value64;
                                                int value66 = this.c(value65, stringBuilder);
                                                return (value66 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value67 = ((int) value - 96);
                                            char value68 = (char) value67;
                                            stringBuilder.append(value68);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value69 = ((int) value - 64);
                                        char value70 = (char) value69;
                                        stringBuilder.append(value70);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                if ((int) value > 95) {
                                    if ((int) value != 96) {
                                        if ((int) value > 90) {
                                            if ((int) value > 127) {
                                                stringBuilder.append("\u0001\u001e");
                                                int value71 = ((int) value + -128);
                                                char value72 = (char) value71;
                                                int value73 = this.c(value72, stringBuilder);
                                                return (value73 + 2);
                                            }
                                            stringBuilder.append((char) 2);
                                            int value74 = ((int) value - 96);
                                            char value75 = (char) value74;
                                            stringBuilder.append(value75);
                                            return 2;
                                        }
                                        stringBuilder.append((char) 2);
                                        int value76 = ((int) value - 64);
                                        char value77 = (char) value76;
                                        stringBuilder.append(value77);
                                        return 2;
                                    }
                                    stringBuilder.append((char) 2);
                                    stringBuilder.append((char) 0);
                                    return 2;
                                }
                                stringBuilder.append((char) 1);
                                int value78 = ((int) value + -69);
                                char value79 = (char) value78;
                                stringBuilder.append(value79);
                                return 2;
                            }
                            stringBuilder.append((char) 1);
                            int value80 = ((int) value + -43);
                            char value81 = (char) value80;
                            stringBuilder.append(value81);
                            return 2;
                        }
                        stringBuilder.append((char) 1);
                        int value82 = ((int) value + -33);
                        char value83 = (char) value82;
                        stringBuilder.append(value83);
                        return 2;
                    }
                    stringBuilder.append((char) 0);
                    stringBuilder.append(value);
                    return 2;
                }
                int value84 = ((int) value + -83);
                char value85 = (char) value84;
                stringBuilder.append(value85);
                return 1;
            }
            int value86 = ((int) value + -44);
            char value87 = (char) value86;
            stringBuilder.append(value87);
            return 1;
        }
        stringBuilder.append((char) 3);
        return 1;
    }

    public int f() {
        return 2;
    }
}
