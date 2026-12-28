package org.example.interfaceimplementation;

import java.util.List;

public interface ReportExporter {
    String export(List<Student> students);
    String fileExtention();
}
