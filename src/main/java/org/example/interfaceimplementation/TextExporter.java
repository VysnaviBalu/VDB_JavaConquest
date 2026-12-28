package org.example.interfaceimplementation;

import java.util.List;
import java.util.Objects;

public class TextExporter implements ReportExporter{

    private static final String NAME = "Name";
    private static final String ROLL = "Roll Number";
    private static final String MARKS = "Marks";

    @Override
    public String export(List<Student> students){
        Objects.requireNonNull(students, "Students can not be null");

        int nameWidth = NAME.length();
        int rollWidth = ROLL.length();
        int marksWidth = MARKS.length();
        for(Student s: students){
            nameWidth = Math.max(nameWidth, s.getName().length());
            rollWidth = Math.max(rollWidth, s.getRollNumber().length());
            marksWidth = Math.max(marksWidth, s.getMarks().toPlainString().length());
        }

        String rowFormat = "%-"+ nameWidth + " s %-" + rollWidth + " s %-" +marksWidth+ "s";
        StringBuilder sb = new StringBuilder();
        sb.append(String.format(rowFormat, NAME, ROLL, MARKS)).append("\n");
        sb.append("-".repeat(nameWidth+rollWidth+marksWidth+4));
        for(Student s: students){
            sb.append("\n").append(String.format(rowFormat,
                    s.getName(), s.getRollNumber(), s.getMarks().toPlainString()));
        }
        return sb.toString();
    }

    @Override
    public String fileExtention(){
        return ".txt";
    }

}
