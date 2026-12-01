package mx.itesi.citafacil.datos;

import java.io.File;
import java.io.IOException;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.font.PDType1Font;
import org.apache.pdfbox.pdmodel.font.Standard14Fonts;

import mx.itesi.citafacil.modelo.Cita;

/** Genera la agenda del día en PDF para imprimirla en recepción. */
public class ReportePDF {

    public File agendaDelDia(LocalDate dia, List<Cita> citas, File destino) throws IOException {
        DateTimeFormatter hora = DateTimeFormatter.ofPattern("HH:mm");
        try (PDDocument doc = new PDDocument()) {
            PDPage pagina = new PDPage();
            doc.addPage(pagina);
            PDType1Font negrita = new PDType1Font(Standard14Fonts.FontName.HELVETICA_BOLD);
            PDType1Font normal = new PDType1Font(Standard14Fonts.FontName.HELVETICA);

            try (PDPageContentStream cs = new PDPageContentStream(doc, pagina)) {
                cs.beginText();
                cs.setFont(negrita, 16);
                cs.newLineAtOffset(50, 740);
                cs.showText("Agenda del " + dia.format(DateTimeFormatter.ofPattern("dd/MM/yyyy")));
                cs.setFont(normal, 11);
                for (Cita c : citas) {
                    cs.newLineAtOffset(0, -22);
                    cs.showText(c.getInicio().format(hora) + "   " + c.getPaciente().getNombre() + "   " + c.getMotivo());
                }
                if (citas.isEmpty()) {
                    cs.newLineAtOffset(0, -22);
                    cs.showText("Sin citas registradas.");
                }
                cs.endText();
            }
            doc.save(destino);
        }
        return destino;
    }
}
