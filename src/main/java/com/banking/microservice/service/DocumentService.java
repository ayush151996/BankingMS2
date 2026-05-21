package com.banking.microservice.service;

import java.io.ByteArrayOutputStream;
import java.util.List;


import org.springframework.stereotype.Service;

import com.banking.microservice.entity.Transaction;

@Service
public class DocumentService {

	public byte[] pdf(List<Transaction> txns) {
	    try (ByteArrayOutputStream out = new ByteArrayOutputStream()) {

	        var writer = new com.itextpdf.kernel.pdf.PdfWriter(out);
	        var pdf = new com.itextpdf.kernel.pdf.PdfDocument(writer);
	        var document = new com.itextpdf.layout.Document(pdf);

	        document.add(new com.itextpdf.layout.element.Paragraph("Statement"));

	        for (Transaction t : txns) {
	            document.add(
	                new com.itextpdf.layout.element.Paragraph(t.type + " " + t.amount)
	            );
	        }

	        document.close();
	        return out.toByteArray();

	    } catch (Exception e) {
	        throw new RuntimeException(e);
	    }
	}

    public byte[] excel(List<Transaction> txns) {
        try (ByteArrayOutputStream out = new ByteArrayOutputStream();
             var wb = new org.apache.poi.xssf.usermodel.XSSFWorkbook()) {
            var sheet = wb.createSheet("Statement");
            int i = 0;
            for (Transaction t : txns) {
                var row = sheet.createRow(i++);
                row.createCell(0).setCellValue(t.type);
                row.createCell(1).setCellValue(t.amount);
            }
            wb.write(out);
            return out.toByteArray();
        } catch (Exception e) { throw new RuntimeException(e); }
    }
}