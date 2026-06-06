package com.stage.platform.service;

import com.lowagie.text.*;
import com.lowagie.text.pdf.*;
import com.stage.platform.entity.Application;
import com.stage.platform.entity.Convention;
import org.springframework.stereotype.Service;
import java.io.FileOutputStream;
import java.time.format.DateTimeFormatter;

@Service
public class ConventionPDFService {

    private static final String UPLOAD_DIR = "./uploads/conventions/";

    public String generateConventionPDF(Application application) {
        try {
            // Créer le dossier s'il n'existe pas
            new java.io.File(UPLOAD_DIR).mkdirs();

            String fileName = "convention_" + application.getId() + "_" + System.currentTimeMillis() + ".pdf";
            String filePath = UPLOAD_DIR + fileName;

            Document document = new Document(PageSize.A4);
            PdfWriter.getInstance(document, new FileOutputStream(filePath));
            document.open();

            // Titre
            Font titleFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 18);
            Paragraph title = new Paragraph("CONVENTION DE STAGE", titleFont);
            title.setAlignment(Element.ALIGN_CENTER);
            title.setSpacingAfter(30);
            document.add(title);

            // Informations étudiant
            Font sectionFont = FontFactory.getFont(FontFactory.HELVETICA_BOLD, 14);
            Paragraph studentSection = new Paragraph("Informations de l'étudiant", sectionFont);
            studentSection.setSpacingBefore(20);
            studentSection.setSpacingAfter(10);
            document.add(studentSection);

            Font normalFont = FontFactory.getFont(FontFactory.HELVETICA, 12);
            document.add(new Paragraph("Nom : " + application.getStudent().getNom(), normalFont));
            document.add(new Paragraph("Prénom : " + application.getStudent().getPrenom(), normalFont));
            document.add(new Paragraph("Email : " + application.getStudent().getEmail(), normalFont));
            document.add(new Paragraph("Spécialité : " + application.getStudent().getSpecialite(), normalFont));

            // Informations entreprise
            Paragraph companySection = new Paragraph("Informations de l'entreprise", sectionFont);
            companySection.setSpacingBefore(20);
            companySection.setSpacingAfter(10);
            document.add(companySection);

            document.add(new Paragraph("Raison sociale : " + application.getOffer().getCompany().getRaisonSociale(), normalFont));
            document.add(new Paragraph("Secteur : " + application.getOffer().getCompany().getSecteurActivite(), normalFont));
            document.add(new Paragraph("Adresse : " + application.getOffer().getCompany().getAdresse(), normalFont));

            // Informations stage
            Paragraph internshipSection = new Paragraph("Informations du stage", sectionFont);
            internshipSection.setSpacingBefore(20);
            internshipSection.setSpacingAfter(10);
            document.add(internshipSection);

            document.add(new Paragraph("Titre du stage : " + application.getOffer().getTitre(), normalFont));
            document.add(new Paragraph("Description : " + application.getOffer().getDescription(), normalFont));
            document.add(new Paragraph("Date de début : " + application.getOffer().getDateDebut().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), normalFont));
            document.add(new Paragraph("Date de fin : " + application.getOffer().getDateFin().format(DateTimeFormatter.ofPattern("dd/MM/yyyy")), normalFont));

            // Signatures
            Paragraph signatureSection = new Paragraph("Signatures", sectionFont);
            signatureSection.setSpacingBefore(30);
            signatureSection.setSpacingAfter(20);
            document.add(signatureSection);

            PdfPTable table = new PdfPTable(2);
            table.setWidthPercentage(100);
            table.setSpacingBefore(20);

            PdfPCell cell1 = new PdfPCell(new Paragraph("Signature de l'étudiant\n\n\n__________________", normalFont));
            PdfPCell cell2 = new PdfPCell(new Paragraph("Signature du responsable\n\n\n__________________", normalFont));

            table.addCell(cell1);
            table.addCell(cell2);
            document.add(table);

            document.close();

            return filePath;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}