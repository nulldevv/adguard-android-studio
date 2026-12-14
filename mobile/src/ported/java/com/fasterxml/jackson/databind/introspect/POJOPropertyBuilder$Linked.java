package com.fasterxml.jackson.databind.introspect;

/** POJOPropertyBuilder.java */
public final class POJOPropertyBuilder$Linked {
    public final boolean isMarkedIgnored;
    public final boolean isNameExplicit;
    public final boolean isVisible;
    public final com.fasterxml.jackson.databind.PropertyName name;
    public final com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked next;
    public final Object value;

    public POJOPropertyBuilder$Linked(Object object, com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked, com.fasterxml.jackson.databind.PropertyName propertyName, boolean flag, boolean flag2, boolean flag3) {
        this.value = object;
        this.next = linked;
        if (propertyName == null) {
            this.name = null;
            if (!flag) {
                this.isNameExplicit = flag;
                this.isVisible = flag2;
                this.isMarkedIgnored = flag3;
                return;
            }
            if (0 == 0) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("Cannot pass true for \'explName\' if name is null/empty");
                throw illegalArgumentException;
            }
            boolean flag4 = propertyName.hasSimpleName();
            if (flag4) {
                this.isNameExplicit = flag;
                this.isVisible = flag2;
                this.isMarkedIgnored = flag3;
                return;
            }
            this.isNameExplicit = false;
            this.isVisible = flag2;
            this.isMarkedIgnored = flag3;
            return;
        }
        boolean flag5 = propertyName.isEmpty();
        if (!flag5) {
            this.name = propertyName;
            if (!flag) {
                this.isNameExplicit = flag;
                this.isVisible = flag2;
                this.isMarkedIgnored = flag3;
                return;
            }
            if (propertyName == null) {
                IllegalArgumentException illegalArgumentException2 = new IllegalArgumentException("Cannot pass true for \'explName\' if name is null/empty");
                throw illegalArgumentException2;
            }
            boolean flag6 = propertyName.hasSimpleName();
            if (flag6) {
                this.isNameExplicit = flag;
                this.isVisible = flag2;
                this.isMarkedIgnored = flag3;
                return;
            }
            this.isNameExplicit = false;
            this.isVisible = flag2;
            this.isMarkedIgnored = flag3;
            return;
        }
        this.name = null;
        if (!flag) {
            this.isNameExplicit = flag;
            this.isVisible = flag2;
            this.isMarkedIgnored = flag3;
            return;
        }
        if (0 == 0) {
            IllegalArgumentException illegalArgumentException3 = new IllegalArgumentException("Cannot pass true for \'explName\' if name is null/empty");
            throw illegalArgumentException3;
        }
        boolean flag7 = propertyName.hasSimpleName();
        if (flag7) {
            this.isNameExplicit = flag;
            this.isVisible = flag2;
            this.isMarkedIgnored = flag3;
            return;
        }
        this.isNameExplicit = false;
        this.isVisible = flag2;
        this.isMarkedIgnored = flag3;
    }

    public com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked append(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked) {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = this.next;
        if (linked2 != null) {
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked3 = linked2.append(linked);
            return this.withNext(linked3);
        }
        return this.withNext(linked);
    }

    public String toString() {
        Object object = this.value;
        String text = object.toString();
        boolean flag = this.isVisible;
        Boolean item = Boolean.valueOf(flag);
        boolean flag2 = this.isMarkedIgnored;
        Boolean item2 = Boolean.valueOf(flag2);
        boolean flag3 = this.isNameExplicit;
        Boolean item3 = Boolean.valueOf(flag3);
        Object[] array = new Object[] {text, item, item2, item3};
        String text2 = String.format("%s[visible=%b,ignore=%b,explicitName=%b]", array);
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
        if (linked == null) {
            return text2;
        }
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(text2);
        stringBuilder.append(", ");
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = this.next;
        String text3 = linked2.toString();
        stringBuilder.append(text3);
        return stringBuilder.toString();
    }

    public com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked trimByVisibility() {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
        if (linked != null) {
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = linked.trimByVisibility();
            com.fasterxml.jackson.databind.PropertyName propertyName = this.name;
            if (propertyName == null) {
                com.fasterxml.jackson.databind.PropertyName propertyName2 = linked2.name;
                if (propertyName2 == null) {
                    boolean flag = this.isVisible;
                    boolean flag2 = linked2.isVisible;
                    if (flag != flag2) {
                        if (!flag) {
                            return linked2;
                        }
                        return this.withNext((com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) null);
                    }
                    return this.withNext(linked2);
                }
                return linked2;
            }
            com.fasterxml.jackson.databind.PropertyName propertyName3 = linked2.name;
            if (propertyName3 != null) {
                return this.withNext(linked2);
            }
            return this.withNext((com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) null);
        }
        return this;
    }

    public com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked withNext(com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked) {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = this.next;
        if (linked != linked2) {
            Object object = this.value;
            com.fasterxml.jackson.databind.PropertyName propertyName = this.name;
            boolean flag = this.isNameExplicit;
            boolean flag2 = this.isVisible;
            boolean flag3 = this.isMarkedIgnored;
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked3 = new com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked(object, linked, propertyName, flag, flag2, flag3);
            return linked3;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked withValue(Object object) {
        Object object2 = this.value;
        if (object != object2) {
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
            com.fasterxml.jackson.databind.PropertyName propertyName = this.name;
            boolean flag = this.isNameExplicit;
            boolean flag2 = this.isVisible;
            boolean flag3 = this.isMarkedIgnored;
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = new com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked(object, linked, propertyName, flag, flag2, flag3);
            return linked2;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked withoutIgnored() {
        boolean flag = this.isMarkedIgnored;
        if (!flag) {
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
            if (linked == null) {
                return this;
            }
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = linked.withoutIgnored();
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked3 = this.next;
            if (linked2 == linked3) {
                return this;
            }
            return this.withNext(linked2);
        }
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked4 = this.next;
        if (linked4 != null) {
            return linked4.withoutIgnored();
        }
        return null;
    }

    public com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked withoutNext() {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
        if (linked != null) {
            Object object = this.value;
            com.fasterxml.jackson.databind.PropertyName propertyName = this.name;
            boolean flag = this.isNameExplicit;
            boolean flag2 = this.isVisible;
            boolean flag3 = this.isMarkedIgnored;
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = new com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked(object, (com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) null, propertyName, flag, flag2, flag3);
            return linked2;
        }
        return this;
    }

    public com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked withoutNonVisible() {
        com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked = this.next;
        if (linked != null) {
            com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked linked2 = linked.withoutNonVisible();
            boolean flag = this.isVisible;
            if (!flag) {
                return linked2;
            }
            return this.withNext(linked2);
        }
        boolean flag2 = this.isVisible;
        if (!flag2) {
            return null;
        }
        return this.withNext((com.fasterxml.jackson.databind.introspect.POJOPropertyBuilder$Linked) null);
    }
}
