package j9;

/** ChangeNotifyingArrayList.java */
public abstract class a extends java.util.ArrayList {
    public a(int value) {
        super(value);
    }

    public abstract void a();

    public void add(int value, Object object) {
        this.a();
        super.add(value, object);
    }

    public boolean add(Object object) {
        this.a();
        return super.add(object);
    }

    public boolean addAll(int value, java.util.Collection collection) {
        this.a();
        return super.addAll(value, collection);
    }

    public boolean addAll(java.util.Collection collection) {
        this.a();
        return super.addAll(collection);
    }

    public void clear() {
        this.a();
        super.clear();
    }

    public Object remove(int value) {
        this.a();
        return super.remove(value);
    }

    public boolean remove(Object object) {
        this.a();
        return super.remove(object);
    }

    public boolean removeAll(java.util.Collection collection) {
        this.a();
        return super.removeAll(collection);
    }

    public void removeRange(int value, int value2) {
        this.a();
        super.removeRange(value, value2);
    }

    public boolean retainAll(java.util.Collection collection) {
        this.a();
        return super.retainAll(collection);
    }

    public Object set(int value, Object object) {
        this.a();
        return super.set(value, object);
    }
}
