package R0;

/** PromotionCampaignFactory.kt */
public final class b {
    public b() {}

    public final String a(S0.b$c item) {
        S0.a item2 = item.a();
        if (item2 != null) {
            String text = item2.a();
            if (text == null) {
                return null;
            }
            int value = ((CharSequence) text).length();
            if (value != 0) {
                String text2 = item2.b();
                if (text2 == null) {
                    return null;
                }
                boolean flag = N8.o.I(text2, "https://", true);
                if (!flag) {
                    return null;
                }
                return text2;
            }
            return null;
        }
        return null;
    }

    public final R0.a b(S0.b item, java.util.Date now) {
        kotlin.jvm.internal.p.g((Object) now, "now");
        boolean flag = item instanceof S0.b$c;
        if (flag) {
            S0.b$c item2 = (S0.b$c) item;
            Long item3 = item2.e();
            if (item3 == null) {
                return null;
            }
            long value = ((Number) item3).longValue();
            java.util.Date date = new java.util.Date(value);
            Long item4 = item2.c();
            if (item4 == null) {
                return null;
            }
            long value2 = ((Number) item4).longValue();
            java.util.Date date2 = new java.util.Date(value2);
            boolean flag2 = now.before(date);
            if (flag2) {
                return null;
            }
            boolean flag3 = now.before(date2);
            if (flag3) {
                String text = item2.f();
                if (text == null) {
                    return null;
                }
                int value3 = ((CharSequence) text).length();
                if (value3 != 0) {
                    if (text != null) {
                        String text2 = item2.b();
                        if (text2 == null) {
                            return null;
                        }
                        int value4 = ((CharSequence) text2).length();
                        if (value4 != 0) {
                            if (text2 != null) {
                                String text3 = this.a(item2);
                                if (text3 == null) {
                                    return new R0.a(text, text2, (String) null, text3);
                                }
                                S0.a item5 = item2.a();
                                if (item5 == null) {
                                    return new R0.a(text, text2, (String) null, text3);
                                }
                                String text4 = item5.a();
                                return new R0.a(text, text2, text4, text3);
                            }
                            return null;
                        }
                        if (0 != 0) {
                            String text5 = this.a(item2);
                            if (text5 == null) {
                                return new R0.a(text, (String) null, (String) null, text5);
                            }
                            S0.a item6 = item2.a();
                            if (item6 == null) {
                                return new R0.a(text, (String) null, (String) null, text5);
                            }
                            String text6 = item6.a();
                            return new R0.a(text, (String) null, text6, text5);
                        }
                        return null;
                    }
                    return null;
                }
                if (0 != 0) {
                    String text7 = item2.b();
                    if (text7 == null) {
                        return null;
                    }
                    int value5 = ((CharSequence) text7).length();
                    if (value5 != 0) {
                        if (text7 != null) {
                            String text8 = this.a(item2);
                            if (text8 == null) {
                                return new R0.a((String) null, text7, (String) null, text8);
                            }
                            S0.a item7 = item2.a();
                            if (item7 == null) {
                                return new R0.a((String) null, text7, (String) null, text8);
                            }
                            String text9 = item7.a();
                            return new R0.a((String) null, text7, text9, text8);
                        }
                        return null;
                    }
                    if (0 != 0) {
                        String text10 = this.a(item2);
                        if (text10 == null) {
                            return new R0.a((String) null, (String) null, (String) null, text10);
                        }
                        S0.a item8 = item2.a();
                        if (item8 == null) {
                            return new R0.a((String) null, (String) null, (String) null, text10);
                        }
                        String text11 = item8.a();
                        return new R0.a((String) null, (String) null, text11, text10);
                    }
                    return null;
                }
                return null;
            }
            return null;
        }
        return null;
    }
}
