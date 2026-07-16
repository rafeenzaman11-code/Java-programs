import java.text.SimpleDateFormat;
import java.util.Date;

public class Date212 {
    private Date date;

    public Date212(Date date) {
        this.date = date;
    }

    @Override
    public String toString() {
        SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
        return dateFormat.format(date);
    }
}
