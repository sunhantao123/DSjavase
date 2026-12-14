package segment4;

class Child extends Parent {
    int num = 20;

    void printNum() {
        System.out.println("this.num: " + this.num); // 20（本类）
        System.out.println("super.num: " + super.num); // 10（父类）
        this.show(); // 调用本类show()（若覆盖）或父类show()
        super.show(); // 直接调用父类show()
    }

    
    }
