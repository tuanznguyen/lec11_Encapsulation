
package lec11_Encapsulation.JavaAccessModifier.Rule3;

public class Rule3_ClassB {
     public void display() {
        Rule3_ClassA obj = new Rule3_ClassA();
        System.out.println(obj.df);
        System.out.println(obj.pro);
        System.out.println(obj.pbl);
    }
}
