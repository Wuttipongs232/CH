public class PassByReference {
    public static void main(String[] args) {
        Number n1 = new Number();
        n1.Number = 100;
        
        AddOne(n1);
        
        System.out.println(n1.Number);
    }

    static void AddOne(Number n) {
        n.Number++;
    }
}