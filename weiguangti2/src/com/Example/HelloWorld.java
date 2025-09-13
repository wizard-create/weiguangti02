package com.Example;
/*------------------------------------*/
import com.Example.tool.Print;
/*------------------------------------*/
public class HelloWorld {
    public static void main(String[] args) {
        for(String arg:args)//该结构打印接收到的所有参数
        {
            System.out.println(arg);
        }
        Test.test();
    }
}
/*------------------------------------*/
class Test{
    public static void test(){
        Print.print("Hello World");
    }
}