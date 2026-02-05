
package lec11_Encapsulation.JavaAccessModifier.Rule4b;

import lec11_Encapsulation.JavaAccessModifier.Rule4a.Rule4_Parent;

public class Rule4_Child extends Rule4_Parent {

    public void display() {

        System.out.println(pro);
        System.out.println(pbl);
    
    }
}