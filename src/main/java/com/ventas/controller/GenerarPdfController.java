package com.ventas.controller;

import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import com.itextpdf.kernel.colors.DeviceRgb;
import com.itextpdf.kernel.colors.ColorConstants;
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.itextpdf.layout.properties.TextAlignment;
import com.itextpdf.layout.properties.UnitValue;
import com.itextpdf.layout.borders.Border;
import com.itextpdf.layout.borders.SolidBorder;
import com.itextpdf.layout.properties.HorizontalAlignment;
//Para la gestión del archivo y el documento
import com.itextpdf.kernel.pdf.PdfDocument;
import com.itextpdf.kernel.pdf.PdfWriter;
import com.itextpdf.layout.Document;

//Para los elementos que van dentro del PDF (Aquí está tu Table)
import com.itextpdf.layout.element.Paragraph;
import com.itextpdf.layout.element.Table;
import com.itextpdf.layout.element.Cell;
import com.ventas.dao.VentaDAO;
import com.ventas.model.DetalleVenta;

import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/GenerarPdfController")
public class GenerarPdfController extends HttpServlet {
    
    // Definimos el color azul corporativo de tu HTML (#0056b3)
    DeviceRgb azulCorporativo = new DeviceRgb(0, 86, 179);
    DeviceRgb grisFondo = new DeviceRgb(244, 247, 246);

    protected void doGet(HttpServletRequest request, HttpServletResponse response) throws IOException {
        int idVenta = Integer.parseInt(request.getParameter("idv"));
        VentaDAO vdao = new VentaDAO();
        List<DetalleVenta> detalles = vdao.listarDetallesPorVenta(idVenta);
        
        // Configuramos la respuesta del navegador
        response.setContentType("application/pdf");
        response.setHeader("Content-Disposition", "attachment; filename=Boleta_" + idVenta + ".pdf");

        try (OutputStream out = response.getOutputStream()) {
            PdfWriter writer = new PdfWriter(out);
            PdfDocument pdf = new PdfDocument(writer);
            Document document = new Document(pdf);

            // --- HEADER (Empresa vs Detalles Boleta) ---
            Table header = new Table(UnitValue.createPercentArray(new float[]{60, 40})).useAllAvailableWidth();
            header.setBorder(Border.NO_BORDER);

            // Info Empresa (Izquierda)
            Cell infoEmpresa = new Cell().add(new Paragraph("Metal Working JC").setBold().setFontSize(20).setFontColor(azulCorporativo))
                    .add(new Paragraph("RUC: 10203040506\nAv. Centenario 456, Lircay, Angaraes\nTel: +51 987 654 321"))
                    .setBorder(Border.NO_BORDER);
            
            // Detalles Boleta (Derecha)
            Cell infoBoleta = new Cell().add(new Paragraph("BOLETA DE VENTA").setBold().setFontSize(18))
                    .add(new Paragraph("Nº: B001 - " + String.format("%06d", idVenta)))
                    .add(new Paragraph("Fecha: 05 de Abril, 2026"))
                    .setTextAlignment(TextAlignment.RIGHT)
                    .setBorder(Border.NO_BORDER);

            header.addCell(infoEmpresa);
            header.addCell(infoBoleta);
            document.add(header);

            // Línea azul divisoria
            document.add(new Paragraph("").setBorderBottom(new SolidBorder(azulCorporativo, 2)).setMarginBottom(10));

            // --- INFO CLIENTE (Fondo Gris) ---
            Table customerInfo = new Table(UnitValue.createPercentArray(new float[]{50, 50})).useAllAvailableWidth();
            customerInfo.setBackgroundColor(grisFondo).setPadding(10).setMarginBottom(20);
            
            customerInfo.addCell(new Cell().add(new Paragraph("Facturado a:").setBold().setFontColor(azulCorporativo))
                    .add(new Paragraph("José Carlos Pizango\nDNI: 12345678\nLircay, Angaraes")).setBorder(Border.NO_BORDER));
            
            customerInfo.addCell(new Cell().add(new Paragraph("Método de Pago:").setBold().setFontColor(azulCorporativo))
                    .add(new Paragraph("Efectivo / Transferencia\nMoneda: Soles (PEN)")).setBorder(Border.NO_BORDER));
            
            document.add(customerInfo);

            // --- TABLA DE PRODUCTOS ---
            Table table = new Table(UnitValue.createPercentArray(new float[]{10, 50, 20, 20})).useAllAvailableWidth();
            
            // Encabezados
            String[] headers = {"Cant.", "Descripción", "Precio Unit.", "Importe"};
            for (String h : headers) {
                table.addHeaderCell(new Cell().add(new Paragraph(h).setBold().setFontColor(ColorConstants.WHITE))
                        .setBackgroundColor(azulCorporativo).setTextAlignment(TextAlignment.CENTER));
            }

            double subtotal = 0;
            for (DetalleVenta d : detalles) {
                double importe = d.getPrecioUnitario() * d.getCantidad();
                subtotal += importe;

                table.addCell(new Cell().add(new Paragraph(String.valueOf(d.getCantidad()))).setTextAlignment(TextAlignment.CENTER));
                table.addCell(new Cell().add(new Paragraph(d.getNombreProducto())));
                table.addCell(new Cell().add(new Paragraph("S/ " + String.format("%.2f", d.getPrecioUnitario()))).setTextAlignment(TextAlignment.RIGHT));
                table.addCell(new Cell().add(new Paragraph("S/ " + String.format("%.2f", importe))).setTextAlignment(TextAlignment.RIGHT));
            }
            document.add(table);

            // --- TOTALES (Alineado a la derecha) ---
            Table totalsTable = new Table(UnitValue.createPercentArray(new float[]{60, 40})).setWidth(UnitValue.createPercentValue(40)).setHorizontalAlignment(HorizontalAlignment.RIGHT);
            
            totalsTable.addCell(new Cell().add(new Paragraph("Subtotal:")).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT));
            totalsTable.addCell(new Cell().add(new Paragraph("S/ " + String.format("%.2f", subtotal))).setBorder(Border.NO_BORDER).setTextAlignment(TextAlignment.RIGHT));
            
            totalsTable.addCell(new Cell().add(new Paragraph("TOTAL A PAGAR:").setBold().setFontSize(14).setFontColor(azulCorporativo))
                    .setBorderTop(new SolidBorder(azulCorporativo, 1)).setTextAlignment(TextAlignment.RIGHT));
            totalsTable.addCell(new Cell().add(new Paragraph("S/ " + String.format("%.2f", subtotal)).setBold().setFontSize(14).setFontColor(azulCorporativo))
                    .setBorderTop(new SolidBorder(azulCorporativo, 1)).setTextAlignment(TextAlignment.RIGHT));
            
            document.add(totalsTable);

            // --- FOOTER ---
            document.add(new Paragraph("\n\n"));
            Paragraph footer = new Paragraph("¡Gracias por su preferencia!\nSi tiene dudas sobre esta boleta, contáctenos al soporte.")
                    .setTextAlignment(TextAlignment.CENTER).setFontSize(10).setFontColor(ColorConstants.GRAY)
                    .setBorderTop(new SolidBorder(ColorConstants.LIGHT_GRAY, 1)).setPaddingTop(10);
            document.add(footer);

            document.close();
        }
    }
}