
package Utilidades;

import Modelo.VentaHistorial;
import Modelo.DetalleVentaHistorial;

import java.io.File;
import java.io.IOException;
import java.text.DecimalFormat;
import java.time.format.DateTimeFormatter;
import java.util.List;

import org.apache.pdfbox.pdmodel.PDDocument;
import org.apache.pdfbox.pdmodel.PDPage;
import org.apache.pdfbox.pdmodel.PDPageContentStream;
import org.apache.pdfbox.pdmodel.common.PDRectangle;
import org.apache.pdfbox.pdmodel.font.PDType1Font;

public class GeneradorPDFVenta {

    private static final DecimalFormat FORMATO_MONEDA =
            new DecimalFormat("0.00");

    private static final DateTimeFormatter FORMATO_FECHA =
            DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm");

    public static void generarPDF(
            VentaHistorial venta,
            List<DetalleVentaHistorial> detalles,
            File archivo) throws IOException {

        try (PDDocument documento = new PDDocument()) {

            PDPage pagina = new PDPage(PDRectangle.A4);
            documento.addPage(pagina);

            PDPageContentStream contenido =
                    new PDPageContentStream(documento, pagina);

            float y = 780;

            // Encabezado.
            escribir(contenido, "STYLE STORE", 50, y,
                    20, PDType1Font.HELVETICA_BOLD);

            y -= 30;

            escribir(contenido, "BOLETA DE VENTA", 50, y,
                    14, PDType1Font.HELVETICA_BOLD);

            y -= 35;

            // Datos de la venta.
            escribir(contenido, "ID Venta: "
                    + venta.getIdVenta(), 50, y, 10,
                    PDType1Font.HELVETICA);

            y -= 18;

            escribir(contenido, "Numero de venta: "
                    + venta.getNumeroVenta(), 50, y, 10,
                    PDType1Font.HELVETICA);

            y -= 18;

            escribir(contenido, "Fecha: "
                    + venta.getFecha().format(FORMATO_FECHA),
                    50, y, 10, PDType1Font.HELVETICA);

            y -= 18;

            escribir(contenido, "Cliente: "
                    + venta.getCliente(), 50, y, 10,
                    PDType1Font.HELVETICA);

            y -= 18;

            escribir(contenido, "DNI: "
                    + venta.getDni(), 50, y, 10,
                    PDType1Font.HELVETICA);

            y -= 18;

            escribir(contenido, "Medio de pago: "
                    + venta.getMedioPago(), 50, y, 10,
                    PDType1Font.HELVETICA);

            y -= 30;

            linea(contenido, 50, y, 545, y);
            y -= 25;

            // Encabezados de la tabla.
            escribir(contenido, "Codigo", 50, y, 9,
                    PDType1Font.HELVETICA_BOLD);

            escribir(contenido, "Producto", 125, y, 9,
                    PDType1Font.HELVETICA_BOLD);

            escribir(contenido, "Cant.", 340, y, 9,
                    PDType1Font.HELVETICA_BOLD);

            escribir(contenido, "Precio", 395, y, 9,
                    PDType1Font.HELVETICA_BOLD);

            escribir(contenido, "Importe", 475, y, 9,
                    PDType1Font.HELVETICA_BOLD);

            y -= 18;

            linea(contenido, 50, y, 545, y);
            y -= 20;

            // Productos de la venta.
            for (DetalleVentaHistorial detalle : detalles) {

                if (y < 70) {
                    contenido.close();

                    pagina = new PDPage(PDRectangle.A4);
                    documento.addPage(pagina);

                    contenido = new PDPageContentStream(
                            documento, pagina);

                    y = 780;
                }

                escribir(contenido, detalle.getCodigo(),
                        50, y, 8, PDType1Font.HELVETICA);

                String nombre = detalle.getNombre();

                if (nombre != null && nombre.length() > 30) {
                    nombre = nombre.substring(0, 27) + "...";
                }

                escribir(contenido, nombre,
                        125, y, 8, PDType1Font.HELVETICA);

                escribir(contenido,
                        String.valueOf(detalle.getCantidad()),
                        340, y, 8, PDType1Font.HELVETICA);

                escribir(contenido,
                        FORMATO_MONEDA.format(
                                detalle.getPrecioUnitario()),
                        395, y, 8, PDType1Font.HELVETICA);

                escribir(contenido,
                        FORMATO_MONEDA.format(
                                detalle.getImporte()),
                        475, y, 8, PDType1Font.HELVETICA);

                y -= 20;
            }

            // Espacio para los totales.
            if (y < 120) {
                contenido.close();

                pagina = new PDPage(PDRectangle.A4);
                documento.addPage(pagina);

                contenido = new PDPageContentStream(
                        documento, pagina);

                y = 780;
            }

            y -= 15;
            linea(contenido, 350, y, 545, y);
            y -= 25;

            escribir(contenido, "Subtotal: S/ "
                    + FORMATO_MONEDA.format(venta.getSubtotal()),
                    350, y, 10, PDType1Font.HELVETICA);

            y -= 20;

            escribir(contenido, "Descuento: S/ "
                    + FORMATO_MONEDA.format(venta.getDescuento()),
                    350, y, 10, PDType1Font.HELVETICA);

            y -= 25;

            escribir(contenido, "TOTAL: S/ "
                    + FORMATO_MONEDA.format(venta.getTotal()),
                    350, y, 12, PDType1Font.HELVETICA_BOLD);

            contenido.close();

            // Guardar el archivo PDF.
            documento.save(archivo);
        }
    }

    private static void escribir(
            PDPageContentStream contenido,
            String texto,
            float x,
            float y,
            int tamano,
            PDType1Font fuente) throws IOException {

        if (texto == null) {
            texto = "";
        }

        contenido.beginText();
        contenido.setFont(fuente, tamano);
        contenido.newLineAtOffset(x, y);
        contenido.showText(texto);
        contenido.endText();
    }

    private static void linea(
            PDPageContentStream contenido,
            float x1,
            float y1,
            float x2,
            float y2) throws IOException {

        contenido.moveTo(x1, y1);
        contenido.lineTo(x2, y2);
        contenido.stroke();
    }
}
