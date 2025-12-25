package org.example.service;

import com.itextpdf.text.*;
import com.itextpdf.text.pdf.PdfPCell;
import com.itextpdf.text.pdf.PdfPTable;
import com.itextpdf.text.pdf.PdfWriter;
import org.example.model.Stage;

import java.io.FileOutputStream;
import java.util.Date;

public class PDFService {

    public void generateConvention(Stage stage, String filePath) {
        Document document = new Document();
        try {
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // 1. Title
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 20, BaseColor.DARK_GRAY);
            Paragraph title = new Paragraph("CONVENTION DE STAGE", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(20);
            document.add(title);

            // 2. Subtitle
            Paragraph header = new Paragraph("Entre l'établissement de formation et l'entreprise d'accueil",
                    FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.GRAY));
            header.setAlignment(Element.ALIGN_CENTER);
            header.setSpacingAfter(40);
            document.add(header);

            // 3. Body Content
            Font bodyFont = FontFactory.getFont(FontFactory.HELVETICA, 12, BaseColor.BLACK);

            String content = "Il a été convenu ce qui suit concernant le stage professionnel :\n\n" +
                    "Information Stagiaire :\n" +
                    "   • Nom complet : " + stage.getStagiaire().getNom() + "\n" +
                    "   • Email : " + stage.getStagiaire().getEmail() + "\n\n" +
                    "Information Entreprise :\n" +
                    "   • Entreprise : " + stage.getTuteur().getEntreprise().getNom() + "\n" +
                    "   • Lieu du stage : " + stage.getTuteur().getEntreprise().getVille() + "\n" +
                    "   • Encadrant (Tuteur) : " + stage.getTuteur().getNom() + "\n\n" +
                    "Détails du Stage :\n" +
                    "   • Date de début : " + stage.getDateDebut() + "\n" +
                    "   • Date de fin : " + stage.getDateFin() + "\n" +
                    "   • Statut actuel : " + stage.getStatut();

            Paragraph body = new Paragraph(content, bodyFont);
            body.setLeading(25f); // Line spacing
            document.add(body);

            // 4. Signatures
            document.add(new Paragraph("\n\n\n\n")); // Space before signatures

            PdfPTable signatureTable = new PdfPTable(2);
            signatureTable.setWidthPercentage(100);

            signatureTable.addCell(getCell("Cachet et Signature de l'Entreprise", PdfPCell.ALIGN_LEFT));
            signatureTable.addCell(getCell("Signature du Stagiaire", PdfPCell.ALIGN_RIGHT));

            document.add(signatureTable);

            // 5. Footer
            Paragraph footer = new Paragraph("\n\nFait le : " + new Date().toString(),
                    FontFactory.getFont(FontFactory.HELVETICA_OBLIQUE, 10, BaseColor.GRAY));
            footer.setAlignment(Element.ALIGN_RIGHT);
            document.add(footer);

            document.close();
            System.out.println("✅ PDF Created Successfully: " + filePath);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Helper method to style table cells nicely
    private PdfPCell getCell(String text, int alignment) {
        PdfPCell cell = new PdfPCell(new Phrase(text, FontFactory.getFont(FontFactory.HELVETICA_BOLD, 12)));
        cell.setPadding(10);
        cell.setHorizontalAlignment(alignment);
        cell.setBorder(PdfPCell.NO_BORDER);
        return cell;
    }
}