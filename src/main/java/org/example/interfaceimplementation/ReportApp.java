package org.example.interfaceimplementation;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

public class ReportApp {
    public static void main(String[] args){
        ReportService service = new ReportService(Map.of(
                "CSV", new CsvExporter(),
                "JSON", new JsonExporter(),
                "TEXT", new TextExporter()));
        List<Student> students = List.of(
                Student.builder().name("Vysh").rollNumber("101").marks(new BigDecimal("90")).build(),
                Student.builder().name("Ragu").rollNumber("102").marks(new BigDecimal("97")).build()
        );

        System.out.println(service.generate("csv", students));
        System.out.println(service.generate("json", students));
        System.out.println(service.generate("text", students));
    }
}
