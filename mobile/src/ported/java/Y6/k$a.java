package Y6;

/** SchedulerPoolFactory.java */
public final class k$a implements S6.d {
    public k$a() {}

    public String a(String text) {
        return System.getProperty(text);
    }

    public Object apply(Object object) {
        String text = (String) object;
        String text2 = this.a(text);
        return text2;
    }
}
