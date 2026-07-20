package com.ahmedeid.clinic.report;

import com.ahmedeid.clinic.entities.invoice.Invoice;
import com.ahmedeid.clinic.exception.AppManagementException;
import net.sf.jasperreports.engine.*;
import net.sf.jasperreports.engine.design.JasperDesign;
import net.sf.jasperreports.engine.xml.JRXmlLoader;
import org.springframework.stereotype.Service;

import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.BASE64_INVALID;
import static com.ahmedeid.clinic.constant.messages.error.ErrorMessage.FILE_LOADER_INVALID;
import static com.ahmedeid.clinic.constant.report.Report.INVOICE_FILE;

@Service
public class PaymentInvoiceReport {

    public String generateBarcodeFile(Invoice invoice, String paymentMethod) {
        // load jasper report file
        JasperReport file = generateJasperReportFile();

        // fill all jasper parameters
        Map<String, Object> params = fillBarcodeDate(invoice, paymentMethod);

        // get base64 file
        return generateReportFileAsBase64(file, params);
    }

    private static JasperReport generateJasperReportFile() {
        try {
            ClassLoader classLoader = PaymentInvoiceReport.class.getClassLoader();
            JasperDesign jasperDesign = JRXmlLoader.load(classLoader.getResourceAsStream(INVOICE_FILE));
            return JasperCompileManager.compileReport(jasperDesign);
        } catch (JRException e) {
            throw new AppManagementException(FILE_LOADER_INVALID);
        }
    }

    private static Map<String, Object> fillBarcodeDate(final Invoice invoice, String paymentMethod) {
        Map<String, Object> param = new HashMap<>();
        param.put("patientName", invoice.getPatient().getFirstName() + " " + invoice.getPatient().getLastName());
        param.put("invoiceNumber", invoice.getInvoiceNumber());
        param.put("amount", invoice.getTotal().toString());
        param.put("paymentMethod", paymentMethod);

        return param;
    }

    private static String generateReportFileAsBase64(JasperReport jasperReport, Map<String, Object> params) {
        try {
            JasperPrint print = JasperFillManager.fillReport(jasperReport, params, new JREmptyDataSource());

            byte[] fileContent = JasperExportManager.exportReportToPdf(print);
            return Base64.getEncoder().encodeToString(fileContent);
        } catch (JRException e) {
            throw new AppManagementException(BASE64_INVALID);
        }
    }

}