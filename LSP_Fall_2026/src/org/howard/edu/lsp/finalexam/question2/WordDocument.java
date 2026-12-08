package org.howard.edu.lsp.finalexam.question2;

/** A PDF document. */
public class WordDocument implements Document {
    /**
     * Generates a PDF document.
     * @return the PDF generation message
     */
    @Override
    public String generate() {
        return "Generating Word document";
    }
}