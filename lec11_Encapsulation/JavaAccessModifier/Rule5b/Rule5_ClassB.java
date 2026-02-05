
package lec11_Encapsulation.JavaAccessModifier.Rule5b;

import lec11_Encapsulation.JavaAccessModifier.Rule5a.Rule5_ClassA;

public class Rule5_ClassB {

    public void display() {
        Rule5_ClassA obj = new Rule5_ClassA();
        System.out.println(obj.pbl);
    }
}