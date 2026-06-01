package miscellaneous;

import java.util.Objects;
import java.util.regex.Pattern;

public class Time implements Comparable {

    private int hours;
    private int minutes;

    /**
     * @param timeString String im Format hh:mm
     */
    public Time(String timeString) {
        if(Time.isLegalNumber(timeString)) {
            Time t1 = new Time(Integer.parseInt(timeString));
            this.minutes = t1.minutes;
            this.hours = t1.hours;
            return;
        }
        if((timeString.length() != 5) || !isLegalTimeFormat(timeString)) {
            throw new IllegalArgumentException("Falsches Zeitformat, Uhrzeiten werden angegeben im Format hh:mm z.B.: 05:34, 18:04 etc.");
        }
        this.hours = Integer.parseInt(timeString.split(":")[0]);
        this.minutes = Integer.parseInt(timeString.split(":")[1]);
    }

    /**
     * @param timeInMinutes Zeit als int zwischen 0 und 1339
     */
    public Time(int timeInMinutes) {
        if(timeInMinutes < 0) {
            throw new NumberFormatException("Zahl muss positiv sein");
        }
        if(timeInMinutes >= 1440) {
            throw new NumberFormatException("Die Zeit in Minuten muss weniger als einen Tag betragen ( <1440 )");
        }
        if(timeInMinutes >= 60) {
            this.minutes = timeInMinutes - (60 * (timeInMinutes / 60));
            this.hours = timeInMinutes / 60;
        } else {
            this.minutes = timeInMinutes;
            this.hours = 0;
        }
    }

    public Time(Time time) {
        this.hours = time.hours;
        this.minutes = time.minutes;
    }

    public int getTimeInMinutes() {
        return (this.hours * 60) + this.minutes;
    }

    public void add(Time other) {

        if((this.minutes + other.minutes) >= 60) {
            this.hours += 1; //((this.minutes + other.minutes) / 60);
            this.minutes = (this.minutes + other.minutes) - 60; //(this.minutes + other.minutes) - (60 * ((this.minutes + other.minutes) / 60));
        } else {
            this.minutes += other.minutes;
        }

        if((this.hours + other.hours) >= 24) {
            this.hours = (this.hours + other.hours) - 24; //(this.hours + other.hours) - (24 * ((this.hours + other.hours) / 24));
        } else {
            this.hours += other.hours;
        }

    }

    public static Time add(Time first, Time second) {

        Time out = new Time(first);

        if((out.minutes + second.minutes) >= 60) {
            out.hours += 1; //((this.minutes + other.minutes) / 60);
            out.minutes = (out.minutes + second.minutes) - 60; //(this.minutes + other.minutes) - (60 * ((this.minutes + other.minutes) / 60));
        } else {
            out.minutes += second.minutes;
        }

        if((out.hours + second.hours) >= 24) {
            out.hours = (out.hours + second.hours) - 24; //(this.hours + other.hours) - (24 * ((this.hours + other.hours) / 24));
        } else {
            out.hours += second.hours;
        }

        return out;

    }

    public void subtract(Time other) {

        if((this.minutes - other.minutes) < 0) {
            this.hours -= 1;
            this.minutes = (this.minutes - other.minutes) + 60;
        } else {
            this.minutes -= other.minutes;
        }

        if((this.hours - other.hours) < 0) {
            this.hours = (this.hours - other.hours) + 24;
        } else {
            this.hours -= other.hours;
        }

    }

    public static Time subtract(Time first, Time second) {

        Time out = new Time(first);

        if((out.minutes - second.minutes) < 0) {
            out.hours -= 1;
            out.minutes = (out.minutes - second.minutes) + 60;
        } else {
            out.minutes -= second.minutes;
        }

        if((out.hours - second.hours) < 0) {
            out.hours = (out.hours - second.hours) + 24;
        } else {
            out.hours -= second.hours;
        }

        return out;
    }

    public static Time getDifference(Time first, Time second) {
        if(first.compareTo(second) > 0) {
            return Time.subtract(first, second);
        }
        if(first.compareTo(second) < 0) {
            return Time.subtract(second, first);
        }
        return new Time(0);
    }

    public int getHours() {
        return hours;
    }

    public int getMinutes() {
        return minutes;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Time time = (Time) o;
        return hours == time.hours && minutes == time.minutes;
    }

    @Override
    public int hashCode() {
        return Objects.hash(hours, minutes);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        if(this.hours < 10) sb.append("0");
        sb.append(this.hours);
        sb.append(":");
        if(this.minutes < 10) sb.append("0");
        sb.append(this.minutes);
        return sb.toString();
    }

    public static boolean isLegalTimeFormat(String timeString) {
        return Pattern.compile("((2[0-3])|([0-1]\\d)):[0-5]\\d").matcher(timeString).matches();
    }

    public static boolean isLegalNumber(String number) {
        return Pattern.compile("[+-]?\\d+").matcher(number).matches();
    }

    @Override
    public int compareTo(Object o) {
        if(this.getClass() == o.getClass()) {
            Time other = (Time) o;
            if(this.hours == other.hours && this.minutes == other.minutes) return 0;
            if(this.hours > other.hours) return 1;
            if(this.hours < other.hours) return -1;
            if(this.minutes > other.minutes) return 1;
            return -1;
        }
        return 0;
    }
}
