package segment4;

class Father {
    String tool = "扳手";

    void useTool() {
        System.out.println("用" + tool + "修东西");
    }
}

class Son extends Father {
    String tool = "螺丝刀";

    void fix() {
        System.out.println("儿子用" + tool + "拧螺丝");
        super.useTool(); // 调用父类的方法：爸爸用扳手修东西
        System.out.println("爸爸的工具是" + super.tool); // 访问父类的属性
    }
}