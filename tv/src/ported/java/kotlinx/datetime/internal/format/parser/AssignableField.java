package kotlinx.datetime.internal.format.parser;

/** ParserOperation.kt */
public interface AssignableField {
    String getName();

    Object trySetWithoutReassigning(Object object, Object object2);
}
