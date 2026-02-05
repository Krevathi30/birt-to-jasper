package com.jasper.serviceimpl;

import com.jasper.service.ReportService;
import com.model.Modelbean;
import com.util.XmlReader;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.data.JRBeanCollectionDataSource;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.util.HashMap;
import java.util.List;

@Service
public class ReportServiceImpl implements ReportService {

    @Override
    public byte[] generateExampleReport() throws Exception {

        // 1. Read XML
        InputStream xmlStream = getClass()
                .getResourceAsStream("/data/example1.xml");

        List<Modelbean> dataList = XmlReader.readXml(xmlStream);

        // 2. Jasper DataSource
        JRBeanCollectionDataSource dataSource =
                new JRBeanCollectionDataSource(dataList);

        // 3. Compile JRXML
        JasperReport jasperReport = JasperCompileManager.compileReport(
                getClass().getResourceAsStream("/reports/example.jrxml")
        );

        // 4. Fill Report
        JasperPrint jasperPrint = JasperFillManager.fillReport(
                jasperReport,
                new HashMap<>(),
                dataSource
        );

        // 5. Export PDF as byte[]
        return JasperExportManager.exportReportToPdf(jasperPrint);
    }
}
