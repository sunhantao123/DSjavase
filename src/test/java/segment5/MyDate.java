package segment5;

    class MyDate {
        private int year,month,day;

        public  MyDate(int year,int month,int day){
            this.year=year;
            this.month=month;
            this.day=day;

        }
        @Override
        public boolean equals(Object obj){
            if (this == obj) return true;
            if (obj == null || getClass() != obj.getClass()) return false;
            MyDate date = (MyDate) obj;
            return year == date.year && month == date.month && day == date.day;
        }
        @Override
        public String toString() {
            return year + "年" + month + "月" + day + "日";
        }
}
