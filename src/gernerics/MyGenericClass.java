package gernerics; // eigene gnerische Klasse - Ein generischer Typ (generic type) ist eine Klasse oder ein Interface, die mit einem oder mehreren Typen parametrisiert ist.

public class MyGenericClass<T> { // T ist der parametrisierte Typ, steht für einen beliebigen Referenztypen, Typ der Elemente gibt man bei der Deklaration an siehe Testklasse
    
    T value;
    
    public MyGenericClass(T value) {
        this.value = value;
    }
    
    public T getValue() {
        return value;
    }
    public boolean isBigger(MyGenericClass<T> other) {
        return this.value.compareTo(other.value) > 0;
            
    }

}
