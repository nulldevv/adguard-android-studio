package com.fasterxml.jackson.databind.deser.std;

/** DateDeserializers.java */
public class DateDeserializers {
    private static final java.util.HashSet _utilClasses;

    static {
        java.util.HashSet hashSet = new java.util.HashSet();
        _utilClasses = hashSet;
        hashSet.add((Object) "java.util.Calendar");
        hashSet.add((Object) "java.util.GregorianCalendar");
        hashSet.add((Object) "java.util.Date");
    }

    public DateDeserializers() {}

    public static com.fasterxml.jackson.databind.JsonDeserializer find(Class type, String text) {
        java.util.HashSet hashSet = com.fasterxml.jackson.databind.deser.std.DateDeserializers._utilClasses;
        boolean flag = hashSet.contains((Object) text);
        if (!flag) {
            return null;
        }
        Class type2 = java.util.Calendar.class;
        if (type != type2) {
            Class type3 = java.util.Date.class;
            if (type != type3) {
                Class type4 = java.util.GregorianCalendar.class;
                if (type != type4) {
                    return null;
                }
                com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer calendarDeserializer = new com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer(type4);
                return calendarDeserializer;
            }
            com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer dateDeserializer = com.fasterxml.jackson.databind.deser.std.DateDeserializers$DateDeserializer.instance;
            return dateDeserializer;
        }
        com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer calendarDeserializer2 = new com.fasterxml.jackson.databind.deser.std.DateDeserializers$CalendarDeserializer();
        return calendarDeserializer2;
    }

    public static boolean hasDeserializerFor(Class type) {
        java.util.HashSet hashSet = com.fasterxml.jackson.databind.deser.std.DateDeserializers._utilClasses;
        String text = type.getName();
        return hashSet.contains((Object) text);
    }
}
