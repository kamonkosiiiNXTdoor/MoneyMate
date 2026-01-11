package ac.za.util;

import ac.za.model.Transaction;
import com.itextpdf.text.*;
import com.itextpdf.text.pdf.*;

import javax.swing.*;
import java.io.FileOutputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

public class StatementPDFGenerator {

    public static void generate(String username, double balance, List<Transaction> transactions) {
        try {
            String fileName = "Bank_Statement_" + username + ".pdf";

            Document document = new Document();
            PdfWriter.getInstance(document, new FileOutputStream(fileName));
            document.open();

            // ===== Fonts =====
            Font titleFont = new Font(Font.FontFamily.HELVETICA, 18, Font.BOLD);
            Font textFont = new Font(Font.FontFamily.HELVETICA, 12);
            Font tableHeader = new Font(Font.FontFamily.HELVETICA, 12, Font.BOLD);

            // ===== Title =====
            Paragraph title = new Paragraph("NKOSI BANK\nBank Statement\n\n", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            document.add(title);

            // ===== Account Info =====
            document.add(new Paragraph("Account Holder: " + username, textFont));
            document.add(new Paragraph("Statement Date: " + new SimpleDateFormat("dd MMM yyyy HH:mm:ss").format(new Date()), textFont));
            document.add(new Paragraph("Current Balance: R " + String.format("%.2f", balance), textFont));
            document.add(Chunk.NEWLINE);

            // ===== Table =====
            PdfPTable table = new PdfPTable(4);
            table.setWidthPercentage(100);
            table.setWidths(new int[]{2, 2, 2, 4});

            addHeaderCell(table, "Time", tableHeader);
            addHeaderCell(table, "Type", tableHeader);
            addHeaderCell(table, "Amount", tableHeader);
            addHeaderCell(table, "Details", tableHeader);

            SimpleDateFormat timeFormat = new SimpleDateFormat("HH:mm:ss");

            for (Transaction t : transactions) {
                table.addCell(timeFormat.format(t.getDate()));
                table.addCell(t.getType());
                table.addCell("R " + String.format("%.2f", t.getAmount()));
                table.addCell(t.getDetails());
            }

            document.add(table);
            document.close();

            JOptionPane.showMessageDialog(null, "PDF saved as: " + fileName);

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Error generating PDF: " + e.getMessage());
        }
    }

    private static void addHeaderCell(PdfPTable table, String text, Font font) {
        PdfPCell cell = new PdfPCell(new Phrase(text, font));
        cell.setBackgroundColor(BaseColor.LIGHT_GRAY);
        cell.setHorizontalAlignment(Element.ALIGN_CENTER);
        cell.setPadding(5);
        table.addCell(cell);
    }
}
