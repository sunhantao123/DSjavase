package segment6;

public class AgeException extends Exception{

        //  serialVersionUID用于序列化，类似报警系统的"型号编号"
        private static final long serialVersionUID = 123456789L;

        private int invalidAge; // 存储无效年龄

        // 无参构造
        public AgeException() {
            super();
        }

        // 带错误信息的构造
        public AgeException(String message) {
            super(message);
        }

        // 带错误信息和无效年龄的构造
        public AgeException(String message, int invalidAge) {
            super(message);
            this.invalidAge = invalidAge;
        }

        // 获取无效年龄的方法
        public int getInvalidAge() {
            return invalidAge;
        }
    }

