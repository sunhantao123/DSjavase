package segment4;

class SmartPhone extends Phone {
    @Override
    void call() {
        super.call(); // 先调用父类的call方法
        System.out.println("打电话（支持视频通话）");
    }


    public static void main(String[] args) {
        SmartPhone sp = new SmartPhone();
        sp.call();

    }

}

