package org.howard.edu.lsp.finalexam.question2;

/** Concrete creator for Text documents. */
public class TextGenerator extends DocumentGenerator {
    /**
     * Creates a Text document.
     * @return a new TextDocument
     */
    @Override
    protected Document createDocument() {
        return new TextDocument();
    }
}