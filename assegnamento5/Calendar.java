public class Calendar {
    private int day;
    private int month;
    private int year;

    public Calendar(int data, int mese, int anno){

        day = data;
        month = mese;
        year = anno;
    }

    public int getDay(){
        return day;
    }

    public int getMonth(){
        return month;
    }

    public int getYear(){
        return year;
    }

    public void nextDay() {
        int daysInMonth;


        if (month == 4 || month == 6 || month == 9 || month == 11) {
            daysInMonth = 30;
        } else if (month == 2) {
            daysInMonth = 28;
        } else {
            daysInMonth = 31;
        }

        day++;


        if (day > daysInMonth) {
            day = 1;
            month++;


            if (month > 12) {
                month = 1;
                year++;
            }
        }
    }

    public void update(int n){

        for (int i = 0; i < n; i++)
		{
			nextDay();
		}
    }
}

