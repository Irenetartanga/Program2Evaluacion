package base;

import java.util.logging.Formatter;
import java.util.logging.Handler;
import java.util.logging.LogRecord;

public class HTMLFormatter extends Formatter {

	public String format(LogRecord record) {
		// TODO Auto-generated method stub
		return "<P>\n" + record.getMessage() + "<P>\n";
	}
	public String getHead(Handler h) {
		// TODO Auto-generated method stub
		return "<HTML>\n  <BODY> \n";
	}
	public String getTail(Handler h) {
		// TODO Auto-generated method stub
		return "</BODY>\n  </HTML> \n";
	}

}
