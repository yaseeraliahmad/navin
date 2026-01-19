package com.yispl.statement.service;

import java.io.FileOutputStream;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.io.OutputStream;

import com.openhtmltopdf.pdfboxout.PdfRendererBuilder;
@Service
public class PdfService {
    public String generatePdf(String tableText, String customerId, String accountNumber, String fromDate, String toDate) throws IOException {
        
        String htmlContent = "<html><body>" +
                             "<h1>Bank Statement</h1>" +
                             "<p><strong>Account Holder:</strong> John Doe</p>" +
                             "<p><strong>Period:</strong> Nov 1 - Nov 30, 2025</p>" +
                             "<table border='1' style='width:100%'>" +
                             "<thead><tr><th>Date</th><th>Description</th><th>Amount</th></tr></thead>" +
                             "<tbody>" +
                             "<tr><td>2025-11-01</td><td>Opening Balance</td><td>$1000.00</td></tr>" +
                             "<tr><td>2025-11-05</td><td>Deposit</td><td>+$500.00</td></tr>" +
                             "<tr><td>2025-11-10</td><td>Withdrawal</td><td>-$200.00</td></tr>" +
                             "</tbody>" +
                             "</table>" +
                             "</body></html>";
        String statementId = ramdomnum(100000, 999999);
        String filePath=java.nio.file.Paths.get("./statements_dir/statement_"+customerId+"_"+statementId+".pdf").toString();
        try (OutputStream os = new FileOutputStream(filePath)) {
            PdfRendererBuilder builder = new PdfRendererBuilder();
            builder.withHtmlContent(htmlContent, null); // Use withHtmlContent for String input
            builder.toStream(os);
            builder.run();
            return statementId;
        }

    }

    private String ramdomnum(int min, int max) {
        int randomNum = (int)(Math.random() * (max - min + 1)) + min;
        return Integer.toString(randomNum);
    }
}
