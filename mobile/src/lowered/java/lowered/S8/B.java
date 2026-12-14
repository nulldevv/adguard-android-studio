package lowered.S8;

/** S8.B */
public final class B {
    /** Ljava/lang/Throwable; */
    public Object e;

    /** emit(Ljava/lang/Object;Lj7/d;)Ljava/lang/Object; */
    public static Object emit(Object self, Object arg1, Object arg2) throws Throwable {
        arg1 = ((api.S8.B) self).e;
        throw (Throwable) arg1;
    }
}
