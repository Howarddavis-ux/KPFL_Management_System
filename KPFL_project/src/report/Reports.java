package report;

import java.io.FileWriter;
import java.io.IOException;

public class Reports {
	
	 public void saveReport(String reportOutput, String fileName) throws IOException {
        FileWriter out = new FileWriter(fileName);
        out.write(reportOutput);
        out.close();
    }

}
