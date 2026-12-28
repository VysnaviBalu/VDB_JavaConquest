package org.example.interfaceimplementation;

import java.util.List;
import java.util.Objects;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class CsvExporter implements ReportExporter{
    public static final Logger log = LoggerFactory.getLogger(CsvExporter.class);
    private static final String HEADER = "name, rollNumber, marks";

    @Override
    public String export(List<Student> students){
        Objects.requireNonNull(students, "Students must not be null");
        StringBuilder sb = new StringBuilder(HEADER);

        for(Student students1 : students){
            sb.append('\n')
                    .append(escape(students1.getName())).append(',')
                    .append(escape(students1.getRollNumber())).append(',')
                    .append(students1.getMarks().toPlainString());
        }
        return sb.toString();
    }

    private static String escape(String value){
        if(value.contains(",") || value.contains("\"") || value.contains("\n")){
            return "\"" + value.replace("\"", "\"\"") + "\"";
        }
        return value;
    }

    @Override
    public String fileExtention(){
        return "csv";
    }
}