package segment4;

import javax.swing.*;

public class Shape {
    String  color;

    Shape (String color){
        this.color = color;
        System.out.println("创建颜色"+color);

    }
    double GetArea(){
        return 0.0;
    }
}
class Circle extends Shape{
    Double radius;
    Circle(String color,double radius){
        super(color);
        this.radius=radius;
        System.out.println("创建圆半径："+radius);
    }
    @Override
    double GetArea(){
        return 3.14*radius*radius;
    }
}
class Yuanzhu extends Circle{
    Double height;
    Yuanzhu(String color,double radius,double height){
        super(color, radius);
        this.height=height;
        System.out.println("创建圆柱高："+height);
    }
    @Override
    double GetArea(){
        return 3.14*radius*radius*height;
    }
}
