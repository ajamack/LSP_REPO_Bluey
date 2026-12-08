package org.howard.edu.lsp.finalexam.question2;

/** Concrete creator for PDF documents. */
public class PdfGenerator extends DocumentGenerator {
    /**
     * Creates a PDF document.
     * @return a new PdfDocument
     */
    @Override
    protected Document createDocument() {
        return new PdfDocument();
    }
}