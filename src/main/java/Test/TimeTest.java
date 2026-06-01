package Test;

import miscellaneous.Time;

public class TimeTest {
    public static void main(String[] args) {
        Time time = new Time("23:05");
        Time t2 = new Time("00:55");
        Time t3 = new Time(62);


        System.out.println(Time.add(time, t2));

        System.out.println(time);

        System.out.println(t3);

        System.out.println(Integer.parseInt("+5"));

        if(Time.isLegalTimeFormat("test") && (Integer.parseInt("test") > 5)) {
            System.out.println("geschafft");
        } else {
            System.out.println("failed");
        }

        System.out.println(new Time("68"));

    }
}
