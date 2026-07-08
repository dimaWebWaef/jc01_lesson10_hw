package by.uacadime.java.lesosns10.homework;
public class Time {
    private int hour;
    private int minute;
    private int sec;


    public Time(int h, int m, int s) {
        setHour(h);
        setMinute(m);
        setSec(s);
    }


    public int getHour() { return hour; }
    public int getMinute() { return minute; }
    public int getSec() { return sec; }


    public void setHour(int h) {
        if (h >= 0 && h <= 23) {
            hour = h;
        } else {
            hour = 0;
        }
    }

    public void setMinute(int m) {
        if (m >= 0 && m <= 59) {
            minute = m;
        } else {
            minute = 0;
        }
    }

    public void setSec(int s) {
        if (s >= 0 && s <= 59) {
            sec = s;
        } else {
            sec = 0;
        }
    }



    public void addHours(int h) {
        hour = hour + h;
        if (hour > 23) {
            hour = 0;
        }
    }

    public void addMinutes(int m) {
        minute = minute + m;
        if (minute > 59) {
            minute = 0;
        }
    }

    public void addSeconds(int s) {
        sec = sec + s;
        if (sec > 59) {
            sec = 0;
        }
    }


    @Override
    public String toString() {
        return hour + ":" + minute + ":" + sec;
    }
}
