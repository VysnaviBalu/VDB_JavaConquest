package org.example.interfaceimplementation;

import java.util.List;
import java.util.Objects;

public class JsonExporter implements ReportExporter{

    private static String escape(String value){
        StringBuilder sb = new StringBuilder();
        for(char c: value.toCharArray()){
            switch(c){
                case '"' -> sb.append("\\\"");
                case '\\' -> sb.append("\\\\");
                case '\n' -> sb.append("\\n");
                case '\r' -> sb.append("\\r");
                case '\t' -> sb.append("\\t");
                default -> {
                    if(c < 0x20){
                        sb.append(String.format("\\u%04x", (int)c));
                    } else {
                        sb.append(c);
                    }
                }
                        
            }
        }
        return sb.toString();
    }

    @Override
    public String export(List<Student> students){
       Objects.requireNonNull(students, "Students can not be null");
       StringBuilder sb = new StringBuilder("[");
       for(int i = 0; i <students.size(); i++){
           Student s = students.get(i);
           if(i > 0){
               sb.append(',');
           }
           sb.append("\n {")
                   .append("\"name\": \"").append(escape(s.getName())).append("\",")
                   .append("\"rollNumber\" : \"").append(escape(s.getRollNumber())).append("\",")
                   .append("\"marks\" : \"").append(s.getMarks().toPlainString());
       }
       return sb.append("\n ]").toString();
    }

    @Override
    public String fileExtention() {
        return "json";
    }
}
