import java.applet.*;
import java.util.*;
import java.awt.*;

public class cal extends Applet {
	Graphics g;
	Font font;
	// FontMetrics    fm;
	Date current_date;
	Date month_to_show;
	Calendar cal;
	int width, height, year, month;

	public void init() {
		g = getGraphics();
		current_date = new Date();

		year = current_date.getYear();
		month = current_date.getMonth();

		month_to_show = new Date(year, month, 1);

		Panel p = new Panel();

		add("right", p);

		p.add(new Button("<"));
		p.add(new Button(">"));
	}

	public boolean action(Event evt, Object arg) {
		if (arg.equals("<")) /* for going back */
		{
			if (--month < 0) {
				month = 11;
				year--;
			}
		} else /* for going front */
		{
			if (++month > 11) {
				month = 1;
				year++;
			}
		}

		month_to_show = new Date(year, month, 1);
		repaint();
		return true;
	}

	String day_of_week(int day) {
		switch (day) {
		case 0:
			return ("Sun");
		case 1:
			return ("Mon");
		case 2:
			return ("Tue");
		case 3:
			return ("Wed");
		case 4:
			return ("Thu");
		case 5:
			return ("Fri");
		default:
			return ("Sat");
		}
	}

	String month_name(int month) {
		switch (month) {
		case 0:
			return ("Jan");
		case 1:
			return ("Feb");
		case 2:
			return ("Mar");
		case 3:
			return ("Apr");
		case 4:
			return ("May");
		case 5:
			return ("Jun");
		case 6:
			return ("Jul");
		case 7:
			return ("Aug");
		case 8:
			return ("Sept");
		case 9:
			return ("Oct");
		case 10:
			return ("Nov");
		case 11:
			return ("Dec");
		default:
			return ("0");
		}
	}

	int number_of_days(int month, int year) {
		switch (month + 1) {
		case 1:
		case 3:
		case 5:
		case 7:
		case 8:
		case 10:
		case 12:
			return (31);
		case 4:
		case 6:
		case 9:
		case 11:
			return (30);
		default:
			if (year % 4 != 0)
				return (28);
			else if (year % 100 != 0)
				return (29);
			else if (year % 400 != 0)
				return (29);
			else
				return (29);

		}
	}

	public void paint(Graphics g) {
		width = this.getSize().width;
		height = this.getSize().height;

		if (width < height)
			height = width;
		else
			width = height;

		g.setColor(Color.blue); /* color class */
		g.fillRect(0, 0, this.getSize().width, this.getSize().height);
		g.setColor(Color.white);

		for (int i = 2; i < 8; i++) /* horizontal lines */
		{
			int y = (height * i) / 8;
			g.drawLine(0, y, width - 1, y);
		}

		int y = height / 4;

		for (int i = 0; i < 8; i++) /* vertical lines */
		{
			int x = (width * i) / 7;
			g.drawLine(x, y, x, height - 1);
		}

		font = new Font("TimesRoman", Font.BOLD, height / 20);
		g.setFont(font);
		// fm=g.getFontMetrics();

		/* displaying month name and year i.e jan 2002 */

		//g.drawString(month_name(month_to_show.getMonth()) + " " + (1900 + month_to_show.getYear()), 0, height / 8);
		g.drawString((month_name(Calendar.MONTH)+ " " + (1900 + Calendar.YEAR)),0, height/8);
		y = height / 4;

		/* displaying sunday in red color */

		g.setColor(Color.red);
		g.drawString(day_of_week(0), (width * 0) / 7, y);

		/* displaying other day names in white */

		g.setColor(Color.white);
		for (int i = 1; i < 7; i++)
			g.drawString(day_of_week(i), (width * i) / 7, y);

		int first = month_to_show.getDay(); /* getday() return (0,1...6) the first day of current month */

		int last = number_of_days(month_to_show.getMonth(), month_to_show.getYear());
		
		int day = first;

		y = (height * 5) / 16;
		int x = month_to_show.getMonth();

		/* displaying all dates */

		for (int i = 1; i <= last; i++) {
			if (day == 0)
				g.setColor(Color.red);
			else if ((x == 0 && i == 26) || (x == 7 && i == 15) || (x == 9 && i == 2) || (x == 11 && i == 25))
				g.setColor(Color.red);
			else
				g.setColor(Color.white);

			g.drawString("  " + i, (width * day) / 7, y);
			if (++day > 6) {
				day = 0;
				y += height / 8;
			}
		}
	}

}
