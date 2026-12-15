package androidx.room;

import androidx.room.BuiltInTypeConverters$State;

@java.lang.annotation.Retention(value = java.lang.annotation.RetentionPolicy.CLASS)
@java.lang.annotation.Target(value = {})
@kotlin.Metadata(
    d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0087\u0002\u0018\u00002\u00020\u0001:\u0001\u0006B\u0014\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003R\u000f\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0006\u001a\u0004\b\u0002\u0010\u0005R\u000f\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0007"},
    d2 = {"Landroidx/room/BuiltInTypeConverters;", "", "enums", "Landroidx/room/BuiltInTypeConverters$State;", "uuid", "()Landroidx/room/BuiltInTypeConverters$State;", "State", "room-common"},
    k = 1,
    mv = {1, 7, 1},
    xi = 48
)
public @interface BuiltInTypeConverters {
    BuiltInTypeConverters$State enums() default BuiltInTypeConverters$State.INHERITED;

    BuiltInTypeConverters$State uuid() default BuiltInTypeConverters$State.INHERITED;
}
