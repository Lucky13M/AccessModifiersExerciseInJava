/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PrivateAccessModifierInJava;


/**
 *
 * @author pc
 */
class Test 
{
    private void display()
    {
        System.out.println("Hello World");
    }
    
    public static void main(String[] args)
    {
        Test t = new Test();
        t.display();
        
    }
}
