package org.example.interfaceimplementation;

import java.util.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ReportService {
    public static final Logger log = LoggerFactory.getLogger(ReportService.class);
    private final Map<String, ReportExporter> exporters;

    public ReportService(Map<String, ReportExporter> exporters){
        this.exporters = Map.copyOf(exporters);
    }

    public String generate(String reportType, List<Student> studentInfo){
        Objects.requireNonNull(reportType, " Report type must not be null");
        if(studentInfo == null || studentInfo.isEmpty()){
            throw new IllegalArgumentException("Students must not be null or empty");
        }
        ReportExporter exporter = exporters.get(reportType.toUpperCase(Locale.ROOT));
        if(exporter == null){
            throw new IllegalArgumentException("No exporter registered for " +reportType);
        }

        String content = exporter.export(studentInfo);
        log.info("Exported {} students as {}", studentInfo.size(), exporter.fileExtention());
        return content;
    }
}
