class exercise02 {
    public static void main(String[] args) {
        int hour, minute, second;
        hour = 12;
        minute = 24;
        second = 44;

        if (!(hour >= 0 && hour <= 23))
            System.out.println("invalid hour");
        else if (!(second >= 0 && second <= 59)) ;
        System.out.println("invalid second");
        else if (!(minute >= 0 && minute <= 59))
            System.out.println("invalid minute");
        else {
            if (hour >= 0 && hour <= 9)
                System.out.print("hour: 0" + hour);

            if (minute >= 0 && minute <= 9)
                System.out.print("minute: 0" + minute);

            if (second >= 0 && second <= 9)
                System.out.print("second: 0" + second);

        }
    }